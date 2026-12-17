package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.cccis.cccone.databinding.DamageTypeListViewBinding;
import com.cccis.cccone.p002domainobjects.DamageType;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamageTypeViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0013J\u0010\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020+H\u0016J\u0014\u0010,\u001a\u00020 *\u00020-2\u0006\u0010.\u001a\u00020/H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u00060"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeListView;", "Landroid/widget/FrameLayout;", "Ljava/beans/PropertyChangeListener;", "Landroid/view/View$OnClickListener;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DamageTypeListViewBinding;", "content", "Landroid/view/ViewGroup;", "getContent", "()Landroid/view/ViewGroup;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeListViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeListViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeListViewModel;)V", "selectedIndex", "getSelectedIndex", "()I", "setSelectedIndex", "(I)V", "damageTypeColorUtil", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeColorUtil;", "initView", "", "vm", "selectedDamageType", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeViewModel;", "getSelectedDamageType", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeViewModel;", "propertyChange", "event", "Ljava/beans/PropertyChangeEvent;", "onClick", "v", "Landroid/view/View;", "setSelectedDamageType", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeListItemView;", "damageType", "Lcom/cccis/cccone/domainobjects/DamageType;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamageTypeListView extends FrameLayout implements PropertyChangeListener, View.OnClickListener {
    public static final int $stable = 8;
    private final DamageTypeListViewBinding binding;
    private final ViewGroup content;
    private final DamageTypeColorUtil damageTypeColorUtil;
    private int selectedIndex;
    public DamageTypeListViewModel viewModel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DamageTypeListView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DamageTypeListView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DamageTypeListView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DamageTypeListViewBinding damageTypeListViewBindingInflate = DamageTypeListViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(damageTypeListViewBindingInflate, "inflate(...)");
        this.binding = damageTypeListViewBindingInflate;
        LinearLayout scrollContent = damageTypeListViewBindingInflate.scrollContent;
        Intrinsics.checkNotNullExpressionValue(scrollContent, "scrollContent");
        this.content = scrollContent;
        this.damageTypeColorUtil = new DamageTypeColorUtil(ctx);
    }

    public /* synthetic */ DamageTypeListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ViewGroup getContent() {
        return this.content;
    }

    public final DamageTypeListViewModel getViewModel() {
        DamageTypeListViewModel damageTypeListViewModel = this.viewModel;
        if (damageTypeListViewModel != null) {
            return damageTypeListViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(DamageTypeListViewModel damageTypeListViewModel) {
        Intrinsics.checkNotNullParameter(damageTypeListViewModel, "<set-?>");
        this.viewModel = damageTypeListViewModel;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final void setSelectedIndex(int i) {
        this.selectedIndex = i;
    }

    public final void initView(DamageTypeListViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        setViewModel(vm);
        getViewModel().addPropertyChangedListener(this);
        Iterator<T> it = getViewModel().getDamageTypes().iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            DamageType damageType = ((DamageTypeViewModel) it.next()).getDamageType();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DamageTypeListItemView damageTypeListItemView = new DamageTypeListItemView(context, null, 0, 6, null);
            damageTypeListItemView.setShortTitle(DamageTypeTitleUtil.INSTANCE.getDamageTypeString(damageType, true));
            damageTypeListItemView.setTitle(DamageTypeTitleUtil.INSTANCE.getDamageTypeString(damageType, false));
            damageTypeListItemView.setOnClickListener(this);
            this.content.addView(damageTypeListItemView);
            if (i == 0) {
                damageTypeListItemView.setSelected(true);
                setSelectedDamageType(damageTypeListItemView, damageType);
            }
            i = i2;
        }
    }

    private final DamageTypeViewModel getSelectedDamageType() {
        return getViewModel().getDamageTypes().get(this.selectedIndex);
    }

    @Override // java.beans.PropertyChangeListener
    public void propertyChange(PropertyChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getOldValue() == null && StringExtensionsKt.equalsIgnoreCase(event.getPropertyName(), "selectedDamageType")) {
            int iIndexOf = CollectionsKt.indexOf((List<? extends Object>) getViewModel().getDamageTypes(), event.getNewValue());
            this.selectedIndex = iIndexOf;
            View childAt = this.content.getChildAt(iIndexOf);
            if (childAt != null) {
                onClick(childAt);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.selectedIndex = this.content.indexOfChild(v);
        DamageTypeViewModel selectedDamageType = getSelectedDamageType();
        getViewModel().setSelectedDamageType(selectedDamageType);
        int childCount = this.content.getChildCount();
        for (int i = 0; i < childCount; i++) {
            this.content.getChildAt(i).setSelected(false);
        }
        DamageTypeListItemView damageTypeListItemView = (DamageTypeListItemView) v;
        damageTypeListItemView.setSelected(true);
        setSelectedDamageType(damageTypeListItemView, selectedDamageType.getDamageType());
    }

    private final void setSelectedDamageType(DamageTypeListItemView damageTypeListItemView, DamageType damageType) {
        Drawable background = damageTypeListItemView.getContainerView().getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.StateListDrawable");
        Drawable current = ((StateListDrawable) background).getCurrent();
        Intrinsics.checkNotNull(current, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) current).setColor(this.damageTypeColorUtil.colorForDamageType(damageType));
    }
}
