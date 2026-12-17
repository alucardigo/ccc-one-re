package com.cccis.framework.ui.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.BindingAdapter;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.objectModel.Resource;
import com.cccis.framework.core.android.tools.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BindingAdapters.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a%\u0010\t\u001a\u00020\u0001*\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\r\u001a\u0014\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\fH\u0007\u001a\u0014\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\fH\u0007\u001a\u0014\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\fH\u0007\u001a\u001d\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\u0016\u001a9\u0010\u0017\u001a\u00020\u0001*\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0002\u0010 ¨\u0006!"}, d2 = {"setVisibilityGoneWhen", "", "Landroid/view/View;", "condition", "", "(Landroid/view/View;Ljava/lang/Boolean;)V", "setVisibilityVisibleWhen", "setVisibleWhenOrInvisible", "setEnabledWhen", "frameBorder", "isBordered", "borderDim", "", "(Landroid/view/View;Ljava/lang/Boolean;Ljava/lang/Float;)V", "setLayoutMarginTop", "topMargin", "setLayoutWidth", "width", "setLayoutHeight", "height", "hitRectIncrease", "extraSpace", "(Landroid/view/View;Ljava/lang/Float;)V", "loadBackgroundWhen", "Landroid/view/ViewGroup;", "loader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "backgroundCondition", "resource", "Lcom/cccis/framework/core/android/objectModel/Resource;", "options", "Lcom/cccis/framework/core/android/imaging/Options;", "(Landroid/view/ViewGroup;Lcom/cccis/framework/core/android/imaging/ImageLoader;Ljava/lang/Boolean;Lcom/cccis/framework/core/android/objectModel/Resource;Lcom/cccis/framework/core/android/imaging/Options;)V", "FrameworkUI"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BindingAdaptersKt {
    @BindingAdapter({"isGoneWhen"})
    public static final void setVisibilityGoneWhen(View view, Boolean bool) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(Intrinsics.areEqual((Object) bool, (Object) true) ? 8 : 0);
    }

    @BindingAdapter({"isVisibleWhen"})
    public static final void setVisibilityVisibleWhen(View view, Boolean bool) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(Intrinsics.areEqual((Object) bool, (Object) true) ? 0 : 8);
    }

    @BindingAdapter({"isVisibleWhen_orInvisible"})
    public static final void setVisibleWhenOrInvisible(View view, Boolean bool) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(Intrinsics.areEqual((Object) bool, (Object) true) ? 0 : 4);
    }

    @BindingAdapter({"isEnabledWhen"})
    public static final void setEnabledWhen(View view, Boolean bool) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setEnabled(Intrinsics.areEqual((Object) bool, (Object) true));
    }

    @BindingAdapter({"frameBorder", "frameBorderDp"})
    public static final void frameBorder(View view, Boolean bool, Float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (!Intrinsics.areEqual((Object) bool, (Object) true) || f == null) {
            return;
        }
        int iFloatValue = (int) f.floatValue();
        view.setPadding(iFloatValue, iFloatValue, iFloatValue, iFloatValue);
    }

    @BindingAdapter({"android:layout_marginTop"})
    public static final void setLayoutMarginTop(View view, float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(layoutParams2.leftMargin, (int) f, layoutParams2.rightMargin, layoutParams2.bottomMargin);
            view.setLayoutParams(layoutParams2);
        }
    }

    @BindingAdapter({"android:layout_width"})
    public static final void setLayoutWidth(View view, float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) f;
            view.setLayoutParams(layoutParams);
        }
    }

    @BindingAdapter({"android:layout_height"})
    public static final void setLayoutHeight(View view, float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (int) f;
            view.setLayoutParams(layoutParams);
        }
    }

    @BindingAdapter({"hitRectIncrease"})
    public static final void hitRectIncrease(View view, Float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (f != null) {
            ViewExtensionsKt.addTouchableArea(view, (int) f.floatValue());
        }
    }

    @BindingAdapter({"loader", "backgroundCondition", "resource", "options"})
    public static final void loadBackgroundWhen(ViewGroup viewGroup, ImageLoader imageLoader, Boolean bool, Resource resource, Options options) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (imageLoader == null || resource == null || !Intrinsics.areEqual((Object) bool, (Object) true)) {
            return;
        }
        ImageLoader.load$default(imageLoader, resource, viewGroup, options, null, 8, null);
    }
}
