package com.cccis.cccone.views.home.home_main.quickNav;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.NavigationTarget;
import com.cccis.cccone.databinding.QuickNavBadgeItemBinding;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemViewModel;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavSettingModelKt;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: QuickNavItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0007J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J\"\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavItemView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/QuickNavBadgeItemBinding;", "textLabel", "Landroid/widget/TextView;", "fabButton", "Lcom/google/android/material/floatingactionbutton/FloatingActionButton;", "badge", "configureView", "", "model", "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavItemModel;", "editViewModel", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavEditItemViewModel;", "handler", "Lcom/cccis/cccone/views/home/home_main/quickNav/DiagnosticQuickNavItemHandler;", "horizontalSpace", "configureSpacing", "configureClickListener", "configureLabel", "configureButton", "configureBadge", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuickNavItemView extends CCCFrameLayout {
    private final TextView badge;
    private final QuickNavBadgeItemBinding binding;
    private final FloatingActionButton fabButton;
    private final TextView textLabel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuickNavItemView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuickNavItemView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickNavItemView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        QuickNavBadgeItemBinding quickNavBadgeItemBindingInflate = QuickNavBadgeItemBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(quickNavBadgeItemBindingInflate, "inflate(...)");
        this.binding = quickNavBadgeItemBindingInflate;
        TextView diagQnLabel = quickNavBadgeItemBindingInflate.diagQnLabel;
        Intrinsics.checkNotNullExpressionValue(diagQnLabel, "diagQnLabel");
        this.textLabel = diagQnLabel;
        FloatingActionButton diagQnFab = quickNavBadgeItemBindingInflate.diagQnFab;
        Intrinsics.checkNotNullExpressionValue(diagQnFab, "diagQnFab");
        this.fabButton = diagQnFab;
        TextView itemBadge = quickNavBadgeItemBindingInflate.itemBadge;
        Intrinsics.checkNotNullExpressionValue(itemBadge, "itemBadge");
        this.badge = itemBadge;
    }

    public /* synthetic */ QuickNavItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ void configureView$default(QuickNavItemView quickNavItemView, QuickNavItemModel quickNavItemModel, QuickNavEditItemViewModel quickNavEditItemViewModel, DiagnosticQuickNavItemHandler diagnosticQuickNavItemHandler, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        quickNavItemView.configureView(quickNavItemModel, quickNavEditItemViewModel, diagnosticQuickNavItemHandler, i);
    }

    public final void configureView(QuickNavItemModel model, QuickNavEditItemViewModel editViewModel, DiagnosticQuickNavItemHandler handler, int horizontalSpace) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(handler, "handler");
        configureLabel(model);
        configureButton(model);
        configureBadge(model);
        configureSpacing(horizontalSpace);
        configureClickListener(model, editViewModel, handler);
    }

    private final void configureSpacing(int horizontalSpace) {
        setPadding(horizontalSpace, 0, horizontalSpace, 0);
    }

    private final void configureClickListener(final QuickNavItemModel model, final QuickNavEditItemViewModel editViewModel, final DiagnosticQuickNavItemHandler handler) {
        setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.home.home_main.quickNav.QuickNavItemView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                handler.onItemClicked(this, model, editViewModel);
            }
        });
    }

    private final void configureLabel(QuickNavItemModel model) {
        this.textLabel.setText(model.getTitle());
        this.textLabel.setTextColor(getContext().getColor(R.color.primaryText));
    }

    private final void configureButton(QuickNavItemModel model) {
        int orResolve;
        int orResolve2;
        Context context = getContext();
        Companion companion = INSTANCE;
        Intrinsics.checkNotNull(context);
        Drawable drawableRequireWrappedDrawable = companion.requireWrappedDrawable(context, model.getIcon(), new Function0() { // from class: com.cccis.cccone.views.home.home_main.quickNav.QuickNavItemView$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuickNavItemView.configureButton$lambda$0();
            }
        });
        if (model.getIsEnabled()) {
            orResolve = ColorResCache.INSTANCE.getOrResolve(context, model.getIconColor());
            orResolve2 = ColorResCache.INSTANCE.getOrResolve(context, model.getButtonBgColor());
            this.fabButton.setEnabled(true);
        } else {
            orResolve = ColorResCache.INSTANCE.getOrResolve(context, model.getIconColor());
            orResolve2 = ColorResCache.INSTANCE.getOrResolve(context, R.color.grey74);
            this.fabButton.setEnabled(false);
        }
        DrawableCompat.setTint(drawableRequireWrappedDrawable, orResolve);
        this.fabButton.setMaxImageSize(MathKt.roundToInt(QuickNavSettingModelKt.homescreenIconSizeFor(model.getNavigationTarget()) * getResources().getDisplayMetrics().density));
        this.fabButton.setImageDrawable(drawableRequireWrappedDrawable);
        this.fabButton.setBackgroundTintList(ColorStateList.valueOf(orResolve2));
        if (model.getNavigationTarget() == NavigationTarget.FAST_ID || model.getNavigationTarget() == NavigationTarget.VIN_SCAN) {
            this.fabButton.setRippleColor(-1);
        }
    }

    static final Object configureButton$lambda$0() {
        return "missing icon res";
    }

    public final void configureBadge(QuickNavItemModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.badge.setVisibility(model.getIsNew() ? 0 : 8);
    }

    /* JADX INFO: compiled from: QuickNavItemView.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavItemView$Companion;", "", "<init>", "()V", "requireWrappedDrawable", "Landroid/graphics/drawable/Drawable;", "ctx", "Landroid/content/Context;", "drawable", "", "lazyErrorMsg", "Lkotlin/Function0;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Drawable requireWrappedDrawable(Context ctx, int drawable, Function0<? extends Object> lazyErrorMsg) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(lazyErrorMsg, "lazyErrorMsg");
            Drawable drawable2 = ContextCompat.getDrawable(ctx, drawable);
            if (drawable2 != null) {
                Drawable drawableWrap = DrawableCompat.wrap(drawable2);
                drawableWrap.mutate();
                drawableWrap.invalidateSelf();
                Intrinsics.checkNotNullExpressionValue(drawableWrap, "apply(...)");
                return drawableWrap;
            }
            throw new IllegalArgumentException(lazyErrorMsg.invoke().toString());
        }
    }
}
