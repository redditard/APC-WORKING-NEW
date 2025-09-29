export type TourPackage = {
  id: string;
  name: string;
  description: string;
  price: string;
  perks: string[];
};

export type Tour = {
  id: string;
  title: string;
  location: string;
  region: string;
  heroImage: string;
  image: string;
  gallery: string[];
  duration: string;
  price: string;
  rating: number;
  reviews: number;
  difficulty: "Leisure" | "Moderate" | "Adventurous";
  maxGroupSize: number;
  highlights: string[];
  themes: string[];
  description: string;
  overview: {
    label: string;
    value: string;
  }[];
  itinerary: {
    day: string;
    title: string;
    description: string;
  }[];
  packages: TourPackage[];
};

export const tours: Tour[] = [
  {
    id: "aurora-odyssey",
    title: "Aurora Odyssey in the Arctic Sky",
    location: "Tromsø, Norway",
    region: "Europe",
    heroImage:
      "https://images.unsplash.com/photo-1489515217757-5fd1be406fef?auto=format&fit=crop&w=1600&q=80",
    image:
      "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?auto=format&fit=crop&w=1200&q=80",
    gallery: [
      "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?auto=format&fit=crop&w=1200&q=80",
      "https://images.unsplash.com/photo-1500534314209-a25ddb2bd429?auto=format&fit=crop&w=1200&q=80",
      "https://images.unsplash.com/photo-1521292270410-a8c0c66285a2?auto=format&fit=crop&w=1200&q=80",
    ],
    duration: "7 days",
    price: "$2,840",
    rating: 4.9,
    reviews: 184,
    difficulty: "Adventurous",
    maxGroupSize: 12,
    highlights: ["Glass igloo retreat", "Nightly aurora safaris", "Sami culinary lab"],
    themes: ["Adventure", "Luxury"],
    description:
      "Immerse yourself in the Arctic north where snow-dusted forests meet neon skies. Our Aurora Odyssey pairs design-forward lodgings with indigenous-led expeditions and astrophotography sessions.",
    overview: [
      { label: "Base Camp", value: "Arctic Panorama Lodge" },
      { label: "Season", value: "November – March" },
      { label: "Wellness", value: "Sauna, Ice plunge, Reindeer therapy" },
      { label: "Connectivity", value: "Starlink-powered workspace" },
    ],
    itinerary: [
      {
        day: "Day 1",
        title: "Scandinavian Welcome",
        description:
          "Arrive in Tromsø, private transfer to lodge, welcome dinner featuring reindeer carpaccio and Arctic cloudberries.",
      },
      {
        day: "Day 3",
        title: "Aurora Academy",
        description:
          "Nightly aurora chase with astrophotographer, daytime dog sledding through the Lyngen Alps, evening sauna ritual.",
      },
      {
        day: "Day 5",
        title: "Sami Cultural Immersion",
        description:
          "Meet Sami storytellers, visit reindeer ranch, craft traditional handicrafts, sample signature dishes around the lavvu fire.",
      },
    ],
    packages: [
      {
        id: "aurora-signature",
        name: "Signature Aurora",
        description: "All essentials plus guided experiences on every evening.",
        price: "$2,840",
        perks: ["5 guided aurora hunts", "Daily breakfast & dinner", "Thermal gear kit"],
      },
      {
        id: "aurora-bespoke",
        name: "Bespoke Creator",
        description: "For content creators needing extra production support and private hosts.",
        price: "$3,990",
        perks: ["Private photographer", "Helicopter night flight", "Dedicated concierge"],
      },
    ],
  },
  {
    id: "bali-reverie",
    title: "Bali Reverie: Temples, Surf, and Serenity",
    location: "Ubud & Uluwatu, Indonesia",
    region: "Asia",
    heroImage:
      "https://images.unsplash.com/photo-1519378058457-4c29a0a2efef?auto=format&fit=crop&w=1600&q=80",
    image:
      "https://images.unsplash.com/photo-1506744038136-46273834b3fb?auto=format&fit=crop&w=1200&q=80",
    gallery: [
      "https://images.unsplash.com/photo-1505253716362-afaea1d3dba3?auto=format&fit=crop&w=1200&q=80",
      "https://images.unsplash.com/photo-1521737604893-d14cc237f11d?auto=format&fit=crop&w=1200&q=80",
      "https://images.unsplash.com/photo-1455587734955-081b22074882?auto=format&fit=crop&w=1200&q=80",
    ],
    duration: "8 days",
    price: "$1,960",
    rating: 4.8,
    reviews: 236,
    difficulty: "Leisure",
    maxGroupSize: 16,
    highlights: ["Private jungle villa", "Balinese healing rituals", "Sunrise surf sessions"],
    themes: ["Wellness", "Culture"],
    description:
      "Recalibrate in Bali with a mix of soulful rituals, volcanic treks, and ocean-side design resorts. Ideal for small groups seeking balance between surf and serenity.",
    overview: [
      { label: "Signature Stay", value: "Architect villa in Ubud" },
      { label: "Season", value: "April – October" },
      { label: "Energy", value: "Sunrise surf + mindful evenings" },
      { label: "Cuisine", value: "Plant-forward, Balinese fine dining" },
    ],
    itinerary: [
      {
        day: "Day 2",
        title: "Temple Runway",
        description:
          "Guided visit through Tirta Empul followed by a water purification ceremony and chef table lunch in the rice terraces.",
      },
      {
        day: "Day 4",
        title: "Surf & Sound",
        description:
          "Sunrise surf coaching in Uluwatu, afternoon sound bath in private jungle pavilion, dinner at Michelin-starred Locavore.",
      },
      {
        day: "Day 6",
        title: "Volcanic Dawn",
        description:
          "Trek Mount Batur before dawn, aerial yoga cooldown, sunset champagne cruise along the Bukit coastline.",
      },
    ],
    packages: [
      {
        id: "bali-reset",
        name: "Reset Ritual",
        description: "Wellness-focused with daily spa experiences and mind-body guides.",
        price: "$1,960",
        perks: ["Daily spa rituals", "Private yoga instructor", "Chef curated menus"],
      },
      {
        id: "bali-producer",
        name: "Producer Suite",
        description: "For creators and founders hosting hybrid retreats or offsites.",
        price: "$2,780",
        perks: ["Ocean penthouse upgrade", "Event concierge", "Cinematic content kit"],
      },
    ],
  },
  {
    id: "andes-sojourn",
    title: "Andes Sojourn & Sacred Valley Trails",
    location: "Cusco, Peru",
    region: "South America",
    heroImage:
      "https://images.unsplash.com/photo-1559589689-577aabd1db4a?auto=format&fit=crop&w=1600&q=80",
    image:
      "https://images.unsplash.com/photo-1521292270410-a8c0c66285a2?auto=format&fit=crop&w=1200&q=80",
    gallery: [
      "https://images.unsplash.com/photo-1548786817-8cda0850464c?auto=format&fit=crop&w=1200&q=80",
      "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?auto=format&fit=crop&w=1200&q=80",
      "https://images.unsplash.com/photo-1521493799912-4035f18f0be3?auto=format&fit=crop&w=1200&q=80",
    ],
    duration: "9 days",
    price: "$2,420",
    rating: 5,
    reviews: 141,
    difficulty: "Moderate",
    maxGroupSize: 10,
    highlights: ["Glamping under the Andes", "Quechua culinary lab", "Machu Picchu sunrise access"],
    themes: ["Adventure", "Culture"],
    description:
      "Hike sacred valleys with world-class guides, dine in remote chef's tables, and step into Andean astronomy. Every moment balances luxury with lineage.",
    overview: [
      { label: "Altitude", value: "2,400 – 4,200 m" },
      { label: "Season", value: "May – September" },
      { label: "Movement", value: "Moderate trekking" },
      { label: "Hospitality", value: "Expedition glamping" },
    ],
    itinerary: [
      {
        day: "Day 1",
        title: "Cusco Acclimation",
        description:
          "Private arrival lounge, coca tea ritual, textile workshop with master weavers, welcome dinner at MAP Café.",
      },
      {
        day: "Day 3",
        title: "Sacred Valley Traverse",
        description:
          "Exclusive access to Moray terraces, picnic curated by Virgilio Martínez, sunset astronomy session with Quechua elders.",
      },
      {
        day: "Day 7",
        title: "Machu Picchu At Dawn",
        description:
          "First-light entry to Machu Picchu, private historian guide, helicopter transfer back to Cusco.",
      },
    ],
    packages: [
      {
        id: "andes-collective",
        name: "Collective Explorer",
        description: "Small group departures balancing comfort and culture.",
        price: "$2,420",
        perks: ["Expedition glamp", "Culinary tastings", "Private archeologist"],
      },
      {
        id: "andes-elite",
        name: "Elite Expedition",
        description: "Fully private with helicopter transfers and design-led stays.",
        price: "$4,550",
        perks: ["Helicopter legs", "Luxury camp upgrade", "Documentary filmmaker"],
      },
    ],
  },
  {
    id: "amalfi-luxe",
    title: "Amalfi Luxe: Coastal Escapes & Culinary Journeys",
    location: "Positano, Italy",
    region: "Europe",
    heroImage:
      "https://images.unsplash.com/photo-1491557345352-5929e343eb89?auto=format&fit=crop&w=1600&q=80",
    image:
      "https://images.unsplash.com/photo-1523906834658-6e24ef2386f9?auto=format&fit=crop&w=1200&q=80",
    gallery: [
      "https://images.unsplash.com/photo-1445019980597-93fa8acb246c?auto=format&fit=crop&w=1200&q=80",
      "https://images.unsplash.com/photo-1519823551278-64ac92734fb1?auto=format&fit=crop&w=1200&q=80",
      "https://images.unsplash.com/photo-1523906834658-6e24ef2386f9?auto=format&fit=crop&w=1200&q=80",
    ],
    duration: "6 days",
    price: "$3,320",
    rating: 4.9,
    reviews: 198,
    difficulty: "Leisure",
    maxGroupSize: 8,
    highlights: ["Private Riva yacht", "Michelin tastings", "Sunset coastal drives"],
    themes: ["Luxury", "Culinary"],
    description:
      "Sun-soaked cliffside mornings, limoncello workshops, and moonlit sea voyages. Amalfi Luxe is designed for refined travelers chasing the golden hour.",
    overview: [
      { label: "Anchor", value: "Le Sirenuse, Positano" },
      { label: "Season", value: "May – October" },
      { label: "Culinary", value: "3 Michelin experiences" },
      { label: "Style", value: "Convertible coastal drives" },
    ],
    itinerary: [
      {
        day: "Day 1",
        title: "Dolce Arrival",
        description:
          "Vintage Alfa Romeo transfer along the coast, rooftop aperitivo, curated tasting menu by Chef Gennaro Esposito.",
      },
      {
        day: "Day 2",
        title: "Sail & Savor",
        description:
          "Sunrise yacht charter to Capri's Blue Grotto, onboard sommelier, sunset piano bar at Villa Treville.",
      },
      {
        day: "Day 4",
        title: "Coastal Drive",
        description:
          "Private driver through Ravello and Amalfi, limoncello blending workshop, candlelit dinner in centuries-old villa.",
      },
    ],
    packages: [
      {
        id: "amalfi-signature",
        name: "Signature Coastal",
        description: "Balanced itinerary with curated tastings and daily yacht moments.",
        price: "$3,320",
        perks: ["Private yacht day", "Convertible car", "Sommelier pairings"],
      },
      {
        id: "amalfi-privato",
        name: "Privato",
        description: "For couples or founders desiring ultra bespoke coastal magic.",
        price: "$5,480",
        perks: ["Full villa buyout", "Chef-in-residence", "Sunset helicopter"],
      },
    ],
  },
];

export function getTourById(id: string) {
  return tours.find((tour) => tour.id === id);
}
