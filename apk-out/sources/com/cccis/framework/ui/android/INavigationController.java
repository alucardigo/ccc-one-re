package com.cccis.framework.ui.android;

import android.os.Bundle;
import com.cccis.framework.core.common.objectmodel.Action;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: INavigationController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH&J&\u0010\u000b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001e\u0010\u000b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\u001c\u0010\u000b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0014\u0010\u000b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H&J\u000e\u0010\u000e\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0007H&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\u0012\u001a\u00020\u0007H&J\f\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0005H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&R\u0018\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/android/INavigationController;", "", "showViewController", "", "viewController", "Lcom/cccis/framework/ui/android/ViewController;", "animated", "", "dismissViewController", "completion", "Lcom/cccis/framework/core/common/objectmodel/Action;", "pushViewController", "savedInstanceState", "Landroid/os/Bundle;", "popViewControllerAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "popViewController", "force", "canGoBack", "topViewController", "getTopViewController", "()Lcom/cccis/framework/ui/android/ViewController;", "requireTopViewController", "addListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/framework/ui/android/IViewControllerNavigatationListener;", "removeListener", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface INavigationController {
    void addListener(IViewControllerNavigatationListener listener);

    boolean canGoBack();

    void dismissViewController(boolean animated);

    void dismissViewController(boolean animated, Action completion);

    ViewController<?> getTopViewController();

    void popViewController();

    void popViewController(boolean force);

    void popViewController(boolean force, boolean animated);

    Object popViewControllerAsync(Continuation<? super Unit> continuation);

    boolean pushViewController(ViewController<?> viewController);

    boolean pushViewController(ViewController<?> viewController, Bundle savedInstanceState);

    boolean pushViewController(ViewController<?> viewController, Bundle savedInstanceState, boolean animated);

    boolean pushViewController(ViewController<?> viewController, boolean animated);

    void removeListener(IViewControllerNavigatationListener listener);

    ViewController<?> requireTopViewController();

    void showViewController(ViewController<?> viewController);

    void showViewController(ViewController<?> viewController, boolean animated);
}
