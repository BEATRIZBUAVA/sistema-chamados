import type { TicketPriority } from '../../types/Ticket';

const LABELS: Record<TicketPriority, string> = {
  LOW: 'Baixa',
  MEDIUM: 'Media',
  HIGH: 'Alta',
  URGENT: 'Urgente',
};

export function TicketPriorityBadge({ priority }: { priority: TicketPriority }) {
  return <span className={`badge-outline priority-${priority.toLowerCase()}`}>{LABELS[priority]}</span>;
}
