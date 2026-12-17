package com.okta.authfoundation.credential.events;

import com.okta.authfoundation.credential.Credential;
import com.okta.authfoundation.credential.Token;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CredentialStoredEvent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/okta/authfoundation/credential/events/CredentialStoredEvent;", "", "credential", "Lcom/okta/authfoundation/credential/Credential;", "token", "Lcom/okta/authfoundation/credential/Token;", "tags", "", "", "(Lcom/okta/authfoundation/credential/Credential;Lcom/okta/authfoundation/credential/Token;Ljava/util/Map;)V", "getCredential", "()Lcom/okta/authfoundation/credential/Credential;", "getTags", "()Ljava/util/Map;", "getToken", "()Lcom/okta/authfoundation/credential/Token;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CredentialStoredEvent {
    private final Credential credential;
    private final Map<String, String> tags;
    private final Token token;

    public CredentialStoredEvent(Credential credential, Token token, Map<String, String> tags) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.credential = credential;
        this.token = token;
        this.tags = tags;
    }

    public final Credential getCredential() {
        return this.credential;
    }

    public final Token getToken() {
        return this.token;
    }

    public final Map<String, String> getTags() {
        return this.tags;
    }
}
