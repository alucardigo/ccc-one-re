package com.cccis.framework.ui.viewController;

import android.app.Activity;
import android.view.View;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.ui.android.IActivityViewController;
import kotlin.Metadata;

/* JADX INFO: compiled from: IViewControllerComponentProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/viewController/IViewControllerComponentProvider;", "", "getViewControllerComponent", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "viewController", "Lcom/cccis/framework/ui/android/IActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IViewControllerComponentProvider {
    IDaggerComponent getViewControllerComponent(IActivityViewController<Activity, View> viewController);
}
