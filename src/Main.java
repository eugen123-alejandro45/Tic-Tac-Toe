public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        System.out.println(board);
        Player player1 = new Player("Eugen", "0");
        Player player2 = new Player("Guess", "X");
        board.shoot(1,1,player1);
        board.shoot(2,3,player2);
        System.out.println(board);
    }
}
