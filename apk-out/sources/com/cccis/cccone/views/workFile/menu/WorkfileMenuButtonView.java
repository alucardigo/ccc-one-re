package com.cccis.cccone.views.workFile.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.WorkfileMenuButtonBinding;
import com.cccis.cccone.views.workFile.viewModels.ChecklistSopMenuItem;
import com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileMenuCellItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u0000X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuButtonView;", "Landroid/widget/FrameLayout;", "Lcom/cccis/cccone/views/workFile/menu/IWorkfileMenuCell;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileMenuButtonBinding;", Promotion.ACTION_VIEW, "getView", "()Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuButtonView;", "bindData", "", "itemModel", "Lcom/cccis/cccone/views/workFile/viewModels/IWorkfileMenuItem;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileMenuButtonView extends FrameLayout implements IWorkfileMenuCell {
    public static final int $stable = 8;
    private final WorkfileMenuButtonBinding binding;
    private final WorkfileMenuButtonView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileMenuButtonView(Context ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WorkfileMenuButtonBinding workfileMenuButtonBindingInflate = WorkfileMenuButtonBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(workfileMenuButtonBindingInflate, "inflate(...)");
        this.binding = workfileMenuButtonBindingInflate;
        this.view = this;
    }

    @Override // com.cccis.cccone.views.workFile.menu.IWorkfileMenuCell
    public WorkfileMenuButtonView getView() {
        return this.view;
    }

    @Override // com.cccis.cccone.views.workFile.menu.IWorkfileMenuCell
    public void bindData(IWorkfileMenuItem itemModel) {
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
        this.binding.buttonText.setText(itemModel.getTitle());
        TextView textView = this.binding.buttonText;
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setBackgroundColor(companion.getOrResolve(context, ((ChecklistSopMenuItem) itemModel).getColor()));
    }
}
