package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.util.Arrays;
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
import kotlinx.serialization.internal.ByteArraySerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0018\u001a\u00020\tH\u0096\u0080\u0004J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\n\u0010\u001c\u001a\u00020\u0012HÖ\u0081\u0004J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoPreviewInfo;", "", ContentType.Image.TYPE, "", "classification", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "<init>", "([BLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(I[BLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getImage", "()[B", "getClassification", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "component1", "component2", "copy", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PhotoPreviewInfo {
    private final AttachmentClassificationType classification;
    private final byte[] image;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoPreviewInfo$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoPreviewInfo._childSerializers$_anonymous_();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return AttachmentClassificationType.INSTANCE.serializer();
    }

    public static /* synthetic */ PhotoPreviewInfo copy$default(PhotoPreviewInfo photoPreviewInfo, byte[] bArr, AttachmentClassificationType attachmentClassificationType, int i, Object obj) {
        if ((i & 1) != 0) {
            bArr = photoPreviewInfo.image;
        }
        if ((i & 2) != 0) {
            attachmentClassificationType = photoPreviewInfo.classification;
        }
        return photoPreviewInfo.copy(bArr, attachmentClassificationType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AttachmentClassificationType getClassification() {
        return this.classification;
    }

    public final PhotoPreviewInfo copy(byte[] image, AttachmentClassificationType classification) {
        Intrinsics.checkNotNullParameter(image, "image");
        return new PhotoPreviewInfo(image, classification);
    }

    public String toString() {
        return "PhotoPreviewInfo(image=" + Arrays.toString(this.image) + ", classification=" + this.classification + ")";
    }

    /* JADX INFO: compiled from: FusionAICameraHUDModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoPreviewInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoPreviewInfo;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PhotoPreviewInfo> serializer() {
            return PhotoPreviewInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PhotoPreviewInfo(int i, byte[] bArr, AttachmentClassificationType attachmentClassificationType, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, PhotoPreviewInfo$$serializer.INSTANCE.getDescriptor());
        }
        this.image = bArr;
        this.classification = attachmentClassificationType;
    }

    public PhotoPreviewInfo(byte[] image, AttachmentClassificationType attachmentClassificationType) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.image = image;
        this.classification = attachmentClassificationType;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(PhotoPreviewInfo self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, ByteArraySerializer.INSTANCE, self.image);
        output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.classification);
    }

    public final byte[] getImage() {
        return this.image;
    }

    public final AttachmentClassificationType getClassification() {
        return this.classification;
    }

    public final String getTitle() {
        String displayLabel;
        AttachmentClassificationType attachmentClassificationType = this.classification;
        if (attachmentClassificationType == null || (displayLabel = attachmentClassificationType.getDisplayLabel()) == null) {
            return null;
        }
        String upperCase = displayLabel.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        PhotoPreviewInfo photoPreviewInfo = (PhotoPreviewInfo) other;
        return Arrays.equals(this.image, photoPreviewInfo.image) && this.classification == photoPreviewInfo.classification;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.image) * 31;
        AttachmentClassificationType attachmentClassificationType = this.classification;
        return iHashCode + (attachmentClassificationType != null ? attachmentClassificationType.hashCode() : 0);
    }
}
