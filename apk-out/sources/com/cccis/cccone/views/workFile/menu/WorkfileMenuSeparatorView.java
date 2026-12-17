package com.cccis.cccone.views.workFile.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileMenuCellItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0007\u001a\u00020\u0000X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuSeparatorView;", "Landroid/widget/FrameLayout;", "Lcom/cccis/cccone/views/workFile/menu/IWorkfileMenuCell;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Promotion.ACTION_VIEW, "getView", "()Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuSeparatorView;", "bindData", "", "itemModel", "Lcom/cccis/cccone/views/workFile/viewModels/IWorkfileMenuItem;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileMenuSeparatorView extends FrameLayout implements IWorkfileMenuCell {
    public static final int $stable = 8;
    private final WorkfileMenuSeparatorView view;

    @Override // com.cccis.cccone.views.workFile.menu.IWorkfileMenuCell
    public void bindData(IWorkfileMenuItem itemModel) {
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileMenuSeparatorView(Context ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.view = this;
        LayoutInflater.from(ctx).inflate(R.layout.workfile_menu_separator, this);
    }

    @Override // com.cccis.cccone.views.workFile.menu.IWorkfileMenuCell
    public WorkfileMenuSeparatorView getView() {
        return this.view;
    }
}
