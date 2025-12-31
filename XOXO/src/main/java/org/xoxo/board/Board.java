package org.xoxo.board;

import org.xoxo.model.Move;

import java.util.List;

public interface Board {
    int getSize();
    boolean isValidMove(Move move);
    void placeMove(Move move, char symbol);
    void undoMove(Move move);
    List<Move> getAvailableMove();
    char getCell(int row, int col);
    void display();
}
