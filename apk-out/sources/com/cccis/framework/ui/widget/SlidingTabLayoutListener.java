package com.cccis.framework.ui.widget;

import android.view.View;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;

/* JADX INFO: compiled from: SlidingTabLayoutListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/widget/SlidingTabLayoutListener;", "", "onPrepareTabView", "", "tabView", "Landroid/view/View;", FirebaseAnalytics.Param.INDEX, "", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SlidingTabLayoutListener {
    void onPrepareTabView(View tabView, int index);
}
