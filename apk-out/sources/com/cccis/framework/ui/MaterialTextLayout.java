package com.cccis.framework.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MaterialTextLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0012H\u0002J\f\u0010\u0016\u001a\u00020\u0012*\u00020\u0017H\u0002R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/cccis/framework/ui/MaterialTextLayout;", "Lcom/google/android/material/textfield/TextInputLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "errorLeftMargin", "errorTopMargin", "errorBottomMargin", "privateErrorView", "Landroid/widget/TextView;", "getPrivateErrorView", "()Landroid/widget/TextView;", "setError", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "adjustErrorField", "dontClip", "Landroid/view/ViewGroup;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MaterialTextLayout extends TextInputLayout {
    private final int errorBottomMargin;
    private final int errorLeftMargin;
    private final int errorTopMargin;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaterialTextLayout(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaterialTextLayout(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialTextLayout(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.errorLeftMargin = ((int) ScreenUtil.convertDipToPixel(ctx, 4.0f)) * (-1);
        this.errorTopMargin = ((int) ScreenUtil.convertDipToPixel(ctx, 3.0f)) * (-1);
        this.errorBottomMargin = (int) ScreenUtil.convertDipToPixel(ctx, 0.0f);
    }

    public /* synthetic */ MaterialTextLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final TextView getPrivateErrorView() {
        return (TextView) findViewById(com.google.android.material.R.id.textinput_error);
    }

    @Override // com.google.android.material.textfield.TextInputLayout
    public void setError(CharSequence error) {
        super.setError(error);
        adjustErrorField();
    }

    private final void adjustErrorField() {
        TextView privateErrorView = getPrivateErrorView();
        if (privateErrorView != null) {
            ViewParent parent = privateErrorView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            dontClip(viewGroup);
            ViewParent parent2 = viewGroup.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            dontClip((ViewGroup) parent2);
            EditText editText = getEditText();
            ViewGroup viewGroup2 = (ViewGroup) (editText != null ? editText.getParent() : null);
            if (viewGroup2 != null) {
                dontClip(viewGroup2);
            }
            ViewGroup.LayoutParams layoutParams = privateErrorView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(this.errorLeftMargin, this.errorTopMargin, layoutParams2.rightMargin, this.errorBottomMargin);
            privateErrorView.setLayoutParams(layoutParams2);
            privateErrorView.requestLayout();
        }
    }

    private final void dontClip(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }
}
