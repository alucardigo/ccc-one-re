package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import java.util.Locale;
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

/* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB5\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J'\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0014HÖ\u0081\u0004J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006)"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/ClassifiedPhotoCaptureState;", "", "classificationType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "isCaptured", "", "photoCount", "", "<init>", "(Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;ZI)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;ZILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getClassificationType", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "()Z", "getPhotoCount", "()I", "displayText", "", "getDisplayText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ClassifiedPhotoCaptureState {
    private final AttachmentClassificationType classificationType;
    private final boolean isCaptured;
    private final int photoCount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.ClassifiedPhotoCaptureState$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ClassifiedPhotoCaptureState._childSerializers$_anonymous_();
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return AttachmentClassificationType.INSTANCE.serializer();
    }

    public static /* synthetic */ ClassifiedPhotoCaptureState copy$default(ClassifiedPhotoCaptureState classifiedPhotoCaptureState, AttachmentClassificationType attachmentClassificationType, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            attachmentClassificationType = classifiedPhotoCaptureState.classificationType;
        }
        if ((i2 & 2) != 0) {
            z = classifiedPhotoCaptureState.isCaptured;
        }
        if ((i2 & 4) != 0) {
            i = classifiedPhotoCaptureState.photoCount;
        }
        return classifiedPhotoCaptureState.copy(attachmentClassificationType, z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AttachmentClassificationType getClassificationType() {
        return this.classificationType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCaptured() {
        return this.isCaptured;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPhotoCount() {
        return this.photoCount;
    }

    public final ClassifiedPhotoCaptureState copy(AttachmentClassificationType classificationType, boolean isCaptured, int photoCount) {
        Intrinsics.checkNotNullParameter(classificationType, "classificationType");
        return new ClassifiedPhotoCaptureState(classificationType, isCaptured, photoCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassifiedPhotoCaptureState)) {
            return false;
        }
        ClassifiedPhotoCaptureState classifiedPhotoCaptureState = (ClassifiedPhotoCaptureState) other;
        return this.classificationType == classifiedPhotoCaptureState.classificationType && this.isCaptured == classifiedPhotoCaptureState.isCaptured && this.photoCount == classifiedPhotoCaptureState.photoCount;
    }

    public int hashCode() {
        return (((this.classificationType.hashCode() * 31) + Boolean.hashCode(this.isCaptured)) * 31) + Integer.hashCode(this.photoCount);
    }

    public String toString() {
        return "ClassifiedPhotoCaptureState(classificationType=" + this.classificationType + ", isCaptured=" + this.isCaptured + ", photoCount=" + this.photoCount + ")";
    }

    /* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/ClassifiedPhotoCaptureState$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/ClassifiedPhotoCaptureState;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ClassifiedPhotoCaptureState> serializer() {
            return ClassifiedPhotoCaptureState$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ClassifiedPhotoCaptureState(int i, AttachmentClassificationType attachmentClassificationType, boolean z, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, ClassifiedPhotoCaptureState$$serializer.INSTANCE.getDescriptor());
        }
        this.classificationType = attachmentClassificationType;
        if ((i & 2) == 0) {
            this.isCaptured = false;
        } else {
            this.isCaptured = z;
        }
        if ((i & 4) == 0) {
            this.photoCount = 0;
        } else {
            this.photoCount = i2;
        }
    }

    public ClassifiedPhotoCaptureState(AttachmentClassificationType classificationType, boolean z, int i) {
        Intrinsics.checkNotNullParameter(classificationType, "classificationType");
        this.classificationType = classificationType;
        this.isCaptured = z;
        this.photoCount = i;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(ClassifiedPhotoCaptureState self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, $childSerializers[0].getValue(), self.classificationType);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.isCaptured) {
            output.encodeBooleanElement(serialDesc, 1, self.isCaptured);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.photoCount == 0) {
            return;
        }
        output.encodeIntElement(serialDesc, 2, self.photoCount);
    }

    public /* synthetic */ ClassifiedPhotoCaptureState(AttachmentClassificationType attachmentClassificationType, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(attachmentClassificationType, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? 0 : i);
    }

    public final AttachmentClassificationType getClassificationType() {
        return this.classificationType;
    }

    public final boolean isCaptured() {
        return this.isCaptured;
    }

    public final int getPhotoCount() {
        return this.photoCount;
    }

    public final String getDisplayText() {
        int i = this.photoCount;
        AttachmentClassificationType attachmentClassificationType = this.classificationType;
        if (i > 0) {
            String upperCase = (attachmentClassificationType.getDisplayLabel() + " (" + this.photoCount + ")").toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        String upperCase2 = attachmentClassificationType.getDisplayLabel().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return upperCase2;
    }
}
