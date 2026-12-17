package com.cccis.cccone.views.diagnostic.history.scan;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScansAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/HeaderDiagnosticScanModel;", "Lcom/cccis/cccone/views/diagnostic/history/scan/IDiagnosticScanModel;", "viewType", "", "scan", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "itemCount", "<init>", "(ILcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;I)V", "getViewType", "()I", "getScan", "()Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "getItemCount", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HeaderDiagnosticScanModel implements IDiagnosticScanModel {
    public static final int $stable = 8;
    private final int itemCount;
    private final DiagnosticScan scan;
    private final int viewType;

    public static /* synthetic */ HeaderDiagnosticScanModel copy$default(HeaderDiagnosticScanModel headerDiagnosticScanModel, int i, DiagnosticScan diagnosticScan, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = headerDiagnosticScanModel.viewType;
        }
        if ((i3 & 2) != 0) {
            diagnosticScan = headerDiagnosticScanModel.scan;
        }
        if ((i3 & 4) != 0) {
            i2 = headerDiagnosticScanModel.itemCount;
        }
        return headerDiagnosticScanModel.copy(i, diagnosticScan, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getViewType() {
        return this.viewType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DiagnosticScan getScan() {
        return this.scan;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getItemCount() {
        return this.itemCount;
    }

    public final HeaderDiagnosticScanModel copy(int viewType, DiagnosticScan scan, int itemCount) {
        return new HeaderDiagnosticScanModel(viewType, scan, itemCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderDiagnosticScanModel)) {
            return false;
        }
        HeaderDiagnosticScanModel headerDiagnosticScanModel = (HeaderDiagnosticScanModel) other;
        return this.viewType == headerDiagnosticScanModel.viewType && Intrinsics.areEqual(this.scan, headerDiagnosticScanModel.scan) && this.itemCount == headerDiagnosticScanModel.itemCount;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.viewType) * 31;
        DiagnosticScan diagnosticScan = this.scan;
        return ((iHashCode + (diagnosticScan == null ? 0 : diagnosticScan.hashCode())) * 31) + Integer.hashCode(this.itemCount);
    }

    public String toString() {
        return "HeaderDiagnosticScanModel(viewType=" + this.viewType + ", scan=" + this.scan + ", itemCount=" + this.itemCount + ")";
    }

    public HeaderDiagnosticScanModel(int i, DiagnosticScan diagnosticScan, int i2) {
        this.viewType = i;
        this.scan = diagnosticScan;
        this.itemCount = i2;
    }

    public final int getItemCount() {
        return this.itemCount;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.scan.IDiagnosticScanModel
    public DiagnosticScan getScan() {
        return this.scan;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.scan.IDiagnosticScanModel
    public int getViewType() {
        return this.viewType;
    }
}
