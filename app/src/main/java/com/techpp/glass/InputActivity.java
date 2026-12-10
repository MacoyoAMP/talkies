package com.techpp.glass;

import android.app.Activity;
import android.graphics.Color;
import android.media.tv.TvContract;
import android.media.tv.TvView;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.widget.TextView;

/** Plays a TV input inside Talkies when Fire OS blocks its system input-switcher activity. */
public final class InputActivity extends Activity {
    static final String EXTRA_INPUT_ID = "input_id";
    private static final String TAG = "GlassInput";

    private TvView tvView;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        String inputId = getIntent().getStringExtra(EXTRA_INPUT_ID);
        if (inputId == null || inputId.isEmpty()) {
            showFailure("No TV input was specified.");
            return;
        }

        tvView = new TvView(this);
        tvView.setFocusable(true);
        tvView.setFocusableInTouchMode(true);
        tvView.setCallback(new TvView.TvInputCallback() {
            @Override public void onConnectionFailed(String id) {
                fail(id, "Fire OS could not open this TV input.");
            }

            @Override public void onVideoAvailable(String id) {
                Log.i(TAG, "Video available for " + id);
            }

            @Override public void onVideoUnavailable(String id, int reason) {
                Log.i(TAG, "Video unavailable for " + id + ": " + reason);
            }
        });
        setContentView(tvView);
        tvView.requestFocus();
        try {
            tvView.tune(inputId, TvContract.buildChannelUriForPassthroughInput(inputId));
        } catch (RuntimeException e) {
            Log.e(TAG, "Couldn't tune " + inputId, e);
            showFailure("Could not open this TV input.");
        }
    }

    private void fail(String inputId, String message) {
        Log.e(TAG, message + " (" + inputId + ")");
        runOnUiThread(() -> showFailure(message));
    }

    private void showFailure(String message) {
        TextView text = new TrTextView(this);
        text.setText(message + "\n\nPress Back to return to Talkies.");
        text.setTextColor(Color.WHITE);
        text.setTextSize(20);
        text.setGravity(Gravity.CENTER);
        text.setFocusable(true);
        text.setOnClickListener(v -> finish());
        setContentView(text);
    }

    @Override protected void onStop() {
        if (tvView != null) tvView.reset();
        super.onStop();
    }
}
