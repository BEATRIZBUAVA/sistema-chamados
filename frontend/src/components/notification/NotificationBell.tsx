import { useState } from 'react';
import { useNotifications } from '../../hooks/useNotifications';
import { NotificationList } from './NotificationList';

export function NotificationBell() {
  const { notifications, unreadCount, markAsRead } = useNotifications();
  const [open, setOpen] = useState(false);

  return (
    <div style={{ position: 'relative' }}>
      <button className="btn secondary" onClick={() => setOpen((prev) => !prev)}>
        Notificacoes {unreadCount > 0 && `(${unreadCount})`}
      </button>
      {open && (
        <div
          className="card"
          style={{ position: 'absolute', right: 0, top: '2.5rem', width: '320px', zIndex: 10 }}
        >
          <NotificationList notifications={notifications} onMarkAsRead={markAsRead} />
        </div>
      )}
    </div>
  );
}
