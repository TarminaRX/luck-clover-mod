# TarminaRX's Lucky Clover

A Minecraft mod that adds four-leaf clovers to the game, bringing luck mechanics and enhanced loot opportunities to your adventures.

## Features

### Lucky Four-Leaf Clover Item
- A special item that grants luck bonuses when carried in your inventory
- Stackable and tradeable with villagers
- Can be found in various loot chests throughout the world

### Luck Mechanics
- Each clover in your inventory increases your luck attribute
- Configurable luck multiplier per clover
- Affects fishing, loot tables, and other luck-based mechanics

### Loot Table Integration
- Four-leaf clovers spawn in village chests, barrels, and other loot containers
- Configurable spawn chance and maximum stack size
- Loot luck multiplier increases clover drop chances based on your current luck

### Villager Trading
- Master Clerics offer four-leaf clovers for trade
- Configurable trade cost and item requirements
- Can be disabled via configuration

## Installation

1. Download and install [NeoForge](https://neoforged.net/) for Minecraft 1.21
2. Download the latest release of TarminaRX's Lucky Clover from the [releases page](https://github.com/yourusername/luck-clover-mod/releases)
3. Place the `.jar` file in your `mods` folder
4. Launch Minecraft with the NeoForge profile

## Configuration

The mod includes extensive configuration options. After running the game once, edit the config file located at `config/trxluckyclover-common.toml`:

### Trade Settings
- **enableCloverTrade** (default: `true`) - Whether the Master Cleric should trade the Four Leaf Clover
- **tradeItem** (default: `"minecraft:emerald"`) - The item required for the trade
- **tradeItemCount** (default: `50`) - The number of items required for the trade

### Luck Mechanics
- **luckMultiplier** (default: `1.0`) - Multiplier per clover in the player's inventory for general luck effects
- **lootLuckMultiplier** (default: `0.01`) - Multiplier per clover for increasing clover spawn chances in loot chests

### Loot Table Settings
- **enableLootTableDrops** (default: `true`) - Whether clovers should appear in loot chests
- **cloverLootChance** (default: `0.7`) - Base chance (0.0 to 1.0) for a clover to appear in loot
- **maxCloverInLoot** (default: `1`) - Maximum number of clovers that can appear in a single chest

## Development

### Building from Source

1. Clone the repository:
   ```bash
   git clone https://github.com/TarminaRX/luck-clover-mod.git
   cd luck-clover-mod
   ```

2. Build the mod:
   ```bash
   ./gradlew build
   ```

3. The compiled `.jar` file will be in `build/libs/`

### Development Environment

1. Import the project in IntelliJ IDEA or Eclipse
2. Run `./gradlew genIntellijRuns` or `./gradlew genEclipseRuns`
3. If you encounter missing libraries, run:
   ```bash
   ./gradlew --refresh-dependencies
   ```

### Running the Mod

- **Client**: Run the `runClient` configuration
- **Server**: Run the `runServer` configuration
- **Data Generation**: Run the `runData` configuration

## License

This project is licensed under the MIT License. See the `LICENSE.txt` file for details.

## Credits

- [KazekiPixels](https://mcmodels.net/vendors/195/kazekipixels) - For the four-leaf clover texture.
- [JrDemiurge](https://modrinth.com/user/JrDemiurge) - for the original mod idea.

<!-- Add your citations and credits here -->

