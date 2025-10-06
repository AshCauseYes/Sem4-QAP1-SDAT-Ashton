import java.util.ArrayList;
import java.util.Scanner;

public class GameStore {
    static void main() {
        ArrayList<Game> gamesList = new ArrayList<>();
        ArrayList<Game> cart = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        gamesList.add(new Game("Hollow Knight", "Metroidvania", 19.49));
        gamesList.add(new Game("Hollow Knight: Silksong", "Metroidvania", 25.99));
        gamesList.add(new Game("Balatro", "Roguelike", 18.99));
        gamesList.add(new Game("Ship of Fools", "Roguelite", 28.99));
        gamesList.add(new Game("Keep Talking and Nobody Explodes", "Puzzle", 19.49));

        while (true) {
            System.out.println("Welcome to GameStore! How can we help you today?\n");
            System.out.println("1: View list of available games");
            System.out.println("2: View games in cart");
            System.out.println("3: Purchase games in cart");
            System.out.println("4: Exit program\n");
            System.out.print("> ");


            int choice = scanner.nextInt();
            do {
                switch (choice) {
                    case 1:
                        viewGamesList(gamesList, scanner, cart);
                        break;
                    case 2:
                        viewCart(scanner, cart);
                        break;
                    case 3:
                        checkoutCart(scanner, cart);
                        break;
                    case 4:
                        System.out.println("Thanks for shopping!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid option. Try again.");
                        System.out.print("> ");
                        choice = scanner.nextInt();
                }
            } while (choice != 1 && choice != 2 && choice != 3);
        }
    }

    private static void viewGamesList(ArrayList<Game> gamesList, Scanner scanner, ArrayList<Game> cart) {
        for (int i = 0; i < gamesList.size(); i++) {
            System.out.println((i + 1) + ": " + gamesList.get(i) + "\n");
        }

        System.out.println("Enter the game's number to add it to the cart, or type 0 to exit.");
        while (true) {
            System.out.print("> ");
            int gameChoice = scanner.nextInt();
            if (gameChoice == 0) break;
            else if (gameChoice < 1 || gameChoice > gamesList.size())  {
                System.out.println("Invalid game number, try again");
            }
            else {
                Game gameChosen = gamesList.get(gameChoice - 1);
                cart.add(gameChosen);
                System.out.println(gameChosen.getTitle() + " has been added to the cart.");
            }
        }
    }

    private static void viewCart(Scanner scanner, ArrayList<Game> cart) {
        scanner.nextLine(); //Buffer
        if (cart.isEmpty()) {
            System.out.println("Cart is empty! Add some games from the game list.");
        }
        else {
            double total = 0;
            System.out.println("Cart contents:");
            for (Game game : cart) {
                System.out.printf("%s: $%#.2f%n", game.getTitle(), game.getPrice());
                total += game.getPrice();
            }
            System.out.printf("Total: $%#.2f", total);
        }

        System.out.println("\nPress enter to return to menu...");
        scanner.nextLine();
    }

    public static void checkoutCart(Scanner scanner, ArrayList<Game> cart) {
        scanner.nextLine(); //Buffer
        if (cart.isEmpty()) {
            System.out.println("Cart is empty! Add some games from the game list.");
        }
        else {
            double total = 0;
            for (Game game : cart) total += game.getPrice();
            System.out.printf("Purchase %d %s for $%#.2f? (y/n)", cart.size(), cart.size() == 1 ? "game" : "games", total);

            String confirmation;
            do {
                System.out.print("\n> ");
                confirmation = scanner.nextLine();
                if (confirmation.equalsIgnoreCase("y")) {
                    cart.clear();
                    System.out.println("Purchase successful. Thanks for shopping!");
                }
                else if (confirmation.equalsIgnoreCase("n")) {
                    System.out.println("Purchase canceled, feel free to come back later!");
                }
                else {
                    System.out.println("Invalid option, try again");
                }
            } while (!confirmation.equalsIgnoreCase("y") && !confirmation.equalsIgnoreCase("n"));
        }
        System.out.println("Press enter to return to menu...");
        scanner.nextLine();
    }
}
