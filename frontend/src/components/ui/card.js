import { jsx as _jsx } from "react/jsx-runtime";
import { cn } from "@/lib/utils";
export function Card({ className, ...props }) {
    return (_jsx("div", { className: cn("group relative overflow-hidden rounded-3xl border border-white/5 bg-white/[0.02] p-6 backdrop-blur-lg transition hover:border-white/10 hover:bg-white/[0.04]", className), ...props }));
}
export function CardHeader({ className, ...props }) {
    return (_jsx("div", { className: cn("mb-4 flex flex-col gap-3", className), ...props }));
}
export function CardTitle({ className, ...props }) {
    return (_jsx("h3", { className: cn("text-xl font-semibold tracking-tight text-foreground", className), ...props }));
}
export function CardDescription({ className, ...props }) {
    return (_jsx("p", { className: cn("text-sm text-muted-foreground", className), ...props }));
}
export function CardContent({ className, ...props }) {
    return (_jsx("div", { className: cn("space-y-3 text-sm text-muted-foreground", className), ...props }));
}
export function CardFooter({ className, ...props }) {
    return (_jsx("div", { className: cn("mt-6 flex items-center justify-between", className), ...props }));
}
