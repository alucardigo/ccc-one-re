package com.okta.authfoundation.credential.events;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TokenStorageAccessErrorEvent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/okta/authfoundation/credential/events/TokenStorageAccessErrorEvent;", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "shouldClearStorageAndTryAgain", "", "(Ljava/lang/Exception;Z)V", "getException", "()Ljava/lang/Exception;", "getShouldClearStorageAndTryAgain", "()Z", "setShouldClearStorageAndTryAgain", "(Z)V", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TokenStorageAccessErrorEvent {
    private final Exception exception;
    private boolean shouldClearStorageAndTryAgain;

    public TokenStorageAccessErrorEvent(Exception exception, boolean z) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.exception = exception;
        this.shouldClearStorageAndTryAgain = z;
    }

    public final Exception getException() {
        return this.exception;
    }

    public final boolean getShouldClearStorageAndTryAgain() {
        return this.shouldClearStorageAndTryAgain;
    }

    public final void setShouldClearStorageAndTryAgain(boolean z) {
        this.shouldClearStorageAndTryAgain = z;
    }
}
