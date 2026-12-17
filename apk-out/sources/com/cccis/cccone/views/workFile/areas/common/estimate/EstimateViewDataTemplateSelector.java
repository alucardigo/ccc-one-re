package com.cccis.cccone.views.workFile.areas.common.estimate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.ViewTemplateSelector;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EstimateViewAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/estimate/EstimateViewDataTemplateSelector;", "Lcom/cccis/cccone/app/ui/ViewTemplateSelector;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "layoutInflator", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "getViewForViewType", "Landroid/view/View;", "viewModelType", "", "parent", "Landroid/view/ViewGroup;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimateViewDataTemplateSelector implements ViewTemplateSelector {
    public static final int $stable = 8;
    private final Context context;
    private final LayoutInflater layoutInflator;

    public EstimateViewDataTemplateSelector(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.layoutInflator = LayoutInflater.from(context);
    }

    @Override // com.cccis.cccone.app.ui.ViewTemplateSelector
    public View getViewForViewType(int viewModelType, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewModelType == 0) {
            View viewInflate = this.layoutInflator.inflate(R.layout.workfile_estimate_line_header_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return viewInflate;
        }
        if (viewModelType == 1) {
            View viewInflate2 = this.layoutInflator.inflate(R.layout.workfile_estimate_totals_view, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return viewInflate2;
        }
        if (viewModelType == 2) {
            View viewInflate3 = this.layoutInflator.inflate(R.layout.workfile_estimate_line_cell_layout, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
            return viewInflate3;
        }
        return new FrameLayout(this.context);
    }
}
