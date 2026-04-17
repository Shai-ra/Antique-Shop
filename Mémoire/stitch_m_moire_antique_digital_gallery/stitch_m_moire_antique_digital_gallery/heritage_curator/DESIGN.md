# Design System: The Curated Heritage

## 1. Overview & Creative North Star: "The Digital Curator"
This design system moves beyond the transactional nature of e-commerce to create a digital experience that feels like an invitation to a private viewing. Our North Star, **"The Digital Curator,"** dictates that every interface should feel intentional, quiet, and authoritative. 

We break the "template" look by rejecting the rigid, boxy constraints of modern web design. Instead, we embrace **intentional asymmetry**—placing high-resolution imagery slightly off-center, overlapping typography over image edges, and utilizing expansive white space (or "cream space") to let products breathe. This is not a shop; it is a gallery.

## 2. Colors & Surface Philosophy
The palette is rooted in the materials of antiquity: vellum, gold leaf, and polished mahogany.

### The "No-Line" Rule
To maintain a premium, seamless feel, **1px solid borders are strictly prohibited** for sectioning. Boundaries must be defined through background color shifts. For example, a `surface-container-low` section should sit against a `background` floor to create a natural, architectural break without the "cheapness" of a hairline stroke.

### Surface Hierarchy & Nesting
Treat the UI as a series of physical layers—stacked sheets of fine parchment.
*   **Base Layer:** `surface` (#fbfbe2) for the primary canvas.
*   **Subtle Depth:** Use `surface-container-low` (#f5f5dc) for secondary content areas.
*   **Active Focus:** Use `surface-container-highest` (#e4e4cc) to draw the eye to interactive panels or sidebars.
*   **The "Glass & Gradient" Rule:** For floating elements like navigation bars or quick-view modals, use a backdrop-blur (12px+) with a semi-transparent `surface` color (85% opacity). This creates a "frosted glass" effect that allows the rich heritage colors to bleed through softly.

### Signature Textures
Apply a subtle linear gradient to main CTAs (from `primary` to `primary_container`) to mimic the luster of brushed gold. This prevents the "flatness" of digital-first brands and adds a tactile, metallic soul to the interface.

## 3. Typography: Editorial Authority
Our typography is our voice—academic yet accessible.

*   **Display & Headlines (Noto Serif):** Used for storytelling and product titles. The high contrast of Noto Serif reflects the elegance of *Garamond* and *Cinzel*. Use `display-lg` for hero statements, ensuring tight letter-spacing for a sophisticated, "locked-in" look.
*   **Titles & Body (Newsreader):** This serif is optimized for readability. It handles the "storytelling" aspect of antique descriptions. Use `body-lg` for long-form provenance text to ensure it feels like a physical auction catalog.
*   **Labels (Work Sans):** Use this clean sans-serif sparingly for functional metadata (SKUs, dimensions, price). It provides a necessary "modern tool" contrast to the heritage serifs, ensuring the interface remains usable.

## 4. Elevation & Depth
We eschew the "shadow-heavy" look of Material Design in favor of **Tonal Layering**.

*   **The Layering Principle:** Place a `surface-container-lowest` card (Pure White) onto a `surface-container-low` section. The contrast in lightness creates a "lift" that feels organic and light-filled.
*   **Ambient Shadows:** If an object must float (e.g., a high-end vase in a product modal), use a shadow with a 40px blur at 6% opacity. Use the `on-surface` color (a deep olive-black) as the shadow tint rather than pure grey.
*   **The "Ghost Border" Fallback:** If accessibility requires a container boundary, use `outline-variant` at 15% opacity. It should be felt, not seen.

## 5. Components

### Buttons: The "Gold Leaf" Interaction
*   **Primary:** `primary` (#775a19) background with `on-primary` (White) text. Use a `md` (0.375rem) corner radius. On hover, transition to `primary_container` with a subtle gold inner-glow.
*   **Secondary:** No fill. Use a `Ghost Border` and `primary` text. This is for "View Provenance" or "Request Information."

### Input Fields: The "Vellum" Field
*   **Style:** Minimalist. No background fill—only a bottom border using `outline-variant`. 
*   **Focus State:** The bottom border transforms into a 2px `primary` (Gold) line. Labels use `label-md` and float above the field in `on-surface-variant`.

### Cards: The "Museum Plinth"
*   **Layout:** Forbid the use of divider lines. 
*   **Imagery:** Images should take up 100% of the card width, featuring a soft "inner shadow" on the bottom to let white text sit over the image if necessary.
*   **Spacing:** Use generous 24px padding (`xl`) between the image and the metadata to convey luxury.

### Lists: The "Auction Ledger"
*   **Structure:** Use background alternating shifts (`surface` to `surface-container-low`) instead of lines to separate items in a list. This mimics the look of a vintage ledger.

## 6. Do’s and Don’ts

### Do:
*   **Do** use asymmetrical margins. A 15% left margin and a 5% right margin can make a product page feel like a high-end magazine layout.
*   **Do** use "Natural White." Avoid #FFFFFF for backgrounds; use the `surface` (#fbfbe2) ivory tone to reduce eye strain and feel "aged."
*   **Do** utilize large, high-resolution imagery with a "soft focus" background to emphasize the antique's texture.

### Don’t:
*   **Don’t** use high-speed animations. Transitions should be "Slow & Intentional" (e.g., 400ms ease-out) to mimic the deliberate pace of an auction house.
*   **Don’t** use "saturated" colors for errors. Even the `error` state should be slightly muted to fit the heritage palette.
*   **Don’t** use standard "heavy" icons. Use 1pt stroke icons that match the `primary` gold color.