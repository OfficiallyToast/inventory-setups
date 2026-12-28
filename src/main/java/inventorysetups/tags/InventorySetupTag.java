package inventorysetups.tags;

import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import lombok.Getter;
import net.runelite.api.gameval.SpriteID;

/**
 * @author OfficiallyToast 27/12/2026
 */

public enum InventorySetupTag
{
	// 0001-0600 are for slayer
	SLAYER_ABERRANT_SPECTRES(1, "Aberrant Spectres", InventorySetupTagCategory.SLAYER),
	SLAYER_ABYSSAL_DEMONS(2, "Abyssal Demons", InventorySetupTagCategory.SLAYER),
	SLAYER_ANKOU(3, "Ankou", InventorySetupTagCategory.SLAYER),
	SLAYER_AQUANITES(4, "Aquanites", InventorySetupTagCategory.SLAYER),
	SLAYER_ARAXYTES(5, "Araxytes", InventorySetupTagCategory.SLAYER),
	SLAYER_AVIANSIES(6, "Aviansies", InventorySetupTagCategory.SLAYER),
	SLAYER_BANDITS(7, "Bandits", InventorySetupTagCategory.SLAYER),
	SLAYER_BANSHEES(8, "Banshees", InventorySetupTagCategory.SLAYER),
	SLAYER_BASILISKS(9, "Basilisks", InventorySetupTagCategory.SLAYER),
	SLAYER_BATS(10, "Bats", InventorySetupTagCategory.SLAYER),
	SLAYER_BEARS(11, "Bears", InventorySetupTagCategory.SLAYER),
	SLAYER_BIRDS(12, "Birds", InventorySetupTagCategory.SLAYER),
	SLAYER_BLACK_DEMONS(13, "Black Demons", InventorySetupTagCategory.SLAYER),
	SLAYER_BLACK_DRAGONS(14, "Black Dragons", InventorySetupTagCategory.SLAYER),
	SLAYER_BLACK_KNIGHTS(15, "Black Knights", InventorySetupTagCategory.SLAYER),
	SLAYER_BLOODVELD(16, "Bloodveld", InventorySetupTagCategory.SLAYER),
	SLAYER_BLUE_DRAGONS(17, "Blue Dragons", InventorySetupTagCategory.SLAYER),
	SLAYER_BRINE_RATS(18, "Brine Rats", InventorySetupTagCategory.SLAYER),
	SLAYER_CATABLEPON(19, "Catablepon", InventorySetupTagCategory.SLAYER),
	SLAYER_CAVE_BUGS(20, "Cave Bugs", InventorySetupTagCategory.SLAYER),
	SLAYER_CAVE_CRAWLERS(21, "Cave Crawlers", InventorySetupTagCategory.SLAYER),
	SLAYER_CAVE_HORRORS(22, "Cave Horrors", InventorySetupTagCategory.SLAYER),
	SLAYER_CAVE_KRAKEN(23, "Cave Kraken", InventorySetupTagCategory.SLAYER),
	SLAYER_CAVE_SLIMES(24, "Cave Slimes", InventorySetupTagCategory.SLAYER),
	SLAYER_CHAOS_DRUIDS(25, "Chaos Druids", InventorySetupTagCategory.SLAYER),
	SLAYER_COCKATRICE(26, "Cockatrice", InventorySetupTagCategory.SLAYER),
	SLAYER_COWS(27, "Cows", InventorySetupTagCategory.SLAYER),
	SLAYER_CRABS(28, "Crabs", InventorySetupTagCategory.SLAYER),
	SLAYER_CRAWLING_HANDS(29, "Crawling Hands", InventorySetupTagCategory.SLAYER),
	SLAYER_CROCODILES(30, "Crocodiles", InventorySetupTagCategory.SLAYER),
	SLAYER_CUSTODIAN_STALKERS(31, "Custodian Stalkers", InventorySetupTagCategory.SLAYER),
	SLAYER_DAGANNOTH(32, "Dagannoth", InventorySetupTagCategory.SLAYER),
	SLAYER_DARK_BEASTS(33, "Dark Beasts", InventorySetupTagCategory.SLAYER),
	SLAYER_DARK_WARRIORS(34, "Dark Warriors", InventorySetupTagCategory.SLAYER),
	SLAYER_DOGS(35, "Dogs", InventorySetupTagCategory.SLAYER),
	SLAYER_DRAKES(36, "Drakes", InventorySetupTagCategory.SLAYER),
	SLAYER_DUST_DEVILS(37, "Dust Devils", InventorySetupTagCategory.SLAYER),
	SLAYER_DWARVES(38, "Dwarves", InventorySetupTagCategory.SLAYER),
	SLAYER_EARTH_WARRIORS(39, "Earth Warriors", InventorySetupTagCategory.SLAYER),
	SLAYER_ELVES(40, "Elves", InventorySetupTagCategory.SLAYER),
	SLAYER_ENTS(41, "Ents", InventorySetupTagCategory.SLAYER),
	SLAYER_FEVER_SPIDERS(42, "Fever Spiders", InventorySetupTagCategory.SLAYER),
	SLAYER_FIRE_GIANTS(43, "Fire Giants", InventorySetupTagCategory.SLAYER),
	SLAYER_FLESH_CRAWLERS(44, "Flesh Crawlers", InventorySetupTagCategory.SLAYER),
	SLAYER_FOSSIL_ISLAND_WYVERNS(45, "Fossil Island Wyverns", InventorySetupTagCategory.SLAYER),
	SLAYER_FROST_DRAGONS(46, "Frost Dragons", InventorySetupTagCategory.SLAYER),
	SLAYER_GARGOYLES(47, "Gargoyles", InventorySetupTagCategory.SLAYER),
	SLAYER_GHOSTS(48, "Ghosts", InventorySetupTagCategory.SLAYER),
	SLAYER_GHOULS(49, "Ghouls", InventorySetupTagCategory.SLAYER),
	SLAYER_GOBLINS(50, "Goblins", InventorySetupTagCategory.SLAYER),
	SLAYER_GREATER_DEMONS(51, "Greater Demons", InventorySetupTagCategory.SLAYER),
	SLAYER_GREEN_DRAGONS(52, "Green Dragons", InventorySetupTagCategory.SLAYER),
	SLAYER_GRYPHONS(53, "Gryphons", InventorySetupTagCategory.SLAYER),
	SLAYER_HARPIE_BUG_SWARMS(54, "Harpie Bug Swarms", InventorySetupTagCategory.SLAYER),
	SLAYER_HELLHOUNDS(55, "Hellhounds", InventorySetupTagCategory.SLAYER),
	SLAYER_HILL_GIANTS(56, "Hill Giants", InventorySetupTagCategory.SLAYER),
	SLAYER_HOBGOBLINS(57, "Hobgoblins", InventorySetupTagCategory.SLAYER),
	SLAYER_HYDRAS(58, "Hydras", InventorySetupTagCategory.SLAYER),
	SLAYER_ICEFIENDS(59, "Icefiends", InventorySetupTagCategory.SLAYER),
	SLAYER_ICE_GIANTS(60, "Ice Giants", InventorySetupTagCategory.SLAYER),
	SLAYER_ICE_WARRIORS(61, "Ice Warriors", InventorySetupTagCategory.SLAYER),
	SLAYER_INFERNAL_MAGES(62, "Infernal Mages", InventorySetupTagCategory.SLAYER),
	SLAYER_JELLIES(63, "Jellies", InventorySetupTagCategory.SLAYER),
	SLAYER_JUNGLE_HORRORS(64, "Jungle Horrors", InventorySetupTagCategory.SLAYER),
	SLAYER_KALPHITES(65, "Kalphites", InventorySetupTagCategory.SLAYER),
	SLAYER_KILLERWATTS(66, "Killerwatts", InventorySetupTagCategory.SLAYER),
	SLAYER_KURASK(67, "Kurask", InventorySetupTagCategory.SLAYER),
	SLAYER_LAVA_DRAGONS(68, "Lava Dragons", InventorySetupTagCategory.SLAYER),
	SLAYER_LESSER_DEMONS(69, "Lesser Demons", InventorySetupTagCategory.SLAYER),
	SLAYER_LESSER_NAGUA(70, "Lesser Nagua", InventorySetupTagCategory.SLAYER),
	SLAYER_LIZARDMEN(71, "Lizardmen", InventorySetupTagCategory.SLAYER),
	SLAYER_LIZARDS(72, "Lizards", InventorySetupTagCategory.SLAYER),
	SLAYER_MAGIC_AXES(73, "Magic Axes", InventorySetupTagCategory.SLAYER),
	SLAYER_MAMMOTHS(74, "Mammoths", InventorySetupTagCategory.SLAYER),
	SLAYER_METAL_DRAGONS(75, "Metal Dragons", InventorySetupTagCategory.SLAYER),
	SLAYER_MINOTAURS(76, "Minotaurs", InventorySetupTagCategory.SLAYER),
	SLAYER_MOGRES(77, "Mogres", InventorySetupTagCategory.SLAYER),
	SLAYER_MOLANISKS(78, "Molanisks", InventorySetupTagCategory.SLAYER),
	SLAYER_MONKEYS(79, "Monkeys", InventorySetupTagCategory.SLAYER),
	SLAYER_MOSS_GIANTS(80, "Moss Giants", InventorySetupTagCategory.SLAYER),
	SLAYER_MUTATED_ZYGOMITES(81, "Mutated Zygomites", InventorySetupTagCategory.SLAYER),
	SLAYER_NECHRYAEL(82, "Nechryael", InventorySetupTagCategory.SLAYER),
	SLAYER_OGRES(83, "Ogres", InventorySetupTagCategory.SLAYER),
	SLAYER_OTHERWORLDLY_BEINGS(84, "Otherworldly Beings", InventorySetupTagCategory.SLAYER),
	SLAYER_PIRATES(85, "Pirates", InventorySetupTagCategory.SLAYER),
	SLAYER_PYREFIENDS(86, "Pyrefiends", InventorySetupTagCategory.SLAYER),
	SLAYER_RATS(87, "Rats", InventorySetupTagCategory.SLAYER),
	SLAYER_RED_DRAGONS(88, "Red Dragons", InventorySetupTagCategory.SLAYER),
	SLAYER_REVENANTS(89, "Revenants", InventorySetupTagCategory.SLAYER),
	SLAYER_ROCKSLUGS(90, "Rockslugs", InventorySetupTagCategory.SLAYER),
	SLAYER_ROGUES(91, "Rogues", InventorySetupTagCategory.SLAYER),
	SLAYER_SCABARITES(92, "Scabarites", InventorySetupTagCategory.SLAYER),
	SLAYER_SCORPIONS(93, "Scorpions", InventorySetupTagCategory.SLAYER),
	SLAYER_SEA_SNAKES(94, "Sea Snakes", InventorySetupTagCategory.SLAYER),
	SLAYER_SHADES(95, "Shades", InventorySetupTagCategory.SLAYER),
	SLAYER_SHADOW_WARRIORS(96, "Shadow Warriors", InventorySetupTagCategory.SLAYER),
	SLAYER_SKELETAL_WYVERNS(97, "Skeletal Wyverns", InventorySetupTagCategory.SLAYER),
	SLAYER_SKELETONS(98, "Skeletons", InventorySetupTagCategory.SLAYER),
	SLAYER_SMOKE_DEVILS(99, "Smoke Devils", InventorySetupTagCategory.SLAYER),
	SLAYER_SOURHOGS(100, "Sourhogs", InventorySetupTagCategory.SLAYER),
	SLAYER_SPIDERS(101, "Spiders", InventorySetupTagCategory.SLAYER),
	SLAYER_SPIRITUAL_CREATURES(102, "Spiritual Creatures", InventorySetupTagCategory.SLAYER),
	SLAYER_SUQAHS(103, "Suqahs", InventorySetupTagCategory.SLAYER),
	SLAYER_TERROR_DOGS(104, "Terror Dogs", InventorySetupTagCategory.SLAYER),
	SLAYER_TROLLS(105, "Trolls", InventorySetupTagCategory.SLAYER),
	SLAYER_TUROTH(106, "Turoth", InventorySetupTagCategory.SLAYER),
	SLAYER_TZHAAR(107, "TzHaar", InventorySetupTagCategory.SLAYER),
	SLAYER_VAMPYRES(108, "Vampyres", InventorySetupTagCategory.SLAYER),
	SLAYER_VENATORS(109, "Venators", InventorySetupTagCategory.SLAYER),
	SLAYER_WALL_BEASTS(110, "Wall Beasts", InventorySetupTagCategory.SLAYER),
	SLAYER_WARPED_CREATURES(111, "Warped Creatures", InventorySetupTagCategory.SLAYER),
	SLAYER_WATERFIENDS(112, "Waterfiends", InventorySetupTagCategory.SLAYER),
	SLAYER_WEREWOLVES(113, "Werewolves", InventorySetupTagCategory.SLAYER),
	SLAYER_WOLVES(114, "Wolves", InventorySetupTagCategory.SLAYER),
	SLAYER_WYRMS(115, "Wyrms", InventorySetupTagCategory.SLAYER),
	SLAYER_ZOMBIES(116, "Zombies", InventorySetupTagCategory.SLAYER),
	// 601-1000 are for boss slayer tasks
	SLAYER_ABYSSAL_SIRE(601, "Abyssal Sire", InventorySetupTagCategory.SLAYER),
	SLAYER_ALCHEMICAL_HYDRA(602, "Alchemical Hydra", InventorySetupTagCategory.SLAYER),
	SLAYER_ARAXXOR(603, "Araxxor", InventorySetupTagCategory.SLAYER),
	SLAYER_BARROWS_BROTHERS(604, "Barrows Brothers", InventorySetupTagCategory.SLAYER),
	SLAYER_CALLISTO(605, "Callisto", InventorySetupTagCategory.SLAYER),
	SLAYER_CERBERUS(606, "Cerberus", InventorySetupTagCategory.SLAYER),
	SLAYER_CHAOS_ELEMENTAL(607, "Chaos Elemental", InventorySetupTagCategory.SLAYER),
	SLAYER_CHAOS_FANATIC(608, "Chaos Fanatic", InventorySetupTagCategory.SLAYER),
	SLAYER_COMMANDER_ZILYANA(609, "Commander Zilyana", InventorySetupTagCategory.SLAYER),
	SLAYER_CRAZY_ARCHAEOLOGIST(610, "Crazy Archaeologist", InventorySetupTagCategory.SLAYER),
	SLAYER_DAGANNOTH_KINGS(611, "Dagannoth Kings", InventorySetupTagCategory.SLAYER),
	SLAYER_DERANGED_ARCHAEOLOGIST(612, "Deranged Archaeologist", InventorySetupTagCategory.SLAYER),
	SLAYER_DUKE_SUCELLUS(613, "Duke Sucellus", InventorySetupTagCategory.SLAYER),
	SLAYER_GENERAL_GRAARDOR(614, "General Graardor", InventorySetupTagCategory.SLAYER),
	SLAYER_GIANT_MOLE(615, "Giant Mole", InventorySetupTagCategory.SLAYER),
	SLAYER_GROTESQUE_GUARDIANS(616, "Grotesque Guardians", InventorySetupTagCategory.SLAYER),
	SLAYER_KALPHITE_QUEEN(617, "Kalphite Queen", InventorySetupTagCategory.SLAYER),
	SLAYER_KING_BLACK_DRAGON(618, "King Black Dragon", InventorySetupTagCategory.SLAYER),
	SLAYER_KRAKEN(619, "Kraken", InventorySetupTagCategory.SLAYER),
	SLAYER_KREEARRA(620, "Kree'arra", InventorySetupTagCategory.SLAYER),
	SLAYER_KRIL_TSUTSAROTH(621, "K'ril Tsutsaroth", InventorySetupTagCategory.SLAYER),
	SLAYER_THE_LEVIATHAN(622, "The Leviathan", InventorySetupTagCategory.SLAYER),
	SLAYER_MAGGOT_KING(623, "Maggot King", InventorySetupTagCategory.SLAYER),
	SLAYER_PHANTOM_MUSPAH(624, "Phantom Muspah", InventorySetupTagCategory.SLAYER),
	SLAYER_SARACHNIS(625, "Sarachnis", InventorySetupTagCategory.SLAYER),
	SLAYER_SCORPIA(626, "Scorpia", InventorySetupTagCategory.SLAYER),
	SLAYER_SHELLBANE_GRYPHON(627, "Shellbane Gryphon", InventorySetupTagCategory.SLAYER),
	SLAYER_THERMONUCLEAR_SMOKE_DEVIL(628, "Thermonuclear Smoke Devil", InventorySetupTagCategory.SLAYER),
	SLAYER_TZKAL_ZUK(629, "TzKal-Zuk", InventorySetupTagCategory.SLAYER),
	SLAYER_TZTOK_JAD(630, "TzTok-Jad", InventorySetupTagCategory.SLAYER),
	SLAYER_VARDORVIS(631, "Vardorvis", InventorySetupTagCategory.SLAYER),
	SLAYER_VENENATIS(632, "Venenatis", InventorySetupTagCategory.SLAYER),
	SLAYER_VETION(633, "Vet'ion", InventorySetupTagCategory.SLAYER),
	SLAYER_VORKATH(634, "Vorkath", InventorySetupTagCategory.SLAYER),
	SLAYER_THE_WHISPERER(635, "The Whisperer", InventorySetupTagCategory.SLAYER),
	SLAYER_ZULRAH(636, "Zulrah", InventorySetupTagCategory.SLAYER),
	// 1001-2000 are for bosses
	BOSS_BARROWS(1001, "Barrows", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.BARROWS_CHESTS),
	BOSS_KREEARRA(1002, "Kree'arra", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.KREEARRA),
	BOSS_GENERAL_GRAARDOR(1003, "General Graardor", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.GENERAL_GRAARDOR),
	BOSS_COMMANDER_ZILYANA(1004, "Commander Zilyana", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.COMMANDER_ZILYANA),
	BOSS_KRIL_TSUTSAROTH(1005, "K'ril Tsutsaroth", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.KRIL_TSUTSAROTH),
	BOSS_DAGANNOTH_PRIME(1006, "Dagannoth Prime", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.DAGANNOTH_PRIME),
	BOSS_DAGANNOTH_REX(1007, "Dagannoth Rex", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.DAGANNOTH_REX),
	BOSS_DAGANNOTH_SUPREME(1008, "Dagannoth Supreme", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.DAGANNOTH_SUPREME),
	BOSS_CALLISTO(1009, "Callisto", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.ARTIO_CALLISTO),
	BOSS_VENENATIS(1010, "Venenatis", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.SPINDEL_VENENATIS),
	BOSS_VETION(1011, "Vet'ion", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.CALVARION_VETION),
	BOSS_CHAOS_ELEMENTAL(1012, "Chaos Elemental", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.CHAOS_ELEMENTAL),
	BOSS_KING_BLACK_DRAGON(1013, "King Black Dragon", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.KING_BLACK_DRAGON),
	BOSS_GIANT_MOLE(1014, "Giant Mole", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.GIANT_MOLE),
	BOSS_KALPHITE_QUEEN(1015, "Kalphite Queen", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.KALPHITE_QUEEN),
	BOSS_CORPOREAL_BEAST(1016, "Corporeal Beast", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.CORPOREAL_BEAST),
	BOSS_ZULRAH(1017, "Zulrah", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.ZULRAH),
	BOSS_CHAOS_FANATIC(1018, "Chaos Fanatic", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.CHAOS_FANATIC),
	BOSS_SCORPIA(1019, "Scorpia", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.SCORPIA),
	BOSS_CRAZY_ARCHAEOLOGIST(1020, "Crazy Archaeologist", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.CRAZY_ARCHAEOLOGIST),
	BOSS_TZTOK_JAD(1021, "TzTok-Jad", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.TZTOK_JAD),
	BOSS_KRAKEN(1022, "Kraken", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.KRAKEN),
	BOSS_THERMONUCLEAR_SMOKE_DEVIL(1023, "Thermonuclear Smoke Devil", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.THERMONUCLEAR_SMOKE_DEVIL),
	BOSS_CERBERUS(1024, "Cerberus", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.CERBERUS),
	BOSS_ABYSSAL_SIRE(1025, "Abyssal Sire", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.ABYSSAL_SIRE),
	BOSS_SKOTIZO(1026, "Skotizo", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.SKOTIZO),
	BOSS_WINTERTODT(1027, "Wintertodt", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.WINTERTODT),
	BOSS_OBOR(1028, "Obor", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.OBOR),
	BOSS_TZKAL_ZUK(1029, "TzKal-Zuk", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.TZKAL_ZUK),
	BOSS_DERANGED_ARCHAEOLOGIST(1030, "Deranged Archaeologist", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.DERANGED_ARCHAEOLOGIST),
	BOSS_GROTESQUE_GUARDIANS(1031, "Grotesque Guardians", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.GROTESQUE_GUARDIANS),
	BOSS_VORKATH(1032, "Vorkath", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.VORKATH),
	BOSS_BRYOPHYTA(1033, "Bryophyta", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.BRYOPHYTA),
	BOSS_ALCHEMICAL_HYDRA(1034, "Alchemical Hydra", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.ALCHEMICAL_HYDRA),
	BOSS_HESPORI(1035, "Hespori", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.HESPORI),
	BOSS_MIMIC(1036, "Mimic", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.MIMIC),
	BOSS_SARACHNIS(1037, "Sarachnis", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.SARACHNIS),
	BOSS_ZALCANO(1038, "Zalcano", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.ZALCANO),
	BOSS_THE_GAUNTLET(1039, "The Gauntlet", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.THE_GAUNTLET),
	BOSS_THE_CORRUPTED_GAUNTLET(1040, "The Corrupted Gauntlet", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.THE_CORRUPTED_GAUNTLET),
	BOSS_THE_NIGHTMARE(1041, "The Nightmare", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.NIGHTMARE),
	BOSS_PHOSANIS_NIGHTMARE(1042, "Phosani's Nightmare", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.NIGHTMARE),
	BOSS_TEMPOROSS(1043, "Tempoross", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.TEMPOROSS),
	BOSS_NEX(1044, "Nex", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.NEX),
	BOSS_PHANTOM_MUSPAH(1045, "Phantom Muspah", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.PHANTOM_MUSPAH),
	BOSS_ARTIO(1046, "Artio", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.ARTIO_CALLISTO),
	BOSS_SPINDEL(1047, "Spindel", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.SPINDEL_VENENATIS),
	BOSS_CALVARION(1048, "Calvar'ion", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.CALVARION_VETION),
	BOSS_DUKE_SUCELLUS(1049, "Duke Sucellus", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.DUKE_SUCELLUS),
	BOSS_THE_LEVIATHAN(1050, "The Leviathan", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.THE_LEVIATHAN),
	BOSS_THE_WHISPERER(1051, "The Whisperer", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.THE_WHISPERER),
	BOSS_VARDORVIS(1052, "Vardorvis", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.VARDORVIS),
	BOSS_SCURRIUS(1053, "Scurrius", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.SCURRIUS),
	BOSS_MOONS_OF_PERIL(1054, "Moons of Peril", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.LUNAR_CHESTS),
	BOSS_FORTIS_COLOSSEUM(1055, "Fortis Colosseum", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.SOL_HEREDIT),
	BOSS_ARAXXOR(1056, "Araxxor", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.ARAXXOR),
	BOSS_AMOXLIATL(1057, "Amoxliatl", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.AMOXLIATL),
	BOSS_THE_HUEYCOATL(1058, "The Hueycoatl", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.THE_HUEYCOATL),
	BOSS_THE_ROYAL_TITANS(1059, "The Royal Titans", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.ROYAL_TITANS),
	BOSS_YAMA(1060, "Yama", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.YAMA),
	BOSS_DOOM_OF_MOKHAIOTL(1061, "Doom of Mokhaiotl", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.DOOM_OF_MOKHAIOTL),
	BOSS_SHELLBANE_GRYPHON(1062, "Shellbane Gryphon", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.SHELLBANE_GRYPHON),
	BOSS_BRUTUS(1063, "Brutus", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.BRUTUS),
	BOSS_MAGGOT_KING(1064, "Maggot King", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.MAGGOT_KING),
	BOSS_MAD_ANGEL(1065, "Mad Angel", InventorySetupTagCategory.BOSS, SpriteID.IconBoss25x25.MAD_ANGEL),
	// 2001-3000 are for raids
	RAID_CHAMBERS_OF_XERIC(2001, "Chambers of Xeric", InventorySetupTagCategory.RAID, SpriteID.IconBoss25x25.CHAMBERS_OF_XERIC),
	RAID_THEATRE_OF_BLOOD(2002, "Theatre of Blood", InventorySetupTagCategory.RAID, SpriteID.IconBoss25x25.THEATRE_OF_BLOOD),
	RAID_TOMBS_OF_AMASCUT(2003, "Tombs of Amascut", InventorySetupTagCategory.RAID, SpriteID.IconBoss25x25.TOMBS_OF_AMASCUT),
	RAID_THE_FRACTURED_ARCHIVE(2004, "The Fractured Archive", InventorySetupTagCategory.RAID, SpriteID.IconBoss25x25.THE_FRACTURED_ARCHIVE),
	// 3001-4000 are for minigames/activities
	ACTIVITY_GUARDIANS_OF_THE_RIFT(3001, "Guardians of the Rift", InventorySetupTagCategory.ACTIVITY, SpriteID.IconActivities25x25.RIFTS_CLOSED),
	ACTIVITY_GIANTS_FOUNDRY(3002, "Giants' Foundry", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_MAHOGANY_HOMES(3003, "Mahogany Homes", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_HALLOWED_SEPULCHRE(3004, "Hallowed Sepulchre", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_TITHE_FARM(3005, "Tithe Farm", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_VOLCANIC_MINE(3006, "Volcanic Mine", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_MOTHERLODE_MINE(3007, "Motherlode Mine", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_BLAST_FURNACE(3008, "Blast Furnace", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_PYRAMID_PLUNDER(3009, "Pyramid Plunder", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_FISHING_TRAWLER(3010, "Fishing Trawler", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_MASTERING_MIXOLOGY(3011, "Mastering Mixology", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_BRIMHAVEN_AGILITY_ARENA(3012, "Brimhaven Agility Arena", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_BARBARIAN_ASSAULT(3013, "Barbarian Assault", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_PEST_CONTROL(3014, "Pest Control", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_CASTLE_WARS(3015, "Castle Wars", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_SOUL_WARS(3016, "Soul Wars", InventorySetupTagCategory.ACTIVITY, SpriteID.IconActivities25x25.SOUL_WARS_ZEAL),
	ACTIVITY_LAST_MAN_STANDING(3017, "Last Man Standing", InventorySetupTagCategory.ACTIVITY, SpriteID.IconActivities25x25.LAST_MAN_STANDING),
	ACTIVITY_NIGHTMARE_ZONE(3018, "Nightmare Zone", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_WARRIORS_GUILD(3019, "Warriors' Guild", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_MAGE_TRAINING_ARENA(3020, "Mage Training Arena", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_TEMPLE_TREKKING(3021, "Temple Trekking", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_SHADES_OF_MORTTON(3022, "Shades of Mort'ton", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_CLUE_SCROLLS(3023, "Clue Scrolls", InventorySetupTagCategory.ACTIVITY, SpriteID.IconActivities25x25.CLUE_SCROLL_ALL),
	ACTIVITY_FARM_RUNS(3024, "Farm Runs", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_BIRDHOUSE_RUNS(3025, "Birdhouse Runs", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_HERBIBOAR(3026, "Herbiboar", InventorySetupTagCategory.ACTIVITY),
	ACTIVITY_AERIAL_FISHING(3027, "Aerial Fishing", InventorySetupTagCategory.ACTIVITY),
	// 4001-5000 are for skills
	SKILL_ATTACK(4001, "Attack", InventorySetupTagCategory.SKILL, SpriteID.Staticons.ATTACK),
	SKILL_DEFENCE(4002, "Defence", InventorySetupTagCategory.SKILL, SpriteID.Staticons.DEFENCE),
	SKILL_STRENGTH(4003, "Strength", InventorySetupTagCategory.SKILL, SpriteID.Staticons.STRENGTH),
	SKILL_HITPOINTS(4004, "Hitpoints", InventorySetupTagCategory.SKILL, SpriteID.Staticons.HITPOINTS),
	SKILL_RANGED(4005, "Ranged", InventorySetupTagCategory.SKILL, SpriteID.Staticons.RANGED),
	SKILL_PRAYER(4006, "Prayer", InventorySetupTagCategory.SKILL, SpriteID.Staticons.PRAYER),
	SKILL_MAGIC(4007, "Magic", InventorySetupTagCategory.SKILL, SpriteID.Staticons.MAGIC),
	SKILL_COOKING(4008, "Cooking", InventorySetupTagCategory.SKILL, SpriteID.Staticons.COOKING),
	SKILL_WOODCUTTING(4009, "Woodcutting", InventorySetupTagCategory.SKILL, SpriteID.Staticons.WOODCUTTING),
	SKILL_FLETCHING(4010, "Fletching", InventorySetupTagCategory.SKILL, SpriteID.Staticons.FLETCHING),
	SKILL_FISHING(4011, "Fishing", InventorySetupTagCategory.SKILL, SpriteID.Staticons.FISHING),
	SKILL_FIREMAKING(4012, "Firemaking", InventorySetupTagCategory.SKILL, SpriteID.Staticons.FIREMAKING),
	SKILL_CRAFTING(4013, "Crafting", InventorySetupTagCategory.SKILL, SpriteID.Staticons.CRAFTING),
	SKILL_SMITHING(4014, "Smithing", InventorySetupTagCategory.SKILL, SpriteID.Staticons.SMITHING),
	SKILL_MINING(4015, "Mining", InventorySetupTagCategory.SKILL, SpriteID.Staticons.MINING),
	SKILL_HERBLORE(4016, "Herblore", InventorySetupTagCategory.SKILL, SpriteID.Staticons.HERBLORE),
	SKILL_AGILITY(4017, "Agility", InventorySetupTagCategory.SKILL, SpriteID.Staticons.AGILITY),
	SKILL_THIEVING(4018, "Thieving", InventorySetupTagCategory.SKILL, SpriteID.Staticons.THIEVING),
	SKILL_SLAYER(4019, "Slayer", InventorySetupTagCategory.SKILL, SpriteID.Staticons2.SLAYER),
	SKILL_FARMING(4020, "Farming", InventorySetupTagCategory.SKILL, SpriteID.Staticons2.FARMING),
	SKILL_RUNECRAFT(4021, "Runecraft", InventorySetupTagCategory.SKILL, SpriteID.Staticons2.RUNECRAFT),
	SKILL_HUNTER(4022, "Hunter", InventorySetupTagCategory.SKILL, SpriteID.Staticons2.HUNTER),
	SKILL_CONSTRUCTION(4023, "Construction", InventorySetupTagCategory.SKILL, SpriteID.Staticons2.CONSTRUCTION),
	SKILL_SAILING(4024, "Sailing", InventorySetupTagCategory.SKILL, SpriteID.Staticons2.SAILING);

	@Getter
	private final int id;
	@Getter
	private final String name;
	@Getter
	private final InventorySetupTagCategory category; // A broader classification of the tag
	@Getter
	private final int spriteId; // For some sprites, we fetch a custom icon from the SpriteManager

	private static final Map<Integer, InventorySetupTag> TAGS_BY_ID; // Map of the int -> enum relationship

	static
	{
		ImmutableMap.Builder<Integer, InventorySetupTag> builder = new ImmutableMap.Builder<>();
		for (InventorySetupTag tag : values())
		{
			builder.put(tag.getId(), tag);
		}
		TAGS_BY_ID = builder.build();
	}

	InventorySetupTag(int id, String name, InventorySetupTagCategory category, int spriteId)
	{
		this.id = id;
		this.name = name;
		this.category = category;
		this.spriteId = spriteId;
	}

	InventorySetupTag(int id, String name, InventorySetupTagCategory category)
	{
		this(id, name, category, -1);
	}

	// Prepends the category to the name i.e. "Slayer: Abyssal Demons"
	// Better for printing in most cases
	public String getLabel()
	{
		return category.getName() + ": " + getName();
	}

	public static InventorySetupTag getTag(int tagId)
	{
		return TAGS_BY_ID.get(tagId);
	}

	// Convert integers to tags, removing nulls in the process
	public static List<InventorySetupTag> getTags(List<Integer> tagIds)
	{
		return tagIds.stream().map(InventorySetupTag::getTag).filter(t -> t != null).collect(Collectors.toList());
	}

	// Clean both tag names and search text to a uniform state for comparison
	private static String clean(String text)
	{
		return text.trim().toLowerCase()
			.replace("'", "")   // Ignore apostrophes as if they didn't exist
			.replace(":", "")   // Ignore colons as if they didn't exist
			.replace("-", " "); // Treat hyphens as spaces
	}

	public static ArrayList<InventorySetupTag> findMatchingTags(String text)
	{
		String cleaned = clean(text);
		if (cleaned.length() < 2)
		{
			return new ArrayList<>(); // Too short to be a real search
		}
		ArrayList<ArrayList<InventorySetupTag>> matches = new ArrayList<>(List.of(
			new ArrayList<InventorySetupTag>(), // [0] - A match at the start of the name                  Slayer: *Aby*ssal Demons
			new ArrayList<InventorySetupTag>(), // [1] - A match at the start of a later word in the name  Slayer: Abyssal *Dem*ons
			new ArrayList<InventorySetupTag>(), // [2] - A match anywhere in the name                      Slayer: Aby*ssal* Demons
			new ArrayList<InventorySetupTag>(), // [3] - A match at the start of the label                 *Slay*er: Abyssal Demons
			new ArrayList<InventorySetupTag>()  // [4] - A match anywhere in the label                     Sl*ayer*: Abyssal Demons
		));
		for (InventorySetupTag tag : values())
		{
			String tagName = clean(tag.getName());
			String tagLabel = clean(tag.getLabel());
			if (tagName.startsWith(cleaned))
			{
				matches.get(0).add(tag);
			}
			else if (tagName.contains(" " + cleaned))
			{
				matches.get(1).add(tag);
			}
			else if (tagName.contains(cleaned))
			{
				matches.get(2).add(tag);
			}
			else if (tagLabel.startsWith(cleaned))
			{
				matches.get(3).add(tag);
			}
			else if (tagLabel.contains(cleaned))
			{
				matches.get(4).add(tag);
			}
		}
		ArrayList<InventorySetupTag> result = new ArrayList<>();
		for (ArrayList<InventorySetupTag> tags : matches)
		{
			result.addAll(tags);
		}
		return result;
	}

	public static ArrayList<InventorySetupTag> findMatchingTags(String text, List<InventorySetupTag> exclude)
	{
		ArrayList<InventorySetupTag> tags = findMatchingTags(text);
		tags.removeAll(exclude);
		return tags;
	}
}
