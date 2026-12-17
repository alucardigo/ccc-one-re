package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePoints;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.DamagePointViewBinding;
import com.cccis.cccone.p002domainobjects.DamagePoint;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamagePointViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010!\u001a\u00020\"H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePoints/DamagePointView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DamagePointViewBinding;", "textView", "Landroid/widget/TextView;", "getTextView", "()Landroid/widget/TextView;", "damagePointLabel", "", "getDamagePointLabel", "()Ljava/lang/String;", "setDamagePointLabel", "(Ljava/lang/String;)V", "damagePoint", "Lcom/cccis/cccone/domainobjects/DamagePoint;", "getDamagePoint", "()Lcom/cccis/cccone/domainobjects/DamagePoint;", "setDamagePoint", "(Lcom/cccis/cccone/domainobjects/DamagePoint;)V", "damagePointColor", "getDamagePointColor", "()I", "setDamagePointColor", "(I)V", "onAttachedToWindow", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamagePointView extends FrameLayout {
    public static final int $stable = 8;
    private final DamagePointViewBinding binding;
    public DamagePoint damagePoint;
    private int damagePointColor;
    public String damagePointLabel;
    private final TextView textView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DamagePointView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DamagePointView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DamagePointView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DamagePointViewBinding damagePointViewBindingInflate = DamagePointViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(damagePointViewBindingInflate, "inflate(...)");
        this.binding = damagePointViewBindingInflate;
        TextView damageLetterTextView = damagePointViewBindingInflate.damageLetterTextView;
        Intrinsics.checkNotNullExpressionValue(damageLetterTextView, "damageLetterTextView");
        this.textView = damageLetterTextView;
    }

    public /* synthetic */ DamagePointView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final TextView getTextView() {
        return this.textView;
    }

    public final String getDamagePointLabel() {
        String str = this.damagePointLabel;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("damagePointLabel");
        return null;
    }

    public final void setDamagePointLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.damagePointLabel = str;
    }

    public final DamagePoint getDamagePoint() {
        DamagePoint damagePoint = this.damagePoint;
        if (damagePoint != null) {
            return damagePoint;
        }
        Intrinsics.throwUninitializedPropertyAccessException("damagePoint");
        return null;
    }

    public final void setDamagePoint(DamagePoint damagePoint) {
        Intrinsics.checkNotNullParameter(damagePoint, "<set-?>");
        this.damagePoint = damagePoint;
    }

    public final int getDamagePointColor() {
        return this.damagePointColor;
    }

    public final void setDamagePointColor(int i) {
        this.damagePointColor = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.textView.setText(getDamagePointLabel());
        Drawable background = this.textView.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) background).setColor(this.damagePointColor);
    }
}
