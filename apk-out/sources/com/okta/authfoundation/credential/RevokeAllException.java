package com.okta.authfoundation.credential;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RevokeAllException.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\b\u0000\u0012\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0004¢\u0006\u0002\u0010\u0006R!\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/okta/authfoundation/credential/RevokeAllException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "failures", "", "Lcom/okta/authfoundation/credential/RevokeTokenType;", "(Ljava/util/Map;)V", "getFailures", "()Ljava/util/Map;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RevokeAllException extends Exception {
    private final Map<RevokeTokenType, Exception> failures;

    public final Map<RevokeTokenType, Exception> getFailures() {
        return this.failures;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RevokeAllException(Map<RevokeTokenType, ? extends Exception> failures) {
        super("Failed to revoke all tokens.");
        Intrinsics.checkNotNullParameter(failures, "failures");
        this.failures = failures;
    }
}
