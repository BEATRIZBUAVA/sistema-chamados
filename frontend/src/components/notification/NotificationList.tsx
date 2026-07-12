import type { Notification } from '../../types/Notification';

interface NotificationListProps {
  notifications: Notification[];
  onMarkAsRead: (id: string) => void;
}

export function NotificationList({ notifications, onMarkAsRead }: NotificationListProps) {
  if (notifications.length === 0) {
    return <p style={{ color: 'var(--color-muted)', fontSize: '0.85rem' }}>Sem notificacoes por aqui.</p>;
  }

  return (
    <div style={{ display: 'flex', flexDirection: 'column', gap: '0.5rem', textAlign: 'left' }}>
      {notifications.map((notification) => (
        <div
          key={notification.id}
          style={{
            fontSize: '0.85rem',
            fontWeight: notification.read ? 400 : 700,
            cursor: notification.read ? 'default' : 'pointer',
          }}
          onClick={() => !notification.read && onMarkAsRead(notification.id)}
        >
          {notification.message}
        </div>
      ))}
    </div>
  );
}
