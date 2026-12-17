package com.cccis.cccone.views.home.workfileSearch;

import android.content.Context;
import android.view.LayoutInflater;
import com.cccis.cccone.databinding.RecentWorkfileSearchResultItemViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecentWorkfilesSearchResultItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0014J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/RecentWorkfilesSearchResultItemView;", "Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchResultItemView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/cccis/cccone/databinding/RecentWorkfileSearchResultItemViewBinding;", "init", "", "prepareForReuse", "isLast", "", "configureDivider", "clearUnusedViews", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RecentWorkfilesSearchResultItemView extends WorkfileSearchResultItemView {
    public static final int $stable = 8;
    private RecentWorkfileSearchResultItemViewBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentWorkfilesSearchResultItemView(Context context) {
        super(context, null, 0, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.WorkfileSearchResultItemView
    protected void init() {
        RecentWorkfileSearchResultItemViewBinding recentWorkfileSearchResultItemViewBindingInflate = RecentWorkfileSearchResultItemViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(recentWorkfileSearchResultItemViewBindingInflate, "inflate(...)");
        this.binding = recentWorkfileSearchResultItemViewBindingInflate;
        clearUnusedViews();
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.WorkfileSearchResultItemView
    public void prepareForReuse(boolean isLast) {
        super.prepareForReuse(isLast);
        clearUnusedViews();
    }

    @Override // com.cccis.cccone.views.home.workfileSearch.WorkfileSearchResultItemView
    public void configureDivider(boolean isLast) {
        clearUnusedViews();
    }

    private final void clearUnusedViews() {
        RecentWorkfileSearchResultItemViewBinding recentWorkfileSearchResultItemViewBinding = this.binding;
        RecentWorkfileSearchResultItemViewBinding recentWorkfileSearchResultItemViewBinding2 = null;
        if (recentWorkfileSearchResultItemViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            recentWorkfileSearchResultItemViewBinding = null;
        }
        recentWorkfileSearchResultItemViewBinding.shadowFrame.setElevation(0.0f);
        RecentWorkfileSearchResultItemViewBinding recentWorkfileSearchResultItemViewBinding3 = this.binding;
        if (recentWorkfileSearchResultItemViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            recentWorkfileSearchResultItemViewBinding2 = recentWorkfileSearchResultItemViewBinding3;
        }
        recentWorkfileSearchResultItemViewBinding2.divider.setVisibility(8);
    }
}
