package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0013¨\u0006'"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIInfoModel;", "", "line1", "", "line2", "iconCanonicalName", "isInstruction", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getLine1", "()Ljava/lang/String;", "getLine2", "getIconCanonicalName", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIInfoModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String iconCanonicalName;
    private final boolean isInstruction;
    private final String line1;
    private final String line2;

    public static /* synthetic */ FusionAIInfoModel copy$default(FusionAIInfoModel fusionAIInfoModel, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fusionAIInfoModel.line1;
        }
        if ((i & 2) != 0) {
            str2 = fusionAIInfoModel.line2;
        }
        if ((i & 4) != 0) {
            str3 = fusionAIInfoModel.iconCanonicalName;
        }
        if ((i & 8) != 0) {
            z = fusionAIInfoModel.isInstruction;
        }
        return fusionAIInfoModel.copy(str, str2, str3, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLine1() {
        return this.line1;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLine2() {
        return this.line2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconCanonicalName() {
        return this.iconCanonicalName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsInstruction() {
        return this.isInstruction;
    }

    public final FusionAIInfoModel copy(String line1, String line2, String iconCanonicalName, boolean isInstruction) {
        Intrinsics.checkNotNullParameter(line1, "line1");
        return new FusionAIInfoModel(line1, line2, iconCanonicalName, isInstruction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIInfoModel)) {
            return false;
        }
        FusionAIInfoModel fusionAIInfoModel = (FusionAIInfoModel) other;
        return Intrinsics.areEqual(this.line1, fusionAIInfoModel.line1) && Intrinsics.areEqual(this.line2, fusionAIInfoModel.line2) && Intrinsics.areEqual(this.iconCanonicalName, fusionAIInfoModel.iconCanonicalName) && this.isInstruction == fusionAIInfoModel.isInstruction;
    }

    public int hashCode() {
        int iHashCode = this.line1.hashCode() * 31;
        String str = this.line2;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.iconCanonicalName;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isInstruction);
    }

    public String toString() {
        return "FusionAIInfoModel(line1=" + this.line1 + ", line2=" + this.line2 + ", iconCanonicalName=" + this.iconCanonicalName + ", isInstruction=" + this.isInstruction + ")";
    }

    /* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIInfoModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIInfoModel;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIInfoModel> serializer() {
            return FusionAIInfoModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FusionAIInfoModel(int i, String str, String str2, String str3, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, FusionAIInfoModel$$serializer.INSTANCE.getDescriptor());
        }
        this.line1 = str;
        if ((i & 2) == 0) {
            this.line2 = null;
        } else {
            this.line2 = str2;
        }
        if ((i & 4) == 0) {
            this.iconCanonicalName = null;
        } else {
            this.iconCanonicalName = str3;
        }
        if ((i & 8) == 0) {
            this.isInstruction = false;
        } else {
            this.isInstruction = z;
        }
    }

    public FusionAIInfoModel(String line1, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(line1, "line1");
        this.line1 = line1;
        this.line2 = str;
        this.iconCanonicalName = str2;
        this.isInstruction = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIInfoModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.line1);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.line2 != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.line2);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.iconCanonicalName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.iconCanonicalName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.isInstruction) {
            output.encodeBooleanElement(serialDesc, 3, self.isInstruction);
        }
    }

    public /* synthetic */ FusionAIInfoModel(String str, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? false : z);
    }

    public final String getLine1() {
        return this.line1;
    }

    public final String getLine2() {
        return this.line2;
    }

    public final String getIconCanonicalName() {
        return this.iconCanonicalName;
    }

    public final boolean isInstruction() {
        return this.isInstruction;
    }
}
