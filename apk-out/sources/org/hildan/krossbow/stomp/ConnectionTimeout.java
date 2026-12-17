package org.hildan.krossbow.stomp;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StompClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lorg/hildan/krossbow/stomp/ConnectionTimeout;", "Lorg/hildan/krossbow/stomp/ConnectionException;", ImagesContract.URL, "", "timeoutMillis", "", "<init>", "(Ljava/lang/String;J)V", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConnectionTimeout extends ConnectionException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectionTimeout(String url, long j) {
        super(url, "Timed out waiting for " + j + "ms when connecting to " + url, null, 4, null);
        Intrinsics.checkNotNullParameter(url, "url");
    }
}
