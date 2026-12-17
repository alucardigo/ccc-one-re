package com.cccis.cccone.rfmobilex.fusionai.domainObjects;

import androidx.core.app.NotificationCompat;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FusionAIArtifact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fBW\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003JZ\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u00020\u0011HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0003HÖ\u0081\u0004J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006<"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "", "id", "", "type", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifactType;", "name", "probability", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "byteData", "", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifactStatus;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifactType;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;[BLcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifactStatus;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifactType;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifactStatus;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifactType;", "getName", "getProbability", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getData", "getByteData$annotations", "()V", "getByteData", "()[B", "getStatus", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifactStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifactType;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;[BLcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifactStatus;)Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIArtifact {
    private final byte[] byteData;
    private final String data;
    private final String id;
    private final String name;
    private final Float probability;
    private final FusionAIArtifactStatus status;
    private final FusionAIArtifactType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIArtifact._childSerializers$_anonymous_();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIArtifact._childSerializers$_anonymous_$0();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return FusionAIArtifactType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return FusionAIArtifactStatus.INSTANCE.serializer();
    }

    public static /* synthetic */ FusionAIArtifact copy$default(FusionAIArtifact fusionAIArtifact, String str, FusionAIArtifactType fusionAIArtifactType, String str2, Float f, String str3, byte[] bArr, FusionAIArtifactStatus fusionAIArtifactStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fusionAIArtifact.id;
        }
        if ((i & 2) != 0) {
            fusionAIArtifactType = fusionAIArtifact.type;
        }
        if ((i & 4) != 0) {
            str2 = fusionAIArtifact.name;
        }
        if ((i & 8) != 0) {
            f = fusionAIArtifact.probability;
        }
        if ((i & 16) != 0) {
            str3 = fusionAIArtifact.data;
        }
        if ((i & 32) != 0) {
            bArr = fusionAIArtifact.byteData;
        }
        if ((i & 64) != 0) {
            fusionAIArtifactStatus = fusionAIArtifact.status;
        }
        byte[] bArr2 = bArr;
        FusionAIArtifactStatus fusionAIArtifactStatus2 = fusionAIArtifactStatus;
        String str4 = str3;
        String str5 = str2;
        return fusionAIArtifact.copy(str, fusionAIArtifactType, str5, f, str4, bArr2, fusionAIArtifactStatus2);
    }

    @Transient
    public static /* synthetic */ void getByteData$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FusionAIArtifactType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getProbability() {
        return this.probability;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final byte[] getByteData() {
        return this.byteData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final FusionAIArtifactStatus getStatus() {
        return this.status;
    }

    public final FusionAIArtifact copy(String id, FusionAIArtifactType type, String name, Float probability, String data, byte[] byteData, FusionAIArtifactStatus status) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        return new FusionAIArtifact(id, type, name, probability, data, byteData, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIArtifact)) {
            return false;
        }
        FusionAIArtifact fusionAIArtifact = (FusionAIArtifact) other;
        return Intrinsics.areEqual(this.id, fusionAIArtifact.id) && this.type == fusionAIArtifact.type && Intrinsics.areEqual(this.name, fusionAIArtifact.name) && Intrinsics.areEqual((Object) this.probability, (Object) fusionAIArtifact.probability) && Intrinsics.areEqual(this.data, fusionAIArtifact.data) && Intrinsics.areEqual(this.byteData, fusionAIArtifact.byteData) && this.status == fusionAIArtifact.status;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.name.hashCode()) * 31;
        Float f = this.probability;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.data;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        byte[] bArr = this.byteData;
        return ((iHashCode3 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "FusionAIArtifact(id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", probability=" + this.probability + ", data=" + this.data + ", byteData=" + Arrays.toString(this.byteData) + ", status=" + this.status + ")";
    }

    /* JADX INFO: compiled from: FusionAIArtifact.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIArtifact> serializer() {
            return FusionAIArtifact$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FusionAIArtifact(int i, String str, FusionAIArtifactType fusionAIArtifactType, String str2, Float f, String str3, FusionAIArtifactStatus fusionAIArtifactStatus, SerializationConstructorMarker serializationConstructorMarker) {
        if (47 != (i & 47)) {
            PluginExceptionsKt.throwMissingFieldException(i, 47, FusionAIArtifact$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.type = fusionAIArtifactType;
        this.name = str2;
        this.probability = f;
        if ((i & 16) == 0) {
            this.data = null;
        } else {
            this.data = str3;
        }
        this.byteData = null;
        this.status = fusionAIArtifactStatus;
    }

    public FusionAIArtifact(String id, FusionAIArtifactType type, String name, Float f, String str, byte[] bArr, FusionAIArtifactStatus status) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.type = type;
        this.name = name;
        this.probability = f;
        this.data = str;
        this.byteData = bArr;
        this.status = status;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIArtifact self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.type);
        output.encodeStringElement(serialDesc, 2, self.name);
        output.encodeNullableSerializableElement(serialDesc, 3, FloatSerializer.INSTANCE, self.probability);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.data != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.data);
        }
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.status);
    }

    public /* synthetic */ FusionAIArtifact(String str, FusionAIArtifactType fusionAIArtifactType, String str2, Float f, String str3, byte[] bArr, FusionAIArtifactStatus fusionAIArtifactStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, fusionAIArtifactType, str2, f, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : bArr, fusionAIArtifactStatus);
    }

    public final String getId() {
        return this.id;
    }

    public final FusionAIArtifactType getType() {
        return this.type;
    }

    public final String getName() {
        return this.name;
    }

    public final Float getProbability() {
        return this.probability;
    }

    public final String getData() {
        return this.data;
    }

    public final byte[] getByteData() {
        return this.byteData;
    }

    public final FusionAIArtifactStatus getStatus() {
        return this.status;
    }
}
