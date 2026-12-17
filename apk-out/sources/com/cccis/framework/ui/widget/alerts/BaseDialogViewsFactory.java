package com.cccis.framework.ui.widget.alerts;

import android.content.Context;
import com.cccis.framework.core.android.tools.ContextUtil;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DialogViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u0003H\u0016R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00030\u00030\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0005R\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/BaseDialogViewsFactory;", "Lcom/cccis/framework/ui/widget/alerts/IDialogViewsFactory;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "contextRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "context", "getContext", "()Landroid/content/Context;", "setContext", "requireContext", "isContextValid", "", "()Z", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseDialogViewsFactory implements IDialogViewsFactory {
    private WeakReference<Context> contextRef;

    public BaseDialogViewsFactory(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.contextRef = new WeakReference<>(ctx);
    }

    @Override // com.cccis.framework.ui.widget.alerts.IDialogViewsFactory
    public Context getContext() {
        Context context = this.contextRef.get();
        if (context == null || !ContextUtil.isContextValid(context)) {
            return null;
        }
        return context;
    }

    @Override // com.cccis.framework.ui.widget.alerts.IDialogViewsFactory
    public void setContext(Context context) {
        this.contextRef = new WeakReference<>(context);
    }

    @Override // com.cccis.framework.ui.widget.alerts.IDialogViewsFactory
    public Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.cccis.framework.ui.widget.alerts.IDialogViewsFactory
    public boolean isContextValid() {
        return getContext() != null;
    }
}
