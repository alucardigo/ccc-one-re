package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.cccis.framework.ui.android.ListDataSource;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemDashLightsDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/dashLights/DashLightsGridAdapter;", "Lcom/cccis/framework/ui/android/ListDataSource;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/dashLights/DashLightViewModel;", "ctx", "Landroid/content/Context;", "dashLights", "", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "getView", "Landroid/view/View;", "i", "", Promotion.ACTION_VIEW, "parent", "Landroid/view/ViewGroup;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DashLightsGridAdapter extends ListDataSource<DashLightViewModel> {
    public static final int $stable = 8;
    private final Context ctx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashLightsGridAdapter(Context ctx, List<DashLightViewModel> dashLights) {
        super(dashLights);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(dashLights, "dashLights");
        this.ctx = ctx;
    }

    @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
    public View getView(int i, View view, ViewGroup parent) {
        DashLightItemView dashLightItemView;
        if (view == null) {
            dashLightItemView = new DashLightItemView(this.ctx);
        } else {
            dashLightItemView = (DashLightItemView) view;
        }
        DashLightViewModel item = getItem(i);
        Intrinsics.checkNotNull(item);
        dashLightItemView.setViewModel(item);
        return dashLightItemView;
    }
}
