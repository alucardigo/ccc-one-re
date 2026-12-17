package com.cccis.cccone.events;

import com.okta.authfoundation.credential.Token;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SSOTokenRefreshed.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/events/SSOTokenRefreshed;", "", "token", "Lcom/okta/authfoundation/credential/Token;", "<init>", "(Lcom/okta/authfoundation/credential/Token;)V", "getToken", "()Lcom/okta/authfoundation/credential/Token;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SSOTokenRefreshed {
    public static final int $stable = 8;
    private final Token token;

    public SSOTokenRefreshed(Token token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.token = token;
    }

    public final Token getToken() {
        return this.token;
    }
}
