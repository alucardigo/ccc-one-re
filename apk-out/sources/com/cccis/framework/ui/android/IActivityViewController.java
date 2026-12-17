package com.cccis.framework.ui.android;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: Controllers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\b\u0012\u0004\u0012\u0002H\u00030\u0005J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&R\u0012\u0010\u0006\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/android/IActivityViewController;", "TActivity", "Landroid/app/Activity;", "TView", "Landroid/view/View;", "Lcom/cccis/framework/ui/android/IViewController;", "activity", "getActivity", "()Landroid/app/Activity;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setBackIndicatorEnabled", "", "enable", "", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IActivityViewController<TActivity extends Activity, TView extends View> extends IViewController<TView> {
    TActivity getActivity();

    Context getContext();

    void setBackIndicatorEnabled(boolean enable);
}
