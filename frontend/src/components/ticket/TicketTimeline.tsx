import type { Comment } from '../../types/Ticket';

export function TicketTimeline({ comments }: { comments: Comment[] }) {
  if (comments.length === 0) {
    return <p style={{ color: 'var(--color-muted)' }}>Nenhum comentario ainda.</p>;
  }

  return (
    <div className="timeline">
      {comments.map((comment) => (
        <div key={comment.id} className={`timeline-item ${comment.type === 'SYSTEM_EVENT' ? 'system' : ''}`}>
          {comment.type === 'USER_MESSAGE' && (
            <div style={{ fontSize: '0.8rem', color: 'var(--color-muted)' }}>{comment.authorRole}</div>
          )}
          <div>{comment.text}</div>
          <div style={{ fontSize: '0.75rem', color: 'var(--color-muted)' }}>
            {new Date(comment.createdAt).toLocaleString()}
          </div>
        </div>
      ))}
    </div>
  );
}
