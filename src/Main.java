import java.util.Scanner;
import java.util.Random;
public class Main {

// =========================
// Utilities
// =========================

    public static Creature findCreature(Creature[] creatures, String name) {

        for (int i = 0; i < creatures.length; i++) {

            if (creatures[i] != null &&
                    name.equalsIgnoreCase(creatures[i].name)) {

                return creatures[i];
            }
        }

        return null;
    }

    public static void printCreature(Creature creature) {
        System.out.println();
        System.out.println("===== CREATURE =====");
        System.out.println("Name: " + creature.name);
        System.out.println("Species: " + creature.species);
        System.out.println("Color: " + creature.color);
        System.out.println("Level: " + creature.level);
        System.out.println("Health: " + creature.health);
        System.out.println("Attack: " + creature.attack);
        if (creature.friendly) {
            System.out.println("Friendly: Yes");
        } else {
            System.out.println("Friendly: No");
        }
        System.out.println("-------------------");
        System.out.println();
    }

// =========================
// Menus
// =========================

    public static void showMainMenu() {
        System.out.println("===== BESTIARY =====");
        System.out.println();
        System.out.println("1. Your creatures");
        System.out.println("2. Battle");
        System.out.println("3. Guild");
        System.out.println("4. Exit");
    }

    public static void showGuildMenu() {
        System.out.println("===== BESTIARY =====");
        System.out.println();
        System.out.println("1. Add creature");
        System.out.println("2. Remove creature");
        System.out.println("3. Show guild");
        System.out.println("4. Exit");
    }

    public static void yourCreaturesMenu() {
        System.out.println("=== YOUR CREATURES ===");
        System.out.println();
        System.out.println("1. Search creature");
        System.out.println("2. Show random creature");
        System.out.println("3. All creatures");
        System.out.println("4. Exit");
    }

// =========================
// Creatures Methods
// =========================

    public static void showCreatures(Creature[] creatures) {
        System.out.println();
        System.out.println("    ALL CREATURES    ");
        System.out.println();
        for (int i = 0; i < creatures.length; i++) {
            printCreature(creatures[i]);
        }
    }

    public static void searchCreature(Creature[] creatures, Scanner scanner) {

        System.out.print("Search Creature: ");
        String searching = scanner.nextLine();

        Creature creature = findCreature(creatures, searching);
        if (creature != null) {
            System.out.println();
            System.out.println("      FOUND      ");
            printCreature(creature);
        } else {
            System.out.println("Creature not found");
        }
    }

    public static void randomCreature(Creature[] creatures) {
        Random random = new Random();

        int randomIndex = random.nextInt(creatures.length);
        System.out.println("     RANDOM     ");
        printCreature(creatures[randomIndex]);
    }

// =========================
// Battle Methods
// =========================

    public static void battleSimulator(Creature[] creatures, Scanner scanner) {
        System.out.println("== BATTLE SIMULATOR ==");
        System.out.println();
        System.out.println("Choose the first creature: ");
        String firstCreature = scanner.nextLine();
        System.out.println("Choose the second creature: ");
        String secondCreature = scanner.nextLine();


        Creature first = findCreature(creatures, firstCreature);
        Creature second = findCreature(creatures, secondCreature);

        if (first == null || second == null) {
            System.out.println("Creature not found");
            return;
        }


        if (first.level < second.level) {
            second.health -= first.attack;
            System.out.println();
            System.out.println(first.name + " attacks " + second.name + "!");
            System.out.println(second.name + " loses -" + first.attack + " health");
            System.out.println(second.name + "'s health: " + second.health);
            System.out.println();
        } else {
            first.health -= second.attack;
            System.out.println();
            System.out.println(second.name + " attacks " + first.name + "!");
            System.out.println(first.name + " loses -" + second.attack + " health");
            System.out.println(first.name + "'s health: " + first.health);
            System.out.println();
        }

    }

// =========================
// Guild Methods
// =========================

    public static void addCreature(Creature[] creatures, Creature[] guild, Scanner scanner) {
        System.out.println("== ADD TO THE GUILD ==");
        System.out.println();
        System.out.println("Add creature: ");
        String addCreature = scanner.nextLine();

        Creature selectedCreature = findCreature(creatures, addCreature);
        if (selectedCreature == null) {
            System.out.println("Creature not found");
            return;
        }
        Creature existingCreature = findCreature(guild, addCreature);
        if (existingCreature != null) {
            System.out.println("Creature already in guild");
            return;
        }

        boolean creatureAdded = false;

        for (int i = 0; i < guild.length; i ++) {
            if (guild[i] == null) {
                creatureAdded = true;
                guild[i] = selectedCreature;
                break;
            }
        }
        if (!creatureAdded) {
            System.out.println("Guild is full");
        } else {
            System.out.println(addCreature + " added!");
        }
    }

    public static void removeCreature(Creature[] guild, Scanner scanner) {
        System.out.println("== REMOVE TO THE GUILD ==");
        System.out.println();
        System.out.println("Remove creature: ");
        String removeCreature = scanner.nextLine();

        Creature existingCreature = findCreature(guild, removeCreature);

        if (existingCreature == null) {
            System.out.println("Creature is not in the guild");
            return;
        }

        for (int i = 0; i < guild.length; i++) {

            if (guild[i] == existingCreature) {
                guild[i] = null;
                System.out.println(removeCreature + " left the guild");
                break;
            }

        }
    }

    public static void showGuild(Creature[] guild) {
        System.out.println("==== YOUR GUILD ====");
        System.out.println();

        boolean guildIsEmpty = true;

        for (int i = 0; i < guild.length; i++) {
            if (guild[i] != null) {
                guildIsEmpty = false;
                printCreature(guild[i]);
            }
        }
        if (guildIsEmpty) {
            System.out.println("Guild is empty");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Creature milo = new Creature("Milo", "Cat spirit", "Black", 18, true);
        Creature lumi = new Creature("Lumi", "Fairy", "Green", 9, true);
        Creature gravatia = new Creature("Gravatia", "Dragon", "Blue", 24, true);
        Creature nivora = new Creature("Nivora", "Ice serpent", "Ice blue", 15, false);
        Creature mosskin = new Creature("Mosskin", "Ancient treant", "Moss green", 30, false);

        Creature[] creatures = {
                milo,
                lumi,
                gravatia,
                nivora,
                mosskin
        };

        Creature[] guild = new Creature[3];

        int mainMenu = 0;
        int creatureMenu = 0;
        int guildMenu = 0;

        while (mainMenu != 4) {
            showMainMenu();
            mainMenu = scanner.nextInt();
            scanner.nextLine();
            if (mainMenu == 1) {

                creatureMenu = 0;

                while (creatureMenu != 4) {
                    yourCreaturesMenu();
                    creatureMenu = scanner.nextInt();
                    scanner.nextLine();
                    if (creatureMenu == 1) {
                        searchCreature(creatures, scanner);
                    } else if (creatureMenu == 2) {
                        randomCreature(creatures);
                    } else if (creatureMenu == 3) {
                        showCreatures(creatures);
                    }
                }

            } else if (mainMenu == 2) {
                battleSimulator(creatures, scanner);
            } else if (mainMenu == 3) {
                guildMenu = 0;

                while (guildMenu != 4) {
                    showGuildMenu();
                    guildMenu = scanner.nextInt();
                    scanner.nextLine();
                    if (guildMenu == 1) {
                        addCreature(creatures, guild, scanner);
                    } else if (guildMenu == 2) {
                        removeCreature(guild, scanner);
                    } else if (guildMenu == 3) {
                        showGuild(guild);
                    }
                }
            }
        }

        System.out.println("You've exited the menu");
        scanner.close();
    }
}