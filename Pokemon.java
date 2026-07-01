public class Pokemon {

    String name;
    int hp;
    int energy;
    int attack;

    Pokemon(String name, int hp, int energy, int attack) {
        this.name = name;
        this.hp = hp;
        this.energy = energy;
        this.attack = attack;
    }

    boolean isAlive() {
        return hp > 0;
    }

    void takeDamage(int damage) {
        hp -= damage;

        if (hp < 0) {
            hp = 0;
        }
    }

    boolean useEnergy(int amount) {

        if (energy >= amount) {
            energy -= amount;
            return true;
        }

        return false;
    }
}