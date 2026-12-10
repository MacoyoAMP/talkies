package com.techpp.glass;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/** AlertDialog.Builder whose title, message and buttons are shown in the TV's language (see Tr). */
final class TrDialogBuilder extends AlertDialog.Builder {
    TrDialogBuilder(Context c) { super(c); }
    TrDialogBuilder(Context c, int theme) { super(c, theme); }

    @Override public AlertDialog.Builder setTitle(CharSequence t) { return super.setTitle(Tr.t(t)); }
    @Override public AlertDialog.Builder setMessage(CharSequence m) { return super.setMessage(Tr.t(m)); }
    @Override public AlertDialog.Builder setPositiveButton(CharSequence t, DialogInterface.OnClickListener l) {
        return super.setPositiveButton(Tr.t(t), l);
    }
    @Override public AlertDialog.Builder setNegativeButton(CharSequence t, DialogInterface.OnClickListener l) {
        return super.setNegativeButton(Tr.t(t), l);
    }
}
