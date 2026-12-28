import { useState } from 'react';
import './App.css';

function App() {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');

  const handleLogin = (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    alert('Login functionality will be connected to the backend soon!');
  };

  return (
    <div className="login-container">
      <div className="login-card">

        <div className="brand">
          <div className="brand-icon">A</div>
          <h1>AdmitFlow</h1>
        </div>

        <p className="subtitle">Diploma Admissions Portal</p>

        <div className="welcome">
          <h2>Welcome Back!</h2>
          <p>Sign in to continue to your dashboard.</p>
        </div>

        <form onSubmit={handleLogin}>
          <label>Email Address</label>
          <input
            type="email"
            placeholder="Enter your email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
          />

          <label>Password</label>
          <input
            type="password"
            placeholder="Enter your password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />

          <button type="submit">Sign In</button>
        </form>

        <div className="footer">
          <p>Deccan Institute of Polytechnic, Pune</p>
          <span>Powered by AdmitFlow</span>
        </div>

      </div>
    </div>
  );
}

export default App;