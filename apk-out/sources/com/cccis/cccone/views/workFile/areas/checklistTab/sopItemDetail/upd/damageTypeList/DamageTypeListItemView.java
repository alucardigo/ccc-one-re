package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cccis.cccone.databinding.DamageTypeListItemViewBinding;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamageTypeViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001c\u001a\u00020\u001dH\u0014J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u001dH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006\""}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeListItemView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DamageTypeListItemViewBinding;", "containerView", "Landroid/view/ViewGroup;", "getContainerView", "()Landroid/view/ViewGroup;", "damagePointLetterView", "Landroid/widget/TextView;", "damagePointTextView", "shortTitle", "", "getShortTitle", "()Ljava/lang/String;", "setShortTitle", "(Ljava/lang/String;)V", LinkHeader.Parameters.Title, "getTitle", "setTitle", "onAttachedToWindow", "", "setSelected", "selected", "", "updateVisualState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamageTypeListItemView extends FrameLayout {
    public static final int $stable = 8;
    private final DamageTypeListItemViewBinding binding;
    private final ViewGroup containerView;
    private final TextView damagePointLetterView;
    private final TextView damagePointTextView;
    private String shortTitle;
    private String title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DamageTypeListItemView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DamageTypeListItemView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DamageTypeListItemView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DamageTypeListItemViewBinding damageTypeListItemViewBindingInflate = DamageTypeListItemViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(damageTypeListItemViewBindingInflate, "inflate(...)");
        this.binding = damageTypeListItemViewBindingInflate;
        ConstraintLayout damageTypeItemContainer = damageTypeListItemViewBindingInflate.damageTypeItemContainer;
        Intrinsics.checkNotNullExpressionValue(damageTypeItemContainer, "damageTypeItemContainer");
        this.containerView = damageTypeItemContainer;
        TextView damagePointLetterView = damageTypeListItemViewBindingInflate.damagePointLetterView;
        Intrinsics.checkNotNullExpressionValue(damagePointLetterView, "damagePointLetterView");
        this.damagePointLetterView = damagePointLetterView;
        TextView damagePointTextView = damageTypeListItemViewBindingInflate.damagePointTextView;
        Intrinsics.checkNotNullExpressionValue(damagePointTextView, "damagePointTextView");
        this.damagePointTextView = damagePointTextView;
    }

    public /* synthetic */ DamageTypeListItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ViewGroup getContainerView() {
        return this.containerView;
    }

    public final String getShortTitle() {
        return this.shortTitle;
    }

    public final void setShortTitle(String str) {
        this.shortTitle = str;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        updateVisualState();
    }

    @Override // android.view.View
    public void setSelected(boolean selected) {
        super.setSelected(selected);
        updateVisualState();
    }

    private final void updateVisualState() {
        this.damagePointLetterView.setText(this.shortTitle);
        boolean zIsSelected = isSelected();
        TextView textView = this.damagePointTextView;
        if (zIsSelected) {
            textView.setVisibility(0);
            this.damagePointTextView.setText(this.title);
        } else {
            textView.setVisibility(8);
        }
    }
}
