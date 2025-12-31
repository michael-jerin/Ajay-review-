package org.xoxo.player;

import org.xoxo.board.Board;
import org.xoxo.model.Move;

public interface Player {
    String getName();
    char getSymbol();
    Move makeMove(Board board);
}
