import { useNotifications } from '../hooks/useNotifications';
import { NotificationList } from '../components/notification/NotificationList';

export function NotificationsPage() {
  const { notifications, loading, markAsRead } = useNotifications();

  return (
    <div className="page">
      <h1 className="page-title" style={{ marginBottom: '1rem' }}>
        Notificacoes
      </h1>
      <div className="card frame">
        {loading ? <p>Carregando...</p> : <NotificationList notifications={notifications} onMarkAsRead={markAsRead} />}
      </div>
    </div>
  );
}
