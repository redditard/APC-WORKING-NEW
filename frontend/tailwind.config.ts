import type { Config } from "tailwindcss";
import plugin from "tailwindcss/plugin";

const config: Config = {
  darkMode: ["class"],
  content: ["./index.html", "./src/**/*.{ts,tsx}"],
  theme: {
    container: {
      center: true,
      padding: "1.5rem",
      screens: {
        "2xl": "1320px",
      },
    },
    extend: {
      colors: {
        background: "#0f172a",
        foreground: "#e2e8f0",
        muted: {
          DEFAULT: "#1e293b",
          foreground: "#94a3b8",
        },
        primary: {
          DEFAULT: "#38bdf8",
          foreground: "#0f172a",
        },
        secondary: {
          DEFAULT: "#a855f7",
          foreground: "#f8fafc",
        },
        accent: {
          DEFAULT: "#14b8a6",
          foreground: "#022c22",
        },
      },
      backgroundImage: {
        "noise-texture": "url('data:image/svg+xml,%3Csvg xmlns=\"http://www.w3.org/2000/svg\" width=\"20\" height=\"20\" viewBox=\"0 0 20 20\"%3E%3Crect fill=%230F172A width=\"20\" height=\"20\"/%3E%3Ccircle cx=\"2\" cy=\"2\" r=\"1\" fill=%230E7490/%3E%3Ccircle cx=\"10\" cy=\"10\" r=\"1\" fill=%231D4ED8/%3E%3C/svg%3E')",
      },
      boxShadow: {
        glow: "0 0 40px rgba(56, 189, 248, 0.25)",
      },
      fontFamily: {
        sans: ["Manrope", "system-ui", "sans-serif"],
      },
      keyframes: {
        float: {
          "0%, 100%": { transform: "translateY(0px)" },
          "50%": { transform: "translateY(-6px)" },
        },
      },
      animation: {
        float: "float 6s ease-in-out infinite",
      },
    },
  },
  plugins: [
    plugin(({ addVariant }: { addVariant: (name: string, value: string) => void }) => {
      addVariant("child", "& > *");
      addVariant("child-hover", "& > *:hover");
    }),
  ],
};

export default config;
