package com.cccis.framework.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.EditText;
import androidx.core.content.ContextCompat;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.ui.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClearableEditTextController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002,-B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bJ\u001f\u0010\u001e\u001a\u00020\u00142\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0 \"\u00020\u001b¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0010J\u001a\u0010$\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u000e\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u001bJ\u0010\u0010'\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010(\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010)\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bJ\n\u0010*\u001a\u0004\u0018\u00010+H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006."}, d2 = {"Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "", "ctx", "Landroid/content/Context;", "iconTintRes", "", "<init>", "(Landroid/content/Context;I)V", "getCtx", "()Landroid/content/Context;", "getIconTintRes", "()I", "iconTint", "getIconTint", "listeners", "", "Landroid/view/View$OnFocusChangeListener;", "getListeners", "()Ljava/util/List;", "onFocusChange", "", "v", "Landroid/view/View;", "hasFocus", "", "configureFocused", "editText", "Landroid/widget/EditText;", "configureUnfocused", "configureClearableEditTextView", "configureClearableEditTextViews", "editTextViews", "", "([Landroid/widget/EditText;)V", "addFocusChangeListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "notifyListeners", "initializeAsFocused", "editTextView", "setupCloseDrawableClickListener", "teardownCloseDrawableClickListener", "setupClearableEditTextWithFocusListener", "getCloseDrawable", "Landroid/graphics/drawable/Drawable;", "ClearTextListener", "Companion", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ClearableEditTextController {
    private static final int CLEARABLE_EDIT_TEXT_LISTENER_KEY = 271828;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEFAULT_ICON_TINT = R.color.closeable_icon_color;
    private final Context ctx;
    private final int iconTint;
    private final int iconTintRes;
    private final List<View.OnFocusChangeListener> listeners;

    public ClearableEditTextController(Context ctx, int i) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
        this.iconTintRes = i;
        this.iconTint = ContextCompat.getColor(ctx, i);
        this.listeners = new ArrayList();
    }

    public final Context getCtx() {
        return this.ctx;
    }

    public /* synthetic */ ClearableEditTextController(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? DEFAULT_ICON_TINT : i);
    }

    public final int getIconTintRes() {
        return this.iconTintRes;
    }

    public final int getIconTint() {
        return this.iconTint;
    }

    public final List<View.OnFocusChangeListener> getListeners() {
        return this.listeners;
    }

    /* JADX INFO: compiled from: ClearableEditTextController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/cccis/framework/ui/widget/ClearableEditTextController$ClearTextListener;", "Lcom/cccis/framework/ui/widget/OnEditTextRightDrawableTouchListener;", "editText", "Landroid/widget/EditText;", "<init>", "(Landroid/widget/EditText;)V", "onDrawableClick", "", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ClearTextListener extends OnEditTextRightDrawableTouchListener {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClearTextListener(EditText editText) {
            super(editText);
            Intrinsics.checkNotNullParameter(editText, "editText");
        }

        @Override // com.cccis.framework.ui.widget.OnEditTextRightDrawableTouchListener
        public void onDrawableClick() {
            UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.framework.ui.widget.ClearableEditTextController$ClearTextListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.getEditText().setText("");
                }
            }, 1L);
        }
    }

    public final void onFocusChange(View v, boolean hasFocus) {
        EditText editText = (EditText) v;
        if (editText != null) {
            if (editText.isFocused()) {
                configureFocused(editText);
            } else {
                configureUnfocused(editText);
            }
            notifyListeners(v, hasFocus);
        }
    }

    private final void configureFocused(EditText editText) {
        editText.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getCloseDrawable(), (Drawable) null);
        setupCloseDrawableClickListener(editText);
    }

    private final void configureUnfocused(EditText editText) {
        editText.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        teardownCloseDrawableClickListener(editText);
    }

    public final void configureClearableEditTextView(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        setupCloseDrawableClickListener(editText);
    }

    public final void configureClearableEditTextViews(EditText... editTextViews) {
        Intrinsics.checkNotNullParameter(editTextViews, "editTextViews");
        for (EditText editText : editTextViews) {
            setupCloseDrawableClickListener(editText);
        }
    }

    public final void addFocusChangeListener(View.OnFocusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.listeners.contains(listener)) {
            return;
        }
        this.listeners.add(listener);
    }

    private final void notifyListeners(View v, boolean hasFocus) {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((View.OnFocusChangeListener) it.next()).onFocusChange(v, hasFocus);
        }
    }

    public final void initializeAsFocused(EditText editTextView) {
        Intrinsics.checkNotNullParameter(editTextView, "editTextView");
        configureFocused(editTextView);
    }

    private final void setupCloseDrawableClickListener(EditText editText) {
        editText.setOnTouchListener(new ClearTextListener(editText));
    }

    private final void teardownCloseDrawableClickListener(EditText editText) {
        editText.setOnTouchListener(null);
    }

    public final void setupClearableEditTextWithFocusListener(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        configureClearableEditTextView(editText);
        Object tag = editText.getTag(CLEARABLE_EDIT_TEXT_LISTENER_KEY);
        if ((tag instanceof View.OnFocusChangeListener ? (View.OnFocusChangeListener) tag : null) == null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.cccis.framework.ui.widget.ClearableEditTextController$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.onFocusChange(view, z);
                }
            });
        }
    }

    private final Drawable getCloseDrawable() {
        Drawable drawable = ContextCompat.getDrawable(this.ctx, R.drawable.ic_close_24x24_gray);
        if (drawable == null) {
            return null;
        }
        drawable.setTint(this.iconTint);
        drawable.mutate();
        return drawable;
    }

    /* JADX INFO: compiled from: ClearableEditTextController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/cccis/framework/ui/widget/ClearableEditTextController$Companion;", "", "<init>", "()V", "DEFAULT_ICON_TINT", "", "getDEFAULT_ICON_TINT", "()I", "CLEARABLE_EDIT_TEXT_LISTENER_KEY", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getDEFAULT_ICON_TINT() {
            return ClearableEditTextController.DEFAULT_ICON_TINT;
        }
    }
}
