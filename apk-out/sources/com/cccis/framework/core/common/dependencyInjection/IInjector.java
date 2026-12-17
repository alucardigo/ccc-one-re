package com.cccis.framework.core.common.dependencyInjection;

import kotlin.Metadata;

/* JADX INFO: compiled from: IInjector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H&R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/common/dependencyInjection/IInjector;", "", "inject", "", "instance", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "daggerComponent", "getDaggerComponent", "()Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IInjector {
    IDaggerComponent createComponent(IDaggerComponent parentComponent);

    IDaggerComponent getDaggerComponent();

    void inject(Object instance, IDaggerComponent component);

    /* JADX INFO: compiled from: IInjector.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void inject$default(IInjector iInjector, Object obj, IDaggerComponent iDaggerComponent, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inject");
        }
        if ((i & 2) != 0) {
            iDaggerComponent = null;
        }
        iInjector.inject(obj, iDaggerComponent);
    }
}
