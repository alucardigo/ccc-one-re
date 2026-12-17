package com.okta.authfoundation.credential.events;

import com.okta.authfoundation.credential.Credential;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CredentialStoredAfterRemovedEvent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/okta/authfoundation/credential/events/CredentialStoredAfterRemovedEvent;", "", "credential", "Lcom/okta/authfoundation/credential/Credential;", "(Lcom/okta/authfoundation/credential/Credential;)V", "getCredential", "()Lcom/okta/authfoundation/credential/Credential;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CredentialStoredAfterRemovedEvent {
    private final Credential credential;

    public CredentialStoredAfterRemovedEvent(Credential credential) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        this.credential = credential;
    }

    public final Credential getCredential() {
        return this.credential;
    }
}
