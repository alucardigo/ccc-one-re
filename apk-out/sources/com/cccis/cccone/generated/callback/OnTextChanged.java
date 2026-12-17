package com.cccis.cccone.generated.callback;

import androidx.databinding.adapters.TextViewBindingAdapter;

/* JADX INFO: loaded from: classes6.dex */
public final class OnTextChanged implements TextViewBindingAdapter.OnTextChanged {
    final Listener mListener;
    final int mSourceId;

    public interface Listener {
        void _internalCallbackOnTextChanged(int i, CharSequence charSequence, int i2, int i3, int i4);
    }

    public OnTextChanged(Listener listener, int i) {
        this.mListener = listener;
        this.mSourceId = i;
    }

    @Override // androidx.databinding.adapters.TextViewBindingAdapter.OnTextChanged
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.mListener._internalCallbackOnTextChanged(this.mSourceId, charSequence, i, i2, i3);
    }
}
