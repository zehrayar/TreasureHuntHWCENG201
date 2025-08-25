public class ScoreBoard { //quickSort

        public static Player[] players;
        public static int count;

        public void PlayerStoring(int capacity) {
            players = new Player[capacity];
            count = 0;
        }

        public static void addPlayer(Player player) {
            if (count < players.length) { //players.length dizinin kaç eleman tutabildiği(kapasite). count ise kaç oyuncu eklediğimiz gösterir.
                players[count] = player; //dizide boş olan ilk indekse koyduğumuzu söylüyoruz.
                count++;//burada da arttırmamızı yapıyoruz sıradaki eklemeye geçebiliyoruz.
            } else {
                System.out.println("Player Storage is full");
            }
        }
    private static void sortingScoreboard(int[] array, int low, int high) {
        if (low < high) {
            int pi = splitArray(array, low, high);


            sortingScoreboard(array, low, pi - 1);
            sortingScoreboard(array, pi + 1, high);
        }
    }


    private static int splitArray(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        return i + 1;
    }


}
