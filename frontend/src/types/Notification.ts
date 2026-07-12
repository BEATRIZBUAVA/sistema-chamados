export type NotificationType = 'TICKET_CREATED' | 'STATUS_CHANGED' | 'NEW_COMMENT' | 'ASSIGNED';

export interface Notification {
  id: string;
  type: NotificationType;
  message: string;
  relatedTicketId: string;
  read: boolean;
  createdAt: string;
}
