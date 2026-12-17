package com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemModel;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.R;
import com.xenione.libs.swipemaker.AbsCoordinatorLayout;
import com.xenione.libs.swipemaker.SwipeLayout;
import java.lang.ref.SoftReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemCell.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 h2\u00020\u0001:\u0002ghB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010I\u001a\u00020JH$J\b\u0010K\u001a\u00020JH$J\u000e\u0010L\u001a\u00020J2\u0006\u0010A\u001a\u00020BJ\u0010\u0010M\u001a\u00020J2\u0006\u0010A\u001a\u00020BH\u0004J\u001a\u0010N\u001a\u00020J2\b\u0010O\u001a\u0004\u0018\u00010(2\b\u0010P\u001a\u0004\u0018\u00010(J\u000e\u0010Q\u001a\u00020J2\u0006\u0010R\u001a\u00020\u0007J0\u0010T\u001a\u00020J2\u0006\u0010U\u001a\u00020=2\u0006\u0010V\u001a\u00020\u00072\u0006\u0010W\u001a\u00020\u00072\u0006\u0010X\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020\u0007H\u0014J\b\u0010Z\u001a\u00020JH\u0014J\b\u0010[\u001a\u00020JH\u0004J\u0006\u0010\\\u001a\u00020JJ\b\u0010]\u001a\u00020JH\u0002J\u0006\u0010^\u001a\u00020JJ\u0006\u0010_\u001a\u00020JJ\u0006\u0010`\u001a\u00020JJ\b\u0010a\u001a\u00020JH\u0002J\u0010\u0010b\u001a\u00020=2\u0006\u0010c\u001a\u00020dH\u0016J\u0010\u0010e\u001a\u00020J2\u0006\u0010f\u001a\u00020(H\u0004R\u0012\u0010\n\u001a\u00020\u000bX¤\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¤\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u000bX¤\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0012\u0010\u0014\u001a\u00020\u000fX¤\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0012\u0010\u0016\u001a\u00020\u0017X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX¤\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u0012\u0010\u001d\u001a\u00020\u000bX¤\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\rR\u0012\u0010\u001f\u001a\u00020 X¤\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0012\u0010#\u001a\u00020\u0017X¤\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0019R\u0012\u0010%\u001a\u00020 X¤\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\"R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010(X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u001c\u00100\u001a\u0004\u0018\u000101X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000107X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010>\"\u0004\b?\u0010@R\u001c\u0010A\u001a\u0004\u0018\u00010BX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0013\u0010G\u001a\u0004\u0018\u00010B8F¢\u0006\u0006\u001a\u0004\bH\u0010DR\u000e\u0010S\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006i"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell;", "Lcom/xenione/libs/swipemaker/AbsCoordinatorLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "overlayView", "Landroid/view/View;", "getOverlayView", "()Landroid/view/View;", "nameTextView", "Landroid/widget/TextView;", "getNameTextView", "()Landroid/widget/TextView;", "statusIndicatorView", "getStatusIndicatorView", "modifiedByTextView", "getModifiedByTextView", "modifiedByInfoLayout", "Landroid/widget/LinearLayout;", "getModifiedByInfoLayout", "()Landroid/widget/LinearLayout;", "isMandatoryImageView", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "dividerView", "getDividerView", "frameLayout", "Landroid/widget/FrameLayout;", "getFrameLayout", "()Landroid/widget/FrameLayout;", "textContainer", "getTextContainer", "shadowView", "getShadowView", "leftActionInfo", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/CellActionInfo;", "getLeftActionInfo", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/CellActionInfo;", "setLeftActionInfo", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/CellActionInfo;)V", "rightActionInfo", "getRightActionInfo", "setRightActionInfo", "swipeLayout", "Lcom/xenione/libs/swipemaker/SwipeLayout;", "getSwipeLayout", "()Lcom/xenione/libs/swipemaker/SwipeLayout;", "setSwipeLayout", "(Lcom/xenione/libs/swipemaker/SwipeLayout;)V", "delegate", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell$Delegate;", "getDelegate", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell$Delegate;", "setDelegate", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell$Delegate;)V", "isBottomShadowEnabled", "", "()Z", "setBottomShadowEnabled", "(Z)V", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;)V", "dataSource", "getDataSource", "setup", "", "configureCellActions", "setDataSource", "bindData", "setCellActions", "leftInfo", "rightInfo", "setDividerVisibility", "visibility", "didConfigureCellActions", "onLayout", "changed", "left", "top", "right", "bottom", "onAttachedToWindow", "ensureSingleOpenView", "resetLayout", "resetView", "closeSwipeActions", "showOverlay", "hideOverlay", "deselectOtherCells", "onInterceptTouchEvent", "event", "Landroid/view/MotionEvent;", "fireOnCellSwipedCompletely", "cellActionInfo", "Delegate", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SopItemCell extends AbsCoordinatorLayout {
    private static SoftReference<SopItemCell> lastSelectedSwipeCell;
    private Delegate delegate;
    private boolean didConfigureCellActions;
    private boolean isBottomShadowEnabled;
    private CellActionInfo leftActionInfo;
    private CellActionInfo rightActionInfo;
    private SwipeLayout swipeLayout;
    private ChecklistSopItemModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static int textContainerRightPadding = -1;
    private static int bottomShadowPadding = -1;

    /* JADX INFO: compiled from: SopItemCell.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell$Delegate;", "", "onCellTapped", "", "cell", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell;", "onCellActionTapped", "cellActionInfo", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/CellActionInfo;", "onCellSwipedCompletely", "deselectSelectedCells", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void deselectSelectedCells();

        void onCellActionTapped(SopItemCell cell, CellActionInfo cellActionInfo);

        void onCellSwipedCompletely(SopItemCell cell, CellActionInfo cellActionInfo);

        void onCellTapped(SopItemCell cell);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SopItemCell(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SopItemCell(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    protected abstract void configureCellActions();

    protected abstract View getDividerView();

    protected abstract FrameLayout getFrameLayout();

    protected abstract LinearLayout getModifiedByInfoLayout();

    protected abstract TextView getModifiedByTextView();

    protected abstract TextView getNameTextView();

    protected abstract View getOverlayView();

    protected abstract FrameLayout getShadowView();

    protected abstract View getStatusIndicatorView();

    protected abstract LinearLayout getTextContainer();

    protected abstract ImageView isMandatoryImageView();

    protected abstract void setup();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemCell(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public /* synthetic */ SopItemCell(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    protected final CellActionInfo getLeftActionInfo() {
        return this.leftActionInfo;
    }

    protected final void setLeftActionInfo(CellActionInfo cellActionInfo) {
        this.leftActionInfo = cellActionInfo;
    }

    protected final CellActionInfo getRightActionInfo() {
        return this.rightActionInfo;
    }

    protected final void setRightActionInfo(CellActionInfo cellActionInfo) {
        this.rightActionInfo = cellActionInfo;
    }

    protected final SwipeLayout getSwipeLayout() {
        return this.swipeLayout;
    }

    protected final void setSwipeLayout(SwipeLayout swipeLayout) {
        this.swipeLayout = swipeLayout;
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    /* JADX INFO: renamed from: isBottomShadowEnabled, reason: from getter */
    public final boolean getIsBottomShadowEnabled() {
        return this.isBottomShadowEnabled;
    }

    public final void setBottomShadowEnabled(boolean z) {
        this.isBottomShadowEnabled = z;
    }

    protected final ChecklistSopItemModel getViewModel() {
        return this.viewModel;
    }

    protected final void setViewModel(ChecklistSopItemModel checklistSopItemModel) {
        this.viewModel = checklistSopItemModel;
    }

    /* JADX INFO: renamed from: getDataSource, reason: from getter */
    public final ChecklistSopItemModel getViewModel() {
        return this.viewModel;
    }

    public final void setDataSource(ChecklistSopItemModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        setup();
        resetView();
        bindData(viewModel);
    }

    protected final void bindData(ChecklistSopItemModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        getNameTextView().setText(viewModel.getName());
        getStatusIndicatorView().setVisibility(viewModel.isComplete() ? 0 : 4);
        getModifiedByInfoLayout().setVisibility(viewModel.getIsModifiedByInfoVisible() ? 0 : 8);
        LinearLayout textContainer = getTextContainer();
        int paddingLeft = getTextContainer().getPaddingLeft();
        int paddingTop = getTextContainer().getPaddingTop();
        Companion companion = INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textContainer.setPadding(paddingLeft, paddingTop, companion.getTextContainerRightPadding(context), getTextContainer().getPaddingBottom());
        isMandatoryImageView().setVisibility(viewModel.isMandatory() ? 0 : 8);
        getModifiedByTextView().setText(viewModel.getModifiedByDisplayText());
        if (viewModel.getStatus() == WorkFileSopItemStatusType.Negative) {
            if (this.isBottomShadowEnabled) {
                getStatusIndicatorView().setBackgroundResource(R.drawable.round_bottom_left_red);
                return;
            }
            View statusIndicatorView = getStatusIndicatorView();
            ColorResCache.Companion companion2 = ColorResCache.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            statusIndicatorView.setBackgroundColor(companion2.getOrResolve(context2, com.cccis.cccone.R.color.indicator_red));
            return;
        }
        if (viewModel.getStatus() == WorkFileSopItemStatusType.Positive) {
            if (this.isBottomShadowEnabled) {
                getStatusIndicatorView().setBackgroundResource(R.drawable.round_bottom_left_green);
                return;
            }
            View statusIndicatorView2 = getStatusIndicatorView();
            ColorResCache.Companion companion3 = ColorResCache.INSTANCE;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            statusIndicatorView2.setBackgroundColor(companion3.getOrResolve(context3, com.cccis.cccone.R.color.secondaryGreen));
        }
    }

    public final void setCellActions(CellActionInfo leftInfo, CellActionInfo rightInfo) {
        this.leftActionInfo = leftInfo;
        this.rightActionInfo = rightInfo;
    }

    public final void setDividerVisibility(int visibility) {
        getDividerView().setVisibility(visibility);
    }

    @Override // com.xenione.libs.swipemaker.AbsCoordinatorLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (this.didConfigureCellActions) {
            return;
        }
        configureCellActions();
        this.didConfigureCellActions = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.isBottomShadowEnabled) {
            getShadowView().setBackgroundResource(R.drawable.round_bottom_border_white);
            getFrameLayout().setBackgroundResource(R.drawable.checklist_item_round_bottom_bkgd);
            try {
                ViewGroup innerLayout = ViewUtil.getInnerLayout(this);
                if (innerLayout != null) {
                    Companion companion = INSTANCE;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ViewUtil.adjustLayoutForBottomShadow(innerLayout, companion.getBottomShadowPadding(context));
                }
            } catch (Throwable th) {
                Tracer.traceError(th, "Failed to adjustLayoutForBottomShadow", new Object[0]);
            }
        }
    }

    protected final void ensureSingleOpenView() {
        INSTANCE.ensureSingleOpenCell(this);
        SoftReference<SopItemCell> softReference = lastSelectedSwipeCell;
        SopItemCell sopItemCell = softReference != null ? softReference.get() : null;
        if (sopItemCell != null && sopItemCell != this) {
            sopItemCell.closeSwipeActions();
        }
        lastSelectedSwipeCell = new SoftReference<>(this);
        deselectOtherCells();
    }

    public final void resetLayout() {
        closeSwipeActions();
        hideOverlay();
    }

    private final void resetView() {
        getNameTextView().setText("");
    }

    public final void closeSwipeActions() {
        SwipeLayout swipeLayout = this.swipeLayout;
        if (swipeLayout != null) {
            swipeLayout.translateTo(0);
        }
    }

    public final void showOverlay() {
        getOverlayView().setVisibility(0);
    }

    public final void hideOverlay() {
        getOverlayView().setVisibility(4);
    }

    private final void deselectOtherCells() {
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.deselectSelectedCells();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(event);
        if (event.getActionMasked() == 0) {
            requestDisallowInterceptTouchEvent(false);
        }
        if (event.getActionMasked() == 1) {
            Rect rect = new Rect();
            SwipeLayout swipeLayout = this.swipeLayout;
            if (swipeLayout != null) {
                swipeLayout.getHitRect(rect);
            }
            if (rect.contains((int) event.getX(), (int) event.getY())) {
                performClick();
                Delegate delegate = this.delegate;
                if (delegate != null) {
                    delegate.onCellTapped(this);
                }
            }
        }
        return zOnInterceptTouchEvent;
    }

    protected final void fireOnCellSwipedCompletely(CellActionInfo cellActionInfo) {
        Intrinsics.checkNotNullParameter(cellActionInfo, "cellActionInfo");
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.onCellSwipedCompletely(this, cellActionInfo);
        }
    }

    /* JADX INFO: compiled from: SopItemCell.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0004J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eR\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell$Companion;", "", "<init>", "()V", "lastSelectedSwipeCell", "Ljava/lang/ref/SoftReference;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell;", "ensureSingleOpenCell", "", "newCell", "textContainerRightPadding", "", "getTextContainerRightPadding", "context", "Landroid/content/Context;", "bottomShadowPadding", "getBottomShadowPadding", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        protected final void ensureSingleOpenCell(SopItemCell newCell) {
            Intrinsics.checkNotNullParameter(newCell, "newCell");
            SoftReference softReference = SopItemCell.lastSelectedSwipeCell;
            SopItemCell sopItemCell = softReference != null ? (SopItemCell) softReference.get() : null;
            if (sopItemCell == null) {
                SopItemCell.lastSelectedSwipeCell = new SoftReference(newCell);
            } else if (sopItemCell != newCell) {
                sopItemCell.closeSwipeActions();
                SopItemCell.lastSelectedSwipeCell = new SoftReference(newCell);
            }
        }

        public final int getTextContainerRightPadding(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (SopItemCell.textContainerRightPadding == -1) {
                SopItemCell.textContainerRightPadding = (int) ScreenUtil.convertDipToPixel(context, 32);
            }
            return SopItemCell.textContainerRightPadding;
        }

        public final int getBottomShadowPadding(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (SopItemCell.bottomShadowPadding == -1) {
                SopItemCell.bottomShadowPadding = (int) ScreenUtil.convertDipToPixel(context, 8);
            }
            return SopItemCell.bottomShadowPadding;
        }
    }
}
