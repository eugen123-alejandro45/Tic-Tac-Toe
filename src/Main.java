import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean gameOver = false;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter name for player X: ");
        String name1 = input.nextLine();
        System.out.println("Enter name for player O: ");
        String name2 = input.nextLine();
        Player p1 = new Player(name1, "X");
        Player p2 = new Player(name2, "0");
        Player currentPlayer = p1;
        Board board = new Board();
        while (!gameOver) {
            System.out.println(board);
            System.out.println(currentPlayer.getName() + "(" + currentPlayer.getSynbol() + "enter row:");
            int row = input.nextInt();
            System.out.println(currentPlayer.getName() + "(" + currentPlayer.getSynbol() + ") enter column:");
            int col = input.nextInt();
            if (board.shoot(row,col,currentPlayer)) {
                if (board.wins(currentPlayer)) {
                    System.out.println(board);
                    System.out.println("You win " + currentPlayer.getName());
                    gameOver = true;
                }
                if (currentPlayer == p1) {
                    currentPlayer = p2;
                } else {
                    currentPlayer = p1;
                }
            } else {
                System.out.println("Only empty cells. Play again");
            }
        }
    }
}
