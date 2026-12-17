package com.cccis.cccone.app.okta;

import com.okta.authfoundation.credential.Token;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SerializableToken.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"asSerializableToken", "Lcom/cccis/cccone/app/okta/SerializableToken;", "Lcom/okta/authfoundation/credential/Token;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SerializableTokenKt {
    public static final SerializableToken asSerializableToken(Token token) {
        Intrinsics.checkNotNullParameter(token, "<this>");
        return new SerializableToken(token.getTokenType(), token.getExpiresIn(), token.getAccessToken(), token.getScope(), token.getRefreshToken(), token.getIdToken(), token.getDeviceSecret(), token.getIssuedTokenType());
    }
}
