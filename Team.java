public class Team {
    Player[] players = new Player[10];
    int count = 0;

    // 1. Add player
    void addPlayer(Player p) {
        players[count++] = p;
        System.out.println("Player added");
    }

    // 2. Remove player
    void removePlayer(int id) {
        for (int i = 0; i < count; i++) {
            if (players[i].id == id) {
                players[i] = players[count - 1];
                count--;
                System.out.println("Player removed");
                return;
            }
        }
        System.out.println("Player not found");
    }

    // 3. Update position
    void updatePosition(int id, String pos) {
        for (int i = 0; i < count; i++) {
            if (players[i].id == id) {
                players[i].position = pos;
                System.out.println("Position updated");
                return;
            }
        }
        System.out.println("Player not found");
    }

    // 4. View team
    void viewTeam() {
        for (int i = 0; i < count; i++) {
            System.out.println(
                players[i].id + " " +
                players[i].name + " " +
                players[i].position +
                (players[i].captain ? " (Captain)" : "")
            );
        }
    }

    // 5. Count players
    void countPlayers() {
        System.out.println("Total players: " + count);
    }

    // 6. Search player
    void searchPlayer(int id) {
        for (int i = 0; i < count; i++) {
            if (players[i].id == id) {
                System.out.println("Found: " + players[i].name);
                return;
            }
        }
        System.out.println("Player not found");
    }

    // 7. Change captain
    void changeCaptain(int id) {
        for (int i = 0; i < count; i++) {
            players[i].captain = false;
            if (players[i].id == id) {
                players[i].captain = true;
            }
        }
        System.out.println("Captain changed");
 }
}