import { MessageSquare } from "lucide-react";

export const AuthWrapper = ({ children, title, subtitle }) => (
  <div className="min-h-screen w-full flex items-center justify-center p-4">
    <div className="w-full max-w-md bg-[rgba(45,45,45,0.7)] backdrop-blur-xl p-8 rounded-2xl border border-white/10 shadow-2xl">
      <div className="text-center mb-8">
        <div className="bg-white/10 w-16 h-16 rounded-2xl flex items-center justify-center mx-auto mb-4">
          <MessageSquare size={32} className="text-white" />
        </div>
        <h1 className="text-2xl font-bold text-white">{title}</h1>
        <p className="text-sm opacity-50">{subtitle}</p>
      </div>
      {children}
    </div>
  </div>
);
