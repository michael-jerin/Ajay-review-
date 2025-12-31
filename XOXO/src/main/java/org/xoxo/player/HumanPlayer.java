package org.xoxo.player;

import org.xoxo.board.Board;
import org.xoxo.model.Move;

import java.util.Scanner;

public class HumanPlayer implements Player{

    private final String name;
    private final char Symbol;
    private final Scanner scanner;

    public HumanPlayer(String name, char symbol, Scanner scanner) {
        this.name = name;
        Symbol = symbol;
        this.scanner = scanner;
    }

    public String getName() {
        return name;
    }

    public char getSymbol() {
        return Symbol;
    }

    @Override
    public Move makeMove(Board board) {
        int row, col;
        while(true) {
            System.out.print(name + " (" + getSymbol() + ") - Enter row (0-" + (board.getSize()-1) + "): ");
            row = scanner.nextInt();
            System.out.print(name + " (" + getSymbol() + ") - Enter column (0-" + (board.getSize()-1) + "): ");
            col = scanner.nextInt();
            Move move = new Move(row, col);
            if(board.isValidMove(move)) {
                return move;
            }
            System.out.println("Invalid move..Try again");
        }
    }
}
