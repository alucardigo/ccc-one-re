package com.cccis.cccone.views.navigationHub.navigation_items;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.NavigationTarget;
import com.cccis.cccone.databinding.NavigationItemBinding;
import com.cccis.cccone.views.kpi.PermissionsErrorText;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.cccis.framework.ui.widget.CCCImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u00012B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\"\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010'\u001a\u0004\u0018\u00010(J2\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\b\b\u0001\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\b\u00100\u001a\u00020!H\u0002J\u0010\u00101\u001a\u00020!2\u0006\u0010'\u001a\u00020(H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/NavigationItemBinding;", "content", "Landroid/widget/LinearLayout;", "getContent", "()Landroid/widget/LinearLayout;", "navItemIcon", "Lcom/cccis/framework/ui/widget/CCCImageView;", "getNavItemIcon", "()Lcom/cccis/framework/ui/widget/CCCImageView;", "textLabel", "Landroid/widget/TextView;", "getTextLabel", "()Landroid/widget/TextView;", "arrow", "Landroid/widget/ImageView;", "getArrow", "()Landroid/widget/ImageView;", "delegate", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemView$NavigationItemDelegate;", "navigationTarget", "Lcom/cccis/cccone/app/ui/NavigationTarget;", "itemClickHandler", "", "v", "Landroid/view/View;", "injectModel", "model", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemModel;", "errorText", "Lcom/cccis/cccone/views/kpi/PermissionsErrorText;", "injectFields", "txt", "", "resourceId", "hasArrow", "", TypedValues.AttributesType.S_TARGET, "configureDisabledState", "configureDisabledClickHandler", "NavigationItemDelegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationItemView extends CCCFrameLayout {
    public static final int $stable = 8;
    private final NavigationItemBinding binding;
    private NavigationItemDelegate delegate;
    private NavigationTarget navigationTarget;

    /* JADX INFO: compiled from: NavigationItemView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemView$NavigationItemDelegate;", "", "onNavItemClicked", "", TypedValues.AttributesType.S_TARGET, "Lcom/cccis/cccone/app/ui/NavigationTarget;", "onDisabledItemSelection", "errorText", "Lcom/cccis/cccone/views/kpi/PermissionsErrorText;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface NavigationItemDelegate {
        void onDisabledItemSelection(PermissionsErrorText errorText);

        void onNavItemClicked(NavigationTarget target);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationItemView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationItemView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationItemView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        NavigationItemBinding navigationItemBindingInflate = NavigationItemBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(navigationItemBindingInflate, "inflate(...)");
        this.binding = navigationItemBindingInflate;
        setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationItemView._init_$lambda$0(this.f$0, view);
            }
        });
    }

    public /* synthetic */ NavigationItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final LinearLayout getContent() {
        LinearLayout contentFrame = this.binding.contentFrame;
        Intrinsics.checkNotNullExpressionValue(contentFrame, "contentFrame");
        return contentFrame;
    }

    public final CCCImageView getNavItemIcon() {
        CCCImageView navigationItemIcon = this.binding.navigationItemIcon;
        Intrinsics.checkNotNullExpressionValue(navigationItemIcon, "navigationItemIcon");
        return navigationItemIcon;
    }

    private final TextView getTextLabel() {
        TextView navigationItemLabel = this.binding.navigationItemLabel;
        Intrinsics.checkNotNullExpressionValue(navigationItemLabel, "navigationItemLabel");
        return navigationItemLabel;
    }

    private final ImageView getArrow() {
        ImageView navigationItemArrow = this.binding.navigationItemArrow;
        Intrinsics.checkNotNullExpressionValue(navigationItemArrow, "navigationItemArrow");
        return navigationItemArrow;
    }

    static final void _init_$lambda$0(NavigationItemView navigationItemView, View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        navigationItemView.itemClickHandler(v);
    }

    private final void itemClickHandler(View v) {
        NavigationItemDelegate navigationItemDelegate = this.delegate;
        NavigationTarget navigationTarget = this.navigationTarget;
        if (navigationItemDelegate == null || navigationTarget == null) {
            return;
        }
        navigationItemDelegate.onNavItemClicked(navigationTarget);
    }

    public final void injectModel(NavigationItemModel model, NavigationItemDelegate delegate, PermissionsErrorText errorText) {
        Intrinsics.checkNotNullParameter(model, "model");
        getTextLabel().setText(model.getTitle());
        getNavItemIcon().setImageResource(model.getIconResourceId());
        getArrow().setVisibility(model.getHasArrow() ? 0 : 4);
        this.navigationTarget = model.getNavigationTarget();
        this.delegate = delegate;
        if (model.isEnabled()) {
            return;
        }
        configureDisabledState();
        Intrinsics.checkNotNull(errorText);
        configureDisabledClickHandler(errorText);
    }

    public final void injectFields(String txt, int resourceId, boolean hasArrow, NavigationTarget target, NavigationItemDelegate delegate) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        Intrinsics.checkNotNullParameter(target, "target");
        getTextLabel().setText(txt);
        getNavItemIcon().setImageResource(resourceId);
        getArrow().setVisibility(hasArrow ? 0 : 4);
        this.navigationTarget = target;
        this.delegate = delegate;
    }

    private final void configureDisabledState() {
        int color = ContextCompat.getColor(getContext(), R.color.disabled_menu_text);
        getNavItemIcon().setColorFilter(color);
        getTextLabel().setTextColor(color);
        getArrow().setVisibility(4);
    }

    private final void configureDisabledClickHandler(final PermissionsErrorText errorText) {
        setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationItemView.configureDisabledClickHandler$lambda$0(this.f$0, errorText, view);
            }
        });
    }

    static final void configureDisabledClickHandler$lambda$0(NavigationItemView navigationItemView, PermissionsErrorText permissionsErrorText, View view) {
        NavigationItemDelegate navigationItemDelegate = navigationItemView.delegate;
        if (navigationItemDelegate != null) {
            navigationItemDelegate.onDisabledItemSelection(permissionsErrorText);
        }
    }
}
