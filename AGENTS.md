# Vitalia.ai Android UI

## Aim

Build the Android user interface for Vitalia.ai, an AI-assisted food-scanning app. A user scans a packaged food barcode to see a personalized product score and clear information about its ingredients. Present scores and ingredient details as helpful product information, and make the personalization understandable in the UI.

## App identity

- Product/UI name: **Vitalia.ai**
- Android application ID and Kotlin namespace: `ai.vitalia.android`
- Platform: Android
- Primary UI language: Kotlin with Jetpack Compose and Material 3

## Design source: Stitch

Use the following Stitch project as the visual reference and source for the initial app screens:

- Project title: **MIGRATED COPY of WhatsApp Visual Design System** (the title is ambiguous, but this is the correct Vitalia.ai design project)
- Project ID: `16783829926566158526`
- Project type: `DESIGN_V2`; visibility: private
- The canvas contains 17 screen instances and a separate Design System instance. The screen content is Vitalia.ai despite the migrated project title.
- Screens include starting, login, sign up, onboarding 1 and 2, home, profile, search, and product detail in dark and light variants. The current Stitch canvas includes a `starting(Light)` screen; recheck the canvas inventory when needed.
- Treat the Stitch screens and the project's Design System canvas item as the source of truth for layout, visual styling, copy, and component behavior. Inspect the screen designs before implementing each screen. Do not assume the project title describes the app.
- Barcode scanning is a core product flow, but its dedicated screen will be designed and implemented later. The current UI milestone is based on the screens already in this Stitch project.

## Technology and repository conventions

- Kotlin `2.2.10` and Gradle Kotlin DSL.
- Jetpack Compose is enabled; use Compose UI, Material 3, and the existing Compose theme under `app/src/main/java/ai/vitalia/android/ui/theme/`.
- Android application module: `app`; minimum SDK: 26.
- Keep UI code in Kotlin and follow the existing `ai.vitalia.android` package structure.
- Prefer reusable composables and state-driven UI. Keep screen presentation separate from barcode, AI/scoring, and persistence integrations; use representative local UI state/data until those services are part of scope.
- Use Material icons for UI icons in new and updated screens.
- Preserve accessibility: meaningful labels, readable contrast, scalable text, and touch targets.

## UI implementation plan

1. **Inspect the source designs** — Review all Stitch screen instances and the Design System item. Record shared colors, typography, spacing, shapes, icons, and navigation patterns. Resolve differences between dark and light screen sets from the actual designs.
2. **Set up the UI foundation** — Define or refine Compose theme tokens for both color modes, typography, shapes, and shared spacing. Add reusable elements used across screens, such as buttons, fields, cards, score presentation, and bottom navigation.
3. **Implement entry and personalization** — Build starting, login, sign-up, and onboarding screens. Keep form and selection state in Compose and make primary actions navigate through the flow.
4. **Implement the main app surfaces** — Build home, search, profile, and product detail screens from Stitch. Use sample product and profile data to make each screen render meaningfully.
5. **Connect navigation and screen state** — Wire entry, onboarding, home, search, profile, and product detail destinations. Preserve an appropriate back path and selected navigation state.
6. **Polish responsive and accessibility behavior** — Check compact device sizes, system bars/insets, dark and light appearance, text scaling, semantics, and touch target sizes.
7. **Design and add barcode scanning later** — Once the main app UI is in place, create the scanner design and implement its camera permission/loading/error/scan states and manual barcode entry path.
8. **Verify the implementation** — Build and review the app on representative Android screen sizes, compare the implemented UI against the Stitch source, and address visual or navigation gaps.

## Working guidance

- Light mode is the current development focus. The app temporarily defaults to light until the remaining light screens are implemented; a profile toggle selection takes precedence and is stored. Once light mode is complete, remove the development override so the device appearance is the default.
- Implement requested UI work in the existing Android app rather than creating a separate web UI.
- Keep Stitch as the design reference; if a design detail is unclear, inspect the source screen before inventing a pattern.
- Do not imply that a personalized score is a medical diagnosis. Use concise explanatory context where score or ingredient information appears.
- Update this file if the product scope, design source, or agreed implementation approach changes.
