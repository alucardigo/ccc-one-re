package com.cccis.framework.core.android.async;

import java.util.concurrent.Callable;
import kotlin.Metadata;

/* JADX INFO: compiled from: IdentifiableCallable.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/android/async/IdentifiableCallable;", "V", "Ljava/util/concurrent/Callable;", "identifier", "", "getIdentifier", "()Ljava/lang/String;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IdentifiableCallable<V> extends Callable<V> {
    String getIdentifier();
}
