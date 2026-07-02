import {
  Search,
  MoreHorizontal,
  Video,
  Send,
  Plus,
  Bell,
  MessageSquare,
  ChevronLeft,
} from "lucide-react";
import DetailsSidebar from "../components/DetailsSidebar";

const ChatApp = () => {
  return (
    <div className="flex h-screen w-full bg-[#1D1C21] font-sans text-gray-300">
      {/* Sidebar: Recent Chats */}
      <div className="w-80 bg-chatCard backdrop-blur-md border-r border-white/5 flex flex-col overflow-hidden">
        <div className="p-4 flex justify-between items-center border-b border-white/5">
          <div className="flex items-center gap-2 font-bold text-white">
            <MessageSquare size={20} /> Simple Chat
          </div>
          <ChevronLeft size={20} className="opacity-50" />
        </div>

        <div className="p-4 bg-black/20 flex justify-between items-center text-xs tracking-widest uppercase">
          <span className="flex items-center gap-2">
            <Bell size={14} /> Recent Chats
          </span>
          <span className="bg-gray-600 px-2 py-0.5 rounded-full">2</span>
        </div>

        <div className="flex-1 overflow-y-auto">
          <ChatItem
            name="John Davidson"
            msg="Hey! How have you be..."
            time="03:42"
            status="online"
          />
          <ChatItem
            name="Frank Jackson"
            msg="Let's move the meeting..."
            time="03:42"
            status="online"
            badge="4"
          />
          <div className="px-4 pt-3 text-xs opacity-50 uppercase tracking-widest">
            Join a Group
          </div>
          <ChatItem
            name="Melissa Naude"
            msg="You keen for coffee?"
            time="03:42"
            status="away"
          />
          <ChatItem
            name="Erik James"
            msg="What happened last ni..."
            time="03:42"
            status="away"
          />
        </div>
      </div>

      {/* Main Chat Window */}
      <div className="flex-1 bg-chatCard backdrop-blur-md flex flex-col border-r border-white/5">
        <div className="p-4 flex justify-between items-center">
          <div>
            <span className="opacity-50">To:</span>{" "}
            <span className="font-semibold text-white">Jason Davidson</span>
          </div>
          <Video size={20} className="opacity-50 cursor-pointer" />
        </div>
        <hr className="mx-10 border-b border-white/5" />

        <div className="flex-1 p-6 overflow-y-auto space-y-6">
          <div className="text-center opacity-30 text-xs font-bold tracking-widest uppercase flex justify-center">
            <h3 className="bg-[#6D635A] py-1 px-2 rounded-xl">Today</h3>
          </div>

          <Message
            right={true}
            text="You think we can meet tomorrow for coffee at the place on the corner?"
            time="3 min ago"
          />
          <Message right={false} text="Hopefully :(" />
          <Message
            right={false}
            text="Been working super late this past week, to meet the deadline."
            time="3 min ago"
          />
          <Message
            right={true}
            text="No worries mate, I understand. It's always stressful before a launch."
            time="8 min ago"
          />

          <div className="text-xs italic opacity-40">● ● ● Typing...</div>
        </div>

        <div className="p-4 flex gap-3 mb-4">
          <div className="flex-1 bg-black/20 rounded-md flex items-center px-4 border border-white/5">
            <Plus size={18} className="opacity-40 mr-3" />
            <input
              type="text"
              placeholder="Type something..."
              className="bg-transparent flex-1 py-3 text-sm outline-none"
            />
            <button className="text-white font-semibold text-sm hover:text-blue-400">
              Send
            </button>
          </div>
        </div>
      </div>
      <DetailsSidebar />
    </div>
  );
};

// Sub-components for cleaner code
const ChatItem = ({ name, msg, time, status, badge }) => (
  <div>
    <div className="flex items-center gap-3 p-4 hover:bg-white/5 cursor-pointer transition">
      <div className="relative">
        <img
          src={`https://i.pravatar.cc/150?u=${name}`}
          className="w-10 h-10 rounded-full"
          alt=""
        />
        <div
          className={`absolute bottom-0 right-0 w-3 h-3 rounded-full border-2 border-[#2d2d2d] ${
            status === "online" ? "bg-green-500" : "bg-yellow-500"
          }`}
        />
      </div>
      <div className="flex-1 min-w-0">
        <h4 className="text-sm font-semibold truncate">{name}</h4>
        <p className="text-xs opacity-50 truncate">{msg}</p>
      </div>
      <div className="flex flex-col items-start">
        <span className="text-[10px] opacity-40">{time}</span>
        {badge && (
          <span className="bg-green-600 text-[10px] px-1.5 py-0.5 rounded-full text-white">
            {badge}
          </span>
        )}
      </div>
    </div>
    <hr className="mx-4 border-b border-white/5" />
  </div>
);

const Message = ({ right, text, time }) => (
  <div className={`flex items-end gap-3 ${right ? "flex-row-reverse" : ""}`}>
    <img
      src={`https://i.pravatar.cc/150?u=${right ? "me" : "them"}`}
      className="w-8 h-8 rounded-full"
      alt=""
    />
    <div className={`max-w-[70%] ${right ? "items-end" : "items-start"}`}>
      <div
        className={`p-3 rounded-2xl text-sm ${
          right ? "bg-white/10 rounded-br-none" : "bg-white/5 rounded-bl-none"
        }`}
      >
        {text}
      </div>
    </div>
    <div className="">
      {time && <div className="text-[10px] opacity-30 mt-1 px-1">{time}</div>}
    </div>
  </div>
);

export default ChatApp;
