package com.airbnb.epoxy;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.viewmodeladapter.R;

/* JADX INFO: loaded from: classes5.dex */
public abstract class EpoxyModelTouchCallback<T extends EpoxyModel> extends EpoxyTouchHelperCallback implements EpoxyDragCallback<T>, EpoxySwipeCallback<T> {
    private static final int TOUCH_DEBOUNCE_MILLIS = 300;
    private final EpoxyController controller;
    private EpoxyViewHolder holderBeingDragged;
    private EpoxyViewHolder holderBeingSwiped;
    private final Class<T> targetModelClass;

    @Override // com.airbnb.epoxy.BaseEpoxyTouchCallback
    public void clearView(T t, View view) {
    }

    @Override // com.airbnb.epoxy.EpoxyDragCallback
    public void onDragReleased(T t, View view) {
    }

    @Override // com.airbnb.epoxy.EpoxyDragCallback
    public void onDragStarted(T t, View view, int i) {
    }

    @Override // com.airbnb.epoxy.EpoxyDragCallback
    public void onModelMoved(int i, int i2, T t, View view) {
    }

    @Override // com.airbnb.epoxy.EpoxySwipeCallback
    public void onSwipeCompleted(T t, View view, int i, int i2) {
    }

    @Override // com.airbnb.epoxy.EpoxySwipeCallback
    public void onSwipeProgressChanged(T t, View view, float f, Canvas canvas) {
    }

    @Override // com.airbnb.epoxy.EpoxySwipeCallback
    public void onSwipeReleased(T t, View view) {
    }

    @Override // com.airbnb.epoxy.EpoxySwipeCallback
    public void onSwipeStarted(T t, View view, int i) {
    }

    public EpoxyModelTouchCallback(EpoxyController epoxyController, Class<T> cls) {
        this.controller = epoxyController;
        this.targetModelClass = cls;
    }

    @Override // com.airbnb.epoxy.EpoxyTouchHelperCallback
    protected int getMovementFlags(RecyclerView recyclerView, EpoxyViewHolder epoxyViewHolder) {
        EpoxyModel<?> model = epoxyViewHolder.getModel();
        if (!(this.holderBeingDragged == null && this.holderBeingSwiped == null && recyclerViewHasSelection(recyclerView)) && isTouchableModel(model)) {
            return getMovementFlagsForModel(model, epoxyViewHolder.getAdapterPosition());
        }
        return 0;
    }

    @Override // com.airbnb.epoxy.EpoxyTouchHelperCallback
    protected boolean canDropOver(RecyclerView recyclerView, EpoxyViewHolder epoxyViewHolder, EpoxyViewHolder epoxyViewHolder2) {
        return isTouchableModel(epoxyViewHolder2.getModel());
    }

    protected boolean isTouchableModel(EpoxyModel<?> epoxyModel) {
        return this.targetModelClass.isInstance(epoxyModel);
    }

    @Override // com.airbnb.epoxy.EpoxyTouchHelperCallback
    protected boolean onMove(RecyclerView recyclerView, EpoxyViewHolder epoxyViewHolder, EpoxyViewHolder epoxyViewHolder2) {
        if (this.controller == null) {
            throw new IllegalStateException("A controller must be provided in the constructor if dragging is enabled");
        }
        int adapterPosition = epoxyViewHolder.getAdapterPosition();
        int adapterPosition2 = epoxyViewHolder2.getAdapterPosition();
        this.controller.moveModel(adapterPosition, adapterPosition2);
        EpoxyModel<?> model = epoxyViewHolder.getModel();
        if (!isTouchableModel(model)) {
            throw new IllegalStateException("A model was dragged that is not a valid target: " + model.getClass());
        }
        onModelMoved(adapterPosition, adapterPosition2, model, epoxyViewHolder.itemView);
        return true;
    }

    @Override // com.airbnb.epoxy.EpoxyTouchHelperCallback
    protected void onSwiped(EpoxyViewHolder epoxyViewHolder, int i) {
        EpoxyModel<?> model = epoxyViewHolder.getModel();
        View view = epoxyViewHolder.itemView;
        int adapterPosition = epoxyViewHolder.getAdapterPosition();
        if (!isTouchableModel(model)) {
            throw new IllegalStateException("A model was swiped that is not a valid target: " + model.getClass());
        }
        onSwipeCompleted(model, view, adapterPosition, i);
    }

    @Override // com.airbnb.epoxy.EpoxyTouchHelperCallback
    protected void onSelectedChanged(EpoxyViewHolder epoxyViewHolder, int i) {
        super.onSelectedChanged(epoxyViewHolder, i);
        if (epoxyViewHolder != null) {
            EpoxyModel<?> model = epoxyViewHolder.getModel();
            if (!isTouchableModel(model)) {
                throw new IllegalStateException("A model was selected that is not a valid target: " + model.getClass());
            }
            markRecyclerViewHasSelection((RecyclerView) epoxyViewHolder.itemView.getParent());
            if (i == 1) {
                this.holderBeingSwiped = epoxyViewHolder;
                onSwipeStarted(model, epoxyViewHolder.itemView, epoxyViewHolder.getAdapterPosition());
                return;
            } else {
                if (i == 2) {
                    this.holderBeingDragged = epoxyViewHolder;
                    onDragStarted(model, epoxyViewHolder.itemView, epoxyViewHolder.getAdapterPosition());
                    return;
                }
                return;
            }
        }
        EpoxyViewHolder epoxyViewHolder2 = this.holderBeingDragged;
        if (epoxyViewHolder2 != null) {
            onDragReleased(epoxyViewHolder2.getModel(), this.holderBeingDragged.itemView);
            this.holderBeingDragged = null;
            return;
        }
        EpoxyViewHolder epoxyViewHolder3 = this.holderBeingSwiped;
        if (epoxyViewHolder3 != null) {
            onSwipeReleased(epoxyViewHolder3.getModel(), this.holderBeingSwiped.itemView);
            this.holderBeingSwiped = null;
        }
    }

    private void markRecyclerViewHasSelection(RecyclerView recyclerView) {
        recyclerView.setTag(R.id.epoxy_touch_helper_selection_status, Boolean.TRUE);
    }

    private boolean recyclerViewHasSelection(RecyclerView recyclerView) {
        return recyclerView.getTag(R.id.epoxy_touch_helper_selection_status) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRecyclerViewSelectionMarker(RecyclerView recyclerView) {
        recyclerView.setTag(R.id.epoxy_touch_helper_selection_status, null);
    }

    @Override // com.airbnb.epoxy.EpoxyTouchHelperCallback
    protected void clearView(final RecyclerView recyclerView, EpoxyViewHolder epoxyViewHolder) {
        super.clearView(recyclerView, epoxyViewHolder);
        clearView(epoxyViewHolder.getModel(), epoxyViewHolder.itemView);
        recyclerView.postDelayed(new Runnable() { // from class: com.airbnb.epoxy.EpoxyModelTouchCallback.1
            @Override // java.lang.Runnable
            public void run() {
                EpoxyModelTouchCallback.this.clearRecyclerViewSelectionMarker(recyclerView);
            }
        }, 300L);
    }

    @Override // com.airbnb.epoxy.EpoxyTouchHelperCallback
    protected void onChildDraw(Canvas canvas, RecyclerView recyclerView, EpoxyViewHolder epoxyViewHolder, float f, float f2, int i, boolean z) {
        float height;
        super.onChildDraw(canvas, recyclerView, epoxyViewHolder, f, f2, i, z);
        try {
            EpoxyModel<?> model = epoxyViewHolder.getModel();
            if (!isTouchableModel(model)) {
                throw new IllegalStateException("A model was selected that is not a valid target: " + model.getClass());
            }
            View view = epoxyViewHolder.itemView;
            if (Math.abs(f) > Math.abs(f2)) {
                height = f / view.getWidth();
            } else {
                height = f2 / view.getHeight();
            }
            onSwipeProgressChanged(model, view, Math.max(-1.0f, Math.min(1.0f, height)), canvas);
        } catch (IllegalStateException unused) {
        }
    }
}
