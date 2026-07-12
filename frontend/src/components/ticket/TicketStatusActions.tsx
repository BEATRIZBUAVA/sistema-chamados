import type { Ticket } from '../../types/Ticket';
import type { UserRole } from '../../types/User';

interface TicketStatusActionsProps {
  ticket: Ticket;
  role: UserRole;
  onStart: () => void;
  onResolve: () => void;
  onReopen: () => void;
  onClose: () => void;
}

/**
 * Mirrors (loosely) the backend's TicketState rules so users only see actions that are
 * plausibly valid - the backend remains the source of truth and re-validates everything.
 */
export function TicketStatusActions({ ticket, role, onStart, onResolve, onReopen, onClose }: TicketStatusActionsProps) {
  const isStaff = role === 'TECHNICIAN' || role === 'ADMIN';
  const isAdmin = role === 'ADMIN';

  const actions: { label: string; onClick: () => void; danger?: boolean }[] = [];

  if (ticket.status === 'OPEN') {
    if (isStaff) actions.push({ label: 'Iniciar atendimento', onClick: onStart });
    if (isAdmin) actions.push({ label: 'Fechar', onClick: onClose, danger: true });
  } else if (ticket.status === 'IN_PROGRESS') {
    if (isStaff) actions.push({ label: 'Marcar como resolvido', onClick: onResolve });
    if (isAdmin) actions.push({ label: 'Fechar', onClick: onClose, danger: true });
  } else if (ticket.status === 'RESOLVED') {
    actions.push({ label: 'Reabrir', onClick: onReopen });
    actions.push({ label: 'Fechar', onClick: onClose });
  }

  if (actions.length === 0) {
    return null;
  }

  return (
    <div className="actions-row">
      {actions.map((action) => (
        <button
          key={action.label}
          className={`btn ${action.danger ? 'danger' : ''}`}
          onClick={action.onClick}
        >
          {action.label}
        </button>
      ))}
    </div>
  );
}
