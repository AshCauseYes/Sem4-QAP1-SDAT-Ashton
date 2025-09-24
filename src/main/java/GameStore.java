import java.util.ArrayList;

public class GameStore {
    static void main() {
        ArrayList<Game> gamesList = new ArrayList<>();
        ArrayList<Game> cart = new ArrayList<>();

        gamesList.add(new Game("Hollow Knight", "Metroidvania", 19.49));
        gamesList.add(new Game("Hollow Knight: Silksong", "Metroidvania", 25.99));
        gamesList.add(new Game("Balatro", "Roguelike", 18.99));
        gamesList.add(new Game("Ship of Fools", "Roguelite", 28.99));
        gamesList.add(new Game("Keep Talking and Nobody Explodes", "Puzzle", 19.49));




    }
}
