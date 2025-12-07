import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Table table= new Table();

        print(table.getTable());

        Input input = new Input();

        for (int i = 0; i < 9; i++) {
            input.next();
            if (!table.setSign(input.getSymbol(), input.getX(), input.getY())) {
                i--;
                input.revert();
                System.out.println("Ход неверный.");
                continue;
            }

            if (table.isFull()) {
                System.out.println("Ничья.");
            }

            if (table.isWin()) {
                System.out.println(input.getSymbol() + " выиграл.");
                break;
            }

            print(table.getTable());
        }
        print(table.getTable());
    }


    public static void print(char[][] table) {
        System.out.println("---------");
        for (int i = 0; i < 3; i++) {
            System.out.println(table[i][0] + " | " + table[i][1] + " | " + table[i][2]);
            System.out.println("---------");
        }

    }
}