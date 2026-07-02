import { Search } from "lucide-react";
import { AuthWrapper } from "./AuthWrapper";

const JoinChat = () => {
  return (
    <AuthWrapper
      title="Join a Group"
      subtitle="A friendly chat group build for Develpoers"
    >
      <div className="w-full px-6">
        <div className="flex flex-col items-center mb-6">
          <img
            src="https://i.pravatar.cc/150?u=me"
            className="w-16 h-16 rounded-full border-2 border-white/20 mb-4"
            alt="profile"
          />
          <input
            type="text"
            placeholder="Group Name or Invitation Code"
            className="w-full bg-white/5 border border-white/10 rounded-md p-2 mb-3 text-sm"
          />
          {/* <div className="relative w-full">
            <input
              type="text"
              placeholder="Create Account?"
              className="w-full bg-white/5 border border-white/10 rounded-md p-2 text-sm pr-10"
            />
            <Search className="absolute right-3 top-2.5 opacity-40" size={16} />
          </div> */}
          <div className="flex gap-4 items-center w-full">
            <button className="w-full mt-4 bg-white/10 hover:bg-white/20 py-2 rounded-md transition text-sm">
              Join Group
            </button>
            <button className="w-full mt-4 bg-white/5 hover:bg-white/20 py-2 rounded-md transition text-sm">
              Create Group
            </button>
          </div>
        </div>

        <div className="space-y-4 pt-4 border-t border-white/10">
          <ToggleItem label="Bio. Bio" />
          <ToggleItem label="Notifications / Dark Mode" sub="13 members" />
          <ToggleItem label="Friends List" sub="10 Recent Messages" />
        </div>
      </div>
    </AuthWrapper>
  );
};

const ToggleItem = ({ label, sub }) => (
  <div className="flex justify-between items-center">
    <div>
      <div className="text-sm">{label}</div>
      {sub && <div className="text-[10px] opacity-40">{sub}</div>}
    </div>
    <div className="w-8 h-4 bg-white/20 rounded-full relative cursor-pointer">
      <div className="absolute right-1 top-1 w-2 h-2 bg-white rounded-full" />
    </div>
  </div>
);

export default JoinChat;
