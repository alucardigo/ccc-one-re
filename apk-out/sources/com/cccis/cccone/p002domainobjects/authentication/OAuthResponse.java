package com.cccis.cccone.p002domainobjects.authentication;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OAuthResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/cccis/cccone/domainobjects/authentication/OAuthResponse;", "", "token_type", "", "access_token", "scope", "expires_in", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getToken_type", "()Ljava/lang/String;", "setToken_type", "(Ljava/lang/String;)V", "getAccess_token", "setAccess_token", "getScope", "setScope", "getExpires_in", "()I", "setExpires_in", "(I)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OAuthResponse {
    private String access_token;
    private int expires_in;
    private String scope;
    private String token_type;

    public static /* synthetic */ OAuthResponse copy$default(OAuthResponse oAuthResponse, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = oAuthResponse.token_type;
        }
        if ((i2 & 2) != 0) {
            str2 = oAuthResponse.access_token;
        }
        if ((i2 & 4) != 0) {
            str3 = oAuthResponse.scope;
        }
        if ((i2 & 8) != 0) {
            i = oAuthResponse.expires_in;
        }
        return oAuthResponse.copy(str, str2, str3, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToken_type() {
        return this.token_type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccess_token() {
        return this.access_token;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getExpires_in() {
        return this.expires_in;
    }

    public final OAuthResponse copy(String token_type, String access_token, String scope, int expires_in) {
        Intrinsics.checkNotNullParameter(token_type, "token_type");
        Intrinsics.checkNotNullParameter(access_token, "access_token");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new OAuthResponse(token_type, access_token, scope, expires_in);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OAuthResponse)) {
            return false;
        }
        OAuthResponse oAuthResponse = (OAuthResponse) other;
        return Intrinsics.areEqual(this.token_type, oAuthResponse.token_type) && Intrinsics.areEqual(this.access_token, oAuthResponse.access_token) && Intrinsics.areEqual(this.scope, oAuthResponse.scope) && this.expires_in == oAuthResponse.expires_in;
    }

    public int hashCode() {
        return (((((this.token_type.hashCode() * 31) + this.access_token.hashCode()) * 31) + this.scope.hashCode()) * 31) + Integer.hashCode(this.expires_in);
    }

    public String toString() {
        return "OAuthResponse(token_type=" + this.token_type + ", access_token=" + this.access_token + ", scope=" + this.scope + ", expires_in=" + this.expires_in + ")";
    }

    public OAuthResponse(String token_type, String access_token, String scope, int i) {
        Intrinsics.checkNotNullParameter(token_type, "token_type");
        Intrinsics.checkNotNullParameter(access_token, "access_token");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.token_type = token_type;
        this.access_token = access_token;
        this.scope = scope;
        this.expires_in = i;
    }

    public final String getToken_type() {
        return this.token_type;
    }

    public final void setToken_type(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.token_type = str;
    }

    public final String getAccess_token() {
        return this.access_token;
    }

    public final void setAccess_token(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.access_token = str;
    }

    public final String getScope() {
        return this.scope;
    }

    public final void setScope(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scope = str;
    }

    public final int getExpires_in() {
        return this.expires_in;
    }

    public final void setExpires_in(int i) {
        this.expires_in = i;
    }
}
