package com.cccis.framework.ui.android;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IViewControllerNavigationListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/android/IViewControllerNavigatationListener;", "", "onNavigatingAsync", "", "fromViewController", "Lcom/cccis/framework/ui/android/ViewController;", "toViewController", "(Lcom/cccis/framework/ui/android/ViewController;Lcom/cccis/framework/ui/android/ViewController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IViewControllerNavigatationListener {
    Object onNavigatingAsync(ViewController<?> viewController, ViewController<?> viewController2, Continuation<? super Boolean> continuation);
}
