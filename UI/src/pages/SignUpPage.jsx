import React from "react";
import { AuthWrapper } from "../components/AuthWrapper";

const SignUpPage = () => {
  return (
    <AuthWrapper
      title="Join Simple Chat"
      subtitle="Create your profile to start chatting"
    >
      <form className="space-y-4">
        <div className="flex gap-4">
          <div className="space-y-1 flex-1">
            <label className="text-[10px] uppercase tracking-widest opacity-50 ml-1">
              First Name
            </label>
            <input
              type="text"
              className="w-full bg-black/20 border border-white/10 rounded-lg p-3 text-sm outline-none"
              placeholder="Jason"
            />
          </div>
          <div className="space-y-1 flex-1">
            <label className="text-[10px] uppercase tracking-widest opacity-50 ml-1">
              Last Name
            </label>
            <input
              type="text"
              className="w-full bg-black/20 border border-white/10 rounded-lg p-3 text-sm outline-none"
              placeholder="Davidson"
            />
          </div>
        </div>
        <div className="space-y-1">
          <label className="text-[10px] uppercase tracking-widest opacity-50 ml-1">
            Email
          </label>
          <input
            type="email"
            className="w-full bg-black/20 border border-white/10 rounded-lg p-3 text-sm outline-none"
            placeholder="jason@example.com"
          />
        </div>
        <div className="space-y-1">
          <label className="text-[10px] uppercase tracking-widest opacity-50 ml-1">
            Password
          </label>
          <input
            type="password"
            className="w-full bg-black/20 border border-white/10 rounded-lg p-3 text-sm outline-none"
            placeholder="••••••••"
          />
        </div>
        <button className="w-full bg-white/10 hover:bg-white/20 text-white font-semibold py-3 rounded-lg mt-2 transition">
          Sign Up
        </button>
      </form>
    </AuthWrapper>
  );
};

export default SignUpPage;
