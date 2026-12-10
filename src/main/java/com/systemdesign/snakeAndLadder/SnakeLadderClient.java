package com.systemdesign.snakeAndLadder;

/**
 * Client / entry point.
 *
 * Wires up a Game and runs it to completion. The Game object builds its own
 * board (10x10), dice (1 die) and players, then drives turn-by-turn play until
 * a winner reaches the final cell.
 *
 * Each run is non-deterministic: the board's snakes and ladders are placed
 * randomly and the dice rolls are random, so the output differs every time.
 */
public class SnakeLadderClient {

    public static void main(String[] args) {
        System.out.println("<======= Snake & Ladder Game =======>\n");

        Game game = new Game();
        game.startGame();
    }
}
