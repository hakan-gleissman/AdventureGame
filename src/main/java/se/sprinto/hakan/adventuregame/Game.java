package se.sprinto.hakan.adventuregame;

import se.sprinto.hakan.adventuregame.model.Creature;
import se.sprinto.hakan.adventuregame.model.Goblin;
import se.sprinto.hakan.adventuregame.model.Player;

import java.util.Scanner;

public class Game {

    public static final String WEST = "west";
    public static final String EAST = "east";
    public static final String TOWN_CENTER = "centre";
    public static final String NORTH = "north";
    public static final String SOUTH = "south";
    public static final String START = "start";
    private Scanner scanner = new Scanner(System.in);
    public static final String WRONG_WAY = "You can´t go that way";

    private String currentLocation = START;
    private Player player;
    private Goblin goblin;
    private boolean foundKey = false;
    private boolean running = true;

    public void start() {
        player = new Player(5, 20, "Player", 2);
        goblin = new Goblin(5, 15, "Goblin", 1);

        menu();
        townCentre();

        while (running && player.isAlive()) {
            String userInput = scanner.nextLine();
            processInput(userInput);
        }

        System.out.println("Thank you for playing!");
    }

    private void menu() {
        System.out.println("In this adventure game, your goal is to defeat a goblin, " +
                "which will make you find a key.");
        System.out.println("With the key, you can unlock a door and complete the game.");
        System.out.println();
        System.out.println("Possible commands are: go north, go south, go west, " +
                "go east, go to town, fight, and quit.");
        System.out.println();
        System.out.println("From the town, you can only go in one of the four " +
                "directions. From any direction, you can only return to the town.");
        System.out.println();
    }

    private void processInput(String userInput) {
        switch (userInput) {
            case "go north" -> north();
            case "go south" -> south();
            case "go east" -> east();
            case "go west" -> west();
            case "go to town" -> townCentre();
            case "fight" -> fightOneRound();
            case "quit" -> running = false;
            default -> System.out.println("Invalid command.");
        }
    }

    private void fightOneRound() {
        if (!currentLocation.equals(WEST)) {
            System.out.println("There is nothing to fight here.");
            return;
        }
        if (!goblin.isAlive()) {
            System.out.println("The goblin is already dead.");
            return;
        }
        executeAttack(player, goblin);
        if (goblin.isAlive()) {
            executeAttack(goblin, player);
        } else {
            System.out.println("As the goblin falls, it drops a key. You pick it up.");
            foundKey = true;
        }
        if (player.isAlive() && goblin.isAlive()) {
            System.out.println("Do you want to keep fighting or return to town?");
        }
    }

    void executeAttack(Creature attacker, Creature defender) {
        attacker.attack(defender);
        System.out.println(attacker.getName() + " attacks " + defender.getName());
        if (defender.isAlive()) {
            System.out.println(defender.getName() + " now has " + defender.getHealth() + " health left.");
        } else {
            System.out.println(defender.getName() + " has died!");
        }
    }

    private void townCentre() {
        if (!currentLocation.equals(TOWN_CENTER)) {
            System.out.println("You stand in the middle of a busy town square. What do you want to do?");
            currentLocation = TOWN_CENTER;
        } else {
            System.out.println(WRONG_WAY);
        }
    }

    private void west() {
        String displayMessage = "You walk west. The birds are singing and life feels easy. A goblin is here! Do you want to fight or go somewhere else?";
        if (!goblin.isAlive()) {
            displayMessage = "You walk west. The birds are singing and the air is calm – the goblin is gone.";
        }
        moveFromTownCenter(displayMessage, WEST);
    }

    private void moveFromTownCenter(String message, String location) {
        if (currentLocation.equals(TOWN_CENTER)) {
            System.out.println(message);
            currentLocation = location;
        } else {
            System.out.println(WRONG_WAY);
        }
    }

    private void east() {
        if (foundKey && currentLocation.equals(TOWN_CENTER)) {
            gameEnding();
        } else {
            moveFromTownCenter("You walk east. A locked door blocks your path.", EAST);
        }
    }

    private void gameEnding() {
        System.out.println("You walk east, unlock the door with the key, and step through. You have completed the game!");
        running = false;
    }

    private void north() {
        moveFromTownCenter("You walk north and see the mountains rising on the horizon.", NORTH);
    }

    private void south() {
        moveFromTownCenter("You walk south. The ground becomes muddy, and you smell the scent of a swamp.", SOUTH);
    }
}

