import { createContext, useCallback, useMemo, useState, type ReactNode } from 'react';
import { authApi } from '../api/authApi';
import { tokenStorage } from './tokenStorage';
import type { User, UserRole } from '../types/User';

interface AuthContextValue {
  user: User | null;
  isAuthenticated: boolean;
  login: (email: string, password: string) => Promise<void>;
  register: (name: string, email: string, password: string, role: UserRole) => Promise<void>;
  logout: () => void;
}

const STORED_USER_KEY = 'chamados.user';

// eslint-disable-next-line react-refresh/only-export-components
export const AuthContext = createContext<AuthContextValue | undefined>(undefined);

function loadStoredUser(): User | null {
  const raw = localStorage.getItem(STORED_USER_KEY);
  return raw ? (JSON.parse(raw) as User) : null;
}

export function AuthProvider({ children }: { children: ReactNode }) {
  const [user, setUser] = useState<User | null>(loadStoredUser());

  const persist = useCallback((token: string, nextUser: User) => {
    tokenStorage.set(token);
    localStorage.setItem(STORED_USER_KEY, JSON.stringify(nextUser));
    setUser(nextUser);
  }, []);

  const login = useCallback(
    async (email: string, password: string) => {
      const result = await authApi.login(email, password);
      persist(result.token, result.user);
    },
    [persist],
  );

  const register = useCallback(
    async (name: string, email: string, password: string, role: UserRole) => {
      const result = await authApi.register(name, email, password, role);
      persist(result.token, result.user);
    },
    [persist],
  );

  const logout = useCallback(() => {
    tokenStorage.clear();
    localStorage.removeItem(STORED_USER_KEY);
    setUser(null);
  }, []);

  const value = useMemo(
    () => ({ user, isAuthenticated: user !== null, login, register, logout }),
    [user, login, register, logout],
  );

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}
