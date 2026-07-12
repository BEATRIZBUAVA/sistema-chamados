import { useNotifications } from '../hooks/useNotifications';
import { NotificationList } from '../components/notification/NotificationList';

export function NotificationsPage() {
  const { notifications, loading, markAsRead } = useNotifications();

  return (
    <div className="page">
      <h2>Notificacoes</h2>
      {loading ? <p>Carregando...</p> : <NotificationList notifications={notifications} onMarkAsRead={markAsRead} />}
    </div>
  );
}
