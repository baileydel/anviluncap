# Anvil Uncap

A Minecraft 1.12.2 Forge mod that removes the anvil's "Too Expensive!" limit.

In vanilla survival, an anvil refuses any operation that would cost 40 or more
levels. Anvil Uncap removes that refusal: the anvil produces the result at any
cost and shows the real level cost instead of "Too Expensive!". You still have
to pay the levels.

## What changes

| | Vanilla | With Anvil Uncap |
|---|---|---|
| Operation costing 40+ levels (survival) | Output slot is cleared | Output is produced |
| Cost text at 40+ levels | "Too Expensive!" | "Enchantment Cost: N" |
| Cost text colour | Red at 40+ or when you can't afford it | Red only when you can't afford it |

## What stays the same

- You need at least as many levels as the operation costs to take the result.
- Enchantments are still clamped to their normal maximum level. This mod uncaps
  the XP cost, not enchantment levels.
- The prior-work penalty still doubles with each anvil use, so costs keep
  growing. They are just no longer a hard wall.
- A rename on its own is still capped at 39 levels.
- Forge's `AnvilUpdateEvent` still fires, so other mods' anvil recipes keep
  working.

One side effect: when enchantments are applied to a stack of more than one item,
vanilla sets the cost to 40 and relies on the cap to block it. With the cap
gone, that operation goes through for 40 levels plus any prior-work penalty.

## How it works

The mod is a coremod that applies two [Mixin](https://github.com/SpongePowered/Mixin)
patches:

- `ContainerRepairMixin` replaces `ContainerRepair.updateRepairOutput` with a
  copy of the vanilla logic that omits the check clearing the output when the
  cost is 40 or more.
- `GuiRepairMixin` (client only) replaces
  `GuiRepair.drawGuiContainerForegroundLayer` so the anvil screen always draws
  the numeric cost.

Both patches cancel the original method outright, so the mod will conflict with
any other mod that rewrites the same two methods.

## Requirements

- Minecraft 1.12.2
- Minecraft Forge for 1.12.2 (built against 14.23.5.2847)
- A mod that provides Mixin at runtime. The jar does not bundle the Mixin
  library.

Install it on both the client and the server.

## Building

The project uses ForgeGradle 2.3 with the Gradle 4.10.3 wrapper, which needs
Java 8.

```
./gradlew build
```

The jar is written to `build/libs/`.

## Credits and license

Written by wcl102. The project setup is derived from bl4ckscor3's
ParticleCulling. Released under the MIT License; see [LICENSE](LICENSE).
