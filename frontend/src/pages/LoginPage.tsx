import { useState, type FormEvent } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../auth/useAuth';
import { HeadsetIcon } from '../components/common/icons';

export function LoginPage() {
  const { login } = useAuth();
  const navigate = useNavigate();
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);

  async function handleSubmit(event: FormEvent) {
    event.preventDefault();
    setSubmitting(true);
    setError(null);
    try {
      await login(email, password);
      navigate('/dashboard');
    } catch {
      setError('Email ou senha invalidos');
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
        <p style={{ color: 'var(--color-muted)', marginTop: '0.75rem' }}>
          Entre com sua conta de agente para acessar a fila de chamados.
        </p>

        <form onSubmit={handleSubmit} style={{ marginTop: '1.25rem' }}>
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
              required
            />
          </div>
          <div style={{ textAlign: 'right', marginBottom: '1rem' }}>
            <a href="#" onClick={(e) => e.preventDefault()} style={{ fontSize: '0.85rem' }}>
              Esqueci minha senha
            </a>
          </div>
          {error && <p className="error-text">{error}</p>}
          <button type="submit" className="btn" style={{ width: '100%' }} disabled={submitting}>
            {submitting ? 'Entrando...' : 'Entrar'}
          </button>
        </form>

        <p style={{ textAlign: 'center', color: 'var(--color-muted)', fontSize: '0.8rem', marginTop: '1.25rem' }}>
          Acesso restrito a equipe de suporte tecnico
        </p>
      </div>
      <p style={{ textAlign: 'center', marginTop: '1rem' }}>
        Nao tem conta? <Link to="/register">Cadastre-se</Link>
      </p>
    </div>
  );
}
