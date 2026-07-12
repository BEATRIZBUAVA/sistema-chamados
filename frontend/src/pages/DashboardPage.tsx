import { useMemo } from 'react';
import { useNavigate } from 'react-router-dom';
import { useTickets } from '../hooks/useTickets';
import { TicketTable } from '../components/ticket/TicketTable';

const SLA_RISK_WINDOW_MS = 2 * 60 * 60 * 1000;

function isSameDay(a: Date, b: Date): boolean {
  return a.getFullYear() === b.getFullYear() && a.getMonth() === b.getMonth() && a.getDate() === b.getDate();
}

export function DashboardPage() {
  const { tickets, loading, error } = useTickets();
  const navigate = useNavigate();

  const today = new Date();
  const dateLabel = new Intl.DateTimeFormat('pt-BR', {
    weekday: 'long',
    day: 'numeric',
    month: 'long',
  })
    .format(today)
    .toUpperCase();

  const stats = useMemo(() => {
    const now = Date.now();
    const open = tickets.filter((t) => t.status === 'OPEN').length;
    const inProgress = tickets.filter((t) => t.status === 'IN_PROGRESS').length;
    const resolvedToday = tickets.filter(
      (t) => t.status === 'RESOLVED' && isSameDay(new Date(t.updatedAt), today),
    ).length;
    const slaAtRisk = tickets.filter((t) => {
      if (t.status !== 'OPEN' && t.status !== 'IN_PROGRESS') return false;
      if (!t.dueDate) return false;
      return new Date(t.dueDate).getTime() - now < SLA_RISK_WINDOW_MS;
    }).length;
    return { open, inProgress, resolvedToday, slaAtRisk };
  }, [tickets, today]);

  const recentTickets = useMemo(
    () =>
      [...tickets]
        .sort((a, b) => new Date(b.updatedAt).getTime() - new Date(a.updatedAt).getTime())
        .slice(0, 5),
    [tickets],
  );

  return (
    <div className="page">
      <div className="page-header">
        <div>
          <p className="page-eyebrow">{dateLabel}</p>
          <h1 className="page-title">Painel de suporte</h1>
        </div>
        <button className="btn" onClick={() => navigate('/tickets/new')}>
          + Novo chamado
        </button>
      </div>

      {loading && <p>Carregando...</p>}
      {error && <p className="error-text">{error}</p>}

      {!loading && (
        <>
          <div className="stat-grid">
            <div className="card frame stat-card">
              <p className="stat-label">Abertos</p>
              <p className="stat-value">{stats.open}</p>
            </div>
            <div className="card frame stat-card">
              <p className="stat-label">Em andamento</p>
              <p className="stat-value">{stats.inProgress}</p>
            </div>
            <div className="card frame stat-card">
              <p className="stat-label">Resolvidos hoje</p>
              <p className="stat-value">{stats.resolvedToday}</p>
            </div>
            <div className="card frame stat-card">
              <p className="stat-label">SLA em risco</p>
              <p className="stat-value">{stats.slaAtRisk}</p>
            </div>
          </div>

          <h3>Chamados recentes</h3>
          <div className="card frame">
            <TicketTable tickets={recentTickets} compact />
          </div>
        </>
      )}
    </div>
  );
}
