public class GameRandom {


    public static void main(String[] args) {

        String[] players = {"Черепаха", "Кузнечик", "Муравей", "Пчела"};
        int[][] coordinates = {
                {1, 19},
                {43, 50},
                {17, 1},
                {1, 1}
        };
        int[][] direct = {
                {1, 1, 1, 0},
                {1, 2, 1, 0},
                {1, 1, 1, 1},
                {2, 3, 2, 1}
        };
        Gamers game = new Gamers(players, coordinates, direct);
        System.out.println(game);

    }
}