import java.util.Scanner;

public class Input {
    private char symbol = Table.EMPTY;
    private int x = Table.EMPTY;
    private int y;

    Scanner scanner = new Scanner(System.in);

    public void next() {
        if (symbol != Table.ZERO) {
            symbol = Table.ZERO;
        } else {
            symbol = Table.CROSS;
        }
        System.out.print("x=");
        x = scanner.nextInt();
        System.out.print("y=");
        y = scanner.nextInt();
    }

    public void revert() {
        if (symbol != Table.ZERO) {
            symbol = Table.ZERO;
        } else {
            symbol = Table.CROSS;
        }
    }

    public char getSymbol() {
        return symbol;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
