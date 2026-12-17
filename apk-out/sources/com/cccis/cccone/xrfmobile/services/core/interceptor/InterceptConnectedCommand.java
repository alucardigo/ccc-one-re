package com.cccis.cccone.xrfmobile.services.core.interceptor;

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

/* JADX INFO: compiled from: InterceptorCommands.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0014¨\u0006*"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptConnectedCommand;", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/IInterceptorCommand;", "ipAddress", "", "platform", "deviceName", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIpAddress", "()Ljava/lang/String;", "getPlatform", "getDeviceName", "getName", "setName", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$services", "$serializer", "Companion", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InterceptConnectedCommand implements IInterceptorCommand {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String deviceName;
    private final String ipAddress;
    private String name;
    private final String platform;

    public static /* synthetic */ InterceptConnectedCommand copy$default(InterceptConnectedCommand interceptConnectedCommand, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = interceptConnectedCommand.ipAddress;
        }
        if ((i & 2) != 0) {
            str2 = interceptConnectedCommand.platform;
        }
        if ((i & 4) != 0) {
            str3 = interceptConnectedCommand.deviceName;
        }
        if ((i & 8) != 0) {
            str4 = interceptConnectedCommand.name;
        }
        return interceptConnectedCommand.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIpAddress() {
        return this.ipAddress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final InterceptConnectedCommand copy(String ipAddress, String platform, String deviceName, String name) {
        Intrinsics.checkNotNullParameter(ipAddress, "ipAddress");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(name, "name");
        return new InterceptConnectedCommand(ipAddress, platform, deviceName, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterceptConnectedCommand)) {
            return false;
        }
        InterceptConnectedCommand interceptConnectedCommand = (InterceptConnectedCommand) other;
        return Intrinsics.areEqual(this.ipAddress, interceptConnectedCommand.ipAddress) && Intrinsics.areEqual(this.platform, interceptConnectedCommand.platform) && Intrinsics.areEqual(this.deviceName, interceptConnectedCommand.deviceName) && Intrinsics.areEqual(this.name, interceptConnectedCommand.name);
    }

    public int hashCode() {
        return (((((this.ipAddress.hashCode() * 31) + this.platform.hashCode()) * 31) + this.deviceName.hashCode()) * 31) + this.name.hashCode();
    }

    public String toString() {
        return "InterceptConnectedCommand(ipAddress=" + this.ipAddress + ", platform=" + this.platform + ", deviceName=" + this.deviceName + ", name=" + this.name + ")";
    }

    /* JADX INFO: compiled from: InterceptorCommands.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptConnectedCommand$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptConnectedCommand;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InterceptConnectedCommand> serializer() {
            return InterceptConnectedCommand$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InterceptConnectedCommand(int i, String str, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, InterceptConnectedCommand$$serializer.INSTANCE.getDescriptor());
        }
        this.ipAddress = str;
        this.platform = str2;
        this.deviceName = str3;
        this.name = str4;
    }

    public InterceptConnectedCommand(String ipAddress, String platform, String deviceName, String name) {
        Intrinsics.checkNotNullParameter(ipAddress, "ipAddress");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(name, "name");
        this.ipAddress = ipAddress;
        this.platform = platform;
        this.deviceName = deviceName;
        this.name = name;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$services(InterceptConnectedCommand self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.ipAddress);
        output.encodeStringElement(serialDesc, 1, self.platform);
        output.encodeStringElement(serialDesc, 2, self.deviceName);
        output.encodeStringElement(serialDesc, 3, self.getName());
    }

    public final String getIpAddress() {
        return this.ipAddress;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    @Override // com.cccis.cccone.xrfmobile.services.core.interceptor.IInterceptorCommand
    public String getName() {
        return this.name;
    }

    @Override // com.cccis.cccone.xrfmobile.services.core.interceptor.IInterceptorCommand
    public void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }
}
