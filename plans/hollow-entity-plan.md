# Hollow Entity Plan (Forge 1.20.1)

## Goals
- Add a new hostile entity: **Hollow** (4 blocks tall).
- Spawn in **Hueco Mundo** dimension (all Hueco Mundo biomes), weight **20**, group size **1–2**.
- Use placeholder model/texture for now.

## Current Project Notes
- Mod entry point: [BleachAge.java](src/main/java/radon/bleach_age/BleachAge.java:1).
- Hueco Mundo dimension key: [BleachDimensions.java](src/main/java/radon/bleach_age/world/dimension/BleachDimensions.java:1).
- Hueco Mundo biome data exists at [hueco_mundo.json](src/main/resources/data/bleach_age/worldgen/biome/hueco_mundo.json:1) with empty `spawners`.
- No existing entity registration code found in `src/main/java` yet; entity system will be newly introduced.

## Entity Spec (Hollow)
- **Hostile** mob (extends `Monster`).
- **Height**: 4 blocks (set size to `EntityType.Builder.of(...).sized(1.0F, 4.0F)` or appropriate width).
- **AI**: Basic melee behavior (look at/attack players), no special abilities yet.
- **Attributes**: Use placeholder stats similar to a tall hostile mob (health, movement speed, attack damage). Final numbers can be tuned later.

## Registration Plan (Forge 1.20.1)
1. **EntityType registration**
   - Create a registry helper class (e.g., `BleachEntities`) using `DeferredRegister<EntityType<?>>` with `ForgeRegistries.ENTITY_TYPES`.
   - Register `HOLLOW` entity type with size `1.0F x 4.0F` and category `MobCategory.MONSTER`.
2. **Attributes registration**
   - Subscribe to `EntityAttributeCreationEvent` and register attributes for Hollow.
3. **Client-side renderer**
   - For placeholder: reuse existing renderer (e.g., `MobRenderer` with a placeholder model like `ZombieModel`) or a basic custom renderer.
   - Register via `EntityRenderersEvent.RegisterRenderers`.

## Spawn Integration (Hueco Mundo)
- **Target**: all Hueco Mundo biomes.
- **Weight**: 20.
- **Group size**: 1–2.
- **Implementation options**:
  - **Data-driven**: add Hollow to `spawners` in [hueco_mundo.json](src/main/resources/data/bleach_age/worldgen/biome/hueco_mundo.json:1).
  - **Code-driven**: use `BiomeLoadingEvent` or Forge biome modifiers (depending on project setup).
- Prefer data-driven since Hueco Mundo biome is already defined as JSON.

## Resources & Data
- **Lang**: Add display name in [en_us.json](src/main/resources/assets/bleach_age/lang/en_us.json:1).
- **Model/Texture**: Placeholder assets (optional now).
- **Spawn egg** (optional): add item registration and egg texture for testing.

## Implementation Checklist (Code Mode)
- [ ] Add `BleachEntities` registry and register `HOLLOW` EntityType.
- [ ] Add Hollow entity class (extends `Monster`) with base AI and attributes.
- [ ] Register entity attributes in mod event bus.
- [ ] Add client renderer (placeholder) and register on client event bus.
- [ ] Add Hollow spawn rules in Hueco Mundo biome (`spawners` section) or via biome modifier.
- [ ] Add lang entry `entity.bleach_age.hollow`.
- [ ] (Optional) add spawn egg item for testing.

## File Touchpoints
- `src/main/java/radon/bleach_age/BleachAge.java`
- `src/main/java/radon/bleach_age/world/dimension/BleachDimensions.java`
- `src/main/java/radon/bleach_age/…/BleachEntities.java` (new)
- `src/main/java/radon/bleach_age/entity/HollowEntity.java` (new)
- `src/main/java/radon/bleach_age/client/…` (renderer registration)
- `src/main/resources/data/bleach_age/worldgen/biome/hueco_mundo.json`
- `src/main/resources/assets/bleach_age/lang/en_us.json`
