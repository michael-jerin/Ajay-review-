package org.xoxo.rules;

import org.xoxo.board.Board;

public class TicTacToeRules implements RuleEngine {

    @Override
    public boolean checkWin(Board board, char symbol) {
        int size = board.getSize();
        char[][] grid = new char[size][size];

        for(int i = 0; i < size; i++) {
            for(int j = 0; j < size; j++) {
                grid[i][j] = board.getCell(i, j);
            }
        }

        for(int i = 0; i < size; i++) {
            boolean win = true;
            for(int j = 0; j < size; j++) {
                if(grid[i][j] != symbol) {
                    win = false;
                }
            }
            if(win) {
                return true;
            }
        }

        for(int i = 0; i < size; i++) {
            boolean win = true;
            for(int j = 0; j < size; j++) {
                if(grid[j][i] != symbol) {
                    win = false;
                }
            }
            if(win) {
                return true;
            }
        }

        boolean win = true;
        for(int i = 0; i < size; i++) {
            if(grid[i][i] != symbol) {
                win = false;
            }
        }

        if(win) return true;

        win = true;
        for(int i = 0; i < size; i++) {
            if(grid[i][size - 1 - i] != symbol) {
                win = false;
            }
        }

        if(win) return true;

        return false;
    }

    @Override
    public boolean isDraw(Board board) {
        return board.getAvailableMove().isEmpty();
    }
}
