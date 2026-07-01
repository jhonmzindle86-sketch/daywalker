public class MainPokemon {

    public static void main(String[] args) {

        Pokemon pokemon1 =
            new Pokemon("Charmander", 30, 10, 8);

        Pokemon pokemon2 =
            new Pokemon("Squirtle", 35, 10, 6);

        while (pokemon1.isAlive() &&
               pokemon2.isAlive()) {

            if (pokemon1.useEnergy(2)) {

                System.out.println(
                    pokemon1.name +
                    " attacks!"
                );

                pokemon2.takeDamage(
                    pokemon1.attack
                );

                System.out.println(
                    pokemon2.name +
                    " HP: " +
                    pokemon2.hp
                );
            }
            else {
                System.out.println(
                    pokemon1.name +
                    " does not have enough energy!"
                );
            }

            if (!pokemon2.isAlive()) {
                break;
            }

            if (pokemon2.useEnergy(2)) {

                System.out.println(
                    pokemon2.name +
                    " attacks!"
                );

                pokemon1.takeDamage(
                    pokemon2.attack
                );

                System.out.println(
                    pokemon1.name +
                    " HP: " +
                    pokemon1.hp
                );
            }
            else {
                System.out.println(
                    pokemon2.name +
                    " does not have enough energy!"
                );
            }
        }

        if (pokemon1.isAlive()) {
            System.out.println(
                pokemon1.name +
                " wins!"
            );
        }
        else {
            System.out.println(
                pokemon2.name +
                " wins!"
            );
        }
    }
}