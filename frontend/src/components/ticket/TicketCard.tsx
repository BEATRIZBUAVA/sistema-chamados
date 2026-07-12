import { Link } from 'react-router-dom';
import type { Ticket } from '../../types/Ticket';
import { TicketStatusBadge } from './TicketStatusBadge';
import { TicketPriorityBadge } from './TicketPriorityBadge';

export function TicketCard({ ticket }: { ticket: Ticket }) {
  return (
    <Link to={`/tickets/${ticket.id}`} className="card" style={{ display: 'block', textDecoration: 'none', color: 'inherit' }}>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <strong>{ticket.title}</strong>
        <div style={{ display: 'flex', gap: '0.4rem' }}>
          <TicketPriorityBadge priority={ticket.priority} />
          <TicketStatusBadge status={ticket.status} />
        </div>
      </div>
      <p style={{ color: 'var(--color-muted)', fontSize: '0.85rem', margin: '0.4rem 0 0' }}>
        {ticket.category} - criado em {new Date(ticket.createdAt).toLocaleString()}
      </p>
    </Link>
  );
}
