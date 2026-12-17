package com.cccis.cccone.views.workFile.areas.photos.viewModels;

import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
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

/* JADX INFO: compiled from: VehiclePhotosViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0001>B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J-\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u00108\u001a\u00020\u00032\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0083\u0004J\n\u0010;\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010<\u001a\u00020=HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0014\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001d\u0010\u0016R\u001b\u0010\u001f\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b \u0010\u0016R\u001b\u0010\"\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b#\u0010\u0016R\u001b\u0010%\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b&\u0010\u0016R\u001b\u0010(\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b)\u0010\u0016R\u001b\u0010+\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0018\u001a\u0004\b,\u0010\u0016R\u001b\u0010.\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0018\u001a\u0004\b/\u0010\u0016R\u001b\u00101\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u0018\u001a\u0004\b2\u0010\u0016¨\u0006?"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/VehiclePhotosViewModel;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotosCardViewModel;", "isEditable", "", "thumbnailViewModels", "", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "<init>", "(ZLjava/util/List;Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "()Z", "getThumbnailViewModels", "()Ljava/util/List;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "titleStringRes", "", "getTitleStringRes", "()I", "licensePlate", "getLicensePlate", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "licensePlate$delegate", "Lkotlin/Lazy;", "odometer", "getOdometer", "odometer$delegate", "vinNumber", "getVinNumber", "vinNumber$delegate", "exterior", "getExterior", "exterior$delegate", "interior", "getInterior", "interior$delegate", "oilChangeSticker", "getOilChangeSticker", "oilChangeSticker$delegate", "headRests", "getHeadRests", "headRests$delegate", "namePlate", "getNamePlate", "namePlate$delegate", "fuel", "getFuel", "fuel$delegate", "dashPlate", "getDashPlate", "dashPlate$delegate", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehiclePhotosViewModel implements PhotosCardViewModel {

    /* JADX INFO: renamed from: dashPlate$delegate, reason: from kotlin metadata */
    private final Lazy dashPlate;

    /* JADX INFO: renamed from: exterior$delegate, reason: from kotlin metadata */
    private final Lazy exterior;

    /* JADX INFO: renamed from: fuel$delegate, reason: from kotlin metadata */
    private final Lazy fuel;

    /* JADX INFO: renamed from: headRests$delegate, reason: from kotlin metadata */
    private final Lazy headRests;

    /* JADX INFO: renamed from: interior$delegate, reason: from kotlin metadata */
    private final Lazy interior;
    private final boolean isEditable;

    /* JADX INFO: renamed from: licensePlate$delegate, reason: from kotlin metadata */
    private final Lazy licensePlate;

    /* JADX INFO: renamed from: namePlate$delegate, reason: from kotlin metadata */
    private final Lazy namePlate;

    /* JADX INFO: renamed from: odometer$delegate, reason: from kotlin metadata */
    private final Lazy odometer;

    /* JADX INFO: renamed from: oilChangeSticker$delegate, reason: from kotlin metadata */
    private final Lazy oilChangeSticker;
    private final ResourceResolver resources;
    private final List<PhotoThumbnailViewModel> thumbnailViewModels;
    private final int titleStringRes;

    /* JADX INFO: renamed from: vinNumber$delegate, reason: from kotlin metadata */
    private final Lazy vinNumber;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<PhotoThumbnailType> thumbnailTypes = CollectionsKt.listOf((Object[]) new PhotoThumbnailType.Vehicle[]{new PhotoThumbnailType.Vehicle(AttachmentClassificationType.LicensePlate), new PhotoThumbnailType.Vehicle(AttachmentClassificationType.Odometer), new PhotoThumbnailType.Vehicle(AttachmentClassificationType.VinNumber), new PhotoThumbnailType.Vehicle(AttachmentClassificationType.Exterior), new PhotoThumbnailType.Vehicle(AttachmentClassificationType.Interior), new PhotoThumbnailType.Vehicle(AttachmentClassificationType.OilChangeSticker), new PhotoThumbnailType.Vehicle(AttachmentClassificationType.HeadRests), new PhotoThumbnailType.Vehicle(AttachmentClassificationType.NamePlate), new PhotoThumbnailType.Vehicle(AttachmentClassificationType.Fuel), new PhotoThumbnailType.Vehicle(AttachmentClassificationType.DashPlate)});

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VehiclePhotosViewModel copy$default(VehiclePhotosViewModel vehiclePhotosViewModel, boolean z, List list, ResourceResolver resourceResolver, int i, Object obj) {
        if ((i & 1) != 0) {
            z = vehiclePhotosViewModel.isEditable;
        }
        if ((i & 2) != 0) {
            list = vehiclePhotosViewModel.thumbnailViewModels;
        }
        if ((i & 4) != 0) {
            resourceResolver = vehiclePhotosViewModel.resources;
        }
        return vehiclePhotosViewModel.copy(z, list, resourceResolver);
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

    public final VehiclePhotosViewModel copy(boolean isEditable, List<PhotoThumbnailViewModel> thumbnailViewModels, ResourceResolver resources) {
        Intrinsics.checkNotNullParameter(thumbnailViewModels, "thumbnailViewModels");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new VehiclePhotosViewModel(isEditable, thumbnailViewModels, resources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehiclePhotosViewModel)) {
            return false;
        }
        VehiclePhotosViewModel vehiclePhotosViewModel = (VehiclePhotosViewModel) other;
        return this.isEditable == vehiclePhotosViewModel.isEditable && Intrinsics.areEqual(this.thumbnailViewModels, vehiclePhotosViewModel.thumbnailViewModels) && Intrinsics.areEqual(this.resources, vehiclePhotosViewModel.resources);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isEditable) * 31) + this.thumbnailViewModels.hashCode()) * 31) + this.resources.hashCode();
    }

    public String toString() {
        return "VehiclePhotosViewModel(isEditable=" + this.isEditable + ", thumbnailViewModels=" + this.thumbnailViewModels + ", resources=" + this.resources + ")";
    }

    public VehiclePhotosViewModel(boolean z, List<PhotoThumbnailViewModel> thumbnailViewModels, ResourceResolver resources) {
        Intrinsics.checkNotNullParameter(thumbnailViewModels, "thumbnailViewModels");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.isEditable = z;
        this.thumbnailViewModels = thumbnailViewModels;
        this.resources = resources;
        this.titleStringRes = R.string.photosVehicleTitle;
        this.licensePlate = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehiclePhotosViewModel.licensePlate_delegate$lambda$0(this.f$0);
            }
        });
        this.odometer = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehiclePhotosViewModel.odometer_delegate$lambda$0(this.f$0);
            }
        });
        this.vinNumber = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehiclePhotosViewModel.vinNumber_delegate$lambda$0(this.f$0);
            }
        });
        this.exterior = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehiclePhotosViewModel.exterior_delegate$lambda$0(this.f$0);
            }
        });
        this.interior = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehiclePhotosViewModel.interior_delegate$lambda$0(this.f$0);
            }
        });
        this.oilChangeSticker = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehiclePhotosViewModel.oilChangeSticker_delegate$lambda$0(this.f$0);
            }
        });
        this.headRests = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehiclePhotosViewModel.headRests_delegate$lambda$0(this.f$0);
            }
        });
        this.namePlate = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehiclePhotosViewModel.namePlate_delegate$lambda$0(this.f$0);
            }
        });
        this.fuel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehiclePhotosViewModel.fuel_delegate$lambda$0(this.f$0);
            }
        });
        this.dashPlate = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehiclePhotosViewModel.dashPlate_delegate$lambda$0(this.f$0);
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

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleIdViewModel
    public int getTitleStringRes() {
        return this.titleStringRes;
    }

    /* JADX INFO: compiled from: VehiclePhotosViewModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/VehiclePhotosViewModel$Companion;", "", "<init>", "()V", "thumbnailTypes", "", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "create", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/VehiclePhotosViewModel;", "sharingType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "isEditable", "", "attachments", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "enablePhotoCountBadge", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ VehiclePhotosViewModel create$default(Companion companion, PhotoSharingViewType photoSharingViewType, boolean z, List list, ResourceResolver resourceResolver, boolean z2, int i, Object obj) {
            if ((i & 4) != 0) {
                list = CollectionsKt.emptyList();
            }
            List list2 = list;
            if ((i & 16) != 0) {
                z2 = false;
            }
            return companion.create(photoSharingViewType, z, list2, resourceResolver, z2);
        }

        public final VehiclePhotosViewModel create(PhotoSharingViewType sharingType, boolean isEditable, List<? extends WorkFileAttachment> attachments, ResourceResolver resources, boolean enablePhotoCountBadge) {
            Intrinsics.checkNotNullParameter(sharingType, "sharingType");
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            Intrinsics.checkNotNullParameter(resources, "resources");
            return new VehiclePhotosViewModel(isEditable, PhotosCardViewModelKt.createThumbnailViewModels(VehiclePhotosViewModel.thumbnailTypes, attachments, sharingType, isEditable, enablePhotoCountBadge), resources);
        }
    }

    static final PhotoThumbnailViewModel licensePlate_delegate$lambda$0(VehiclePhotosViewModel vehiclePhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : vehiclePhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.LicensePlate) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getLicensePlate() {
        return (PhotoThumbnailViewModel) this.licensePlate.getValue();
    }

    static final PhotoThumbnailViewModel odometer_delegate$lambda$0(VehiclePhotosViewModel vehiclePhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : vehiclePhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.Odometer) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getOdometer() {
        return (PhotoThumbnailViewModel) this.odometer.getValue();
    }

    static final PhotoThumbnailViewModel vinNumber_delegate$lambda$0(VehiclePhotosViewModel vehiclePhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : vehiclePhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.VinNumber) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getVinNumber() {
        return (PhotoThumbnailViewModel) this.vinNumber.getValue();
    }

    static final PhotoThumbnailViewModel exterior_delegate$lambda$0(VehiclePhotosViewModel vehiclePhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : vehiclePhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.Exterior) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getExterior() {
        return (PhotoThumbnailViewModel) this.exterior.getValue();
    }

    static final PhotoThumbnailViewModel interior_delegate$lambda$0(VehiclePhotosViewModel vehiclePhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : vehiclePhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.Interior) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getInterior() {
        return (PhotoThumbnailViewModel) this.interior.getValue();
    }

    static final PhotoThumbnailViewModel oilChangeSticker_delegate$lambda$0(VehiclePhotosViewModel vehiclePhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : vehiclePhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.OilChangeSticker) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getOilChangeSticker() {
        return (PhotoThumbnailViewModel) this.oilChangeSticker.getValue();
    }

    static final PhotoThumbnailViewModel headRests_delegate$lambda$0(VehiclePhotosViewModel vehiclePhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : vehiclePhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.HeadRests) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getHeadRests() {
        return (PhotoThumbnailViewModel) this.headRests.getValue();
    }

    static final PhotoThumbnailViewModel namePlate_delegate$lambda$0(VehiclePhotosViewModel vehiclePhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : vehiclePhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.NamePlate) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getNamePlate() {
        return (PhotoThumbnailViewModel) this.namePlate.getValue();
    }

    static final PhotoThumbnailViewModel fuel_delegate$lambda$0(VehiclePhotosViewModel vehiclePhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : vehiclePhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.Fuel) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getFuel() {
        return (PhotoThumbnailViewModel) this.fuel.getValue();
    }

    static final PhotoThumbnailViewModel dashPlate_delegate$lambda$0(VehiclePhotosViewModel vehiclePhotosViewModel) {
        for (PhotoThumbnailViewModel photoThumbnailViewModel : vehiclePhotosViewModel.getThumbnailViewModels()) {
            if (photoThumbnailViewModel.getType().getClassificationType() == AttachmentClassificationType.DashPlate) {
                return photoThumbnailViewModel;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final PhotoThumbnailViewModel getDashPlate() {
        return (PhotoThumbnailViewModel) this.dashPlate.getValue();
    }
}
