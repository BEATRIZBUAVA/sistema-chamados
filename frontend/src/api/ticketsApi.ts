import { httpClient } from './httpClient';
import type { Ticket, TicketCategory, TicketPriority } from '../types/Ticket';

export interface CreateTicketPayload {
  title: string;
  description: string;
  priority: TicketPriority;
  category: TicketCategory;
}

export const ticketsApi = {
  async list(): Promise<Ticket[]> {
    const { data } = await httpClient.get<Ticket[]>('/tickets');
    return data;
  },
  async getById(id: string): Promise<Ticket> {
    const { data } = await httpClient.get<Ticket>(`/tickets/${id}`);
    return data;
  },
  async create(payload: CreateTicketPayload): Promise<Ticket> {
    const { data } = await httpClient.post<Ticket>('/tickets', payload);
    return data;
  },
  async start(id: string): Promise<Ticket> {
    const { data } = await httpClient.patch<Ticket>(`/tickets/${id}/start`);
    return data;
  },
  async resolve(id: string): Promise<Ticket> {
    const { data } = await httpClient.patch<Ticket>(`/tickets/${id}/resolve`);
    return data;
  },
  async reopen(id: string): Promise<Ticket> {
    const { data } = await httpClient.patch<Ticket>(`/tickets/${id}/reopen`);
    return data;
  },
  async close(id: string): Promise<Ticket> {
    const { data } = await httpClient.patch<Ticket>(`/tickets/${id}/close`);
    return data;
  },
  async assign(id: string, technicianId: string): Promise<Ticket> {
    const { data } = await httpClient.patch<Ticket>(`/tickets/${id}/assign`, { technicianId });
    return data;
  },
};
