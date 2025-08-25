//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ScoreBoard board = new ScoreBoard();
        board.PlayerStoring(10);

       ScoreBoard.addPlayer(new Player(1, "Ali", 95));
       ScoreBoard.addPlayer(new Player(2, "Zeynep", 97));
       ScoreBoard.addPlayer(new Player(3, "Gülay", 89));
       ScoreBoard.addPlayer(new Player(4, "Zehra", 92));
       ScoreBoard.addPlayer(new Player(5, "Akif", 98));
       ScoreBoard.addPlayer(new Player(6, "Batuhan", 97));
       ScoreBoard.addPlayer(new Player(7, "Fatma", 89));
       ScoreBoard.addPlayer(new Player(8, "Irmak", 92));
    }



    HuntRoute[] routes = {
            new HuntRoute(1, 25, 12),
            new HuntRoute(2, 54, 7),
            new HuntRoute(3, 61, 15),
            new HuntRoute(4, 45, 5)
    };
}