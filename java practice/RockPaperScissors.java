import java.util.Scanner;

public class RockPaperScissors {

    static String getComputerChoice() {
        int choice = (int)(Math.random() * 3);
        if (choice == 0) return "rock";
        else if (choice == 1) return "paper";
        else return "scissors";
    }

    static String findWinner(String user, String computer) {
        if (user.equals(computer)) {
            return "draw";
        } else if (
            (user.equals("rock") && computer.equals("scissors")) ||
            (user.equals("paper") && computer.equals("rock")) ||
            (user.equals("scissors") && computer.equals("paper"))
        ) {
            return "user";
        } else {
            return "computer";
        }
    }

    static String[][] calculateStats(int userWins, int compWins, int draws, int totalGames) {
        String[][] stats = new String[2][3];

        double userPercent = (userWins * 100.0) / totalGames;
        double compPercent = (compWins * 100.0) / totalGames;

        stats[0][0] = "User";
        stats[0][1] = String.valueOf(userWins);
        stats[0][2] = String.format("%.2f", userPercent) + "%";

        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(compWins);
        stats[1][2] = String.format("%.2f", compPercent) + "%";

        return stats;
    }

    static void displayResults(String[][] stats, int draws) {
        System.out.println("\n--- Final Stats ---");
        System.out.println("Player\tWins\tWin %");
        System.out.println("---------------------------");
        for (String[] row : stats) {
            System.out.println(row[0] + "\t" + row[1] + "\t" + row[2]);
        }
        System.out.println("Draws: " + draws);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int games = sc.nextInt();
        sc.nextLine(); 

        int userWins = 0, compWins = 0, draws = 0;

        for (int i = 1; i <= games; i++) {
            System.out.print("\nGame " + i + " - Enter rock, paper, or scissors: ");
            String userChoice = sc.nextLine().toLowerCase();
            String compChoice = getComputerChoice();

            String winner = findWinner(userChoice, compChoice);

            System.out.println("Computer chose: " + compChoice);

            if (winner.equals("user")) {
                System.out.println("You win!");
                userWins++;
            } else if (winner.equals("computer")) {
                System.out.println("Computer wins!");
                compWins++;
            } else {
                System.out.println("It's a draw!");
                draws++;
            }
        }

        String[][] stats = calculateStats(userWins, compWins, draws, games);
        displayResults(stats, draws);

        sc.close();
    }
}
