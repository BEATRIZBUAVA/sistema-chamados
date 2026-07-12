import type { TicketStatus } from '../../types/Ticket';

const LABELS: Record<TicketStatus, string> = {
  OPEN: 'Aberto',
  IN_PROGRESS: 'Em andamento',
  RESOLVED: 'Resolvido',
  CLOSED: 'Fechado',
};

export function TicketStatusBadge({ status }: { status: TicketStatus }) {
  return <span className={`badge-outline status-${status.toLowerCase()}`}>{LABELS[status]}</span>;
}
