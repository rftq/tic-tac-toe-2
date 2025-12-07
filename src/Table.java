public class Table {
    public static final char EMPTY = ' ';
    public static final char CROSS = 'X';
    public static final char ZERO = '0';
    private final char[][] table = {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};

    public boolean setSign(char sign, int x, int y) {
        if (table[y][x] == EMPTY) {
            table[y][x] = sign;
            return true;
        }
        return false;
    }

    public boolean isFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (table[i][j] == Table.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isWin() {
        for (int i = 0; i < 3; i++) {
            if (checkRow(i)) {
                return true;
            }
            if (checkColumn(i)) {
                return true;
            }
        }
        return checkDiagonals();
    }

    private boolean checkRow(int row) {
        return (table[row][0] == table[row][1] && table[row][1] == table[row][2]) && (table[row][0] != Table.EMPTY);
    }

    private boolean checkColumn(int col) {
        return (table[0][col] == table[1][col] && table[1][col] == table[2][col]) && (table[0][col] != Table.EMPTY);
    }

    private boolean checkDiagonals() {
        return ((table[0][0] == table[1][1] && table[1][1] == table[2][2]) || (table[0][2] == table[1][1] && table[1][1] == table[2][0])) && (table[1][1] != Table.EMPTY);
    }

    public char[][] getTable() {
        return table;
    }

}
