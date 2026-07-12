import { useMemo, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useTickets } from '../hooks/useTickets';
import { TicketTable } from '../components/ticket/TicketTable';
import type { TicketStatus } from '../types/Ticket';

const TABS: { label: string; status: TicketStatus | 'ALL' }[] = [
  { label: 'Todos', status: 'ALL' },
  { label: 'Aberto', status: 'OPEN' },
  { label: 'Andamento', status: 'IN_PROGRESS' },
  { label: 'Resolvido', status: 'RESOLVED' },
  { label: 'Fechado', status: 'CLOSED' },
];

export function TicketListPage() {
  const { tickets, loading, error } = useTickets();
  const navigate = useNavigate();
  const [activeTab, setActiveTab] = useState<TicketStatus | 'ALL'>('ALL');
  const [search, setSearch] = useState('');

  const filteredTickets = useMemo(() => {
    const term = search.trim().toLowerCase();
    return tickets.filter((ticket) => {
      const matchesTab = activeTab === 'ALL' || ticket.status === activeTab;
      const matchesSearch =
        term.length === 0 ||
        ticket.title.toLowerCase().includes(term) ||
        ticket.requesterName.toLowerCase().includes(term);
      return matchesTab && matchesSearch;
    });
  }, [tickets, activeTab, search]);

  return (
    <div className="page">
      <div className="page-header">
        <h1 className="page-title">Chamados</h1>
        <button className="btn" onClick={() => navigate('/tickets/new')}>
          + Novo chamado
        </button>
      </div>

      <div className="table-toolbar">
        <div className="tabs">
          {TABS.map((tab) => (
            <button
              key={tab.status}
              className={`tab${activeTab === tab.status ? ' active' : ''}`}
              onClick={() => setActiveTab(tab.status)}
            >
              {tab.label}
            </button>
          ))}
        </div>
        <input
          placeholder="Buscar por assunto ou solicitante"
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />
      </div>

      {loading && <p>Carregando...</p>}
      {error && <p className="error-text">{error}</p>}
      {!loading && (
        <div className="card frame">
          <TicketTable tickets={filteredTickets} />
        </div>
      )}
    </div>
  );
}
