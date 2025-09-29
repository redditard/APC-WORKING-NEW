import { FormEvent, useEffect, useMemo, useState } from "react";

import { useAuth } from "@/contexts/auth-context";
import { Button } from "@/components/ui/button";
import { Dialog, DialogContent } from "@/components/ui/dialog";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";

export function AuthDialog() {
  const { authMode, isDialogOpen, closeAuthDialog, login, register, status } = useAuth();
  const [formState, setFormState] = useState({
    name: "",
    email: "",
    password: "",
  });

  const isLoading = status === "loading";

  useEffect(() => {
    if (!isDialogOpen) {
      setFormState({ name: "", email: "", password: "" });
    }
  }, [isDialogOpen]);

  const heading = useMemo(
    () => (authMode === "login" ? "Welcome back" : "Create your account"),
    [authMode],
  );

  const description = useMemo(
    () =>
      authMode === "login"
        ? "Sign in to sync your saved trips, concierge notes, and member perks."
        : "Become a member to unlock bespoke itineraries, AI-powered planning, and white-glove concierge support.",
    [authMode],
  );

  function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (authMode === "login") {
      void login({ email: formState.email, password: formState.password });
    } else {
      void register({ name: formState.name, email: formState.email, password: formState.password });
    }
  }

  return (
    <Dialog open={isDialogOpen} onOpenChange={(open) => (!open ? closeAuthDialog() : undefined)}>
      <DialogContent>
        <div className="space-y-2">
          <h2 className="text-2xl font-semibold text-foreground">{heading}</h2>
          <p className="text-sm text-muted-foreground">{description}</p>
        </div>

        <form className="space-y-5" onSubmit={handleSubmit}>
          {authMode === "register" && (
            <div className="space-y-2">
              <Label htmlFor="auth-name">Full name</Label>
              <Input
                id="auth-name"
                placeholder="Ava Martinez"
                value={formState.name}
                disabled={isLoading}
                onChange={(event) => setFormState((prev) => ({ ...prev, name: event.target.value }))}
                required
              />
            </div>
          )}

          <div className="space-y-2">
            <Label htmlFor="auth-email">Email</Label>
            <Input
              id="auth-email"
              type="email"
              autoComplete="email"
              placeholder="you@example.com"
              value={formState.email}
              disabled={isLoading}
              onChange={(event) => setFormState((prev) => ({ ...prev, email: event.target.value }))}
              required
            />
          </div>

          <div className="space-y-2">
            <Label htmlFor="auth-password">Password</Label>
            <Input
              id="auth-password"
              type="password"
              autoComplete={authMode === "login" ? "current-password" : "new-password"}
              placeholder="••••••••"
              value={formState.password}
              disabled={isLoading}
              onChange={(event) => setFormState((prev) => ({ ...prev, password: event.target.value }))}
              required
              minLength={6}
            />
          </div>

          <Button type="submit" className="w-full" disabled={isLoading}>
            {isLoading ? "Processing…" : authMode === "login" ? "Sign in" : "Create account"}
          </Button>
        </form>

        <div className="text-center text-xs text-muted-foreground">
          By continuing, you agree to curated travel updates, concierge outreach, and our terms of service.
        </div>
      </DialogContent>
    </Dialog>
  );
}
