package org.xoxo.app;

import org.xoxo.ai.RandomAIStrategy;
import org.xoxo.board.Board;
import org.xoxo.board.NxNBoard;
import org.xoxo.player.ComputerPlayer;
import org.xoxo.player.HumanPlayer;
import org.xoxo.rules.GameEngine;
import org.xoxo.rules.RuleEngine;
import org.xoxo.rules.TicTacToeRules;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Board board = new NxNBoard(3);
        RuleEngine rules = new TicTacToeRules();

        HumanPlayer humanPlayer = new HumanPlayer("Player", 'X', scanner);
        ComputerPlayer computerPlayer = new ComputerPlayer("AI", 'O', new RandomAIStrategy());

        GameEngine engine = new GameEngine(board, rules, humanPlayer, computerPlayer);
        engine.start();
    }
}
