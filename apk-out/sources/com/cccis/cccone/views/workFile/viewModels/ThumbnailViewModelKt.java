package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThumbnailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toAnalyticsLabel", "", "Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ThumbnailViewModelKt {

    /* JADX INFO: compiled from: ThumbnailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AttachmentClassificationType.values().length];
            try {
                iArr[AttachmentClassificationType.LicensePlate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AttachmentClassificationType.Odometer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AttachmentClassificationType.Exterior.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AttachmentClassificationType.Interior.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String toAnalyticsLabel(ThumbnailViewModel thumbnailViewModel) {
        Intrinsics.checkNotNullParameter(thumbnailViewModel, "<this>");
        PhotoThumbnailType type = thumbnailViewModel.getType();
        if (!(type instanceof PhotoThumbnailType.VehicleTab)) {
            return type instanceof PhotoThumbnailType.PrimaryPhoto ? "Vehicle Tile" : "";
        }
        int i = WhenMappings.$EnumSwitchMapping$0[((PhotoThumbnailType.VehicleTab) thumbnailViewModel.getType()).getClassificationType().ordinal()];
        if (i == 1) {
            return "License Tile";
        }
        if (i == 2) {
            return "Odometer Tile";
        }
        if (i != 3) {
            return i != 4 ? "Vehicle Tile" : "Interior Tile";
        }
        return "Exterior Tile";
    }
}
