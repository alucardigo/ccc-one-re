package com.cccis.cccone.xrfmobile.services.aiModelPackage;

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
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ModelPackageAttachmentResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0002/0B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fBW\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JE\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u00061"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageAttachmentResponse;", "", "modelPackageGuid", "", "modelPackageKey", "modifiedDateTime", "modelPackageType", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageType;", "modelPackageSource", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageSourceType;", "attachmentUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageType;Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageSourceType;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageType;Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageSourceType;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModelPackageGuid", "()Ljava/lang/String;", "getModelPackageKey", "getModifiedDateTime", "getModelPackageType", "()Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageType;", "getModelPackageSource", "()Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageSourceType;", "getAttachmentUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$services", "$serializer", "Companion", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ModelPackageAttachmentResponse {
    private final String attachmentUrl;
    private final String modelPackageGuid;
    private final String modelPackageKey;
    private final ModelPackageSourceType modelPackageSource;
    private final ModelPackageType modelPackageType;
    private final String modifiedDateTime;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageAttachmentResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModelPackageAttachmentResponse._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageAttachmentResponse$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModelPackageAttachmentResponse._childSerializers$_anonymous_$0();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ModelPackageType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return ModelPackageSourceType.INSTANCE.serializer();
    }

    public static /* synthetic */ ModelPackageAttachmentResponse copy$default(ModelPackageAttachmentResponse modelPackageAttachmentResponse, String str, String str2, String str3, ModelPackageType modelPackageType, ModelPackageSourceType modelPackageSourceType, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modelPackageAttachmentResponse.modelPackageGuid;
        }
        if ((i & 2) != 0) {
            str2 = modelPackageAttachmentResponse.modelPackageKey;
        }
        if ((i & 4) != 0) {
            str3 = modelPackageAttachmentResponse.modifiedDateTime;
        }
        if ((i & 8) != 0) {
            modelPackageType = modelPackageAttachmentResponse.modelPackageType;
        }
        if ((i & 16) != 0) {
            modelPackageSourceType = modelPackageAttachmentResponse.modelPackageSource;
        }
        if ((i & 32) != 0) {
            str4 = modelPackageAttachmentResponse.attachmentUrl;
        }
        ModelPackageSourceType modelPackageSourceType2 = modelPackageSourceType;
        String str5 = str4;
        return modelPackageAttachmentResponse.copy(str, str2, str3, modelPackageType, modelPackageSourceType2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelPackageGuid() {
        return this.modelPackageGuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModelPackageKey() {
        return this.modelPackageKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ModelPackageType getModelPackageType() {
        return this.modelPackageType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ModelPackageSourceType getModelPackageSource() {
        return this.modelPackageSource;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAttachmentUrl() {
        return this.attachmentUrl;
    }

    public final ModelPackageAttachmentResponse copy(String modelPackageGuid, String modelPackageKey, String modifiedDateTime, ModelPackageType modelPackageType, ModelPackageSourceType modelPackageSource, String attachmentUrl) {
        Intrinsics.checkNotNullParameter(modelPackageGuid, "modelPackageGuid");
        Intrinsics.checkNotNullParameter(modelPackageKey, "modelPackageKey");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        Intrinsics.checkNotNullParameter(modelPackageType, "modelPackageType");
        Intrinsics.checkNotNullParameter(modelPackageSource, "modelPackageSource");
        Intrinsics.checkNotNullParameter(attachmentUrl, "attachmentUrl");
        return new ModelPackageAttachmentResponse(modelPackageGuid, modelPackageKey, modifiedDateTime, modelPackageType, modelPackageSource, attachmentUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelPackageAttachmentResponse)) {
            return false;
        }
        ModelPackageAttachmentResponse modelPackageAttachmentResponse = (ModelPackageAttachmentResponse) other;
        return Intrinsics.areEqual(this.modelPackageGuid, modelPackageAttachmentResponse.modelPackageGuid) && Intrinsics.areEqual(this.modelPackageKey, modelPackageAttachmentResponse.modelPackageKey) && Intrinsics.areEqual(this.modifiedDateTime, modelPackageAttachmentResponse.modifiedDateTime) && this.modelPackageType == modelPackageAttachmentResponse.modelPackageType && this.modelPackageSource == modelPackageAttachmentResponse.modelPackageSource && Intrinsics.areEqual(this.attachmentUrl, modelPackageAttachmentResponse.attachmentUrl);
    }

    public int hashCode() {
        return (((((((((this.modelPackageGuid.hashCode() * 31) + this.modelPackageKey.hashCode()) * 31) + this.modifiedDateTime.hashCode()) * 31) + this.modelPackageType.hashCode()) * 31) + this.modelPackageSource.hashCode()) * 31) + this.attachmentUrl.hashCode();
    }

    public String toString() {
        return "ModelPackageAttachmentResponse(modelPackageGuid=" + this.modelPackageGuid + ", modelPackageKey=" + this.modelPackageKey + ", modifiedDateTime=" + this.modifiedDateTime + ", modelPackageType=" + this.modelPackageType + ", modelPackageSource=" + this.modelPackageSource + ", attachmentUrl=" + this.attachmentUrl + ")";
    }

    /* JADX INFO: compiled from: ModelPackageAttachmentResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageAttachmentResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageAttachmentResponse;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ModelPackageAttachmentResponse> serializer() {
            return ModelPackageAttachmentResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ModelPackageAttachmentResponse(int i, String str, String str2, String str3, ModelPackageType modelPackageType, ModelPackageSourceType modelPackageSourceType, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, ModelPackageAttachmentResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.modelPackageGuid = str;
        this.modelPackageKey = str2;
        this.modifiedDateTime = str3;
        this.modelPackageType = modelPackageType;
        this.modelPackageSource = modelPackageSourceType;
        this.attachmentUrl = str4;
    }

    public ModelPackageAttachmentResponse(String modelPackageGuid, String modelPackageKey, String modifiedDateTime, ModelPackageType modelPackageType, ModelPackageSourceType modelPackageSource, String attachmentUrl) {
        Intrinsics.checkNotNullParameter(modelPackageGuid, "modelPackageGuid");
        Intrinsics.checkNotNullParameter(modelPackageKey, "modelPackageKey");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        Intrinsics.checkNotNullParameter(modelPackageType, "modelPackageType");
        Intrinsics.checkNotNullParameter(modelPackageSource, "modelPackageSource");
        Intrinsics.checkNotNullParameter(attachmentUrl, "attachmentUrl");
        this.modelPackageGuid = modelPackageGuid;
        this.modelPackageKey = modelPackageKey;
        this.modifiedDateTime = modifiedDateTime;
        this.modelPackageType = modelPackageType;
        this.modelPackageSource = modelPackageSource;
        this.attachmentUrl = attachmentUrl;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$services(ModelPackageAttachmentResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.modelPackageGuid);
        output.encodeStringElement(serialDesc, 1, self.modelPackageKey);
        output.encodeStringElement(serialDesc, 2, self.modifiedDateTime);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.modelPackageType);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.modelPackageSource);
        output.encodeStringElement(serialDesc, 5, self.attachmentUrl);
    }

    public final String getModelPackageGuid() {
        return this.modelPackageGuid;
    }

    public final String getModelPackageKey() {
        return this.modelPackageKey;
    }

    public final String getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    public final ModelPackageType getModelPackageType() {
        return this.modelPackageType;
    }

    public final ModelPackageSourceType getModelPackageSource() {
        return this.modelPackageSource;
    }

    public final String getAttachmentUrl() {
        return this.attachmentUrl;
    }
}
