package com.airbnb.epoxy;

import com.airbnb.epoxy.EpoxyModel;

/* JADX INFO: loaded from: classes5.dex */
public interface OnModelVisibilityChangedListener<T extends EpoxyModel<V>, V> {
    void onVisibilityChanged(T t, V v, float f, float f2, int i, int i2);
}
