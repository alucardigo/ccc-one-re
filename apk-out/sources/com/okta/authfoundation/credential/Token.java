package com.okta.authfoundation.credential;

import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Token.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\r\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J!\u0010\u001a\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0002\b\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001f\u001a\u00020\u0005H\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006 "}, d2 = {"Lcom/okta/authfoundation/credential/Token;", "", "tokenType", "", "expiresIn", "", "accessToken", "scope", "refreshToken", "idToken", "deviceSecret", "issuedTokenType", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getDeviceSecret", "getExpiresIn", "()I", "getIdToken", "getIssuedTokenType", "getRefreshToken", "getScope", "getTokenType", "asSerializableToken", "Lcom/okta/authfoundation/credential/SerializableToken;", "asSerializableToken$auth_foundation_release", "copy", "copy$auth_foundation_release", "equals", "", "other", "hashCode", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Token {
    private final String accessToken;
    private final String deviceSecret;
    private final int expiresIn;
    private final String idToken;
    private final String issuedTokenType;
    private final String refreshToken;
    private final String scope;
    private final String tokenType;

    public Token(String tokenType, int i, String accessToken, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        this.tokenType = tokenType;
        this.expiresIn = i;
        this.accessToken = accessToken;
        this.scope = str;
        this.refreshToken = str2;
        this.idToken = str3;
        this.deviceSecret = str4;
        this.issuedTokenType = str5;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public final int getExpiresIn() {
        return this.expiresIn;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getIdToken() {
        return this.idToken;
    }

    public final String getDeviceSecret() {
        return this.deviceSecret;
    }

    public final String getIssuedTokenType() {
        return this.issuedTokenType;
    }

    public final SerializableToken asSerializableToken$auth_foundation_release() {
        return new SerializableToken(this.tokenType, this.expiresIn, this.accessToken, this.scope, this.refreshToken, this.idToken, this.deviceSecret, this.issuedTokenType);
    }

    public final Token copy$auth_foundation_release(String refreshToken, String deviceSecret) {
        return new Token(this.tokenType, this.expiresIn, this.accessToken, this.scope, refreshToken, this.idToken, deviceSecret, this.issuedTokenType);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof Token)) {
            return false;
        }
        Token token = (Token) other;
        return Intrinsics.areEqual(token.tokenType, this.tokenType) && token.expiresIn == this.expiresIn && Intrinsics.areEqual(token.accessToken, this.accessToken) && Intrinsics.areEqual(token.scope, this.scope) && Intrinsics.areEqual(token.refreshToken, this.refreshToken) && Intrinsics.areEqual(token.idToken, this.idToken) && Intrinsics.areEqual(token.deviceSecret, this.deviceSecret) && Intrinsics.areEqual(token.issuedTokenType, this.issuedTokenType);
    }

    public int hashCode() {
        return Objects.hash(this.tokenType, Integer.valueOf(this.expiresIn), this.accessToken, this.scope, this.refreshToken, this.idToken, this.deviceSecret, this.issuedTokenType);
    }
}
