"use client";

import { useState } from "react";

export default function Home() {
  const [ghostMode, setGhostMode] = useState(true);
  const [hideTicks, setHideTicks] = useState(false);
  const [aiReplies, setAiReplies] = useState(true);

  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-950 via-zinc-950 to-black text-white">
      {/* Header */}
      <header className="border-b border-white/10 backdrop-blur-md bg-black/40 sticky top-0 z-50">
        <div className="max-w-7xl mx-auto px-6 py-4 flex items-center justify-between">
          <div className="flex items-center gap-3">
            <div className="w-10 h-10 bg-gradient-to-br from-violet-400 to-indigo-600 rounded-xl flex items-center justify-center font-bold text-2xl">V</div>
            <div>
              <h1 className="text-xl font-bold">Veil</h1>
              <p className="text-xs text-violet-400">Privacy-first • Multi-platform • AI-enhanced</p>
            </div>
          </div>
          <nav className="hidden md:flex gap-6 text-sm">
            <a href="#features" className="hover:text-violet-400 transition">Features</a>
            <a href="#demo" className="hover:text-violet-400 transition">Demo</a>
            <a href="#roadmap" className="hover:text-violet-400 transition">Roadmap</a>
            <a href="https://github.com/harshpandita2000/veil" target="_blank" className="hover:text-violet-400 transition">GitHub</a>
          </nav>
          <a href="https://github.com/harshpandita2000/veil" className="px-4 py-2 bg-violet-600 hover:bg-violet-500 rounded-full text-sm font-medium transition">
            Star on GitHub
          </a>
        </div>
      </header>

      {/* Hero */}
      <section className="max-w-7xl mx-auto px-6 py-20 text-center">
        <div className="inline-block px-4 py-1 rounded-full bg-violet-500/20 text-violet-400 text-sm mb-6">
          Your private messaging companion
        </div>
        <h2 className="text-5xl md:text-7xl font-bold tracking-tight mb-6 bg-gradient-to-r from-white via-violet-200 to-indigo-400 bg-clip-text text-transparent">
          Your chats.<br />Your rules.<br />Fully private.
        </h2>
        <p className="text-xl text-zinc-400 max-w-2xl mx-auto mb-10">
          An open-source WhatsApp companion with superior privacy controls, AI smart replies, local history vault, multi-account support, and a beautiful modern interface.
        </p>
        <div className="flex gap-4 justify-center">
          <button className="px-8 py-4 bg-violet-600 hover:bg-violet-500 rounded-full font-semibold text-lg transition shadow-lg shadow-violet-500/20">
            Try Web Demo
          </button>
          <a href="https://github.com/harshpandita2000/veil" target="_blank" className="px-8 py-4 border border-white/20 hover:bg-white/5 rounded-full font-semibold text-lg transition">
            View on GitHub
          </a>
        </div>
      </section>

      {/* Interactive Demo */}
      <section id="demo" className="max-w-5xl mx-auto px-6 py-16">
        <h3 className="text-3xl font-bold text-center mb-12">Live Privacy Controls</h3>
        <div className="grid md:grid-cols-2 gap-8 items-start">
          {/* Controls */}
          <div className="space-y-4 bg-white/5 backdrop-blur-xl rounded-3xl p-8 border border-white/10">
            <h4 className="text-xl font-semibold mb-6">Per-Chat Settings</h4>
            
            <label className="flex items-center justify-between p-4 bg-black/40 rounded-2xl cursor-pointer hover:bg-black/60 transition">
              <div>
                <div className="font-medium">Ghost Mode</div>
                <div className="text-sm text-zinc-400">Hide online status & last seen</div>
              </div>
              <input type="checkbox" checked={ghostMode} onChange={(e) => setGhostMode(e.target.checked)} className="w-12 h-6 accent-violet-500" />
            </label>

            <label className="flex items-center justify-between p-4 bg-black/40 rounded-2xl cursor-pointer hover:bg-black/60 transition">
              <div>
                <div className="font-medium">Hide Blue Ticks</div>
                <div className="text-sm text-zinc-400">Don't send read receipts</div>
              </div>
              <input type="checkbox" checked={hideTicks} onChange={(e) => setHideTicks(e.target.checked)} className="w-12 h-6 accent-violet-500" />
            </label>

            <label className="flex items-center justify-between p-4 bg-black/40 rounded-2xl cursor-pointer hover:bg-black/60 transition">
              <div>
                <div className="font-medium">AI Smart Replies</div>
                <div className="text-sm text-zinc-400">Local AI suggestions</div>
              </div>
              <input type="checkbox" checked={aiReplies} onChange={(e) => setAiReplies(e.target.checked)} className="w-12 h-6 accent-violet-500" />
            </label>

            <div className="mt-6 p-4 bg-violet-500/10 border border-violet-500/30 rounded-2xl text-sm">
              <strong>Status:</strong> Ghost mode {ghostMode ? "active" : "off"} • Ticks {hideTicks ? "hidden" : "visible"} • AI {aiReplies ? "enabled" : "disabled"}
            </div>
          </div>

          {/* Mock Chat */}
          <div className="bg-zinc-900 rounded-3xl overflow-hidden border border-white/10 shadow-2xl">
            <div className="bg-violet-900/40 px-6 py-4 flex items-center gap-3 border-b border-white/10">
              <div className="w-10 h-10 bg-gradient-to-br from-pink-400 to-rose-500 rounded-full" />
              <div>
                <div className="font-semibold">Maya</div>
                <div className="text-xs text-violet-400">
                  {ghostMode ? "last seen recently" : "online"}
                </div>
              </div>
            </div>
            <div className="p-6 space-y-4 h-80 overflow-y-auto bg-[url('data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iNjAiIGhlaWdodD0iNjAiIHZpZXdCb3g9IjAgMCA2MCA2MCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48ZyBmaWxsPSJub25lIiBmaWxsLXJ1bGU9ImV2ZW5vZGQiPjxnIGZpbGw9IiMxYTFhMWEiIGZpbGwtb3BhY2l0eT0iMC4xIj48cGF0aCBkPSJNMzYgMzRoLTJ2LTRoMnY0em0wLTZ2LTRoLTJ2NGgyek0zNCAyNGgtMnYtNGgyVjI0eiIvPjwvZz48L2c+PC9zdmc+')]">
              <div className="flex justify-end">
                <div className="bg-violet-600 rounded-2xl rounded-tr-sm px-4 py-2 max-w-xs">
                  See you there 🌿
                  <div className="text-xs opacity-70 mt-1 text-right">
                    9:38 {hideTicks ? "" : "✓✓"}
                  </div>
                </div>
              </div>
              <div className="flex">
                <div className="bg-zinc-800 rounded-2xl rounded-tl-sm px-4 py-2 max-w-xs">
                  I’ll be there in ten!
                  <div className="text-xs opacity-70 mt-1">9:39</div>
                </div>
              </div>
              {aiReplies && (
                <div className="flex gap-2 mt-4">
                  <button className="text-xs bg-white/10 hover:bg-white/20 px-3 py-1 rounded-full">On my way</button>
                  <button className="text-xs bg-white/10 hover:bg-white/20 px-3 py-1 rounded-full">Running late</button>
                  <button className="text-xs bg-white/10 hover:bg-white/20 px-3 py-1 rounded-full">See you soon</button>
                </div>
              )}
            </div>
          </div>
        </div>
      </section>

      {/* Features */}
      <section id="features" className="max-w-7xl mx-auto px-6 py-20">
        <h3 className="text-4xl font-bold text-center mb-16">Key Features</h3>
        <div className="grid md:grid-cols-3 gap-8">
          {[
            { title: "AI Smart Replies", desc: "Local, private AI suggestions that never leave your device." },
            { title: "Local History Vault", desc: "Save deleted, edited, and disappearing messages permanently." },
            { title: "Multi-Platform", desc: "Web, Android, and planned desktop clients with seamless sync." },
            { title: "Advanced Privacy", desc: "Per-chat ghost modes, custom receipt styles, stealth options." },
            { title: "Media Studio", desc: "Enhanced sticker tools, view-once handling, offline transcription." },
            { title: "Scheduled & Drafts", desc: "Recurring messages, smart drafts, and controlled bulk actions." },
          ].map((f) => (
            <div key={f.title} className="p-6 bg-white/5 rounded-3xl border border-white/10 hover:border-violet-500/50 transition">
              <h4 className="text-xl font-semibold mb-2">{f.title}</h4>
              <p className="text-zinc-400">{f.desc}</p>
            </div>
          ))}
        </div>
      </section>

      {/* Roadmap */}
      <section id="roadmap" className="max-w-4xl mx-auto px-6 py-16 text-center">
        <h3 className="text-3xl font-bold mb-8">Roadmap</h3>
        <div className="space-y-4 text-left max-w-md mx-auto">
          <div className="flex gap-4"><div className="w-3 h-3 bg-violet-500 rounded-full mt-1.5" /><div><strong>Phase 1:</strong> Modern web UI & privacy demo</div></div>
          <div className="flex gap-4"><div className="w-3 h-3 bg-violet-500/50 rounded-full mt-1.5" /><div><strong>Phase 2:</strong> Protocol integration for real messaging</div></div>
          <div className="flex gap-4"><div className="w-3 h-3 bg-zinc-600 rounded-full mt-1.5" /><div><strong>Phase 3:</strong> Native Android & iOS clients</div></div>
          <div className="flex gap-4"><div className="w-3 h-3 bg-zinc-600 rounded-full mt-1.5" /><div><strong>Phase 4:</strong> Local AI features & desktop</div></div>
        </div>
      </section>

      <footer className="border-t border-white/10 py-8 text-center text-zinc-500 text-sm">
        Veil • Open-source privacy-first WhatsApp companion • Not affiliated with WhatsApp/Meta
        <br />
        <a href="https://github.com/harshpandita2000/veil" className="text-violet-400 hover:underline">github.com/harshpandita2000/veil</a>
      </footer>
    </div>
  );
}
