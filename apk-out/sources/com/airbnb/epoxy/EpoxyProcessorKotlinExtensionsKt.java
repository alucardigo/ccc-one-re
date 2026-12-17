package com.airbnb.epoxy;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EpoxyProcessorKotlinExtensions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a3\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\b2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"group", "", "Lcom/airbnb/epoxy/ModelCollector;", "modelInitializer", "Lkotlin/Function1;", "Lcom/airbnb/epoxy/GroupModelBuilder;", "Lkotlin/ExtensionFunctionType;", "layoutRes", "", "epoxy-adapter_release"}, k = 2, mv = {1, 4, 2})
public final class EpoxyProcessorKotlinExtensionsKt {
    public static final void group(ModelCollector group, Function1<? super GroupModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(group, "$this$group");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        GroupModel_ groupModel_ = new GroupModel_();
        modelInitializer.invoke(groupModel_);
        Unit unit = Unit.INSTANCE;
        group.add(groupModel_);
    }

    public static final void group(ModelCollector group, int i, Function1<? super GroupModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(group, "$this$group");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        GroupModel_ groupModel_ = new GroupModel_(i);
        modelInitializer.invoke(groupModel_);
        Unit unit = Unit.INSTANCE;
        group.add(groupModel_);
    }
}
