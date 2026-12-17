package com.cccis.framework.ui.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.ui.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageIndicatorView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010(\u001a\u00020)H\u0014J\b\u0010*\u001a\u00020)H\u0002J4\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\b\b\u0001\u0010\u001b\u001a\u00020\u00072\b\b\u0001\u0010\u001e\u001a\u00020\u0007H\u0016J\u0010\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u00020\u0007H\u0016J\b\u00100\u001a\u00020)H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001e\u0010\u001b\u001a\u00020\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001e\u0010\u001e\u001a\u00020\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\u0016\u0010!\u001a\u00020\u00078\u0004X\u0085D¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u001e\u0010#\u001a\u00020\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u000e\u0010&\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/cccis/framework/ui/widget/PageIndicatorView;", "Landroid/widget/LinearLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "originalDrawable", "Landroid/graphics/drawable/GradientDrawable;", "tabIcons", "Ljava/util/ArrayList;", "getTabIcons", "()Ljava/util/ArrayList;", "iconCount", "selectedIndex", "selectedColorRes", "getSelectedColorRes", "()I", "setSelectedColorRes", "(I)V", "unselectedColorRes", "getUnselectedColorRes", "setUnselectedColorRes", "selectedColor", "getSelectedColor", "setSelectedColor", "unselectedColor", "getUnselectedColor", "setUnselectedColor", "WHITE_RES", "getWHITE_RES", "WHITE", "getWHITE", "setWHITE", "iconDiameterDp", "iconPaddingDp", "setupIconDrawables", "", "renderIcons", "setupIcons", "numPages", "iconDiameter", "setSelectedIcon", "iconIndex", "updateIcons", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PageIndicatorView extends LinearLayout {
    private int WHITE;
    private final int WHITE_RES;
    private int iconCount;
    private int iconDiameterDp;
    private int iconPaddingDp;
    private final GradientDrawable originalDrawable;
    private int selectedColor;
    private int selectedColorRes;
    private int selectedIndex;
    private final ArrayList<GradientDrawable> tabIcons;
    private int unselectedColor;
    private int unselectedColorRes;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageIndicatorView(Context ctx) {
        this(ctx, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageIndicatorView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageIndicatorView(Context ctx, AttributeSet attributeSet, int i) {
        this(ctx, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageIndicatorView(Context ctx, AttributeSet attributeSet, int i, int i2) {
        super(ctx, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Drawable drawable = ContextCompat.getDrawable(ctx, R.drawable.circle);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        this.originalDrawable = (GradientDrawable) drawable;
        this.tabIcons = new ArrayList<>();
        this.WHITE_RES = android.R.color.white;
    }

    public /* synthetic */ PageIndicatorView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    protected final ArrayList<GradientDrawable> getTabIcons() {
        return this.tabIcons;
    }

    protected final int getSelectedColorRes() {
        return this.selectedColorRes;
    }

    protected final void setSelectedColorRes(int i) {
        this.selectedColorRes = i;
    }

    protected final int getUnselectedColorRes() {
        return this.unselectedColorRes;
    }

    protected final void setUnselectedColorRes(int i) {
        this.unselectedColorRes = i;
    }

    protected final int getSelectedColor() {
        return this.selectedColor;
    }

    protected final void setSelectedColor(int i) {
        this.selectedColor = i;
    }

    protected final int getUnselectedColor() {
        return this.unselectedColor;
    }

    protected final void setUnselectedColor(int i) {
        this.unselectedColor = i;
    }

    protected final int getWHITE_RES() {
        return this.WHITE_RES;
    }

    protected final int getWHITE() {
        return this.WHITE;
    }

    protected final void setWHITE(int i) {
        this.WHITE = i;
    }

    protected void setupIconDrawables() {
        Context context = getContext();
        this.selectedColor = ContextCompat.getColor(context, this.selectedColorRes);
        this.unselectedColor = ContextCompat.getColor(context, this.unselectedColorRes);
        this.WHITE = ContextCompat.getColor(context, this.WHITE_RES);
        int i = this.iconCount;
        int i2 = 0;
        while (i2 < i) {
            ArrayList<GradientDrawable> arrayList = this.tabIcons;
            Drawable.ConstantState constantState = this.originalDrawable.getConstantState();
            Intrinsics.checkNotNull(constantState);
            Drawable drawableMutate = constantState.newDrawable().mutate();
            Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable = (GradientDrawable) drawableMutate;
            gradientDrawable.setColorFilter(new PorterDuffColorFilter(i2 == this.selectedIndex ? this.selectedColor : this.unselectedColor, PorterDuff.Mode.SRC_IN));
            arrayList.add(gradientDrawable);
            i2++;
        }
    }

    private final void renderIcons() {
        int iConvertDipToPixel = (int) ScreenUtil.convertDipToPixel(getContext(), this.iconDiameterDp);
        int iConvertDipToPixel2 = (int) (ScreenUtil.convertDipToPixel(getContext(), this.iconPaddingDp) / 2.0f);
        removeAllViews();
        Iterator<GradientDrawable> it = this.tabIcons.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            GradientDrawable next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            GradientDrawable gradientDrawable = next;
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.page_indicator, (ViewGroup) this, false);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
            LinearLayout linearLayout = (LinearLayout) viewInflate;
            View viewFindViewById = linearLayout.findViewById(android.R.id.icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ImageView imageView = (ImageView) viewFindViewById;
            gradientDrawable.setSize(iConvertDipToPixel, iConvertDipToPixel);
            imageView.setImageDrawable(gradientDrawable);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(iConvertDipToPixel, iConvertDipToPixel);
            }
            imageView.setLayoutParams(layoutParams);
            layoutParams.height = iConvertDipToPixel;
            layoutParams.width = iConvertDipToPixel;
            ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
            linearLayout.setPadding(iConvertDipToPixel2, 0, iConvertDipToPixel2, 0);
            linearLayout.setLayoutParams(layoutParams2);
            addView(linearLayout);
        }
        invalidate();
    }

    public void setupIcons(int numPages, int iconDiameter, int iconPaddingDp, int selectedColor, int unselectedColor) {
        this.iconCount = numPages;
        this.iconDiameterDp = iconDiameter;
        this.iconPaddingDp = iconPaddingDp;
        this.selectedColorRes = selectedColor;
        this.unselectedColorRes = unselectedColor;
        setupIconDrawables();
        renderIcons();
    }

    public void setSelectedIcon(int iconIndex) {
        this.selectedIndex = iconIndex;
        updateIcons();
    }

    private final void updateIcons() {
        int i = this.iconCount;
        int i2 = 0;
        while (i2 < i) {
            this.tabIcons.get(i2).setColorFilter(new PorterDuffColorFilter(i2 == this.selectedIndex ? this.selectedColor : this.unselectedColor, PorterDuff.Mode.SRC));
            i2++;
        }
    }
}
