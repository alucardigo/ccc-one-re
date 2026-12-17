package com.cccis.cccone.views.common.roSearch;

import com.cccis.cccone.views.common.IViewComponent;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import dagger.Subcomponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoSearchComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Subcomponent(modules = {RoSearchModule.class})
@ViewScope
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \b2\u00020\u00012\u00020\u0002:\u0002\u0007\bJ\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/common/roSearch/RoSearchComponent;", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "Lcom/cccis/cccone/views/common/IViewComponent;", "inject", "", "instance", "Lcom/cccis/cccone/views/common/roSearch/RoSearchActivity;", "Factory", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RoSearchComponent extends IDaggerComponent, IViewComponent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: RoSearchComponent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/common/roSearch/RoSearchComponent$Factory;", "", "create", "Lcom/cccis/cccone/views/common/roSearch/RoSearchComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Subcomponent.Factory
    public interface Factory {
        RoSearchComponent create();
    }

    void inject(RoSearchActivity instance);

    /* JADX INFO: compiled from: RoSearchComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/common/roSearch/RoSearchComponent$Companion;", "", "<init>", "()V", "inject", "", "instance", "component", "Lcom/cccis/cccone/views/common/roSearch/RoSearchComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void inject(Object instance, RoSearchComponent component) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(component, "component");
            if (instance instanceof RoSearchActivity) {
                component.inject((RoSearchActivity) instance);
            } else {
                IViewComponent.INSTANCE.inject(instance, component);
            }
        }
    }
}
