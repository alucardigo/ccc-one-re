package com.cccis.cccone.rfmobilex.workfilecommon.photouploader;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: PhotoUploadRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010)\u001a\u00020*H\u0096\u0080\u0004J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010!J\t\u00103\u001a\u00020\u000eHÆ\u0003J\t\u00104\u001a\u00020\u000eHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0003J\u009a\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0001¢\u0006\u0002\u00108J\n\u00109\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b\r\u0010!R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010#R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006:"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadRequest;", "", "guid", "", "fullSizeImageBuffer", "", "thumbnailImageBuffer", "exifData", "createDateTime", "Lkotlinx/datetime/LocalDateTime;", "classificationType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "label", "isPrimary", "", "isVisibleInsurance", "isVisibleCustomer", "internalAttachmentTypeCode", "parts", "", "<init>", "(Ljava/lang/String;[B[B[BLkotlinx/datetime/LocalDateTime;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/lang/String;Ljava/lang/Boolean;ZZLjava/lang/String;Ljava/util/List;)V", "getGuid", "()Ljava/lang/String;", "getFullSizeImageBuffer", "()[B", "getThumbnailImageBuffer", "getExifData", "getCreateDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getClassificationType", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "getLabel", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "()Z", "getInternalAttachmentTypeCode", "getParts", "()Ljava/util/List;", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;[B[B[BLkotlinx/datetime/LocalDateTime;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/lang/String;Ljava/lang/Boolean;ZZLjava/lang/String;Ljava/util/List;)Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadRequest;", "toString", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoUploadRequest {
    private final AttachmentClassificationType classificationType;
    private final LocalDateTime createDateTime;
    private final byte[] exifData;
    private final byte[] fullSizeImageBuffer;
    private final String guid;
    private final String internalAttachmentTypeCode;
    private final Boolean isPrimary;
    private final boolean isVisibleCustomer;
    private final boolean isVisibleInsurance;
    private final String label;
    private final List<String> parts;
    private final byte[] thumbnailImageBuffer;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoUploadRequest copy$default(PhotoUploadRequest photoUploadRequest, String str, byte[] bArr, byte[] bArr2, byte[] bArr3, LocalDateTime localDateTime, AttachmentClassificationType attachmentClassificationType, String str2, Boolean bool, boolean z, boolean z2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = photoUploadRequest.guid;
        }
        if ((i & 2) != 0) {
            bArr = photoUploadRequest.fullSizeImageBuffer;
        }
        if ((i & 4) != 0) {
            bArr2 = photoUploadRequest.thumbnailImageBuffer;
        }
        if ((i & 8) != 0) {
            bArr3 = photoUploadRequest.exifData;
        }
        if ((i & 16) != 0) {
            localDateTime = photoUploadRequest.createDateTime;
        }
        if ((i & 32) != 0) {
            attachmentClassificationType = photoUploadRequest.classificationType;
        }
        if ((i & 64) != 0) {
            str2 = photoUploadRequest.label;
        }
        if ((i & 128) != 0) {
            bool = photoUploadRequest.isPrimary;
        }
        if ((i & 256) != 0) {
            z = photoUploadRequest.isVisibleInsurance;
        }
        if ((i & 512) != 0) {
            z2 = photoUploadRequest.isVisibleCustomer;
        }
        if ((i & 1024) != 0) {
            str3 = photoUploadRequest.internalAttachmentTypeCode;
        }
        if ((i & 2048) != 0) {
            list = photoUploadRequest.parts;
        }
        String str4 = str3;
        List list2 = list;
        boolean z3 = z;
        boolean z4 = z2;
        String str5 = str2;
        Boolean bool2 = bool;
        LocalDateTime localDateTime2 = localDateTime;
        AttachmentClassificationType attachmentClassificationType2 = attachmentClassificationType;
        return photoUploadRequest.copy(str, bArr, bArr2, bArr3, localDateTime2, attachmentClassificationType2, str5, bool2, z3, z4, str4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsVisibleCustomer() {
        return this.isVisibleCustomer;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getInternalAttachmentTypeCode() {
        return this.internalAttachmentTypeCode;
    }

    public final List<String> component12() {
        return this.parts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getFullSizeImageBuffer() {
        return this.fullSizeImageBuffer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getThumbnailImageBuffer() {
        return this.thumbnailImageBuffer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final byte[] getExifData() {
        return this.exifData;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getCreateDateTime() {
        return this.createDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AttachmentClassificationType getClassificationType() {
        return this.classificationType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsVisibleInsurance() {
        return this.isVisibleInsurance;
    }

    public final PhotoUploadRequest copy(String guid, byte[] fullSizeImageBuffer, byte[] thumbnailImageBuffer, byte[] exifData, LocalDateTime createDateTime, AttachmentClassificationType classificationType, String label, Boolean isPrimary, boolean isVisibleInsurance, boolean isVisibleCustomer, String internalAttachmentTypeCode, List<String> parts) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(fullSizeImageBuffer, "fullSizeImageBuffer");
        Intrinsics.checkNotNullParameter(parts, "parts");
        return new PhotoUploadRequest(guid, fullSizeImageBuffer, thumbnailImageBuffer, exifData, createDateTime, classificationType, label, isPrimary, isVisibleInsurance, isVisibleCustomer, internalAttachmentTypeCode, parts);
    }

    public String toString() {
        return "PhotoUploadRequest(guid=" + this.guid + ", fullSizeImageBuffer=" + Arrays.toString(this.fullSizeImageBuffer) + ", thumbnailImageBuffer=" + Arrays.toString(this.thumbnailImageBuffer) + ", exifData=" + Arrays.toString(this.exifData) + ", createDateTime=" + this.createDateTime + ", classificationType=" + this.classificationType + ", label=" + this.label + ", isPrimary=" + this.isPrimary + ", isVisibleInsurance=" + this.isVisibleInsurance + ", isVisibleCustomer=" + this.isVisibleCustomer + ", internalAttachmentTypeCode=" + this.internalAttachmentTypeCode + ", parts=" + this.parts + ")";
    }

    public PhotoUploadRequest(String guid, byte[] fullSizeImageBuffer, byte[] bArr, byte[] bArr2, LocalDateTime localDateTime, AttachmentClassificationType attachmentClassificationType, String str, Boolean bool, boolean z, boolean z2, String str2, List<String> parts) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(fullSizeImageBuffer, "fullSizeImageBuffer");
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.guid = guid;
        this.fullSizeImageBuffer = fullSizeImageBuffer;
        this.thumbnailImageBuffer = bArr;
        this.exifData = bArr2;
        this.createDateTime = localDateTime;
        this.classificationType = attachmentClassificationType;
        this.label = str;
        this.isPrimary = bool;
        this.isVisibleInsurance = z;
        this.isVisibleCustomer = z2;
        this.internalAttachmentTypeCode = str2;
        this.parts = parts;
    }

    public final String getGuid() {
        return this.guid;
    }

    public final byte[] getFullSizeImageBuffer() {
        return this.fullSizeImageBuffer;
    }

    public final byte[] getThumbnailImageBuffer() {
        return this.thumbnailImageBuffer;
    }

    public final byte[] getExifData() {
        return this.exifData;
    }

    public final LocalDateTime getCreateDateTime() {
        return this.createDateTime;
    }

    public final AttachmentClassificationType getClassificationType() {
        return this.classificationType;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Boolean isPrimary() {
        return this.isPrimary;
    }

    public final boolean isVisibleInsurance() {
        return this.isVisibleInsurance;
    }

    public final boolean isVisibleCustomer() {
        return this.isVisibleCustomer;
    }

    public final String getInternalAttachmentTypeCode() {
        return this.internalAttachmentTypeCode;
    }

    public /* synthetic */ PhotoUploadRequest(String str, byte[] bArr, byte[] bArr2, byte[] bArr3, LocalDateTime localDateTime, AttachmentClassificationType attachmentClassificationType, String str2, Boolean bool, boolean z, boolean z2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bArr, bArr2, bArr3, (i & 16) != 0 ? null : localDateTime, attachmentClassificationType, str2, (i & 128) != 0 ? null : bool, (i & 256) != 0 ? true : z, (i & 512) != 0 ? false : z2, (i & 1024) != 0 ? null : str3, (i & 2048) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<String> getParts() {
        return this.parts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        PhotoUploadRequest photoUploadRequest = (PhotoUploadRequest) other;
        if (!Intrinsics.areEqual(this.guid, photoUploadRequest.guid) || !Arrays.equals(this.fullSizeImageBuffer, photoUploadRequest.fullSizeImageBuffer)) {
            return false;
        }
        byte[] bArr = this.thumbnailImageBuffer;
        if (bArr != null) {
            byte[] bArr2 = photoUploadRequest.thumbnailImageBuffer;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (photoUploadRequest.thumbnailImageBuffer != null) {
            return false;
        }
        byte[] bArr3 = this.exifData;
        if (bArr3 != null) {
            byte[] bArr4 = photoUploadRequest.exifData;
            if (bArr4 == null || !Arrays.equals(bArr3, bArr4)) {
                return false;
            }
        } else if (photoUploadRequest.exifData != null) {
            return false;
        }
        return Intrinsics.areEqual(this.createDateTime, photoUploadRequest.createDateTime) && this.classificationType == photoUploadRequest.classificationType && Intrinsics.areEqual(this.label, photoUploadRequest.label) && Intrinsics.areEqual(this.isPrimary, photoUploadRequest.isPrimary) && this.isVisibleInsurance == photoUploadRequest.isVisibleInsurance && this.isVisibleCustomer == photoUploadRequest.isVisibleCustomer && Intrinsics.areEqual(this.internalAttachmentTypeCode, photoUploadRequest.internalAttachmentTypeCode) && Intrinsics.areEqual(this.parts, photoUploadRequest.parts);
    }

    public int hashCode() {
        int iHashCode = ((this.guid.hashCode() * 31) + Arrays.hashCode(this.fullSizeImageBuffer)) * 31;
        byte[] bArr = this.thumbnailImageBuffer;
        int iHashCode2 = (iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        byte[] bArr2 = this.exifData;
        int iHashCode3 = (iHashCode2 + (bArr2 != null ? Arrays.hashCode(bArr2) : 0)) * 31;
        LocalDateTime localDateTime = this.createDateTime;
        int iHashCode4 = (iHashCode3 + (localDateTime != null ? localDateTime.hashCode() : 0)) * 31;
        AttachmentClassificationType attachmentClassificationType = this.classificationType;
        int iHashCode5 = (iHashCode4 + (attachmentClassificationType != null ? attachmentClassificationType.hashCode() : 0)) * 31;
        String str = this.label;
        int iHashCode6 = (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31;
        Boolean bool = this.isPrimary;
        int iHashCode7 = (((((iHashCode6 + (bool != null ? bool.hashCode() : 0)) * 31) + Boolean.hashCode(this.isVisibleInsurance)) * 31) + Boolean.hashCode(this.isVisibleCustomer)) * 31;
        String str2 = this.internalAttachmentTypeCode;
        return ((iHashCode7 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.parts.hashCode();
    }
}
