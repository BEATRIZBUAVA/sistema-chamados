import { httpClient } from './httpClient';
import type { User, UserRole } from '../types/User';

export interface AuthResponse {
  token: string;
  user: User;
}

export const authApi = {
  async login(email: string, password: string): Promise<AuthResponse> {
    const { data } = await httpClient.post<AuthResponse>('/auth/login', { email, password });
    return data;
  },
  async register(name: string, email: string, password: string, role: UserRole): Promise<AuthResponse> {
    const { data } = await httpClient.post<AuthResponse>('/auth/register', { name, email, password, role });
    return data;
  },
};
