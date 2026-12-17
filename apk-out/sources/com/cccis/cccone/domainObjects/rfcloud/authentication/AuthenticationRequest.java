package com.cccis.cccone.domainObjects.rfcloud.authentication;

import androidx.autofill.HintConstants;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo$$serializer;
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

/* JADX INFO: compiled from: AuthenticationRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\fHÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006,"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/authentication/AuthenticationRequest;", "", HintConstants.AUTOFILL_HINT_USERNAME, "", HintConstants.AUTOFILL_HINT_PASSWORD, "clientInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "installationID", "notificationToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getUsername", "()Ljava/lang/String;", "getPassword", "getClientInfo", "()Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "getInstallationID", "getNotificationToken", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class AuthenticationRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ClientInfo clientInfo;
    private final String installationID;
    private final String notificationToken;
    private final String password;
    private final String username;

    public static /* synthetic */ AuthenticationRequest copy$default(AuthenticationRequest authenticationRequest, String str, String str2, ClientInfo clientInfo, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = authenticationRequest.username;
        }
        if ((i & 2) != 0) {
            str2 = authenticationRequest.password;
        }
        if ((i & 4) != 0) {
            clientInfo = authenticationRequest.clientInfo;
        }
        if ((i & 8) != 0) {
            str3 = authenticationRequest.installationID;
        }
        if ((i & 16) != 0) {
            str4 = authenticationRequest.notificationToken;
        }
        String str5 = str4;
        ClientInfo clientInfo2 = clientInfo;
        return authenticationRequest.copy(str, str2, clientInfo2, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ClientInfo getClientInfo() {
        return this.clientInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInstallationID() {
        return this.installationID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNotificationToken() {
        return this.notificationToken;
    }

    public final AuthenticationRequest copy(String username, String password, ClientInfo clientInfo, String installationID, String notificationToken) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(installationID, "installationID");
        Intrinsics.checkNotNullParameter(notificationToken, "notificationToken");
        return new AuthenticationRequest(username, password, clientInfo, installationID, notificationToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthenticationRequest)) {
            return false;
        }
        AuthenticationRequest authenticationRequest = (AuthenticationRequest) other;
        return Intrinsics.areEqual(this.username, authenticationRequest.username) && Intrinsics.areEqual(this.password, authenticationRequest.password) && Intrinsics.areEqual(this.clientInfo, authenticationRequest.clientInfo) && Intrinsics.areEqual(this.installationID, authenticationRequest.installationID) && Intrinsics.areEqual(this.notificationToken, authenticationRequest.notificationToken);
    }

    public int hashCode() {
        return (((((((this.username.hashCode() * 31) + this.password.hashCode()) * 31) + this.clientInfo.hashCode()) * 31) + this.installationID.hashCode()) * 31) + this.notificationToken.hashCode();
    }

    public String toString() {
        return "AuthenticationRequest(username=" + this.username + ", password=" + this.password + ", clientInfo=" + this.clientInfo + ", installationID=" + this.installationID + ", notificationToken=" + this.notificationToken + ")";
    }

    /* JADX INFO: compiled from: AuthenticationRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/authentication/AuthenticationRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/authentication/AuthenticationRequest;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<AuthenticationRequest> serializer() {
            return AuthenticationRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AuthenticationRequest(int i, String str, String str2, ClientInfo clientInfo, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, AuthenticationRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.username = str;
        this.password = str2;
        this.clientInfo = clientInfo;
        this.installationID = str3;
        this.notificationToken = str4;
    }

    public AuthenticationRequest(String username, String password, ClientInfo clientInfo, String installationID, String notificationToken) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(installationID, "installationID");
        Intrinsics.checkNotNullParameter(notificationToken, "notificationToken");
        this.username = username;
        this.password = password;
        this.clientInfo = clientInfo;
        this.installationID = installationID;
        this.notificationToken = notificationToken;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(AuthenticationRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.username);
        output.encodeStringElement(serialDesc, 1, self.password);
        output.encodeSerializableElement(serialDesc, 2, ClientInfo$$serializer.INSTANCE, self.clientInfo);
        output.encodeStringElement(serialDesc, 3, self.installationID);
        output.encodeStringElement(serialDesc, 4, self.notificationToken);
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getPassword() {
        return this.password;
    }

    public final ClientInfo getClientInfo() {
        return this.clientInfo;
    }

    public final String getInstallationID() {
        return this.installationID;
    }

    public final String getNotificationToken() {
        return this.notificationToken;
    }
}
