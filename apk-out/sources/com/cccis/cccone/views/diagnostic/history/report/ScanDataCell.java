package com.cccis.cccone.views.diagnostic.history.report;

import android.content.Context;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.DiagnosticDetailScandataCellViewBinding;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanModuleData;
import com.cccis.framework.camera.CameraActivityKt;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScanReportViews.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/ScanDataCell;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DiagnosticDetailScandataCellViewBinding;", "vm", "Lcom/cccis/cccone/views/diagnostic/history/report/DTCViewModel;", "scanDataTextView", "Landroid/widget/TextView;", "expandFooter", "Landroid/widget/LinearLayout;", "expandArrow", "Landroid/widget/ImageView;", "bind", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/diagnostic/history/report/CodesAdapter$CodesTabListener;", FirebaseAnalytics.Param.INDEX, "OnLayoutChangeListenerInternal", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScanDataCell extends CCCFrameLayout {
    private static final String DataNameColor = "#616161";
    public static final String DataNamePrefix = "<font color=\"#616161\">";
    private static final String DataValueColor = "#333333";
    public static final String DataValuePrefix = "<font color=\"#333333\">";
    public static final String FontSuffix = "</font>";
    public static final String LineBreak = "<br>";
    private final DiagnosticDetailScandataCellViewBinding binding;
    private final ImageView expandArrow;
    private final LinearLayout expandFooter;
    private final TextView scanDataTextView;
    private DTCViewModel vm;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanDataCell(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanDataCell(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanDataCell(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DiagnosticDetailScandataCellViewBinding diagnosticDetailScandataCellViewBindingInflate = DiagnosticDetailScandataCellViewBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(diagnosticDetailScandataCellViewBindingInflate, "inflate(...)");
        this.binding = diagnosticDetailScandataCellViewBindingInflate;
        TextView scanDataText = diagnosticDetailScandataCellViewBindingInflate.scanDataText;
        Intrinsics.checkNotNullExpressionValue(scanDataText, "scanDataText");
        this.scanDataTextView = scanDataText;
        LinearLayout scandataExpandFooter = diagnosticDetailScandataCellViewBindingInflate.scandataExpandFooter;
        Intrinsics.checkNotNullExpressionValue(scandataExpandFooter, "scandataExpandFooter");
        this.expandFooter = scandataExpandFooter;
        ImageView scandataExpandArrow = diagnosticDetailScandataCellViewBindingInflate.scandataExpandArrow;
        Intrinsics.checkNotNullExpressionValue(scandataExpandArrow, "scandataExpandArrow");
        this.expandArrow = scandataExpandArrow;
    }

    public /* synthetic */ ScanDataCell(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DiagnosticScanReportViews.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/ScanDataCell$OnLayoutChangeListenerInternal;", "Landroid/view/View$OnLayoutChangeListener;", "<init>", "(Lcom/cccis/cccone/views/diagnostic/history/report/ScanDataCell;)V", "onLayoutChange", "", "v", "Landroid/view/View;", "left", "", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    final class OnLayoutChangeListenerInternal implements View.OnLayoutChangeListener {
        public OnLayoutChangeListenerInternal() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            final TextView textView = v instanceof TextView ? (TextView) v : null;
            if (textView != null) {
                final ScanDataCell scanDataCell = ScanDataCell.this;
                textView.postOnAnimation(new Runnable() { // from class: com.cccis.cccone.views.diagnostic.history.report.ScanDataCell$OnLayoutChangeListenerInternal$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ScanDataCell.OnLayoutChangeListenerInternal.onLayoutChange$lambda$0$0(textView, scanDataCell);
                    }
                });
                textView.removeOnLayoutChangeListener(this);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:24:0x0054 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:25:0x0056  */
        public static final void onLayoutChange$lambda$0$0(TextView textView, ScanDataCell scanDataCell) {
            DTCViewModel dTCViewModel = null;
            int i = 2;
            if (textView.getLineCount() <= 2) {
                DTCViewModel dTCViewModel2 = scanDataCell.vm;
                if (dTCViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vm");
                } else {
                    dTCViewModel = dTCViewModel2;
                }
                dTCViewModel.setExpandable(false);
                textView.setMaxLines(2);
                scanDataCell.expandFooter.setVisibility(8);
                return;
            }
            boolean zAreEqual = Intrinsics.areEqual(DiagnosticScanReportViewsKt.getTextForLine(textView, 1), "\n");
            DTCViewModel dTCViewModel3 = scanDataCell.vm;
            if (dTCViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vm");
                dTCViewModel3 = null;
            }
            dTCViewModel3.setExpandable((zAreEqual && textView.getLineCount() > 3) || !zAreEqual);
            DTCViewModel dTCViewModel4 = scanDataCell.vm;
            if (dTCViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vm");
                dTCViewModel4 = null;
            }
            if (dTCViewModel4.getIsExpandable()) {
                DTCViewModel dTCViewModel5 = scanDataCell.vm;
                if (dTCViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vm");
                    dTCViewModel5 = null;
                }
                if (dTCViewModel5.getExpanded()) {
                    i = Integer.MAX_VALUE;
                } else if (zAreEqual) {
                    i = 3;
                }
            } else if (zAreEqual) {
                i = 3;
            }
            textView.setMaxLines(i);
            LinearLayout linearLayout = scanDataCell.expandFooter;
            DTCViewModel dTCViewModel6 = scanDataCell.vm;
            if (dTCViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vm");
            } else {
                dTCViewModel = dTCViewModel6;
            }
            linearLayout.setVisibility(CameraActivityKt.toVisibility(dTCViewModel.getIsExpandable()));
        }
    }

    public final void bind(DTCViewModel vm, final CodesAdapter.CodesTabListener listener, final int index) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.vm = vm;
        this.scanDataTextView.addOnLayoutChangeListener(new OnLayoutChangeListenerInternal());
        List<DiagnosticsScanModuleData> datalist = vm.getDatalist();
        if (datalist != null && !datalist.isEmpty()) {
            StringBuffer stringBuffer = new StringBuffer();
            int lastIndex = CollectionsKt.getLastIndex(datalist);
            int i = 0;
            for (Object obj : datalist) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DiagnosticsScanModuleData diagnosticsScanModuleData = (DiagnosticsScanModuleData) obj;
                stringBuffer.append(DataNamePrefix);
                stringBuffer.append(diagnosticsScanModuleData.getName() + ": ");
                stringBuffer.append("</font><font color=\"#333333\">");
                stringBuffer.append(diagnosticsScanModuleData.getValue());
                stringBuffer.append(FontSuffix);
                if (i < lastIndex) {
                    stringBuffer.append("<br><br>");
                }
                i = i2;
            }
            this.scanDataTextView.setText(Html.fromHtml(stringBuffer.toString(), 0));
        }
        this.expandArrow.setRotation(vm.getExpanded() ? 90.0f : -90.0f);
        this.expandFooter.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.diagnostic.history.report.ScanDataCell$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.onExpandClicked(index);
            }
        });
    }
}
