import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Team team = new Team();

        while (true) {
            System.out.println("\n1.Add 2.Remove 3.Update Position 4.View 5.Count 6.Search 7.Change Captain 8.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Id Name Position: ");
                    team.addPlayer(new Player(sc.nextInt(), sc.next(), sc.next()));
                    break;

                case 2:
                    team.removePlayer(sc.nextInt());
                    break;

                case 3:
                    team.updatePosition(sc.nextInt(), sc.next());
                    break;

                case 4:
                    team.viewTeam();
                    break;

                case 5:
                    team.countPlayers();
                    break;

                case 6:
                    team.searchPlayer(sc.nextInt());
                    break;

                case 7:
                    team.changeCaptain(sc.nextInt());
                    break;

                case 8:
                    System.exit(0);
            }
  }
 }
}

