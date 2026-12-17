package com.cccis.cccone.views.feedback;

import com.cccis.cccone.views.common.IViewComponent;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import dagger.Subcomponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Subcomponent(modules = {FeedbackModule.class})
@ViewScope
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \t2\u00020\u00012\u00020\u0002:\u0002\b\tJ\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/feedback/FeedbackComponent;", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "Lcom/cccis/cccone/views/common/IViewComponent;", "inject", "", "instance", "Lcom/cccis/cccone/views/feedback/FeedbackActivity;", "Lcom/cccis/cccone/views/feedback/SubmitFeedbackViewModel;", "Factory", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeedbackComponent extends IDaggerComponent, IViewComponent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: FeedbackComponent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/feedback/FeedbackComponent$Factory;", "", "create", "Lcom/cccis/cccone/views/feedback/FeedbackComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Subcomponent.Factory
    public interface Factory {
        FeedbackComponent create();
    }

    void inject(FeedbackActivity instance);

    void inject(SubmitFeedbackViewModel instance);

    /* JADX INFO: compiled from: FeedbackComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/feedback/FeedbackComponent$Companion;", "", "<init>", "()V", "inject", "", "instance", "component", "Lcom/cccis/cccone/views/feedback/FeedbackComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void inject(Object instance, FeedbackComponent component) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(component, "component");
            if (instance instanceof FeedbackActivity) {
                component.inject((FeedbackActivity) instance);
            } else if (instance instanceof SubmitFeedbackViewModel) {
                component.inject((SubmitFeedbackViewModel) instance);
            } else {
                IViewComponent.INSTANCE.inject(instance, component);
            }
        }
    }
}
