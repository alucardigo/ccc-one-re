package com.okta.authfoundation.client.events;

import com.okta.authfoundation.credential.Credential;
import com.okta.authfoundation.credential.Token;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TokenCreatedEvent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/okta/authfoundation/client/events/TokenCreatedEvent;", "", "token", "Lcom/okta/authfoundation/credential/Token;", "credential", "Lcom/okta/authfoundation/credential/Credential;", "(Lcom/okta/authfoundation/credential/Token;Lcom/okta/authfoundation/credential/Credential;)V", "getCredential", "()Lcom/okta/authfoundation/credential/Credential;", "getToken", "()Lcom/okta/authfoundation/credential/Token;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TokenCreatedEvent {
    private final Credential credential;
    private final Token token;

    public TokenCreatedEvent(Token token, Credential credential) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.token = token;
        this.credential = credential;
    }

    public final Token getToken() {
        return this.token;
    }

    public final Credential getCredential() {
        return this.credential;
    }
}
