package com.cccis.cccone.app.ui.dataBinding;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EpoxyUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\u001a:\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001aH\u0010\t\u001a\u00020\u0006\"\f\b\u0000\u0010\n*\u0006\u0012\u0002\b\u00030\u000b*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\f2\u0006\u0010\r\u001a\u0002H\n2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\u0002\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"withBinding", "B", "Landroidx/databinding/ViewDataBinding;", "Lcom/airbnb/epoxy/DataBindingEpoxyModel$DataBindingHolder;", "block", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Lcom/airbnb/epoxy/DataBindingEpoxyModel$DataBindingHolder;Lkotlin/jvm/functions/Function1;)Landroidx/databinding/ViewDataBinding;", "create", "T", "Lcom/airbnb/epoxy/EpoxyModel;", "", "model", "build", "(Ljava/util/List;Lcom/airbnb/epoxy/EpoxyModel;Lkotlin/jvm/functions/Function1;)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EpoxyUtilKt {
    public static final /* synthetic */ <B extends ViewDataBinding> B withBinding(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, Function1<? super B, Unit> block) {
        Intrinsics.checkNotNullParameter(dataBindingHolder, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        ViewDataBinding dataBinding = dataBindingHolder.getDataBinding();
        Intrinsics.reifiedOperationMarker(1, "B");
        block.invoke(dataBinding);
        return dataBinding;
    }

    public static final <T extends EpoxyModel<?>> void create(List<EpoxyModel<?>> list, T model, Function1<? super T, Unit> build) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(build, "build");
        build.invoke(model);
        Unit unit = Unit.INSTANCE;
        list.add(model);
    }
}
