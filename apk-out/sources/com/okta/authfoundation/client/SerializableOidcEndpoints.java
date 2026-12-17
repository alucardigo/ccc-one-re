package com.okta.authfoundation.client;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: OidcEndpoints.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 02\u00020\u0001:\u0002/0B\u0085\u0001\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010Bi\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0011J\u0006\u0010&\u001a\u00020'J!\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.HÇ\u0001R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001e\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u0015R\u001c\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0015R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\u0015¨\u00061"}, d2 = {"Lcom/okta/authfoundation/client/SerializableOidcEndpoints;", "", "seen1", "", "issuer", "Lokhttp3/HttpUrl;", "authorizationEndpoint", "tokenEndpoint", "userInfoEndpoint", "jwksUri", "introspectionEndpoint", "revocationEndpoint", "endSessionEndpoint", "deviceAuthorizationEndpoint", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)V", "getAuthorizationEndpoint$annotations", "()V", "getAuthorizationEndpoint", "()Lokhttp3/HttpUrl;", "getDeviceAuthorizationEndpoint$annotations", "getDeviceAuthorizationEndpoint", "getEndSessionEndpoint$annotations", "getEndSessionEndpoint", "getIntrospectionEndpoint$annotations", "getIntrospectionEndpoint", "getIssuer$annotations", "getIssuer", "getJwksUri$annotations", "getJwksUri", "getRevocationEndpoint$annotations", "getRevocationEndpoint", "getTokenEndpoint$annotations", "getTokenEndpoint", "getUserInfoEndpoint$annotations", "getUserInfoEndpoint", "asOidcEndpoints", "Lcom/okta/authfoundation/client/OidcEndpoints;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "$serializer", "Companion", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Serializable
public final class SerializableOidcEndpoints {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final HttpUrl authorizationEndpoint;
    private final HttpUrl deviceAuthorizationEndpoint;
    private final HttpUrl endSessionEndpoint;
    private final HttpUrl introspectionEndpoint;
    private final HttpUrl issuer;
    private final HttpUrl jwksUri;
    private final HttpUrl revocationEndpoint;
    private final HttpUrl tokenEndpoint;
    private final HttpUrl userInfoEndpoint;

    @SerialName("authorization_endpoint")
    public static /* synthetic */ void getAuthorizationEndpoint$annotations() {
    }

    @SerialName("device_authorization_endpoint")
    public static /* synthetic */ void getDeviceAuthorizationEndpoint$annotations() {
    }

    @SerialName("end_session_endpoint")
    public static /* synthetic */ void getEndSessionEndpoint$annotations() {
    }

    @SerialName("introspection_endpoint")
    public static /* synthetic */ void getIntrospectionEndpoint$annotations() {
    }

    @SerialName("issuer")
    public static /* synthetic */ void getIssuer$annotations() {
    }

    @SerialName("jwks_uri")
    public static /* synthetic */ void getJwksUri$annotations() {
    }

    @SerialName("revocation_endpoint")
    public static /* synthetic */ void getRevocationEndpoint$annotations() {
    }

    @SerialName("token_endpoint")
    public static /* synthetic */ void getTokenEndpoint$annotations() {
    }

    @SerialName("userinfo_endpoint")
    public static /* synthetic */ void getUserInfoEndpoint$annotations() {
    }

    /* JADX INFO: compiled from: OidcEndpoints.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, d2 = {"Lcom/okta/authfoundation/client/SerializableOidcEndpoints$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/okta/authfoundation/client/SerializableOidcEndpoints;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SerializableOidcEndpoints> serializer() {
            return SerializableOidcEndpoints$$serializer.INSTANCE;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ SerializableOidcEndpoints(int i, @SerialName("issuer") HttpUrl httpUrl, @SerialName("authorization_endpoint") HttpUrl httpUrl2, @SerialName("token_endpoint") HttpUrl httpUrl3, @SerialName("userinfo_endpoint") HttpUrl httpUrl4, @SerialName("jwks_uri") HttpUrl httpUrl5, @SerialName("introspection_endpoint") HttpUrl httpUrl6, @SerialName("revocation_endpoint") HttpUrl httpUrl7, @SerialName("end_session_endpoint") HttpUrl httpUrl8, @SerialName("device_authorization_endpoint") HttpUrl httpUrl9, SerializationConstructorMarker serializationConstructorMarker) {
        if (5 != (i & 5)) {
            PluginExceptionsKt.throwMissingFieldException(i, 5, SerializableOidcEndpoints$$serializer.INSTANCE.getDescriptor());
        }
        this.issuer = httpUrl;
        if ((i & 2) == 0) {
            this.authorizationEndpoint = null;
        } else {
            this.authorizationEndpoint = httpUrl2;
        }
        this.tokenEndpoint = httpUrl3;
        if ((i & 8) == 0) {
            this.userInfoEndpoint = null;
        } else {
            this.userInfoEndpoint = httpUrl4;
        }
        if ((i & 16) == 0) {
            this.jwksUri = null;
        } else {
            this.jwksUri = httpUrl5;
        }
        if ((i & 32) == 0) {
            this.introspectionEndpoint = null;
        } else {
            this.introspectionEndpoint = httpUrl6;
        }
        if ((i & 64) == 0) {
            this.revocationEndpoint = null;
        } else {
            this.revocationEndpoint = httpUrl7;
        }
        if ((i & 128) == 0) {
            this.endSessionEndpoint = null;
        } else {
            this.endSessionEndpoint = httpUrl8;
        }
        if ((i & 256) == 0) {
            this.deviceAuthorizationEndpoint = null;
        } else {
            this.deviceAuthorizationEndpoint = httpUrl9;
        }
    }

    public SerializableOidcEndpoints(HttpUrl issuer, HttpUrl httpUrl, HttpUrl tokenEndpoint, HttpUrl httpUrl2, HttpUrl httpUrl3, HttpUrl httpUrl4, HttpUrl httpUrl5, HttpUrl httpUrl6, HttpUrl httpUrl7) {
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

    @JvmStatic
    public static final void write$Self(SerializableOidcEndpoints self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(serialDesc, "serialDesc");
        output.encodeSerializableElement(serialDesc, 0, HttpUrlSerializer.INSTANCE, self.issuer);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.authorizationEndpoint != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, HttpUrlSerializer.INSTANCE, self.authorizationEndpoint);
        }
        output.encodeSerializableElement(serialDesc, 2, HttpUrlSerializer.INSTANCE, self.tokenEndpoint);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.userInfoEndpoint != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, HttpUrlSerializer.INSTANCE, self.userInfoEndpoint);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.jwksUri != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, HttpUrlSerializer.INSTANCE, self.jwksUri);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.introspectionEndpoint != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, HttpUrlSerializer.INSTANCE, self.introspectionEndpoint);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.revocationEndpoint != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, HttpUrlSerializer.INSTANCE, self.revocationEndpoint);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.endSessionEndpoint != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, HttpUrlSerializer.INSTANCE, self.endSessionEndpoint);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.deviceAuthorizationEndpoint == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, HttpUrlSerializer.INSTANCE, self.deviceAuthorizationEndpoint);
    }

    public /* synthetic */ SerializableOidcEndpoints(HttpUrl httpUrl, HttpUrl httpUrl2, HttpUrl httpUrl3, HttpUrl httpUrl4, HttpUrl httpUrl5, HttpUrl httpUrl6, HttpUrl httpUrl7, HttpUrl httpUrl8, HttpUrl httpUrl9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(httpUrl, (i & 2) != 0 ? null : httpUrl2, httpUrl3, (i & 8) != 0 ? null : httpUrl4, (i & 16) != 0 ? null : httpUrl5, (i & 32) != 0 ? null : httpUrl6, (i & 64) != 0 ? null : httpUrl7, (i & 128) != 0 ? null : httpUrl8, (i & 256) != 0 ? null : httpUrl9);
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

    public final OidcEndpoints asOidcEndpoints() {
        return new OidcEndpoints(this.issuer, this.authorizationEndpoint, this.tokenEndpoint, this.userInfoEndpoint, this.jwksUri, this.introspectionEndpoint, this.revocationEndpoint, this.endSessionEndpoint, this.deviceAuthorizationEndpoint);
    }
}
