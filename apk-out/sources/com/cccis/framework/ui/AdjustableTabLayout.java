package com.cccis.framework.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdjustableTabLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u00020\u0007H\u0003J\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¨\u0006\u0012"}, d2 = {"Lcom/cccis/framework/ui/AdjustableTabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isReconfigureNeeded", "", "getTabsWidthPx", "isAnyTabEllipsized", "addPadding", "", "getInternalTabStrip", "Landroid/view/ViewGroup;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdjustableTabLayout extends TabLayout {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdjustableTabLayout(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdjustableTabLayout(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustableTabLayout(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public /* synthetic */ AdjustableTabLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final boolean isReconfigureNeeded() {
        return ScreenUtil.convertPxToDip(getContext(), (float) (ScreenUtil.getScreenSize(getContext()).getWidth() - getTabsWidthPx())) > 42.0f;
    }

    private final int getTabsWidthPx() {
        ViewGroup internalTabStrip = getInternalTabStrip();
        if (internalTabStrip == null) {
            return Integer.MAX_VALUE;
        }
        int childCount = internalTabStrip.getChildCount();
        int measuredWidthAndState = 0;
        for (int i = 0; i < childCount; i++) {
            measuredWidthAndState += internalTabStrip.getChildAt(i).getMeasuredWidthAndState();
        }
        return measuredWidthAndState;
    }

    public final boolean isAnyTabEllipsized() {
        ViewGroup internalTabStrip = getInternalTabStrip();
        if (internalTabStrip != null) {
            int childCount = internalTabStrip.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = internalTabStrip.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
                List<View> subViewByClass = ViewUtil.getSubViewByClass((ViewGroup) childAt, TextView.class);
                Intrinsics.checkNotNullExpressionValue(subViewByClass, "getSubViewByClass(...)");
                for (View view : subViewByClass) {
                    TextView textView = view instanceof TextView ? (TextView) view : null;
                    if (textView != null) {
                        int lineCount = textView.getLineCount();
                        Layout layout = textView.getLayout();
                        if ((layout != null ? layout.getEllipsisCount(0) : 0) > lineCount) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void addPadding() {
        ViewGroup internalTabStrip = getInternalTabStrip();
        if (internalTabStrip != null) {
            int childCount = internalTabStrip.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = internalTabStrip.getChildAt(i);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) childAt;
                int paddingLeft = (int) (((double) viewGroup.getPaddingLeft()) * 1.5d);
                ViewCompat.setPaddingRelative(viewGroup, paddingLeft, viewGroup.getPaddingTop(), paddingLeft, viewGroup.getPaddingBottom());
            }
        }
    }

    public final ViewGroup getInternalTabStrip() {
        if (getChildCount() <= 0) {
            return null;
        }
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) childAt;
    }
}
