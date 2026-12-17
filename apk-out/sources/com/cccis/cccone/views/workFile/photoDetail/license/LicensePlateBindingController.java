package com.cccis.cccone.views.workFile.photoDetail.license;

import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.databinding.WorkfilePhotoDetailLicenseLayoutBinding;
import com.cccis.cccone.views.workFile.photoDetail.controller.IControlledBindingLayout;
import com.cccis.framework.core.common.api.Tracer;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LicensePlateBindingController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/license/LicensePlateBindingController;", "Lcom/cccis/cccone/views/workFile/photoDetail/controller/IControlledBindingLayout;", "Lcom/cccis/cccone/databinding/WorkfilePhotoDetailLicenseLayoutBinding;", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewModel;", "binding", "viewModel", "lifeCycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "<init>", "(Lcom/cccis/cccone/databinding/WorkfilePhotoDetailLicenseLayoutBinding;Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewModel;Landroidx/lifecycle/LifecycleOwner;)V", "getBinding", "()Lcom/cccis/cccone/databinding/WorkfilePhotoDetailLicenseLayoutBinding;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewModel;", "getLifeCycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "attach", "", "detach", "render", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewState;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LicensePlateBindingController implements IControlledBindingLayout<WorkfilePhotoDetailLicenseLayoutBinding, WorkfileLicensePlatePhotoDetailViewModel> {
    public static final int $stable = 8;
    private final WorkfilePhotoDetailLicenseLayoutBinding binding;
    private final LifecycleOwner lifeCycleOwner;
    private final WorkfileLicensePlatePhotoDetailViewModel viewModel;

    public LicensePlateBindingController(WorkfilePhotoDetailLicenseLayoutBinding binding, WorkfileLicensePlatePhotoDetailViewModel viewModel, LifecycleOwner lifeCycleOwner) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        this.binding = binding;
        this.viewModel = viewModel;
        this.lifeCycleOwner = lifeCycleOwner;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.controller.IControlledBindingLayout
    public WorkfilePhotoDetailLicenseLayoutBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.views.workFile.photoDetail.controller.IControlledBindingLayout
    public WorkfileLicensePlatePhotoDetailViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.controller.IControlledBindingLayout
    public LifecycleOwner getLifeCycleOwner() {
        return this.lifeCycleOwner;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.controller.IControlledBindingLayout
    public void attach() {
        getViewModel().getState().observe(getLifeCycleOwner(), new LicensePlateBindingController$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.photoDetail.license.LicensePlateBindingController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LicensePlateBindingController.attach$lambda$0(this.f$0, (WorkfileLicensePlatePhotoDetailViewState) obj);
            }
        }));
    }

    static final Unit attach$lambda$0(LicensePlateBindingController licensePlateBindingController, WorkfileLicensePlatePhotoDetailViewState workfileLicensePlatePhotoDetailViewState) {
        if (workfileLicensePlatePhotoDetailViewState != null) {
            licensePlateBindingController.render(workfileLicensePlatePhotoDetailViewState);
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.controller.IControlledBindingLayout
    public void detach() {
        getViewModel().getState().removeObservers(getLifeCycleOwner());
    }

    private final void render(WorkfileLicensePlatePhotoDetailViewState state) {
        Tracer.traceDebug("rendering LicensePlateEditor UI view state: " + state, new Object[0]);
        getBinding().editor.setViewState(state);
    }
}
