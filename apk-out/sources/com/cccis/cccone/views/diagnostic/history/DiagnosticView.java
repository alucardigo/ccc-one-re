package com.cccis.cccone.views.diagnostic.history;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.ActionbarDiagnosticBinding;
import com.cccis.cccone.databinding.DiagnosticViewBinding;
import com.cccis.cccone.databinding.NoRecentScansViewBinding;
import com.cccis.cccone.services.workfile.WorkfileErrorKt;
import com.cccis.cccone.views.diagnostic.history.scan.DiagnosticScan;
import com.cccis.cccone.views.diagnostic.history.scan.DiagnosticScansView;
import com.cccis.cccone.views.diagnostic.history.scan.DiagnosticsFilterGroup;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001:B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ!\u00101\u001a\u0002022\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u000104¢\u0006\u0002\u00106J\u000e\u00107\u001a\u0002022\u0006\u00108\u001a\u000209R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010-\u001a\u0004\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u0006;"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/DiagnosticView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DiagnosticViewBinding;", "actionBarBinding", "Lcom/cccis/cccone/databinding/ActionbarDiagnosticBinding;", "delegate", "Lcom/cccis/cccone/views/diagnostic/history/DiagnosticView$Delegate;", "getDelegate", "()Lcom/cccis/cccone/views/diagnostic/history/DiagnosticView$Delegate;", "setDelegate", "(Lcom/cccis/cccone/views/diagnostic/history/DiagnosticView$Delegate;)V", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "getBitmapProviderFactory", "()Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "setBitmapProviderFactory", "(Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;)V", "swipeRefreshLayout", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "getSwipeRefreshLayout", "()Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "contentFrame", "Landroid/widget/FrameLayout;", "getContentFrame", "()Landroid/widget/FrameLayout;", "scansView", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScansView;", "getScansView", "()Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScansView;", "setScansView", "(Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScansView;)V", "diagnosticSubtitle", "Landroid/widget/TextView;", "getDiagnosticSubtitle", "()Landroid/widget/TextView;", "imageContainer", "diagnosticsFilterGroup", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticsFilterGroup;", "getDiagnosticsFilterGroup", "()Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticsFilterGroup;", "showNoRecentScans", "", "visible", "", "isOffline", "(ZLjava/lang/Boolean;)V", "showDiagnosticReports", "vc", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticsFilterGroup$Delegate;", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticView extends CCCFrameLayout {
    public static final int $stable = 8;
    private final ActionbarDiagnosticBinding actionBarBinding;
    private final DiagnosticViewBinding binding;
    private BitmapProviderFactory bitmapProviderFactory;
    private final FrameLayout contentFrame;
    private Delegate delegate;
    private final TextView diagnosticSubtitle;
    private final FrameLayout imageContainer;
    private DiagnosticScansView scansView;
    private final SwipeRefreshLayout swipeRefreshLayout;

    /* JADX INFO: compiled from: DiagnosticView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/DiagnosticView$Delegate;", "", "onSideMenuButtonClicked", "", "onDiagnosticScanSelected", "scan", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "onLaunchFiltersBottomSheet", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onDiagnosticScanSelected(DiagnosticScan scan);

        void onLaunchFiltersBottomSheet();

        void onSideMenuButtonClicked();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DiagnosticViewBinding diagnosticViewBindingInflate = DiagnosticViewBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(diagnosticViewBindingInflate, "inflate(...)");
        this.binding = diagnosticViewBindingInflate;
        ActionbarDiagnosticBinding diagnosticActionbarView = diagnosticViewBindingInflate.diagnosticActionbarView;
        Intrinsics.checkNotNullExpressionValue(diagnosticActionbarView, "diagnosticActionbarView");
        this.actionBarBinding = diagnosticActionbarView;
        SwipeRefreshLayout srlDiagnosticReport = diagnosticViewBindingInflate.srlDiagnosticReport;
        Intrinsics.checkNotNullExpressionValue(srlDiagnosticReport, "srlDiagnosticReport");
        this.swipeRefreshLayout = srlDiagnosticReport;
        FrameLayout contentDiagnostic = diagnosticViewBindingInflate.contentDiagnostic;
        Intrinsics.checkNotNullExpressionValue(contentDiagnostic, "contentDiagnostic");
        this.contentFrame = contentDiagnostic;
        TextView diagnosticSubtitle = diagnosticActionbarView.diagnosticSubtitle;
        Intrinsics.checkNotNullExpressionValue(diagnosticSubtitle, "diagnosticSubtitle");
        this.diagnosticSubtitle = diagnosticSubtitle;
        FrameLayout imageContainer = diagnosticActionbarView.imageContainer;
        Intrinsics.checkNotNullExpressionValue(imageContainer, "imageContainer");
        this.imageContainer = imageContainer;
        imageContainer.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DiagnosticView._init_$lambda$0(this.f$0, view);
            }
        });
        srlDiagnosticReport.setColorSchemeResources(R.color.primaryBlue, R.color.primaryBlue, R.color.primaryBlue);
    }

    public /* synthetic */ DiagnosticView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    public final BitmapProviderFactory getBitmapProviderFactory() {
        return this.bitmapProviderFactory;
    }

    public final void setBitmapProviderFactory(BitmapProviderFactory bitmapProviderFactory) {
        this.bitmapProviderFactory = bitmapProviderFactory;
    }

    public final SwipeRefreshLayout getSwipeRefreshLayout() {
        return this.swipeRefreshLayout;
    }

    public final FrameLayout getContentFrame() {
        return this.contentFrame;
    }

    public final DiagnosticScansView getScansView() {
        return this.scansView;
    }

    public final void setScansView(DiagnosticScansView diagnosticScansView) {
        this.scansView = diagnosticScansView;
    }

    public final TextView getDiagnosticSubtitle() {
        return this.diagnosticSubtitle;
    }

    public final DiagnosticsFilterGroup getDiagnosticsFilterGroup() {
        DiagnosticScansView diagnosticScansView = this.scansView;
        if (diagnosticScansView != null) {
            return diagnosticScansView.getFilterGroup();
        }
        return null;
    }

    static final void _init_$lambda$0(DiagnosticView diagnosticView, View view) {
        Delegate delegate = diagnosticView.delegate;
        if (delegate != null) {
            delegate.onSideMenuButtonClicked();
        }
    }

    public static /* synthetic */ void showNoRecentScans$default(DiagnosticView diagnosticView, boolean z, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        diagnosticView.showNoRecentScans(z, bool);
    }

    public final void showNoRecentScans(boolean visible, Boolean isOffline) {
        this.diagnosticSubtitle.setVisibility(4);
        this.contentFrame.removeAllViews();
        if (visible) {
            TextView emptyTextView = NoRecentScansViewBinding.inflate(LayoutInflater.from(getContext()), this.contentFrame, true).emptyTextView;
            Intrinsics.checkNotNullExpressionValue(emptyTextView, "emptyTextView");
            emptyTextView.setText(Intrinsics.areEqual((Object) isOffline, (Object) true) ? WorkfileErrorKt.NoInternetErrorMessage : getResources().getString(R.string.no_recent_scans));
        }
    }

    public final void showDiagnosticReports(DiagnosticsFilterGroup.Delegate vc) {
        Intrinsics.checkNotNullParameter(vc, "vc");
        this.diagnosticSubtitle.setVisibility(0);
        this.contentFrame.removeAllViews();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DiagnosticScansView diagnosticScansView = new DiagnosticScansView(context, null, 0, 6, null);
        this.contentFrame.addView(diagnosticScansView);
        diagnosticScansView.getFilterButton().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DiagnosticView.showDiagnosticReports$lambda$0$0(this.f$0, view);
            }
        });
        diagnosticScansView.getFilterGroup().setDelegate(vc);
        this.scansView = diagnosticScansView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDiagnosticReports$lambda$0$0(DiagnosticView diagnosticView, View view) {
        Delegate delegate = diagnosticView.delegate;
        if (delegate != null) {
            delegate.onLaunchFiltersBottomSheet();
        }
    }
}
