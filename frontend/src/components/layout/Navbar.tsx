import { Link } from 'react-router-dom';
import { useAuth } from '../../auth/useAuth';
import { NotificationBell } from '../notification/NotificationBell';

export function Navbar() {
  const { user, logout, isAuthenticated } = useAuth();

  return (
    <header className="navbar">
      <Link to="/tickets" style={{ fontWeight: 700, textDecoration: 'none' }}>
        Sistema de Chamados
      </Link>
      {isAuthenticated && user && (
        <nav>
          <Link to="/tickets">Chamados</Link>
          <Link to="/tickets/new">Abrir chamado</Link>
          <NotificationBell />
          <span style={{ color: 'var(--color-muted)', fontSize: '0.85rem' }}>
            {user.name} ({user.role})
          </span>
          <button className="btn secondary" onClick={logout}>
            Sair
          </button>
        </nav>
      )}
    </header>
  );
}
