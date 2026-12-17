package com.cccis.framework.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.cccis.framework.core.common.api.Tracer;
import com.google.android.material.textfield.TextInputEditText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MaterialTextEdit.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002R\u001e\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/cccis/framework/ui/MaterialTextEdit;", "Lcom/google/android/material/textfield/TextInputEditText;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defaultTextColor", "getDefaultTextColor", "()I", "setDefaultTextColor", "(I)V", "disabledTextColor", "getDisabledTextColor", "setDisabledTextColor", "materialTextColors", "Landroid/content/res/ColorStateList;", "setEnabled", "", "enabled", "", "setTextColor", "colors", "adjustTextColor", "getStateSet", "", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MaterialTextEdit extends TextInputEditText {
    private int defaultTextColor;
    private int disabledTextColor;
    private ColorStateList materialTextColors;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaterialTextEdit(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaterialTextEdit(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialTextEdit(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.defaultTextColor = -1;
        this.disabledTextColor = -1;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.MaterialEditText, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MaterialEditText_disabledTextColor, -1);
            if (resourceId != -1) {
                this.disabledTextColor = ContextCompat.getColor(ctx, resourceId);
            }
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MaterialEditText_defaultTextColor, -1);
            if (resourceId2 != -1) {
                this.defaultTextColor = ContextCompat.getColor(ctx, resourceId2);
            }
        } catch (Throwable th) {
            try {
                Tracer.traceError(th, "error initializing MaterialTextEdit: defaultTextColor=" + this.defaultTextColor + ", disabledTextColor=" + this.disabledTextColor, new Object[0]);
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        if (this.defaultTextColor == -1) {
            this.defaultTextColor = Color.parseColor("#333333");
        }
        if (this.disabledTextColor == -1) {
            this.disabledTextColor = Color.parseColor("#80333333");
        }
        ColorStateList textColors = getTextColors();
        Intrinsics.checkNotNullExpressionValue(textColors, "getTextColors(...)");
        this.materialTextColors = textColors;
        adjustTextColor(isEnabled());
    }

    public /* synthetic */ MaterialTextEdit(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final int getDefaultTextColor() {
        return this.defaultTextColor;
    }

    public final void setDefaultTextColor(int i) {
        this.defaultTextColor = i;
    }

    public final int getDisabledTextColor() {
        return this.disabledTextColor;
    }

    public final void setDisabledTextColor(int i) {
        this.disabledTextColor = i;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean enabled) {
        if (enabled != isEnabled()) {
            adjustTextColor(enabled);
        }
        super.setEnabled(enabled);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        super.setTextColor(colors);
        this.materialTextColors = colors;
    }

    private final void adjustTextColor(boolean enabled) {
        int colorForState;
        if (enabled) {
            colorForState = this.materialTextColors.getColorForState(getStateSet(), this.defaultTextColor);
        } else {
            colorForState = this.disabledTextColor;
        }
        setTextColor(colorForState);
    }

    private final int[] getStateSet() {
        if (!isEnabled()) {
            return null;
        }
        if (isSelected() && isFocused()) {
            return TextInputEditText.ENABLED_FOCUSED_SELECTED_STATE_SET;
        }
        if (isSelected()) {
            return TextInputEditText.ENABLED_SELECTED_STATE_SET;
        }
        return isFocused() ? TextInputEditText.ENABLED_FOCUSED_STATE_SET : TextInputEditText.ENABLED_STATE_SET;
    }
}
