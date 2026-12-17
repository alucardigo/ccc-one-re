package com.cccis.framework.ui.views.logs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.cccis.framework.core.common.logs.ITraceLogItem;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.databinding.TraceLogFragmentBinding;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TraceLogFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0003H\u0016J\u0016\u0010\u001b\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001dH\u0016J0\u0010\u001e\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00112\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0019H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006%"}, d2 = {"Lcom/cccis/framework/ui/views/logs/TraceLogFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/cccis/framework/ui/views/logs/OnItemClickListener;", "Lcom/cccis/framework/core/common/logs/ITraceLogItem;", "Landroid/widget/AdapterView$OnItemSelectedListener;", "<init>", "()V", "_binding", "Lcom/cccis/framework/ui/databinding/TraceLogFragmentBinding;", "binding", "getBinding", "()Lcom/cccis/framework/ui/databinding/TraceLogFragmentBinding;", "listView", "Landroid/widget/ListView;", "getListView", "()Landroid/widget/ListView;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onItemClicked", "", "item", "onNothingSelected", "parent", "Landroid/widget/AdapterView;", "onItemSelected", Promotion.ACTION_VIEW, "position", "", "id", "", "onDestroyView", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TraceLogFragment extends Fragment implements OnItemClickListener<ITraceLogItem>, AdapterView.OnItemSelectedListener {
    private TraceLogFragmentBinding _binding;

    @Override // com.cccis.framework.ui.views.logs.OnItemClickListener
    public void onItemClicked(ITraceLogItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> parent) {
    }

    private final TraceLogFragmentBinding getBinding() {
        TraceLogFragmentBinding traceLogFragmentBinding = this._binding;
        Intrinsics.checkNotNull(traceLogFragmentBinding);
        return traceLogFragmentBinding;
    }

    public final ListView getListView() {
        ListView listView = getBinding().listView;
        Intrinsics.checkNotNullExpressionValue(listView, "listView");
        return listView;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.cccis.framework.ui.views.logs.LogsActivity");
        ITraceLogViewModel viewModel = ((LogsActivity) activity).getViewModel();
        this._binding = (TraceLogFragmentBinding) DataBindingUtil.inflate(LayoutInflater.from(getActivity()), R.layout.trace_log_fragment, container, false);
        getBinding().setModel(viewModel);
        getBinding().setLifecycleOwner(this);
        getBinding().listView.setAdapter((ListAdapter) new TraceLogListAdapter(viewModel.getVisibleItems(), this));
        View root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }
}
