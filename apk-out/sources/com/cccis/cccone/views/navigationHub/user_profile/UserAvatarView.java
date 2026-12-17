package com.cccis.cccone.views.navigationHub.user_profile;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.UserAvatarViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAvatarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0018J\u0006\u0010\u001b\u001a\u00020\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/UserAvatarView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/UserAvatarViewBinding;", "displayNameTextView", "Landroid/widget/TextView;", "repairerTextView", "avatarHeroView", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserAvatarHeroView;", "getAvatarHeroView", "()Lcom/cccis/cccone/views/navigationHub/user_profile/UserAvatarHeroView;", "setAvatarHeroView", "(Lcom/cccis/cccone/views/navigationHub/user_profile/UserAvatarHeroView;)V", "setDisplayName", "", "displayName", "", "setRepairerName", "repairerName", "clearAvatarHeroView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserAvatarView extends FrameLayout {
    public static final int $stable = 8;
    private UserAvatarHeroView avatarHeroView;
    private final UserAvatarViewBinding binding;
    private final TextView displayNameTextView;
    private final TextView repairerTextView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserAvatarView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserAvatarView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAvatarView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        UserAvatarViewBinding userAvatarViewBindingInflate = UserAvatarViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(userAvatarViewBindingInflate, "inflate(...)");
        this.binding = userAvatarViewBindingInflate;
        TextView displayNameTextView = userAvatarViewBindingInflate.displayNameTextView;
        Intrinsics.checkNotNullExpressionValue(displayNameTextView, "displayNameTextView");
        this.displayNameTextView = displayNameTextView;
        TextView repairerNameTextView = userAvatarViewBindingInflate.repairerNameTextView;
        Intrinsics.checkNotNullExpressionValue(repairerNameTextView, "repairerNameTextView");
        this.repairerTextView = repairerNameTextView;
        UserAvatarHeroView userAvatarHero = userAvatarViewBindingInflate.userAvatarHero;
        Intrinsics.checkNotNullExpressionValue(userAvatarHero, "userAvatarHero");
        this.avatarHeroView = userAvatarHero;
        displayNameTextView.setText(UserAvatarViewKt.DEFAULT_DISPLAY_NAME);
        repairerNameTextView.setText(UserAvatarViewKt.DEFAULT_REPAIR_FACILITY);
    }

    public /* synthetic */ UserAvatarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final UserAvatarHeroView getAvatarHeroView() {
        return this.avatarHeroView;
    }

    public final void setAvatarHeroView(UserAvatarHeroView userAvatarHeroView) {
        Intrinsics.checkNotNullParameter(userAvatarHeroView, "<set-?>");
        this.avatarHeroView = userAvatarHeroView;
    }

    public final void setDisplayName(String displayName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.displayNameTextView.setText(displayName);
    }

    public final void setRepairerName(String repairerName) {
        Intrinsics.checkNotNullParameter(repairerName, "repairerName");
        this.repairerTextView.setText(repairerName);
    }

    public final void clearAvatarHeroView() {
        ViewParent parent = this.avatarHeroView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        int iIndexOfChild = viewGroup.indexOfChild(this.avatarHeroView);
        viewGroup.removeView(this.avatarHeroView);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UserAvatarHeroView userAvatarHeroView = new UserAvatarHeroView(context, null, 0, 6, null);
        this.avatarHeroView = userAvatarHeroView;
        viewGroup.addView(userAvatarHeroView, iIndexOfChild);
    }
}
