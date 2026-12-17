package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes5.dex */
public abstract class EpoxyHolder {
    protected abstract void bindView(View view);

    public EpoxyHolder(ViewParent viewParent) {
        this();
    }

    public EpoxyHolder() {
    }
}
