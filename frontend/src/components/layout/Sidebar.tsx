import { NavLink } from 'react-router-dom';
import { useAuth } from '../../auth/useAuth';
import { useTickets } from '../../hooks/useTickets';
import { useNotifications } from '../../hooks/useNotifications';
import { BellIcon, GridIcon, HeadsetIcon, ListIcon, PlusIcon } from '../common/icons';

function initials(name: string): string {
  const parts = name.trim().split(/\s+/);
  const first = parts[0]?.[0] ?? '';
  const last = parts.length > 1 ? parts[parts.length - 1][0] : '';
  return (first + last).toUpperCase();
}

function navItemClass({ isActive }: { isActive: boolean }): string {
  return `sidebar-nav-item${isActive ? ' active' : ''}`;
}

export function Sidebar() {
  const { user, logout } = useAuth();
  const { tickets } = useTickets();
  const { unreadCount } = useNotifications();

  if (!user) return null;

  return (
    <aside className="sidebar">
      <div className="sidebar-logo">
        <HeadsetIcon />
        <span>Suporte TI</span>
      </div>

      <nav className="sidebar-nav">
        <NavLink to="/dashboard" className={navItemClass}>
          <GridIcon width={16} height={16} />
          Painel
        </NavLink>
        <NavLink to="/tickets" className={navItemClass}>
          <ListIcon width={16} height={16} />
          Chamados
          <span className="count">{tickets.length}</span>
        </NavLink>
        <NavLink to="/tickets/new" className={navItemClass}>
          <PlusIcon width={16} height={16} />
          Novo chamado
        </NavLink>
        <NavLink to="/notifications" className={navItemClass}>
          <BellIcon width={16} height={16} />
          Notificacoes
          {unreadCount > 0 && <span className="count">{unreadCount}</span>}
        </NavLink>
      </nav>

      <div className="sidebar-footer">
        <div className="avatar-circle">{initials(user.name)}</div>
        <div>
          <div className="sidebar-user-name">{user.name}</div>
          <button className="sidebar-user-logout" onClick={logout}>
            Sair
          </button>
        </div>
      </div>
    </aside>
  );
}
