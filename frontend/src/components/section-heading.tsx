import { Sparkles } from "lucide-react";

import { Badge } from "@/components/ui/badge";
import { cn } from "@/lib/utils";

interface SectionHeadingProps {
  eyebrow: string;
  title: string;
  description: string;
  align?: "left" | "center" | "right";
  className?: string;
}

export function SectionHeading({
  eyebrow,
  title,
  description,
  align = "left",
  className,
}: SectionHeadingProps) {
  return (
    <div
      className={cn(
        "space-y-3",
        align === "center" && "text-center",
        align === "right" && "text-right",
        className,
      )}
    >
      <Badge variant="muted" className="inline-flex items-center gap-2 rounded-full">
        <Sparkles className="h-4 w-4 text-primary" />
        {eyebrow}
      </Badge>
      <h2 className="text-3xl font-bold tracking-tight sm:text-4xl md:text-5xl">{title}</h2>
      <p className="max-w-2xl text-muted-foreground md:text-lg">{description}</p>
    </div>
  );
}
