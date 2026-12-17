package com.cccis.cccone.rfmobilex.parts.partScanner.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartScannerModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÆ\u0003J[\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/PartScannerModel;", "", "isScanButtonVisible", "", "isCameraPreviewing", "isDetecting", "showROPicker", "showROPickerFullScreen", "isRightToolbarButtonEnabled", "bottomPanelTitle", "", "scannedImage", "<init>", "(ZZZZZZLjava/lang/String;Ljava/lang/Object;)V", "()Z", "getShowROPicker", "getShowROPickerFullScreen", "getBottomPanelTitle", "()Ljava/lang/String;", "getScannedImage", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PartScannerModel {
    private final String bottomPanelTitle;
    private final boolean isCameraPreviewing;
    private final boolean isDetecting;
    private final boolean isRightToolbarButtonEnabled;
    private final boolean isScanButtonVisible;
    private final Object scannedImage;
    private final boolean showROPicker;
    private final boolean showROPickerFullScreen;

    public PartScannerModel() {
        this(false, false, false, false, false, false, null, null, 255, null);
    }

    public static /* synthetic */ PartScannerModel copy$default(PartScannerModel partScannerModel, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            z = partScannerModel.isScanButtonVisible;
        }
        if ((i & 2) != 0) {
            z2 = partScannerModel.isCameraPreviewing;
        }
        if ((i & 4) != 0) {
            z3 = partScannerModel.isDetecting;
        }
        if ((i & 8) != 0) {
            z4 = partScannerModel.showROPicker;
        }
        if ((i & 16) != 0) {
            z5 = partScannerModel.showROPickerFullScreen;
        }
        if ((i & 32) != 0) {
            z6 = partScannerModel.isRightToolbarButtonEnabled;
        }
        if ((i & 64) != 0) {
            str = partScannerModel.bottomPanelTitle;
        }
        if ((i & 128) != 0) {
            obj = partScannerModel.scannedImage;
        }
        String str2 = str;
        Object obj3 = obj;
        boolean z7 = z5;
        boolean z8 = z6;
        return partScannerModel.copy(z, z2, z3, z4, z7, z8, str2, obj3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsScanButtonVisible() {
        return this.isScanButtonVisible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCameraPreviewing() {
        return this.isCameraPreviewing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsDetecting() {
        return this.isDetecting;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowROPicker() {
        return this.showROPicker;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowROPickerFullScreen() {
        return this.showROPickerFullScreen;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsRightToolbarButtonEnabled() {
        return this.isRightToolbarButtonEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBottomPanelTitle() {
        return this.bottomPanelTitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Object getScannedImage() {
        return this.scannedImage;
    }

    public final PartScannerModel copy(boolean isScanButtonVisible, boolean isCameraPreviewing, boolean isDetecting, boolean showROPicker, boolean showROPickerFullScreen, boolean isRightToolbarButtonEnabled, String bottomPanelTitle, Object scannedImage) {
        Intrinsics.checkNotNullParameter(bottomPanelTitle, "bottomPanelTitle");
        return new PartScannerModel(isScanButtonVisible, isCameraPreviewing, isDetecting, showROPicker, showROPickerFullScreen, isRightToolbarButtonEnabled, bottomPanelTitle, scannedImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartScannerModel)) {
            return false;
        }
        PartScannerModel partScannerModel = (PartScannerModel) other;
        return this.isScanButtonVisible == partScannerModel.isScanButtonVisible && this.isCameraPreviewing == partScannerModel.isCameraPreviewing && this.isDetecting == partScannerModel.isDetecting && this.showROPicker == partScannerModel.showROPicker && this.showROPickerFullScreen == partScannerModel.showROPickerFullScreen && this.isRightToolbarButtonEnabled == partScannerModel.isRightToolbarButtonEnabled && Intrinsics.areEqual(this.bottomPanelTitle, partScannerModel.bottomPanelTitle) && Intrinsics.areEqual(this.scannedImage, partScannerModel.scannedImage);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Boolean.hashCode(this.isScanButtonVisible) * 31) + Boolean.hashCode(this.isCameraPreviewing)) * 31) + Boolean.hashCode(this.isDetecting)) * 31) + Boolean.hashCode(this.showROPicker)) * 31) + Boolean.hashCode(this.showROPickerFullScreen)) * 31) + Boolean.hashCode(this.isRightToolbarButtonEnabled)) * 31) + this.bottomPanelTitle.hashCode()) * 31;
        Object obj = this.scannedImage;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "PartScannerModel(isScanButtonVisible=" + this.isScanButtonVisible + ", isCameraPreviewing=" + this.isCameraPreviewing + ", isDetecting=" + this.isDetecting + ", showROPicker=" + this.showROPicker + ", showROPickerFullScreen=" + this.showROPickerFullScreen + ", isRightToolbarButtonEnabled=" + this.isRightToolbarButtonEnabled + ", bottomPanelTitle=" + this.bottomPanelTitle + ", scannedImage=" + this.scannedImage + ")";
    }

    public PartScannerModel(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String bottomPanelTitle, Object obj) {
        Intrinsics.checkNotNullParameter(bottomPanelTitle, "bottomPanelTitle");
        this.isScanButtonVisible = z;
        this.isCameraPreviewing = z2;
        this.isDetecting = z3;
        this.showROPicker = z4;
        this.showROPickerFullScreen = z5;
        this.isRightToolbarButtonEnabled = z6;
        this.bottomPanelTitle = bottomPanelTitle;
        this.scannedImage = obj;
    }

    public final boolean isScanButtonVisible() {
        return this.isScanButtonVisible;
    }

    public final boolean isCameraPreviewing() {
        return this.isCameraPreviewing;
    }

    public final boolean isDetecting() {
        return this.isDetecting;
    }

    public final boolean getShowROPicker() {
        return this.showROPicker;
    }

    public final boolean getShowROPickerFullScreen() {
        return this.showROPickerFullScreen;
    }

    public final boolean isRightToolbarButtonEnabled() {
        return this.isRightToolbarButtonEnabled;
    }

    public /* synthetic */ PartScannerModel(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5, (i & 32) != 0 ? false : z6, (i & 64) != 0 ? "SCANNED PARTS" : str, (i & 128) != 0 ? null : obj);
    }

    public final String getBottomPanelTitle() {
        return this.bottomPanelTitle;
    }

    public final Object getScannedImage() {
        return this.scannedImage;
    }
}
