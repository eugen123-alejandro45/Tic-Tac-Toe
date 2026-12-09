import java.util.Scanner;

public class Board {
    public String[][] board;

    public Board() {
        board = new String[3][3];
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                board[row][col] = ".";
            }
        }
    }

    public boolean shoot(int row, int col, Player player) {
        if (board[row - 1][col - 1].equals(".")) {
            board[row - 1][col -1] = player.getSynbol();
            return true;
        }
        return false;
    }

    public boolean wins(Player player) {
        boolean wins = false;

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                if (player.getName().equals(row == 3 && col == 3)) {
                    if (player.getName().equals(row == 3 && col == 2)) {
                        if (player.getName().equals(row == 3 && col == 1)) {
                            System.out.println("El jugador " + player.getName() + "ganó");
                            return wins = true;
                        }
                    }
                }
            }
        }
        return wins;
    }

    @Override
    public String toString() {
        String s = "   ";
        for (int i = 1; i < board[0].length + 1; i++) {
            s += i + "  ";
        }
        s += "\n";

        for (int row = 0; row < board.length; row++) {
            s += (row + 1) + "  ";
            for (int col = 0; col < board[0].length; col++) {
                s += board[row][col] + "  ";
            }
            s += "\n";
        }
        return s;
    }
}
