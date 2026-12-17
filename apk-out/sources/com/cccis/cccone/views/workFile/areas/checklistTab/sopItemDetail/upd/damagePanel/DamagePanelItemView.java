package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.cccis.cccone.databinding.DamagePanelListItemViewBinding;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamagePanelViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020+H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR(\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006,"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelItemView;", "Landroid/widget/FrameLayout;", "Ljava/beans/PropertyChangeListener;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DamagePanelListItemViewBinding;", "damagePanelText", "Landroid/widget/TextView;", "getDamagePanelText", "()Landroid/widget/TextView;", "damagePanelImageView", "Landroid/widget/ImageView;", "getDamagePanelImageView", "()Landroid/widget/ImageView;", "selectedImageDrawable", "Landroid/graphics/drawable/Drawable;", "getSelectedImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setSelectedImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "imageDrawable", "getImageDrawable", "setImageDrawable", "newViewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelViewModel;", "viewModel", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelViewModel;)V", "setSelected", "", "isSelected", "", "propertyChange", "event", "Ljava/beans/PropertyChangeEvent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamagePanelItemView extends FrameLayout implements PropertyChangeListener {
    public static final int $stable = 8;
    private final DamagePanelListItemViewBinding binding;
    private final ImageView damagePanelImageView;
    private final TextView damagePanelText;
    private Drawable imageDrawable;
    private Drawable selectedImageDrawable;
    private DamagePanelViewModel viewModel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DamagePanelItemView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DamagePanelItemView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DamagePanelItemView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DamagePanelListItemViewBinding damagePanelListItemViewBindingInflate = DamagePanelListItemViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(damagePanelListItemViewBindingInflate, "inflate(...)");
        this.binding = damagePanelListItemViewBindingInflate;
        TextView damagePanelTextView = damagePanelListItemViewBindingInflate.damagePanelTextView;
        Intrinsics.checkNotNullExpressionValue(damagePanelTextView, "damagePanelTextView");
        this.damagePanelText = damagePanelTextView;
        ImageView damagePanelImageView = damagePanelListItemViewBindingInflate.damagePanelImageView;
        Intrinsics.checkNotNullExpressionValue(damagePanelImageView, "damagePanelImageView");
        this.damagePanelImageView = damagePanelImageView;
    }

    public /* synthetic */ DamagePanelItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final TextView getDamagePanelText() {
        return this.damagePanelText;
    }

    public final ImageView getDamagePanelImageView() {
        return this.damagePanelImageView;
    }

    public final Drawable getSelectedImageDrawable() {
        return this.selectedImageDrawable;
    }

    public final void setSelectedImageDrawable(Drawable drawable) {
        this.selectedImageDrawable = drawable;
    }

    public final Drawable getImageDrawable() {
        return this.imageDrawable;
    }

    public final void setImageDrawable(Drawable drawable) {
        this.imageDrawable = drawable;
    }

    public final DamagePanelViewModel getViewModel() {
        return this.viewModel;
    }

    public final void setViewModel(DamagePanelViewModel damagePanelViewModel) {
        this.viewModel = damagePanelViewModel;
        if (damagePanelViewModel != null) {
            damagePanelViewModel.addPropertyChangedListener(this);
            if (damagePanelViewModel.getShouldApplyContentInset()) {
                this.damagePanelImageView.animate().scaleY(0.65f).scaleX(0.65f);
            }
        }
    }

    @Override // android.view.View
    public void setSelected(boolean isSelected) {
        super.setSelected(isSelected);
        DamagePanelViewModel damagePanelViewModel = this.viewModel;
        if ((damagePanelViewModel != null && damagePanelViewModel.getIsSelected() && isSelected) || (isSelected && this.viewModel == null)) {
            this.damagePanelImageView.setImageDrawable(this.selectedImageDrawable);
            return;
        }
        DamagePanelViewModel damagePanelViewModel2 = this.viewModel;
        if ((damagePanelViewModel2 == null || damagePanelViewModel2.getIsSelected() || isSelected) && (isSelected || this.viewModel != null)) {
            return;
        }
        this.damagePanelImageView.setImageDrawable(this.imageDrawable);
    }

    @Override // java.beans.PropertyChangeListener
    public void propertyChange(PropertyChangeEvent event) {
        DamagePanelViewModel damagePanelViewModel;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!StringExtensionsKt.equalsIgnoreCase(event.getPropertyName(), "isSelected") || (damagePanelViewModel = this.viewModel) == null) {
            return;
        }
        setSelected(damagePanelViewModel.getIsSelected());
    }
}
