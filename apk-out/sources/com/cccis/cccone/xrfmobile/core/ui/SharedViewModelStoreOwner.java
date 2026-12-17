package com.cccis.cccone.xrfmobile.core.ui;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SharedViewModelStoreOwner.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/SharedViewModelStoreOwner;", "T", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/ViewModelStoreOwner;", "viewModel", "<init>", "(Landroidx/lifecycle/ViewModel;)V", "viewModelStore", "Landroidx/lifecycle/ViewModelStore;", "getViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "key", "", "getKey", "()Ljava/lang/String;", "instance", "getInstance", "()Landroidx/lifecycle/ViewModel;", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SharedViewModelStoreOwner<T extends ViewModel> implements ViewModelStoreOwner {
    private final String key;
    private final ViewModelStore viewModelStore;

    public SharedViewModelStoreOwner(T viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModelStore = new ViewModelStore();
        String simpleName = Reflection.getOrCreateKotlinClass(viewModel.getClass()).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        this.key = simpleName;
        getViewModelStore().put(simpleName, viewModel);
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return this.viewModelStore;
    }

    protected final String getKey() {
        return this.key;
    }

    public T getInstance() {
        T t = (T) getViewModelStore().get(this.key);
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.cccis.cccone.xrfmobile.core.ui.SharedViewModelStoreOwner");
        return t;
    }
}
