package com.cccis.cccone.views.workFile.photoViewer.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.ListAdapter;
import com.cccis.cccone.app.ui.ViewTemplateSelector;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfileFuelPhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfileLicensePlatePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.odometer.OdometerViewState;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.views.WorkfilePhotoDetailViewHolder;
import com.cccis.cccone.views.workFile.photoDetail.views.WorkfilePhotoDetailViewHolderFactory;
import com.cccis.cccone.views.workFile.photoViewer.controller.IWorkfilePhotoViewerHost;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoViewerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00040\u0001By\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00060\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J*\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J*\u0010 \u001a\u00020!2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00042\u0006\u0010#\u001a\u00020\u001fH\u0016J\u000e\u0010$\u001a\u00020%2\u0006\u0010#\u001a\u00020\u001fJ\u0018\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010#\u001a\u00020\u001fH\u0002J\u0010\u0010'\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001fH\u0016R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/adapter/WorkfilePhotoViewerAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "Lcom/cccis/cccone/views/workFile/photoDetail/views/WorkfilePhotoDetailViewHolder;", FirebaseAnalytics.Param.ITEMS, "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "photoViewerState", "Landroidx/lifecycle/LiveData;", "dataTemplateSelector", "Lcom/cccis/cccone/app/ui/ViewTemplateSelector;", "context", "Landroid/content/Context;", "config", "Landroidx/recyclerview/widget/AsyncDifferConfig;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "resolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "photoViewerHost", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/IWorkfilePhotoViewerHost;", "<init>", "(Ljava/util/List;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/LiveData;Lcom/cccis/cccone/app/ui/ViewTemplateSelector;Landroid/content/Context;Landroidx/recyclerview/widget/AsyncDifferConfig;Lcom/cccis/framework/core/android/imaging/ImageLoader;Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;Lcom/cccis/cccone/views/workFile/photoViewer/controller/IWorkfilePhotoViewerHost;)V", "viewHolderFactory", "Lcom/cccis/cccone/views/workFile/photoDetail/views/WorkfilePhotoDetailViewHolderFactory;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "photoPositionIsValid", "", "viewModelForPosition", "getItemViewType", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoViewerAdapter extends ListAdapter<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>, WorkfilePhotoDetailViewHolder<WorkfilePhotoDetailViewState, WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>>> {
    public static final int $stable = 8;
    private List<? extends WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> items;
    private final WorkfilePhotoDetailViewHolderFactory viewHolderFactory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfilePhotoViewerAdapter(List<? extends WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> items, LifecycleOwner lifecycleOwner, LiveData<List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>>> photoViewerState, ViewTemplateSelector dataTemplateSelector, Context context, AsyncDifferConfig<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> config, ImageLoader imageLoader, AttachmentResourceResolver resolver, IWorkfilePhotoViewerHost photoViewerHost) {
        super(config);
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(photoViewerState, "photoViewerState");
        Intrinsics.checkNotNullParameter(dataTemplateSelector, "dataTemplateSelector");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(photoViewerHost, "photoViewerHost");
        this.items = items;
        this.viewHolderFactory = new WorkfilePhotoDetailViewHolderFactory(context, dataTemplateSelector, imageLoader, resolver, photoViewerHost);
        photoViewerState.observe(lifecycleOwner, new WorkfilePhotoViewerAdapter$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.photoViewer.adapter.WorkfilePhotoViewerAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfilePhotoViewerAdapter._init_$lambda$0(this.f$0, (List) obj);
            }
        }));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public WorkfilePhotoDetailViewHolder<WorkfilePhotoDetailViewState, WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WorkfilePhotoDetailViewHolder<WorkfilePhotoDetailViewState, WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> workfilePhotoDetailViewHolderCreateInstanceForViewType = this.viewHolderFactory.createInstanceForViewType(viewType, parent);
        workfilePhotoDetailViewHolderCreateInstanceForViewType.setupBinding();
        return workfilePhotoDetailViewHolderCreateInstanceForViewType;
    }

    static final Unit _init_$lambda$0(WorkfilePhotoViewerAdapter workfilePhotoViewerAdapter, List list) {
        if (list != null) {
            workfilePhotoViewerAdapter.items = list;
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(WorkfilePhotoDetailViewHolder<WorkfilePhotoDetailViewState, WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModelViewModelForPosition = viewModelForPosition(position);
        if (workfilePhotoDetailViewModelViewModelForPosition != null) {
            holder.bindViewModel(workfilePhotoDetailViewModelViewModelForPosition);
        }
    }

    public final boolean photoPositionIsValid(int position) {
        return position >= 0 && position <= this.items.size() - 1;
    }

    private final WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> viewModelForPosition(int position) {
        if (photoPositionIsValid(position)) {
            return this.items.get(position);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        LiveData<T> state;
        WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModelViewModelForPosition = viewModelForPosition(position);
        WorkfilePhotoDetailViewState workfilePhotoDetailViewState = (workfilePhotoDetailViewModelViewModelForPosition == null || (state = workfilePhotoDetailViewModelViewModelForPosition.getState()) == 0) ? null : (WorkfilePhotoDetailViewState) state.getValue();
        if (workfilePhotoDetailViewState == null) {
            return -1;
        }
        if (workfilePhotoDetailViewState instanceof OdometerViewState) {
            return 1;
        }
        if (workfilePhotoDetailViewState instanceof WorkfileFuelPhotoDetailViewState) {
            return 2;
        }
        if (workfilePhotoDetailViewState instanceof WorkfileLicensePlatePhotoDetailViewState) {
            return 3;
        }
        return workfilePhotoDetailViewState instanceof WorkfileLabelPhotoDetailViewState ? 4 : 0;
    }
}
