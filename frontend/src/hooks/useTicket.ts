import { useCallback, useEffect, useState } from 'react';
import { ticketsApi } from '../api/ticketsApi';
import type { Ticket } from '../types/Ticket';

export function useTicket(id: string | undefined) {
  const [ticket, setTicket] = useState<Ticket | null>(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  const reload = useCallback(async () => {
    if (!id) {
      return;
    }
    setLoading(true);
    setError(null);
    try {
      setTicket(await ticketsApi.getById(id));
    } catch {
      setError('Nao foi possivel carregar o chamado');
    } finally {
      setLoading(false);
    }
  }, [id]);

  useEffect(() => {
    reload();
  }, [reload]);

  return { ticket, loading, error, reload };
}
