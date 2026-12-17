package com.cccis.cccone.views.diagnostic.history.report;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.cccis.cccone.databinding.DiagnosticDetailCodeGroupFooterBinding;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScanReportViews.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsCodeGroupFooter;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DiagnosticDetailCodeGroupFooterBinding;", "bind", "", "isLast", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsCodeGroupFooter extends CCCFrameLayout {
    public static final int $stable = 8;
    private final DiagnosticDetailCodeGroupFooterBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticsCodeGroupFooter(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticsCodeGroupFooter(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsCodeGroupFooter(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DiagnosticDetailCodeGroupFooterBinding diagnosticDetailCodeGroupFooterBindingInflate = DiagnosticDetailCodeGroupFooterBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(diagnosticDetailCodeGroupFooterBindingInflate, "inflate(...)");
        this.binding = diagnosticDetailCodeGroupFooterBindingInflate;
    }

    public /* synthetic */ DiagnosticsCodeGroupFooter(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void bind(boolean isLast) {
        this.binding.codeGroupDashed.setVisibility(isLast ? 4 : 0);
    }
}
