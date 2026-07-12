import { useCallback, useEffect, useState } from 'react';
import { notificationsApi } from '../api/notificationsApi';
import type { Notification } from '../types/Notification';

export function useNotifications() {
  const [notifications, setNotifications] = useState<Notification[]>([]);
  const [loading, setLoading] = useState(true);

  const reload = useCallback(async () => {
    setLoading(true);
    try {
      setNotifications(await notificationsApi.list());
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    reload();
  }, [reload]);

  const markAsRead = useCallback(async (id: string) => {
    const updated = await notificationsApi.markAsRead(id);
    setNotifications((prev) => prev.map((n) => (n.id === id ? updated : n)));
  }, []);

  const unreadCount = notifications.filter((n) => !n.read).length;

  return { notifications, loading, reload, markAsRead, unreadCount };
}
