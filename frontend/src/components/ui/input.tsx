import * as React from "react";
import { cn } from "@/lib/utils";

export type InputProps = React.InputHTMLAttributes<HTMLInputElement>;

export const Input = React.forwardRef<HTMLInputElement, InputProps>(
  (props: InputProps, ref: React.ForwardedRef<HTMLInputElement>) => {
    const { className, type = "text", ...rest } = props;
    return (
      <input
        type={type}
        className={cn(
          "flex h-11 w-full rounded-full border border-white/15 bg-white/5 px-5 text-sm text-foreground placeholder:text-foreground/60 focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-primary focus-visible:ring-offset-2 focus-visible:ring-offset-background",
          className
        )}
        ref={ref}
        {...rest}
      />
    );
  }
);

Input.displayName = "Input";
