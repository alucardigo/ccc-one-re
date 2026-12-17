package com.cccis.framework.ui.android.base;

import android.R;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleFragmentActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\u000e\u001a\u00020\u0005H\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/cccis/framework/ui/android/base/SingleFragmentActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/framework/ui/android/base/ActivityFinishListener;", "getListener", "()Lcom/cccis/framework/ui/android/base/ActivityFinishListener;", "setListener", "(Lcom/cccis/framework/ui/android/base/ActivityFinishListener;)V", "finishAfterTransition", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SingleFragmentActivity extends AppCompatActivity {
    private ActivityFinishListener listener;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        super.onCreate(savedInstanceState);
        Serializable serializableExtra = getIntent().getSerializableExtra("key-view-controller-fragment-theme");
        if (serializableExtra != null) {
            setTheme(((Integer) serializableExtra).intValue());
        }
        Serializable serializableExtra2 = getIntent().getSerializableExtra("key-view-controller-fragment-class");
        Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type java.lang.Class<*>");
        Constructor<?>[] constructors = ((Class) serializableExtra2).getConstructors();
        Intrinsics.checkNotNullExpressionValue(constructors, "getConstructors(...)");
        Object objNewInstance = ((Constructor) ArraysKt.first(constructors)).newInstance(null);
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.cccis.framework.ui.android.base.ViewControllerFragment");
        ViewControllerFragment viewControllerFragment = (ViewControllerFragment) objNewInstance;
        viewControllerFragment.setArguments(getIntent().getBundleExtra("key-view-controller-fragment-args"));
        getSupportFragmentManager().beginTransaction().add(R.id.content, viewControllerFragment).commit();
    }

    public final ActivityFinishListener getListener() {
        return this.listener;
    }

    public final void setListener(ActivityFinishListener activityFinishListener) {
        this.listener = activityFinishListener;
    }

    @Override // android.app.Activity
    public void finishAfterTransition() {
        super.finishAfterTransition();
        ActivityFinishListener activityFinishListener = this.listener;
        if (activityFinishListener != null) {
            activityFinishListener.onActivityFinishing();
        }
    }
}
