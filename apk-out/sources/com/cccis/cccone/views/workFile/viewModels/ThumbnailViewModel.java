package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.ui.android.base.BindableViewModel;
import java.util.Collection;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThumbnailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001;Bi\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0081\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0014\u00105\u001a\u00020\t2\b\u00106\u001a\u0004\u0018\u000107HÖ\u0083\u0004J\n\u00108\u001a\u000209HÖ\u0081\u0004J\n\u0010:\u001a\u00020\u0004HÖ\u0081\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010 R\u0014\u0010\n\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010 R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010\u000f\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0014\u0010\u0010\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0014\u0010\u0011\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010 R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006<"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/IThumbnailModel;", "guid", "", "attachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "label", "isEditable", "", "isClickable", "type", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "createDateTime", "Ljava/util/Date;", "canCaptureNewPhoto", "noPhotoAvailable", "isImageResourceDisplayed", "imageOptions", "Lcom/cccis/framework/core/android/imaging/Options;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Ljava/lang/String;ZZLcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;Ljava/util/Date;ZZZLcom/cccis/framework/core/android/imaging/Options;)V", "getGuid", "()Ljava/lang/String;", "setGuid", "(Ljava/lang/String;)V", "getAttachment", "()Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "setAttachment", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;)V", "getLabel", "setLabel", "()Z", "getType", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "getCreateDateTime", "()Ljava/util/Date;", "getCanCaptureNewPhoto", "getNoPhotoAvailable", "getImageOptions", "()Lcom/cccis/framework/core/android/imaging/Options;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "", "toString", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ThumbnailViewModel extends BindableViewModel implements IThumbnailModel {
    private WorkFileAttachment attachment;
    private final boolean canCaptureNewPhoto;
    private final Date createDateTime;
    private String guid;
    private final Options imageOptions;
    private final boolean isClickable;
    private final boolean isEditable;
    private final boolean isImageResourceDisplayed;
    private String label;
    private final boolean noPhotoAvailable;
    private final PhotoThumbnailType type;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ ThumbnailViewModel copy$default(ThumbnailViewModel thumbnailViewModel, String str, WorkFileAttachment workFileAttachment, String str2, boolean z, boolean z2, PhotoThumbnailType photoThumbnailType, Date date, boolean z3, boolean z4, boolean z5, Options options, int i, Object obj) {
        if ((i & 1) != 0) {
            str = thumbnailViewModel.guid;
        }
        if ((i & 2) != 0) {
            workFileAttachment = thumbnailViewModel.attachment;
        }
        if ((i & 4) != 0) {
            str2 = thumbnailViewModel.label;
        }
        if ((i & 8) != 0) {
            z = thumbnailViewModel.isEditable;
        }
        if ((i & 16) != 0) {
            z2 = thumbnailViewModel.isClickable;
        }
        if ((i & 32) != 0) {
            photoThumbnailType = thumbnailViewModel.type;
        }
        if ((i & 64) != 0) {
            date = thumbnailViewModel.createDateTime;
        }
        if ((i & 128) != 0) {
            z3 = thumbnailViewModel.canCaptureNewPhoto;
        }
        if ((i & 256) != 0) {
            z4 = thumbnailViewModel.noPhotoAvailable;
        }
        if ((i & 512) != 0) {
            z5 = thumbnailViewModel.isImageResourceDisplayed;
        }
        if ((i & 1024) != 0) {
            options = thumbnailViewModel.imageOptions;
        }
        boolean z6 = z5;
        Options options2 = options;
        boolean z7 = z3;
        boolean z8 = z4;
        PhotoThumbnailType photoThumbnailType2 = photoThumbnailType;
        Date date2 = date;
        boolean z9 = z2;
        String str3 = str2;
        return thumbnailViewModel.copy(str, workFileAttachment, str3, z, z9, photoThumbnailType2, date2, z7, z8, z6, options2);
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

    public final ThumbnailViewModel copy(String guid, WorkFileAttachment attachment, String label, boolean isEditable, boolean isClickable, PhotoThumbnailType type, Date createDateTime, boolean canCaptureNewPhoto, boolean noPhotoAvailable, boolean isImageResourceDisplayed, Options imageOptions) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ThumbnailViewModel(guid, attachment, label, isEditable, isClickable, type, createDateTime, canCaptureNewPhoto, noPhotoAvailable, isImageResourceDisplayed, imageOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThumbnailViewModel)) {
            return false;
        }
        ThumbnailViewModel thumbnailViewModel = (ThumbnailViewModel) other;
        return Intrinsics.areEqual(this.guid, thumbnailViewModel.guid) && Intrinsics.areEqual(this.attachment, thumbnailViewModel.attachment) && Intrinsics.areEqual(this.label, thumbnailViewModel.label) && this.isEditable == thumbnailViewModel.isEditable && this.isClickable == thumbnailViewModel.isClickable && Intrinsics.areEqual(this.type, thumbnailViewModel.type) && Intrinsics.areEqual(this.createDateTime, thumbnailViewModel.createDateTime) && this.canCaptureNewPhoto == thumbnailViewModel.canCaptureNewPhoto && this.noPhotoAvailable == thumbnailViewModel.noPhotoAvailable && this.isImageResourceDisplayed == thumbnailViewModel.isImageResourceDisplayed && Intrinsics.areEqual(this.imageOptions, thumbnailViewModel.imageOptions);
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
        return iHashCode4 + (options != null ? options.hashCode() : 0);
    }

    public String toString() {
        return "ThumbnailViewModel(guid=" + this.guid + ", attachment=" + this.attachment + ", label=" + this.label + ", isEditable=" + this.isEditable + ", isClickable=" + this.isClickable + ", type=" + this.type + ", createDateTime=" + this.createDateTime + ", canCaptureNewPhoto=" + this.canCaptureNewPhoto + ", noPhotoAvailable=" + this.noPhotoAvailable + ", isImageResourceDisplayed=" + this.isImageResourceDisplayed + ", imageOptions=" + this.imageOptions + ")";
    }

    public ThumbnailViewModel(String str, WorkFileAttachment workFileAttachment, String str2, boolean z, boolean z2, PhotoThumbnailType type, Date date, boolean z3, boolean z4, boolean z5, Options options) {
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

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ThumbnailViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bJ\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel$Factory;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "thumbnailType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "isEditable", "", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "attachment", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ThumbnailViewModel create(PhotoThumbnailType thumbnailType, boolean isEditable, Collection<? extends WorkFileAttachment> attachments) {
            Intrinsics.checkNotNullParameter(thumbnailType, "thumbnailType");
            WorkFileAttachment workFileAttachment = null;
            Object obj = null;
            if (attachments != null) {
                for (Object obj2 : attachments) {
                    if (((WorkFileAttachment) obj2).classification == thumbnailType.getClassificationType()) {
                        obj = obj2;
                        break;
                    }
                }
                workFileAttachment = (WorkFileAttachment) obj;
            }
            return create(thumbnailType, isEditable, workFileAttachment);
        }

        public static /* synthetic */ ThumbnailViewModel create$default(Companion companion, PhotoThumbnailType photoThumbnailType, boolean z, WorkFileAttachment workFileAttachment, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            return companion.create(photoThumbnailType, z, workFileAttachment);
        }

        public final ThumbnailViewModel create(PhotoThumbnailType thumbnailType, boolean isEditable, WorkFileAttachment attachment) {
            Intrinsics.checkNotNullParameter(thumbnailType, "thumbnailType");
            boolean zHasImage = Thumbnails.INSTANCE.hasImage(attachment);
            boolean zIsClickable = Thumbnails.INSTANCE.isClickable(isEditable, zHasImage);
            boolean zCanCaptureNewPhoto = Thumbnails.INSTANCE.canCaptureNewPhoto(isEditable, zHasImage);
            boolean zNoPhotoAvailable = Thumbnails.INSTANCE.noPhotoAvailable(isEditable, zHasImage);
            return new ThumbnailViewModel(Thumbnails.INSTANCE.guid(attachment), attachment, Thumbnails.INSTANCE.thumbnailDisplayLabel(attachment, thumbnailType.getClassificationType()), isEditable, zIsClickable, thumbnailType, attachment != null ? attachment.createDateTime : null, zCanCaptureNewPhoto, zNoPhotoAvailable, zHasImage, Thumbnails.INSTANCE.getDefaultImageOptions());
        }
    }
}
