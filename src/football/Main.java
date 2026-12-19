package football;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Player ronaldo = new Player("Cristiano Ronaldo", 41, false, "Forward", 15.0, 991);
        Club realMadrid = new Club("Real Madrid", "La Liga", 75, 250.5, true);
        Match elClasico = new Match("Real Madrid", "Barcelona", 3, 1, true);
        Scanner scanner = new Scanner((System.in));
        Player customPlayer = new Player();

        System.out.print("Enter player name: ");
        customPlayer.setName(scanner.nextLine());

        System.out.print("Enter age: ");
        customPlayer.setAge(scanner.nextInt());

        System.out.print("Enter goals: ");
        customPlayer.setGoals(scanner.nextInt());

        scanner.nextLine();

        System.out.print("Enter position: ");
        customPlayer.setPosition(scanner.nextLine());

        System.out.print("Enter market value: ");
        customPlayer.setMarketValue(scanner.nextDouble());

        System.out.print("Is injured (true/false): ");
        customPlayer.setInjured(scanner.nextBoolean());
        ronaldo.updateSeasonStats(42, 100, 15.4);
        System.out.println("Next year stats of goat:" + ronaldo.getGoals());

        boolean canPlay = ronaldo.isAvailableToPlay();
        System.out.println(ronaldo.getName() + " available to play: " + canPlay);


        System.out.println("Budget before: " + realMadrid.getBudget());
        realMadrid.setBudget(300.0);
        System.out.println("Budget after: " + realMadrid.getBudget());

        System.out.println(realMadrid.getName() + " can afford transfer: " + realMadrid.canAfford(99.0));
        System.out.println("Points before win: " + realMadrid.getPoints());
        realMadrid.addPoints(3);
        System.out.println("Points after win: " + realMadrid.getPoints());


        String winner = elClasico.getWinner();
        System.out.println("Match winner: " + winner);

        Match derby = new Match("Arsenal", "Chelsea", 2, 2, false);
        System.out.println("Is finished before: " + derby.isFinished());
        derby.finishMatch();
        System.out.println("Is finished after: " + derby.isFinished());


        Player antony = new Player("Antony Mateus", 26, false, "Right winger", 90.0, 203);

        Player[] goats = {ronaldo, customPlayer, antony};

        System.out.println(" goat list ");
        for (int i = 0; i < goats.length; i++) {
            System.out.println((i + 1) + ". " + goats[i].getName()
                    + " / Position: " + goats[i].getPosition()
                    + " / Goals: " + goats[i].getGoals()
                    + " / Available: " + goats[i].isAvailableToPlay());
        }
        System.out.println("Total players created: " + Player.getPlayerCount());
    }

}
