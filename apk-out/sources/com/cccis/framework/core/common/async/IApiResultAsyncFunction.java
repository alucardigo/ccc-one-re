package com.cccis.framework.core.common.async;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: IApiResultAsyncFunction.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/common/async/IApiResultAsyncFunction;", "TInput", "TOutput", "Lcom/cccis/framework/core/common/async/AsyncFunction;", "onFailure", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IApiResultAsyncFunction<TInput, TOutput> extends AsyncFunction<TInput, TOutput> {
    void onFailure(Throwable error);
}
