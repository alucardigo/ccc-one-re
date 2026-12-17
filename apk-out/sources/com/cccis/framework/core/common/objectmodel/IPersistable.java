package com.cccis.framework.core.common.objectmodel;

/* JADX INFO: loaded from: classes7.dex */
public interface IPersistable<T> {
    boolean isDirty();

    void resetDirtyState();

    T save();
}
