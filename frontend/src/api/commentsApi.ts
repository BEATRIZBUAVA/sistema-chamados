import { httpClient } from './httpClient';
import type { Ticket } from '../types/Ticket';

export const commentsApi = {
  async add(ticketId: string, text: string): Promise<Ticket> {
    const { data } = await httpClient.post<Ticket>(`/tickets/${ticketId}/comments`, { text });
    return data;
  },
};
