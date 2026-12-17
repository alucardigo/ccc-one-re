package com.okta.authfoundation.client;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: OidcEndpoints.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/okta/authfoundation/client/OidcEndpoints;", "", "issuer", "Lokhttp3/HttpUrl;", "authorizationEndpoint", "tokenEndpoint", "userInfoEndpoint", "jwksUri", "introspectionEndpoint", "revocationEndpoint", "endSessionEndpoint", "deviceAuthorizationEndpoint", "(Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)V", "getAuthorizationEndpoint", "()Lokhttp3/HttpUrl;", "getDeviceAuthorizationEndpoint", "getEndSessionEndpoint", "getIntrospectionEndpoint", "getIssuer", "getJwksUri", "getRevocationEndpoint", "getTokenEndpoint", "getUserInfoEndpoint", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OidcEndpoints {
    private final HttpUrl authorizationEndpoint;
    private final HttpUrl deviceAuthorizationEndpoint;
    private final HttpUrl endSessionEndpoint;
    private final HttpUrl introspectionEndpoint;
    private final HttpUrl issuer;
    private final HttpUrl jwksUri;
    private final HttpUrl revocationEndpoint;
    private final HttpUrl tokenEndpoint;
    private final HttpUrl userInfoEndpoint;

    public OidcEndpoints(HttpUrl issuer, HttpUrl httpUrl, HttpUrl tokenEndpoint, HttpUrl httpUrl2, HttpUrl httpUrl3, HttpUrl httpUrl4, HttpUrl httpUrl5, HttpUrl httpUrl6, HttpUrl httpUrl7) {
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(tokenEndpoint, "tokenEndpoint");
        this.issuer = issuer;
        this.authorizationEndpoint = httpUrl;
        this.tokenEndpoint = tokenEndpoint;
        this.userInfoEndpoint = httpUrl2;
        this.jwksUri = httpUrl3;
        this.introspectionEndpoint = httpUrl4;
        this.revocationEndpoint = httpUrl5;
        this.endSessionEndpoint = httpUrl6;
        this.deviceAuthorizationEndpoint = httpUrl7;
    }

    public final HttpUrl getIssuer() {
        return this.issuer;
    }

    public final HttpUrl getAuthorizationEndpoint() {
        return this.authorizationEndpoint;
    }

    public final HttpUrl getTokenEndpoint() {
        return this.tokenEndpoint;
    }

    public final HttpUrl getUserInfoEndpoint() {
        return this.userInfoEndpoint;
    }

    public final HttpUrl getJwksUri() {
        return this.jwksUri;
    }

    public final HttpUrl getIntrospectionEndpoint() {
        return this.introspectionEndpoint;
    }

    public final HttpUrl getRevocationEndpoint() {
        return this.revocationEndpoint;
    }

    public final HttpUrl getEndSessionEndpoint() {
        return this.endSessionEndpoint;
    }

    public final HttpUrl getDeviceAuthorizationEndpoint() {
        return this.deviceAuthorizationEndpoint;
    }
}
