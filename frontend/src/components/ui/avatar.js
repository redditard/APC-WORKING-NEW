import { jsx as _jsx } from "react/jsx-runtime";
import * as React from "react";
import * as AvatarPrimitive from "@radix-ui/react-avatar";
import { cn } from "@/lib/utils";
export const Avatar = React.forwardRef((props, ref) => {
    const { className, ...rest } = props;
    return (_jsx(AvatarPrimitive.Root, { ref: ref, className: cn("relative flex h-12 w-12 shrink-0 overflow-hidden rounded-full border border-white/10", className), ...rest }));
});
Avatar.displayName = AvatarPrimitive.Root.displayName;
export const AvatarImage = React.forwardRef((props, ref) => {
    const { className, ...rest } = props;
    return (_jsx(AvatarPrimitive.Image, { ref: ref, className: cn("aspect-square h-full w-full object-cover", className), ...rest }));
});
AvatarImage.displayName = AvatarPrimitive.Image.displayName;
export const AvatarFallback = React.forwardRef((props, ref) => {
    const { className, ...rest } = props;
    return (_jsx(AvatarPrimitive.Fallback, { ref: ref, className: cn("flex h-full w-full items-center justify-center rounded-full bg-white/10 text-sm font-medium uppercase", className), ...rest }));
});
AvatarFallback.displayName = AvatarPrimitive.Fallback.displayName;
