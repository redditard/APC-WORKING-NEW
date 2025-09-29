import { useMemo } from "react";
import { Link } from "react-router-dom";
import {
  ArrowRight,
  CalendarDays,
  Plane,
  Sparkles,
  Star,
  Users,
} from "lucide-react";

import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import {
  Card,
  CardContent,
  CardDescription,
  CardFooter,
  CardHeader,
  CardTitle,
} from "@/components/ui/card";
import { Badge } from "@/components/ui/badge";
import { Avatar, AvatarFallback, AvatarImage } from "@/components/ui/avatar";
import { Separator } from "@/components/ui/separator";
import { SectionHeading } from "@/components/section-heading";
import { cn } from "@/lib/utils";
import { tours } from "@/data/tours";

const testimonials = [
  {
    name: "Maya Chen",
    title: "Creative Director, Wanderhaus",
    quote:
      "Every micro-interaction felt intentional. The concierge chat handled our last-minute requests flawlessly—this is the future of travel planning.",
    avatar: "https://i.pravatar.cc/160?img=32",
  },
  {
    name: "David Rios",
    title: "Photographer & Filmmaker",
    quote:
      "The itinerary synced with my calendar, the AR previews set expectations, and the local hosts were outstanding. Five stars across the board.",
    avatar: "https://i.pravatar.cc/160?img=56",
  },
  {
    name: "Leila Farouk",
    title: "Luxury Travel Blogger",
    quote:
      "The curation is unreal. Vibe Coding somehow blends data-driven recommendations with a human touch—and the result is pure magic.",
    avatar: "https://i.pravatar.cc/160?img=45",
  },
];

const stats = [
  { label: "Curated Journeys", value: "320+", description: "handpicked and road-tested" },
  { label: "Trusted Explorers", value: "18k", description: "globally inspired travelers" },
  { label: "Experience Score", value: "4.9/5", description: "average post-trip rating" },
  { label: "Local Hosts", value: "120", description: "immersive storytellers" },
];

const navLinks = [
  { label: "Destinations", href: "/tours" },
  { label: "Experiences", href: "/tours" },
  { label: "Membership", href: "#membership" },
  { label: "Stories", href: "#stories" },
];

function HeroNav() {
  return (
    <nav className="flex items-center justify-between gap-6">
      <div className="flex items-center gap-3">
        <div className="flex h-11 w-11 items-center justify-center rounded-2xl bg-white/10 shadow-glow">
          <Plane className="h-5 w-5 text-primary" />
        </div>
        <div>
          <p className="text-sm uppercase tracking-[0.32em] text-muted-foreground">Vibe Coding</p>
          <p className="text-lg font-semibold text-foreground">Tourism Studio</p>
        </div>
      </div>

      <div className="hidden items-center gap-7 text-sm font-medium text-muted-foreground/90 md:flex">
        {navLinks.map((link) => (
          <Button
            key={link.label}
            variant="ghost"
            className="text-foreground/80 hover:bg-white/10"
            asChild
          >
            {link.href.startsWith("#") ? (
              <a href={link.href}>{link.label}</a>
            ) : (
              <Link to={link.href}>{link.label}</Link>
            )}
          </Button>
        ))}
      </div>

      <div className="flex items-center gap-3">
        <Button variant="ghost" className="hidden text-foreground/80 hover:bg-white/10 md:inline-flex">
          Sign in
        </Button>
        <Button className="shadow-glow" asChild>
          <Link to="/tours">
            Browse journeys
            <ArrowRight className="ml-2 h-4 w-4" />
          </Link>
        </Button>
      </div>
    </nav>
  );
}

export default function HomePage() {
  const featuredTours = useMemo(() => tours.slice(0, 4), []);
  const topExperiences = useMemo(() => tours.slice(0, 3), []);

  return (
    <div className="relative min-h-screen bg-noise-texture">
      <div className="pointer-events-none absolute inset-0 -z-10">
        <div className="absolute left-1/2 top-16 h-72 w-72 -translate-x-1/2 rounded-full bg-primary/40 blur-[140px]" />
        <div className="absolute -left-32 bottom-24 h-64 w-64 rounded-full bg-secondary/30 blur-[120px]" />
        <div className="absolute right-0 top-40 hidden h-72 w-72 bg-accent/20 blur-[120px] lg:block" />
      </div>

      <div className="bg-gradient-to-b from-white/[0.05] via-transparent to-transparent">
        <header className="container flex flex-col gap-12 pb-24 pt-10 md:pb-32">
          <HeroNav />

          <section className="grid gap-10 lg:grid-cols-[minmax(0,1fr)_520px] lg:gap-16">
            <div className="space-y-10">
              <Badge variant="muted" className="inline-flex items-center gap-2 rounded-full px-4 py-2">
                <Sparkles className="h-4 w-4 text-primary" />
                Next-gen travel concierge
              </Badge>

              <h1 className="text-4xl font-bold tracking-tight sm:text-5xl md:text-6xl xl:text-7xl">
                Curated journeys, designed to match your vibe.
              </h1>

              <p className="max-w-xl text-base text-muted-foreground sm:text-lg">
                Vibe Coding pairs human travel designers with AI brilliance to craft immersive escapes.
                Discover handpicked itineraries, live availability, and beautiful stories across every continent.
              </p>

              <div className="grid gap-4 rounded-3xl border border-white/10 bg-white/5 p-6 backdrop-blur-lg sm:grid-cols-4 sm:gap-3">
                <div className="sm:col-span-1">
                  <label className="text-xs font-semibold uppercase tracking-wide text-muted-foreground/70">
                    Where to?
                  </label>
                  <Input placeholder="Try Morocco, Bali, Iceland..." className="mt-2" />
                </div>
                <div className="sm:col-span-1">
                  <label className="text-xs font-semibold uppercase tracking-wide text-muted-foreground/70">
                    Check-in
                  </label>
                  <div className="mt-2 flex items-center gap-2">
                    <CalendarDays className="h-4 w-4 text-muted-foreground/60" />
                    <Input type="date" className="-ml-2" />
                  </div>
                </div>
                <div className="sm:col-span-1">
                  <label className="text-xs font-semibold uppercase tracking-wide text-muted-foreground/70">
                    Travelers
                  </label>
                  <div className="mt-2 flex items-center gap-2">
                    <Users className="h-4 w-4 text-muted-foreground/60" />
                    <Input type="number" min={1} defaultValue={2} className="-ml-2" />
                  </div>
                </div>
                <div className="sm:col-span-1 flex items-end">
                  <Button className="w-full shadow-glow" asChild>
                    <Link to="/tours">
                      Explore itineraries
                      <ArrowRight className="ml-2 h-4 w-4" />
                    </Link>
                  </Button>
                </div>
              </div>

              <div className="grid gap-4 sm:grid-cols-3">
                {stats.map((stat) => (
                  <div key={stat.label} className="space-y-1">
                    <p className="text-2xl font-semibold text-foreground">{stat.value}</p>
                    <p className="text-xs uppercase tracking-wide text-muted-foreground/80">
                      {stat.label}
                    </p>
                    <p className="text-sm text-muted-foreground/80">{stat.description}</p>
                  </div>
                ))}
              </div>
            </div>

            <div className="relative flex flex-col gap-6">
              <div className="absolute inset-0 rounded-[40px] bg-gradient-to-br from-primary/20 to-secondary/30 blur-3xl" />
              <div className="relative overflow-hidden rounded-[36px] border border-white/10 bg-white/10 p-6 shadow-2xl backdrop-blur-xl">
                <div className="flex items-center justify-between">
                  <div>
                    <p className="text-sm uppercase tracking-[0.28em] text-muted-foreground/70">
                      Top experiences now
                    </p>
                    <h3 className="mt-3 text-2xl font-semibold text-foreground">
                      Trending escapes with limited seats
                    </h3>
                  </div>
                  <Badge variant="primary" className="bg-primary/20 text-primary">
                    Real-time
                  </Badge>
                </div>

                <Separator className="my-6 bg-white/10" />

                <div className="flex flex-col gap-5">
                  {topExperiences.map((experience) => (
                    <div
                      key={experience.id}
                      className="flex items-start justify-between gap-4 rounded-2xl border border-white/10 bg-white/5 p-4"
                    >
                      <div className="space-y-1">
                        <p className="text-sm font-medium text-primary/90">{experience.location}</p>
                        <h4 className="text-lg font-semibold text-foreground">{experience.title}</h4>
                        <p className="text-xs text-muted-foreground/80">
                          {experience.duration} ・ From {experience.price}
                        </p>
                      </div>
                      <div className="flex flex-col items-end gap-2 text-sm">
                        <div className="flex items-center gap-1 text-primary">
                          <Star className="h-4 w-4 fill-current" />
                          {experience.rating.toFixed(1)}
                        </div>
                        <Button
                          variant="ghost"
                          className="rounded-full border border-white/10 bg-white/5 px-3 text-xs hover:bg-white/10"
                          asChild
                        >
                          <Link to={`/tours/${experience.id}`}>View</Link>
                        </Button>
                      </div>
                    </div>
                  ))}
                </div>
              </div>
            </div>
          </section>
        </header>
      </div>

      <main className="space-y-24 pb-24">
        <section className="container space-y-16">
          <SectionHeading
            eyebrow="Featured escapes"
            title="Story-driven journeys with unforgettable details"
            description="Each itinerary is crafted by our travel architects, vetted by locals, and enhanced with real-time availability from our core service."
          />

          <div className="grid gap-8 md:grid-cols-2 xl:grid-cols-4">
            {featuredTours.map((tour) => (
              <Card key={tour.id}>
                <div className="h-48 overflow-hidden rounded-2xl">
                  <img
                    src={tour.image}
                    alt={tour.title}
                    loading="lazy"
                    className="h-full w-full object-cover transition duration-500 group-hover:scale-105"
                  />
                </div>
                <CardHeader className="mt-5">
                  <Badge variant="muted" className="w-fit rounded-full bg-white/10 text-xs">
                    {tour.location}
                  </Badge>
                  <CardTitle>{tour.title}</CardTitle>
                  <CardDescription>
                    <span className="font-medium text-primary">{tour.price}</span>
                    <span className="text-muted-foreground"> ・ {tour.duration}</span>
                  </CardDescription>
                </CardHeader>
                <CardContent>
                  <ul className="space-y-2 text-sm text-muted-foreground">
                    {tour.highlights.map((item) => (
                      <li key={item} className="flex items-center gap-2 text-muted-foreground/90">
                        <Sparkles className="h-4 w-4 text-primary/80" />
                        {item}
                      </li>
                    ))}
                  </ul>
                </CardContent>
                <CardFooter className="items-center justify-between text-sm">
                  <div className="flex items-center gap-2 text-primary">
                    <Star className="h-4 w-4 fill-current" />
                    {tour.rating.toFixed(1)}
                    <span className="text-muted-foreground/70">({tour.reviews} reviews)</span>
                  </div>
                  <Button variant="ghost" className="border border-white/10 bg-white/5 hover:bg-white/10" asChild>
                    <Link to={`/tours/${tour.id}`}>
                      View itinerary
                      <ArrowRight className="ml-2 h-4 w-4" />
                    </Link>
                  </Button>
                </CardFooter>
              </Card>
            ))}
          </div>
        </section>

        <section className="container grid gap-16 rounded-[48px] border border-white/10 bg-white/[0.03] p-10 backdrop-blur-xl md:gap-12 md:p-16">
          <SectionHeading
            eyebrow="Testimonials"
            title="Loved by curious explorers & design-forward founders"
            description="From mindful solo journeys to VIP off-sites, our members trust Vibe Coding to create rich, cinematic experiences."
            align="center"
          />

          <div className="grid gap-8 md:grid-cols-3">
            {testimonials.map((testimonial) => (
              <div key={testimonial.name} className="rounded-3xl border border-white/10 bg-white/[0.04] p-6">
                <div className="flex items-center gap-4">
                  <Avatar>
                    <AvatarImage src={testimonial.avatar} alt={testimonial.name} />
                    <AvatarFallback>
                      {testimonial.name
                        .split(" ")
                        .map((part) => part[0])
                        .join("")}
                    </AvatarFallback>
                  </Avatar>
                  <div>
                    <p className="font-semibold text-foreground">{testimonial.name}</p>
                    <p className="text-sm text-muted-foreground">{testimonial.title}</p>
                  </div>
                </div>
                <p className="mt-6 text-sm text-muted-foreground md:text-base">“{testimonial.quote}”</p>
              </div>
            ))}
          </div>
        </section>
      </main>

      <footer className="border-t border-white/10 bg-white/[0.02] py-12">
        <div className="container flex flex-col gap-10 lg:flex-row lg:items-center lg:justify-between">
          <div className="space-y-2">
            <p className="text-sm uppercase tracking-[0.32em] text-muted-foreground">Stay inspired</p>
            <h3 className="text-2xl font-semibold text-foreground">
              Subscribe for curated itineraries and launch updates.
            </h3>
          </div>
          <form className="flex w-full max-w-xl items-center gap-3">
            <Input
              type="email"
              placeholder="Enter your email"
              className="h-12 rounded-full border-white/20 bg-white/10"
            />
            <Button className="h-12 rounded-full px-7 shadow-glow">
              Notify me
              <ArrowRight className="ml-2 h-4 w-4" />
            </Button>
          </form>
        </div>
        <div className="container mt-12 flex flex-col gap-4 border-t border-white/5 pt-8 text-xs text-muted-foreground md:flex-row md:items-center md:justify-between">
          <p>© {new Date().getFullYear()} Vibe Coding. Crafted for immersive tourism experiences.</p>
          <div className="flex items-center gap-6">
            <span>Privacy</span>
            <span>Terms</span>
            <span>Support</span>
          </div>
        </div>
      </footer>
    </div>
  );
}
