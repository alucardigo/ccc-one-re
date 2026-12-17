package com.cccis.cccone.views.vinScan.selectWorkfile;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.cccis.cccone.databinding.SelectWorkfileViewBinding;
import com.cccis.framework.ui.AdjustableListView;
import com.cccis.framework.ui.android.ListDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectWorkfileView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u0016\u0010\u001e\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileView;", "Landroid/widget/LinearLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/SelectWorkfileViewBinding;", "workfilesList", "Landroid/widget/ListView;", "getWorkfilesList", "()Landroid/widget/ListView;", "newWorkfileBtn", "Landroid/widget/Button;", "getNewWorkfileBtn", "()Landroid/widget/Button;", "viewModels", "", "Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileCellViewModel;", "getViewModels", "()Ljava/util/List;", "setViewModels", "(Ljava/util/List;)V", "setDataSource", "", "dataSource", "bindData", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectWorkfileView extends LinearLayout {
    public static final int $stable = 8;
    private final SelectWorkfileViewBinding binding;
    private List<SelectWorkfileCellViewModel> viewModels;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectWorkfileView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectWorkfileView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectWorkfileView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        SelectWorkfileViewBinding selectWorkfileViewBindingInflate = SelectWorkfileViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(selectWorkfileViewBindingInflate, "inflate(...)");
        this.binding = selectWorkfileViewBindingInflate;
    }

    public /* synthetic */ SelectWorkfileView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ListView getWorkfilesList() {
        AdjustableListView workfilesList = this.binding.workfilesList;
        Intrinsics.checkNotNullExpressionValue(workfilesList, "workfilesList");
        return workfilesList;
    }

    public final Button getNewWorkfileBtn() {
        Button newWorkfileBtn = this.binding.newWorkfileBtn;
        Intrinsics.checkNotNullExpressionValue(newWorkfileBtn, "newWorkfileBtn");
        return newWorkfileBtn;
    }

    public final List<SelectWorkfileCellViewModel> getViewModels() {
        return this.viewModels;
    }

    public final void setViewModels(List<SelectWorkfileCellViewModel> list) {
        this.viewModels = list;
    }

    public final void setDataSource(List<SelectWorkfileCellViewModel> dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.viewModels = dataSource;
        bindData(dataSource);
    }

    private final void bindData(List<SelectWorkfileCellViewModel> dataSource) {
        this.binding.workfilesList.setAdapter((ListAdapter) new ListDataSource<SelectWorkfileCellViewModel>(dataSource, this) { // from class: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileView.bindData.1
            final /* synthetic */ List<SelectWorkfileCellViewModel> $dataSource;
            final /* synthetic */ SelectWorkfileView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dataSource);
                this.$dataSource = dataSource;
                this.this$0 = this;
            }

            @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                SelectWorkfileCellViewModel selectWorkfileCellViewModel = this.$dataSource.get(i);
                Context context = this.this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                SelectWorkfileCellView selectWorkfileCellView = new SelectWorkfileCellView(context, null, 0, 6, null);
                selectWorkfileCellView.setDataSource(selectWorkfileCellViewModel);
                return selectWorkfileCellView;
            }
        });
    }
}
