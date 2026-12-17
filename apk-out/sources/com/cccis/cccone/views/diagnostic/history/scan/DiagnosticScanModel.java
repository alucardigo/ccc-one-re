package com.cccis.cccone.views.diagnostic.history.scan;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScansAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScanModel;", "Lcom/cccis/cccone/views/diagnostic/history/scan/IDiagnosticScanModel;", "viewType", "", "scan", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "<init>", "(ILcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;)V", "getViewType", "()I", "getScan", "()Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DiagnosticScanModel implements IDiagnosticScanModel {
    public static final int $stable = 8;
    private final DiagnosticScan scan;
    private final int viewType;

    public static /* synthetic */ DiagnosticScanModel copy$default(DiagnosticScanModel diagnosticScanModel, int i, DiagnosticScan diagnosticScan, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = diagnosticScanModel.viewType;
        }
        if ((i2 & 2) != 0) {
            diagnosticScan = diagnosticScanModel.scan;
        }
        return diagnosticScanModel.copy(i, diagnosticScan);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getViewType() {
        return this.viewType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DiagnosticScan getScan() {
        return this.scan;
    }

    public final DiagnosticScanModel copy(int viewType, DiagnosticScan scan) {
        return new DiagnosticScanModel(viewType, scan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiagnosticScanModel)) {
            return false;
        }
        DiagnosticScanModel diagnosticScanModel = (DiagnosticScanModel) other;
        return this.viewType == diagnosticScanModel.viewType && Intrinsics.areEqual(this.scan, diagnosticScanModel.scan);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.viewType) * 31;
        DiagnosticScan diagnosticScan = this.scan;
        return iHashCode + (diagnosticScan == null ? 0 : diagnosticScan.hashCode());
    }

    public String toString() {
        return "DiagnosticScanModel(viewType=" + this.viewType + ", scan=" + this.scan + ")";
    }

    public DiagnosticScanModel(int i, DiagnosticScan diagnosticScan) {
        this.viewType = i;
        this.scan = diagnosticScan;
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
