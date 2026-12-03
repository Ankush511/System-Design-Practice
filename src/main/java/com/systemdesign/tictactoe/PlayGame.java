package com.systemdesign.tictactoe;

import com.systemdesign.tictactoe.model.GameStatus;

public class PlayGame {
    public static void main(String[] args){
        System.out.println("Welcome to Tic Tac Toe!");
        TicTacToeGame game = new TicTacToeGame();
        game.initializeGame();
        GameStatus status = game.startGame();
        System.out.println("\n===>>> GAME OVER: ");
        switch (status) {
            case WIN:
                System.out.print(game.winner.name + " won the game");
                break;
            case DRAW:
                System.out.print(" Its a Draw!");
                break;
            default:
                System.out.print(" Game Ends");
                break;
        }


    }
}
