package com.cccis.cccone.views.workFile.menu;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileMenuCellItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0000X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuSpacerView;", "Landroid/view/View;", "Lcom/cccis/cccone/views/workFile/menu/IWorkfileMenuCell;", "ctx", "Landroid/content/Context;", "heightPx", "", "<init>", "(Landroid/content/Context;I)V", "getHeightPx", "()I", Promotion.ACTION_VIEW, "getView", "()Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuSpacerView;", "bindData", "", "itemModel", "Lcom/cccis/cccone/views/workFile/viewModels/IWorkfileMenuItem;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileMenuSpacerView extends View implements IWorkfileMenuCell {
    public static final int $stable = 8;
    private final int heightPx;
    private final WorkfileMenuSpacerView view;

    @Override // com.cccis.cccone.views.workFile.menu.IWorkfileMenuCell
    public void bindData(IWorkfileMenuItem itemModel) {
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileMenuSpacerView(Context ctx, int i) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.heightPx = i;
        this.view = this;
        setLayoutParams(new LinearLayout.LayoutParams(-1, i));
    }

    public final int getHeightPx() {
        return this.heightPx;
    }

    @Override // com.cccis.cccone.views.workFile.menu.IWorkfileMenuCell
    public WorkfileMenuSpacerView getView() {
        return this.view;
    }
}
