import { useNavigate } from 'react-router-dom';
import { ticketsApi, type CreateTicketPayload } from '../api/ticketsApi';
import { TicketForm } from '../components/ticket/TicketForm';

export function CreateTicketPage() {
  const navigate = useNavigate();

  async function handleSubmit(values: CreateTicketPayload) {
    const ticket = await ticketsApi.create(values);
    navigate(`/tickets/${ticket.id}`);
  }

  return (
    <div className="page" style={{ maxWidth: '520px' }}>
      <h1 className="page-title" style={{ marginBottom: '1rem' }}>
        Abrir novo chamado
      </h1>
      <TicketForm onSubmit={handleSubmit} />
    </div>
  );
}
