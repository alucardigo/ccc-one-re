package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.strings.NumberFormatter;
import com.cccis.framework.ui.android.base.BindableViewModel;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleOdometerViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001,B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010 \u001a\u00020\u0016J\u0010\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J8\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010&J\u0014\u0010'\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0016HÖ\u0081\u0004R\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleOdometerViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "mileageIn", "", "thumbnail", "Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "isEditable", "", "<init>", "(Ljava/lang/Long;Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;Lcom/cccis/framework/core/android/tools/ResourceResolver;Z)V", "getMileageIn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getThumbnail", "()Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "getResolver", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "()Z", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "digitsLength", "", "getDigitsLength", "()I", "numberFormat", "formatter", "Lcom/cccis/framework/core/common/strings/NumberFormatter;", "mileageDisplay", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;Lcom/cccis/framework/core/android/tools/ResourceResolver;Z)Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleOdometerViewModel;", "equals", "other", "", "hashCode", "toString", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleOdometerViewModel extends BindableViewModel implements WorkfileCardTitleViewModel {
    private final int digitsLength;
    private final NumberFormatter formatter;
    private final boolean isEditable;
    private final Long mileageIn;
    private final String numberFormat;
    private final ResourceResolver resolver;
    private final ThumbnailViewModel thumbnail;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ VehicleOdometerViewModel copy$default(VehicleOdometerViewModel vehicleOdometerViewModel, Long l, ThumbnailViewModel thumbnailViewModel, ResourceResolver resourceResolver, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            l = vehicleOdometerViewModel.mileageIn;
        }
        if ((i & 2) != 0) {
            thumbnailViewModel = vehicleOdometerViewModel.thumbnail;
        }
        if ((i & 4) != 0) {
            resourceResolver = vehicleOdometerViewModel.resolver;
        }
        if ((i & 8) != 0) {
            z = vehicleOdometerViewModel.isEditable;
        }
        return vehicleOdometerViewModel.copy(l, thumbnailViewModel, resourceResolver, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getMileageIn() {
        return this.mileageIn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ThumbnailViewModel getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResourceResolver getResolver() {
        return this.resolver;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    public final VehicleOdometerViewModel copy(Long mileageIn, ThumbnailViewModel thumbnail, ResourceResolver resolver, boolean isEditable) {
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        return new VehicleOdometerViewModel(mileageIn, thumbnail, resolver, isEditable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleOdometerViewModel)) {
            return false;
        }
        VehicleOdometerViewModel vehicleOdometerViewModel = (VehicleOdometerViewModel) other;
        return Intrinsics.areEqual(this.mileageIn, vehicleOdometerViewModel.mileageIn) && Intrinsics.areEqual(this.thumbnail, vehicleOdometerViewModel.thumbnail) && Intrinsics.areEqual(this.resolver, vehicleOdometerViewModel.resolver) && this.isEditable == vehicleOdometerViewModel.isEditable;
    }

    public int hashCode() {
        Long l = this.mileageIn;
        return ((((((l == null ? 0 : l.hashCode()) * 31) + this.thumbnail.hashCode()) * 31) + this.resolver.hashCode()) * 31) + Boolean.hashCode(this.isEditable);
    }

    public String toString() {
        return "VehicleOdometerViewModel(mileageIn=" + this.mileageIn + ", thumbnail=" + this.thumbnail + ", resolver=" + this.resolver + ", isEditable=" + this.isEditable + ")";
    }

    public VehicleOdometerViewModel(Long l, ThumbnailViewModel thumbnail, ResourceResolver resolver, boolean z) {
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.mileageIn = l;
        this.thumbnail = thumbnail;
        this.resolver = resolver;
        this.isEditable = z;
        this.title = resolver.getString(R.string.titleCardVehicleOdometer);
        int integer = resolver.getInteger(R.integer.odometerDigitsLength);
        this.digitsLength = integer;
        String string = resolver.getString(R.string.odometerNumberFormat);
        this.numberFormat = string;
        this.formatter = new NumberFormatter(string, integer);
    }

    public /* synthetic */ VehicleOdometerViewModel(Long l, ThumbnailViewModel thumbnailViewModel, ResourceResolver resourceResolver, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(l, thumbnailViewModel, resourceResolver, (i & 8) != 0 ? true : z);
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public /* bridge */ boolean isMenuVisible() {
        return super.isMenuVisible();
    }

    public final Long getMileageIn() {
        return this.mileageIn;
    }

    public final ThumbnailViewModel getThumbnail() {
        return this.thumbnail;
    }

    public final ResourceResolver getResolver() {
        return this.resolver;
    }

    public final boolean isEditable() {
        return this.isEditable;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public String getTitle() {
        return this.title;
    }

    public final int getDigitsLength() {
        return this.digitsLength;
    }

    public final String mileageDisplay() {
        return this.formatter.formatNumberValue(this.mileageIn);
    }

    /* JADX INFO: compiled from: VehicleOdometerViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleOdometerViewModel$Companion;", "", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
