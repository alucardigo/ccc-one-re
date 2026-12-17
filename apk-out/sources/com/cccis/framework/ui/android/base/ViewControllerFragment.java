package com.cccis.framework.ui.android.base;

import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewControllerFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/cccis/framework/ui/android/base/ViewControllerFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "getFragmentSelf", "Ljava/lang/ref/WeakReference;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ViewControllerFragment extends Fragment {
    public WeakReference<ViewControllerFragment> getFragmentSelf() {
        return new WeakReference<>(this);
    }
}
