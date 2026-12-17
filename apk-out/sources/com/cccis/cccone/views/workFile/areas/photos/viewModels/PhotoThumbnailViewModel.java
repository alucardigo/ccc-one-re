package com.cccis.cccone.views.workFile.areas.photos.viewModels;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.viewModels.IThumbnailModel;
import com.cccis.cccone.views.workFile.viewModels.Thumbnails;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.ui.android.base.BindableViewModel;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoThumbnailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b8\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0001WB©\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\t\u0012\u0006\u0010\u0016\u001a\u00020\t\u0012\u0006\u0010\u0017\u001a\u00020\t\u0012\u0006\u0010\u0018\u001a\u00020\t\u0012\u0006\u0010\u0019\u001a\u00020\t\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eJ\u000b\u0010>\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010A\u001a\u00020\tHÆ\u0003J\t\u0010B\u001a\u00020\tHÆ\u0003J\t\u0010C\u001a\u00020\fHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010E\u001a\u00020\tHÆ\u0003J\t\u0010F\u001a\u00020\tHÆ\u0003J\t\u0010G\u001a\u00020\tHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010I\u001a\u00020\tHÆ\u0003J\t\u0010J\u001a\u00020\tHÆ\u0003J\t\u0010K\u001a\u00020\tHÆ\u0003J\t\u0010L\u001a\u00020\tHÆ\u0003J\t\u0010M\u001a\u00020\tHÆ\u0003J\t\u0010N\u001a\u00020\tHÆ\u0003J\t\u0010O\u001a\u00020\u001bHÆ\u0003J\t\u0010P\u001a\u00020\tHÆ\u0003JÑ\u0001\u0010Q\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\tHÆ\u0001J\u0014\u0010R\u001a\u00020\t2\b\u0010S\u001a\u0004\u0018\u00010THÖ\u0083\u0004J\n\u0010U\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010V\u001a\u00020\u0004HÖ\u0081\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010)R\u0014\u0010\n\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010)R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010\u000f\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0014\u0010\u0010\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0014\u0010\u0011\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010)R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0014\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0011\u0010\u0015\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b4\u0010)R\u0011\u0010\u0017\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b5\u0010)R\u0011\u0010\u0018\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b6\u0010)R\u0011\u0010\u0019\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b7\u0010)R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u001c\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010)R\u0011\u0010:\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b;\u0010)R\u0011\u0010<\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b=\u0010 ¨\u0006X"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/IThumbnailModel;", "guid", "", "attachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "label", "isEditable", "", "isClickable", "type", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "createDateTime", "Ljava/util/Date;", "canCaptureNewPhoto", "noPhotoAvailable", "isImageResourceDisplayed", "imageOptions", "Lcom/cccis/framework/core/android/imaging/Options;", "sharingTypeEnabled", "sharingEditMode", "labelEnabled", "labelVisible", "shouldShowCamera", "shouldShowNoPhoto", "photoCount", "", "isPhotoCountBadgeEnabled", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Ljava/lang/String;ZZLcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;Ljava/util/Date;ZZZLcom/cccis/framework/core/android/imaging/Options;ZZZZZZIZ)V", "getGuid", "()Ljava/lang/String;", "setGuid", "(Ljava/lang/String;)V", "getAttachment", "()Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "setAttachment", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;)V", "getLabel", "setLabel", "()Z", "getType", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "getCreateDateTime", "()Ljava/util/Date;", "getCanCaptureNewPhoto", "getNoPhotoAvailable", "getImageOptions", "()Lcom/cccis/framework/core/android/imaging/Options;", "getSharingTypeEnabled", "getSharingEditMode", "getLabelEnabled", "getLabelVisible", "getShouldShowCamera", "getShouldShowNoPhoto", "getPhotoCount", "()I", "shouldShowPhotoCountBadge", "getShouldShowPhotoCountBadge", "photoCountBadgeText", "getPhotoCountBadgeText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "other", "", "hashCode", "toString", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoThumbnailViewModel extends BindableViewModel implements IThumbnailModel {
    private WorkFileAttachment attachment;
    private final boolean canCaptureNewPhoto;
    private final Date createDateTime;
    private String guid;
    private final Options imageOptions;
    private final boolean isClickable;
    private final boolean isEditable;
    private final boolean isImageResourceDisplayed;
    private final boolean isPhotoCountBadgeEnabled;
    private String label;
    private final boolean labelEnabled;
    private final boolean labelVisible;
    private final boolean noPhotoAvailable;
    private final int photoCount;
    private final boolean sharingEditMode;
    private final boolean sharingTypeEnabled;
    private final boolean shouldShowCamera;
    private final boolean shouldShowNoPhoto;
    private final PhotoThumbnailType type;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ PhotoThumbnailViewModel copy$default(PhotoThumbnailViewModel photoThumbnailViewModel, String str, WorkFileAttachment workFileAttachment, String str2, boolean z, boolean z2, PhotoThumbnailType photoThumbnailType, Date date, boolean z3, boolean z4, boolean z5, Options options, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, int i, boolean z12, int i2, Object obj) {
        boolean z13;
        int i3;
        String str3 = (i2 & 1) != 0 ? photoThumbnailViewModel.guid : str;
        WorkFileAttachment workFileAttachment2 = (i2 & 2) != 0 ? photoThumbnailViewModel.attachment : workFileAttachment;
        String str4 = (i2 & 4) != 0 ? photoThumbnailViewModel.label : str2;
        boolean z14 = (i2 & 8) != 0 ? photoThumbnailViewModel.isEditable : z;
        boolean z15 = (i2 & 16) != 0 ? photoThumbnailViewModel.isClickable : z2;
        PhotoThumbnailType photoThumbnailType2 = (i2 & 32) != 0 ? photoThumbnailViewModel.type : photoThumbnailType;
        Date date2 = (i2 & 64) != 0 ? photoThumbnailViewModel.createDateTime : date;
        boolean z16 = (i2 & 128) != 0 ? photoThumbnailViewModel.canCaptureNewPhoto : z3;
        boolean z17 = (i2 & 256) != 0 ? photoThumbnailViewModel.noPhotoAvailable : z4;
        boolean z18 = (i2 & 512) != 0 ? photoThumbnailViewModel.isImageResourceDisplayed : z5;
        Options options2 = (i2 & 1024) != 0 ? photoThumbnailViewModel.imageOptions : options;
        boolean z19 = (i2 & 2048) != 0 ? photoThumbnailViewModel.sharingTypeEnabled : z6;
        boolean z20 = (i2 & 4096) != 0 ? photoThumbnailViewModel.sharingEditMode : z7;
        boolean z21 = (i2 & 8192) != 0 ? photoThumbnailViewModel.labelEnabled : z8;
        String str5 = str3;
        boolean z22 = (i2 & 16384) != 0 ? photoThumbnailViewModel.labelVisible : z9;
        boolean z23 = (i2 & 32768) != 0 ? photoThumbnailViewModel.shouldShowCamera : z10;
        boolean z24 = (i2 & 65536) != 0 ? photoThumbnailViewModel.shouldShowNoPhoto : z11;
        int i4 = (i2 & 131072) != 0 ? photoThumbnailViewModel.photoCount : i;
        if ((i2 & 262144) != 0) {
            i3 = i4;
            z13 = photoThumbnailViewModel.isPhotoCountBadgeEnabled;
        } else {
            z13 = z12;
            i3 = i4;
        }
        return photoThumbnailViewModel.copy(str5, workFileAttachment2, str4, z14, z15, photoThumbnailType2, date2, z16, z17, z18, options2, z19, z20, z21, z22, z23, z24, i3, z13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsImageResourceDisplayed() {
        return this.isImageResourceDisplayed;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Options getImageOptions() {
        return this.imageOptions;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getSharingTypeEnabled() {
        return this.sharingTypeEnabled;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getSharingEditMode() {
        return this.sharingEditMode;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getLabelEnabled() {
        return this.labelEnabled;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getLabelVisible() {
        return this.labelVisible;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getShouldShowCamera() {
        return this.shouldShowCamera;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getShouldShowNoPhoto() {
        return this.shouldShowNoPhoto;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getPhotoCount() {
        return this.photoCount;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsPhotoCountBadgeEnabled() {
        return this.isPhotoCountBadgeEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkFileAttachment getAttachment() {
        return this.attachment;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsClickable() {
        return this.isClickable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PhotoThumbnailType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getCreateDateTime() {
        return this.createDateTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getCanCaptureNewPhoto() {
        return this.canCaptureNewPhoto;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getNoPhotoAvailable() {
        return this.noPhotoAvailable;
    }

    public final PhotoThumbnailViewModel copy(String guid, WorkFileAttachment attachment, String label, boolean isEditable, boolean isClickable, PhotoThumbnailType type, Date createDateTime, boolean canCaptureNewPhoto, boolean noPhotoAvailable, boolean isImageResourceDisplayed, Options imageOptions, boolean sharingTypeEnabled, boolean sharingEditMode, boolean labelEnabled, boolean labelVisible, boolean shouldShowCamera, boolean shouldShowNoPhoto, int photoCount, boolean isPhotoCountBadgeEnabled) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new PhotoThumbnailViewModel(guid, attachment, label, isEditable, isClickable, type, createDateTime, canCaptureNewPhoto, noPhotoAvailable, isImageResourceDisplayed, imageOptions, sharingTypeEnabled, sharingEditMode, labelEnabled, labelVisible, shouldShowCamera, shouldShowNoPhoto, photoCount, isPhotoCountBadgeEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoThumbnailViewModel)) {
            return false;
        }
        PhotoThumbnailViewModel photoThumbnailViewModel = (PhotoThumbnailViewModel) other;
        return Intrinsics.areEqual(this.guid, photoThumbnailViewModel.guid) && Intrinsics.areEqual(this.attachment, photoThumbnailViewModel.attachment) && Intrinsics.areEqual(this.label, photoThumbnailViewModel.label) && this.isEditable == photoThumbnailViewModel.isEditable && this.isClickable == photoThumbnailViewModel.isClickable && Intrinsics.areEqual(this.type, photoThumbnailViewModel.type) && Intrinsics.areEqual(this.createDateTime, photoThumbnailViewModel.createDateTime) && this.canCaptureNewPhoto == photoThumbnailViewModel.canCaptureNewPhoto && this.noPhotoAvailable == photoThumbnailViewModel.noPhotoAvailable && this.isImageResourceDisplayed == photoThumbnailViewModel.isImageResourceDisplayed && Intrinsics.areEqual(this.imageOptions, photoThumbnailViewModel.imageOptions) && this.sharingTypeEnabled == photoThumbnailViewModel.sharingTypeEnabled && this.sharingEditMode == photoThumbnailViewModel.sharingEditMode && this.labelEnabled == photoThumbnailViewModel.labelEnabled && this.labelVisible == photoThumbnailViewModel.labelVisible && this.shouldShowCamera == photoThumbnailViewModel.shouldShowCamera && this.shouldShowNoPhoto == photoThumbnailViewModel.shouldShowNoPhoto && this.photoCount == photoThumbnailViewModel.photoCount && this.isPhotoCountBadgeEnabled == photoThumbnailViewModel.isPhotoCountBadgeEnabled;
    }

    public int hashCode() {
        String str = this.guid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        WorkFileAttachment workFileAttachment = this.attachment;
        int iHashCode2 = (iHashCode + (workFileAttachment == null ? 0 : workFileAttachment.hashCode())) * 31;
        String str2 = this.label;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isEditable)) * 31) + Boolean.hashCode(this.isClickable)) * 31) + this.type.hashCode()) * 31;
        Date date = this.createDateTime;
        int iHashCode4 = (((((((iHashCode3 + (date == null ? 0 : date.hashCode())) * 31) + Boolean.hashCode(this.canCaptureNewPhoto)) * 31) + Boolean.hashCode(this.noPhotoAvailable)) * 31) + Boolean.hashCode(this.isImageResourceDisplayed)) * 31;
        Options options = this.imageOptions;
        return ((((((((((((((((iHashCode4 + (options != null ? options.hashCode() : 0)) * 31) + Boolean.hashCode(this.sharingTypeEnabled)) * 31) + Boolean.hashCode(this.sharingEditMode)) * 31) + Boolean.hashCode(this.labelEnabled)) * 31) + Boolean.hashCode(this.labelVisible)) * 31) + Boolean.hashCode(this.shouldShowCamera)) * 31) + Boolean.hashCode(this.shouldShowNoPhoto)) * 31) + Integer.hashCode(this.photoCount)) * 31) + Boolean.hashCode(this.isPhotoCountBadgeEnabled);
    }

    public String toString() {
        return "PhotoThumbnailViewModel(guid=" + this.guid + ", attachment=" + this.attachment + ", label=" + this.label + ", isEditable=" + this.isEditable + ", isClickable=" + this.isClickable + ", type=" + this.type + ", createDateTime=" + this.createDateTime + ", canCaptureNewPhoto=" + this.canCaptureNewPhoto + ", noPhotoAvailable=" + this.noPhotoAvailable + ", isImageResourceDisplayed=" + this.isImageResourceDisplayed + ", imageOptions=" + this.imageOptions + ", sharingTypeEnabled=" + this.sharingTypeEnabled + ", sharingEditMode=" + this.sharingEditMode + ", labelEnabled=" + this.labelEnabled + ", labelVisible=" + this.labelVisible + ", shouldShowCamera=" + this.shouldShowCamera + ", shouldShowNoPhoto=" + this.shouldShowNoPhoto + ", photoCount=" + this.photoCount + ", isPhotoCountBadgeEnabled=" + this.isPhotoCountBadgeEnabled + ")";
    }

    public PhotoThumbnailViewModel(String str, WorkFileAttachment workFileAttachment, String str2, boolean z, boolean z2, PhotoThumbnailType type, Date date, boolean z3, boolean z4, boolean z5, Options options, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, int i, boolean z12) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.guid = str;
        this.attachment = workFileAttachment;
        this.label = str2;
        this.isEditable = z;
        this.isClickable = z2;
        this.type = type;
        this.createDateTime = date;
        this.canCaptureNewPhoto = z3;
        this.noPhotoAvailable = z4;
        this.isImageResourceDisplayed = z5;
        this.imageOptions = options;
        this.sharingTypeEnabled = z6;
        this.sharingEditMode = z7;
        this.labelEnabled = z8;
        this.labelVisible = z9;
        this.shouldShowCamera = z10;
        this.shouldShowNoPhoto = z11;
        this.photoCount = i;
        this.isPhotoCountBadgeEnabled = z12;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public /* bridge */ boolean isLabelVisible() {
        return super.isLabelVisible();
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public String getGuid() {
        return this.guid;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public void setGuid(String str) {
        this.guid = str;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public WorkFileAttachment getAttachment() {
        return this.attachment;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public void setAttachment(WorkFileAttachment workFileAttachment) {
        this.attachment = workFileAttachment;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public String getLabel() {
        return this.label;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public void setLabel(String str) {
        this.label = str;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public boolean isEditable() {
        return this.isEditable;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public boolean isClickable() {
        return this.isClickable;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public PhotoThumbnailType getType() {
        return this.type;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public Date getCreateDateTime() {
        return this.createDateTime;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public boolean getCanCaptureNewPhoto() {
        return this.canCaptureNewPhoto;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public boolean getNoPhotoAvailable() {
        return this.noPhotoAvailable;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public boolean isImageResourceDisplayed() {
        return this.isImageResourceDisplayed;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.IThumbnailModel
    public Options getImageOptions() {
        return this.imageOptions;
    }

    public final boolean getSharingTypeEnabled() {
        return this.sharingTypeEnabled;
    }

    public final boolean getSharingEditMode() {
        return this.sharingEditMode;
    }

    public final boolean getLabelEnabled() {
        return this.labelEnabled;
    }

    public final boolean getLabelVisible() {
        return this.labelVisible;
    }

    public final boolean getShouldShowCamera() {
        return this.shouldShowCamera;
    }

    public final boolean getShouldShowNoPhoto() {
        return this.shouldShowNoPhoto;
    }

    public final int getPhotoCount() {
        return this.photoCount;
    }

    public final boolean isPhotoCountBadgeEnabled() {
        return this.isPhotoCountBadgeEnabled;
    }

    public final boolean getShouldShowPhotoCountBadge() {
        return this.isPhotoCountBadgeEnabled && this.photoCount > 1;
    }

    public final String getPhotoCountBadgeText() {
        return String.valueOf(this.photoCount);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailViewModel$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoThumbnailViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\t¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel$Factory;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "thumbnailType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "isEditable", "", "sharingType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "attachment", "photoCount", "", "isPhotoCountBadgeEnabled", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PhotoThumbnailViewModel create(PhotoThumbnailType thumbnailType, boolean isEditable, PhotoSharingViewType sharingType, Collection<? extends WorkFileAttachment> attachments) {
            Object next;
            Intrinsics.checkNotNullParameter(thumbnailType, "thumbnailType");
            Intrinsics.checkNotNullParameter(sharingType, "sharingType");
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            Iterator<T> it = attachments.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (((WorkFileAttachment) next).classification == thumbnailType.getClassificationType()) {
                    return create(thumbnailType, isEditable, sharingType, (WorkFileAttachment) next, 0, false);
                }
            }
            next = null;
            return create(thumbnailType, isEditable, sharingType, (WorkFileAttachment) next, 0, false);
        }

        public static /* synthetic */ PhotoThumbnailViewModel create$default(Companion companion, PhotoThumbnailType photoThumbnailType, boolean z, PhotoSharingViewType photoSharingViewType, WorkFileAttachment workFileAttachment, int i, boolean z2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            return companion.create(photoThumbnailType, z, photoSharingViewType, workFileAttachment, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? false : z2);
        }

        public final PhotoThumbnailViewModel create(PhotoThumbnailType thumbnailType, boolean isEditable, PhotoSharingViewType sharingType, WorkFileAttachment attachment, int photoCount, boolean isPhotoCountBadgeEnabled) {
            Intrinsics.checkNotNullParameter(thumbnailType, "thumbnailType");
            Intrinsics.checkNotNullParameter(sharingType, "sharingType");
            boolean z = attachment != null;
            boolean z2 = isEditable || z;
            boolean z3 = !Intrinsics.areEqual(sharingType, PhotoSharingType.All.INSTANCE) && isEditable;
            boolean z4 = !z && Intrinsics.areEqual(sharingType, PhotoSharingType.All.INSTANCE) && isEditable;
            boolean z5 = !z;
            boolean z6 = (Intrinsics.areEqual(sharingType, PhotoSharingType.All.INSTANCE) && (z || isEditable)) || (!Intrinsics.areEqual(sharingType, PhotoSharingType.All.INSTANCE) && z);
            return new PhotoThumbnailViewModel(attachment != null ? attachment.guid : null, attachment, Thumbnails.INSTANCE.thumbnailDisplayLabel(attachment, thumbnailType.getClassificationType()), isEditable, z2, thumbnailType, attachment != null ? attachment.createDateTime : null, z4, z5, z, Thumbnails.INSTANCE.getDefaultImageOptions(), Thumbnails.INSTANCE.sharingTypeEnabled(attachment, sharingType), z3, z6, !Intrinsics.areEqual(sharingType, PhotoSharingType.FastPhoto.INSTANCE), (Intrinsics.areEqual(sharingType, PhotoSharingType.FastPhoto.INSTANCE) || z) ? false : true, Intrinsics.areEqual(sharingType, PhotoSharingType.FastPhoto.INSTANCE) && !z, photoCount, isPhotoCountBadgeEnabled);
        }
    }
}
