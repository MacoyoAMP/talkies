package com.techpp.glass;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/** A TextView that shows Talkies' English text in the TV's language (see Tr). Spanned text is left alone. */
public class TrTextView extends TextView {
    public TrTextView(Context c) { super(c); }
    public TrTextView(Context c, AttributeSet a) { super(c, a); }
    public TrTextView(Context c, AttributeSet a, int style) { super(c, a, style); }

    @Override public void setText(CharSequence text, BufferType type) {
        if (text instanceof String) text = Tr.t((String) text);
        super.setText(text, type);
    }
}
