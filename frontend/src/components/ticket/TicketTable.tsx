import { useNavigate } from 'react-router-dom';
import type { Ticket } from '../../types/Ticket';
import { TicketStatusBadge } from './TicketStatusBadge';
import { TicketPriorityBadge } from './TicketPriorityBadge';

interface TicketTableProps {
  tickets: Ticket[];
  compact?: boolean;
}

function shortId(id: string): string {
  return `TK-${id.slice(0, 6).toUpperCase()}`;
}

export function TicketTable({ tickets, compact = false }: TicketTableProps) {
  const navigate = useNavigate();

  if (tickets.length === 0) {
    return <p className="table-empty">Nenhum chamado encontrado.</p>;
  }

  return (
    <div className="table-wrap">
      <table className="table">
        <thead>
          <tr>
            <th>ID</th>
            <th>Assunto</th>
            <th>Solicitante</th>
            {!compact && <th>Categoria</th>}
            <th>Prioridade</th>
            <th>Status</th>
            {!compact && <th>Agente</th>}
            <th>Atualizado</th>
          </tr>
        </thead>
        <tbody>
          {tickets.map((ticket) => (
            <tr key={ticket.id} onClick={() => navigate(`/tickets/${ticket.id}`)}>
              <td>{shortId(ticket.id)}</td>
              <td>{ticket.title}</td>
              <td>{ticket.requesterName}</td>
              {!compact && <td>{ticket.category}</td>}
              <td>
                <TicketPriorityBadge priority={ticket.priority} />
              </td>
              <td>
                <TicketStatusBadge status={ticket.status} />
              </td>
              {!compact && <td>{ticket.assigneeName ?? '-'}</td>}
              <td>{new Date(ticket.updatedAt).toLocaleString()}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
