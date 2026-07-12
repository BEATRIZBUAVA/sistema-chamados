import { useState, type FormEvent } from 'react';
import type { TicketCategory, TicketPriority } from '../../types/Ticket';

interface TicketFormProps {
  onSubmit: (values: { title: string; description: string; priority: TicketPriority; category: TicketCategory }) => Promise<void>;
}

const PRIORITIES: TicketPriority[] = ['LOW', 'MEDIUM', 'HIGH', 'URGENT'];
const CATEGORIES: TicketCategory[] = ['HARDWARE', 'SOFTWARE', 'NETWORK', 'ACCESS', 'OTHER'];

export function TicketForm({ onSubmit }: TicketFormProps) {
  const [title, setTitle] = useState('');
  const [description, setDescription] = useState('');
  const [priority, setPriority] = useState<TicketPriority>('MEDIUM');
  const [category, setCategory] = useState<TicketCategory>('OTHER');
  const [submitting, setSubmitting] = useState(false);
  const [error, setError] = useState<string | null>(null);

  async function handleSubmit(event: FormEvent) {
    event.preventDefault();
    setSubmitting(true);
    setError(null);
    try {
      await onSubmit({ title, description, priority, category });
    } catch {
      setError('Nao foi possivel abrir o chamado. Verifique os dados.');
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <form onSubmit={handleSubmit} className="card frame">
      <div className="field">
        <label htmlFor="title">Titulo</label>
        <input id="title" value={title} onChange={(e) => setTitle(e.target.value)} required minLength={3} />
      </div>
      <div className="field">
        <label htmlFor="description">Descricao</label>
        <textarea id="description" rows={4} value={description} onChange={(e) => setDescription(e.target.value)} required />
      </div>
      <div className="field">
        <label htmlFor="priority">Prioridade</label>
        <select id="priority" value={priority} onChange={(e) => setPriority(e.target.value as TicketPriority)}>
          {PRIORITIES.map((p) => (
            <option key={p} value={p}>
              {p}
            </option>
          ))}
        </select>
      </div>
      <div className="field">
        <label htmlFor="category">Categoria</label>
        <select id="category" value={category} onChange={(e) => setCategory(e.target.value as TicketCategory)}>
          {CATEGORIES.map((c) => (
            <option key={c} value={c}>
              {c}
            </option>
          ))}
        </select>
      </div>
      {error && <p className="error-text">{error}</p>}
      <button type="submit" className="btn" disabled={submitting}>
        {submitting ? 'Enviando...' : 'Abrir chamado'}
      </button>
    </form>
  );
}
