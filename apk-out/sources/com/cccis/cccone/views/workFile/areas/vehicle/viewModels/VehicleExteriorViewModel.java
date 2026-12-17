package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.ui.android.base.BindableViewModel;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleExteriorViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001'B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010!\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0004HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleExteriorViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "exteriorColor", "", "paintCode", "trimCode", "thumbnail", "Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "isEditable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;Lcom/cccis/framework/core/android/tools/ResourceResolver;Z)V", "getExteriorColor", "()Ljava/lang/String;", "getPaintCode", "getTrimCode", "getThumbnail", "()Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "getResolver", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "()Z", LinkHeader.Parameters.Title, "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleExteriorViewModel extends BindableViewModel implements WorkfileCardTitleViewModel {
    private final String exteriorColor;
    private final boolean isEditable;
    private final String paintCode;
    private final ResourceResolver resolver;
    private final ThumbnailViewModel thumbnail;
    private final String title;
    private final String trimCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ VehicleExteriorViewModel copy$default(VehicleExteriorViewModel vehicleExteriorViewModel, String str, String str2, String str3, ThumbnailViewModel thumbnailViewModel, ResourceResolver resourceResolver, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vehicleExteriorViewModel.exteriorColor;
        }
        if ((i & 2) != 0) {
            str2 = vehicleExteriorViewModel.paintCode;
        }
        if ((i & 4) != 0) {
            str3 = vehicleExteriorViewModel.trimCode;
        }
        if ((i & 8) != 0) {
            thumbnailViewModel = vehicleExteriorViewModel.thumbnail;
        }
        if ((i & 16) != 0) {
            resourceResolver = vehicleExteriorViewModel.resolver;
        }
        if ((i & 32) != 0) {
            z = vehicleExteriorViewModel.isEditable;
        }
        ResourceResolver resourceResolver2 = resourceResolver;
        boolean z2 = z;
        return vehicleExteriorViewModel.copy(str, str2, str3, thumbnailViewModel, resourceResolver2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExteriorColor() {
        return this.exteriorColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPaintCode() {
        return this.paintCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTrimCode() {
        return this.trimCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ThumbnailViewModel getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ResourceResolver getResolver() {
        return this.resolver;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    public final VehicleExteriorViewModel copy(String exteriorColor, String paintCode, String trimCode, ThumbnailViewModel thumbnail, ResourceResolver resolver, boolean isEditable) {
        Intrinsics.checkNotNullParameter(exteriorColor, "exteriorColor");
        Intrinsics.checkNotNullParameter(paintCode, "paintCode");
        Intrinsics.checkNotNullParameter(trimCode, "trimCode");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        return new VehicleExteriorViewModel(exteriorColor, paintCode, trimCode, thumbnail, resolver, isEditable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleExteriorViewModel)) {
            return false;
        }
        VehicleExteriorViewModel vehicleExteriorViewModel = (VehicleExteriorViewModel) other;
        return Intrinsics.areEqual(this.exteriorColor, vehicleExteriorViewModel.exteriorColor) && Intrinsics.areEqual(this.paintCode, vehicleExteriorViewModel.paintCode) && Intrinsics.areEqual(this.trimCode, vehicleExteriorViewModel.trimCode) && Intrinsics.areEqual(this.thumbnail, vehicleExteriorViewModel.thumbnail) && Intrinsics.areEqual(this.resolver, vehicleExteriorViewModel.resolver) && this.isEditable == vehicleExteriorViewModel.isEditable;
    }

    public int hashCode() {
        return (((((((((this.exteriorColor.hashCode() * 31) + this.paintCode.hashCode()) * 31) + this.trimCode.hashCode()) * 31) + this.thumbnail.hashCode()) * 31) + this.resolver.hashCode()) * 31) + Boolean.hashCode(this.isEditable);
    }

    public String toString() {
        return "VehicleExteriorViewModel(exteriorColor=" + this.exteriorColor + ", paintCode=" + this.paintCode + ", trimCode=" + this.trimCode + ", thumbnail=" + this.thumbnail + ", resolver=" + this.resolver + ", isEditable=" + this.isEditable + ")";
    }

    public VehicleExteriorViewModel(String exteriorColor, String paintCode, String trimCode, ThumbnailViewModel thumbnail, ResourceResolver resolver, boolean z) {
        Intrinsics.checkNotNullParameter(exteriorColor, "exteriorColor");
        Intrinsics.checkNotNullParameter(paintCode, "paintCode");
        Intrinsics.checkNotNullParameter(trimCode, "trimCode");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.exteriorColor = exteriorColor;
        this.paintCode = paintCode;
        this.trimCode = trimCode;
        this.thumbnail = thumbnail;
        this.resolver = resolver;
        this.isEditable = z;
        this.title = resolver.getString(R.string.titleCardVehicleExterior);
    }

    public /* synthetic */ VehicleExteriorViewModel(String str, String str2, String str3, ThumbnailViewModel thumbnailViewModel, ResourceResolver resourceResolver, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, thumbnailViewModel, resourceResolver, (i & 32) != 0 ? true : z);
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public /* bridge */ boolean isMenuVisible() {
        return super.isMenuVisible();
    }

    public final String getExteriorColor() {
        return this.exteriorColor;
    }

    public final String getPaintCode() {
        return this.paintCode;
    }

    public final String getTrimCode() {
        return this.trimCode;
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

    /* JADX INFO: compiled from: VehicleExteriorViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleExteriorViewModel$Companion;", "", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
