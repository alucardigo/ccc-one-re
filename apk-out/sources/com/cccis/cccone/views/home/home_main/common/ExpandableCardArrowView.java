package com.cccis.cccone.views.home.home_main.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cccis.cccone.databinding.WorkfileCardExpandArrowViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpandableCardArrowView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u001b\u001a\u00020\u0017J\u0006\u0010\u001c\u001a\u00020\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/common/ExpandableCardArrowView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileCardExpandArrowViewBinding;", "delegate", "Lcom/cccis/cccone/views/home/home_main/common/ExpandableCardArrowView$Delegate;", "getDelegate", "()Lcom/cccis/cccone/views/home/home_main/common/ExpandableCardArrowView$Delegate;", "setDelegate", "(Lcom/cccis/cccone/views/home/home_main/common/ExpandableCardArrowView$Delegate;)V", "expandArrow", "Landroid/widget/ImageView;", "seeMoreViewContent", "Landroidx/constraintlayout/widget/ConstraintLayout;", "expand", "", "collapse", "clickListener", "Landroid/view/View$OnClickListener;", "configureInvisible", "configureVisible", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExpandableCardArrowView extends FrameLayout {
    public static final int $stable = 8;
    private final WorkfileCardExpandArrowViewBinding binding;
    private final View.OnClickListener clickListener;
    private Delegate delegate;
    private final ImageView expandArrow;
    private final ConstraintLayout seeMoreViewContent;

    /* JADX INFO: compiled from: ExpandableCardArrowView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/common/ExpandableCardArrowView$Delegate;", "", "onExpandClicked", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onExpandClicked();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableCardArrowView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableCardArrowView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableCardArrowView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WorkfileCardExpandArrowViewBinding workfileCardExpandArrowViewBindingInflate = WorkfileCardExpandArrowViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(workfileCardExpandArrowViewBindingInflate, "inflate(...)");
        this.binding = workfileCardExpandArrowViewBindingInflate;
        ImageView expandArrow = workfileCardExpandArrowViewBindingInflate.expandArrow;
        Intrinsics.checkNotNullExpressionValue(expandArrow, "expandArrow");
        this.expandArrow = expandArrow;
        ConstraintLayout seeMoreViewContent = workfileCardExpandArrowViewBindingInflate.seeMoreViewContent;
        Intrinsics.checkNotNullExpressionValue(seeMoreViewContent, "seeMoreViewContent");
        this.seeMoreViewContent = seeMoreViewContent;
        this.clickListener = new View.OnClickListener() { // from class: com.cccis.cccone.views.home.home_main.common.ExpandableCardArrowView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExpandableCardArrowView.clickListener$lambda$0(this.f$0, view);
            }
        };
    }

    public /* synthetic */ ExpandableCardArrowView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    public final void expand() {
        if (this.expandArrow.getRotation() == 90.0f) {
            return;
        }
        this.expandArrow.setRotation(90.0f);
    }

    public final void collapse() {
        if (this.expandArrow.getRotation() == -90.0f) {
            return;
        }
        this.expandArrow.setRotation(-90.0f);
    }

    static final void clickListener$lambda$0(ExpandableCardArrowView expandableCardArrowView, View view) {
        Delegate delegate = expandableCardArrowView.delegate;
        if (delegate != null) {
            delegate.onExpandClicked();
        }
    }

    public final void configureInvisible() {
        if (getVisibility() != 8) {
            setVisibility(8);
        }
        if (this.seeMoreViewContent.hasOnClickListeners()) {
            this.seeMoreViewContent.setOnClickListener(null);
        }
    }

    public final void configureVisible() {
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        if (this.seeMoreViewContent.hasOnClickListeners()) {
            return;
        }
        this.seeMoreViewContent.setOnClickListener(this.clickListener);
    }
}
