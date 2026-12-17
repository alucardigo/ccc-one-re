package com.cccis.cccone.views.workFile.photoViewer.viewModel;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoViewerViewModelFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u0002H\u0011\"\b\b\u0000\u0010\u0011*\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0014H\u0016¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$NewInstanceFactory;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "selectedPhotoGuid", "", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "context", "Landroid/content/Context;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "singlePhoto", "", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;Ljava/lang/String;Lcom/cccis/cccone/app/AppViewModel;Landroid/content/Context;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;Z)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoViewerViewModelFactory extends ViewModelProvider.NewInstanceFactory {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final IClientFeatureService clientFeatureService;
    private final Context context;
    private final String selectedPhotoGuid;
    private final boolean singlePhoto;
    private final WorkFile workfile;

    public WorkfilePhotoViewerViewModelFactory(WorkFile workfile, String selectedPhotoGuid, AppViewModel appViewModel, Context context, IClientFeatureService clientFeatureService, boolean z) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(selectedPhotoGuid, "selectedPhotoGuid");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        this.workfile = workfile;
        this.selectedPhotoGuid = selectedPhotoGuid;
        this.appViewModel = appViewModel;
        this.context = context;
        this.clientFeatureService = clientFeatureService;
        this.singlePhoto = z;
    }

    public /* synthetic */ WorkfilePhotoViewerViewModelFactory(WorkFile workFile, String str, AppViewModel appViewModel, Context context, IClientFeatureService iClientFeatureService, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workFile, str, appViewModel, context, iClientFeatureService, (i & 32) != 0 ? false : z);
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) throws IOException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        WorkFile workFile = this.workfile;
        String str = this.selectedPhotoGuid;
        boolean z = workFile.isCommunicating;
        boolean zIsUserTechnician = this.appViewModel.isUserTechnician();
        boolean z2 = this.workfile.isCarwiseEnabled;
        Context context = this.context;
        String defaultLicenseStateCode = this.appViewModel.getDefaultLicenseStateCode();
        Intrinsics.checkNotNullExpressionValue(defaultLicenseStateCode, "getDefaultLicenseStateCode(...)");
        WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel = WorkfilePhotoViewerViewModelFactoryKt.toWorkfilePhotoViewerViewModel(workFile, str, z, zIsUserTechnician, z2, context, defaultLicenseStateCode, this.clientFeatureService, this.singlePhoto);
        Intrinsics.checkNotNull(workfilePhotoViewerViewModel, "null cannot be cast to non-null type T of com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModelFactory.create");
        return workfilePhotoViewerViewModel;
    }
}
