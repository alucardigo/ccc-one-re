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

/* JADX INFO: compiled from: AdditionalPhotosViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001(B-\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0007J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J7\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0019HÖ\u0081\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/AdditionalPhotosViewModel;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotosCardViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "Lcom/cccis/cccone/views/workFile/areas/photos/controls/NoPhotosModel;", "isEditable", "", "thumbnailViewModels", "", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "addFromLibraryButtonIsVisible", "<init>", "(ZLjava/util/List;Lcom/cccis/framework/core/android/tools/ResourceResolver;Z)V", "()Z", "getThumbnailViewModels", "()Ljava/util/List;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getAddFromLibraryButtonIsVisible", "titleStringRes", "", "getTitleStringRes", "()I", "noPhotosText", "", "getNoPhotosText", "()Ljava/lang/String;", "groups", "Lcom/cccis/cccone/views/workFile/areas/photos/controls/PhotoGroup;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdditionalPhotosViewModel implements PhotosCardViewModel, WorkfileCardTitleViewModel, NoPhotosModel {
    private final boolean addFromLibraryButtonIsVisible;
    private final boolean isEditable;
    private final String noPhotosText;
    private final ResourceResolver resources;
    private final List<PhotoThumbnailViewModel> thumbnailViewModels;
    private final int titleStringRes;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdditionalPhotosViewModel copy$default(AdditionalPhotosViewModel additionalPhotosViewModel, boolean z, List list, ResourceResolver resourceResolver, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = additionalPhotosViewModel.isEditable;
        }
        if ((i & 2) != 0) {
            list = additionalPhotosViewModel.thumbnailViewModels;
        }
        if ((i & 4) != 0) {
            resourceResolver = additionalPhotosViewModel.resources;
        }
        if ((i & 8) != 0) {
            z2 = additionalPhotosViewModel.addFromLibraryButtonIsVisible;
        }
        return additionalPhotosViewModel.copy(z, list, resourceResolver, z2);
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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAddFromLibraryButtonIsVisible() {
        return this.addFromLibraryButtonIsVisible;
    }

    public final AdditionalPhotosViewModel copy(boolean isEditable, List<PhotoThumbnailViewModel> thumbnailViewModels, ResourceResolver resources, boolean addFromLibraryButtonIsVisible) {
        Intrinsics.checkNotNullParameter(thumbnailViewModels, "thumbnailViewModels");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new AdditionalPhotosViewModel(isEditable, thumbnailViewModels, resources, addFromLibraryButtonIsVisible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalPhotosViewModel)) {
            return false;
        }
        AdditionalPhotosViewModel additionalPhotosViewModel = (AdditionalPhotosViewModel) other;
        return this.isEditable == additionalPhotosViewModel.isEditable && Intrinsics.areEqual(this.thumbnailViewModels, additionalPhotosViewModel.thumbnailViewModels) && Intrinsics.areEqual(this.resources, additionalPhotosViewModel.resources) && this.addFromLibraryButtonIsVisible == additionalPhotosViewModel.addFromLibraryButtonIsVisible;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isEditable) * 31) + this.thumbnailViewModels.hashCode()) * 31) + this.resources.hashCode()) * 31) + Boolean.hashCode(this.addFromLibraryButtonIsVisible);
    }

    public String toString() {
        return "AdditionalPhotosViewModel(isEditable=" + this.isEditable + ", thumbnailViewModels=" + this.thumbnailViewModels + ", resources=" + this.resources + ", addFromLibraryButtonIsVisible=" + this.addFromLibraryButtonIsVisible + ")";
    }

    public AdditionalPhotosViewModel(boolean z, List<PhotoThumbnailViewModel> thumbnailViewModels, ResourceResolver resources, boolean z2) {
        Intrinsics.checkNotNullParameter(thumbnailViewModels, "thumbnailViewModels");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.isEditable = z;
        this.thumbnailViewModels = thumbnailViewModels;
        this.resources = resources;
        this.addFromLibraryButtonIsVisible = z2;
        this.titleStringRes = R.string.photosAdditionalTitle;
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

    public final boolean getAddFromLibraryButtonIsVisible() {
        return this.addFromLibraryButtonIsVisible;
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

    /* JADX INFO: compiled from: AdditionalPhotosViewModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\t¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/AdditionalPhotosViewModel$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/AdditionalPhotosViewModel;", "sharingType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "isEditable", "", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "addFromLibraryButtonIsVisible", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AdditionalPhotosViewModel create$default(Companion companion, PhotoSharingViewType photoSharingViewType, boolean z, List list, ResourceResolver resourceResolver, boolean z2, int i, Object obj) {
            if ((i & 4) != 0) {
                list = CollectionsKt.emptyList();
            }
            return companion.create(photoSharingViewType, z, list, resourceResolver, z2);
        }

        public final AdditionalPhotosViewModel create(PhotoSharingViewType sharingType, boolean isEditable, List<? extends WorkFileAttachment> attachments, ResourceResolver resources, boolean addFromLibraryButtonIsVisible) {
            Intrinsics.checkNotNullParameter(sharingType, "sharingType");
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            Intrinsics.checkNotNullParameter(resources, "resources");
            return new AdditionalPhotosViewModel(isEditable, PhotosCardViewModelKt.createAdditionalThumbnailViewModels(attachments, sharingType, isEditable), resources, addFromLibraryButtonIsVisible);
        }
    }
}
