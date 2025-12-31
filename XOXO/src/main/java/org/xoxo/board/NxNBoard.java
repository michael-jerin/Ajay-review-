package org.xoxo.board;

import org.xoxo.model.Move;

import java.util.ArrayList;
import java.util.List;

public class NxNBoard implements Board {

    private final int size;
    private final char[][] grid;

    public NxNBoard(int size) {
        this.size = size;
        grid = new char[size][size];

        for(int i = 0; i < size; i++) {
            for(int j = 0; j < size; j++) {
                grid[i][j] = ' ';
            }
        }
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public boolean isValidMove(Move move) {
        int row = move.getRow();
        int col = move.getCol();

        return row >= 0 && row < size && col >= 0 && col < size && grid[row][col] == ' ';
    }

    @Override
    public void placeMove(Move move, char symbol) {
        if(isValidMove(move)) {
            grid[move.getRow()][move.getCol()] = symbol;
        }
    }

    @Override
    public void undoMove(Move move) {
        grid[move.getRow()][move.getCol()] = ' ';
    }

    @Override
    public List<Move> getAvailableMove() {
        List<Move> moves = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for(int j = 0; j < size; j++) {
                if(grid[i][j] == ' ') {
                    moves.add(new Move(i, j));
                }
            }
        }
        return moves;
    }

    @Override
    public char getCell(int row, int col) {
        return grid[row][col];
    }

    @Override
    public void display() {
        for(int i = 0; i < size; i++) {
            for(int j = 0; j < size; j++) {

                System.out.print(" " + grid[i][j] + " ");

                if(j!= size - 1) {
                    System.out.print("|");
                }
            }

            System.out.println();
            if(i != size - 1) {
                System.out.println("---".repeat(size) + "---");
            }
        }
        System.out.println();
    }
}
