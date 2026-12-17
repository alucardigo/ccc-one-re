package com.airbnb.epoxy;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroupModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0016¢\u0006\u0002\u0010\u0003B\u0011\b\u0016\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/airbnb/epoxy/GroupModel;", "Lcom/airbnb/epoxy/EpoxyModelGroup;", "Lcom/airbnb/epoxy/ModelCollector;", "()V", "layoutRes", "", "(I)V", ProductAction.ACTION_ADD, "", "model", "Lcom/airbnb/epoxy/EpoxyModel;", "epoxy-adapter_release"}, k = 1, mv = {1, 4, 2})
public abstract class GroupModel extends EpoxyModelGroup implements ModelCollector {
    public GroupModel() {
    }

    public GroupModel(int i) {
        super(i);
    }

    @Override // com.airbnb.epoxy.ModelCollector
    public void add(EpoxyModel<?> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.addModel(model);
    }
}
