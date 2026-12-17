package com.cccis.cccone.views.workFile.areas.photos.viewModels;

import android.graphics.drawable.Drawable;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.vehicle.VehicleCommonKt;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import com.cccis.framework.core.android.tools.ResourceResolver;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExteriorPhotosViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0001LB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010C\u001a\u00020\bHÆ\u0003J\t\u0010D\u001a\u00020\nHÆ\u0003J7\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010F\u001a\u00020\u00032\b\u0010G\u001a\u0004\u0018\u00010HHÖ\u0083\u0004J\n\u0010I\u001a\u00020\nHÖ\u0081\u0004J\n\u0010J\u001a\u00020KHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b!\u0010\u001eR\u001b\u0010#\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b$\u0010\u001eR\u001b\u0010&\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001b\u001a\u0004\b'\u0010\u001eR\u001b\u0010)\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u001b\u001a\u0004\b*\u0010\u001eR\u001b\u0010,\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001b\u001a\u0004\b-\u0010\u001eR\u001b\u0010/\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u001b\u001a\u0004\b0\u0010\u001eR\u001b\u00102\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u001b\u001a\u0004\b3\u0010\u001eR\u001b\u00105\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u001b\u001a\u0004\b6\u0010\u001eR\u001b\u00108\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u001b\u001a\u0004\b9\u0010\u001eR\u001b\u0010;\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u001b\u001a\u0004\b<\u0010\u001eR\u001b\u0010>\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\u001b\u001a\u0004\b?\u0010\u001e¨\u0006M"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ExteriorPhotosViewModel;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotosCardViewModel;", "isEditable", "", "thumbnailViewModels", "", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "poiVehicleImage", "", "<init>", "(ZLjava/util/List;Lcom/cccis/framework/core/android/tools/ResourceResolver;I)V", "()Z", "getThumbnailViewModels", "()Ljava/util/List;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getPoiVehicleImage", "()I", "titleStringRes", "getTitleStringRes", "vehicleImageDrawable", "Landroid/graphics/drawable/Drawable;", "getVehicleImageDrawable", "()Landroid/graphics/drawable/Drawable;", "vehicleImageDrawable$delegate", "Lkotlin/Lazy;", "leftFront", "getLeftFront", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "leftFront$delegate", "front", "getFront", "front$delegate", "rightFront", "getRightFront", "rightFront$delegate", "leftFender", "getLeftFender", "leftFender$delegate", "rightFender", "getRightFender", "rightFender$delegate", "leftSide", "getLeftSide", "leftSide$delegate", "rightSide", "getRightSide", "rightSide$delegate", "leftQuarterPanel", "getLeftQuarterPanel", "leftQuarterPanel$delegate", "rightQuarterPanel", "getRightQuarterPanel", "rightQuarterPanel$delegate", "leftRear", "getLeftRear", "leftRear$delegate", "rear", "getRear", "rear$delegate", "rightRear", "getRightRear", "rightRear$delegate", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExteriorPhotosViewModel implements PhotosCardViewModel {

    /* JADX INFO: renamed from: front$delegate, reason: from kotlin metadata */
    private final Lazy front;
    private final boolean isEditable;

    /* JADX INFO: renamed from: leftFender$delegate, reason: from kotlin metadata */
    private final Lazy leftFender;

    /* JADX INFO: renamed from: leftFront$delegate, reason: from kotlin metadata */
    private final Lazy leftFront;

    /* JADX INFO: renamed from: leftQuarterPanel$delegate, reason: from kotlin metadata */
    private final Lazy leftQuarterPanel;

    /* JADX INFO: renamed from: leftRear$delegate, reason: from kotlin metadata */
    private final Lazy leftRear;

    /* JADX INFO: renamed from: leftSide$delegate, reason: from kotlin metadata */
    private final Lazy leftSide;
    private final int poiVehicleImage;

    /* JADX INFO: renamed from: rear$delegate, reason: from kotlin metadata */
    private final Lazy rear;
    private final ResourceResolver resources;

    /* JADX INFO: renamed from: rightFender$delegate, reason: from kotlin metadata */
    private final Lazy rightFender;

    /* JADX INFO: renamed from: rightFront$delegate, reason: from kotlin metadata */
    private final Lazy rightFront;

    /* JADX INFO: renamed from: rightQuarterPanel$delegate, reason: from kotlin metadata */
    private final Lazy rightQuarterPanel;

    /* JADX INFO: renamed from: rightRear$delegate, reason: from kotlin metadata */
    private final Lazy rightRear;

    /* JADX INFO: renamed from: rightSide$delegate, reason: from kotlin metadata */
    private final Lazy rightSide;
    private final List<PhotoThumbnailViewModel> thumbnailViewModels;
    private final int titleStringRes;

    /* JADX INFO: renamed from: vehicleImageDrawable$delegate, reason: from kotlin metadata */
    private final Lazy vehicleImageDrawable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<PhotoThumbnailType> thumbnailTypes = CollectionsKt.listOf((Object[]) new PhotoThumbnailType.Exterior[]{new PhotoThumbnailType.Exterior(AttachmentClassificationType.LeftFront), new PhotoThumbnailType.Exterior(AttachmentClassificationType.Front), new PhotoThumbnailType.Exterior(AttachmentClassificationType.RightFront), new PhotoThumbnailType.Exterior(AttachmentClassificationType.LeftFender), new PhotoThumbnailType.Exterior(AttachmentClassificationType.RightFender), new PhotoThumbnailType.Exterior(AttachmentClassificationType.LeftSide), new PhotoThumbnailType.Exterior(AttachmentClassificationType.RightSide), new PhotoThumbnailType.Exterior(AttachmentClassificationType.LeftQuarterPanel), new PhotoThumbnailType.Exterior(AttachmentClassificationType.RightQuarterPanel), new PhotoThumbnailType.Exterior(AttachmentClassificationType.LeftRear), new PhotoThumbnailType.Exterior(AttachmentClassificationType.Rear), new PhotoThumbnailType.Exterior(AttachmentClassificationType.RightRear)});

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExteriorPhotosViewModel copy$default(ExteriorPhotosViewModel exteriorPhotosViewModel, boolean z, List list, ResourceResolver resourceResolver, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = exteriorPhotosViewModel.isEditable;
        }
        if ((i2 & 2) != 0) {
            list = exteriorPhotosViewModel.thumbnailViewModels;
        }
        if ((i2 & 4) != 0) {
            resourceResolver = exteriorPhotosViewModel.resources;
        }
        if ((i2 & 8) != 0) {
            i = exteriorPhotosViewModel.poiVehicleImage;
        }
        return exteriorPhotosViewModel.copy(z, list, resourceResolver, i);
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
    public final int getPoiVehicleImage() {
        return this.poiVehicleImage;
    }

    public final ExteriorPhotosViewModel copy(boolean isEditable, List<PhotoThumbnailViewModel> thumbnailViewModels, ResourceResolver resources, int poiVehicleImage) {
        Intrinsics.checkNotNullParameter(thumbnailViewModels, "thumbnailViewModels");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new ExteriorPhotosViewModel(isEditable, thumbnailViewModels, resources, poiVehicleImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExteriorPhotosViewModel)) {
            return false;
        }
        ExteriorPhotosViewModel exteriorPhotosViewModel = (ExteriorPhotosViewModel) other;
        return this.isEditable == exteriorPhotosViewModel.isEditable && Intrinsics.areEqual(this.thumbnailViewModels, exteriorPhotosViewModel.thumbnailViewModels) && Intrinsics.areEqual(this.resources, exteriorPhotosViewModel.resources) && this.poiVehicleImage == exteriorPhotosViewModel.poiVehicleImage;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isEditable) * 31) + this.thumbnailViewModels.hashCode()) * 31) + this.resources.hashCode()) * 31) + Integer.hashCode(this.poiVehicleImage);
    }

    public String toString() {
        return "ExteriorPhotosViewModel(isEditable=" + this.isEditable + ", thumbnailViewModels=" + this.thumbnailViewModels + ", resources=" + this.resources + ", poiVehicleImage=" + this.poiVehicleImage + ")";
    }

    public ExteriorPhotosViewModel(boolean z, List<PhotoThumbnailViewModel> thumbnailViewModels, ResourceResolver resources, int i) {
        Intrinsics.checkNotNullParameter(thumbnailViewModels, "thumbnailViewModels");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.isEditable = z;
        this.thumbnailViewModels = thumbnailViewModels;
        this.resources = resources;
        this.poiVehicleImage = i;
        this.titleStringRes = R.string.photosExteriorTitle;
        this.vehicleImageDrawable = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ExteriorPhotosViewModel exteriorPhotosViewModel = this.f$0;
                return exteriorPhotosViewModel.getResources().getDrawable(exteriorPhotosViewModel.poiVehicleImage);
            }
        });
        this.leftFront = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExteriorPhotosViewModel.leftFront_delegate$lambda$0(this.f$0);
            }
        });
        this.front = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExteriorPhotosViewModel.front_delegate$lambda$0(this.f$0);
            }
        });
        this.rightFront = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExteriorPhotosViewModel.rightFront_delegate$lambda$0(this.f$0);
            }
        });
        this.leftFender = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExteriorPhotosViewModel.leftFender_delegate$lambda$0(this.f$0);
            }
        });
        this.rightFender = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExteriorPhotosViewModel.rightFender_delegate$lambda$0(this.f$0);
            }
        });
        this.leftSide = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExteriorPhotosViewModel.leftSide_delegate$lambda$0(this.f$0);
            }
        });
        this.rightSide = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExteriorPhotosViewModel.rightSide_delegate$lambda$0(this.f$0);
            }
        });
        this.leftQuarterPanel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExteriorPhotosViewModel.leftQuarterPanel_delegate$lambda$0(this.f$0);
            }
        });
        this.rightQuarterPanel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExteriorPhotosViewModel.rightQuarterPanel_delegate$lambda$0(this.f$0);
            }
        });
        this.leftRear = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExteriorPhotosViewModel.leftRear_delegate$lambda$0(this.f$0);
            }
        });
        this.rear = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExteriorPhotosViewModel.rear_delegate$lambda$0(this.f$0);
            }
        });
        this.rightRear = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExteriorPhotosViewModel.rightRear_delegate$lambda$0(this.f$0);
            }
        });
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

    public final int getPoiVehicleImage() {
        return this.poiVehicleImage;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleIdViewModel
    public int getTitleStringRes() {
        return this.titleStringRes;
    }

    public final Drawable getVehicleImageDrawable() {
        return (Drawable) this.vehicleImageDrawable.getValue();
    }

    /* JADX INFO: compiled from: ExteriorPhotosViewModel.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ExteriorPhotosViewModel$Companion;", "", "<init>", "()V", "thumbnailTypes", "", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "create", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ExteriorPhotosViewModel;", "sharingType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "isEditable", "", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "attachments", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "enablePhotoCountBadge", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ExteriorPhotosViewModel create$default(Companion companion, PhotoSharingViewType photoSharingViewType, boolean z, ImmutableVehicle immutableVehicle, List list, ResourceResolver resourceResolver, boolean z2, int i, Object obj) {
            if ((i & 8) != 0) {
                list = CollectionsKt.emptyList();
            }
            List list2 = list;
            if ((i & 32) != 0) {
                z2 = false;
            }
            return companion.create(photoSharingViewType, z, immutableVehicle, list2, resourceResolver, z2);
        }

        public final ExteriorPhotosViewModel create(PhotoSharingViewType sharingType, boolean isEditable, ImmutableVehicle vehicle, List<? extends WorkFileAttachment> attachments, ResourceResolver resources, boolean enablePhotoCountBadge) {
            Intrinsics.checkNotNullParameter(sharingType, "sharingType");
            Intrinsics.checkNotNullParameter(vehicle, "vehicle");
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            Intrinsics.checkNotNullParameter(resources, "resources");
            return new ExteriorPhotosViewModel(isEditable, PhotosCardViewModelKt.createThumbnailViewModels(ExteriorPhotosViewModel.thumbnailTypes, attachments, sharingType, isEditable, enablePhotoCountBadge), resources, VehicleCommonKt.poiImageResId(vehicle));
        }
    }

    static final PhotoThumbnailViewModel leftFront_delegate$lambda$0(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : exteriorPhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.LeftFront) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getLeftFront() {
        return (PhotoThumbnailViewModel) this.leftFront.getValue();
    }

    static final PhotoThumbnailViewModel front_delegate$lambda$0(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : exteriorPhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.Front) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getFront() {
        return (PhotoThumbnailViewModel) this.front.getValue();
    }

    static final PhotoThumbnailViewModel rightFront_delegate$lambda$0(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : exteriorPhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.RightFront) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getRightFront() {
        return (PhotoThumbnailViewModel) this.rightFront.getValue();
    }

    static final PhotoThumbnailViewModel leftFender_delegate$lambda$0(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : exteriorPhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.LeftFender) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getLeftFender() {
        return (PhotoThumbnailViewModel) this.leftFender.getValue();
    }

    static final PhotoThumbnailViewModel rightFender_delegate$lambda$0(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : exteriorPhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.RightFender) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getRightFender() {
        return (PhotoThumbnailViewModel) this.rightFender.getValue();
    }

    static final PhotoThumbnailViewModel leftSide_delegate$lambda$0(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : exteriorPhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.LeftSide) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getLeftSide() {
        return (PhotoThumbnailViewModel) this.leftSide.getValue();
    }

    static final PhotoThumbnailViewModel rightSide_delegate$lambda$0(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : exteriorPhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.RightSide) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getRightSide() {
        return (PhotoThumbnailViewModel) this.rightSide.getValue();
    }

    static final PhotoThumbnailViewModel leftQuarterPanel_delegate$lambda$0(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : exteriorPhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.LeftQuarterPanel) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getLeftQuarterPanel() {
        return (PhotoThumbnailViewModel) this.leftQuarterPanel.getValue();
    }

    static final PhotoThumbnailViewModel rightQuarterPanel_delegate$lambda$0(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : exteriorPhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.RightQuarterPanel) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getRightQuarterPanel() {
        return (PhotoThumbnailViewModel) this.rightQuarterPanel.getValue();
    }

    static final PhotoThumbnailViewModel leftRear_delegate$lambda$0(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : exteriorPhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.LeftRear) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getLeftRear() {
        return (PhotoThumbnailViewModel) this.leftRear.getValue();
    }

    static final PhotoThumbnailViewModel rear_delegate$lambda$0(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : exteriorPhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.Rear) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getRear() {
        return (PhotoThumbnailViewModel) this.rear.getValue();
    }

    static final PhotoThumbnailViewModel rightRear_delegate$lambda$0(ExteriorPhotosViewModel exteriorPhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : exteriorPhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.RightRear) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getRightRear() {
        return (PhotoThumbnailViewModel) this.rightRear.getValue();
    }
}
