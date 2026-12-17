package com.cccis.cccone.xrfmobile.app.composeUI;

import androidx.compose.runtime.RememberObserver;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComposeViewModelStoreOwner.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/xrfmobile/app/composeUI/ComposeViewModelStoreOwner;", "Landroidx/lifecycle/ViewModelStoreOwner;", "Landroidx/compose/runtime/RememberObserver;", "<init>", "()V", "viewModelStore", "Landroidx/lifecycle/ViewModelStore;", "getViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "onAbandoned", "", "onForgotten", "onRemembered", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComposeViewModelStoreOwner implements ViewModelStoreOwner, RememberObserver {
    public static final int $stable = 8;
    private final ViewModelStore viewModelStore = new ViewModelStore();

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return this.viewModelStore;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
        getViewModelStore().clear();
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
        getViewModelStore().clear();
    }
}
