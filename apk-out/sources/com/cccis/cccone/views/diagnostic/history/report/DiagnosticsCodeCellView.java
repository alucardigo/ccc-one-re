package com.cccis.cccone.views.diagnostic.history.report;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cccis.cccone.app.ui.ViewExtensionsKt;
import com.cccis.cccone.databinding.DiagnosticDetailCodeCellBinding;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticTroubleCode;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DiagnosticScanReportViews.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0007J\u0010\u0010\u0018\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001eH\u0002J\u0006\u0010!\u001a\u00020\u001cR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsCodeCellView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DiagnosticDetailCodeCellBinding;", "typeLabel", "Landroid/widget/TextView;", "codeDescription", "stampContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "codeExpandFooter", "Landroid/widget/LinearLayout;", "stampValue", "triggered", "note", "codeExpandArrow", "Landroid/widget/ImageView;", "code", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/diagnostic/history/report/CodesAdapter$CodesTabListener;", "bind", "", "dtc", "Lcom/cccis/cccone/views/diagnostic/history/report/DTCViewModel;", FirebaseAnalytics.Param.INDEX, "vm", "checkEllipsized", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsCodeCellView extends CCCFrameLayout {
    public static final int $stable = 8;
    private final DiagnosticDetailCodeCellBinding binding;
    private final TextView code;
    private final TextView codeDescription;
    private final ImageView codeExpandArrow;
    private final LinearLayout codeExpandFooter;
    private CodesAdapter.CodesTabListener listener;
    private final TextView note;
    private final ConstraintLayout stampContainer;
    private final TextView stampValue;
    private final TextView triggered;
    private final TextView typeLabel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticsCodeCellView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticsCodeCellView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsCodeCellView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DiagnosticDetailCodeCellBinding diagnosticDetailCodeCellBindingInflate = DiagnosticDetailCodeCellBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(diagnosticDetailCodeCellBindingInflate, "inflate(...)");
        this.binding = diagnosticDetailCodeCellBindingInflate;
        TextView typeLabel = diagnosticDetailCodeCellBindingInflate.typeLabel;
        Intrinsics.checkNotNullExpressionValue(typeLabel, "typeLabel");
        this.typeLabel = typeLabel;
        TextView codeDescription = diagnosticDetailCodeCellBindingInflate.codeDescription;
        Intrinsics.checkNotNullExpressionValue(codeDescription, "codeDescription");
        this.codeDescription = codeDescription;
        ConstraintLayout stampContainer = diagnosticDetailCodeCellBindingInflate.stampContainer;
        Intrinsics.checkNotNullExpressionValue(stampContainer, "stampContainer");
        this.stampContainer = stampContainer;
        LinearLayout codeExpandFooter = diagnosticDetailCodeCellBindingInflate.codeExpandFooter;
        Intrinsics.checkNotNullExpressionValue(codeExpandFooter, "codeExpandFooter");
        this.codeExpandFooter = codeExpandFooter;
        TextView stampValue = diagnosticDetailCodeCellBindingInflate.stampValue;
        Intrinsics.checkNotNullExpressionValue(stampValue, "stampValue");
        this.stampValue = stampValue;
        TextView triggered = diagnosticDetailCodeCellBindingInflate.triggered;
        Intrinsics.checkNotNullExpressionValue(triggered, "triggered");
        this.triggered = triggered;
        TextView note = diagnosticDetailCodeCellBindingInflate.note;
        Intrinsics.checkNotNullExpressionValue(note, "note");
        this.note = note;
        ImageView codeExpandArrow = diagnosticDetailCodeCellBindingInflate.codeExpandArrow;
        Intrinsics.checkNotNullExpressionValue(codeExpandArrow, "codeExpandArrow");
        this.codeExpandArrow = codeExpandArrow;
        TextView code = diagnosticDetailCodeCellBindingInflate.code;
        Intrinsics.checkNotNullExpressionValue(code, "code");
        this.code = code;
    }

    public /* synthetic */ DiagnosticsCodeCellView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void bind(DTCViewModel dtc, final CodesAdapter.CodesTabListener listener, final int index) {
        String providerAnnotation;
        Intrinsics.checkNotNullParameter(dtc, "dtc");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        code(dtc);
        this.typeLabel.setText(dtc.getStatusType());
        TextView textView = this.codeDescription;
        DiagnosticTroubleCode dtc2 = dtc.getDtc();
        textView.setText(dtc2 != null ? dtc2.getDescription() : null);
        this.stampContainer.setVisibility((dtc.getIsExpandable() && dtc.getExpanded()) ? 0 : 8);
        this.codeExpandFooter.setVisibility(dtc.getIsExpandable() ? 0 : 8);
        this.codeDescription.setMaxLines((dtc.getIsExpandable() && dtc.getExpanded()) ? Integer.MAX_VALUE : 2);
        this.stampValue.setText(!StringsKt.isBlank(dtc.getStampValue()) ? dtc.getStampValue() : null);
        this.stampValue.setVisibility(!StringsKt.isBlank(dtc.getStampValue()) ? 0 : 8);
        this.triggered.setVisibility(!StringsKt.isBlank(dtc.getStampValue()) ? 0 : 8);
        TextView textView2 = this.note;
        DiagnosticTroubleCode dtc3 = dtc.getDtc();
        String providerAnnotation2 = dtc3 != null ? dtc3.getProviderAnnotation() : null;
        if (providerAnnotation2 == null || providerAnnotation2.length() == 0) {
            providerAnnotation = null;
        } else {
            DiagnosticTroubleCode dtc4 = dtc.getDtc();
            providerAnnotation = dtc4 != null ? dtc4.getProviderAnnotation() : null;
        }
        textView2.setText(providerAnnotation);
        TextView textView3 = this.note;
        DiagnosticTroubleCode dtc5 = dtc.getDtc();
        String providerAnnotation3 = dtc5 != null ? dtc5.getProviderAnnotation() : null;
        textView3.setVisibility((providerAnnotation3 == null || providerAnnotation3.length() == 0) ? 8 : 0);
        this.codeExpandArrow.setRotation(dtc.getExpanded() ? 90.0f : -90.0f);
        this.codeExpandFooter.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.diagnostic.history.report.DiagnosticsCodeCellView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.onExpandClicked(index);
            }
        });
    }

    private final void code(final DTCViewModel vm) {
        DiagnosticTroubleCode dtc = vm.getDtc();
        final String code = dtc != null ? dtc.getCode() : null;
        String str = code;
        if (str == null || str.length() == 0) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
        this.code.setText(spannableString);
        this.code.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.diagnostic.history.report.DiagnosticsCodeCellView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DiagnosticsCodeCellView.code$lambda$0(this.f$0, vm, code, view);
            }
        });
    }

    static final void code$lambda$0(DiagnosticsCodeCellView diagnosticsCodeCellView, DTCViewModel dTCViewModel, String str, View view) {
        CodesAdapter.CodesTabListener codesTabListener = diagnosticsCodeCellView.listener;
        if (codesTabListener != null) {
            DiagnosticsScanReport report = dTCViewModel.getReport();
            codesTabListener.onDTCLinkClicked(report != null ? report.getVehicleInfo() : null, str, dTCViewModel.getCodeSearchUrl());
        }
    }

    public final void checkEllipsized() {
        if (Intrinsics.areEqual((Object) ViewExtensionsKt.isEllipsized(this.codeDescription), (Object) true)) {
            this.codeExpandFooter.setVisibility(0);
        }
    }
}
