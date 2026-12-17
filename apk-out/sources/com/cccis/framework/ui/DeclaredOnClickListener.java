package com.cccis.framework.ui;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeclaredClickListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u001a\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/cccis/framework/ui/DeclaredOnClickListener;", "Landroid/view/View$OnClickListener;", "mHostView", "Landroid/view/View;", "mMethodName", "", "<init>", "(Landroid/view/View;Ljava/lang/String;)V", "mResolvedMethod", "Ljava/lang/reflect/Method;", "mResolvedContext", "Landroid/content/Context;", "onClick", "", "v", "resolveMethod", "methodContext", "name", "Companion", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeclaredOnClickListener implements View.OnClickListener {
    public static final int NO_ID = -1;
    private final View mHostView;
    private final String mMethodName;
    private Context mResolvedContext;
    private Method mResolvedMethod;

    public DeclaredOnClickListener(View mHostView, String mMethodName) {
        Intrinsics.checkNotNullParameter(mHostView, "mHostView");
        Intrinsics.checkNotNullParameter(mMethodName, "mMethodName");
        this.mHostView = mHostView;
        this.mMethodName = mMethodName;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.mResolvedMethod == null) {
            resolveMethod(this.mHostView.getContext(), this.mMethodName);
        }
        try {
            Method method = this.mResolvedMethod;
            Intrinsics.checkNotNull(method);
            method.invoke(this.mResolvedContext, v);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e2) {
            throw new IllegalStateException("Could not execute method for android:onClick", e2);
        }
    }

    private final void resolveMethod(Context methodContext, String name) {
        String str;
        while (methodContext != null) {
            try {
                if (!methodContext.isRestricted()) {
                    this.mResolvedMethod = methodContext.getClass().getMethod(this.mMethodName, View.class);
                    this.mResolvedContext = methodContext;
                    return;
                }
            } catch (NoSuchMethodException unused) {
            }
            methodContext = methodContext instanceof ContextWrapper ? ((ContextWrapper) methodContext).getBaseContext() : null;
        }
        int id = this.mHostView.getId();
        if (id == -1) {
            str = "";
        } else {
            str = " with id " + this.mHostView.getContext().getResources().getResourceEntryName(id) + "'";
        }
        throw new IllegalStateException("Could not find method " + this.mMethodName + " (View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.mHostView.getClass() + str);
    }
}
