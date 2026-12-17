package com.airbnb.epoxy;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModelCollector.kt */
/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/airbnb/epoxy/ModelCollector;", "", ProductAction.ACTION_ADD, "", "model", "Lcom/airbnb/epoxy/EpoxyModel;", "epoxy-adapter_release"}, k = 1, mv = {1, 4, 2})
public interface ModelCollector {
    void add(EpoxyModel<?> model);
}
