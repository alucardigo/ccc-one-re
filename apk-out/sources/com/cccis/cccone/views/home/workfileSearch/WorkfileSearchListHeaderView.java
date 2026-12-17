package com.cccis.cccone.views.home.workfileSearch;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.cccis.cccone.databinding.WorkfileSearchResultListHeaderViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileSearchListHeaderView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchListHeaderView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileSearchResultListHeaderViewBinding;", "setText", "", "text", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSearchListHeaderView extends FrameLayout {
    public static final int $stable = 8;
    private final WorkfileSearchResultListHeaderViewBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileSearchListHeaderView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        WorkfileSearchResultListHeaderViewBinding workfileSearchResultListHeaderViewBindingInflate = WorkfileSearchResultListHeaderViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(workfileSearchResultListHeaderViewBindingInflate, "inflate(...)");
        this.binding = workfileSearchResultListHeaderViewBindingInflate;
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.binding.textView.setText(text);
    }
}
