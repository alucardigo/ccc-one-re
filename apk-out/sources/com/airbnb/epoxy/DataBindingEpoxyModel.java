package com.airbnb.epoxy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DataBindingEpoxyModel extends EpoxyModelWithHolder<DataBindingHolder> {
    protected abstract void setDataBindingVariables(ViewDataBinding viewDataBinding);

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder
    public /* bridge */ /* synthetic */ void bind(EpoxyHolder epoxyHolder, EpoxyModel epoxyModel) {
        bind((DataBindingHolder) epoxyHolder, (EpoxyModel<?>) epoxyModel);
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder
    public /* bridge */ /* synthetic */ void bind(EpoxyHolder epoxyHolder, List list) {
        bind((DataBindingHolder) epoxyHolder, (List<Object>) list);
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public /* bridge */ /* synthetic */ void bind(Object obj, EpoxyModel epoxyModel) {
        bind((DataBindingHolder) obj, (EpoxyModel<?>) epoxyModel);
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public /* bridge */ /* synthetic */ void bind(Object obj, List list) {
        bind((DataBindingHolder) obj, (List<Object>) list);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public View buildView(ViewGroup viewGroup) {
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()), getViewType(), viewGroup, false);
        View root = viewDataBindingInflate.getRoot();
        root.setTag(viewDataBindingInflate);
        return root;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void bind(DataBindingHolder dataBindingHolder) {
        setDataBindingVariables(dataBindingHolder.dataBinding);
        dataBindingHolder.dataBinding.executePendingBindings();
    }

    public void bind(DataBindingHolder dataBindingHolder, EpoxyModel<?> epoxyModel) {
        setDataBindingVariables(dataBindingHolder.dataBinding, epoxyModel);
        dataBindingHolder.dataBinding.executePendingBindings();
    }

    public void bind(DataBindingHolder dataBindingHolder, List<Object> list) {
        setDataBindingVariables(dataBindingHolder.dataBinding, list);
        dataBindingHolder.dataBinding.executePendingBindings();
    }

    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel<?> epoxyModel) {
        setDataBindingVariables(viewDataBinding);
    }

    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, List<Object> list) {
        setDataBindingVariables(viewDataBinding);
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingHolder dataBindingHolder) {
        dataBindingHolder.dataBinding.unbind();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModelWithHolder
    public final DataBindingHolder createNewHolder(ViewParent viewParent) {
        return new DataBindingHolder();
    }

    public static class DataBindingHolder extends EpoxyHolder {
        private ViewDataBinding dataBinding;

        public ViewDataBinding getDataBinding() {
            return this.dataBinding;
        }

        @Override // com.airbnb.epoxy.EpoxyHolder
        protected void bindView(View view) {
            this.dataBinding = (ViewDataBinding) view.getTag();
        }
    }
}
