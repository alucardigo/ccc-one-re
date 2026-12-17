package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoSharingType;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoSharingViewType;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.imaging.ScaleType;
import com.cccis.framework.core.android.objectModel.Resource;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IThumbnailModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0013J\u0018\u0010\u001c\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0017\u001a\u00020\u0018J*\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\r2\u0006\u0010 \u001a\u00020!R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\""}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/Thumbnails;", "", "<init>", "()V", "thumbnailPlaceholder", "", "getThumbnailPlaceholder", "()I", "defaultImageOptions", "Lcom/cccis/framework/core/android/imaging/Options;", "getDefaultImageOptions", "()Lcom/cccis/framework/core/android/imaging/Options;", "thumbnailDisplayLabel", "", "attachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "classificationType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "hasImage", "", "isClickable", "isEditable", "canCaptureNewPhoto", "sharingType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "noPhotoAvailable", "sharingEditMode", "guid", "sharingTypeEnabled", "generateImageResource", "Lcom/cccis/framework/core/android/objectModel/Resource;", "isImageResourceDisplayed", "attachmentResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Thumbnails {
    public static final Thumbnails INSTANCE = new Thumbnails();
    private static final int thumbnailPlaceholder = R.drawable.ic_camera_no_photo;
    private static final Options defaultImageOptions = new Options(ScaleType.CenterCrop.INSTANCE, null, null, 6, null);
    public static final int $stable = 8;

    public final boolean canCaptureNewPhoto(boolean isEditable, boolean hasImage) {
        return !hasImage && isEditable;
    }

    public final boolean hasImage(WorkFileAttachment attachment) {
        return attachment != null;
    }

    public final boolean isClickable(boolean isEditable, boolean hasImage) {
        return isEditable || hasImage;
    }

    public final boolean noPhotoAvailable(boolean isEditable, boolean hasImage) {
        return (hasImage || isEditable) ? false : true;
    }

    public final boolean noPhotoAvailable(boolean isEditable, boolean hasImage, boolean sharingEditMode) {
        if (hasImage) {
            return false;
        }
        return sharingEditMode || !isEditable;
    }

    private Thumbnails() {
    }

    public final int getThumbnailPlaceholder() {
        return thumbnailPlaceholder;
    }

    public final Options getDefaultImageOptions() {
        return defaultImageOptions;
    }

    public final String thumbnailDisplayLabel(WorkFileAttachment attachment, AttachmentClassificationType classificationType) {
        if (AttachmentClassificationType.INSTANCE.isNullOrUndefinedType(classificationType)) {
            if (attachment != null) {
                return attachment.label;
            }
            return null;
        }
        if (classificationType != null) {
            return classificationType.getDisplayLabel();
        }
        return null;
    }

    public final boolean canCaptureNewPhoto(boolean isEditable, boolean hasImage, PhotoSharingViewType sharingType) {
        Intrinsics.checkNotNullParameter(sharingType, "sharingType");
        return !hasImage && Intrinsics.areEqual(sharingType, PhotoSharingType.All.INSTANCE) && isEditable;
    }

    public final String guid(WorkFileAttachment attachment) {
        if (attachment != null) {
            return attachment.guid;
        }
        return null;
    }

    public final boolean sharingEditMode(PhotoSharingViewType sharingType, boolean isEditable) {
        Intrinsics.checkNotNullParameter(sharingType, "sharingType");
        return !Intrinsics.areEqual(sharingType, PhotoSharingType.All.INSTANCE) && isEditable;
    }

    public final boolean sharingTypeEnabled(WorkFileAttachment attachment, PhotoSharingViewType sharingType) {
        Intrinsics.checkNotNullParameter(sharingType, "sharingType");
        if (attachment == null) {
            return false;
        }
        if (Intrinsics.areEqual(sharingType, PhotoSharingType.Customer.INSTANCE)) {
            return attachment.isVisibleCustomer();
        }
        if (Intrinsics.areEqual(sharingType, PhotoSharingType.Insurance.INSTANCE)) {
            return attachment.isVisibleInsurance();
        }
        return false;
    }

    public final Resource generateImageResource(boolean isEditable, boolean isImageResourceDisplayed, String guid, AttachmentResourceResolver attachmentResolver) {
        Intrinsics.checkNotNullParameter(attachmentResolver, "attachmentResolver");
        Resource resourceForGuid$default = (!isImageResourceDisplayed || guid == null) ? null : AttachmentResourceResolver.getResourceForGuid$default(attachmentResolver, guid, true, false, 4, null);
        return (resourceForGuid$default == null && isEditable) ? new Resource.Platform.Id(thumbnailPlaceholder) : resourceForGuid$default;
    }
}
