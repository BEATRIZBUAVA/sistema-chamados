const TOKEN_KEY = 'chamados.token';

/**
 * Kept behind a small module instead of scattering localStorage calls, so swapping the
 * storage mechanism (e.g. to an httpOnly cookie set by the backend) touches one file.
 */
export const tokenStorage = {
  get(): string | null {
    return localStorage.getItem(TOKEN_KEY);
  },
  set(token: string): void {
    localStorage.setItem(TOKEN_KEY, token);
  },
  clear(): void {
    localStorage.removeItem(TOKEN_KEY);
  },
};
