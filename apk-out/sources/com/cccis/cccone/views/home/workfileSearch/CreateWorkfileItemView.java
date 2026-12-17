package com.cccis.cccone.views.home.workfileSearch;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.FrameLayout;
import com.cccis.cccone.databinding.WorkfileSearchCreateWorkfileViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateWorkfileItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/CreateWorkfileItemView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileSearchCreateWorkfileViewBinding;", "button", "Landroid/widget/Button;", "getButton", "()Landroid/widget/Button;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CreateWorkfileItemView extends FrameLayout {
    public static final int $stable = 8;
    private final WorkfileSearchCreateWorkfileViewBinding binding;
    private final Button button;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CreateWorkfileItemView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CreateWorkfileItemView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateWorkfileItemView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WorkfileSearchCreateWorkfileViewBinding workfileSearchCreateWorkfileViewBindingInflate = WorkfileSearchCreateWorkfileViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(workfileSearchCreateWorkfileViewBindingInflate, "inflate(...)");
        this.binding = workfileSearchCreateWorkfileViewBindingInflate;
        Button createWorkfileButton = workfileSearchCreateWorkfileViewBindingInflate.createWorkfileButton;
        Intrinsics.checkNotNullExpressionValue(createWorkfileButton, "createWorkfileButton");
        this.button = createWorkfileButton;
    }

    public /* synthetic */ CreateWorkfileItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final Button getButton() {
        return this.button;
    }
}
