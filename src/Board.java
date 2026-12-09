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
        //fila
        for (int row = 0; row < board.length; row++) {
            int aciertos = 0;
            for (int col = 0; col < board[0].length; col++) {
                if (board[row][col].equals(player.getSynbol())) {
                    aciertos++;
                    if (aciertos == 3) {
                        return true;
                    }
                }
            }
        }
        //Columna
        for (int col = 0; col < board[0].length; col++) {
            int aciertos = 0;
            for (int row = 0; row < board.length; row++) {
                if (board[row][col].equals(player.getSynbol())) {
                    aciertos++;
                    if (aciertos == 3) {
                        return true;
                    }
                }
            }
        }
        // Diagonal natural
        int aciertos = 0;
        for (int i = 0; i < board.length; i++) {
            if (board[i][i].equals(player.getSynbol())) {
                aciertos++;
                if (aciertos == 3) {
                    return true;
                }
            }
        }
        //Diagonal invertida
        aciertos = 0;
        for (int row = 0; row < board.length; row++) {
            if (board[row][2 - row].equals(player.getSynbol())) {
                aciertos++;
            }
        }
        return false;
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
