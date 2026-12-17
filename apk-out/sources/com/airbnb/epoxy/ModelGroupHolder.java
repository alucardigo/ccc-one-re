package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.viewmodeladapter.R;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelGroupHolder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 32\u00020\u0001:\u00013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u001b\u001a\u00020\u001c2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001e2\f\u0010\u001f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001eH\u0002J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0006J\u0010\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020%H\u0014J\u001e\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0002J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010'\u001a\u00020\bH\u0002J\u0010\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0002J\u001c\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\b2\n\u0010-\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0002J\u0010\u0010.\u001a\u00020!2\u0006\u0010/\u001a\u000200H\u0002J\u0006\u00101\u001a\u00020!J\b\u00102\u001a\u00020\u001cH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u00064"}, d2 = {"Lcom/airbnb/epoxy/ModelGroupHolder;", "Lcom/airbnb/epoxy/EpoxyHolder;", "modelGroupParent", "Landroid/view/ViewParent;", "(Landroid/view/ViewParent;)V", "boundGroup", "Lcom/airbnb/epoxy/EpoxyModelGroup;", "childContainer", "Landroid/view/ViewGroup;", "<set-?>", "rootView", "getRootView", "()Landroid/view/ViewGroup;", "stubs", "", "Lcom/airbnb/epoxy/ViewStubData;", "viewHolders", "Ljava/util/ArrayList;", "Lcom/airbnb/epoxy/EpoxyViewHolder;", "getViewHolders", "()Ljava/util/ArrayList;", "viewPool", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "getViewPool$annotations", "()V", "getViewPool", "()Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "areSameViewType", "", "model1", "Lcom/airbnb/epoxy/EpoxyModel;", "model2", "bindGroupIfNeeded", "", "group", "bindView", "itemView", "Landroid/view/View;", "collectViewStubs", "viewGroup", "createViewStubData", "findChildContainer", "outermostRoot", "getViewHolder", "parent", "model", "removeAndRecycleView", "modelPosition", "", "unbindGroup", "usingStubs", "Companion", "epoxy-adapter_release"}, k = 1, mv = {1, 4, 2})
public final class ModelGroupHolder extends EpoxyHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final HelperAdapter HELPER_ADAPTER = new HelperAdapter();
    private EpoxyModelGroup boundGroup;
    private ViewGroup childContainer;
    private final ViewParent modelGroupParent;
    private ViewGroup rootView;
    private List<ViewStubData> stubs;
    private final ArrayList<EpoxyViewHolder> viewHolders;
    private final RecyclerView.RecycledViewPool viewPool;

    public static /* synthetic */ void getViewPool$annotations() {
    }

    public ModelGroupHolder(ViewParent modelGroupParent) {
        Intrinsics.checkNotNullParameter(modelGroupParent, "modelGroupParent");
        this.modelGroupParent = modelGroupParent;
        this.viewHolders = new ArrayList<>(4);
        this.viewPool = INSTANCE.findViewPool(modelGroupParent);
    }

    public final ArrayList<EpoxyViewHolder> getViewHolders() {
        return this.viewHolders;
    }

    public final RecyclerView.RecycledViewPool getViewPool() {
        return this.viewPool;
    }

    public final ViewGroup getRootView() {
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        return viewGroup;
    }

    private final boolean usingStubs() {
        List<ViewStubData> list = this.stubs;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stubs");
        }
        return !list.isEmpty();
    }

    @Override // com.airbnb.epoxy.EpoxyHolder
    protected void bindView(View itemView) {
        List<ViewStubData> listEmptyList;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (!(itemView instanceof ViewGroup)) {
            throw new IllegalStateException("The layout provided to EpoxyModelGroup must be a ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) itemView;
        this.rootView = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        }
        ViewGroup viewGroupFindChildContainer = findChildContainer(viewGroup);
        this.childContainer = viewGroupFindChildContainer;
        if (viewGroupFindChildContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childContainer");
        }
        if (viewGroupFindChildContainer.getChildCount() != 0) {
            ViewGroup viewGroup2 = this.childContainer;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childContainer");
            }
            listEmptyList = createViewStubData(viewGroup2);
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.stubs = listEmptyList;
    }

    private final ViewGroup findChildContainer(ViewGroup outermostRoot) {
        View viewFindViewById = outermostRoot.findViewById(R.id.epoxy_model_group_child_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            viewFindViewById = null;
        }
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        return viewGroup != null ? viewGroup : outermostRoot;
    }

    private final List<ViewStubData> createViewStubData(ViewGroup viewGroup) {
        ArrayList<ViewStubData> arrayList = new ArrayList<>(4);
        collectViewStubs(viewGroup, arrayList);
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new IllegalStateException("No view stubs found. If viewgroup is not empty it must contain ViewStubs.");
    }

    private final void collectViewStubs(ViewGroup viewGroup, ArrayList<ViewStubData> stubs) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                collectViewStubs((ViewGroup) childAt, stubs);
            } else if (childAt instanceof ViewStub) {
                stubs.add(new ViewStubData(viewGroup, (ViewStub) childAt, i));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dd  */
    public final void bindGroupIfNeeded(EpoxyModelGroup group) {
        ViewGroup viewGroup;
        EpoxyViewHolder viewHolder;
        ViewGroup viewGroup2;
        List<EpoxyModel<?>> list;
        int size;
        int size2;
        Intrinsics.checkNotNullParameter(group, "group");
        EpoxyModelGroup epoxyModelGroup = this.boundGroup;
        if (epoxyModelGroup == group) {
            return;
        }
        if (epoxyModelGroup != null && epoxyModelGroup.models.size() > group.models.size() && (size = epoxyModelGroup.models.size() - 1) >= (size2 = group.models.size())) {
            while (true) {
                removeAndRecycleView(size);
                if (size == size2) {
                    break;
                } else {
                    size--;
                }
            }
        }
        this.boundGroup = group;
        List<EpoxyModel<?>> list2 = group.models;
        int size3 = list2.size();
        if (usingStubs()) {
            List<ViewStubData> list3 = this.stubs;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stubs");
            }
            if (list3.size() < size3) {
                StringBuilder sb = new StringBuilder("Insufficient view stubs for EpoxyModelGroup. ");
                sb.append(size3);
                sb.append(" models were provided but only ");
                List<ViewStubData> list4 = this.stubs;
                if (list4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stubs");
                }
                sb.append(list4.size());
                sb.append(" view stubs exist.");
                throw new IllegalStateException(sb.toString());
            }
        }
        this.viewHolders.ensureCapacity(size3);
        for (int i = 0; i < size3; i++) {
            EpoxyModel<?> model = list2.get(i);
            EpoxyModel<?> epoxyModel = (epoxyModelGroup == null || (list = epoxyModelGroup.models) == null) ? null : (EpoxyModel) CollectionsKt.getOrNull(list, i);
            List<ViewStubData> list5 = this.stubs;
            if (list5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stubs");
            }
            ViewStubData viewStubData = (ViewStubData) CollectionsKt.getOrNull(list5, i);
            if ((viewStubData == null || (viewGroup = viewStubData.getViewGroup()) == null) && (viewGroup = this.childContainer) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childContainer");
            }
            if (epoxyModel != null) {
                if (!areSameViewType(epoxyModel, model)) {
                    removeAndRecycleView(i);
                    Intrinsics.checkNotNullExpressionValue(model, "model");
                    viewHolder = getViewHolder(viewGroup, model);
                    if (viewStubData == null) {
                        viewGroup2 = this.childContainer;
                        if (viewGroup2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("childContainer");
                        }
                        viewGroup2.addView(viewHolder.itemView, i);
                    } else {
                        View view = viewHolder.itemView;
                        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
                        viewStubData.setView(view, group.useViewStubLayoutParams(model, i));
                    }
                    this.viewHolders.add(i, viewHolder);
                }
            } else {
                Intrinsics.checkNotNullExpressionValue(model, "model");
                viewHolder = getViewHolder(viewGroup, model);
                if (viewStubData == null) {
                    viewGroup2 = this.childContainer;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("childContainer");
                    }
                    viewGroup2.addView(viewHolder.itemView, i);
                } else {
                    View view2 = viewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(view2, "holder.itemView");
                    viewStubData.setView(view2, group.useViewStubLayoutParams(model, i));
                }
                this.viewHolders.add(i, viewHolder);
            }
        }
    }

    private final boolean areSameViewType(EpoxyModel<?> model1, EpoxyModel<?> model2) {
        return ViewTypeManager.getViewType(model1) == ViewTypeManager.getViewType(model2);
    }

    private final EpoxyViewHolder getViewHolder(ViewGroup parent, EpoxyModel<?> model) {
        int viewType = ViewTypeManager.getViewType(model);
        RecyclerView.ViewHolder recycledView = this.viewPool.getRecycledView(viewType);
        if (!(recycledView instanceof EpoxyViewHolder)) {
            recycledView = null;
        }
        EpoxyViewHolder epoxyViewHolder = (EpoxyViewHolder) recycledView;
        return epoxyViewHolder != null ? epoxyViewHolder : HELPER_ADAPTER.createViewHolder(this.modelGroupParent, model, parent, viewType);
    }

    public final void unbindGroup() {
        if (this.boundGroup == null) {
            throw new IllegalStateException("Group is not bound");
        }
        int size = this.viewHolders.size();
        for (int i = 0; i < size; i++) {
            removeAndRecycleView(this.viewHolders.size() - 1);
        }
        this.boundGroup = null;
    }

    private final void removeAndRecycleView(int modelPosition) {
        if (usingStubs()) {
            List<ViewStubData> list = this.stubs;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stubs");
            }
            list.get(modelPosition).resetStub();
        } else {
            ViewGroup viewGroup = this.childContainer;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childContainer");
            }
            viewGroup.removeViewAt(modelPosition);
        }
        EpoxyViewHolder epoxyViewHolderRemove = this.viewHolders.remove(modelPosition);
        Intrinsics.checkNotNullExpressionValue(epoxyViewHolderRemove, "viewHolders.removeAt(modelPosition)");
        EpoxyViewHolder epoxyViewHolder = epoxyViewHolderRemove;
        epoxyViewHolder.unbind();
        this.viewPool.putRecycledView(epoxyViewHolder);
    }

    /* JADX INFO: compiled from: ModelGroupHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/airbnb/epoxy/ModelGroupHolder$Companion;", "", "()V", "HELPER_ADAPTER", "Lcom/airbnb/epoxy/HelperAdapter;", "findViewPool", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", Promotion.ACTION_VIEW, "Landroid/view/ViewParent;", "epoxy-adapter_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final RecyclerView.RecycledViewPool findViewPool(ViewParent view) {
            LocalGroupRecycledViewPool recycledViewPool = null;
            while (recycledViewPool == null) {
                if (view instanceof RecyclerView) {
                    recycledViewPool = ((RecyclerView) view).getRecycledViewPool();
                } else {
                    ViewParent parent = view.getParent();
                    recycledViewPool = parent instanceof ViewParent ? findViewPool(parent) : new LocalGroupRecycledViewPool();
                }
            }
            return recycledViewPool;
        }
    }
}
