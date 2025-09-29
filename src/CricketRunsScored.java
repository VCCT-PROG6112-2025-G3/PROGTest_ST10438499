import java.util.Scanner;

abstract class Cricket {
    protected String playerName;
    protected String[] stadiums;
    protected int[] runsPerStadium;
    protected int totalRuns;

    public Cricket(String playerName, String[] stadiums) {
        this.playerName = playerName;
        this.stadiums = stadiums;
        this.runsPerStadium = new int[stadiums.length];
        this.totalRuns = 0;
    }

    public void computeTotalRuns() {
        int sum = 0;
        for (int r : runsPerStadium) {
            sum += r;
        }
        totalRuns = sum;
    }

    public void printReport() {
        
        System.out.println("Cricket: " + playerName);
    }
}

class Cricketer extends Cricket {
    public Cricketer(String playerName, String[] stadiums) {
        super(playerName, stadiums);
    }

    
    public void printReport() {
        System.out.println();
        System.out.println("Batsman runs scored report");
        System.out.println("***************************");
        System.out.println("Cricket player: " + playerName);
        for (int i = 0; i < stadiums.length; i++) {
            System.out.println("Stadium: " + stadiums[i]);
            System.out.println("Total runs scored by \"" + playerName + "\" at " 
                + stadiums[i] + " : " + runsPerStadium[i]);
        }
        System.out.println("Overall total runs: " + totalRuns);
        System.out.println();
    }
}

public class CricketRunsScored {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Cricket Runs Input");
        System.out.print("Enter number of players: ");
        int numPlayers = scan.nextInt();
        scan.nextLine();

        String[] players = new String[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter cricketer name \"" + (i + 1) + "\": ");
            players[i] = scan.nextLine();
        }

        System.out.print("Enter number of stadiums: ");
        int numStadiums = scan.nextInt();
        scan.nextLine();

        String[] stadiums = new String[numStadiums];
        for (int j = 0; j < numStadiums; j++) {
            System.out.print("Enter stadium name \"" + (j + 1) + "\": ");
            stadiums[j] = scan.nextLine();
        }

        Cricketer[] records = new Cricketer[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            records[i] = new Cricketer(players[i], stadiums);
        }

        for (int j = 0; j < numStadiums; j++) {
            for (int i = 0; i < numPlayers; i++) {
                System.out.print("Enter the total runs scored by \"" 
                    + records[i].playerName + "\" at " + stadiums[j] + " : ");
                int runs = scan.nextInt();
                records[i].runsPerStadium[j] = runs;
            }
        }

        for (Cricketer rec : records) {
            rec.computeTotalRuns();
        }

        System.out.println("Final Reports");
        for (Cricketer rec : records) {
            rec.printReport();
        }

        scan.close();
    }
}
