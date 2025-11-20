import java.util.Random;

public class Gamers {
    String[] players;
    int[][] coordinates;
    int[][] direct;

    public Gamers(String[] players, int[][] coordinates, int[][] direct) {
        this.players = players;
        this.coordinates = coordinates;
        this.direct = direct;
    }

    public String toString() {
        boolean flag = true;
        int result = 2;
        while (flag) {
            Random random = new Random();

            for (int i = 0; i < 4; i++) {
                if (coordinates[i][0] >= 400 & coordinates[i][0] <= 599 & coordinates[i][1] >= 400 & coordinates[i][1] <= 599) {
                    result = i;
                    flag = false;
                    break;
                }
                int znach = random.nextInt(4);
                if (znach==0) {
                    coordinates[i][0] -= direct[i][znach];
                    if (coordinates[i][0] <= 0) {
                        coordinates[i][0] += 1000;
                    }
                }
                if (znach==2) {
                    coordinates[i][0] += direct[i][znach];
                    if (coordinates[i][0] > 1000) {
                        coordinates[i][0] -= 1000;
                    }
                }
                if (znach==1) {
                    coordinates[i][1] -= direct[i][znach];
                    if (coordinates[i][1] <= 0) {
                        coordinates[i][1] += 1000;
                    }
                }
                if (znach==3) {
                    coordinates[i][1] += direct[i][znach];
                    if (coordinates[i][1] > 1000) {
                        coordinates[i][1] -= 1000;
                    }
                }

            }

        }
        return players[result] + " - winner (" + coordinates[result][0] + ", " + coordinates[result][1] + ")";
    }


//    public String toString() {
//        String result = " " + clientNumb + ", " + summa + ", " + status + ": ";
//        for (int i = 0; i < productCount; i++) {
//            result += products[i].product.name + " - " + products[i].count + ", ";
//
//        }
//
//        return result;
//    }
}
