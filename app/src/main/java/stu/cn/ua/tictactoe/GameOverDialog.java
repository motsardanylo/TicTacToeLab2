package stu.cn.ua.tictactoe;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;


public class GameOverDialog extends DialogFragment {

    /** Зворотний виклик у активність гри. */
    public interface Listener {
        void onRestartGame();
        void onExitGame();
    }

    private static final String ARG_MESSAGE = "MESSAGE";

    public static GameOverDialog newInstance(int messageId) {
        Bundle args = new Bundle();
        args.putInt(ARG_MESSAGE, messageId);
        GameOverDialog dialog = new GameOverDialog();
        dialog.setArguments(args);
        return dialog;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        setCancelable(false);
        Listener listener = (Listener) requireActivity();
        return new AlertDialog.Builder(requireContext())
                .setTitle(R.string.game_over)
                .setMessage(requireArguments().getInt(ARG_MESSAGE))
                .setPositiveButton(R.string.ok, (d, which) -> listener.onExitGame())
                .setNegativeButton(R.string.again, (d, which) -> listener.onRestartGame())
                .create();
    }
}
