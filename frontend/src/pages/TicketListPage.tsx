import { useTickets } from '../hooks/useTickets';
import { TicketCard } from '../components/ticket/TicketCard';

export function TicketListPage() {
  const { tickets, loading, error } = useTickets();

  return (
    <div className="page">
      <h2>Chamados</h2>
      {loading && <p>Carregando...</p>}
      {error && <p className="error-text">{error}</p>}
      {!loading && tickets.length === 0 && <p>Nenhum chamado encontrado.</p>}
      {tickets.map((ticket) => (
        <TicketCard key={ticket.id} ticket={ticket} />
      ))}
    </div>
  );
}
