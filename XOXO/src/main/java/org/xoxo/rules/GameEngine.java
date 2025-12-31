package org.xoxo.rules;

import org.xoxo.board.Board;
import org.xoxo.model.Move;
import org.xoxo.player.Player;

public class GameEngine {

    private final Board board;
    private final RuleEngine ruleEngine;
    private final Player[] players;
    private int currentPlayerIndex = 0;

    public GameEngine(Board board, RuleEngine ruleEngine, Player player1, Player player2) {
        this.board = board;
        this.ruleEngine = ruleEngine;
        this.players = new Player[]{player1, player2};
    }

    public void start() {
        System.out.println("Game Started...");
        board.display();

        while(true) {
            Player cuurentPlayer = players[currentPlayerIndex];
            Move move = cuurentPlayer.makeMove(board);

            board.placeMove(move, cuurentPlayer.getSymbol());
            board.display();

            if(ruleEngine.checkWin(board, cuurentPlayer.getSymbol())) {
                System.out.println(cuurentPlayer.getName() + "WINS");
                break;
            }

            if(ruleEngine.isDraw(board)) {
                System.out.println("Game is Draw!");
                break;
            }
            switchTurn();
        }
    }

    private void switchTurn() {
        currentPlayerIndex = 1 - currentPlayerIndex;
    }
}
