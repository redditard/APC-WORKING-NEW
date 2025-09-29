import { jsx as _jsx } from "react/jsx-runtime";
import { cn } from "@/lib/utils";
export function Separator({ className, orientation = "horizontal", ...rest }) {
    return (_jsx("div", { role: "separator", "aria-orientation": orientation, className: cn("bg-white/10", orientation === "horizontal" ? "h-px w-full" : "h-full w-px", className), ...rest }));
}
