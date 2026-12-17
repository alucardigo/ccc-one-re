package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemHistoryViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", Promotion.ACTION_VIEW, "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryItemView;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryItemView;Landroid/view/View$OnClickListener;)V", "getView", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryItemView;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemHistoryViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemHistoryViewHolder(SopItemHistoryItemView view, View.OnClickListener listener) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        view.setOnClickListener(listener);
    }

    public final SopItemHistoryItemView getView() {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history.SopItemHistoryItemView");
        return (SopItemHistoryItemView) view;
    }
}
