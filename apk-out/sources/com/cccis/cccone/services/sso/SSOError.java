package com.cccis.cccone.services.sso;

import com.google.firebase.messaging.Constants;
import com.okta.authfoundation.client.OidcClientResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IOktaService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/services/sso/SSOError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "message", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "getError", "()Ljava/lang/Throwable;", "isInvalidGrant", "", "()Z", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SSOError extends Exception {
    public static final int $stable = 8;
    private final Throwable error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSOError(Throwable th, String message) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
        this.error = th;
    }

    public final Throwable getError() {
        return this.error;
    }

    public final boolean isInvalidGrant() {
        Throwable th = this.error;
        return (th instanceof OidcClientResult.Error.HttpResponseException) && ((OidcClientResult.Error.HttpResponseException) th).getResponseCode() == 400 && Intrinsics.areEqual(((OidcClientResult.Error.HttpResponseException) this.error).getError(), OktaService.OKTA_INVALID_GRANT_ERROR);
    }
}
