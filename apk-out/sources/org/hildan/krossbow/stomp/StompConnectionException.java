package org.hildan.krossbow.stomp;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.hildan.krossbow.stomp.headers.HeaderNames;

/* JADX INFO: compiled from: StompClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lorg/hildan/krossbow/stomp/StompConnectionException;", "Lorg/hildan/krossbow/stomp/ConnectionException;", HeaderNames.HOST, "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getHost", "()Ljava/lang/String;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StompConnectionException extends ConnectionException {
    private final String host;

    public /* synthetic */ StompConnectionException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th);
    }

    public final String getHost() {
        return this.host;
    }

    public StompConnectionException(String str, Throwable th) {
        super(str == null ? AbstractJsonLexerKt.NULL : str, "Failed to connect at STOMP protocol level to host '" + str + "'", th);
        this.host = str;
    }
}
