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

    public void shoot(int row, int col, Player player) {
        board[row - 1][col -1] = player.getSynbol();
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
