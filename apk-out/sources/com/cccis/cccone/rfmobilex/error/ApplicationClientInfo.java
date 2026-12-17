package com.cccis.cccone.rfmobilex.error;

import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo$$serializer;
import com.google.firebase.messaging.Constants;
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

/* JADX INFO: compiled from: ApplicationClientInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ%\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0001¢\u0006\u0002\b\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/error/ApplicationClientInfo;", "", "clientInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "permissionSet", "Lcom/cccis/cccone/rfmobilex/error/ApplicationPermissionSet;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;Lcom/cccis/cccone/rfmobilex/error/ApplicationPermissionSet;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;Lcom/cccis/cccone/rfmobilex/error/ApplicationPermissionSet;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getClientInfo", "()Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "getPermissionSet", "()Lcom/cccis/cccone/rfmobilex/error/ApplicationPermissionSet;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$error", "$serializer", "Companion", Constants.IPC_BUNDLE_KEY_SEND_ERROR}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final class ApplicationClientInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ClientInfo clientInfo;
    private final ApplicationPermissionSet permissionSet;

    /* JADX INFO: compiled from: ApplicationClientInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/error/ApplicationClientInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/error/ApplicationClientInfo;", Constants.IPC_BUNDLE_KEY_SEND_ERROR}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ApplicationClientInfo> serializer() {
            return ApplicationClientInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ApplicationClientInfo(int i, ClientInfo clientInfo, ApplicationPermissionSet applicationPermissionSet, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, ApplicationClientInfo$$serializer.INSTANCE.getDescriptor());
        }
        this.clientInfo = clientInfo;
        this.permissionSet = applicationPermissionSet;
    }

    public ApplicationClientInfo(ClientInfo clientInfo, ApplicationPermissionSet permissionSet) {
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(permissionSet, "permissionSet");
        this.clientInfo = clientInfo;
        this.permissionSet = permissionSet;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$error(ApplicationClientInfo self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, ClientInfo$$serializer.INSTANCE, self.clientInfo);
        output.encodeSerializableElement(serialDesc, 1, ApplicationPermissionSet$$serializer.INSTANCE, self.permissionSet);
    }

    public final ClientInfo getClientInfo() {
        return this.clientInfo;
    }

    public final ApplicationPermissionSet getPermissionSet() {
        return this.permissionSet;
    }
}
