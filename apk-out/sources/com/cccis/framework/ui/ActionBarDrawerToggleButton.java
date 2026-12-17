package com.cccis.framework.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.cccis.framework.ui.widget.CCCDrawerArrowDrawable;
import com.cccis.framework.ui.widget.CCCImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionBarDrawerToggleButton.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003H\u0002J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/framework/ui/ActionBarDrawerToggleButton;", "Lcom/cccis/framework/ui/widget/CCCImageView;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "drawerArrowDrawable", "Lcom/cccis/framework/ui/widget/CCCDrawerArrowDrawable;", "createDrawerArrowDrawable", "context", "getDrawable", "Landroid/graphics/drawable/Drawable;", "animateArrowToHamburger", "", "animateHamburgerToArrow", "Companion", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ActionBarDrawerToggleButton extends CCCImageView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int DRAWER_ARROW_COLOR_ID = R.color.midGrey;
    public CCCDrawerArrowDrawable drawerArrowDrawable;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionBarDrawerToggleButton(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionBarDrawerToggleButton(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionBarDrawerToggleButton(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CCCDrawerArrowDrawable cCCDrawerArrowDrawableCreateDrawerArrowDrawable = createDrawerArrowDrawable(context);
        this.drawerArrowDrawable = cCCDrawerArrowDrawableCreateDrawerArrowDrawable;
        setImageDrawable(cCCDrawerArrowDrawableCreateDrawerArrowDrawable);
    }

    public /* synthetic */ ActionBarDrawerToggleButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final CCCDrawerArrowDrawable createDrawerArrowDrawable(Context context) {
        CCCDrawerArrowDrawable cCCDrawerArrowDrawable = new CCCDrawerArrowDrawable(context);
        cCCDrawerArrowDrawable.setColor(ContextCompat.getColor(context, DRAWER_ARROW_COLOR_ID));
        return cCCDrawerArrowDrawable;
    }

    @Override // android.widget.ImageView
    public Drawable getDrawable() {
        return this.drawerArrowDrawable;
    }

    public final void animateArrowToHamburger() {
        CCCDrawerArrowDrawable cCCDrawerArrowDrawable = this.drawerArrowDrawable;
        Intrinsics.checkNotNull(cCCDrawerArrowDrawable);
        cCCDrawerArrowDrawable.animateTo(CCCDrawerArrowDrawable.HamburgerArrowButtonState.HAMBURGER);
    }

    public final void animateHamburgerToArrow() {
        CCCDrawerArrowDrawable cCCDrawerArrowDrawable = this.drawerArrowDrawable;
        Intrinsics.checkNotNull(cCCDrawerArrowDrawable);
        cCCDrawerArrowDrawable.animateTo(CCCDrawerArrowDrawable.HamburgerArrowButtonState.ARROW);
    }

    /* JADX INFO: compiled from: ActionBarDrawerToggleButton.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/framework/ui/ActionBarDrawerToggleButton$Companion;", "", "<init>", "()V", "DRAWER_ARROW_COLOR_ID", "", "getDRAWER_ARROW_COLOR_ID", "()I", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getDRAWER_ARROW_COLOR_ID() {
            return ActionBarDrawerToggleButton.DRAWER_ARROW_COLOR_ID;
        }
    }
}
