package com.cccis.cccone.views.diagnostic.history.scan;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.DiagnosticFilterGroupBinding;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsFilterGroup.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticsFilterGroup;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DiagnosticFilterGroupBinding;", "filterGroup", "Lcom/google/android/material/chip/ChipGroup;", "getFilterGroup", "()Lcom/google/android/material/chip/ChipGroup;", "fabFilter", "Lcom/google/android/material/floatingactionbutton/FloatingActionButton;", "getFabFilter", "()Lcom/google/android/material/floatingactionbutton/FloatingActionButton;", "delegate", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticsFilterGroup$Delegate;", "getDelegate", "()Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticsFilterGroup$Delegate;", "setDelegate", "(Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticsFilterGroup$Delegate;)V", "addFilters", "", "list", "", "", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticsFilterGroup extends CCCFrameLayout {
    public static final int $stable = 8;
    private final DiagnosticFilterGroupBinding binding;
    private Delegate delegate;
    private final FloatingActionButton fabFilter;
    private final ChipGroup filterGroup;

    /* JADX INFO: compiled from: DiagnosticsFilterGroup.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticsFilterGroup$Delegate;", "", "onRemoveFromFilterGroup", "", "txt", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onRemoveFromFilterGroup(String txt);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticsFilterGroup(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticsFilterGroup(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsFilterGroup(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DiagnosticFilterGroupBinding diagnosticFilterGroupBindingInflate = DiagnosticFilterGroupBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(diagnosticFilterGroupBindingInflate, "inflate(...)");
        this.binding = diagnosticFilterGroupBindingInflate;
        ChipGroup filterGroup = diagnosticFilterGroupBindingInflate.filterGroup;
        Intrinsics.checkNotNullExpressionValue(filterGroup, "filterGroup");
        this.filterGroup = filterGroup;
        FloatingActionButton fabFilter = diagnosticFilterGroupBindingInflate.fabFilter;
        Intrinsics.checkNotNullExpressionValue(fabFilter, "fabFilter");
        this.fabFilter = fabFilter;
    }

    public /* synthetic */ DiagnosticsFilterGroup(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ChipGroup getFilterGroup() {
        return this.filterGroup;
    }

    public final FloatingActionButton getFabFilter() {
        return this.fabFilter;
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    public final void addFilters(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        for (String str : list) {
            View viewInflate = View.inflate(getContext(), R.layout.diagnostic_filter_closeable, null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.google.android.material.chip.Chip");
            Chip chip = (Chip) viewInflate;
            chip.setText(str);
            chip.setOnCloseIconClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.diagnostic.history.scan.DiagnosticsFilterGroup$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DiagnosticsFilterGroup.addFilters$lambda$0$0(this.f$0, view);
                }
            });
            chip.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.diagnostic.history.scan.DiagnosticsFilterGroup$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DiagnosticsFilterGroup.addFilters$lambda$0$1(this.f$0, view);
                }
            });
            this.filterGroup.addView(chip);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFilters$lambda$0$0(DiagnosticsFilterGroup diagnosticsFilterGroup, View view) {
        diagnosticsFilterGroup.filterGroup.removeViewAt(diagnosticsFilterGroup.filterGroup.indexOfChild(view));
        Delegate delegate = diagnosticsFilterGroup.delegate;
        if (delegate != null) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.google.android.material.chip.Chip");
            delegate.onRemoveFromFilterGroup(((Chip) view).getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFilters$lambda$0$1(DiagnosticsFilterGroup diagnosticsFilterGroup, View view) {
        diagnosticsFilterGroup.filterGroup.removeViewAt(diagnosticsFilterGroup.filterGroup.indexOfChild(view));
        Delegate delegate = diagnosticsFilterGroup.delegate;
        if (delegate != null) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.google.android.material.chip.Chip");
            delegate.onRemoveFromFilterGroup(((Chip) view).getText().toString());
        }
    }
}
