import { useState, type FormEvent } from 'react';
import { useParams } from 'react-router-dom';
import { useTicket } from '../hooks/useTicket';
import { useAuth } from '../auth/useAuth';
import { ticketsApi } from '../api/ticketsApi';
import { commentsApi } from '../api/commentsApi';
import { TicketStatusBadge } from '../components/ticket/TicketStatusBadge';
import { TicketPriorityBadge } from '../components/ticket/TicketPriorityBadge';
import { TicketStatusActions } from '../components/ticket/TicketStatusActions';
import { TicketTimeline } from '../components/ticket/TicketTimeline';

export function TicketDetailPage() {
  const { id } = useParams<{ id: string }>();
  const { ticket, loading, error, reload } = useTicket(id);
  const { user } = useAuth();
  const [commentText, setCommentText] = useState('');
  const [submittingComment, setSubmittingComment] = useState(false);

  if (loading) return <div className="page">Carregando...</div>;
  if (error || !ticket) return <div className="page error-text">{error ?? 'Chamado nao encontrado'}</div>;

  async function handleCommentSubmit(event: FormEvent) {
    event.preventDefault();
    if (!ticket || !commentText.trim()) return;
    setSubmittingComment(true);
    try {
      await commentsApi.add(ticket.id, commentText);
      setCommentText('');
      await reload();
    } finally {
      setSubmittingComment(false);
    }
  }

  async function runAction(action: (id: string) => Promise<unknown>) {
    if (!ticket) return;
    await action(ticket.id);
    await reload();
  }

  return (
    <div className="page">
      <div className="card frame">
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
          <h2 style={{ margin: 0 }}>{ticket.title}</h2>
          <div style={{ display: 'flex', gap: '0.4rem' }}>
            <TicketPriorityBadge priority={ticket.priority} />
            <TicketStatusBadge status={ticket.status} />
          </div>
        </div>
        <p>{ticket.description}</p>
        <p style={{ fontSize: '0.8rem', color: 'var(--color-muted)' }}>
          Categoria: {ticket.category} - Solicitante: {ticket.requesterName}
          {ticket.assigneeName && ` - Agente: ${ticket.assigneeName}`}
          {ticket.dueDate && ` - Prazo: ${new Date(ticket.dueDate).toLocaleString()}`}
        </p>

        {user && (
          <TicketStatusActions
            ticket={ticket}
            role={user.role}
            onStart={() => runAction(ticketsApi.start)}
            onResolve={() => runAction(ticketsApi.resolve)}
            onReopen={() => runAction(ticketsApi.reopen)}
            onClose={() => runAction(ticketsApi.close)}
          />
        )}
      </div>

      <div className="card frame">
        <h3>Historico</h3>
        <TicketTimeline comments={ticket.comments} />

        {ticket.status !== 'CLOSED' && (
          <form onSubmit={handleCommentSubmit} style={{ marginTop: '1rem' }}>
            <div className="field">
              <label htmlFor="comment">Novo comentario</label>
              <textarea
                id="comment"
                rows={3}
                value={commentText}
                onChange={(e) => setCommentText(e.target.value)}
                required
              />
            </div>
            <button type="submit" className="btn" disabled={submittingComment}>
              {submittingComment ? 'Enviando...' : 'Comentar'}
            </button>
          </form>
        )}
      </div>
    </div>
  );
}
