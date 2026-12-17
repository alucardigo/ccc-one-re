package com.cccis.cccone.views.workFile.areas.repairPlan.swipe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.cccis.cccone.views.workFile.areas.repairPlan.IRepairPlanCell;
import com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanItemInlineEditorView;
import com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanStatusIndicatorListViewItem;
import com.xenione.libs.swipemaker.AbsCoordinatorLayout;
import com.xenione.libs.swipemaker.SwipeLayout;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SwipeableRepairPlanCellBase extends AbsCoordinatorLayout implements ISwipeableRow {
    private static SoftReference<SwipeableRepairPlanCellBase> lastSelectedRow;
    private boolean isBackgroundViewSupported;

    public abstract View getDividerView();

    public abstract RepairPlanStatusIndicatorListViewItem getIndicatorView();

    public abstract RepairPlanItemInlineEditorView getInlineEditorView();

    public abstract IRepairPlanCell getRepairPlanCell();

    public abstract SwipeLayout getSwipeLayout();

    public SwipeableRepairPlanCellBase(Context context) {
        super(context);
        this.isBackgroundViewSupported = true;
    }

    public SwipeableRepairPlanCellBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isBackgroundViewSupported = true;
    }

    public SwipeableRepairPlanCellBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isBackgroundViewSupported = true;
    }

    public SwipeableRepairPlanCellBase(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.isBackgroundViewSupported = true;
    }

    @Override // com.xenione.libs.swipemaker.AbsCoordinatorLayout
    public void doInitialViewsLocation() {
        getSwipeLayout().setOnTranslateChangeListener(this);
        getSwipeLayout().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.repairPlan.swipe.SwipeableRepairPlanCellBase$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$doInitialViewsLocation$0(view);
            }
        });
        if (this.isBackgroundViewSupported) {
            getSwipeLayout().anchor(Integer.valueOf(getInlineEditorView().getRight()), 0, Integer.valueOf(getRight()));
        } else {
            getSwipeLayout().anchor(0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doInitialViewsLocation$0(View view) {
        ensureSingleOpenView();
        getSwipeLayout().translateTo(getInlineEditorView().getRight());
    }

    @Override // com.xenione.libs.swipemaker.SwipeLayout.OnTranslateChangeListener
    public void onTranslateChange(float f, int i, float f2) {
        ensureSingleOpenView();
    }

    @Override // com.cccis.cccone.views.workFile.areas.repairPlan.swipe.ISwipeableRow
    public void toggleBottomViewAnimated() {
        getSwipeLayout().translateTo(getInlineEditorView().getRight());
    }

    public void setBackgroundViewSupported(boolean z) {
        this.isBackgroundViewSupported = z;
    }

    private void ensureSingleOpenView() {
        SwipeableRepairPlanCellBase swipeableRepairPlanCellBase;
        SoftReference<SwipeableRepairPlanCellBase> softReference = lastSelectedRow;
        if (softReference != null && (swipeableRepairPlanCellBase = softReference.get()) != null && swipeableRepairPlanCellBase != this) {
            swipeableRepairPlanCellBase.getSwipeLayout().translateTo(0);
        }
        lastSelectedRow = new SoftReference<>(this);
    }
}
