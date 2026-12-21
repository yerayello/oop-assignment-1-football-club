package footballclub;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Player player1 = new Player();
        System.out.println("=== Create a player ===");
        System.out.print("Name: ");
        player1.setName(scanner.nextLine());
        System.out.print("Age (16-60): ");
        player1.setAge(scanner.nextInt());
        System.out.print("Goals this season: ");
        player1.setGoals(scanner.nextInt());

        Player player2 = new Player("Dani", 21, 5, false);
        Player player3 = new Player("Alex", 24, 3, true);

        System.out.println("\n=== Player update ===");
        System.out.println(player1.getName() + " - injured before: " + player1.getInjured());
        player1.setInjured(true);
        System.out.println(player1.getName() + " - injured after: " + player1.getInjured());
        player1.setInjured(false);

        System.out.println(player2.getName() + " - goals before: " + player2.getGoals());
        player2.scoreGoal();
        System.out.println(player2.getName() + " - goals after: " + player2.getGoals());

        Player[] players = {player1, player2, player3};

        System.out.println("\n=== Squad ===");
        for (int i = 0; i < players.length; i++) {
            System.out.println(players[i].getName()
                    + " | Age: " + players[i].getAge()
                    + " | Goals: " + players[i].getGoals()
                    + " | Can play: " + players[i].canPlay());
        }
        System.out.println("Players created: " + Player.getPlayerCount());

        Coach coach = new Coach("Martin", 4, 2500.0);
        System.out.println("\n=== Coach ===");
        System.out.println("Name: " + coach.getName());
        System.out.println("Monthly salary: " + coach.getMonthlySalary());
        System.out.println("Annual salary: " + coach.calculateAnnualSalary());
        System.out.println("Experience before: " + coach.getExperience());
        coach.completeSeason();
        System.out.println("Experience after: " + coach.getExperience());

        Team team = new Team("Astana United", 5, 2, 1);
        System.out.println("\n=== Team ===");
        System.out.println("Name: " + team.getName());
        System.out.println("Points before match: " + team.calculatePoints());
        team.recordMatch(2, 1);
        System.out.println("Wins: " + team.getWins());
        System.out.println("Draws: " + team.getDraws());
        System.out.println("Losses: " + team.getLosses());
        System.out.println("Points after match: " + team.calculatePoints());

        scanner.close();
    }
}
