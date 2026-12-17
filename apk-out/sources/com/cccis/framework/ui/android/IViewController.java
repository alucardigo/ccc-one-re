package com.cccis.framework.ui.android;

import android.view.View;
import com.cccis.framework.core.android.objectModel.IDisposable;
import kotlin.Metadata;

/* JADX INFO: compiled from: Controllers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u0004R\u0012\u0010\u0005\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/android/IViewController;", "TView", "Landroid/view/View;", "Lcom/cccis/framework/ui/android/IController;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "viewContent", "getViewContent", "()Landroid/view/View;", "simpleClassName", "", "getSimpleClassName", "()Ljava/lang/String;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IViewController<TView extends View> extends IController, IDisposable {
    String getSimpleClassName();

    TView getViewContent();
}
