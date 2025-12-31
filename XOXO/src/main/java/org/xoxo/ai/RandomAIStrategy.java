package org.xoxo.ai;

import org.xoxo.board.Board;
import org.xoxo.model.Move;

import java.util.List;
import java.util.Random;

public class RandomAIStrategy implements AIStrategy {

    private final Random random = new Random();

    @Override
    public Move decideMove(Board board, char symbol) {
        List<Move> availableMoves = board.getAvailableMove();
        return availableMoves.get(random.nextInt(availableMoves.size()));
    }
}
