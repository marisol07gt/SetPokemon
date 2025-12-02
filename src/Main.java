//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
                Set<Pokemon> pokemons = new HashSet<>();

                pokemons.add(new Pokemon("Pikachu", "Electrico", "", 25));
                pokemons.add(new Pokemon("Charmander", "Fuego", "", 4));
                pokemons.add(new PokemonLegendario("Mewtwo", "Psiquico", "", 150, "Cueva Celeste"));

                for (Pokemon p : pokemons) {
                    System.out.println(p.obtenerInformacion());
                }

                System.out.println("Total: " + pokemons.size());
            }
        }
