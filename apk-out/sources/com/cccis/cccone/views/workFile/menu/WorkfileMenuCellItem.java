package com.cccis.cccone.views.workFile.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkfileMenuCellBinding;
import com.cccis.cccone.views.workFile.viewModels.ContactMenuItem;
import com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem;
import com.cccis.cccone.views.workFile.viewModels.WorkfileMenuItemType;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileMenuCellItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0003J$\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0017\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\u0011H\u0002J\u001a\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\rH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u0000X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuCellItem;", "Landroid/widget/FrameLayout;", "Lcom/cccis/cccone/views/workFile/menu/IWorkfileMenuCell;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/cccis/cccone/databinding/WorkfileMenuCellBinding;", Promotion.ACTION_VIEW, "getView", "()Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuCellItem;", "bindData", "", "itemModel", "Lcom/cccis/cccone/views/workFile/viewModels/IWorkfileMenuItem;", "getAccentColor", "", "itemType", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;", "highlight", "", "setIconDrawable", "drawableRes", "drawableTint", "setLabel", "label", "", "tint", "setupAsPreferred", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileMenuCellItem extends FrameLayout implements IWorkfileMenuCell {
    public static final int $stable = 8;
    private final WorkfileMenuCellBinding binding;
    private final WorkfileMenuCellItem view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileMenuCellItem(Context ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WorkfileMenuCellBinding workfileMenuCellBindingInflate = WorkfileMenuCellBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(workfileMenuCellBindingInflate, "inflate(...)");
        this.binding = workfileMenuCellBindingInflate;
        this.view = this;
    }

    @Override // com.cccis.cccone.views.workFile.menu.IWorkfileMenuCell
    public WorkfileMenuCellItem getView() {
        return this.view;
    }

    @Override // com.cccis.cccone.views.workFile.menu.IWorkfileMenuCell
    public void bindData(IWorkfileMenuItem itemModel) {
        Intrinsics.checkNotNullParameter(itemModel, "itemModel");
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        int accentColor = getAccentColor(context, itemModel.getType(), itemModel.getHighlight());
        setIconDrawable(context, itemModel.getIconDrawableRes(), accentColor);
        setLabel(itemModel.getTitle(), accentColor);
        if ((itemModel instanceof ContactMenuItem) && ((ContactMenuItem) itemModel).isPreferred()) {
            setupAsPreferred();
        }
    }

    private final int getAccentColor(Context ctx, WorkfileMenuItemType itemType, boolean highlight) {
        int i;
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        if (highlight || itemType == WorkfileMenuItemType.ChecklistComplexEdit) {
            i = R.color.primaryBlue;
        } else {
            i = R.color.secondaryText;
        }
        return companion.getOrResolve(ctx, i);
    }

    private final void setIconDrawable(Context ctx, int drawableRes, int drawableTint) {
        Drawable drawable = ContextCompat.getDrawable(ctx, drawableRes);
        if (drawable != null) {
            drawable.setTint(drawableTint);
            this.binding.iconView.setImageDrawable(drawable);
        }
    }

    private final void setLabel(String label, int tint) {
        this.binding.menuItemTextView.setText(label);
        this.binding.menuItemTextView.setTextColor(tint);
    }

    private final void setupAsPreferred() {
        this.binding.isPreferredLabel.setVisibility(0);
    }
}
