package org.xoxo.ai;

import org.xoxo.board.Board;
import org.xoxo.model.Move;

public interface AIStrategy {
    Move decideMove(Board board, char symbol);
}
