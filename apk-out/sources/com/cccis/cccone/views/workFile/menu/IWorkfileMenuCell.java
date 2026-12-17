package com.cccis.cccone.views.workFile.menu;

import android.view.View;
import com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileMenuGroup.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/menu/IWorkfileMenuCell;", "", "bindData", "", "itemModel", "Lcom/cccis/cccone/views/workFile/viewModels/IWorkfileMenuItem;", Promotion.ACTION_VIEW, "Landroid/view/View;", "getView", "()Landroid/view/View;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileMenuCell {
    void bindData(IWorkfileMenuItem itemModel);

    View getView();
}
