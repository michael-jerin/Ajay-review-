package org.xoxo.rules;

import org.xoxo.board.Board;

public interface RuleEngine {
    boolean checkWin(Board board, char symbol);
    boolean isDraw(Board board);
}
