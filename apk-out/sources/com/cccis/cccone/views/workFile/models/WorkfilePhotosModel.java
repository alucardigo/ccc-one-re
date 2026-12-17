package com.cccis.cccone.views.workFile.models;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.AdditionalPhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.ChecklistPhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.DamagePhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.FastPhotoViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoSharingType;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoSharingViewType;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotosModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\tHÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\fHÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003JY\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0014\u0010I\u001a\u00020\u00052\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010K\u001a\u00020LHÖ\u0081\u0004J\n\u0010M\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0012R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\u001cX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012R\u0011\u0010!\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u0019¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0012R\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010,\u001a\u0004\u0018\u00010-¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u00100\u001a\u000201¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u00104\u001a\u000205¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u00108\u001a\u0004\u0018\u000109¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010<\u001a\u00020=¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?¨\u0006N"}, d2 = {"Lcom/cccis/cccone/views/workFile/models/WorkfilePhotosModel;", "", "workfile", "Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "isEditable", "", "isCarwiseEnabled", "isCommunicating", "sharingViewType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "hasChecklistFeature", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "isFusionAIEnabled", "<init>", "(Lcom/cccis/cccone/views/workFile/models/WorkFileModel;ZZZLcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;ZLcom/cccis/framework/core/android/tools/ResourceResolver;Z)V", "getWorkfile", "()Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "()Z", "getSharingViewType", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "getHasChecklistFeature", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "addPhotosText", "", "getAddPhotosText", "()Ljava/lang/String;", "addPhotoButtonIsVisible", "getAddPhotoButtonIsVisible", "addFromLibraryButtonIsVisible", "getAddFromLibraryButtonIsVisible", "supportedSharingTypes", "getSupportedSharingTypes", "()Ljava/util/List;", "showSharingFilter", "getShowSharingFilter", "fast360", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/FastPhotoViewModel;", "getFast360", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/FastPhotoViewModel;", "exterior", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ExteriorPhotosViewModel;", "getExterior", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ExteriorPhotosViewModel;", "damage", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/DamagePhotosViewModel;", "getDamage", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/DamagePhotosViewModel;", "vehicle", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/VehiclePhotosViewModel;", "getVehicle", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/VehiclePhotosViewModel;", "checklist", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ChecklistPhotosViewModel;", "getChecklist", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ChecklistPhotosViewModel;", "additional", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/AdditionalPhotosViewModel;", "getAdditional", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/AdditionalPhotosViewModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfilePhotosModel {
    public static final int $stable = 8;
    private final boolean addFromLibraryButtonIsVisible;
    private final boolean addPhotoButtonIsVisible;
    private final String addPhotosText;
    private final AdditionalPhotosViewModel additional;
    private final List<WorkFileAttachment> attachments;
    private final ChecklistPhotosViewModel checklist;
    private final DamagePhotosViewModel damage;
    private final ExteriorPhotosViewModel exterior;
    private final FastPhotoViewModel fast360;
    private final boolean hasChecklistFeature;
    private final boolean isCarwiseEnabled;
    private final boolean isCommunicating;
    private final boolean isEditable;
    private final boolean isFusionAIEnabled;
    private final ResourceResolver resources;
    private final PhotoSharingViewType sharingViewType;
    private final boolean showSharingFilter;
    private final List<PhotoSharingViewType> supportedSharingTypes;
    private final VehiclePhotosViewModel vehicle;
    private final WorkFileModel workfile;

    public static /* synthetic */ WorkfilePhotosModel copy$default(WorkfilePhotosModel workfilePhotosModel, WorkFileModel workFileModel, boolean z, boolean z2, boolean z3, PhotoSharingViewType photoSharingViewType, boolean z4, ResourceResolver resourceResolver, boolean z5, int i, Object obj) {
        if ((i & 1) != 0) {
            workFileModel = workfilePhotosModel.workfile;
        }
        if ((i & 2) != 0) {
            z = workfilePhotosModel.isEditable;
        }
        if ((i & 4) != 0) {
            z2 = workfilePhotosModel.isCarwiseEnabled;
        }
        if ((i & 8) != 0) {
            z3 = workfilePhotosModel.isCommunicating;
        }
        if ((i & 16) != 0) {
            photoSharingViewType = workfilePhotosModel.sharingViewType;
        }
        if ((i & 32) != 0) {
            z4 = workfilePhotosModel.hasChecklistFeature;
        }
        if ((i & 64) != 0) {
            resourceResolver = workfilePhotosModel.resources;
        }
        if ((i & 128) != 0) {
            z5 = workfilePhotosModel.isFusionAIEnabled;
        }
        ResourceResolver resourceResolver2 = resourceResolver;
        boolean z6 = z5;
        PhotoSharingViewType photoSharingViewType2 = photoSharingViewType;
        boolean z7 = z4;
        return workfilePhotosModel.copy(workFileModel, z, z2, z3, photoSharingViewType2, z7, resourceResolver2, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkFileModel getWorkfile() {
        return this.workfile;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsCarwiseEnabled() {
        return this.isCarwiseEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsCommunicating() {
        return this.isCommunicating;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PhotoSharingViewType getSharingViewType() {
        return this.sharingViewType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHasChecklistFeature() {
        return this.hasChecklistFeature;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ResourceResolver getResources() {
        return this.resources;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsFusionAIEnabled() {
        return this.isFusionAIEnabled;
    }

    public final WorkfilePhotosModel copy(WorkFileModel workfile, boolean isEditable, boolean isCarwiseEnabled, boolean isCommunicating, PhotoSharingViewType sharingViewType, boolean hasChecklistFeature, ResourceResolver resources, boolean isFusionAIEnabled) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(sharingViewType, "sharingViewType");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new WorkfilePhotosModel(workfile, isEditable, isCarwiseEnabled, isCommunicating, sharingViewType, hasChecklistFeature, resources, isFusionAIEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfilePhotosModel)) {
            return false;
        }
        WorkfilePhotosModel workfilePhotosModel = (WorkfilePhotosModel) other;
        return Intrinsics.areEqual(this.workfile, workfilePhotosModel.workfile) && this.isEditable == workfilePhotosModel.isEditable && this.isCarwiseEnabled == workfilePhotosModel.isCarwiseEnabled && this.isCommunicating == workfilePhotosModel.isCommunicating && Intrinsics.areEqual(this.sharingViewType, workfilePhotosModel.sharingViewType) && this.hasChecklistFeature == workfilePhotosModel.hasChecklistFeature && Intrinsics.areEqual(this.resources, workfilePhotosModel.resources) && this.isFusionAIEnabled == workfilePhotosModel.isFusionAIEnabled;
    }

    public int hashCode() {
        return (((((((((((((this.workfile.hashCode() * 31) + Boolean.hashCode(this.isEditable)) * 31) + Boolean.hashCode(this.isCarwiseEnabled)) * 31) + Boolean.hashCode(this.isCommunicating)) * 31) + this.sharingViewType.hashCode()) * 31) + Boolean.hashCode(this.hasChecklistFeature)) * 31) + this.resources.hashCode()) * 31) + Boolean.hashCode(this.isFusionAIEnabled);
    }

    public String toString() {
        return "WorkfilePhotosModel(workfile=" + this.workfile + ", isEditable=" + this.isEditable + ", isCarwiseEnabled=" + this.isCarwiseEnabled + ", isCommunicating=" + this.isCommunicating + ", sharingViewType=" + this.sharingViewType + ", hasChecklistFeature=" + this.hasChecklistFeature + ", resources=" + this.resources + ", isFusionAIEnabled=" + this.isFusionAIEnabled + ")";
    }

    public WorkfilePhotosModel(WorkFileModel workfile, boolean z, boolean z2, boolean z3, PhotoSharingViewType sharingViewType, boolean z4, ResourceResolver resources, boolean z5) {
        ExteriorPhotosViewModel exteriorPhotosViewModelCreate;
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(sharingViewType, "sharingViewType");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.workfile = workfile;
        this.isEditable = z;
        this.isCarwiseEnabled = z2;
        this.isCommunicating = z3;
        this.sharingViewType = sharingViewType;
        this.hasChecklistFeature = z4;
        this.resources = resources;
        this.isFusionAIEnabled = z5;
        List<WorkFileAttachment> attachments = workfile.getAttachments();
        this.attachments = attachments;
        this.addPhotosText = "PHOTOS";
        boolean zAreEqual = Intrinsics.areEqual(sharingViewType, PhotoSharingType.All.INSTANCE);
        this.addPhotoButtonIsVisible = zAreEqual;
        this.addFromLibraryButtonIsVisible = zAreEqual;
        ArrayList arrayList = new ArrayList();
        arrayList.add(PhotoSharingType.All.INSTANCE);
        if (z) {
            if (z2) {
                arrayList.add(PhotoSharingType.Customer.INSTANCE);
            }
            if (z3) {
                arrayList.add(PhotoSharingType.Insurance.INSTANCE);
            }
        }
        this.supportedSharingTypes = arrayList;
        this.showSharingFilter = arrayList.size() > 1;
        this.fast360 = FastPhotoViewModel.INSTANCE.create(sharingViewType);
        if (workfile.getVehicleInfo() != null) {
            exteriorPhotosViewModelCreate = ExteriorPhotosViewModel.INSTANCE.create(sharingViewType, z, ImmutableModelsKt.immutable(workfile.getVehicleInfo()), attachments, resources, z5);
            attachments = attachments;
        } else {
            exteriorPhotosViewModelCreate = null;
        }
        this.exterior = exteriorPhotosViewModelCreate;
        this.damage = DamagePhotosViewModel.INSTANCE.create(sharingViewType, z, attachments, resources, z5);
        this.vehicle = VehiclePhotosViewModel.INSTANCE.create(sharingViewType, z, attachments, resources, z5);
        this.checklist = z4 ? ChecklistPhotosViewModel.INSTANCE.create(sharingViewType, z, attachments, resources) : null;
        this.additional = AdditionalPhotosViewModel.INSTANCE.create(sharingViewType, z, attachments, resources, zAreEqual);
    }

    public final WorkFileModel getWorkfile() {
        return this.workfile;
    }

    public final boolean isEditable() {
        return this.isEditable;
    }

    public final boolean isCarwiseEnabled() {
        return this.isCarwiseEnabled;
    }

    public final boolean isCommunicating() {
        return this.isCommunicating;
    }

    public final PhotoSharingViewType getSharingViewType() {
        return this.sharingViewType;
    }

    public final boolean getHasChecklistFeature() {
        return this.hasChecklistFeature;
    }

    public final ResourceResolver getResources() {
        return this.resources;
    }

    public final boolean isFusionAIEnabled() {
        return this.isFusionAIEnabled;
    }

    public final String getAddPhotosText() {
        return this.addPhotosText;
    }

    public final boolean getAddPhotoButtonIsVisible() {
        return this.addPhotoButtonIsVisible;
    }

    public final boolean getAddFromLibraryButtonIsVisible() {
        return this.addFromLibraryButtonIsVisible;
    }

    public final List<PhotoSharingViewType> getSupportedSharingTypes() {
        return this.supportedSharingTypes;
    }

    public final boolean getShowSharingFilter() {
        return this.showSharingFilter;
    }

    public final FastPhotoViewModel getFast360() {
        return this.fast360;
    }

    public final ExteriorPhotosViewModel getExterior() {
        return this.exterior;
    }

    public final DamagePhotosViewModel getDamage() {
        return this.damage;
    }

    public final VehiclePhotosViewModel getVehicle() {
        return this.vehicle;
    }

    public final ChecklistPhotosViewModel getChecklist() {
        return this.checklist;
    }

    public final AdditionalPhotosViewModel getAdditional() {
        return this.additional;
    }
}
