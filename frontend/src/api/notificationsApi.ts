import { httpClient } from './httpClient';
import type { Notification } from '../types/Notification';

export const notificationsApi = {
  async list(): Promise<Notification[]> {
    const { data } = await httpClient.get<Notification[]>('/notifications');
    return data;
  },
  async markAsRead(id: string): Promise<Notification> {
    const { data } = await httpClient.patch<Notification>(`/notifications/${id}/read`);
    return data;
  },
};
