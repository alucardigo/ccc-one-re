package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import java.util.Collection;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleExteriorViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a2\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"create", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleExteriorViewModel;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleExteriorViewModel$Companion;", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "isEditable", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VehicleExteriorViewModelKt {
    public static final VehicleExteriorViewModel create(VehicleExteriorViewModel.Companion companion, ImmutableVehicle vehicle, Collection<? extends WorkFileAttachment> collection, ResourceResolver resolver, boolean z) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        String exteriorColor = vehicle.getExteriorColor();
        String str = exteriorColor == null ? "" : exteriorColor;
        String paintCode = vehicle.getPaintCode();
        if (paintCode == null) {
            paintCode = "";
        }
        String upperCase = paintCode.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String trimCode = vehicle.getTrimCode();
        String upperCase2 = (trimCode != null ? trimCode : "").toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return new VehicleExteriorViewModel(str, upperCase, upperCase2, ThumbnailViewModel.INSTANCE.create(new PhotoThumbnailType.VehicleTab(AttachmentClassificationType.Exterior), z, collection), resolver, z);
    }
}
