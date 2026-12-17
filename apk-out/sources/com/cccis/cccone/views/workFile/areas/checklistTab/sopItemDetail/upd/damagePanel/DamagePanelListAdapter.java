package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.framework.ui.android.ListDataSource;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamagePanelViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelListAdapter;", "Lcom/cccis/framework/ui/android/ListDataSource;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelViewModel;", "context", "Landroid/content/Context;", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", FirebaseAnalytics.Param.ITEMS, "", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/domainobjects/Vehicle;Ljava/util/List;)V", "getContext", "()Landroid/content/Context;", "getVehicle", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "getView", "Landroid/view/View;", "i", "", Promotion.ACTION_VIEW, "viewGroup", "Landroid/view/ViewGroup;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamagePanelListAdapter extends ListDataSource<DamagePanelViewModel> {
    public static final int $stable = 8;
    private final Context context;
    private final Vehicle vehicle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DamagePanelListAdapter(Context context, Vehicle vehicle, List<DamagePanelViewModel> items) {
        super(items);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(items, "items");
        this.context = context;
        this.vehicle = vehicle;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        DamagePanelItemView damagePanelItemView;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        DamagePanelViewModel item = getItem(i);
        Intrinsics.checkNotNull(item);
        DamagePanelViewModel damagePanelViewModel = item;
        if (view == null) {
            damagePanelItemView = new DamagePanelItemView(this.context, null, 0, 6, null);
        } else {
            damagePanelItemView = (DamagePanelItemView) view;
        }
        damagePanelItemView.getDamagePanelText().setText(damagePanelViewModel.getDamagePanel().toString());
        damagePanelItemView.setImageDrawable(DamagePanelImageUtil.INSTANCE.getImageDrawable(this.context, damagePanelViewModel.getDamagePanel(), this.vehicle, false));
        damagePanelItemView.setSelectedImageDrawable(DamagePanelImageUtil.INSTANCE.getImageDrawable(this.context, damagePanelViewModel.getDamagePanel(), this.vehicle, true));
        damagePanelItemView.setViewModel(damagePanelViewModel);
        damagePanelItemView.setSelected(damagePanelViewModel.getIsSelected());
        return damagePanelItemView;
    }
}
