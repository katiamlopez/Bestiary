public class Creature {
    String name;
    String species;
    String color;
    int level;
    boolean friendly;

    int health;
    int attack;

    Creature(String name, String species, String color, int level, boolean friendly) {
        this.name = name;
        this.species = species;
        this.color = color;
        this.level = level;
        this.friendly = friendly;

        this.health = level * 5;
        this.attack = level * 2;
    }
}
