# Changelog

2026-11-11 22:45 — Tighten import confirmation and native sign model registration

- Reject duplicate JSON mapping keys and malformed mapping values instead of silently replacing declarations. Reject `waterlogged` properties on unsupported block families, including false values, while retaining reviewed stair, slab and chest conversions.
- Bind cached source/template metadata to the input fingerprint captured before reading it. Changed inputs require a fresh preview and cannot authorize conversion with stale cached world metadata.
- Register native 1.12.2 wood signs as rendered by their tile renderer, preventing repeated attempts to load nonexistent baked block models during startup and resource reloads. Sign items, artwork, text, placement and saved identities retain their existing behavior.

2026-11-12 04:40 — Repair potion compatibility, entity collision, Parched models and Stonecutter inputs

- 1.7.10: choose new automatic potion IDs after normal mod initialization, honoring occupied slots and persisted pack reservations. Keep existing allocations, world snapshots and handshakes; identify overwritten potion classes and clarify that explicit IDs assign initial identities rather than migrate saves.
- 1.7.10: guard spectator checks against null entities, absent worlds and unavailable client controllers. Apply Dolphin's Grace after horizontal water drag without competing with Combatives' constant injections, preserving ordinary and sprint swimming when the effect is absent.
- Both targets: prevent Allay in-wall suffocation and keep the 1.7.10 Vex safe while phasing. Grow pufferfish collision boxes only where they fit, preserving their centers and normal damage handling. Supply the released full-body Parched geometry and 64×64 UVs; let Parched and Husks sink without drowning, retaining the existing 1.7.10 Husk conversion.
- Restore Frog and Creaking sound hooks and resource requests on 1.7.10, and supply feeding/attack and heart-bound hit reactions on both targets using existing released events. Correct Deepslate brick wall sounds on 1.7.10 and tile sound selection on 1.12.2.
- 1.7.10: use terrain skylight and adjacent supports for new Mesa mineshaft cobwebs so night-time surface generation cannot leave unsupported webs. Existing structures and worlds are retained.
- Extend Stonecutter material inputs through exact OreDictionary entries, including optional Chisel variants and legacy Chisel polished stone. Retain existing conversions, feature gates, native output counts and duplicate filtering; add the missing 1.12.2 chiseled-resin conversion.
- Both targets: replace the generic text-list workstation screens with native-sized Stonecutter, Loom, Grindstone and Cartography Table layouts. Show real recipe icons and counts, wheel/drag scrolling, selected and hovered states, banner-pattern previews, map operation previews and invalid-input indicators. Retain the existing server-owned selections, material consumption, templates, repairs, map operations and inventory actions.
- 1.12.2: replace the Smithing Table's placeholder chest background with the dedicated three-input smithing artwork and matching slots, localized labels and invalid-recipe indicator. Retain smithing recipes, template rules, equipment data and native item movement.
- Both targets: replace the Crafter's dispenser screen with its released layout, disabled-slot sprites, redstone indicator and a server-synchronized recipe preview that cannot be extracted. Replace the Lectern's plain panel with the native book artwork and page arrows, retaining server-owned page turns, taking books and overflow navigation.

2026-11-12 12:56 — Restore Husk and Parched drowning

- Both targets: remove underwater-breathing immunity from Husks and Parched so submerged mobs lose air, take normal drowning damage and die. Retain their sinking behavior and the existing 1.7.10 Husk conversion logic.

2026-11-25 00:47 ? Restore legacy dye rewards from released loot tables

- 1.12.2: resolve vanilla color dyes to their native item metadata. Trail Ruins suspicious gravel now reveals and drops the dye selected by its loot table. The existing UAB dye variants retain their configuration and item identities.

2026-11-25 00:52 ? Keep bee look control compatible with Thaumic Augmentation

- 1.12.2: give bees a local look helper that suppresses look updates while angry. This removes the core Mixin that failed under the Thaumic Augmentation access transformer on both Forge and Cleanroom.

2026-11-25 00:55 ? Restore the brushable loot reveal pose and lighting

- Both targets: move revealed items with the visible dust stages, use the stored brushing face to orient the item, and sample lighting on that face. Restore the previous lightmap values after drawing.

2026-12-04 15:27 — Correct potion allocation order and expanded IDs on 1.7.10

- Keep new automatic UAB assignments private until load-complete. Older cooperating allocators can no longer assign UAB a slot before Thaumcraft and other mods finish registering their own effects. Preserve explicit reservations, saved assignments, world snapshots, and client/server allocation checks.
- Use the live registry and supported potion packet and NBT formats when choosing an ID. Automatic allocation can use higher IDs with the EndlessIDs potion module or active DragonAPI potion patches when lower slots are full. Log invalid or occupied IDs before Forge reports the startup failure.
