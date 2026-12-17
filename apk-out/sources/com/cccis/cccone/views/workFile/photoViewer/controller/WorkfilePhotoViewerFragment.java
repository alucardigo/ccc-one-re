package com.cccis.cccone.views.workFile.photoViewer.controller;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import com.cccis.cccone.databinding.WorkfilePhotoViewerLayoutBinding;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoViewer.OnSnapPositionChangeListener;
import com.cccis.cccone.views.workFile.photoViewer.SnapOnScrollListener;
import com.cccis.cccone.views.workFile.photoViewer.adapter.WorkfilePhotoDetailTemplateSelector;
import com.cccis.cccone.views.workFile.photoViewer.adapter.WorkfilePhotoViewerAdapter;
import com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.SelectPhoto;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.android.tools.KeyboardUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.ui.HorizontalOnlyRecyclerView;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoViewerFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016J$\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0012\u00108\u001a\u00020%2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00109\u001a\u00020%H\u0002J\b\u0010:\u001a\u00020%H\u0002J\n\u0010;\u001a\u0004\u0018\u00010<H\u0002J\u0010\u0010=\u001a\u00020%2\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010@\u001a\u00020A2\u0006\u0010>\u001a\u00020?H\u0002J\u0010\u0010B\u001a\u00020%2\u0006\u0010>\u001a\u00020?H\u0002J\u0010\u0010C\u001a\u00020%2\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010D\u001a\u00020%H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u00100\u001a\u0004\u0018\u0001018F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0013\u00104\u001a\u0004\u0018\u0001058F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006E"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/controller/WorkfilePhotoViewerFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/cccis/cccone/views/workFile/photoViewer/OnSnapPositionChangeListener;", "<init>", "()V", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "getImageLoader", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "setImageLoader", "(Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "attachmentResourceResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "getAttachmentResourceResolver", "()Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "setAttachmentResourceResolver", "(Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;)V", "viewModel", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;)V", "presenter", "Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfilePhotoViewerPresenter;", "getPresenter", "()Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfilePhotoViewerPresenter;", "setPresenter", "(Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfilePhotoViewerPresenter;)V", "_viewBinding", "Lcom/cccis/cccone/databinding/WorkfilePhotoViewerLayoutBinding;", "viewBinding", "getViewBinding", "()Lcom/cccis/cccone/databinding/WorkfilePhotoViewerLayoutBinding;", "photoViewerHost", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/IWorkfilePhotoViewerHost;", "onAttach", "", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "recyclerView", "Lcom/cccis/framework/ui/HorizontalOnlyRecyclerView;", "getRecyclerView", "()Lcom/cccis/framework/ui/HorizontalOnlyRecyclerView;", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "getToolbar", "()Landroidx/appcompat/widget/Toolbar;", "onActivityCreated", "configureObservers", "renderUI", "getAdapter", "Lcom/cccis/cccone/views/workFile/photoViewer/adapter/WorkfilePhotoViewerAdapter;", "onSnapPositionChange", "position", "", "photoPositionIsValid", "", "smoothScrollToPhotoAt", "scrollToPhotoAt", "onDestroyView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoViewerFragment extends Fragment implements OnSnapPositionChangeListener {
    public static final int $stable = 8;
    private WorkfilePhotoViewerLayoutBinding _viewBinding;

    @Inject
    public AttachmentResourceResolver attachmentResourceResolver;

    @Inject
    public ImageLoader imageLoader;
    private IWorkfilePhotoViewerHost photoViewerHost;
    public IWorkfilePhotoViewerPresenter presenter;
    public WorkfilePhotoViewerViewModel viewModel;

    public final ImageLoader getImageLoader() {
        ImageLoader imageLoader = this.imageLoader;
        if (imageLoader != null) {
            return imageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    public final void setImageLoader(ImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(imageLoader, "<set-?>");
        this.imageLoader = imageLoader;
    }

    public final AttachmentResourceResolver getAttachmentResourceResolver() {
        AttachmentResourceResolver attachmentResourceResolver = this.attachmentResourceResolver;
        if (attachmentResourceResolver != null) {
            return attachmentResourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attachmentResourceResolver");
        return null;
    }

    public final void setAttachmentResourceResolver(AttachmentResourceResolver attachmentResourceResolver) {
        Intrinsics.checkNotNullParameter(attachmentResourceResolver, "<set-?>");
        this.attachmentResourceResolver = attachmentResourceResolver;
    }

    public final WorkfilePhotoViewerViewModel getViewModel() {
        WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel = this.viewModel;
        if (workfilePhotoViewerViewModel != null) {
            return workfilePhotoViewerViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel) {
        Intrinsics.checkNotNullParameter(workfilePhotoViewerViewModel, "<set-?>");
        this.viewModel = workfilePhotoViewerViewModel;
    }

    public final IWorkfilePhotoViewerPresenter getPresenter() {
        IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter = this.presenter;
        if (iWorkfilePhotoViewerPresenter != null) {
            return iWorkfilePhotoViewerPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    public final void setPresenter(IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter) {
        Intrinsics.checkNotNullParameter(iWorkfilePhotoViewerPresenter, "<set-?>");
        this.presenter = iWorkfilePhotoViewerPresenter;
    }

    /* JADX INFO: renamed from: getViewBinding, reason: from getter */
    private final WorkfilePhotoViewerLayoutBinding get_viewBinding() {
        return this._viewBinding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof IInjector) {
            IInjector iInjector = (IInjector) context;
            iInjector.inject(this, iInjector.getDaggerComponent());
        }
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerActivity");
        setViewModel(((WorkfilePhotoViewerActivity) activity).getViewModel());
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerActivity");
        setPresenter(((WorkfilePhotoViewerActivity) activity2).getPresenter());
        WorkfilePhotoViewerLayoutBinding workfilePhotoViewerLayoutBindingInflate = WorkfilePhotoViewerLayoutBinding.inflate(inflater, container, false);
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        workfilePhotoViewerLayoutBindingInflate.setLifecycleOwner((LifecycleOwner) context);
        workfilePhotoViewerLayoutBindingInflate.setViewModel(getViewModel());
        workfilePhotoViewerLayoutBindingInflate.setPresenter(getPresenter());
        this._viewBinding = workfilePhotoViewerLayoutBindingInflate;
        List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> value = getViewModel().getAttachmentsLiveData().getValue();
        if (value == null) {
            value = CollectionsKt.emptyList();
        }
        List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> list = value;
        AsyncDifferConfig asyncDifferConfigBuild = new AsyncDifferConfig.Builder(new PhotoDetailDiffCallback()).build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        KeyEventDispatcher.Component componentRequireActivity = requireActivity();
        Intrinsics.checkNotNull(componentRequireActivity, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.photoViewer.controller.IWorkfilePhotoViewerHost");
        IWorkfilePhotoViewerHost iWorkfilePhotoViewerHost = (IWorkfilePhotoViewerHost) componentRequireActivity;
        MutableLiveData<List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>>> attachmentsLiveData = getViewModel().getAttachmentsLiveData();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        WorkfilePhotoDetailTemplateSelector workfilePhotoDetailTemplateSelector = new WorkfilePhotoDetailTemplateSelector(contextRequireContext);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        WorkfilePhotoViewerAdapter workfilePhotoViewerAdapter = new WorkfilePhotoViewerAdapter(list, this, attachmentsLiveData, workfilePhotoDetailTemplateSelector, contextRequireContext2, asyncDifferConfigBuild, getImageLoader(), getAttachmentResourceResolver(), iWorkfilePhotoViewerHost);
        HorizontalOnlyRecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            recyclerView.setAdapter(workfilePhotoViewerAdapter);
            PagerSnapHelper pagerSnapHelper = new PagerSnapHelper();
            pagerSnapHelper.attachToRecyclerView(recyclerView);
            recyclerView.addOnScrollListener(new SnapOnScrollListener(pagerSnapHelper, this, SnapOnScrollListener.Behavior.NOTIFY_ON_SCROLL));
        }
        WorkfilePhotoViewerLayoutBinding workfilePhotoViewerLayoutBinding = get_viewBinding();
        Intrinsics.checkNotNull(workfilePhotoViewerLayoutBinding);
        View root = workfilePhotoViewerLayoutBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final HorizontalOnlyRecyclerView getRecyclerView() {
        WorkfilePhotoViewerLayoutBinding workfilePhotoViewerLayoutBinding = get_viewBinding();
        if (workfilePhotoViewerLayoutBinding != null) {
            return workfilePhotoViewerLayoutBinding.recyclerView;
        }
        return null;
    }

    public final Toolbar getToolbar() {
        WorkfilePhotoViewerLayoutBinding workfilePhotoViewerLayoutBinding = get_viewBinding();
        if (workfilePhotoViewerLayoutBinding != null) {
            return workfilePhotoViewerLayoutBinding.toolbar;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.photoViewerHost = (IWorkfilePhotoViewerHost) getActivity();
        configureObservers();
    }

    private final void configureObservers() {
        getViewModel().getAttachmentsLiveData().observe(getViewLifecycleOwner(), new WorkfilePhotoViewerFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfilePhotoViewerFragment.configureObservers$lambda$0(this.f$0, (List) obj);
            }
        }));
        getViewModel().getSelectPhotoCommand().observe(getViewLifecycleOwner(), new WorkfilePhotoViewerFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfilePhotoViewerFragment.configureObservers$lambda$1(this.f$0, (SelectPhoto) obj);
            }
        }));
        getViewModel().getSelectPhotoCommand().setValue(new SelectPhoto(getViewModel().getSelectedIndex(), false));
    }

    static final Unit configureObservers$lambda$0(WorkfilePhotoViewerFragment workfilePhotoViewerFragment, List list) {
        workfilePhotoViewerFragment.renderUI();
        return Unit.INSTANCE;
    }

    static final Unit configureObservers$lambda$1(WorkfilePhotoViewerFragment workfilePhotoViewerFragment, SelectPhoto selectPhoto) {
        if (selectPhoto != null) {
            if (selectPhoto.getShouldAnimateScroll()) {
                workfilePhotoViewerFragment.smoothScrollToPhotoAt(selectPhoto.getPosition());
            } else {
                workfilePhotoViewerFragment.scrollToPhotoAt(selectPhoto.getPosition());
            }
        }
        return Unit.INSTANCE;
    }

    private final void renderUI() {
        HorizontalOnlyRecyclerView recyclerView;
        try {
            List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> value = getViewModel().getAttachmentsLiveData().getValue();
            Tracer.traceDebug("rendering PhotoViewer UI with " + (value != null ? Integer.valueOf(value.size()) : null) + " attachments", new Object[0]);
            ArrayList arrayList = value != null ? new ArrayList(value) : CollectionsKt.emptyList();
            WorkfilePhotoViewerAdapter adapter = getAdapter();
            if (adapter != null) {
                adapter.submitList(arrayList);
            }
            View view = getView();
            if (view != null) {
                view.post(new Runnable() { // from class: com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerFragment$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        WorkfilePhotoViewerFragment.renderUI$lambda$0(this.f$0);
                    }
                });
            }
            if (arrayList.isEmpty()) {
                HorizontalOnlyRecyclerView recyclerView2 = getRecyclerView();
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(null);
                }
                IWorkfilePhotoViewerHost iWorkfilePhotoViewerHost = this.photoViewerHost;
                if (iWorkfilePhotoViewerHost != null) {
                    iWorkfilePhotoViewerHost.dismissViewer();
                    return;
                }
                return;
            }
            WorkfilePhotoViewerViewModel.AttachmentUpdateResult attachmentUpdateResultValidateAttachments = getViewModel().validateAttachments(arrayList);
            boolean selectedIndexChanged = attachmentUpdateResultValidateAttachments.getSelectedIndexChanged();
            int newIndex = attachmentUpdateResultValidateAttachments.getNewIndex();
            if (!selectedIndexChanged || (recyclerView = getRecyclerView()) == null) {
                return;
            }
            recyclerView.scrollToPosition(newIndex);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to render UI on Photo Viewer", new Object[0]);
        }
    }

    static final void renderUI$lambda$0(WorkfilePhotoViewerFragment workfilePhotoViewerFragment) {
        Toolbar toolbar = workfilePhotoViewerFragment.getToolbar();
        if (toolbar != null) {
            WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModel = workfilePhotoViewerFragment.getViewModel().getSelectedPhotoDetail().get();
            toolbar.setTitle(workfilePhotoDetailViewModel != null ? workfilePhotoDetailViewModel.getTitle() : null);
        }
    }

    private final WorkfilePhotoViewerAdapter getAdapter() {
        HorizontalOnlyRecyclerView recyclerView = getRecyclerView();
        return (WorkfilePhotoViewerAdapter) (recyclerView != null ? recyclerView.getAdapter() : null);
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.OnSnapPositionChangeListener
    public void onSnapPositionChange(int position) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            KeyboardUtil.hide(activity);
        }
        getViewModel().updateSelectedPhotoIndex(position);
        getPresenter().updateCameraParamsVisibility(getViewModel().getSelectedPhotoDetail().get());
        Toolbar toolbar = getToolbar();
        if (toolbar != null) {
            WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModel = getViewModel().getSelectedPhotoDetail().get();
            toolbar.setTitle(workfilePhotoDetailViewModel != null ? workfilePhotoDetailViewModel.getTitle() : null);
        }
    }

    private final boolean photoPositionIsValid(int position) {
        WorkfilePhotoViewerAdapter adapter = getAdapter();
        if (adapter != null) {
            return adapter.photoPositionIsValid(position);
        }
        return false;
    }

    private final void smoothScrollToPhotoAt(int position) {
        HorizontalOnlyRecyclerView recyclerView;
        if (!photoPositionIsValid(position) || (recyclerView = getRecyclerView()) == null) {
            return;
        }
        recyclerView.smoothScrollToPosition(position);
    }

    private final void scrollToPhotoAt(int position) {
        HorizontalOnlyRecyclerView recyclerView;
        if (!photoPositionIsValid(position) || (recyclerView = getRecyclerView()) == null) {
            return;
        }
        recyclerView.scrollToPosition(position);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._viewBinding = null;
    }
}
