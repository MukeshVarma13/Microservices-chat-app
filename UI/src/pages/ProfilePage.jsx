import { LogOut, ChevronLeft } from "lucide-react";
import { useNavigate } from "react-router";

const ProfilePage = () => {
  const navigate = useNavigate();

  return (
    <div className="min-h-screen flex items-center justify-center p-4">
      <div className="w-80 bg-[rgba(45,45,45,0.7)] backdrop-blur-md rounded-xl border border-white/10 p-6 flex flex-col items-center relative">
        <button
          onClick={() => navigate("/chat")}
          className="absolute left-4 top-6 opacity-50 hover:opacity-100"
        >
          <ChevronLeft size={20} />
        </button>

        <div className="relative mb-4 mt-4">
          <img
            src="https://i.pravatar.cc/150?u=jason"
            className="w-24 h-24 rounded-full border-4 border-white/10"
            alt="profile"
          />
          <div className="absolute bottom-1 right-1 w-5 h-5 bg-green-500 border-4 border-[#2d2d2d] rounded-full" />
        </div>

        <h2 className="text-xl font-bold text-white">Jason Davidson</h2>
        <p className="text-xs opacity-50 mb-6">Available</p>

        <div className="w-full space-y-4 border-t border-white/10 pt-6">
          <button className="w-full bg-white/5 hover:bg-white/10 py-2 rounded-md text-sm transition">
            Edit Profile
          </button>
          <button
            onClick={() => navigate("/login")}
            className="w-full bg-red-500/10 hover:bg-red-500/20 text-red-400 py-2 rounded-md text-sm transition flex items-center justify-center gap-2"
          >
            <LogOut size={16} /> Logout
          </button>
        </div>
      </div>
    </div>
  );
};

export default ProfilePage;
