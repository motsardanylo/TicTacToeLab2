package stu.cn.ua.tictactoe;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import stu.cn.ua.tictactoe.model.Game;

/** Служба, що розраховує хід комп’ютера. */
public class GameService extends Service {

    private static final String TAG = "GameService";

    public class LocalBinder extends Binder {
        public GameService getService() {
            return GameService.this;
        }
    }

    private final IBinder binder = new LocalBinder();
    private final Random random = new Random();

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "onCreate");
    }

    @Override
    public IBinder onBind(Intent intent) {
        Log.d(TAG, "onBind");
        return binder;
    }

    @Override
    public boolean onUnbind(Intent intent) {
        Log.d(TAG, "onUnbind");
        return super.onUnbind(intent);
    }

    @Override
    public void onDestroy() {
        Log.d(TAG, "onDestroy");
        super.onDestroy();
    }

    /** Пріоритети: виграти, заблокувати, центр, кут, будь-яка клітинка. */
    public int chooseMove(String state) {
        int move = findWinningMove(state, Game.COMPUTER);
        if (move < 0) move = findWinningMove(state, Game.PLAYER);
        if (move < 0 && state.charAt(4) == Game.EMPTY) move = 4;
        if (move < 0) move = randomFree(state, 0, 2, 6, 8);
        if (move < 0) move = randomFree(state, 1, 3, 5, 7);
        Log.d(TAG, "Board " + state + ", computer move: " + move);
        return move;
    }

    private int findWinningMove(String state, char mark) {
        for (int i = 0; i < state.length(); i++) {
            Game copy = new Game(state);
            if (copy.move(i, mark) && (copy.getStatus() == Game.Status.PLAYER_WON
                    || copy.getStatus() == Game.Status.COMPUTER_WON)) {
                return i;
            }
        }
        return -1;
    }

    private int randomFree(String state, int... cells) {
        List<Integer> free = new ArrayList<>();
        for (int i : cells) {
            if (state.charAt(i) == Game.EMPTY) free.add(i);
        }
        return free.isEmpty() ? -1 : free.get(random.nextInt(free.size()));
    }
}
