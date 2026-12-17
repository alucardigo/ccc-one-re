package com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DualColumnPickerViewAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0012\u0012\u000e\u0012\f0\u0003R\b\u0012\u0004\u0012\u0002H\u00010\u00000\u0002:\u0001)BA\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u001c\u001a\f0\u0003R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016J\"\u0010 \u001a\u00020!2\u0010\u0010\"\u001a\f0\u0003R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010#\u001a\u00020\u000bH\u0016J\u0010\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000bH\u0016J\b\u0010%\u001a\u00020\u000bH\u0016J\u001e\u0010&\u001a\u00020!2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/views/DualColumnPickerViewAdapter;", "T", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/views/DualColumnPickerViewAdapter$ViewHolder;", "context", "Landroid/content/Context;", FirebaseAnalytics.Param.ITEMS, "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "textAlignment", "", "itemHeight", "textSize", "", "<init>", "(Landroid/content/Context;Ljava/util/List;Landroidx/recyclerview/widget/RecyclerView;IIF)V", "getContext", "()Landroid/content/Context;", "getItems", "()Ljava/util/List;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "centerIndex", "getCenterIndex", "()I", "setCenterIndex", "(I)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "position", "getItemViewType", "getItemCount", "onCenterIndexChanged", "firstVisibleIndex", "lastVisibleIndex", "ViewHolder", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DualColumnPickerViewAdapter<T> extends RecyclerView.Adapter<DualColumnPickerViewAdapter<T>.ViewHolder> {
    public static final int $stable = 8;
    private int centerIndex;
    private final Context context;
    private final int itemHeight;
    private final List<T> items;
    private final RecyclerView recyclerView;
    private final int textAlignment;
    private final float textSize;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DualColumnPickerViewAdapter(Context context, List<? extends T> items, RecyclerView recyclerView, int i, int i2, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.context = context;
        this.items = items;
        this.recyclerView = recyclerView;
        this.textAlignment = i;
        this.itemHeight = i2;
        this.textSize = f;
    }

    public final Context getContext() {
        return this.context;
    }

    public final List<T> getItems() {
        return this.items;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public /* synthetic */ DualColumnPickerViewAdapter(Context context, List list, RecyclerView recyclerView, int i, int i2, float f, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, list, recyclerView, i, (i3 & 16) != 0 ? (int) ScreenUtil.convertDipToPixel(context, 38.0f) : i2, (i3 & 32) != 0 ? ScreenUtil.convertSpToPixel(context, 15.0f) : f);
    }

    public final int getCenterIndex() {
        return this.centerIndex;
    }

    public final void setCenterIndex(int i) {
        this.centerIndex = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public DualColumnPickerViewAdapter<T>.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.simple_list_item_1, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(DualColumnPickerViewAdapter<T>.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getTextView().setText(String.valueOf(this.items.get(position)));
        holder.getTextView().setTypeface(null, 0);
        holder.getTextView().setTextSize(2, 22.0f);
        holder.getTextView().setTextColor(ContextCompat.getColor(this.context, com.cccis.cccone.R.color.primaryText));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    public final void onCenterIndexChanged(int centerIndex, int firstVisibleIndex, int lastVisibleIndex) {
        this.centerIndex = centerIndex;
        notifyItemRangeChanged(firstVisibleIndex, (lastVisibleIndex - firstVisibleIndex) + 1);
    }

    /* JADX INFO: compiled from: DualColumnPickerViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/views/DualColumnPickerViewAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/views/DualColumnPickerViewAdapter;Landroid/view/View;)V", "textView", "Landroid/widget/TextView;", "getTextView", "()Landroid/widget/TextView;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView textView;
        final /* synthetic */ DualColumnPickerViewAdapter<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DualColumnPickerViewAdapter dualColumnPickerViewAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = dualColumnPickerViewAdapter;
            int iConvertDipToPixel = (int) ScreenUtil.convertDipToPixel(dualColumnPickerViewAdapter.getContext(), 10.0f);
            View viewFindViewById = itemView.findViewById(R.id.text1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            this.textView = textView;
            textView.setTextAlignment(dualColumnPickerViewAdapter.textAlignment);
            textView.getLayoutParams().height = dualColumnPickerViewAdapter.itemHeight;
            textView.setTextSize(dualColumnPickerViewAdapter.textSize);
            textView.setPadding(iConvertDipToPixel, 0, iConvertDipToPixel, 0);
        }

        public final TextView getTextView() {
            return this.textView;
        }
    }
}
