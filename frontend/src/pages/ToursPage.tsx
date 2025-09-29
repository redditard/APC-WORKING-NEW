import { useEffect, useMemo, useState } from "react";
import { Link } from "react-router-dom";
import {
  ArrowRight,
  Filter,
  MapPin,
  SlidersHorizontal,
  Sparkles,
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
  CardFooter,
  CardHeader,
  CardTitle,
} from "@/components/ui/card";
import { Input } from "@/components/ui/input";
import { Separator } from "@/components/ui/separator";
import { cn } from "@/lib/utils";
import { Tour, tours } from "@/data/tours";

const pageSize = 6;

const unique = (values: string[]) => Array.from(new Set(values)).sort();

const regions = unique(tours.map((tour) => tour.region));
const themes = unique(tours.flatMap((tour) => tour.themes));
const difficulties = ["Leisure", "Moderate", "Adventurous"] as const;

export default function ToursPage() {
  const [search, setSearch] = useState("");
  const [selectedRegions, setSelectedRegions] = useState<string[]>([]);
  const [selectedThemes, setSelectedThemes] = useState<string[]>([]);
  const [selectedDifficulty, setSelectedDifficulty] = useState<
    Tour["difficulty"] | ""
  >("");
  const [maxGroupSize, setMaxGroupSize] = useState<number | null>(null);
  const [page, setPage] = useState(1);

  useEffect(() => {
    setPage(1);
  }, [search, selectedRegions, selectedThemes, selectedDifficulty, maxGroupSize]);

  const filteredTours = useMemo(() => {
    return tours.filter((tour) => {
      const matchesSearch = tour.title.toLowerCase().includes(search.toLowerCase());
      const matchesRegion =
        selectedRegions.length === 0 || selectedRegions.includes(tour.region);
      const matchesTheme =
        selectedThemes.length === 0 || tour.themes.some((theme) => selectedThemes.includes(theme));
      const matchesDifficulty =
        selectedDifficulty === "" || tour.difficulty === selectedDifficulty;
      const matchesGroupSize =
        maxGroupSize === null || tour.maxGroupSize <= maxGroupSize;

      return (
        matchesSearch &&
        matchesRegion &&
        matchesTheme &&
        matchesDifficulty &&
        matchesGroupSize
      );
    });
  }, [search, selectedRegions, selectedThemes, selectedDifficulty, maxGroupSize]);

  const totalPages = Math.max(1, Math.ceil(filteredTours.length / pageSize));

  const paginatedTours = filteredTours.slice((page - 1) * pageSize, page * pageSize);

  function toggleValue(list: string[], value: string, setter: (next: string[]) => void) {
    setter(list.includes(value) ? list.filter((item) => item !== value) : [...list, value]);
  }

  return (
    <div className="min-h-screen bg-noise-texture pb-24">
      <header className="relative overflow-hidden border-b border-white/10 bg-gradient-to-b from-white/[0.02] to-transparent">
        <div className="absolute inset-0 -z-10">
          <div className="absolute left-1/2 top-20 h-72 w-72 -translate-x-1/2 rounded-full bg-primary/40 blur-[140px]" />
          <div className="absolute -left-16 bottom-10 h-64 w-64 rounded-full bg-secondary/30 blur-[120px]" />
        </div>
        <div className="container flex flex-col gap-6 py-16">
          <Badge variant="muted" className="w-fit rounded-full px-4 py-2">
            <Sparkles className="mr-2 h-4 w-4 text-primary" />
            Curated Journeys
          </Badge>
          <div className="grid gap-6 lg:grid-cols-[minmax(0,1fr)_360px]">
            <div className="space-y-4">
              <h1 className="text-4xl font-semibold tracking-tight sm:text-5xl md:text-6xl">
                Discover cinematic itineraries designed with data and heart.
              </h1>
              <p className="text-base text-muted-foreground sm:text-lg">
                Filter by region, vibe, or pace to find the journey that resonates. Every tour syncs with
                our microservices backend to surface live availability and bespoke packages.
              </p>
            </div>
            <div className="rounded-3xl border border-white/10 bg-white/5 p-6 backdrop-blur-lg">
              <p className="text-sm font-medium uppercase tracking-[0.28em] text-muted-foreground/70">
                Quick search
              </p>
              <div className="mt-4 space-y-4">
                <Input
                  value={search}
                  onChange={(event) => setSearch(event.target.value)}
                  placeholder="Search destinations or keywords"
                  className="h-11 rounded-full border-white/10 bg-white/10"
                />
                <div className="flex items-center justify-between text-xs uppercase tracking-wide text-muted-foreground/70">
                  <span>{filteredTours.length} experiences</span>
                  <span>{totalPages} pages</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </header>

      <div className="container grid gap-10 pt-10 lg:grid-cols-[280px_minmax(0,1fr)]">
        <aside className="space-y-8 rounded-3xl border border-white/10 bg-white/[0.04] p-6 backdrop-blur">
          <div className="flex items-center justify-between">
            <p className="text-sm font-semibold uppercase tracking-[0.28em] text-muted-foreground/70">
              Filters
            </p>
            <Button
              variant="ghost"
              className="h-8 rounded-full px-3 text-xs text-muted-foreground"
              onClick={() => {
                setSelectedRegions([]);
                setSelectedThemes([]);
                setSelectedDifficulty("");
                setMaxGroupSize(null);
              }}
            >
              Reset
            </Button>
          </div>

          <div className="space-y-4">
            <h3 className="text-sm font-semibold uppercase tracking-wide text-muted-foreground/70">
              Region
            </h3>
            <div className="flex flex-wrap gap-3">
              {regions.map((region) => (
                <button
                  key={region}
                  type="button"
                  onClick={() => toggleValue(selectedRegions, region, setSelectedRegions)}
                  className={cn(
                    "rounded-full border px-4 py-2 text-sm transition",
                    selectedRegions.includes(region)
                      ? "border-primary/60 bg-primary/20 text-primary"
                      : "border-white/10 bg-white/5 text-muted-foreground hover:border-white/20",
                  )}
                >
                  {region}
                </button>
              ))}
            </div>
          </div>

          <div className="space-y-4">
            <h3 className="text-sm font-semibold uppercase tracking-wide text-muted-foreground/70">
              Themes
            </h3>
            <div className="flex flex-wrap gap-3">
              {themes.map((theme) => (
                <button
                  key={theme}
                  type="button"
                  onClick={() => toggleValue(selectedThemes, theme, setSelectedThemes)}
                  className={cn(
                    "rounded-full border px-4 py-1.5 text-sm transition",
                    selectedThemes.includes(theme)
                      ? "border-primary/60 bg-primary/20 text-primary"
                      : "border-white/10 bg-white/5 text-muted-foreground hover:border-white/20",
                  )}
                >
                  {theme}
                </button>
              ))}
            </div>
          </div>

          <div className="space-y-4">
            <h3 className="text-sm font-semibold uppercase tracking-wide text-muted-foreground/70">
              Difficulty
            </h3>
            <div className="flex flex-wrap gap-3">
              {difficulties.map((difficulty) => (
                <button
                  key={difficulty}
                  type="button"
                  onClick={() =>
                    setSelectedDifficulty((current) =>
                      current === difficulty ? "" : difficulty,
                    )
                  }
                  className={cn(
                    "rounded-full border px-4 py-1.5 text-sm transition",
                    selectedDifficulty === difficulty
                      ? "border-primary/60 bg-primary/20 text-primary"
                      : "border-white/10 bg-white/5 text-muted-foreground hover:border-white/20",
                  )}
                >
                  {difficulty}
                </button>
              ))}
            </div>
          </div>

          <div className="space-y-4">
            <h3 className="text-sm font-semibold uppercase tracking-wide text-muted-foreground/70">
              Max group size
            </h3>
            <div className="flex items-center gap-3 rounded-full border border-white/10 bg-white/5 px-4 py-2">
              <Users className="h-4 w-4 text-muted-foreground/60" />
              <input
                type="number"
                min={2}
                max={24}
                value={maxGroupSize ?? ""}
                placeholder="Up to"
                onChange={(event) =>
                  setMaxGroupSize(event.target.value ? Number(event.target.value) : null)
                }
                className="w-full bg-transparent text-sm outline-none"
              />
            </div>
          </div>
        </aside>

        <section className="space-y-10">
          <div className="flex flex-col gap-6 rounded-3xl border border-white/10 bg-white/[0.04] p-6 backdrop-blur lg:flex-row lg:items-center lg:justify-between">
            <div className="space-y-2">
              <p className="text-xs uppercase tracking-[0.32em] text-muted-foreground">
                Showing {paginatedTours.length} of {filteredTours.length} curated escapes
              </p>
              <h2 className="text-2xl font-semibold text-foreground sm:text-3xl">
                Tailor the vibe. We’ll handle the logistics.
              </h2>
            </div>

            <div className="flex gap-3">
              <Button variant="outline" className="rounded-full border-white/10 bg-white/5 text-sm">
                <SlidersHorizontal className="mr-2 h-4 w-4" />
                Save preset
              </Button>
              <Button className="rounded-full text-sm shadow-glow" asChild>
                <Link to="/tours/aurora-odyssey">
                  Smart recommendations
                  <ArrowRight className="ml-2 h-4 w-4" />
                </Link>
              </Button>
            </div>
          </div>

          <div className="grid gap-6 md:grid-cols-2 xl:grid-cols-3">
            {paginatedTours.map((tour) => (
              <Card
                key={tour.id}
                className="group overflow-hidden border-white/10 bg-white/[0.03] backdrop-blur transition hover:border-white/20 hover:bg-white/[0.05]"
              >
                <div className="relative h-52">
                  <img
                    src={tour.image}
                    alt={tour.title}
                    className="h-full w-full object-cover transition duration-500 group-hover:scale-105"
                    loading="lazy"
                  />
                  <Badge className="absolute left-5 top-5 rounded-full bg-white/80 text-xs text-primary">
                    {tour.region}
                  </Badge>
                </div>
                <CardHeader className="space-y-1">
                  <CardTitle className="text-xl font-semibold">{tour.title}</CardTitle>
                  <CardDescription className="flex items-center gap-2 text-sm">
                    <MapPin className="h-4 w-4" />
                    {tour.location}
                  </CardDescription>
                </CardHeader>
                <CardContent className="space-y-4 text-sm text-muted-foreground">
                  <p>{tour.description}</p>
                  <div className="flex flex-wrap gap-2">
                    {tour.highlights.slice(0, 3).map((highlight) => (
                      <Badge key={highlight} variant="outline" className="border-white/20">
                        {highlight}
                      </Badge>
                    ))}
                  </div>
                </CardContent>
                <CardFooter className="flex flex-wrap items-center justify-between gap-3 text-sm">
                  <div className="flex items-center gap-3">
                    <span className="font-semibold text-primary">{tour.price}</span>
                    <Separator orientation="vertical" className="h-4" />
                    <span>{tour.duration}</span>
                  </div>
                  <div className="flex items-center gap-2 text-primary">
                    <Star className="h-4 w-4 fill-current" />
                    {tour.rating.toFixed(1)}
                    <span className="text-xs text-muted-foreground/70">({tour.reviews})</span>
                  </div>
                </CardFooter>
                <div className="flex items-center justify-between border-t border-white/5 bg-white/[0.02] px-6 py-4 text-sm">
                  <p className="font-medium text-muted-foreground">
                    Groups of up to {tour.maxGroupSize} ・ {tour.difficulty}
                  </p>
                  <Button variant="ghost" className="text-sm" asChild>
                    <Link to={`/tours/${tour.id}`}>
                      View details
                      <ArrowRight className="ml-2 h-4 w-4" />
                    </Link>
                  </Button>
                </div>
              </Card>
            ))}
          </div>

          <div className="flex items-center justify-between rounded-full border border-white/10 bg-white/[0.03] px-6 py-4 text-sm">
            <div className="flex items-center gap-2 text-muted-foreground">
              <Filter className="h-4 w-4" />
              Refine to surface the perfect vibe.
            </div>
            <div className="flex items-center gap-2">
              <Button
                variant="ghost"
                className="h-8 rounded-full px-3 text-xs"
                disabled={page === 1}
                onClick={() => setPage((current) => Math.max(1, current - 1))}
              >
                Previous
              </Button>
              <div className="flex items-center gap-2 text-xs text-muted-foreground">
                {Array.from({ length: totalPages }).map((_, index) => {
                  const pageNumber = index + 1;
                  return (
                    <button
                      key={pageNumber}
                      type="button"
                      onClick={() => setPage(pageNumber)}
                      className={cn(
                        "flex h-7 w-7 items-center justify-center rounded-full",
                        pageNumber === page
                          ? "bg-primary/80 text-background"
                          : "bg-white/5 text-muted-foreground hover:bg-white/10",
                      )}
                    >
                      {pageNumber}
                    </button>
                  );
                })}
              </div>
              <Button
                variant="ghost"
                className="h-8 rounded-full px-3 text-xs"
                disabled={page === totalPages}
                onClick={() => setPage((current) => Math.min(totalPages, current + 1))}
              >
                Next
              </Button>
            </div>
          </div>
        </section>
      </div>
    </div>
  );
}
