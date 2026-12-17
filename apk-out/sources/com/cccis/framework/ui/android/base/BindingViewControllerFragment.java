package com.cccis.framework.ui.android.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.framework.ui.android.base.IBindableViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BindingViewControllerFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u001b\u001a\u0004\u0018\u0001H\u001c\"\b\b\u0002\u0010\u001c*\u00020\u001dH\u0004¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020 H'J&\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u00101\u001a\u00020.H\u0016R\u001c\u0010\b\u001a\u00028\u0000X\u0086.¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0012\u0010\u000e\u001a\u0004\u0018\u00018\u0001X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0011\u0010\u0010\u001a\u00028\u00018F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR/\u0010)\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020.0*X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/cccis/framework/ui/android/base/BindingViewControllerFragment;", "VM", "Lcom/cccis/framework/ui/android/base/IBindableViewModel;", "B", "Landroidx/databinding/ViewDataBinding;", "Lcom/cccis/framework/ui/android/base/ViewControllerFragment;", "<init>", "()V", "viewModel", "getViewModel", "()Lcom/cccis/framework/ui/android/base/IBindableViewModel;", "setViewModel", "(Lcom/cccis/framework/ui/android/base/IBindableViewModel;)V", "Lcom/cccis/framework/ui/android/base/IBindableViewModel;", "_binding", "Landroidx/databinding/ViewDataBinding;", "binding", "getBinding", "()Landroidx/databinding/ViewDataBinding;", "viewModelProvider", "Lkotlin/Function0;", "getViewModelProvider", "()Lkotlin/jvm/functions/Function0;", "argumentBundleKey", "", "getArgumentBundleKey", "()Ljava/lang/String;", "viewModelBundleArgumentProvider", "P", "Lcom/cccis/framework/ui/android/base/ParcelableObservable;", "()Lcom/cccis/framework/ui/android/base/ParcelableObservable;", "layoutResourceId", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onBind", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "viewBinding", "", "getOnBind", "()Lkotlin/jvm/functions/Function1;", "onDestroyView", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BindingViewControllerFragment<VM extends IBindableViewModel, B extends ViewDataBinding> extends ViewControllerFragment {
    private B _binding;
    private final String argumentBundleKey;
    private final Function1<B, Unit> onBind = new Function1() { // from class: com.cccis.framework.ui.android.base.BindingViewControllerFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return BindingViewControllerFragment.onBind$lambda$0((ViewDataBinding) obj);
        }
    };
    public VM viewModel;

    public abstract Function0<VM> getViewModelProvider();

    public abstract int layoutResourceId();

    public final VM getViewModel() {
        VM vm = this.viewModel;
        if (vm != null) {
            return vm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(VM vm) {
        Intrinsics.checkNotNullParameter(vm, "<set-?>");
        this.viewModel = vm;
    }

    public final B getBinding() {
        B b = this._binding;
        Intrinsics.checkNotNull(b);
        return b;
    }

    public String getArgumentBundleKey() {
        return this.argumentBundleKey;
    }

    protected final <P extends ParcelableObservable> P viewModelBundleArgumentProvider() {
        String argumentBundleKey = getArgumentBundleKey();
        if (argumentBundleKey != null) {
            return (P) requireArguments().getParcelable(argumentBundleKey);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setViewModel(getViewModelProvider().invoke());
        B b = (B) DataBindingUtil.inflate(inflater, layoutResourceId(), container, false);
        getOnBind().invoke(b);
        this._binding = b;
        return getBinding().getRoot();
    }

    static final Unit onBind$lambda$0(ViewDataBinding it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public Function1<B, Unit> getOnBind() {
        return this.onBind;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }
}
