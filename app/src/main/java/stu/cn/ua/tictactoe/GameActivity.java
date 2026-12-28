package stu.cn.ua.tictactoe;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import stu.cn.ua.tictactoe.model.Game;

public class GameActivity extends BaseActivity implements GameOverDialog.Listener {

    public static final String EXTRA_LOGIN = "LOGIN";
    private static final String KEY_BOARD = "BOARD";

    private static final int[] CELL_IDS = {
            R.id.cell0, R.id.cell1, R.id.cell2,
            R.id.cell3, R.id.cell4, R.id.cell5,
            R.id.cell6, R.id.cell7, R.id.cell8
    };

    private Game game;
    private GameService service; // null, поки немає з’єднання

    private final ServiceConnection connection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder binder) {
            service = ((GameService.LocalBinder) binder).getService();
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            service = null;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        game = savedInstanceState != null
                ? new Game(savedInstanceState.getString(KEY_BOARD))
                : new Game();
        TextView player = findViewById(R.id.playerTextView);
        player.setText(getString(R.string.player_name,
                getIntent().getStringExtra(EXTRA_LOGIN)));
        for (int i = 0; i < CELL_IDS.length; i++) {
            int index = i;
            findViewById(CELL_IDS[i]).setOnClickListener(v -> onCellClick(index));
        }
        findViewById(R.id.exitButton).setOnClickListener(v -> onExitGame());
        findViewById(R.id.restartButton).setOnClickListener(v -> onRestartGame());
        updateBoard();
    }

    @Override
    protected void onStart() {
        super.onStart();
        bindService(new Intent(this, GameService.class), connection, BIND_AUTO_CREATE);
    }

    @Override
    protected void onStop() {
        super.onStop();
        unbindService(connection);
        service = null;
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_BOARD, game.getState());
    }

    @Override
    public void onRestartGame() {
        game = new Game();
        updateBoard();
    }

    @Override
    public void onExitGame() {
        finishAndRemoveTask();
    }

    private void onCellClick(int index) {
        if (service == null || !game.move(index, Game.PLAYER)) return;
        if (game.getStatus() == Game.Status.IN_PROGRESS) {
            game.move(service.chooseMove(game.getState()), Game.COMPUTER);
        }
        updateBoard();
        Game.Status status = game.getStatus();
        if (status == Game.Status.IN_PROGRESS) return;
        int message = status == Game.Status.PLAYER_WON ? R.string.you_won
                : status == Game.Status.COMPUTER_WON ? R.string.you_lost
                : R.string.draw;
        GameOverDialog.newInstance(message).show(getSupportFragmentManager(), "OVER");
    }

    private void updateBoard() {
        for (int i = 0; i < CELL_IDS.length; i++) {
            Button cell = findViewById(CELL_IDS[i]);
            char mark = game.getCell(i);
            cell.setText(mark == Game.EMPTY ? "" : String.valueOf(mark));
            cell.setTextColor(ContextCompat.getColor(this,
                    mark == Game.PLAYER ? R.color.mark_player : R.color.mark_computer));
        }
    }
}
