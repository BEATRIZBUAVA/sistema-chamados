import { useCallback, useEffect, useState } from 'react';
import { ticketsApi } from '../api/ticketsApi';
import type { Ticket } from '../types/Ticket';

export function useTickets() {
  const [tickets, setTickets] = useState<Ticket[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  const reload = useCallback(async () => {
    setLoading(true);
    setError(null);
    try {
      setTickets(await ticketsApi.list());
    } catch {
      setError('Nao foi possivel carregar os chamados');
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    reload();
  }, [reload]);

  return { tickets, loading, error, reload };
}
