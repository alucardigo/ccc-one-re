package com.okta.authfoundation.client;

import com.cccis.cccone.constants.EventNames;
import com.okta.authfoundation.jwt.Jwt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceSecretValidator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\u000bJ)\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/okta/authfoundation/client/DeviceSecretValidator;", "", "validate", "", "oidcClient", "Lcom/okta/authfoundation/client/OidcClient;", "deviceSecret", "", "idToken", "Lcom/okta/authfoundation/jwt/Jwt;", "(Lcom/okta/authfoundation/client/OidcClient;Ljava/lang/String;Lcom/okta/authfoundation/jwt/Jwt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", EventNames.Categories.EVENT_CATEGORY_NAME_ERROR, "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface DeviceSecretValidator {
    Object validate(OidcClient oidcClient, String str, Jwt jwt, Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: DeviceSecretValidator.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/okta/authfoundation/client/DeviceSecretValidator$Error;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "message", "", "(Ljava/lang/String;)V", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Error extends IllegalStateException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }
}
