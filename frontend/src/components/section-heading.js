import { jsx as _jsx, jsxs as _jsxs } from "react/jsx-runtime";
import { Sparkles } from "lucide-react";
import { Badge } from "@/components/ui/badge";
import { cn } from "@/lib/utils";
export function SectionHeading({ eyebrow, title, description, align = "left", className, }) {
    return (_jsxs("div", { className: cn("space-y-3", align === "center" && "text-center", align === "right" && "text-right", className), children: [_jsxs(Badge, { variant: "muted", className: "inline-flex items-center gap-2 rounded-full", children: [_jsx(Sparkles, { className: "h-4 w-4 text-primary" }), eyebrow] }), _jsx("h2", { className: "text-3xl font-bold tracking-tight sm:text-4xl md:text-5xl", children: title }), _jsx("p", { className: "max-w-2xl text-muted-foreground md:text-lg", children: description })] }));
}
