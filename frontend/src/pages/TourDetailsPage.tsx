import { useMemo } from "react";
import { Link, useParams } from "react-router-dom";
import {
  ArrowLeft,
  ArrowRight,
  Clock,
  Compass,
  MapPin,
  Share2,
  Star,
  Users,
} from "lucide-react";

import { SectionHeading } from "@/components/section-heading";
import { Badge } from "@/components/ui/badge";
import { Button } from "@/components/ui/button";
import {
  Card,
  CardContent,
  CardDescription,
  CardHeader,
  CardTitle,
} from "@/components/ui/card";
import { getTourById, tours } from "@/data/tours";

export default function TourDetailsPage() {
  const { tourId } = useParams();
  const tour = useMemo(() => (tourId ? getTourById(tourId) : undefined), [tourId]);

  if (!tour) {
    return (
      <div className="flex min-h-screen flex-col items-center justify-center bg-noise-texture px-6 text-center text-muted-foreground">
        <div className="space-y-4">
          <Badge variant="outline" className="border-white/20 bg-white/5">
            Tour unavailable
          </Badge>
          <h1 className="text-3xl font-semibold text-foreground sm:text-4xl">
            We can’t find that itinerary.
          </h1>
          <p className="mx-auto max-w-lg text-sm sm:text-base">
            The tour you’re looking for might have just sold out or doesn’t exist yet. Explore other
            cinematic journeys curated by our travel architects.
          </p>
          <div className="flex justify-center">
            <Button className="rounded-full shadow-glow" asChild>
              <Link to="/tours">
                Browse all tours
                <ArrowRight className="ml-2 h-4 w-4" />
              </Link>
            </Button>
          </div>
        </div>
      </div>
    );
  }

  const recommendedTours = tours.filter((item) => item.id !== tour.id).slice(0, 3);

  return (
    <div className="min-h-screen bg-noise-texture pb-24">
      <div className="relative overflow-hidden">
        <div className="absolute inset-0">
          <img
            src={tour.heroImage}
            alt={tour.title}
            className="h-full w-full object-cover"
            loading="lazy"
          />
          <div className="absolute inset-0 bg-gradient-to-b from-black/70 via-black/60 to-black/20" />
        </div>
        <div className="relative container flex flex-col gap-10 pb-20 pt-24 text-white">
          <div className="flex items-center justify-between text-sm">
            <Button variant="ghost" className="rounded-full border border-white/20 bg-white/10 text-white" asChild>
              <Link to="/tours">
                <ArrowLeft className="mr-2 h-4 w-4" />
                Back to tours
              </Link>
            </Button>
            <Button variant="ghost" className="rounded-full border border-white/20 bg-white/10 text-white">
              <Share2 className="mr-2 h-4 w-4" />
              Share
            </Button>
          </div>
          <div className="grid gap-6 lg:grid-cols-[minmax(0,1fr)_380px] lg:items-end">
            <div className="space-y-6">
              <Badge variant="muted" className="w-fit rounded-full bg-white/20 text-xs text-white">
                {tour.region}
              </Badge>
              <h1 className="text-4xl font-semibold tracking-tight sm:text-5xl md:text-6xl">
                {tour.title}
              </h1>
              <p className="text-base text-white/80 sm:text-lg">{tour.description}</p>
              <div className="flex flex-wrap gap-6 text-sm text-white/80">
                <span className="flex items-center gap-2">
                  <MapPin className="h-4 w-4" />
                  {tour.location}
                </span>
                <span className="flex items-center gap-2">
                  <Clock className="h-4 w-4" />
                  {tour.duration}
                </span>
                <span className="flex items-center gap-2">
                  <Users className="h-4 w-4" />
                  Up to {tour.maxGroupSize} travelers
                </span>
                <span className="flex items-center gap-2">
                  <Star className="h-4 w-4 fill-current text-yellow-300" />
                  {tour.rating.toFixed(1)} ({tour.reviews} reviews)
                </span>
              </div>
            </div>
            <div className="rounded-3xl border border-white/20 bg-white/10 p-6 backdrop-blur">
              <p className="text-xs uppercase tracking-[0.32em] text-white/70">Reserve your spot</p>
              <h2 className="mt-3 text-3xl font-semibold">{tour.price}</h2>
              <p className="mt-2 text-sm text-white/80">
                Tailor your package, sync with concierge, and unlock member-only upgrades.
              </p>
              <div className="mt-6 flex flex-col gap-3">
                <Button className="w-full rounded-full shadow-glow">Start booking</Button>
                <Button variant="ghost" className="w-full rounded-full border border-white/20 bg-transparent text-white">
                  Schedule a call
                </Button>
              </div>
              <p className="mt-4 text-xs text-white/60">
                Flexible rescheduling up to 21 days prior ・ Carbon offset included ・ Concierge on standby
              </p>
            </div>
          </div>
        </div>
      </div>

      <main className="container space-y-20 pt-16">
        <section className="grid gap-8 lg:grid-cols-[minmax(0,1fr)_360px]">
          <div className="space-y-8">
            <div className="grid gap-4 rounded-3xl border border-white/10 bg-white/[0.03] p-6 backdrop-blur">
              <h2 className="text-xl font-semibold text-foreground sm:text-2xl">
                What’s included in this journey
              </h2>
              <div className="grid gap-3 text-sm text-muted-foreground sm:grid-cols-2">
                {tour.highlights.map((highlight) => (
                  <div
                    key={highlight}
                    className="flex items-center gap-3 rounded-2xl border border-white/5 bg-white/[0.02] px-3 py-3"
                  >
                    <Compass className="h-4 w-4 text-primary" />
                    {highlight}
                  </div>
                ))}
              </div>
            </div>

            <div className="space-y-6">
              <SectionHeading
                eyebrow="The flow"
                title="Itinerary snapshots"
                description="Designed for explorers who crave narrative-driven adventures with time to breathe."
              />
              <div className="space-y-4">
                {tour.itinerary.map((item) => (
                  <div
                    key={item.day}
                    className="rounded-3xl border border-white/10 bg-white/[0.03] p-6 backdrop-blur"
                  >
                    <div className="flex flex-wrap items-center justify-between gap-3 text-sm text-muted-foreground">
                      <span className="font-semibold text-primary">{item.day}</span>
                      <span>{item.title}</span>
                    </div>
                    <p className="mt-3 text-sm text-muted-foreground/90">{item.description}</p>
                  </div>
                ))}
              </div>
            </div>
          </div>

          <div className="space-y-6">
            <div className="grid gap-3 rounded-3xl border border-white/10 bg-white/[0.03] p-5">
              <h3 className="text-sm font-semibold uppercase tracking-wide text-muted-foreground/70">
                Journey overview
              </h3>
              <div className="space-y-3 text-sm text-muted-foreground">
                {tour.overview.map((item) => (
                  <div
                    key={item.label}
                    className="flex items-center justify-between rounded-2xl border border-white/5 bg-white/[0.02] px-4 py-3"
                  >
                    <span className="text-muted-foreground/70">{item.label}</span>
                    <span className="font-medium text-foreground">{item.value}</span>
                  </div>
                ))}
              </div>
            </div>

            <div className="space-y-4 rounded-3xl border border-white/10 bg-white/[0.03] p-5">
              <h3 className="text-sm font-semibold uppercase tracking-wide text-muted-foreground/70">
                Photo vibe check
              </h3>
              <div className="grid grid-cols-2 gap-3">
                {tour.gallery.map((image) => (
                  <div key={image} className="overflow-hidden rounded-2xl">
                    <img src={image} alt="Tour gallery" loading="lazy" className="h-full w-full object-cover" />
                  </div>
                ))}
              </div>
            </div>
          </div>
        </section>

        <section className="space-y-8">
          <SectionHeading
            eyebrow="Packages"
            title="Choose your pace and level of personalization"
            description="Each package can be tuned with optional modules—think private creators, culinary collaborations, or wellness upgrades."
          />
          <div className="grid gap-6 md:grid-cols-2">
            {tour.packages.map((packageOption) => (
              <Card key={packageOption.id} className="border-white/10 bg-white/[0.03] backdrop-blur">
                <CardHeader>
                  <Badge variant="outline" className="w-fit border-primary/40 text-primary">
                    {packageOption.name}
                  </Badge>
                  <CardTitle className="text-2xl">{packageOption.price}</CardTitle>
                  <CardDescription className="text-sm text-muted-foreground">
                    {packageOption.description}
                  </CardDescription>
                </CardHeader>
                <CardContent className="space-y-3 text-sm text-muted-foreground">
                  {packageOption.perks.map((perk) => (
                    <div key={perk} className="flex items-center gap-3">
                      <div className="flex h-7 w-7 items-center justify-center rounded-full bg-primary/15 text-primary">
                        •
                      </div>
                      {perk}
                    </div>
                  ))}
                </CardContent>
                <div className="border-t border-white/5 bg-white/[0.02] px-6 py-4">
                  <Button className="w-full rounded-full">Request this package</Button>
                </div>
              </Card>
            ))}
          </div>
        </section>

        <section className="space-y-6">
          <SectionHeading
            eyebrow="Similar energy"
            title="Other journeys you might love"
            description="Mix and match upcoming adventures or add on a mini extension for a longer escape."
          />
          <div className="grid gap-6 md:grid-cols-3">
            {recommendedTours.map((item) => (
              <Card key={item.id} className="border-white/10 bg-white/[0.03] backdrop-blur">
                <div className="h-40 overflow-hidden rounded-3xl">
                  <img src={item.image} alt={item.title} className="h-full w-full object-cover" loading="lazy" />
                </div>
                <CardHeader className="space-y-1">
                  <Badge variant="muted" className="w-fit rounded-full bg-white/10 text-xs">
                    {item.region}
                  </Badge>
                  <CardTitle className="text-lg">{item.title}</CardTitle>
                  <CardDescription className="flex items-center gap-2 text-sm">
                    <MapPin className="h-4 w-4" />
                    {item.location}
                  </CardDescription>
                </CardHeader>
                <CardContent className="space-y-2 text-sm text-muted-foreground">
                  <p>{item.description.slice(0, 120)}…</p>
                  <div className="flex items-center gap-2 text-primary">
                    <Star className="h-4 w-4 fill-current" />
                    {item.rating.toFixed(1)}
                    <span className="text-xs text-muted-foreground/70">({item.reviews})</span>
                  </div>
                </CardContent>
                <div className="flex items-center justify-between border-t border-white/5 bg-white/[0.02] px-6 py-4 text-sm">
                  <span className="font-semibold text-primary">{item.price}</span>
                  <Button variant="ghost" className="text-sm" asChild>
                    <Link to={`/tours/${item.id}`}>
                      View
                      <ArrowRight className="ml-2 h-4 w-4" />
                    </Link>
                  </Button>
                </div>
              </Card>
            ))}
          </div>
        </section>
      </main>
    </div>
  );
}
