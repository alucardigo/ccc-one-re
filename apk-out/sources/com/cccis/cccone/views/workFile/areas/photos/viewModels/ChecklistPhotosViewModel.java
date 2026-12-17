package com.cccis.cccone.views.workFile.areas.photos.viewModels;

import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.controls.NoPhotosModel;
import com.cccis.cccone.views.workFile.areas.photos.controls.PhotoGroup;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChecklistPhotosViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001%B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0007J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J-\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ChecklistPhotosViewModel;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotosCardViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "Lcom/cccis/cccone/views/workFile/areas/photos/controls/NoPhotosModel;", "isEditable", "", "thumbnailViewModels", "", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "<init>", "(ZLjava/util/List;Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "()Z", "getThumbnailViewModels", "()Ljava/util/List;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "titleStringRes", "", "getTitleStringRes", "()I", "noPhotosText", "", "getNoPhotosText", "()Ljava/lang/String;", "groups", "Lcom/cccis/cccone/views/workFile/areas/photos/controls/PhotoGroup;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChecklistPhotosViewModel implements PhotosCardViewModel, WorkfileCardTitleViewModel, NoPhotosModel {
    private final boolean isEditable;
    private final String noPhotosText;
    private final ResourceResolver resources;
    private final List<PhotoThumbnailViewModel> thumbnailViewModels;
    private final int titleStringRes;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChecklistPhotosViewModel copy$default(ChecklistPhotosViewModel checklistPhotosViewModel, boolean z, List list, ResourceResolver resourceResolver, int i, Object obj) {
        if ((i & 1) != 0) {
            z = checklistPhotosViewModel.isEditable;
        }
        if ((i & 2) != 0) {
            list = checklistPhotosViewModel.thumbnailViewModels;
        }
        if ((i & 4) != 0) {
            resourceResolver = checklistPhotosViewModel.resources;
        }
        return checklistPhotosViewModel.copy(z, list, resourceResolver);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    public final List<PhotoThumbnailViewModel> component2() {
        return this.thumbnailViewModels;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResourceResolver getResources() {
        return this.resources;
    }

    public final ChecklistPhotosViewModel copy(boolean isEditable, List<PhotoThumbnailViewModel> thumbnailViewModels, ResourceResolver resources) {
        Intrinsics.checkNotNullParameter(thumbnailViewModels, "thumbnailViewModels");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new ChecklistPhotosViewModel(isEditable, thumbnailViewModels, resources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChecklistPhotosViewModel)) {
            return false;
        }
        ChecklistPhotosViewModel checklistPhotosViewModel = (ChecklistPhotosViewModel) other;
        return this.isEditable == checklistPhotosViewModel.isEditable && Intrinsics.areEqual(this.thumbnailViewModels, checklistPhotosViewModel.thumbnailViewModels) && Intrinsics.areEqual(this.resources, checklistPhotosViewModel.resources);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isEditable) * 31) + this.thumbnailViewModels.hashCode()) * 31) + this.resources.hashCode();
    }

    public String toString() {
        return "ChecklistPhotosViewModel(isEditable=" + this.isEditable + ", thumbnailViewModels=" + this.thumbnailViewModels + ", resources=" + this.resources + ")";
    }

    public ChecklistPhotosViewModel(boolean z, List<PhotoThumbnailViewModel> thumbnailViewModels, ResourceResolver resources) {
        Intrinsics.checkNotNullParameter(thumbnailViewModels, "thumbnailViewModels");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.isEditable = z;
        this.thumbnailViewModels = thumbnailViewModels;
        this.resources = resources;
        this.titleStringRes = R.string.photosChecklistTitle;
        this.noPhotosText = getResources().getString(R.string.noPhotos);
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleIdViewModel, com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public /* bridge */ String getTitle() {
        return super.getTitle();
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public /* bridge */ boolean isMenuVisible() {
        return super.isMenuVisible();
    }

    @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardViewModel
    public boolean isEditable() {
        return this.isEditable;
    }

    @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardViewModel
    public List<PhotoThumbnailViewModel> getThumbnailViewModels() {
        return this.thumbnailViewModels;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleIdViewModel
    public ResourceResolver getResources() {
        return this.resources;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleIdViewModel
    public int getTitleStringRes() {
        return this.titleStringRes;
    }

    @Override // com.cccis.cccone.views.workFile.areas.photos.controls.NoPhotosModel
    public String getNoPhotosText() {
        return this.noPhotosText;
    }

    public final List<PhotoGroup> groups() {
        return PhotoGroup.INSTANCE.group(getThumbnailViewModels());
    }

    /* JADX INFO: compiled from: ChecklistPhotosViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ChecklistPhotosViewModel$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ChecklistPhotosViewModel;", "sharingType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "isEditable", "", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ChecklistPhotosViewModel create$default(Companion companion, PhotoSharingViewType photoSharingViewType, boolean z, List list, ResourceResolver resourceResolver, int i, Object obj) {
            if ((i & 4) != 0) {
                list = CollectionsKt.emptyList();
            }
            return companion.create(photoSharingViewType, z, list, resourceResolver);
        }

        public final ChecklistPhotosViewModel create(PhotoSharingViewType sharingType, boolean isEditable, List<? extends WorkFileAttachment> attachments, ResourceResolver resources) {
            Intrinsics.checkNotNullParameter(sharingType, "sharingType");
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            Intrinsics.checkNotNullParameter(resources, "resources");
            return new ChecklistPhotosViewModel(isEditable, PhotosCardViewModelKt.createChecklistThumbnailViewModels(attachments, sharingType, isEditable), resources);
        }
    }
}
