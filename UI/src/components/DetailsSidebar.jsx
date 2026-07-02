import React from "react";
import {
  User,
  BellOff,
  Ban,
  Trash2,
  ChevronRight,
  FileText,
  Image as ImageIcon,
  Link as LinkIcon,
} from "lucide-react";

const DetailsSidebar = ({ isGroup = false }) => {
  return (
    <div className="w-80 bg-chatCard backdrop-blur-md border border-white/5 flex flex-col h-full overflow-hidden">
      {/* Header / Main Profile */}
      <div className="p-8 flex flex-col items-center border-b border-white/5">
        <div className="relative mb-4">
          <img
            src={
              isGroup
                ? "https://i.pravatar.cc/150?u=group"
                : "https://i.pravatar.cc/150?u=jason"
            }
            className="w-24 h-24 rounded-full border-2 border-white/20 object-cover shadow-2xl"
            alt="profile"
          />
          {!isGroup && (
            <div className="absolute bottom-1 right-1 w-5 h-5 bg-green-500 border-4 border-[#2d2d2d] rounded-full" />
          )}
        </div>
        <h2 className="text-xl font-bold text-white text-center">
          {isGroup ? "Design Team Alpha" : "Jason Davidson"}
        </h2>
        <p className="text-xs opacity-50 mt-1">
          {isGroup ? "12 Members • 3 Online" : "Software Engineer @ TechCorp"}
        </p>
      </div>

      <div className="flex-1 overflow-y-auto custom-scrollbar p-4 space-y-6">
        {/* Quick Actions */}
        <div className="flex justify-around py-2">
          <ActionButton icon={<BellOff size={18} />} label="Mute" />
          <ActionButton icon={<User size={18} />} label="Profile" />
          <ActionButton
            icon={<Ban size={18} />}
            label="Block"
            color="text-red-400"
          />
        </div>

        {/* Media / Links Section */}
        <div>
          <div className="flex justify-between items-center mb-3 px-2">
            <span className="text-xs font-bold uppercase tracking-widest opacity-40">
              Shared Media
            </span>
            <span className="text-[10px] text-blue-400 cursor-pointer hover:underline">
              View All
            </span>
          </div>
          <div className="grid grid-cols-3 gap-2">
            {[1, 2, 3, 4, 5, 6].map((i) => (
              <div
                key={i}
                className="aspect-square rounded-lg bg-black/20 border border-white/5 overflow-hidden hover:opacity-80 cursor-pointer transition"
              >
                <img
                  src={`https://picsum.photos/seed/${i + 20}/100`}
                  alt="shared"
                  className="w-full h-full object-cover"
                />
              </div>
            ))}
          </div>
        </div>

        {/* Shared Files List */}
        <div className="space-y-3">
          <span className="text-xs font-bold uppercase tracking-widest opacity-40 px-2">
            Files & Links
          </span>
          <FileItem
            icon={<FileText size={16} />}
            name="Project_Brief.pdf"
            size="2.4 MB"
          />
          <FileItem
            icon={<LinkIcon size={16} />}
            name="figma.com/design/assets..."
            size="Link"
          />
          <FileItem
            icon={<ImageIcon size={16} />}
            name="Logo_Final_v2.png"
            size="1.1 MB"
          />
        </div>
      </div>

      {/* Danger Zone */}
      <div className="p-4 border-t border-white/5">
        <button className="w-full flex items-center justify-center gap-2 py-3 rounded-lg bg-red-500/10 hover:bg-red-500/20 text-red-400 text-sm transition">
          <Trash2 size={16} /> {isGroup ? "Leave Group" : "Delete Chat"}
        </button>
      </div>
    </div>
  );
};

// Sub-components
const ActionButton = ({ icon, label, color = "text-white/60" }) => (
  <button className="flex flex-col items-center gap-1 group">
    <div
      className={`p-3 rounded-xl bg-white/5 group-hover:bg-white/10 transition ${color}`}
    >
      {icon}
    </div>
    <span className="text-[10px] opacity-40 uppercase tracking-tighter">
      {label}
    </span>
  </button>
);

const FileItem = ({ icon, name, size }) => (
  <div className="flex items-center gap-3 p-2 hover:bg-white/5 rounded-lg cursor-pointer transition">
    <div className="p-2 bg-black/30 rounded text-white/50">{icon}</div>
    <div className="flex-1 min-w-0">
      <p className="text-xs font-medium truncate">{name}</p>
      <p className="text-[10px] opacity-30">{size}</p>
    </div>
    <ChevronRight size={14} className="opacity-20" />
  </div>
);

export default DetailsSidebar;
