package com.cccis.cccone.views.common;

import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertViewController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.app.ui.views.alerts.longTitle.LongTitleAlertViewController;
import com.cccis.cccone.app.ui.views.alerts.session.SessionErrorAlertViewController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IViewComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\bH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/common/IViewComponent;", "", "inject", "", "instance", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "Lcom/cccis/cccone/app/ui/views/alerts/error/ErrorAlertViewController;", "Lcom/cccis/cccone/app/ui/views/alerts/session/SessionErrorAlertViewController;", "Lcom/cccis/cccone/app/ui/views/alerts/longTitle/LongTitleAlertViewController;", "Injector", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IViewComponent {

    /* JADX INFO: renamed from: Injector, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    void inject(ErrorAlertViewController instance);

    void inject(LoadingViewController instance);

    void inject(LongTitleAlertViewController instance);

    void inject(SessionErrorAlertViewController instance);

    /* JADX INFO: renamed from: com.cccis.cccone.views.common.IViewComponent$Injector, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IViewComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/common/IViewComponent$Injector;", "", "<init>", "()V", "inject", "", "instance", "component", "Lcom/cccis/cccone/views/common/IViewComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void inject(Object instance, IViewComponent component) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(component, "component");
            if (instance instanceof LoadingViewController) {
                component.inject((LoadingViewController) instance);
                return;
            }
            if (instance instanceof SessionErrorAlertViewController) {
                component.inject((SessionErrorAlertViewController) instance);
            } else if (instance instanceof ErrorAlertViewController) {
                component.inject((ErrorAlertViewController) instance);
            } else if (instance instanceof LongTitleAlertViewController) {
                component.inject((LongTitleAlertViewController) instance);
            }
        }
    }
}
