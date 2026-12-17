package com.cccis.cccone.xrfmobile.services.environment;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: EnvironmentSetting.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006*"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/environment/OktaConfig;", "", "signinRedirectUri", "", "signoutRedirectUri", "clientId", "issuer", "scopes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSigninRedirectUri", "()Ljava/lang/String;", "getSignoutRedirectUri", "getClientId", "getIssuer", "getScopes", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$services", "$serializer", "Companion", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class OktaConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String clientId;
    private final String issuer;
    private final String scopes;
    private final String signinRedirectUri;
    private final String signoutRedirectUri;

    public static /* synthetic */ OktaConfig copy$default(OktaConfig oktaConfig, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oktaConfig.signinRedirectUri;
        }
        if ((i & 2) != 0) {
            str2 = oktaConfig.signoutRedirectUri;
        }
        if ((i & 4) != 0) {
            str3 = oktaConfig.clientId;
        }
        if ((i & 8) != 0) {
            str4 = oktaConfig.issuer;
        }
        if ((i & 16) != 0) {
            str5 = oktaConfig.scopes;
        }
        String str6 = str5;
        String str7 = str3;
        return oktaConfig.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSigninRedirectUri() {
        return this.signinRedirectUri;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSignoutRedirectUri() {
        return this.signoutRedirectUri;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getScopes() {
        return this.scopes;
    }

    public final OktaConfig copy(String signinRedirectUri, String signoutRedirectUri, String clientId, String issuer, String scopes) {
        Intrinsics.checkNotNullParameter(signinRedirectUri, "signinRedirectUri");
        Intrinsics.checkNotNullParameter(signoutRedirectUri, "signoutRedirectUri");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        return new OktaConfig(signinRedirectUri, signoutRedirectUri, clientId, issuer, scopes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OktaConfig)) {
            return false;
        }
        OktaConfig oktaConfig = (OktaConfig) other;
        return Intrinsics.areEqual(this.signinRedirectUri, oktaConfig.signinRedirectUri) && Intrinsics.areEqual(this.signoutRedirectUri, oktaConfig.signoutRedirectUri) && Intrinsics.areEqual(this.clientId, oktaConfig.clientId) && Intrinsics.areEqual(this.issuer, oktaConfig.issuer) && Intrinsics.areEqual(this.scopes, oktaConfig.scopes);
    }

    public int hashCode() {
        return (((((((this.signinRedirectUri.hashCode() * 31) + this.signoutRedirectUri.hashCode()) * 31) + this.clientId.hashCode()) * 31) + this.issuer.hashCode()) * 31) + this.scopes.hashCode();
    }

    public String toString() {
        return "OktaConfig(signinRedirectUri=" + this.signinRedirectUri + ", signoutRedirectUri=" + this.signoutRedirectUri + ", clientId=" + this.clientId + ", issuer=" + this.issuer + ", scopes=" + this.scopes + ")";
    }

    /* JADX INFO: compiled from: EnvironmentSetting.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/environment/OktaConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/services/environment/OktaConfig;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<OktaConfig> serializer() {
            return OktaConfig$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ OktaConfig(int i, String str, String str2, String str3, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, OktaConfig$$serializer.INSTANCE.getDescriptor());
        }
        this.signinRedirectUri = str;
        this.signoutRedirectUri = str2;
        this.clientId = str3;
        this.issuer = str4;
        this.scopes = str5;
    }

    public OktaConfig(String signinRedirectUri, String signoutRedirectUri, String clientId, String issuer, String scopes) {
        Intrinsics.checkNotNullParameter(signinRedirectUri, "signinRedirectUri");
        Intrinsics.checkNotNullParameter(signoutRedirectUri, "signoutRedirectUri");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        this.signinRedirectUri = signinRedirectUri;
        this.signoutRedirectUri = signoutRedirectUri;
        this.clientId = clientId;
        this.issuer = issuer;
        this.scopes = scopes;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$services(OktaConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.signinRedirectUri);
        output.encodeStringElement(serialDesc, 1, self.signoutRedirectUri);
        output.encodeStringElement(serialDesc, 2, self.clientId);
        output.encodeStringElement(serialDesc, 3, self.issuer);
        output.encodeStringElement(serialDesc, 4, self.scopes);
    }

    public final String getSigninRedirectUri() {
        return this.signinRedirectUri;
    }

    public final String getSignoutRedirectUri() {
        return this.signoutRedirectUri;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getIssuer() {
        return this.issuer;
    }

    public final String getScopes() {
        return this.scopes;
    }
}
