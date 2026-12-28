package stu.cn.ua.tictactoe.model;

import java.util.Arrays;

/** Логіка гри. Не залежить від Android. */
public class Game {

    public static final char EMPTY = '-';
    public static final char PLAYER = 'X';
    public static final char COMPUTER = 'O';

    public enum Status { IN_PROGRESS, PLAYER_WON, COMPUTER_WON, DRAW }

    private static final int[][] LINES = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
    };
    private final char[] board = new char[9];

    public Game() {
        Arrays.fill(board, EMPTY);
    }

    /** Відновлення гри зі збереженого рядка. */
    public Game(String state) {
        state.getChars(0, board.length, board, 0);
    }

    public String getState() {
        return new String(board);
    }

    public char getCell(int index) {
        return board[index];
    }

    public Status getStatus() {
        if (hasWon(PLAYER)) return Status.PLAYER_WON;
        if (hasWon(COMPUTER)) return Status.COMPUTER_WON;
        for (char cell : board) {
            if (cell == EMPTY) return Status.IN_PROGRESS;
        }
        return Status.DRAW;
    }

    /** Ставить позначку у вільну клітинку, поки гра триває. */
    public boolean move(int index, char mark) {
        if (board[index] != EMPTY || getStatus() != Status.IN_PROGRESS) return false;
        board[index] = mark;
        return true;
    }

    private boolean hasWon(char mark) {
        for (int[] line : LINES) {
            if (board[line[0]] == mark && board[line[1]] == mark && board[line[2]] == mark) {
                return true;
            }
        }
        return false;
    }
}
