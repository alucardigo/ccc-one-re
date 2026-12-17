package com.cccis.cccone.views.workFile.photoCapture.API;

import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.framework.core.android.imaging.ExifData;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoMetaData.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\r\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/API/WorkfilePhotoMetaData;", "", "guid", "", "createDateTime", "Ljava/util/Date;", "classificationType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "internalAttachmentTypeCode", "fullsizeImage", "", "thumbnail", "labelOverride", "isPrimary", "", "isVisibleInsurance", "exifData", "Lcom/cccis/framework/core/android/imaging/ExifData;", "<init>", "(Ljava/lang/String;Ljava/util/Date;Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;Ljava/lang/String;[B[BLjava/lang/String;Ljava/lang/Boolean;ZLcom/cccis/framework/core/android/imaging/ExifData;)V", "getGuid", "()Ljava/lang/String;", "getCreateDateTime", "()Ljava/util/Date;", "getClassificationType", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "getInternalAttachmentTypeCode", "getFullsizeImage", "()[B", "getThumbnail", "getLabelOverride", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "()Z", "getExifData", "()Lcom/cccis/framework/core/android/imaging/ExifData;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoMetaData {
    public static final int $stable = 8;
    private final AttachmentClassificationType classificationType;
    private final Date createDateTime;
    private final ExifData exifData;
    private final byte[] fullsizeImage;
    private final String guid;
    private final String internalAttachmentTypeCode;
    private final Boolean isPrimary;
    private final boolean isVisibleInsurance;
    private final String labelOverride;
    private final byte[] thumbnail;

    public WorkfilePhotoMetaData(String guid, Date date, AttachmentClassificationType attachmentClassificationType, String str, byte[] fullsizeImage, byte[] thumbnail, String str2, Boolean bool, boolean z, ExifData exifData) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(fullsizeImage, "fullsizeImage");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        this.guid = guid;
        this.createDateTime = date;
        this.classificationType = attachmentClassificationType;
        this.internalAttachmentTypeCode = str;
        this.fullsizeImage = fullsizeImage;
        this.thumbnail = thumbnail;
        this.labelOverride = str2;
        this.isPrimary = bool;
        this.isVisibleInsurance = z;
        this.exifData = exifData;
    }

    public final String getGuid() {
        return this.guid;
    }

    public final Date getCreateDateTime() {
        return this.createDateTime;
    }

    public /* synthetic */ WorkfilePhotoMetaData(String str, Date date, AttachmentClassificationType attachmentClassificationType, String str2, byte[] bArr, byte[] bArr2, String str3, Boolean bool, boolean z, ExifData exifData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : date, (i & 4) != 0 ? AttachmentClassificationType.Undefined : attachmentClassificationType, (i & 8) != 0 ? null : str2, bArr, bArr2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : bool, (i & 256) != 0 ? true : z, (i & 512) != 0 ? null : exifData);
    }

    public final AttachmentClassificationType getClassificationType() {
        return this.classificationType;
    }

    public final String getInternalAttachmentTypeCode() {
        return this.internalAttachmentTypeCode;
    }

    public final byte[] getFullsizeImage() {
        return this.fullsizeImage;
    }

    public final byte[] getThumbnail() {
        return this.thumbnail;
    }

    public final String getLabelOverride() {
        return this.labelOverride;
    }

    /* JADX INFO: renamed from: isPrimary, reason: from getter */
    public final Boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: isVisibleInsurance, reason: from getter */
    public final boolean getIsVisibleInsurance() {
        return this.isVisibleInsurance;
    }

    public final ExifData getExifData() {
        return this.exifData;
    }
}
