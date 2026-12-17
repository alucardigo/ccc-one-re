package com.cccis.cccone.generated.callback;

/* JADX INFO: loaded from: classes6.dex */
public final class OnCheckedStateChangedListener implements com.cccis.cccone.views.workFile.photoDetail.views.OnCheckedStateChangedListener {
    final Listener mListener;
    final int mSourceId;

    public interface Listener {
        void _internalCallbackOnCheckedChanged(int i, boolean z);
    }

    public OnCheckedStateChangedListener(Listener listener, int i) {
        this.mListener = listener;
        this.mSourceId = i;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.views.OnCheckedStateChangedListener
    public void onCheckedChanged(boolean z) {
        this.mListener._internalCallbackOnCheckedChanged(this.mSourceId, z);
    }
}
