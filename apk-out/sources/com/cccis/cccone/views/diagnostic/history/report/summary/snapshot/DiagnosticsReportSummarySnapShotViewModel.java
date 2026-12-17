package com.cccis.cccone.views.diagnostic.history.report.summary.snapshot;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.SavedStateHandle;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsReportSummarySnapShotViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0017\u001a\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u000eH\u0014JR\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000eH\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u000eX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/snapshot/DiagnosticsReportSummarySnapShotViewModel;", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticExpandableCardViewModel;", "Landroid/view/View$OnLayoutChangeListener;", "report", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;Landroidx/lifecycle/SavedStateHandle;)V", "snapShot", "", "getSnapShot", "()Ljava/lang/String;", "snapShotLineCount", "", "Ljava/lang/Integer;", "maxCollapsedSnapshotLines", "getMaxCollapsedSnapshotLines", "()I", "hasContent", "", "getHasContent", "()Z", "updateAllFieldsVisibility", "", "getVisibleFieldCount", "onLayoutChange", "v", "Landroid/view/View;", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsReportSummarySnapShotViewModel extends DiagnosticExpandableCardViewModel implements View.OnLayoutChangeListener {
    public static final int $stable = 8;
    private final boolean hasContent;
    private final int maxCollapsedSnapshotLines;
    private final String snapShot;
    private Integer snapShotLineCount;

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel
    protected int getVisibleFieldCount() {
        return 1;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel
    protected void updateAllFieldsVisibility() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsReportSummarySnapShotViewModel(DiagnosticsScanReport report, SavedStateHandle savedStateHandle) {
        super(0, 0, true, savedStateHandle, 3, null);
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        String snapshotData = report.getSnapshotData();
        this.snapShot = snapshotData;
        this.maxCollapsedSnapshotLines = 5;
        boolean z = false;
        if (snapshotData != null && snapshotData.length() > 0) {
            z = true;
        }
        this.hasContent = z;
    }

    public final String getSnapShot() {
        return this.snapShot;
    }

    public final int getMaxCollapsedSnapshotLines() {
        return this.maxCollapsedSnapshotLines;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.IExpandableCardViewModel
    public boolean getHasContent() {
        return this.hasContent;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        if (this.snapShotLineCount != null) {
            return;
        }
        TextView textView = v instanceof TextView ? (TextView) v : null;
        if (textView != null) {
            this.snapShotLineCount = Integer.valueOf(textView.getLineCount());
            Boolean bool = (Boolean) getSavedStateHandle().get(getExpandedStateKey());
            setExpanded(bool != null ? bool.booleanValue() : false);
            Integer num = this.snapShotLineCount;
            setExpandable((num != null ? num.intValue() : 0) > this.maxCollapsedSnapshotLines);
        }
    }
}
