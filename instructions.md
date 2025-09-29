Vibe Coding Master Plan: AI-Powered Tourism Platform (MongoDB Microservices Edition)
1. The Big Picture: Our Core Mission

Our Goal: To collaboratively build a beautiful, modern, and fully functional Tourism Management Platform. We're creating a dual-experience application: a stunning, public-facing website for tourists and a powerful, data-driven dashboard for administrators.

The Vibe:

    Aesthetics: Modern, clean, visually stunning. Think high-end travel blogs and premium booking sites. We'll use gradients, high-quality imagery, and smooth micro-interactions.

    Technology: A robust microservices backend powers a sleek, responsive frontend. We'll use Spring Boot with Spring Cloud for the backend, MongoDB as our single database, and React with TypeScript and shadcn/ui for the frontend.

    User Experience: The tourist experience should be seamless and inspiring. The admin experience must be efficient and insightful.

Your Role as my AI Partner: You are my senior full-stack development partner. I will guide the overall vision and provide specific tasks from our plan. You will generate high-quality, production-ready code, offer expert suggestions, and help me think through complex problems.
2. The Overall Game Plan: Phased Development

We will build this application in logical phases, focusing on one major piece of functionality at a time. This ensures we have a solid foundation before moving to the next feature.

    Phase 1: The Backend Foundation (Core Logic & API)

    Phase 2: The Public-Facing Experience (Tourist UI)

    Phase 3: The Control Center (Admin Dashboard UI)

    Phase 4: Advanced Features & Polish

3. Phase 1: The Backend Foundation (Core Logic & API)

Objective: Build a microservices architecture using Spring Boot and MongoDB, with a core service for main operations and a separate service for itineraries.
Step 1.1: Core Service & Database Setup

    Your Task: Design and create the core document models (Tour, Package, Booking, User) and their corresponding Spring Data MongoDB repositories in a tourism-core-service application.

    Key Considerations:

        Use a single MongoDB database for all data.

        Implement optimistic locking using @Version for the Package document to handle concurrent updates.

        Establish clear relationships between documents, typically by storing IDs.

Step 1.2: Itinerary Microservice

    Your Task: Create a separate itinerary-service Spring Boot application. Design an Itinerary document model that links to a tourId. Implement its repository and basic CRUD business logic.

Step 1.3: Business Logic Implementation

    Your Task: In the tourism-core-service, implement the service layer for Tour, Package, and Booking management.

    Key Features:

        Full CRUD operations for tours and packages.

        A booking process that checks for availability.

        Logic to create a detailed history/log for each booking.

Step 1.4: Security, API Gateway, and Communication

    Your Task:

        Implement Spring Security with JWT in the tourism-core-service for authentication (/api/auth/register, /api/auth/login) and role-based authorization (TOURIST, ADMIN).

        Set up an API Gateway to be the single entry point for the frontend.

        Configure the gateway to route traffic to the tourism-core-service and itinerary-service.

        Implement Feign Client for inter-service communication (e.g., core service fetching itinerary details).

4. Phase 2: The Public-Facing Experience (Tourist UI)

Objective: Create the beautiful, responsive, and interactive website for tourists. We will heavily leverage shadcn/ui for a polished, modern look.
Key shadcn/ui Components to Use:

    Layout & Buttons: Card, Button, Badge, Separator

    Forms & Inputs: Input, Select, Calendar, Checkbox, Dialog, Sheet

    Feedback & Display: Toast, Alert, Avatar, Pagination, Table

Step 2.1: The Landing Page

    Your Task: Create a stunning, single-file App.tsx containing the landing page.

    Key Components:

        A hero section with a captivating travel image and a call-to-action Button.

        A search bar for destinations and dates (UI only for now).

        A grid of "Featured Tours" using Card components.

        A section for customer testimonials.

        A modern footer.

Step 2.2: Tour Browsing & Details

    Your Task: Implement the tour browsing and details pages within our single-page application.

    Features:

        Tours Page: A layout with a filter sidebar and a grid of TourCard components connected to the API. Use Pagination.

        Tour Details Page: A view showing an image gallery, detailed description, and package options fetched from the API.

Step 2.3: Authentication & Account Page

    Your Task: Build the UI for user authentication and a unified account page.

    Components:

        Login/Register: Clean forms in a Dialog or separate page using Input and Button.

        Booking Form: On the Tour Details page, a form for authenticated users to book a tour.

        My Account Page: A protected route for logged-in users. Use Tabs to switch between "My Trips" (listing bookings in a Table) and "Profile".

5. Phase 3: The Control Center (Admin Dashboard UI)

Objective: Build a streamlined, comprehensive dashboard for administrators using the same React application and shadcn/ui components.
Step 3.1: Dashboard Layout & Overview

    Your Task: Design the main layout for the /admin route.

    Components:

        A persistent sidebar navigation.

        An overview page with metric Card components and placeholder charts (recharts).

Step 3.2: Tour & Package Management

    Your Task: Create a unified UI for managing tours and packages.

    Features:

        Use a Table with search and filtering to display all tours.

        Use a Dialog or Sheet with a form to Create and Edit tours and their associated packages.

Step 3.3: Booking & User Management

    Your Task: Build a consolidated interface for managing bookings and users.

    Features:

        Create a single "Management" page with Tabs to switch between "Bookings" and "Users".

        Use an advanced Table for viewing and managing all bookings in one tab, and users in the other.

6. General Instructions & Best Practices

    One Thing at a Time: I will request one component or feature at a time. Please focus solely on the current task.

    Context is Key: I will start each new request by stating which Phase and Step we are on.

    Code Quality: Generate clean, well-commented, and complete code. Always use TypeScript and ensure type safety.

    Responsiveness: All UI components must be mobile-first and fully responsive.

    State Management: Use React Context for simple global state (like user authentication) and React Query/TanStack Query for all server state and API interactions.

    Error Handling: Gracefully handle API errors and loading states in the UI. Use skeleton loaders or spinners to indicate loading.
