package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.ElasticCoordinatorLayout;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.SwipeLayoutEx;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsViewModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WorkfileWorkorderDetailBinding extends ViewDataBinding {
    public final ElasticCoordinatorLayout coordinatorLayout;
    public final CardView cvToolbar;
    public final SwipeLayoutEx foregroundView;

    @Bindable
    protected WorkOrderDetailsViewModel mViewModel;
    public final RecyclerView recyclerView;
    public final Button swipeIndicatorView;

    public abstract void setViewModel(WorkOrderDetailsViewModel workOrderDetailsViewModel);

    protected WorkfileWorkorderDetailBinding(Object obj, View view, int i, ElasticCoordinatorLayout elasticCoordinatorLayout, CardView cardView, SwipeLayoutEx swipeLayoutEx, RecyclerView recyclerView, Button button) {
        super(obj, view, i);
        this.coordinatorLayout = elasticCoordinatorLayout;
        this.cvToolbar = cardView;
        this.foregroundView = swipeLayoutEx;
        this.recyclerView = recyclerView;
        this.swipeIndicatorView = button;
    }

    public WorkOrderDetailsViewModel getViewModel() {
        return this.mViewModel;
    }

    public static WorkfileWorkorderDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileWorkorderDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (WorkfileWorkorderDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_workorder_detail, viewGroup, z, obj);
    }

    public static WorkfileWorkorderDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileWorkorderDetailBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (WorkfileWorkorderDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.workfile_workorder_detail, null, false, obj);
    }

    public static WorkfileWorkorderDetailBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static WorkfileWorkorderDetailBinding bind(View view, Object obj) {
        return (WorkfileWorkorderDetailBinding) bind(obj, view, R.layout.workfile_workorder_detail);
    }
}
