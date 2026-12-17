package com.airbnb.epoxy;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class EpoxyTouchHelper {

    public static abstract class DragCallbacks<T extends EpoxyModel> implements EpoxyDragCallback<T> {
        @Override // com.airbnb.epoxy.BaseEpoxyTouchCallback
        public void clearView(T t, View view) {
        }

        @Override // com.airbnb.epoxy.BaseEpoxyTouchCallback
        public final int getMovementFlagsForModel(T t, int i) {
            return 0;
        }

        public boolean isDragEnabledForModel(T t) {
            return true;
        }

        @Override // com.airbnb.epoxy.EpoxyDragCallback
        public void onDragReleased(T t, View view) {
        }

        @Override // com.airbnb.epoxy.EpoxyDragCallback
        public void onDragStarted(T t, View view, int i) {
        }

        @Override // com.airbnb.epoxy.EpoxyDragCallback
        public abstract void onModelMoved(int i, int i2, T t, View view);
    }

    public static abstract class SwipeCallbacks<T extends EpoxyModel> implements EpoxySwipeCallback<T> {
        @Override // com.airbnb.epoxy.BaseEpoxyTouchCallback
        public void clearView(T t, View view) {
        }

        @Override // com.airbnb.epoxy.BaseEpoxyTouchCallback
        public final int getMovementFlagsForModel(T t, int i) {
            return 0;
        }

        public boolean isSwipeEnabledForModel(T t) {
            return true;
        }

        @Override // com.airbnb.epoxy.EpoxySwipeCallback
        public abstract void onSwipeCompleted(T t, View view, int i, int i2);

        @Override // com.airbnb.epoxy.EpoxySwipeCallback
        public void onSwipeProgressChanged(T t, View view, float f, Canvas canvas) {
        }

        @Override // com.airbnb.epoxy.EpoxySwipeCallback
        public void onSwipeReleased(T t, View view) {
        }

        @Override // com.airbnb.epoxy.EpoxySwipeCallback
        public void onSwipeStarted(T t, View view, int i) {
        }
    }

    public static DragBuilder initDragging(EpoxyController epoxyController) {
        return new DragBuilder(epoxyController);
    }

    public static class DragBuilder {
        private final EpoxyController controller;

        private DragBuilder(EpoxyController epoxyController) {
            this.controller = epoxyController;
        }

        public DragBuilder2 withRecyclerView(RecyclerView recyclerView) {
            return new DragBuilder2(this.controller, recyclerView);
        }
    }

    public static class DragBuilder2 {
        private final EpoxyController controller;
        private final RecyclerView recyclerView;

        private DragBuilder2(EpoxyController epoxyController, RecyclerView recyclerView) {
            this.controller = epoxyController;
            this.recyclerView = recyclerView;
        }

        public DragBuilder3 forVerticalList() {
            return withDirections(3);
        }

        public DragBuilder3 forHorizontalList() {
            return withDirections(12);
        }

        public DragBuilder3 forGrid() {
            return withDirections(15);
        }

        public DragBuilder3 withDirections(int i) {
            return new DragBuilder3(this.controller, this.recyclerView, ItemTouchHelper.Callback.makeMovementFlags(i, 0));
        }
    }

    public static class DragBuilder3 {
        private final EpoxyController controller;
        private final int movementFlags;
        private final RecyclerView recyclerView;

        private DragBuilder3(EpoxyController epoxyController, RecyclerView recyclerView, int i) {
            this.controller = epoxyController;
            this.recyclerView = recyclerView;
            this.movementFlags = i;
        }

        public <U extends EpoxyModel> DragBuilder4<U> withTarget(Class<U> cls) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(cls);
            return new DragBuilder4<>(this.controller, this.recyclerView, this.movementFlags, cls, arrayList);
        }

        public DragBuilder4<EpoxyModel> withTargets(Class<? extends EpoxyModel>... clsArr) {
            return new DragBuilder4<>(this.controller, this.recyclerView, this.movementFlags, EpoxyModel.class, Arrays.asList(clsArr));
        }

        public DragBuilder4<EpoxyModel> forAllModels() {
            return withTarget(EpoxyModel.class);
        }
    }

    public static class DragBuilder4<U extends EpoxyModel> {
        private final EpoxyController controller;
        private final int movementFlags;
        private final RecyclerView recyclerView;
        private final Class<U> targetModelClass;
        private final List<Class<? extends EpoxyModel>> targetModelClasses;

        private DragBuilder4(EpoxyController epoxyController, RecyclerView recyclerView, int i, Class<U> cls, List<Class<? extends EpoxyModel>> list) {
            this.controller = epoxyController;
            this.recyclerView = recyclerView;
            this.movementFlags = i;
            this.targetModelClass = cls;
            this.targetModelClasses = list;
        }

        public ItemTouchHelper andCallbacks(final DragCallbacks<U> dragCallbacks) {
            ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new EpoxyModelTouchCallback<U>(this.controller, this.targetModelClass) { // from class: com.airbnb.epoxy.EpoxyTouchHelper.DragBuilder4.1
                @Override // com.airbnb.epoxy.BaseEpoxyTouchCallback
                public int getMovementFlagsForModel(U u, int i) {
                    return DragBuilder4.this.movementFlags;
                }

                @Override // com.airbnb.epoxy.EpoxyModelTouchCallback
                protected boolean isTouchableModel(EpoxyModel<?> epoxyModel) {
                    boolean zContains;
                    if (DragBuilder4.this.targetModelClasses.size() != 1) {
                        zContains = DragBuilder4.this.targetModelClasses.contains(epoxyModel.getClass());
                    } else {
                        zContains = super.isTouchableModel(epoxyModel);
                    }
                    return zContains && dragCallbacks.isDragEnabledForModel(epoxyModel);
                }

                @Override // com.airbnb.epoxy.EpoxyModelTouchCallback, com.airbnb.epoxy.EpoxyDragCallback
                public void onDragStarted(U u, View view, int i) {
                    dragCallbacks.onDragStarted(u, view, i);
                }

                @Override // com.airbnb.epoxy.EpoxyModelTouchCallback, com.airbnb.epoxy.EpoxyDragCallback
                public void onDragReleased(U u, View view) {
                    dragCallbacks.onDragReleased(u, view);
                }

                @Override // com.airbnb.epoxy.EpoxyModelTouchCallback, com.airbnb.epoxy.EpoxyDragCallback
                public void onModelMoved(int i, int i2, U u, View view) {
                    dragCallbacks.onModelMoved(i, i2, u, view);
                }

                @Override // com.airbnb.epoxy.EpoxyModelTouchCallback, com.airbnb.epoxy.BaseEpoxyTouchCallback
                public void clearView(U u, View view) {
                    dragCallbacks.clearView(u, view);
                }
            });
            itemTouchHelper.attachToRecyclerView(this.recyclerView);
            return itemTouchHelper;
        }
    }

    public static SwipeBuilder initSwiping(RecyclerView recyclerView) {
        return new SwipeBuilder(recyclerView);
    }

    public static class SwipeBuilder {
        private final RecyclerView recyclerView;

        private SwipeBuilder(RecyclerView recyclerView) {
            this.recyclerView = recyclerView;
        }

        public SwipeBuilder2 right() {
            return withDirections(8);
        }

        public SwipeBuilder2 left() {
            return withDirections(4);
        }

        public SwipeBuilder2 leftAndRight() {
            return withDirections(12);
        }

        public SwipeBuilder2 withDirections(int i) {
            return new SwipeBuilder2(this.recyclerView, ItemTouchHelper.Callback.makeMovementFlags(0, i));
        }
    }

    public static class SwipeBuilder2 {
        private final int movementFlags;
        private final RecyclerView recyclerView;

        private SwipeBuilder2(RecyclerView recyclerView, int i) {
            this.recyclerView = recyclerView;
            this.movementFlags = i;
        }

        public <U extends EpoxyModel> SwipeBuilder3<U> withTarget(Class<U> cls) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(cls);
            return new SwipeBuilder3<>(this.recyclerView, this.movementFlags, cls, arrayList);
        }

        public SwipeBuilder3<EpoxyModel> withTargets(Class<? extends EpoxyModel>... clsArr) {
            return new SwipeBuilder3<>(this.recyclerView, this.movementFlags, EpoxyModel.class, Arrays.asList(clsArr));
        }

        public SwipeBuilder3<EpoxyModel> forAllModels() {
            return withTarget(EpoxyModel.class);
        }
    }

    public static class SwipeBuilder3<U extends EpoxyModel> {
        private final int movementFlags;
        private final RecyclerView recyclerView;
        private final Class<U> targetModelClass;
        private final List<Class<? extends EpoxyModel>> targetModelClasses;

        private SwipeBuilder3(RecyclerView recyclerView, int i, Class<U> cls, List<Class<? extends EpoxyModel>> list) {
            this.recyclerView = recyclerView;
            this.movementFlags = i;
            this.targetModelClass = cls;
            this.targetModelClasses = list;
        }

        public ItemTouchHelper andCallbacks(final SwipeCallbacks<U> swipeCallbacks) {
            ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new EpoxyModelTouchCallback<U>(null, this.targetModelClass) { // from class: com.airbnb.epoxy.EpoxyTouchHelper.SwipeBuilder3.1
                @Override // com.airbnb.epoxy.BaseEpoxyTouchCallback
                public int getMovementFlagsForModel(U u, int i) {
                    return SwipeBuilder3.this.movementFlags;
                }

                @Override // com.airbnb.epoxy.EpoxyModelTouchCallback
                protected boolean isTouchableModel(EpoxyModel<?> epoxyModel) {
                    boolean zContains;
                    if (SwipeBuilder3.this.targetModelClasses.size() != 1) {
                        zContains = SwipeBuilder3.this.targetModelClasses.contains(epoxyModel.getClass());
                    } else {
                        zContains = super.isTouchableModel(epoxyModel);
                    }
                    return zContains && swipeCallbacks.isSwipeEnabledForModel(epoxyModel);
                }

                @Override // com.airbnb.epoxy.EpoxyModelTouchCallback, com.airbnb.epoxy.EpoxySwipeCallback
                public void onSwipeStarted(U u, View view, int i) {
                    swipeCallbacks.onSwipeStarted(u, view, i);
                }

                @Override // com.airbnb.epoxy.EpoxyModelTouchCallback, com.airbnb.epoxy.EpoxySwipeCallback
                public void onSwipeProgressChanged(U u, View view, float f, Canvas canvas) {
                    swipeCallbacks.onSwipeProgressChanged(u, view, f, canvas);
                }

                @Override // com.airbnb.epoxy.EpoxyModelTouchCallback, com.airbnb.epoxy.EpoxySwipeCallback
                public void onSwipeCompleted(U u, View view, int i, int i2) {
                    swipeCallbacks.onSwipeCompleted(u, view, i, i2);
                }

                @Override // com.airbnb.epoxy.EpoxyModelTouchCallback, com.airbnb.epoxy.EpoxySwipeCallback
                public void onSwipeReleased(U u, View view) {
                    swipeCallbacks.onSwipeReleased(u, view);
                }

                @Override // com.airbnb.epoxy.EpoxyModelTouchCallback, com.airbnb.epoxy.BaseEpoxyTouchCallback
                public void clearView(U u, View view) {
                    swipeCallbacks.clearView(u, view);
                }
            });
            itemTouchHelper.attachToRecyclerView(this.recyclerView);
            return itemTouchHelper;
        }
    }
}
