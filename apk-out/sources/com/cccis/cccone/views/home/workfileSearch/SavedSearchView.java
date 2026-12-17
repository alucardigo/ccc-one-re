package com.cccis.cccone.views.home.workfileSearch;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.SavedSearchViewBottomBinding;
import com.cccis.cccone.databinding.SavedSearchViewInnerBinding;
import com.cccis.framework.ui.ViewExtensions;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedSearchView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0015H\u0016R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/SavedSearchView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "isLast", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V", "bottomBinding", "Lcom/cccis/cccone/databinding/SavedSearchViewBottomBinding;", "innerBinding", "Lcom/cccis/cccone/databinding/SavedSearchViewInnerBinding;", "viewGroup", "Landroid/view/ViewGroup;", "getViewGroup", "()Landroid/view/ViewGroup;", "spacer", "Landroid/view/View;", "getSpacer", "()Landroid/view/View;", "addView", "", Promotion.ACTION_VIEW, "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SavedSearchView extends CCCFrameLayout {
    public static final int $stable = 8;
    private SavedSearchViewBottomBinding bottomBinding;
    private SavedSearchViewInnerBinding innerBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SavedSearchView(Context ctx) {
        this(ctx, null, 0, false, 14, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SavedSearchView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, false, 12, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SavedSearchView(Context ctx, AttributeSet attributeSet, int i) {
        this(ctx, attributeSet, i, false, 8, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SavedSearchView(Context ctx, AttributeSet attributeSet, int i, boolean z) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(ctx);
        if (z) {
            layoutInflaterFrom.inflate(R.layout.saved_search_view_bottom, this);
            this.bottomBinding = SavedSearchViewBottomBinding.bind(ViewExtensions.INSTANCE.firstChild(this));
        } else {
            layoutInflaterFrom.inflate(R.layout.saved_search_view_inner, this);
            this.innerBinding = SavedSearchViewInnerBinding.bind(ViewExtensions.INSTANCE.firstChild(this));
        }
    }

    public /* synthetic */ SavedSearchView(Context context, AttributeSet attributeSet, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? true : z);
    }

    public final ViewGroup getViewGroup() {
        LinearLayout linearLayout;
        SavedSearchViewBottomBinding savedSearchViewBottomBinding = this.bottomBinding;
        if (savedSearchViewBottomBinding != null && (linearLayout = savedSearchViewBottomBinding.materialCardContent) != null) {
            return linearLayout;
        }
        SavedSearchViewInnerBinding savedSearchViewInnerBinding = this.innerBinding;
        LinearLayout linearLayout2 = savedSearchViewInnerBinding != null ? savedSearchViewInnerBinding.materialCardContent : null;
        if (linearLayout2 != null) {
            return linearLayout2;
        }
        throw new IllegalStateException("missing binding for materialCardContent");
    }

    private final View getSpacer() {
        View view;
        SavedSearchViewBottomBinding savedSearchViewBottomBinding = this.bottomBinding;
        if (savedSearchViewBottomBinding != null && (view = savedSearchViewBottomBinding.spacer) != null) {
            return view;
        }
        SavedSearchViewInnerBinding savedSearchViewInnerBinding = this.innerBinding;
        View view2 = savedSearchViewInnerBinding != null ? savedSearchViewInnerBinding.spacer : null;
        if (view2 != null) {
            return view2;
        }
        throw new IllegalStateException("missing binding for spacer");
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getViewGroup().addView(view, getViewGroup().indexOfChild(getSpacer()) + 1);
    }
}
