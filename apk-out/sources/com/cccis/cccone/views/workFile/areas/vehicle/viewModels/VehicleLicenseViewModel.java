package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType;
import com.cccis.cccone.views.workFile.models.ImmutableLicensePlate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleIdViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.domainObjects.USState;
import com.cccis.framework.ui.android.base.BindableViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.OffsetDateTime;
import org.threeten.bp.format.DateTimeFormatter;

/* JADX INFO: compiled from: VehicleLicenseViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010,\u001a\u0004\u0018\u00010\u0004HÂ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\t0\bHÂ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÂ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\rHÂ\u0003J\t\u00101\u001a\u00020\u000fHÆ\u0003JU\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0014\u00103\u001a\u00020\u000f2\b\u00104\u001a\u0004\u0018\u000105HÖ\u0083\u0004J\n\u00106\u001a\u00020\u0016HÖ\u0081\u0004J\n\u00107\u001a\u00020\rHÖ\u0081\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010&\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0011\u0010(\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018R\u0013\u0010*\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001e¨\u00068"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleLicenseViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleIdViewModel;", "licensePlate", "Lcom/cccis/cccone/views/workFile/models/ImmutableLicensePlate;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "states", "Lcom/cccis/framework/core/common/domainObjects/USState;", "defaultStateCode", "", "isEditable", "", "<init>", "(Lcom/cccis/cccone/views/workFile/models/ImmutableLicensePlate;Lcom/cccis/framework/core/android/tools/ResourceResolver;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "()Z", "titleStringRes", "", "getTitleStringRes", "()I", "formatter", "Lorg/threeten/bp/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "licenseNumber", "getLicenseNumber", "()Ljava/lang/String;", "thumbnail", "Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "getThumbnail", "()Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "dropdownEntries", "getDropdownEntries", "()Ljava/util/List;", "selectedDropdownItemText", "getSelectedDropdownItemText", "selectedDropdownItemIndex", "getSelectedDropdownItemIndex", "expirationDate", "getExpirationDate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleLicenseViewModel extends BindableViewModel implements WorkfileCardTitleIdViewModel {
    public static final int $stable = 8;
    private final List<WorkFileAttachment> attachments;
    private final String defaultStateCode;
    private final List<String> dropdownEntries;
    private final String expirationDate;
    private final DateTimeFormatter formatter;
    private final boolean isEditable;
    private final String licenseNumber;
    private final ImmutableLicensePlate licensePlate;
    private final ResourceResolver resources;
    private final int selectedDropdownItemIndex;
    private final String selectedDropdownItemText;
    private final List<USState> states;
    private final ThumbnailViewModel thumbnail;
    private final int titleStringRes;

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final ImmutableLicensePlate getLicensePlate() {
        return this.licensePlate;
    }

    private final List<WorkFileAttachment> component3() {
        return this.attachments;
    }

    private final List<USState> component4() {
        return this.states;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final String getDefaultStateCode() {
        return this.defaultStateCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VehicleLicenseViewModel copy$default(VehicleLicenseViewModel vehicleLicenseViewModel, ImmutableLicensePlate immutableLicensePlate, ResourceResolver resourceResolver, List list, List list2, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            immutableLicensePlate = vehicleLicenseViewModel.licensePlate;
        }
        if ((i & 2) != 0) {
            resourceResolver = vehicleLicenseViewModel.resources;
        }
        if ((i & 4) != 0) {
            list = vehicleLicenseViewModel.attachments;
        }
        if ((i & 8) != 0) {
            list2 = vehicleLicenseViewModel.states;
        }
        if ((i & 16) != 0) {
            str = vehicleLicenseViewModel.defaultStateCode;
        }
        if ((i & 32) != 0) {
            z = vehicleLicenseViewModel.isEditable;
        }
        String str2 = str;
        boolean z2 = z;
        return vehicleLicenseViewModel.copy(immutableLicensePlate, resourceResolver, list, list2, str2, z2);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResourceResolver getResources() {
        return this.resources;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    public final VehicleLicenseViewModel copy(ImmutableLicensePlate licensePlate, ResourceResolver resources, List<? extends WorkFileAttachment> attachments, List<USState> states, String defaultStateCode, boolean isEditable) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(states, "states");
        return new VehicleLicenseViewModel(licensePlate, resources, attachments, states, defaultStateCode, isEditable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleLicenseViewModel)) {
            return false;
        }
        VehicleLicenseViewModel vehicleLicenseViewModel = (VehicleLicenseViewModel) other;
        return Intrinsics.areEqual(this.licensePlate, vehicleLicenseViewModel.licensePlate) && Intrinsics.areEqual(this.resources, vehicleLicenseViewModel.resources) && Intrinsics.areEqual(this.attachments, vehicleLicenseViewModel.attachments) && Intrinsics.areEqual(this.states, vehicleLicenseViewModel.states) && Intrinsics.areEqual(this.defaultStateCode, vehicleLicenseViewModel.defaultStateCode) && this.isEditable == vehicleLicenseViewModel.isEditable;
    }

    public int hashCode() {
        ImmutableLicensePlate immutableLicensePlate = this.licensePlate;
        int iHashCode = (((((((immutableLicensePlate == null ? 0 : immutableLicensePlate.hashCode()) * 31) + this.resources.hashCode()) * 31) + this.attachments.hashCode()) * 31) + this.states.hashCode()) * 31;
        String str = this.defaultStateCode;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isEditable);
    }

    public String toString() {
        return "VehicleLicenseViewModel(licensePlate=" + this.licensePlate + ", resources=" + this.resources + ", attachments=" + this.attachments + ", states=" + this.states + ", defaultStateCode=" + this.defaultStateCode + ", isEditable=" + this.isEditable + ")";
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a3  */
    /* JADX WARN: Multi-variable type inference failed */
    public VehicleLicenseViewModel(ImmutableLicensePlate immutableLicensePlate, ResourceResolver resources, List<? extends WorkFileAttachment> attachments, List<USState> states, String str, boolean z) {
        int iIntValue;
        OffsetDateTime expirationDate;
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(states, "states");
        this.licensePlate = immutableLicensePlate;
        this.resources = resources;
        this.attachments = attachments;
        this.states = states;
        this.defaultStateCode = str;
        this.isEditable = z;
        this.titleStringRes = R.string.vehicleLicense;
        this.formatter = DateTimeFormatter.ofPattern(getResources().getString(R.string.monthYearDateFormat));
        String str2 = null;
        this.licenseNumber = immutableLicensePlate != null ? immutableLicensePlate.getNumber() : null;
        this.thumbnail = ThumbnailViewModel.INSTANCE.create(new PhotoThumbnailType.VehicleTab(AttachmentClassificationType.LicensePlate), z, attachments);
        List<USState> list = states;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((USState) it.next()).abbrev);
        }
        ArrayList arrayList2 = arrayList;
        this.dropdownEntries = arrayList2;
        ImmutableLicensePlate immutableLicensePlate2 = this.licensePlate;
        String stateCode = (immutableLicensePlate2 == null || (stateCode = immutableLicensePlate2.getStateCode()) == null) ? this.defaultStateCode : stateCode;
        this.selectedDropdownItemText = stateCode;
        if (stateCode != null) {
            Integer numValueOf = Integer.valueOf(arrayList2.indexOf(stateCode));
            numValueOf = numValueOf.intValue() == -1 ? null : numValueOf;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        this.selectedDropdownItemIndex = iIntValue;
        ImmutableLicensePlate immutableLicensePlate3 = this.licensePlate;
        if (immutableLicensePlate3 != null && (expirationDate = immutableLicensePlate3.getExpirationDate()) != null) {
            str2 = expirationDate.format(this.formatter);
        }
        this.expirationDate = str2;
    }

    public /* synthetic */ VehicleLicenseViewModel(ImmutableLicensePlate immutableLicensePlate, ResourceResolver resourceResolver, List list, List list2, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(immutableLicensePlate, resourceResolver, list, list2, str, (i & 32) != 0 ? true : z);
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleIdViewModel, com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public /* bridge */ String getTitle() {
        return super.getTitle();
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public /* bridge */ boolean isMenuVisible() {
        return super.isMenuVisible();
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleIdViewModel
    public ResourceResolver getResources() {
        return this.resources;
    }

    public final boolean isEditable() {
        return this.isEditable;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleIdViewModel
    public int getTitleStringRes() {
        return this.titleStringRes;
    }

    public final String getLicenseNumber() {
        return this.licenseNumber;
    }

    public final ThumbnailViewModel getThumbnail() {
        return this.thumbnail;
    }

    public final List<String> getDropdownEntries() {
        return this.dropdownEntries;
    }

    public final String getSelectedDropdownItemText() {
        return this.selectedDropdownItemText;
    }

    public final int getSelectedDropdownItemIndex() {
        return this.selectedDropdownItemIndex;
    }

    public final String getExpirationDate() {
        return this.expirationDate;
    }
}
