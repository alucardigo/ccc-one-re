package com.cccis.cccone.views.diagnostic.history.report.summary.requestDetails;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.lifecycle.SavedStateHandle;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsReportSummaryRequestDetailsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u00013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\"\u001a\u00020\u001fH\u0002J\b\u0010#\u001a\u00020\u001fH\u0002J\b\u0010$\u001a\u00020\u001fH\u0002J\b\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020\nH\u0014JR\u0010(\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\nH\u0016R\u0012\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\f\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R&\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00188\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00064"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/requestDetails/DiagnosticsReportSummaryRequestDetailsViewModel;", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticExpandableCardViewModel;", "Landroid/view/View$OnLayoutChangeListener;", "report", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;Landroidx/lifecycle/SavedStateHandle;)V", "commentsLineCount", "", "Ljava/lang/Integer;", "maxCollapsedCommentLines", "getMaxCollapsedCommentLines", "()I", "providerTransactionReference", "", "getProviderTransactionReference", "()Ljava/lang/String;", "requestedBy", "getRequestedBy", "requesterComments", "getRequesterComments", "value", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/requestDetails/DiagnosticsReportSummaryRequestDetailsViewModel$FieldVisibilityState;", "fields", "getFields", "()Lcom/cccis/cccone/views/diagnostic/history/report/summary/requestDetails/DiagnosticsReportSummaryRequestDetailsViewModel$FieldVisibilityState;", "setFields", "(Lcom/cccis/cccone/views/diagnostic/history/report/summary/requestDetails/DiagnosticsReportSummaryRequestDetailsViewModel$FieldVisibilityState;)V", "hasContent", "", "getHasContent", "()Z", "providerTransactionReferenceIsValid", "requestedByIsValid", "requesterCommentsIsValid", "updateAllFieldsVisibility", "", "getVisibleFieldCount", "onLayoutChange", "v", "Landroid/view/View;", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "FieldVisibilityState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsReportSummaryRequestDetailsViewModel extends DiagnosticExpandableCardViewModel implements View.OnLayoutChangeListener {
    public static final int $stable = 8;
    private Integer commentsLineCount;
    private FieldVisibilityState fields;
    private final boolean hasContent;
    private final int maxCollapsedCommentLines;
    private final String providerTransactionReference;
    private final String requestedBy;
    private final String requesterComments;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsReportSummaryRequestDetailsViewModel(DiagnosticsScanReport report, SavedStateHandle savedStateHandle) {
        super(0, 3, false, savedStateHandle, 5, null);
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        boolean z = true;
        this.maxCollapsedCommentLines = 1;
        this.providerTransactionReference = report.getProviderTransactionReference();
        this.requestedBy = report.getRequestedBy();
        this.requesterComments = report.getRequestorComments();
        this.fields = new FieldVisibilityState();
        setExpandable(getVisibleFieldCount() > getCollapsedVisibleFieldCount());
        setExpanded(true);
        updateAllFieldsVisibility();
        if (!providerTransactionReferenceIsValid() && !requestedByIsValid() && !requesterCommentsIsValid()) {
            z = false;
        }
        this.hasContent = z;
    }

    public final int getMaxCollapsedCommentLines() {
        return this.maxCollapsedCommentLines;
    }

    public final String getProviderTransactionReference() {
        return this.providerTransactionReference;
    }

    public final String getRequestedBy() {
        return this.requestedBy;
    }

    public final String getRequesterComments() {
        return this.requesterComments;
    }

    @Bindable
    public final FieldVisibilityState getFields() {
        return this.fields;
    }

    public final void setFields(FieldVisibilityState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.fields = value;
        notifyPropertyChanged(17);
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.IExpandableCardViewModel
    public boolean getHasContent() {
        return this.hasContent;
    }

    private final boolean providerTransactionReferenceIsValid() {
        String str = this.providerTransactionReference;
        return str != null && str.length() > 0;
    }

    private final boolean requestedByIsValid() {
        String str = this.requestedBy;
        return str != null && str.length() > 0;
    }

    private final boolean requesterCommentsIsValid() {
        String str = this.requesterComments;
        return str != null && str.length() > 0;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel
    protected void updateAllFieldsVisibility() {
        setAllowedVisibleFieldCount(0);
        FieldVisibilityState fieldVisibilityState = new FieldVisibilityState();
        fieldVisibilityState.setProviderTransactionReferenceIsVisible(canMakeFieldVisible(providerTransactionReferenceIsValid(), getIsExpanded()));
        fieldVisibilityState.setRequestedIsVisible(canMakeFieldVisible(requestedByIsValid(), getIsExpanded()));
        fieldVisibilityState.setRequesterCommentsIsVisible(canMakeFieldVisible(requesterCommentsIsValid(), getIsExpanded()));
        setFields(fieldVisibilityState);
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.DiagnosticExpandableCardViewModel
    protected int getVisibleFieldCount() {
        List listListOf = CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.valueOf(!providerTransactionReferenceIsValid()), Boolean.valueOf(!requestedByIsValid()), Boolean.valueOf(!requesterCommentsIsValid())});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (!((Boolean) obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        if (this.commentsLineCount != null) {
            return;
        }
        TextView textView = v instanceof TextView ? (TextView) v : null;
        if (textView != null) {
            this.commentsLineCount = Integer.valueOf(textView.getLineCount());
            setExpanded(false);
            Integer num = this.commentsLineCount;
            setExpandable((num != null ? num.intValue() : 0) > this.maxCollapsedCommentLines);
        }
    }

    /* JADX INFO: compiled from: DiagnosticsReportSummaryRequestDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/requestDetails/DiagnosticsReportSummaryRequestDetailsViewModel$FieldVisibilityState;", "", "<init>", "()V", "providerTransactionReferenceIsVisible", "", "getProviderTransactionReferenceIsVisible", "()Z", "setProviderTransactionReferenceIsVisible", "(Z)V", "requestedIsVisible", "getRequestedIsVisible", "setRequestedIsVisible", "requesterCommentsIsVisible", "getRequesterCommentsIsVisible", "setRequesterCommentsIsVisible", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FieldVisibilityState {
        public static final int $stable = 8;
        private boolean providerTransactionReferenceIsVisible;
        private boolean requestedIsVisible;
        private boolean requesterCommentsIsVisible;

        public final boolean getProviderTransactionReferenceIsVisible() {
            return this.providerTransactionReferenceIsVisible;
        }

        public final void setProviderTransactionReferenceIsVisible(boolean z) {
            this.providerTransactionReferenceIsVisible = z;
        }

        public final boolean getRequestedIsVisible() {
            return this.requestedIsVisible;
        }

        public final void setRequestedIsVisible(boolean z) {
            this.requestedIsVisible = z;
        }

        public final boolean getRequesterCommentsIsVisible() {
            return this.requesterCommentsIsVisible;
        }

        public final void setRequesterCommentsIsVisible(boolean z) {
            this.requesterCommentsIsVisible = z;
        }
    }
}
