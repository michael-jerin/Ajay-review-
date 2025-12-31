package org.xoxo.player;

import org.xoxo.ai.AIStrategy;
import org.xoxo.board.Board;
import org.xoxo.model.Move;

public class ComputerPlayer implements Player{

    private final String name;
    private final char symbol;
    private final AIStrategy strategy;

    public ComputerPlayer(String name, char symbol, AIStrategy strategy) {
        this.name = name;
        this.symbol = symbol;
        this.strategy = strategy;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public char getSymbol() {
        return symbol;
    }

    @Override
    public Move makeMove(Board board) {
        System.out.println(name + "is thinking...");
        return strategy.decideMove(board, symbol);
    }
}
