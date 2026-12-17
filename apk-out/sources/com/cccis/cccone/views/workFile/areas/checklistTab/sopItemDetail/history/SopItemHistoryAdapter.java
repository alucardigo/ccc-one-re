package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.photo.PhotoOverlay;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.common.async.AsyncProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemHistoryViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B%\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryItemModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryViewHolder;", "Landroid/view/View$OnClickListener;", "ctx", "Landroid/content/Context;", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", FirebaseAnalytics.Param.ITEMS, "", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;Ljava/util/List;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "onClick", "v", "Landroid/view/View;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemHistoryAdapter extends ListAdapter<SopItemHistoryItemModel, SopItemHistoryViewHolder> implements View.OnClickListener {
    public static final int $stable = 8;
    private final BitmapProviderFactory bitmapProviderFactory;
    private final Context ctx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemHistoryAdapter(Context ctx, BitmapProviderFactory bitmapProviderFactory, List<SopItemHistoryItemModel> items) {
        super(new SopItemHistoryDiffer());
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bitmapProviderFactory, "bitmapProviderFactory");
        Intrinsics.checkNotNullParameter(items, "items");
        this.ctx = ctx;
        this.bitmapProviderFactory = bitmapProviderFactory;
        submitList(items);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SopItemHistoryViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new SopItemHistoryViewHolder(new SopItemHistoryItemView(this.ctx), this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(SopItemHistoryViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SopItemHistoryItemView view = holder.getView();
        SopItemHistoryItemModel item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        view.bindData(item, this.bitmapProviderFactory);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        String guid;
        Intrinsics.checkNotNullParameter(v, "v");
        SopItemHistoryItemView sopItemHistoryItemView = v instanceof SopItemHistoryItemView ? (SopItemHistoryItemView) v : null;
        if (sopItemHistoryItemView == null || (guid = sopItemHistoryItemView.getGuid()) == null) {
            return;
        }
        Context context = this.ctx;
        AsyncProvider<Bitmap> asyncProviderCreate = this.bitmapProviderFactory.create(guid, false);
        Intrinsics.checkNotNullExpressionValue(asyncProviderCreate, "create(...)");
        new PhotoOverlay(context, asyncProviderCreate).show();
    }
}
