import * as React from "react";
import * as AvatarPrimitive from "@radix-ui/react-avatar";

import { cn } from "@/lib/utils";

export const Avatar = React.forwardRef<
  React.ElementRef<typeof AvatarPrimitive.Root>,
  React.ComponentPropsWithoutRef<typeof AvatarPrimitive.Root>
>((props: React.ComponentPropsWithoutRef<typeof AvatarPrimitive.Root>, ref: React.ForwardedRef<React.ElementRef<typeof AvatarPrimitive.Root>>) => {
  const { className, ...rest } = props as React.ComponentPropsWithoutRef<typeof AvatarPrimitive.Root>;
  return (
    <AvatarPrimitive.Root
      ref={ref}
      className={cn(
        "relative flex h-12 w-12 shrink-0 overflow-hidden rounded-full border border-white/10",
        className
      )}
      {...rest}
    />
  );
});

Avatar.displayName = AvatarPrimitive.Root.displayName;

export const AvatarImage = React.forwardRef<
  React.ElementRef<typeof AvatarPrimitive.Image>,
  React.ComponentPropsWithoutRef<typeof AvatarPrimitive.Image>
>((props: React.ComponentPropsWithoutRef<typeof AvatarPrimitive.Image>, ref: React.ForwardedRef<React.ElementRef<typeof AvatarPrimitive.Image>>) => {
  const { className, ...rest } = props as React.ComponentPropsWithoutRef<typeof AvatarPrimitive.Image>;
  return (
    <AvatarPrimitive.Image
      ref={ref}
      className={cn("aspect-square h-full w-full object-cover", className)}
      {...rest}
    />
  );
});

AvatarImage.displayName = AvatarPrimitive.Image.displayName;

export const AvatarFallback = React.forwardRef<
  React.ElementRef<typeof AvatarPrimitive.Fallback>,
  React.ComponentPropsWithoutRef<typeof AvatarPrimitive.Fallback>
>((props: React.ComponentPropsWithoutRef<typeof AvatarPrimitive.Fallback>, ref: React.ForwardedRef<React.ElementRef<typeof AvatarPrimitive.Fallback>>) => {
  const { className, ...rest } = props as React.ComponentPropsWithoutRef<typeof AvatarPrimitive.Fallback>;
  return (
    <AvatarPrimitive.Fallback
      ref={ref}
      className={cn(
        "flex h-full w-full items-center justify-center rounded-full bg-white/10 text-sm font-medium uppercase",
        className
      )}
      {...rest}
    />
  );
});

AvatarFallback.displayName = AvatarPrimitive.Fallback.displayName;
