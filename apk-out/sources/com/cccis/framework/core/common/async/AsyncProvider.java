package com.cccis.framework.core.common.async;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AsyncProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000e\u0010\u0003\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/common/async/AsyncProvider;", "T", "", "getAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelDownload", "", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AsyncProvider<T> {
    void cancelDownload();

    Object getAsync(Continuation<? super T> continuation);
}
