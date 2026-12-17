package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import com.cccis.cccone.p002domainobjects.PointOfImpact;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartPOIDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/POIDialogResult;", "", "<init>", "()V", "Cancelled", "PrimaryPOISelected", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/POIDialogResult$Cancelled;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/POIDialogResult$PrimaryPOISelected;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class POIDialogResult {
    public static final int $stable = 0;

    public /* synthetic */ POIDialogResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: JumpStartPOIDialog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/POIDialogResult$Cancelled;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/POIDialogResult;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Cancelled extends POIDialogResult {
        public static final int $stable = 0;

        public Cancelled() {
            super(null);
        }
    }

    private POIDialogResult() {
    }

    /* JADX INFO: compiled from: JumpStartPOIDialog.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/POIDialogResult$PrimaryPOISelected;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/POIDialogResult;", "primaryPOI", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "<init>", "(Lcom/cccis/cccone/domainobjects/PointOfImpact;)V", "getPrimaryPOI", "()Lcom/cccis/cccone/domainobjects/PointOfImpact;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryPOISelected extends POIDialogResult {
        public static final int $stable = 0;
        private final PointOfImpact primaryPOI;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrimaryPOISelected(PointOfImpact primaryPOI) {
            super(null);
            Intrinsics.checkNotNullParameter(primaryPOI, "primaryPOI");
            this.primaryPOI = primaryPOI;
        }

        public final PointOfImpact getPrimaryPOI() {
            return this.primaryPOI;
        }
    }
}
