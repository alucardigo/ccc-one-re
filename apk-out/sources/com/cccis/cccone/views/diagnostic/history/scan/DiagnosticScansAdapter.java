package com.cccis.cccone.views.diagnostic.history.scan;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.views.diagnostic.history.DiagnosticView;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScansAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0011H\u0016J\u0010\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0011H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScansAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScanViewHolder;", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "delegate", "Lcom/cccis/cccone/views/diagnostic/history/DiagnosticView$Delegate;", "<init>", "(Ljava/util/List;Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;Lcom/cccis/cccone/views/diagnostic/history/DiagnosticView$Delegate;)V", "itemsList", "Ljava/util/ArrayList;", "Lcom/cccis/cccone/views/diagnostic/history/scan/IDiagnosticScanModel;", "Lkotlin/collections/ArrayList;", "nonItemsInItemsList", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemCount", "showItemsWarning", "", "getShowItemsWarning", "()Z", "onBindViewHolder", "", "holder", "position", "getItemViewType", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticScansAdapter extends RecyclerView.Adapter<DiagnosticScanViewHolder> {
    public static final int $stable = 8;
    private final BitmapProviderFactory bitmapProviderFactory;
    private final DiagnosticView.Delegate delegate;
    private final ArrayList<IDiagnosticScanModel> itemsList;
    private final int nonItemsInItemsList;

    public DiagnosticScansAdapter(List<DiagnosticScan> items, BitmapProviderFactory bitmapProviderFactory, DiagnosticView.Delegate delegate) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(bitmapProviderFactory, "bitmapProviderFactory");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.bitmapProviderFactory = bitmapProviderFactory;
        this.delegate = delegate;
        ArrayList<IDiagnosticScanModel> arrayList = new ArrayList<>();
        arrayList.add(new HeaderDiagnosticScanModel(0, null, items.size()));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(new DiagnosticScanModel(2, (DiagnosticScan) it.next()));
        }
        arrayList.add(new DiagnosticScanModel(1, null));
        this.itemsList = arrayList;
        this.nonItemsInItemsList = 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public DiagnosticScanViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return DiagnosticScanHolderFactory.INSTANCE.createInstanceForViewType(parent, viewType);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemsList.size();
    }

    private final boolean getShowItemsWarning() {
        return this.itemsList.size() - this.nonItemsInItemsList >= 100;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(DiagnosticScanViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z = position == this.itemsList.size() + (-2);
        IDiagnosticScanModel iDiagnosticScanModel = this.itemsList.get(position);
        Intrinsics.checkNotNullExpressionValue(iDiagnosticScanModel, "get(...)");
        holder.bind(iDiagnosticScanModel, this.bitmapProviderFactory, this.delegate, getShowItemsWarning(), z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.itemsList.get(position).getViewType();
    }
}
