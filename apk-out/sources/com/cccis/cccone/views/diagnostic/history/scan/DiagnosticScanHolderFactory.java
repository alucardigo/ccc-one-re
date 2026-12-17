package com.cccis.cccone.views.diagnostic.history.scan;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScansAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScanHolderFactory;", "", "<init>", "()V", "createInstanceForViewType", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScanViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticScanHolderFactory {
    public static final int $stable = 0;
    public static final DiagnosticScanHolderFactory INSTANCE = new DiagnosticScanHolderFactory();

    private DiagnosticScanHolderFactory() {
    }

    public final DiagnosticScanViewHolder createInstanceForViewType(ViewGroup parent, int viewType) {
        DiagnosticScansHeader diagnosticScansHeader;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            diagnosticScansHeader = new DiagnosticScansHeader(context, null, 0, 6, null);
        } else if (viewType == 1) {
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            diagnosticScansHeader = new DiagnosticScansFooter(context2, null, 0, 6, null);
        } else if (viewType == 2) {
            Context context3 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            diagnosticScansHeader = new DiagnosticScanItemView(context3, null, 0, 6, null);
        } else {
            throw new IllegalArgumentException("DiagnosticScanHolderFactory does not support view-type: " + viewType);
        }
        return new DiagnosticScanViewHolder(viewType, diagnosticScansHeader);
    }
}
