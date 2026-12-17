package com.cccis.framework.ui;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0005J\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/framework/ui/ViewExtensions;", "", "<init>", "()V", "firstChildOrNull", "Landroid/view/View;", "firstChild", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ViewExtensions {
    public static final ViewExtensions INSTANCE = new ViewExtensions();

    private ViewExtensions() {
    }

    public final View firstChildOrNull(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return null;
        }
        return viewGroup.getChildAt(0);
    }

    public final View firstChild(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        View viewFirstChildOrNull = firstChildOrNull(view);
        if (viewFirstChildOrNull != null) {
            return viewFirstChildOrNull;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}
