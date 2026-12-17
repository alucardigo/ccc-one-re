package com.okta.authfoundation.client.events;

import kotlin.Metadata;

/* JADX INFO: compiled from: ValidateIdTokenEvent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/okta/authfoundation/client/events/ValidateIdTokenEvent;", "", "issuedAtGracePeriodInSeconds", "", "(I)V", "getIssuedAtGracePeriodInSeconds", "()I", "setIssuedAtGracePeriodInSeconds", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ValidateIdTokenEvent {
    private int issuedAtGracePeriodInSeconds;

    public ValidateIdTokenEvent(int i) {
        this.issuedAtGracePeriodInSeconds = i;
    }

    public final int getIssuedAtGracePeriodInSeconds() {
        return this.issuedAtGracePeriodInSeconds;
    }

    public final void setIssuedAtGracePeriodInSeconds(int i) {
        this.issuedAtGracePeriodInSeconds = i;
    }
}
