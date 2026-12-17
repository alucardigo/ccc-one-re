package com.cccis.framework.camera.ui.thumbnails;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.KeyEventDispatcher;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.framework.camera.R;
import com.cccis.framework.camera.databinding.CameraThumbnailsViewBinding;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraThumbnailsFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u001a\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0012\u0010(\u001a\u00020&2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020$H\u0016J\b\u0010+\u001a\u00020&H\u0002J\b\u0010,\u001a\u00020&H\u0002J\b\u0010-\u001a\u00020&H\u0002J\u0012\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050403J\u000e\u00106\u001a\u00020&2\u0006\u00107\u001a\u000208J\u000e\u00109\u001a\u00020&2\u0006\u0010:\u001a\u000205J\u000e\u0010;\u001a\u00020&2\u0006\u00107\u001a\u000208J\u0006\u0010<\u001a\u00020&J\r\u0010=\u001a\u0004\u0018\u00010>¢\u0006\u0002\u0010?J\b\u0010@\u001a\u00020&H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010.\u001a\u0004\u0018\u00010/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u0006A"}, d2 = {"Lcom/cccis/framework/camera/ui/thumbnails/CameraThumbnailsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "getImageLoader", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "setImageLoader", "(Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "resourceResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "getResourceResolver", "()Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "setResourceResolver", "(Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;)V", "viewModel", "Lcom/cccis/framework/camera/ui/thumbnails/ThumbnailsViewModel;", "viewBinding", "Lcom/cccis/framework/camera/databinding/CameraThumbnailsViewBinding;", "numberPhotosTaken", "", "getNumberPhotosTaken", "()I", "binding", "getBinding", "()Lcom/cccis/framework/camera/databinding/CameraThumbnailsViewBinding;", "setBinding", "(Lcom/cccis/framework/camera/databinding/CameraThumbnailsViewBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", Promotion.ACTION_VIEW, "onViewStateRestored", "onSaveInstanceState", "outState", "configureBinding", "configureList", "scrollToStartPosition", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "getObservableThumbnails", "Landroidx/lifecycle/LiveData;", "", "Lcom/cccis/framework/camera/ui/thumbnails/ThumbnailViewModel;", "addPrecaptureThumbnailGuid", "guid", "", "addThumbnail", "thumbnail", "removeThumbnail", "beginShooting", "endShooting", "", "()Ljava/lang/Long;", "onDestroyView", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraThumbnailsFragment extends Fragment {
    public CameraThumbnailsViewBinding binding;

    @Inject
    public ImageLoader imageLoader;

    @Inject
    public AttachmentResourceResolver resourceResolver;
    private CameraThumbnailsViewBinding viewBinding;
    private ThumbnailsViewModel viewModel = new ThumbnailsViewModel();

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

    public final AttachmentResourceResolver getResourceResolver() {
        AttachmentResourceResolver attachmentResourceResolver = this.resourceResolver;
        if (attachmentResourceResolver != null) {
            return attachmentResourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resourceResolver");
        return null;
    }

    public final void setResourceResolver(AttachmentResourceResolver attachmentResourceResolver) {
        Intrinsics.checkNotNullParameter(attachmentResourceResolver, "<set-?>");
        this.resourceResolver = attachmentResourceResolver;
    }

    public final int getNumberPhotosTaken() {
        List<ThumbnailViewModel> value = this.viewModel.getThumbnails().getValue();
        if (value != null) {
            return value.size();
        }
        return 0;
    }

    public final CameraThumbnailsViewBinding getBinding() {
        CameraThumbnailsViewBinding cameraThumbnailsViewBinding = this.binding;
        if (cameraThumbnailsViewBinding != null) {
            return cameraThumbnailsViewBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void setBinding(CameraThumbnailsViewBinding cameraThumbnailsViewBinding) {
        Intrinsics.checkNotNullParameter(cameraThumbnailsViewBinding, "<set-?>");
        this.binding = cameraThumbnailsViewBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        CameraThumbnailsViewBinding cameraThumbnailsViewBinding = (CameraThumbnailsViewBinding) DataBindingUtil.inflate(inflater, R.layout.camera_thumbnails_view, container, false);
        this.viewBinding = cameraThumbnailsViewBinding;
        if (cameraThumbnailsViewBinding != null) {
            return cameraThumbnailsViewBinding.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        KeyEventDispatcher.Component activity = getActivity();
        IInjector iInjector = activity instanceof IInjector ? (IInjector) activity : null;
        if (iInjector != null) {
            iInjector.inject(this, iInjector.getDaggerComponent());
        }
        configureList();
        configureBinding();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        String[] stringArray;
        super.onViewStateRestored(savedInstanceState);
        if (savedInstanceState == null || (stringArray = savedInstanceState.getStringArray("camera_thumbnail_guids")) == null) {
            return;
        }
        for (String str : stringArray) {
            ThumbnailsViewModel thumbnailsViewModel = this.viewModel;
            Intrinsics.checkNotNull(str);
            thumbnailsViewModel.insertThumbnail(new ThumbnailViewModel(str, null, 2, null), 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putStringArray("camera_thumbnail_guids", (String[]) this.viewModel.getThumbnailGuids().toArray(new String[0]));
    }

    private final void configureBinding() {
        CameraThumbnailsViewBinding cameraThumbnailsViewBinding = this.viewBinding;
        if (cameraThumbnailsViewBinding != null) {
            cameraThumbnailsViewBinding.setLifecycleOwner(this);
        }
        CameraThumbnailsViewBinding cameraThumbnailsViewBinding2 = this.viewBinding;
        if (cameraThumbnailsViewBinding2 != null) {
            cameraThumbnailsViewBinding2.setViewModel(this.viewModel);
        }
    }

    private final void configureList() {
        final ThumbnailsAdapter thumbnailsAdapter = new ThumbnailsAdapter(getImageLoader(), getResourceResolver());
        this.viewModel.getThumbnails().observe(getViewLifecycleOwner(), new Observer() { // from class: com.cccis.framework.camera.ui.thumbnails.CameraThumbnailsFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraThumbnailsFragment.configureList$lambda$0(thumbnailsAdapter, this, (List) obj);
            }
        });
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            recyclerView.setAdapter(thumbnailsAdapter);
        }
    }

    static final void configureList$lambda$0(ThumbnailsAdapter thumbnailsAdapter, CameraThumbnailsFragment cameraThumbnailsFragment, List list) {
        thumbnailsAdapter.submitList(list);
        cameraThumbnailsFragment.scrollToStartPosition();
    }

    private final void scrollToStartPosition() {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.postDelayed(new Runnable() { // from class: com.cccis.framework.camera.ui.thumbnails.CameraThumbnailsFragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CameraThumbnailsFragment.scrollToStartPosition$lambda$0(this.f$0);
                }
            }, 250L);
        }
    }

    static final void scrollToStartPosition$lambda$0(CameraThumbnailsFragment cameraThumbnailsFragment) {
        RecyclerView recyclerView = cameraThumbnailsFragment.getRecyclerView();
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) (recyclerView != null ? recyclerView.getLayoutManager() : null);
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(0, 0);
        }
    }

    private final RecyclerView getRecyclerView() {
        CameraThumbnailsViewBinding cameraThumbnailsViewBinding = this.viewBinding;
        if (cameraThumbnailsViewBinding != null) {
            return cameraThumbnailsViewBinding.recyclerView;
        }
        return null;
    }

    public final LiveData<List<ThumbnailViewModel>> getObservableThumbnails() {
        return this.viewModel.getThumbnails();
    }

    public final void addPrecaptureThumbnailGuid(String guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        this.viewModel.addPrecaptureThumbnailGuid(guid);
    }

    public final void addThumbnail(ThumbnailViewModel thumbnail) {
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        this.viewModel.insertThumbnail(thumbnail, 0);
    }

    public final void removeThumbnail(String guid) {
        Object next;
        Intrinsics.checkNotNullParameter(guid, "guid");
        List<ThumbnailViewModel> value = this.viewModel.getThumbnails().getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ThumbnailViewModel) next).getAttachmentGuid(), guid));
            ThumbnailViewModel thumbnailViewModel = (ThumbnailViewModel) next;
            if (thumbnailViewModel != null) {
                this.viewModel.removeThumbnail(thumbnailViewModel);
            }
        }
    }

    public final void beginShooting() {
        this.viewModel.beginDurationTimer();
    }

    public final Long endShooting() {
        return this.viewModel.endDurationTimer();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.viewBinding = null;
    }
}
