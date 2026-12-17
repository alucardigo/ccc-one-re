package com.airbnb.epoxy;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.viewmodeladapter.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EpoxyVisibilityTracker.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 =2\u00020\u0001:\u0003=>?B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0004J\u0006\u0010%\u001a\u00020#J\u000e\u0010&\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0004J\u001a\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020\u0010H\u0002J\u001a\u0010+\u001a\u00020#2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010(\u001a\u00020)H\u0002J \u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020)H\u0002J0\u0010.\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020)2\u0006\u00102\u001a\u000203H\u0002J\u0010\u00104\u001a\u00020#2\u0006\u00105\u001a\u00020\u0004H\u0002J\u0010\u00106\u001a\u00020#2\u0006\u00105\u001a\u00020\u0004H\u0002J(\u00107\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00042\u0006\u00108\u001a\u0002092\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020)H\u0002J\b\u0010:\u001a\u00020#H\u0002J(\u0010;\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00042\u0006\u00108\u001a\u0002032\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020)H\u0002J\u0006\u0010<\u001a\u00020#R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00060\nR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00060\u000eR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/airbnb/epoxy/EpoxyVisibilityTracker;", "", "()V", "attachedRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "itemAnimatorFinishedListener", "Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemAnimatorFinishedListener;", "lastAdapterSeen", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/airbnb/epoxy/EpoxyVisibilityTracker$Listener;", "nestedTrackers", "", "observer", "Lcom/airbnb/epoxy/EpoxyVisibilityTracker$DataObserver;", "onChangedEnabled", "", "getOnChangedEnabled", "()Z", "setOnChangedEnabled", "(Z)V", "partialImpressionThresholdPercentage", "", "getPartialImpressionThresholdPercentage", "()Ljava/lang/Integer;", "setPartialImpressionThresholdPercentage", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "visibilityIdToItemMap", "Landroid/util/SparseArray;", "Lcom/airbnb/epoxy/EpoxyVisibilityItem;", "visibilityIdToItems", "", "visibleDataChanged", "attach", "", "recyclerView", "clearVisibilityStates", "detach", "processChangeEvent", "debug", "", "checkItemAnimator", "processChangeEventWithDetachedView", "detachedView", "Landroid/view/View;", "processChild", "child", "detachEvent", "eventOriginForDebug", "viewHolder", "Lcom/airbnb/epoxy/EpoxyViewHolder;", "processChildRecyclerViewAttached", "childRecyclerView", "processChildRecyclerViewDetached", "processModelGroupChildren", "epoxyHolder", "Lcom/airbnb/epoxy/ModelGroupHolder;", "processNewAdapterIfNecessary", "processVisibilityEvents", "requestVisibilityCheck", "Companion", "DataObserver", "Listener", "epoxy-adapter_release"}, k = 1, mv = {1, 4, 2})
public final class EpoxyVisibilityTracker {
    public static final boolean DEBUG_LOG = false;
    private static final String TAG = "EpoxyVisibilityTracker";
    private RecyclerView attachedRecyclerView;
    private RecyclerView.Adapter<?> lastAdapterSeen;
    private Integer partialImpressionThresholdPercentage;
    private boolean visibleDataChanged;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int TAG_ID = R.id.epoxy_visibility_tracker;
    private final RecyclerView.ItemAnimator.ItemAnimatorFinishedListener itemAnimatorFinishedListener = new RecyclerView.ItemAnimator.ItemAnimatorFinishedListener() { // from class: com.airbnb.epoxy.EpoxyVisibilityTracker$itemAnimatorFinishedListener$1
        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorFinishedListener
        public final void onAnimationsFinished() {
            this.this$0.processChangeEvent("ItemAnimatorFinishedListener.onAnimationsFinished", false);
        }
    };
    private final SparseArray<EpoxyVisibilityItem> visibilityIdToItemMap = new SparseArray<>();
    private final List<EpoxyVisibilityItem> visibilityIdToItems = new ArrayList();
    private final Listener listener = new Listener();
    private final DataObserver observer = new DataObserver();
    private final Map<RecyclerView, EpoxyVisibilityTracker> nestedTrackers = new HashMap();
    private boolean onChangedEnabled = true;

    public final boolean getOnChangedEnabled() {
        return this.onChangedEnabled;
    }

    public final void setOnChangedEnabled(boolean z) {
        this.onChangedEnabled = z;
    }

    public final Integer getPartialImpressionThresholdPercentage() {
        return this.partialImpressionThresholdPercentage;
    }

    public final void setPartialImpressionThresholdPercentage(Integer num) {
        this.partialImpressionThresholdPercentage = num;
    }

    public final void attach(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.attachedRecyclerView = recyclerView;
        recyclerView.addOnScrollListener(this.listener);
        recyclerView.addOnLayoutChangeListener(this.listener);
        recyclerView.addOnChildAttachStateChangeListener(this.listener);
        INSTANCE.setTracker(recyclerView, this);
    }

    public final void detach(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.removeOnScrollListener(this.listener);
        recyclerView.removeOnLayoutChangeListener(this.listener);
        recyclerView.removeOnChildAttachStateChangeListener(this.listener);
        INSTANCE.setTracker(recyclerView, null);
        this.attachedRecyclerView = null;
    }

    public final void clearVisibilityStates() {
        this.visibilityIdToItemMap.clear();
        this.visibilityIdToItems.clear();
    }

    public final void requestVisibilityCheck() {
        processChangeEvent$default(this, "requestVisibilityCheck", false, 2, null);
    }

    static /* synthetic */ void processChangeEvent$default(EpoxyVisibilityTracker epoxyVisibilityTracker, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        epoxyVisibilityTracker.processChangeEvent(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processChangeEvent(String debug, boolean checkItemAnimator) {
        RecyclerView recyclerView = this.attachedRecyclerView;
        if (recyclerView != null) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (checkItemAnimator && itemAnimator != null) {
                if (itemAnimator.isRunning(this.itemAnimatorFinishedListener)) {
                    processChangeEventWithDetachedView(null, debug);
                    return;
                }
                return;
            }
            processChangeEventWithDetachedView(null, debug);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processChangeEventWithDetachedView(View detachedView, String debug) {
        RecyclerView recyclerView = this.attachedRecyclerView;
        if (recyclerView != null) {
            processNewAdapterIfNecessary();
            if (detachedView != null) {
                processChild(detachedView, true, debug);
            }
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (childAt != null && childAt != detachedView) {
                    processChild(childAt, false, debug);
                }
            }
        }
    }

    private final void processNewAdapterIfNecessary() {
        RecyclerView.Adapter<?> adapter;
        RecyclerView recyclerView = this.attachedRecyclerView;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null || Intrinsics.areEqual(this.lastAdapterSeen, adapter)) {
            return;
        }
        RecyclerView.Adapter<?> adapter2 = this.lastAdapterSeen;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.observer);
        }
        adapter.registerAdapterDataObserver(this.observer);
        this.lastAdapterSeen = adapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processChild(View child, boolean detachEvent, String eventOriginForDebug) {
        RecyclerView recyclerView = this.attachedRecyclerView;
        if (recyclerView != null) {
            RecyclerView.ViewHolder childViewHolder = (child.getParent() == null || child.getParent() == recyclerView) ? recyclerView.getChildViewHolder(child) : null;
            if (childViewHolder instanceof EpoxyViewHolder) {
                EpoxyViewHolder epoxyViewHolder = (EpoxyViewHolder) childViewHolder;
                EpoxyHolder holder = epoxyViewHolder.getHolder();
                processChild(recyclerView, child, detachEvent, eventOriginForDebug, epoxyViewHolder);
                if (holder instanceof ModelGroupHolder) {
                    processModelGroupChildren(recyclerView, (ModelGroupHolder) holder, detachEvent, eventOriginForDebug);
                }
            }
        }
    }

    private final void processModelGroupChildren(RecyclerView recyclerView, ModelGroupHolder epoxyHolder, boolean detachEvent, String eventOriginForDebug) {
        for (EpoxyViewHolder groupChildHolder : epoxyHolder.getViewHolders()) {
            if (groupChildHolder.itemView instanceof RecyclerView) {
                if (detachEvent) {
                    View view = groupChildHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(view, "groupChildHolder.itemView");
                    processChildRecyclerViewDetached((RecyclerView) view);
                } else {
                    View view2 = groupChildHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(view2, "groupChildHolder.itemView");
                    processChildRecyclerViewAttached((RecyclerView) view2);
                }
            }
            View view3 = groupChildHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "groupChildHolder.itemView");
            Intrinsics.checkNotNullExpressionValue(groupChildHolder, "groupChildHolder");
            processChild(recyclerView, view3, detachEvent, eventOriginForDebug, groupChildHolder);
        }
    }

    private final void processChild(RecyclerView recyclerView, View child, boolean detachEvent, String eventOriginForDebug, EpoxyViewHolder viewHolder) {
        EpoxyVisibilityTracker epoxyVisibilityTracker;
        if (processVisibilityEvents(recyclerView, viewHolder, detachEvent, eventOriginForDebug) && (child instanceof RecyclerView) && (epoxyVisibilityTracker = this.nestedTrackers.get(child)) != null) {
            processChangeEvent$default(epoxyVisibilityTracker, "parent", false, 2, null);
        }
    }

    private final boolean processVisibilityEvents(RecyclerView recyclerView, EpoxyViewHolder epoxyHolder, boolean detachEvent, String eventOriginForDebug) {
        View view = epoxyHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "epoxyHolder.itemView");
        int iIdentityHashCode = System.identityHashCode(view);
        EpoxyVisibilityItem epoxyVisibilityItem = this.visibilityIdToItemMap.get(iIdentityHashCode);
        if (epoxyVisibilityItem == null) {
            epoxyVisibilityItem = new EpoxyVisibilityItem(Integer.valueOf(epoxyHolder.getAdapterPosition()));
            this.visibilityIdToItemMap.put(iIdentityHashCode, epoxyVisibilityItem);
            this.visibilityIdToItems.add(epoxyVisibilityItem);
        } else if (epoxyHolder.getAdapterPosition() != -1 && epoxyVisibilityItem.getAdapterPosition() != epoxyHolder.getAdapterPosition()) {
            epoxyVisibilityItem.reset(epoxyHolder.getAdapterPosition());
        }
        if (!epoxyVisibilityItem.update(view, recyclerView, detachEvent)) {
            return false;
        }
        epoxyVisibilityItem.handleVisible(epoxyHolder, detachEvent);
        Integer num = this.partialImpressionThresholdPercentage;
        if (num != null) {
            epoxyVisibilityItem.handlePartialImpressionVisible(epoxyHolder, detachEvent, num.intValue());
        }
        epoxyVisibilityItem.handleFocus(epoxyHolder, detachEvent);
        epoxyVisibilityItem.handleFullImpressionVisible(epoxyHolder, detachEvent);
        return epoxyVisibilityItem.handleChanged(epoxyHolder, this.onChangedEnabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processChildRecyclerViewAttached(RecyclerView childRecyclerView) {
        EpoxyVisibilityTracker tracker = INSTANCE.getTracker(childRecyclerView);
        if (tracker == null) {
            tracker = new EpoxyVisibilityTracker();
            tracker.partialImpressionThresholdPercentage = this.partialImpressionThresholdPercentage;
            tracker.attach(childRecyclerView);
        }
        this.nestedTrackers.put(childRecyclerView, tracker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processChildRecyclerViewDetached(RecyclerView childRecyclerView) {
        this.nestedTrackers.remove(childRecyclerView);
    }

    /* JADX INFO: compiled from: EpoxyVisibilityTracker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016JP\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016J \u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0016¨\u0006\u0019"}, d2 = {"Lcom/airbnb/epoxy/EpoxyVisibilityTracker$Listener;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "Landroid/view/View$OnLayoutChangeListener;", "Landroidx/recyclerview/widget/RecyclerView$OnChildAttachStateChangeListener;", "(Lcom/airbnb/epoxy/EpoxyVisibilityTracker;)V", "onChildViewAttachedToWindow", "", "child", "Landroid/view/View;", "onChildViewDetachedFromWindow", "onLayoutChange", "recyclerView", "left", "", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "onScrolled", "Landroidx/recyclerview/widget/RecyclerView;", "dx", "dy", "epoxy-adapter_release"}, k = 1, mv = {1, 4, 2})
    private final class Listener extends RecyclerView.OnScrollListener implements View.OnLayoutChangeListener, RecyclerView.OnChildAttachStateChangeListener {
        public Listener() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View recyclerView, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            EpoxyVisibilityTracker.processChangeEvent$default(EpoxyVisibilityTracker.this, "onLayoutChange", false, 2, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            EpoxyVisibilityTracker.processChangeEvent$default(EpoxyVisibilityTracker.this, "onScrolled", false, 2, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewAttachedToWindow(View child) {
            Intrinsics.checkNotNullParameter(child, "child");
            if (child instanceof RecyclerView) {
                EpoxyVisibilityTracker.this.processChildRecyclerViewAttached((RecyclerView) child);
            }
            EpoxyVisibilityTracker.this.processChild(child, false, "onChildViewAttachedToWindow");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewDetachedFromWindow(View child) {
            Intrinsics.checkNotNullParameter(child, "child");
            if (child instanceof RecyclerView) {
                EpoxyVisibilityTracker.this.processChildRecyclerViewDetached((RecyclerView) child);
            }
            boolean z = EpoxyVisibilityTracker.this.visibleDataChanged;
            EpoxyVisibilityTracker epoxyVisibilityTracker = EpoxyVisibilityTracker.this;
            if (z) {
                epoxyVisibilityTracker.processChangeEventWithDetachedView(child, "onChildViewDetachedFromWindow");
                EpoxyVisibilityTracker.this.visibleDataChanged = false;
            } else {
                epoxyVisibilityTracker.processChild(child, true, "onChildViewDetachedFromWindow");
            }
        }
    }

    /* JADX INFO: compiled from: EpoxyVisibilityTracker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J \u0010\u0010\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¨\u0006\u0012"}, d2 = {"Lcom/airbnb/epoxy/EpoxyVisibilityTracker$DataObserver;", "Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;", "(Lcom/airbnb/epoxy/EpoxyVisibilityTracker;)V", "notEpoxyManaged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "onChanged", "", "onItemMoved", "fromPosition", "", "toPosition", "onItemRangeInserted", "positionStart", "itemCount", "onItemRangeMoved", "onItemRangeRemoved", "epoxy-adapter_release"}, k = 1, mv = {1, 4, 2})
    public final class DataObserver extends RecyclerView.AdapterDataObserver {
        public DataObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            if (notEpoxyManaged(EpoxyVisibilityTracker.this.attachedRecyclerView)) {
                return;
            }
            EpoxyVisibilityTracker.this.visibilityIdToItemMap.clear();
            EpoxyVisibilityTracker.this.visibilityIdToItems.clear();
            EpoxyVisibilityTracker.this.visibleDataChanged = true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            if (notEpoxyManaged(EpoxyVisibilityTracker.this.attachedRecyclerView)) {
                return;
            }
            for (EpoxyVisibilityItem epoxyVisibilityItem : EpoxyVisibilityTracker.this.visibilityIdToItems) {
                if (epoxyVisibilityItem.getAdapterPosition() >= positionStart) {
                    EpoxyVisibilityTracker.this.visibleDataChanged = true;
                    epoxyVisibilityItem.shiftBy(itemCount);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int positionStart, int itemCount) {
            if (notEpoxyManaged(EpoxyVisibilityTracker.this.attachedRecyclerView)) {
                return;
            }
            for (EpoxyVisibilityItem epoxyVisibilityItem : EpoxyVisibilityTracker.this.visibilityIdToItems) {
                if (epoxyVisibilityItem.getAdapterPosition() >= positionStart) {
                    EpoxyVisibilityTracker.this.visibleDataChanged = true;
                    epoxyVisibilityItem.shiftBy(-itemCount);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            if (notEpoxyManaged(EpoxyVisibilityTracker.this.attachedRecyclerView)) {
                return;
            }
            for (int i = 0; i < itemCount; i++) {
                onItemMoved(fromPosition + i, toPosition + i);
            }
        }

        private final void onItemMoved(int fromPosition, int toPosition) {
            if (notEpoxyManaged(EpoxyVisibilityTracker.this.attachedRecyclerView)) {
                return;
            }
            for (EpoxyVisibilityItem epoxyVisibilityItem : EpoxyVisibilityTracker.this.visibilityIdToItems) {
                int adapterPosition = epoxyVisibilityItem.getAdapterPosition();
                if (adapterPosition == fromPosition) {
                    epoxyVisibilityItem.shiftBy(toPosition - fromPosition);
                    EpoxyVisibilityTracker.this.visibleDataChanged = true;
                } else if (fromPosition < toPosition) {
                    if (fromPosition + 1 <= adapterPosition && toPosition >= adapterPosition) {
                        epoxyVisibilityItem.shiftBy(-1);
                        EpoxyVisibilityTracker.this.visibleDataChanged = true;
                    }
                } else if (fromPosition > toPosition && toPosition <= adapterPosition && fromPosition > adapterPosition) {
                    epoxyVisibilityItem.shiftBy(1);
                    EpoxyVisibilityTracker.this.visibleDataChanged = true;
                }
            }
        }

        private final boolean notEpoxyManaged(RecyclerView recyclerView) {
            return recyclerView == null || !(recyclerView.getAdapter() instanceof BaseEpoxyAdapter);
        }
    }

    /* JADX INFO: compiled from: EpoxyVisibilityTracker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/airbnb/epoxy/EpoxyVisibilityTracker$Companion;", "", "()V", "DEBUG_LOG", "", "TAG", "", "TAG_ID", "", "getTracker", "Lcom/airbnb/epoxy/EpoxyVisibilityTracker;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "setTracker", "", "tracker", "epoxy-adapter_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final EpoxyVisibilityTracker getTracker(RecyclerView recyclerView) {
            return (EpoxyVisibilityTracker) recyclerView.getTag(EpoxyVisibilityTracker.TAG_ID);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setTracker(RecyclerView recyclerView, EpoxyVisibilityTracker tracker) {
            recyclerView.setTag(EpoxyVisibilityTracker.TAG_ID, tracker);
        }
    }
}
