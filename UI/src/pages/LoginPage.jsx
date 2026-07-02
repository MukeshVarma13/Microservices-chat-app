import { useNavigate, Link } from "react-router";
import { AuthWrapper } from "../components/AuthWrapper";

const LoginPage = () => {
  const navigate = useNavigate();

  const handleLogin = (e) => {
    e.preventDefault();
    navigate("/chat"); // Redirect to chat after "login"
  };

  return (
    <AuthWrapper title="Welcome Back" subtitle="Please enter your details">
      <form onSubmit={handleLogin} className="space-y-4">
        <div className="space-y-1">
          <label className="text-[10px] uppercase tracking-widest opacity-50 ml-1">
            Email
          </label>
          <input
            type="email"
            required
            className="w-full bg-black/20 border border-white/10 rounded-lg p-3 text-sm outline-none focus:border-white/30"
            placeholder="jason@example.com"
          />
        </div>
        <div className="space-y-1">
          <label className="text-[10px] uppercase tracking-widest opacity-50 ml-1">
            Password
          </label>
          <input
            type="password"
            required
            className="w-full bg-black/20 border border-white/10 rounded-lg p-3 text-sm outline-none focus:border-white/30"
            placeholder="••••••••"
          />
        </div>
        <button
          type="submit"
          className="w-full bg-white/10 hover:bg-white/20 text-white font-semibold py-3 rounded-lg mt-2 transition border border-white/5"
        >
          Log In
        </button>
      </form>
      <p className="mt-6 text-center text-xs opacity-50">
        New here?{" "}
        <Link to="/signup" className="text-white hover:underline">
          Create an account
        </Link>
      </p>
    </AuthWrapper>
  );
};

export default LoginPage;
