import { useState, type FormEvent } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../auth/useAuth';
import { HeadsetIcon } from '../components/common/icons';
import type { UserRole } from '../types/User';

const ROLES: UserRole[] = ['CLIENT', 'TECHNICIAN', 'ADMIN'];

export function RegisterPage() {
  const { register } = useAuth();
  const navigate = useNavigate();
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [role, setRole] = useState<UserRole>('CLIENT');
  const [error, setError] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);

  async function handleSubmit(event: FormEvent) {
    event.preventDefault();
    setSubmitting(true);
    setError(null);
    try {
      await register(name, email, password, role);
      navigate('/dashboard');
    } catch {
      setError('Nao foi possivel completar o cadastro. Verifique os dados.');
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <div className="page" style={{ maxWidth: '420px', paddingTop: '4rem' }}>
      <div className="card frame">
        <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', fontWeight: 800, fontSize: '1.1rem' }}>
          <HeadsetIcon />
          Suporte TI
        </div>
        <p style={{ color: 'var(--color-muted)', marginTop: '0.75rem' }}>Crie sua conta de agente.</p>

        <form onSubmit={handleSubmit} style={{ marginTop: '1.25rem' }}>
          <div className="field">
            <label htmlFor="name">Nome</label>
            <input id="name" value={name} onChange={(e) => setName(e.target.value)} required />
          </div>
          <div className="field">
            <label htmlFor="email">E-mail</label>
            <input id="email" type="email" value={email} onChange={(e) => setEmail(e.target.value)} required />
          </div>
          <div className="field">
            <label htmlFor="password">Senha</label>
            <input
              id="password"
              type="password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              minLength={6}
              required
            />
          </div>
          <div className="field">
            <label htmlFor="role">Perfil</label>
            <select id="role" value={role} onChange={(e) => setRole(e.target.value as UserRole)}>
              {ROLES.map((r) => (
                <option key={r} value={r}>
                  {r}
                </option>
              ))}
            </select>
          </div>
          {error && <p className="error-text">{error}</p>}
          <button type="submit" className="btn" style={{ width: '100%' }} disabled={submitting}>
            {submitting ? 'Enviando...' : 'Cadastrar'}
          </button>
        </form>
      </div>
      <p style={{ textAlign: 'center', marginTop: '1rem' }}>
        Ja tem conta? <Link to="/login">Entrar</Link>
      </p>
    </div>
  );
}
