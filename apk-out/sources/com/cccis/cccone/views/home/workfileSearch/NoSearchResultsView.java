package com.cccis.cccone.views.home.workfileSearch;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.FrameLayout;
import com.cccis.cccone.databinding.NoSearchResultsFoundViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoSearchResultsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/NoSearchResultsView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "hideCreateWorkfileButton", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V", "getHideCreateWorkfileButton", "()Z", "binding", "Lcom/cccis/cccone/databinding/NoSearchResultsFoundViewBinding;", "button", "Landroid/widget/Button;", "getButton", "()Landroid/widget/Button;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoSearchResultsView extends FrameLayout {
    private final NoSearchResultsFoundViewBinding binding;
    private final Button button;
    private final boolean hideCreateWorkfileButton;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoSearchResultsView(Context ctx) {
        this(ctx, null, 0, false, 14, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoSearchResultsView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, false, 12, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoSearchResultsView(Context ctx, AttributeSet attributeSet, int i) {
        this(ctx, attributeSet, i, false, 8, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoSearchResultsView(Context ctx, AttributeSet attributeSet, int i, boolean z) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.hideCreateWorkfileButton = z;
        NoSearchResultsFoundViewBinding noSearchResultsFoundViewBindingInflate = NoSearchResultsFoundViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(noSearchResultsFoundViewBindingInflate, "inflate(...)");
        this.binding = noSearchResultsFoundViewBindingInflate;
        Button createWorkfileButton = noSearchResultsFoundViewBindingInflate.createWorkfileButtonLayout.createWorkfileButton;
        Intrinsics.checkNotNullExpressionValue(createWorkfileButton, "createWorkfileButton");
        this.button = createWorkfileButton;
        if (z) {
            createWorkfileButton.setVisibility(8);
        }
    }

    public /* synthetic */ NoSearchResultsView(Context context, AttributeSet attributeSet, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? false : z);
    }

    public final boolean getHideCreateWorkfileButton() {
        return this.hideCreateWorkfileButton;
    }

    public final Button getButton() {
        return this.button;
    }

    /* JADX INFO: compiled from: NoSearchResultsView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/NoSearchResultsView$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/home/workfileSearch/NoSearchResultsView;", "ctx", "Landroid/content/Context;", "hideCreateWorkfileButton", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NoSearchResultsView create(Context ctx, boolean hideCreateWorkfileButton) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return new NoSearchResultsView(ctx, null, 0, hideCreateWorkfileButton);
        }
    }
}
