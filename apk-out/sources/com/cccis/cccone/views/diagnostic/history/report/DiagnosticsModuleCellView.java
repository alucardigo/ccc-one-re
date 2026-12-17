package com.cccis.cccone.views.diagnostic.history.report;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.cccis.cccone.databinding.DiagnosticDetailModuleCellBinding;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticTroubleCode;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanModule;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScanReportViews.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsModuleCellView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DiagnosticDetailModuleCellBinding;", "scale", "", "titlePaddingNormal", "titlePaddingWhenDisabled", "moduleTitle", "Landroid/widget/TextView;", "noResponse", "moduleCount", "cellContainer", "Landroid/widget/RelativeLayout;", "rightArrow", "Landroid/widget/ImageView;", "bind", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportModulesViewModel;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/diagnostic/history/report/ModulesAdapter$ModulesTabListener;", "position", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsModuleCellView extends CCCFrameLayout {
    public static final int $stable = 8;
    private final DiagnosticDetailModuleCellBinding binding;
    private final RelativeLayout cellContainer;
    private final TextView moduleCount;
    private final TextView moduleTitle;
    private final TextView noResponse;
    private final ImageView rightArrow;
    private final float scale;
    private final int titlePaddingNormal;
    private final int titlePaddingWhenDisabled;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticsModuleCellView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticsModuleCellView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    static final void bind$lambda$1(View view) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsModuleCellView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DiagnosticDetailModuleCellBinding diagnosticDetailModuleCellBindingInflate = DiagnosticDetailModuleCellBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(diagnosticDetailModuleCellBindingInflate, "inflate(...)");
        this.binding = diagnosticDetailModuleCellBindingInflate;
        float f = getResources().getDisplayMetrics().density;
        this.scale = f;
        this.titlePaddingNormal = (int) (69.0f * f);
        this.titlePaddingWhenDisabled = (int) (123.0f * f);
        TextView moduleTitle = diagnosticDetailModuleCellBindingInflate.moduleTitle;
        Intrinsics.checkNotNullExpressionValue(moduleTitle, "moduleTitle");
        this.moduleTitle = moduleTitle;
        TextView noResponse = diagnosticDetailModuleCellBindingInflate.noResponse;
        Intrinsics.checkNotNullExpressionValue(noResponse, "noResponse");
        this.noResponse = noResponse;
        TextView moduleCount = diagnosticDetailModuleCellBindingInflate.moduleCount;
        Intrinsics.checkNotNullExpressionValue(moduleCount, "moduleCount");
        this.moduleCount = moduleCount;
        RelativeLayout cellContainer = diagnosticDetailModuleCellBindingInflate.cellContainer;
        Intrinsics.checkNotNullExpressionValue(cellContainer, "cellContainer");
        this.cellContainer = cellContainer;
        ImageView rightArrow = diagnosticDetailModuleCellBindingInflate.rightArrow;
        Intrinsics.checkNotNullExpressionValue(rightArrow, "rightArrow");
        this.rightArrow = rightArrow;
    }

    public /* synthetic */ DiagnosticsModuleCellView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void bind(DiagnosticsScanReportModulesViewModel data, final ModulesAdapter.ModulesTabListener listener, int position) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final DiagnosticsScanModule diagnosticsScanModule = data.getScanModulesForDisplay().get(position);
        List<DiagnosticTroubleCode> dtc = diagnosticsScanModule.getDtc();
        boolean z = dtc == null || dtc.isEmpty();
        this.moduleTitle.setEnabled(Intrinsics.areEqual((Object) diagnosticsScanModule.getScanCompleted(), (Object) true));
        this.noResponse.setVisibility(!Intrinsics.areEqual((Object) diagnosticsScanModule.getScanCompleted(), (Object) true) ? 0 : 4);
        int visibility = this.noResponse.getVisibility();
        TextView textView = this.moduleTitle;
        if (visibility == 0) {
            textView.setPadding(0, 0, this.titlePaddingWhenDisabled, 0);
        } else {
            textView.setPadding(0, 0, this.titlePaddingNormal, 0);
        }
        this.moduleCount.setVisibility(!Intrinsics.areEqual((Object) diagnosticsScanModule.getScanCompleted(), (Object) true) ? 4 : 0);
        TextView textView2 = this.moduleCount;
        if (z) {
            strValueOf = "0";
        } else {
            List<DiagnosticTroubleCode> dtc2 = diagnosticsScanModule.getDtc();
            Intrinsics.checkNotNull(dtc2);
            strValueOf = String.valueOf(dtc2.size());
        }
        textView2.setText(strValueOf);
        textView2.setBackground(z ? null : ResourcesCompat.getDrawable(textView2.getResources(), R.drawable.badge_background, null));
        if (z) {
            textView2.setTextColor(textView2.getResources().getColor(com.cccis.cccone.R.color.primaryText, null));
        } else {
            textView2.setTextColor(-1);
        }
        this.rightArrow.setVisibility(z ? 4 : 0);
        this.moduleTitle.setText(diagnosticsScanModule.getModuleName());
        if (z || !Intrinsics.areEqual((Object) diagnosticsScanModule.getScanCompleted(), (Object) true)) {
            this.cellContainer.setBackground(null);
            this.cellContainer.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.diagnostic.history.report.DiagnosticsModuleCellView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DiagnosticsModuleCellView.bind$lambda$1(view);
                }
            });
        } else {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
            this.cellContainer.setBackgroundResource(typedValue.resourceId);
            this.cellContainer.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.diagnostic.history.report.DiagnosticsModuleCellView$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    listener.onModuleWithDtcClicked(diagnosticsScanModule.getModuleName());
                }
            });
        }
    }
}
