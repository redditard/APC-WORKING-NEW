import {
  createContext,
  useCallback,
  useContext,
  useEffect,
  useMemo,
  useState,
} from "react";

interface AuthUser {
  id: string;
  name: string;
  email: string;
  role: "TOURIST" | "ADMIN";
  avatar?: string;
}

type AuthMode = "login" | "register";

type AuthStatus = "idle" | "loading" | "success";

interface LoginPayload {
  email: string;
  password: string;
}

interface RegisterPayload extends LoginPayload {
  name: string;
}

interface AuthContextValue {
  user: AuthUser | null;
  status: AuthStatus;
  authMode: AuthMode;
  isDialogOpen: boolean;
  login: (payload: LoginPayload) => Promise<void>;
  register: (payload: RegisterPayload) => Promise<void>;
  logout: () => void;
  openAuthDialog: (mode?: AuthMode) => void;
  closeAuthDialog: () => void;
}

const AuthContext = createContext<AuthContextValue | undefined>(undefined);

const STORAGE_KEY = "vibe-coding.auth.user";

function createMockUser(payload: RegisterPayload | LoginPayload): AuthUser {
  const name = "name" in payload && payload.name ? payload.name : "Guest Explorer";
  return {
    id: crypto.randomUUID(),
    name,
    email: payload.email,
    role: "TOURIST",
    avatar: `https://api.dicebear.com/7.x/thumbs/svg?seed=${encodeURIComponent(name)}`,
  };
}

export function AuthProvider({ children }: { children: React.ReactNode }) {
  const [user, setUser] = useState<AuthUser | null>(null);
  const [status, setStatus] = useState<AuthStatus>("idle");
  const [authMode, setAuthMode] = useState<AuthMode>("login");
  const [isDialogOpen, setIsDialogOpen] = useState(false);

  useEffect(() => {
    try {
      const stored = localStorage.getItem(STORAGE_KEY);
      if (stored) {
        const parsed = JSON.parse(stored) as AuthUser;
        setUser(parsed);
      }
    } catch (error) {
      console.warn("Failed to parse stored auth user", error);
      localStorage.removeItem(STORAGE_KEY);
    }
  }, []);

  useEffect(() => {
    if (user) {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(user));
    } else {
      localStorage.removeItem(STORAGE_KEY);
    }
  }, [user]);

  const closeAuthDialog = useCallback(() => setIsDialogOpen(false), []);

  const openAuthDialog = useCallback((mode: AuthMode = "login") => {
    setAuthMode(mode);
    setIsDialogOpen(true);
  }, []);

  const login = useCallback(async (payload: LoginPayload) => {
    setStatus("loading");
    await new Promise((resolve) => setTimeout(resolve, 700));
    setUser((current) => current ?? createMockUser(payload));
    setStatus("success");
    closeAuthDialog();
  }, [closeAuthDialog]);

  const register = useCallback(async (payload: RegisterPayload) => {
    setStatus("loading");
    await new Promise((resolve) => setTimeout(resolve, 900));
    setUser(createMockUser(payload));
    setStatus("success");
    closeAuthDialog();
  }, [closeAuthDialog]);

  const logout = useCallback(() => {
    setUser(null);
    setStatus("idle");
  }, []);

  const value = useMemo<AuthContextValue>(() => ({
    user,
    status,
    authMode,
    isDialogOpen,
    login,
    register,
    logout,
    openAuthDialog,
    closeAuthDialog,
  }), [user, status, authMode, isDialogOpen, login, register, logout, openAuthDialog, closeAuthDialog]);

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error("useAuth must be used within an AuthProvider");
  }
  return context;
}
