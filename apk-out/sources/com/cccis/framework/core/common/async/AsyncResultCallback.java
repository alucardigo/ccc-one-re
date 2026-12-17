package com.cccis.framework.core.common.async;

/* JADX INFO: loaded from: classes7.dex */
public interface AsyncResultCallback<T> {
    void onFailure(Throwable th);

    void onSuccess(T t);
}
