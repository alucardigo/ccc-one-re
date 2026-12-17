package com.cccis.cccone.views.navigationHub.user_profile;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.cccis.cccone.databinding.UserAvatarHeroViewBinding;
import com.cccis.framework.ui.CloudImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAvatarHeroView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/UserAvatarHeroView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/UserAvatarHeroViewBinding;", "userProfileView", "Lcom/cccis/framework/ui/CloudImageView;", "getUserProfileView", "()Lcom/cccis/framework/ui/CloudImageView;", "container", "getContainer", "()Landroid/widget/FrameLayout;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserAvatarHeroView extends FrameLayout {
    public static final int $stable = 8;
    private final UserAvatarHeroViewBinding binding;
    private final FrameLayout container;
    private final CloudImageView userProfileView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserAvatarHeroView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserAvatarHeroView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAvatarHeroView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        UserAvatarHeroViewBinding userAvatarHeroViewBindingInflate = UserAvatarHeroViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(userAvatarHeroViewBindingInflate, "inflate(...)");
        this.binding = userAvatarHeroViewBindingInflate;
        CloudImageView userAvatarImageView = userAvatarHeroViewBindingInflate.userAvatarImageView;
        Intrinsics.checkNotNullExpressionValue(userAvatarImageView, "userAvatarImageView");
        this.userProfileView = userAvatarImageView;
        FrameLayout userAvatarContainer = userAvatarHeroViewBindingInflate.userAvatarContainer;
        Intrinsics.checkNotNullExpressionValue(userAvatarContainer, "userAvatarContainer");
        this.container = userAvatarContainer;
        userAvatarContainer.setClickable(false);
        userAvatarContainer.setFocusable(false);
    }

    public /* synthetic */ UserAvatarHeroView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final CloudImageView getUserProfileView() {
        return this.userProfileView;
    }

    public final FrameLayout getContainer() {
        return this.container;
    }
}
