package com.cccis.cccone.views.workFile.areas.photos;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.WorkfileCardPhotoGroupBindingModel_;
import com.cccis.cccone.WorkfileCardPhotos360BindingModel_;
import com.cccis.cccone.WorkfileCardPhotosAdditionalFooterBindingModel_;
import com.cccis.cccone.WorkfileCardPhotosAdditionalHeaderBindingModel_;
import com.cccis.cccone.WorkfileCardPhotosBottomSpaceBindingModel_;
import com.cccis.cccone.WorkfileCardPhotosChecklistFooterBindingModel_;
import com.cccis.cccone.WorkfileCardPhotosChecklistHeaderBindingModel_;
import com.cccis.cccone.WorkfileCardPhotosDamageBindingModel_;
import com.cccis.cccone.WorkfileCardPhotosDisclaimerTextBindingModel_;
import com.cccis.cccone.WorkfileCardPhotosExteriorBindingModel_;
import com.cccis.cccone.WorkfileCardPhotosNoAdditionalPhotosBindingModel_;
import com.cccis.cccone.WorkfileCardPhotosVehicleBindingModel_;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.camera.fusionai.FusionAIUtil;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.databinding.WorkfileTabPhotosBinding;
import com.cccis.cccone.p002domainobjects.ClientDeploymentFeatureCodes;
import com.cccis.cccone.p002domainobjects.PhotoCaptureSource;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.tools.Launcher;
import com.cccis.cccone.views.workFile.IWorkfileAreaViewController;
import com.cccis.cccone.views.workFile.WorkfileTabItemIdentifier;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabBindingViewController;
import com.cccis.cccone.views.workFile.areas.photos.analytics.ErrorUnableToAddPhoto;
import com.cccis.cccone.views.workFile.areas.photos.analytics.LaunchedFromFastPhoto;
import com.cccis.cccone.views.workFile.areas.photos.controls.PhotoGroup;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCaptureContext;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro.FastPhotoIntroActivityKt;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.AdditionalPhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.ChecklistPhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.FastPhotoDelegate;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoSharingViewType;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.WorkfilePhotosTabViewModel;
import com.cccis.cccone.views.workFile.menu.addPhoto.AddPhotoFromMenuDelegate;
import com.cccis.cccone.views.workFile.models.WorkfilePhotosModel;
import com.cccis.cccone.views.workFile.photoCapture.CameraMode;
import com.cccis.cccone.views.workFile.photoCapture.CameraType;
import com.cccis.cccone.views.workFile.photoCapture.IPhotoCaptureControllerFactory;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureStatus;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContextOrigin;
import com.cccis.cccone.views.workFile.photoCapture.controller.IPhotoCaptureDelegate;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureControllerKt;
import com.cccis.cccone.views.workFile.photoViewer.controller.IPhotoViewerDelegate;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerCancelled;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerDialogResult;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerLauncher;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerResult;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel_PredictTotalLossKt;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.cccis.framework.core.common.objectmodel.Action1;
import com.cccis.framework.ui.ConfigurableTabLayout;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.messaging.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: WorkfilePhotosTabViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Â\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000eB'\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010_\u001a\u00020`H\u0002J\b\u0010q\u001a\u00020rH\u0014J\b\u0010s\u001a\u00020rH\u0014J\b\u0010t\u001a\u00020rH\u0002J\u0016\u0010u\u001a\u00020r2\f\u0010v\u001a\b\u0012\u0004\u0012\u00020x0wH\u0002J\u0010\u0010y\u001a\u00020r2\u0006\u0010z\u001a\u00020{H\u0016J\u0010\u0010|\u001a\u00020r2\u0006\u0010}\u001a\u00020~H\u0002J\b\u0010\u007f\u001a\u00020rH\u0016J\t\u0010\u0080\u0001\u001a\u00020rH\u0016J\u0013\u0010\u0081\u0001\u001a\u00020r2\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001H\u0016J\t\u0010\u0084\u0001\u001a\u00020rH\u0016J\t\u0010\u0085\u0001\u001a\u00020rH\u0014J\u0013\u0010\u0086\u0001\u001a\u00020r2\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0016J\t\u0010\u0089\u0001\u001a\u00020rH\u0014J\u0012\u0010\u008a\u0001\u001a\u00020r2\u0007\u0010\u008b\u0001\u001a\u00020pH\u0002J\u0013\u0010\u008c\u0001\u001a\u00020r2\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0002J\u001c\u0010\u008f\u0001\u001a\u00020r2\u0006\u0010z\u001a\u00020{2\t\b\u0002\u0010\u008b\u0001\u001a\u00020pH\u0002J\u0013\u0010\u0090\u0001\u001a\u00020r2\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0016J\u0013\u0010\u0093\u0001\u001a\u00020r2\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0016J\u0013\u0010\u0094\u0001\u001a\u00020r2\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0016J\u0013\u0010\u0095\u0001\u001a\u00020x2\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0002J\u0013\u0010\u0096\u0001\u001a\u00020r2\b\u0010\u008d\u0001\u001a\u00030\u0097\u0001H\u0002J\u0013\u0010\u0098\u0001\u001a\u00020r2\b\u0010\u0099\u0001\u001a\u00030\u009a\u0001H\u0016J\u0012\u0010\u009b\u0001\u001a\u00020r2\u0007\u0010\u009c\u0001\u001a\u00020dH\u0016J\t\u0010\u009d\u0001\u001a\u00020rH\u0002J\t\u0010\u009e\u0001\u001a\u00020rH\u0002J\t\u0010\u009f\u0001\u001a\u00020rH\u0002J)\u0010 \u0001\u001a\u00020r2\b\u0010¡\u0001\u001a\u00030¢\u00012\b\u0010£\u0001\u001a\u00030¢\u00012\n\u0010¤\u0001\u001a\u0005\u0018\u00010¥\u0001H\u0016J\t\u0010\u008b\u0001\u001a\u00020rH\u0002J\u0007\u0010¦\u0001\u001a\u00020rR\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u00188\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020*8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010/\u001a\u0002008\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001e\u00105\u001a\u0002068\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010;\u001a\u00020<8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001e\u0010A\u001a\u00020B8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001e\u0010G\u001a\u00020H8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001e\u0010M\u001a\u00020N8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001e\u0010S\u001a\u00020T8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001d\u0010Y\u001a\u0004\u0018\u00010Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b[\u0010\\R\u000e\u0010a\u001a\u00020bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010c\u001a\u00020dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010fR\u0014\u0010g\u001a\u00020hX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bi\u0010jR\u000e\u0010k\u001a\u00020lX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020pX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006§\u0001"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/WorkfilePhotosTabViewController;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabBindingViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/WorkfilePhotosTabViewModel;", "Lcom/cccis/cccone/databinding/WorkfileTabPhotosBinding;", "Lcom/cccis/cccone/views/workFile/IWorkfileAreaViewController;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/cccis/cccone/views/workFile/menu/addPhoto/AddPhotoFromMenuDelegate;", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/IPhotoCaptureDelegate;", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/IPhotoViewerDelegate;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotosCardDelegate;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/FastPhotoDelegate;", "Lcom/cccis/cccone/views/workFile/areas/photos/PhotosTabDelegate;", "activity", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "viewModel", "workfileId", "", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/WorkfilePhotosTabViewModel;J)V", "launcher", "Lcom/cccis/cccone/tools/Launcher;", "getLauncher$androidApp", "()Lcom/cccis/cccone/tools/Launcher;", "setLauncher$androidApp", "(Lcom/cccis/cccone/tools/Launcher;)V", "loader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "getLoader$androidApp", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "setLoader$androidApp", "(Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "getAuthorizationService$androidApp", "()Lcom/cccis/cccone/services/authorization/AuthorizationService;", "setAuthorizationService$androidApp", "(Lcom/cccis/cccone/services/authorization/AuthorizationService;)V", "dispatcher", "Lcom/cccis/framework/core/android/async/Dispatcher;", "getDispatcher$androidApp", "()Lcom/cccis/framework/core/android/async/Dispatcher;", "setDispatcher$androidApp", "(Lcom/cccis/framework/core/android/async/Dispatcher;)V", "photoCaptureControllerFactory", "Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "getPhotoCaptureControllerFactory$androidApp", "()Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "setPhotoCaptureControllerFactory$androidApp", "(Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;)V", "workfileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getWorkfileViewModel$androidApp", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "setWorkfileViewModel$androidApp", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel$androidApp", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel$androidApp", "(Lcom/cccis/cccone/app/AppViewModel;)V", "attachmentResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "getAttachmentResolver$androidApp", "()Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "setAttachmentResolver$androidApp", "(Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;)V", "sharedPref", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getSharedPref$androidApp", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setSharedPref$androidApp", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "networkService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkService$androidApp", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkService$androidApp", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "getClientFeatureService$androidApp", "()Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "setClientFeatureService$androidApp", "(Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "recyclerView", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "getRecyclerView", "()Lcom/airbnb/epoxy/EpoxyRecyclerView;", "recyclerView$delegate", "Lkotlin/Lazy;", "rootView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "sharingTypeTabLayout", "Lcom/cccis/framework/ui/ConfigurableTabLayout;", "tabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "getTabId", "()Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "photoCaptureController", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;", "photoViewerLauncher", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/PhotoViewerLauncher;", "isFastPhotoIntroStarted", "", "run", "", "onActivated", "configureObservables", "configureSharingOptions", "supportedSharingTypes", "", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "onPhotoCaptureSessionEnded", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus;", "renderCards", "model", "Lcom/cccis/cccone/views/workFile/models/WorkfilePhotosModel;", "onAddPhotoClicked", "goToFastPhoto", "selectPhotoThumbnail", "thumbnail", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "selectFromLibrary", "onDispose", "onDestroy", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onDeactivated", "showImagePicker", "scrollToBottom", "showCamera", "event", "Lcom/cccis/cccone/views/workFile/areas/photos/LaunchCamera;", "endPhotoCapture", "onTabReselected", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "onTabUnselected", "onTabSelected", "selectedSharingType", "showPhotoViewer", "Lcom/cccis/cccone/views/workFile/areas/photos/ViewPhoto;", "onPhotoViewerDismissed", "result", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/PhotoViewerDialogResult;", "onPhotoCapturedFromMenu", "sourceTabId", "start360PhotoIntro", "startFastPhotoWithFusionAI", "start360PhotoCapture", "onActivityResult", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "disableAllViews", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotosTabViewController extends WorkfileTabBindingViewController<BaseActivity, WorkfilePhotosTabViewModel, WorkfileTabPhotosBinding> implements IWorkfileAreaViewController, CoroutineScope, DefaultLifecycleObserver, AddPhotoFromMenuDelegate, TabLayout.OnTabSelectedListener, IPhotoCaptureDelegate, IPhotoViewerDelegate, PhotosCardDelegate, FastPhotoDelegate, PhotosTabDelegate {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public AttachmentResourceResolver attachmentResolver;

    @Inject
    public AuthorizationService authorizationService;

    @Inject
    public IClientFeatureService clientFeatureService;
    private final CoroutineContext coroutineContext;

    @Inject
    public Dispatcher dispatcher;
    private boolean isFastPhotoIntroStarted;

    @Inject
    public Launcher launcher;

    @Inject
    public ImageLoader loader;

    @Inject
    public NetworkConnectivityService networkService;
    private WorkfilePhotoCaptureController photoCaptureController;

    @Inject
    public IPhotoCaptureControllerFactory photoCaptureControllerFactory;
    private PhotoViewerLauncher photoViewerLauncher;

    /* JADX INFO: renamed from: recyclerView$delegate, reason: from kotlin metadata */
    private final Lazy recyclerView;

    @Inject
    public IRFSharedPreferences sharedPref;
    private final ConfigurableTabLayout sharingTypeTabLayout;
    private final WorkfileTabItemIdentifier tabId;
    private final WorkfilePhotosTabViewModel viewModel;

    @Inject
    public WorkfileViewModel workfileViewModel;

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabReselected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabUnselected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WorkfilePhotosTabViewController(BaseActivity activity, INavigationController navigator, WorkfilePhotosTabViewModel viewModel, long j) {
        super(activity, navigator, j, R.layout.workfile_tab_photos);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.recyclerView = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfilePhotosTabViewController.recyclerView_delegate$lambda$0(this.f$0);
            }
        });
        ConfigurableTabLayout sharingTypeTabLayout = ((WorkfileTabPhotosBinding) getBinding()).sharingTypeTabLayout;
        Intrinsics.checkNotNullExpressionValue(sharingTypeTabLayout, "sharingTypeTabLayout");
        this.sharingTypeTabLayout = sharingTypeTabLayout;
        this.tabId = WorkfileTabItemIdentifier.Photos;
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.title = getTabId().title();
        activity.getLifecycle().addObserver(this);
        setBackIndicatorDrawable(ResourcesCompat.getDrawable(activity.getResources(), com.cccis.framework.ui.R.drawable.ic_close_white_22dp, null));
        setScreenName(ScreenNames.SCREEN_NAME_WORKFILE_PHOTOS);
    }

    public final Launcher getLauncher$androidApp() {
        Launcher launcher = this.launcher;
        if (launcher != null) {
            return launcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launcher");
        return null;
    }

    public final void setLauncher$androidApp(Launcher launcher) {
        Intrinsics.checkNotNullParameter(launcher, "<set-?>");
        this.launcher = launcher;
    }

    public final ImageLoader getLoader$androidApp() {
        ImageLoader imageLoader = this.loader;
        if (imageLoader != null) {
            return imageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loader");
        return null;
    }

    public final void setLoader$androidApp(ImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(imageLoader, "<set-?>");
        this.loader = imageLoader;
    }

    public final AuthorizationService getAuthorizationService$androidApp() {
        AuthorizationService authorizationService = this.authorizationService;
        if (authorizationService != null) {
            return authorizationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authorizationService");
        return null;
    }

    public final void setAuthorizationService$androidApp(AuthorizationService authorizationService) {
        Intrinsics.checkNotNullParameter(authorizationService, "<set-?>");
        this.authorizationService = authorizationService;
    }

    public final Dispatcher getDispatcher$androidApp() {
        Dispatcher dispatcher = this.dispatcher;
        if (dispatcher != null) {
            return dispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    public final void setDispatcher$androidApp(Dispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "<set-?>");
        this.dispatcher = dispatcher;
    }

    public final IPhotoCaptureControllerFactory getPhotoCaptureControllerFactory$androidApp() {
        IPhotoCaptureControllerFactory iPhotoCaptureControllerFactory = this.photoCaptureControllerFactory;
        if (iPhotoCaptureControllerFactory != null) {
            return iPhotoCaptureControllerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoCaptureControllerFactory");
        return null;
    }

    public final void setPhotoCaptureControllerFactory$androidApp(IPhotoCaptureControllerFactory iPhotoCaptureControllerFactory) {
        Intrinsics.checkNotNullParameter(iPhotoCaptureControllerFactory, "<set-?>");
        this.photoCaptureControllerFactory = iPhotoCaptureControllerFactory;
    }

    public final WorkfileViewModel getWorkfileViewModel$androidApp() {
        WorkfileViewModel workfileViewModel = this.workfileViewModel;
        if (workfileViewModel != null) {
            return workfileViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileViewModel");
        return null;
    }

    public final void setWorkfileViewModel$androidApp(WorkfileViewModel workfileViewModel) {
        Intrinsics.checkNotNullParameter(workfileViewModel, "<set-?>");
        this.workfileViewModel = workfileViewModel;
    }

    public final AppViewModel getAppViewModel$androidApp() {
        AppViewModel appViewModel = this.appViewModel;
        if (appViewModel != null) {
            return appViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModel");
        return null;
    }

    public final void setAppViewModel$androidApp(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
        this.appViewModel = appViewModel;
    }

    public final AttachmentResourceResolver getAttachmentResolver$androidApp() {
        AttachmentResourceResolver attachmentResourceResolver = this.attachmentResolver;
        if (attachmentResourceResolver != null) {
            return attachmentResourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attachmentResolver");
        return null;
    }

    public final void setAttachmentResolver$androidApp(AttachmentResourceResolver attachmentResourceResolver) {
        Intrinsics.checkNotNullParameter(attachmentResourceResolver, "<set-?>");
        this.attachmentResolver = attachmentResourceResolver;
    }

    public final IRFSharedPreferences getSharedPref$androidApp() {
        IRFSharedPreferences iRFSharedPreferences = this.sharedPref;
        if (iRFSharedPreferences != null) {
            return iRFSharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPref");
        return null;
    }

    public final void setSharedPref$androidApp(IRFSharedPreferences iRFSharedPreferences) {
        Intrinsics.checkNotNullParameter(iRFSharedPreferences, "<set-?>");
        this.sharedPref = iRFSharedPreferences;
    }

    public final NetworkConnectivityService getNetworkService$androidApp() {
        NetworkConnectivityService networkConnectivityService = this.networkService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkService");
        return null;
    }

    public final void setNetworkService$androidApp(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.networkService = networkConnectivityService;
    }

    public final IClientFeatureService getClientFeatureService$androidApp() {
        IClientFeatureService iClientFeatureService = this.clientFeatureService;
        if (iClientFeatureService != null) {
            return iClientFeatureService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clientFeatureService");
        return null;
    }

    public final void setClientFeatureService$androidApp(IClientFeatureService iClientFeatureService) {
        Intrinsics.checkNotNullParameter(iClientFeatureService, "<set-?>");
        this.clientFeatureService = iClientFeatureService;
    }

    private final EpoxyRecyclerView getRecyclerView() {
        return (EpoxyRecyclerView) this.recyclerView.getValue();
    }

    static final EpoxyRecyclerView recyclerView_delegate$lambda$0(WorkfilePhotosTabViewController workfilePhotosTabViewController) {
        return (EpoxyRecyclerView) workfilePhotosTabViewController.view.findViewById(R.id.recyclerView);
    }

    private final ConstraintLayout rootView() {
        View viewFindViewById = this.view.findViewById(R.id.photosTabRoot);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (ConstraintLayout) viewFindViewById;
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileAreaViewController
    public WorkfileTabItemIdentifier getTabId() {
        return this.tabId;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws IllegalAccessException {
        List<PhotoSharingViewType> supportedSharingTypes;
        WorkfilePhotosTabViewController workfilePhotosTabViewController = this;
        WorkfilePhotoCaptureController workfilePhotoCaptureControllerCreateInstance = getPhotoCaptureControllerFactory$androidApp().createInstance(workfilePhotosTabViewController, this);
        addViewController(workfilePhotoCaptureControllerCreateInstance);
        workfilePhotoCaptureControllerCreateInstance.execute();
        this.photoCaptureController = workfilePhotoCaptureControllerCreateInstance;
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        PhotoViewerLauncher photoViewerLauncher = new PhotoViewerLauncher(workfilePhotosTabViewController, (BaseActivity) activity, this);
        photoViewerLauncher.execute();
        addViewController(photoViewerLauncher);
        this.photoViewerLauncher = photoViewerLauncher;
        WorkfilePhotosModel value = this.viewModel.getState().getValue();
        if (value != null && (supportedSharingTypes = value.getSupportedSharingTypes()) != null) {
            configureSharingOptions(supportedSharingTypes);
        }
        configureObservables();
        ((WorkfileTabPhotosBinding) getBinding()).setModel(this.viewModel.getState().getValue());
        ((WorkfileTabPhotosBinding) getBinding()).setDelegate(this);
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabBindingViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        this.viewModel.refreshState();
    }

    private final void configureObservables() {
        this.viewModel.getState().observe((LifecycleOwner) this.activity, new WorkfilePhotosTabViewController$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfilePhotosTabViewController.configureObservables$lambda$0(this.f$0, (WorkfilePhotosModel) obj);
            }
        }));
        this.viewModel.getEvents().observe((LifecycleOwner) this.activity, new WorkfilePhotosTabViewController$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfilePhotosTabViewController.configureObservables$lambda$1(this.f$0, (ViewEvent) obj);
            }
        }));
    }

    static final Unit configureObservables$lambda$0(WorkfilePhotosTabViewController workfilePhotosTabViewController, WorkfilePhotosModel workfilePhotosModel) {
        if (workfilePhotosModel != null) {
            workfilePhotosTabViewController.renderCards(workfilePhotosModel);
        }
        return Unit.INSTANCE;
    }

    static final Unit configureObservables$lambda$1(WorkfilePhotosTabViewController workfilePhotosTabViewController, ViewEvent viewEvent) {
        if (viewEvent instanceof AddPhotosFromLibrary) {
            workfilePhotosTabViewController.showImagePicker(((AddPhotosFromLibrary) viewEvent).getScrollToBottom());
        } else if (viewEvent instanceof ViewPhoto) {
            workfilePhotosTabViewController.showPhotoViewer((ViewPhoto) viewEvent);
        } else if (viewEvent instanceof LaunchCamera) {
            workfilePhotosTabViewController.showCamera((LaunchCamera) viewEvent);
        } else if (viewEvent instanceof Launch360FastPhoto) {
            if (((Launch360FastPhoto) viewEvent).getShowIntro()) {
                workfilePhotosTabViewController.start360PhotoIntro();
            } else {
                workfilePhotosTabViewController.start360PhotoCapture();
            }
        }
        return Unit.INSTANCE;
    }

    private final void configureSharingOptions(List<? extends PhotoSharingViewType> supportedSharingTypes) throws IllegalAccessException {
        ConfigurableTabLayout configurableTabLayout = this.sharingTypeTabLayout;
        if (supportedSharingTypes.size() == 2) {
            configurableTabLayout.setTabGravity(0);
            configurableTabLayout.setMinTabWidth((int) ((BaseActivity) this.activity).getResources().getDimension(com.cccis.core.cccappkit.R.dimen.photo_share_tab_width));
        }
        Iterator<T> it = supportedSharingTypes.iterator();
        while (it.hasNext()) {
            configurableTabLayout.addTab(configurableTabLayout.newTab().setText(((PhotoSharingViewType) it.next()).getTitle()));
        }
        configurableTabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.IPhotoCaptureDelegate
    public void onPhotoCaptureSessionEnded(PhotoCaptureStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        WorkfilePhotoCaptureController workfilePhotoCaptureController = this.photoCaptureController;
        if (workfilePhotoCaptureController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
            workfilePhotoCaptureController = null;
        }
        endPhotoCapture(status, workfilePhotoCaptureController.getPhotoCaptureContext().getShouldScrollToBottom());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void renderCards(final WorkfilePhotosModel model) {
        ((WorkfileTabPhotosBinding) getBinding()).setModel(model);
        EpoxyRecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.withModels(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WorkfilePhotosTabViewController.renderCards$lambda$0(this.f$0, model, (EpoxyController) obj);
                }
            });
        }
    }

    static final Unit renderCards$lambda$0(WorkfilePhotosTabViewController workfilePhotosTabViewController, WorkfilePhotosModel workfilePhotosModel, EpoxyController withModels) {
        Intrinsics.checkNotNullParameter(withModels, "$this$withModels");
        if (!workfilePhotosTabViewController.getAppViewModel$androidApp().isUserTechnician()) {
            WorkfileCardPhotos360BindingModel_ workfileCardPhotos360BindingModel_ = new WorkfileCardPhotos360BindingModel_();
            WorkfileCardPhotos360BindingModel_ workfileCardPhotos360BindingModel_2 = workfileCardPhotos360BindingModel_;
            workfileCardPhotos360BindingModel_2.mo10395id((CharSequence) "360FastPhoto");
            workfileCardPhotos360BindingModel_2.viewModel(workfilePhotosModel.getFast360());
            workfileCardPhotos360BindingModel_2.delegate((FastPhotoDelegate) workfilePhotosTabViewController);
            withModels.add(workfileCardPhotos360BindingModel_);
        }
        EpoxyController epoxyController = withModels;
        WorkfileCardPhotosExteriorBindingModel_ workfileCardPhotosExteriorBindingModel_ = new WorkfileCardPhotosExteriorBindingModel_();
        WorkfileCardPhotosExteriorBindingModel_ workfileCardPhotosExteriorBindingModel_2 = workfileCardPhotosExteriorBindingModel_;
        workfileCardPhotosExteriorBindingModel_2.mo10459id((CharSequence) "ExteriorPhotos");
        workfileCardPhotosExteriorBindingModel_2.viewModel(workfilePhotosModel.getExterior());
        workfileCardPhotosExteriorBindingModel_2.imageLoader(workfilePhotosTabViewController.getLoader$androidApp());
        workfileCardPhotosExteriorBindingModel_2.resolver(workfilePhotosTabViewController.getAttachmentResolver$androidApp());
        WorkfilePhotosTabViewController workfilePhotosTabViewController2 = workfilePhotosTabViewController;
        workfileCardPhotosExteriorBindingModel_2.delegate((PhotosCardDelegate) workfilePhotosTabViewController2);
        epoxyController.add(workfileCardPhotosExteriorBindingModel_);
        if (!workfilePhotosTabViewController.getClientFeatureService$androidApp().isClientFeatureEnabled(ClientDeploymentFeatureCodes.DisableDamagePhotos)) {
            WorkfileCardPhotosDamageBindingModel_ workfileCardPhotosDamageBindingModel_ = new WorkfileCardPhotosDamageBindingModel_();
            WorkfileCardPhotosDamageBindingModel_ workfileCardPhotosDamageBindingModel_2 = workfileCardPhotosDamageBindingModel_;
            workfileCardPhotosDamageBindingModel_2.mo10443id((CharSequence) "DamagePhotos");
            workfileCardPhotosDamageBindingModel_2.viewModel(workfilePhotosModel.getDamage());
            workfileCardPhotosDamageBindingModel_2.imageLoader(workfilePhotosTabViewController.getLoader$androidApp());
            workfileCardPhotosDamageBindingModel_2.resolver(workfilePhotosTabViewController.getAttachmentResolver$androidApp());
            workfileCardPhotosDamageBindingModel_2.delegate((PhotosCardDelegate) workfilePhotosTabViewController2);
            epoxyController.add(workfileCardPhotosDamageBindingModel_);
        }
        WorkfileCardPhotosVehicleBindingModel_ workfileCardPhotosVehicleBindingModel_ = new WorkfileCardPhotosVehicleBindingModel_();
        WorkfileCardPhotosVehicleBindingModel_ workfileCardPhotosVehicleBindingModel_2 = workfileCardPhotosVehicleBindingModel_;
        workfileCardPhotosVehicleBindingModel_2.mo10475id((CharSequence) "VehiclePhotos");
        workfileCardPhotosVehicleBindingModel_2.viewModel(workfilePhotosModel.getVehicle());
        workfileCardPhotosVehicleBindingModel_2.imageLoader(workfilePhotosTabViewController.getLoader$androidApp());
        workfileCardPhotosVehicleBindingModel_2.resolver(workfilePhotosTabViewController.getAttachmentResolver$androidApp());
        workfileCardPhotosVehicleBindingModel_2.delegate((PhotosCardDelegate) workfilePhotosTabViewController2);
        epoxyController.add(workfileCardPhotosVehicleBindingModel_);
        ChecklistPhotosViewModel checklist = workfilePhotosModel.getChecklist();
        int i = 0;
        if (checklist != null) {
            List<PhotoGroup> listGroups = checklist.groups();
            WorkfileCardPhotosChecklistHeaderBindingModel_ workfileCardPhotosChecklistHeaderBindingModel_ = new WorkfileCardPhotosChecklistHeaderBindingModel_();
            WorkfileCardPhotosChecklistHeaderBindingModel_ workfileCardPhotosChecklistHeaderBindingModel_2 = workfileCardPhotosChecklistHeaderBindingModel_;
            workfileCardPhotosChecklistHeaderBindingModel_2.mo10435id((CharSequence) "ChecklistPhotos-Header");
            workfileCardPhotosChecklistHeaderBindingModel_2.viewModel(checklist);
            workfileCardPhotosChecklistHeaderBindingModel_2.imageLoader(workfilePhotosTabViewController.getLoader$androidApp());
            epoxyController.add(workfileCardPhotosChecklistHeaderBindingModel_);
            if (!listGroups.isEmpty()) {
                int i2 = 0;
                for (Object obj : listGroups) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    WorkfileCardPhotoGroupBindingModel_ workfileCardPhotoGroupBindingModel_ = new WorkfileCardPhotoGroupBindingModel_();
                    WorkfileCardPhotoGroupBindingModel_ workfileCardPhotoGroupBindingModel_2 = workfileCardPhotoGroupBindingModel_;
                    workfileCardPhotoGroupBindingModel_2.mo10387id((CharSequence) ("ChecklistPhotos-Group-" + i2));
                    workfileCardPhotoGroupBindingModel_2.photosGroup((PhotoGroup) obj);
                    workfileCardPhotoGroupBindingModel_2.imageLoader(workfilePhotosTabViewController.getLoader$androidApp());
                    workfileCardPhotoGroupBindingModel_2.resolver(workfilePhotosTabViewController.getAttachmentResolver$androidApp());
                    workfileCardPhotoGroupBindingModel_2.delegate((PhotosCardDelegate) workfilePhotosTabViewController2);
                    epoxyController.add(workfileCardPhotoGroupBindingModel_);
                    i2 = i3;
                }
            } else {
                WorkfileCardPhotosNoAdditionalPhotosBindingModel_ workfileCardPhotosNoAdditionalPhotosBindingModel_ = new WorkfileCardPhotosNoAdditionalPhotosBindingModel_();
                WorkfileCardPhotosNoAdditionalPhotosBindingModel_ workfileCardPhotosNoAdditionalPhotosBindingModel_2 = workfileCardPhotosNoAdditionalPhotosBindingModel_;
                workfileCardPhotosNoAdditionalPhotosBindingModel_2.mo10467id((CharSequence) "ChecklistPhotos-None");
                workfileCardPhotosNoAdditionalPhotosBindingModel_2.noPhotosText(checklist.getNoPhotosText());
                epoxyController.add(workfileCardPhotosNoAdditionalPhotosBindingModel_);
            }
            WorkfileCardPhotosChecklistFooterBindingModel_ workfileCardPhotosChecklistFooterBindingModel_ = new WorkfileCardPhotosChecklistFooterBindingModel_();
            workfileCardPhotosChecklistFooterBindingModel_.mo10427id((CharSequence) "ChecklistPhotos-Footer");
            epoxyController.add(workfileCardPhotosChecklistFooterBindingModel_);
        }
        AdditionalPhotosViewModel additional = workfilePhotosModel.getAdditional();
        List<PhotoGroup> listGroups2 = additional.groups();
        WorkfileCardPhotosAdditionalHeaderBindingModel_ workfileCardPhotosAdditionalHeaderBindingModel_ = new WorkfileCardPhotosAdditionalHeaderBindingModel_();
        WorkfileCardPhotosAdditionalHeaderBindingModel_ workfileCardPhotosAdditionalHeaderBindingModel_2 = workfileCardPhotosAdditionalHeaderBindingModel_;
        workfileCardPhotosAdditionalHeaderBindingModel_2.mo10411id((CharSequence) "AdditionalPhotos-Header");
        workfileCardPhotosAdditionalHeaderBindingModel_2.imageLoader(workfilePhotosTabViewController.getLoader$androidApp());
        workfileCardPhotosAdditionalHeaderBindingModel_2.delegate((PhotosCardDelegate) workfilePhotosTabViewController2);
        workfileCardPhotosAdditionalHeaderBindingModel_2.addFromLibraryButtonIsVisible(additional.getAddFromLibraryButtonIsVisible());
        workfileCardPhotosAdditionalHeaderBindingModel_2.title(additional.getTitle());
        epoxyController.add(workfileCardPhotosAdditionalHeaderBindingModel_);
        if (!listGroups2.isEmpty()) {
            for (Object obj2 : listGroups2) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                WorkfileCardPhotoGroupBindingModel_ workfileCardPhotoGroupBindingModel_3 = new WorkfileCardPhotoGroupBindingModel_();
                WorkfileCardPhotoGroupBindingModel_ workfileCardPhotoGroupBindingModel_4 = workfileCardPhotoGroupBindingModel_3;
                workfileCardPhotoGroupBindingModel_4.mo10387id((CharSequence) ("AdditionalPhotos-Group-" + i));
                workfileCardPhotoGroupBindingModel_4.photosGroup((PhotoGroup) obj2);
                workfileCardPhotoGroupBindingModel_4.imageLoader(workfilePhotosTabViewController.getLoader$androidApp());
                workfileCardPhotoGroupBindingModel_4.resolver(workfilePhotosTabViewController.getAttachmentResolver$androidApp());
                workfileCardPhotoGroupBindingModel_4.delegate((PhotosCardDelegate) workfilePhotosTabViewController2);
                epoxyController.add(workfileCardPhotoGroupBindingModel_3);
                i = i4;
            }
        } else {
            WorkfileCardPhotosNoAdditionalPhotosBindingModel_ workfileCardPhotosNoAdditionalPhotosBindingModel_3 = new WorkfileCardPhotosNoAdditionalPhotosBindingModel_();
            WorkfileCardPhotosNoAdditionalPhotosBindingModel_ workfileCardPhotosNoAdditionalPhotosBindingModel_4 = workfileCardPhotosNoAdditionalPhotosBindingModel_3;
            workfileCardPhotosNoAdditionalPhotosBindingModel_4.mo10467id((CharSequence) "AdditionalPhotos-None");
            workfileCardPhotosNoAdditionalPhotosBindingModel_4.noPhotosText(additional.getNoPhotosText());
            epoxyController.add(workfileCardPhotosNoAdditionalPhotosBindingModel_3);
        }
        WorkfileCardPhotosAdditionalFooterBindingModel_ workfileCardPhotosAdditionalFooterBindingModel_ = new WorkfileCardPhotosAdditionalFooterBindingModel_();
        workfileCardPhotosAdditionalFooterBindingModel_.mo10403id((CharSequence) "AdditionalPhotos-Footer");
        epoxyController.add(workfileCardPhotosAdditionalFooterBindingModel_);
        if (WorkfileViewModel_PredictTotalLossKt.canPredictTotalLoss(workfilePhotosTabViewController.getWorkfileViewModel$androidApp())) {
            WorkfileCardPhotosDisclaimerTextBindingModel_ workfileCardPhotosDisclaimerTextBindingModel_ = new WorkfileCardPhotosDisclaimerTextBindingModel_();
            workfileCardPhotosDisclaimerTextBindingModel_.mo10451id((CharSequence) "DisclaimerText");
            epoxyController.add(workfileCardPhotosDisclaimerTextBindingModel_);
        } else {
            WorkfileCardPhotosBottomSpaceBindingModel_ workfileCardPhotosBottomSpaceBindingModel_ = new WorkfileCardPhotosBottomSpaceBindingModel_();
            workfileCardPhotosBottomSpaceBindingModel_.mo10419id((CharSequence) "BottomSpace");
            epoxyController.add(workfileCardPhotosBottomSpaceBindingModel_);
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.workFile.areas.photos.PhotosTabDelegate
    public void onAddPhotoClicked() {
        this.viewModel.onAddPhotoClicked();
    }

    @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.FastPhotoDelegate
    public void goToFastPhoto() {
        this.viewModel.goToFastPhoto();
    }

    @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate
    public void selectPhotoThumbnail(PhotoThumbnailViewModel thumbnail) {
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        this.viewModel.onPhotoThumbnailClicked(thumbnail);
    }

    @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardDelegate
    public void selectFromLibrary() {
        if (getNetworkService$androidApp().isDeviceOnline()) {
            this.viewModel.onSelectFromLibraryClicked();
        } else {
            this.appDialog.displayAlertBar(WorkfilePhotoCaptureControllerKt.IMPORT_PHOTO_OFFLINE_ERROR_MESSAGE, ErrorAlertType.InternetConnection.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.app.ui.viewControllers.BindingViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        this.viewModel.getState().removeObservers((LifecycleOwner) this.activity);
        this.viewModel.getEvents().removeObservers((LifecycleOwner) this.activity);
        EpoxyRecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        ((WorkfileTabPhotosBinding) getBinding()).setDelegate(null);
        ((WorkfileTabPhotosBinding) getBinding()).setModel(null);
        super.onDispose();
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabBindingViewController, androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        owner.getLifecycle().removeObserver(this);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        super.onDeactivated();
        this.keyboardManager.hideKeyboard();
    }

    private final void showImagePicker(boolean scrollToBottom) {
        try {
            WorkfilePhotoCaptureController workfilePhotoCaptureController = this.photoCaptureController;
            if (workfilePhotoCaptureController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
                workfilePhotoCaptureController = null;
            }
            workfilePhotoCaptureController.startSession(new WorkfilePhotoCaptureContext(PhotoCaptureSource.Library, null, null, null, null, false, false, false, false, null, null, null, "Additional Library Photos", null, scrollToBottom, false, false, 110590, null));
        } catch (Exception e) {
            this.appDialog.displayError(e, "Failed to add photo from library");
            String localizedMessage = e.getLocalizedMessage();
            if (localizedMessage != null) {
                this.analyticsService.mo11315track(new ErrorUnableToAddPhoto(localizedMessage));
            }
        }
    }

    private final void showCamera(LaunchCamera event) {
        IPermissionManager iPermissionManager = this.permissionManager;
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        if (iPermissionManager.isNeverAskAgainPermission("android.permission.CAMERA", activity)) {
            this.appDialog.displayAlertBar(AppPermissions.Camera.CAMERA_PERMISSION_ERROR, AppPermissions.Camera.CAMERA_PERMISSION_ERROR_TITLE);
            return;
        }
        try {
            boolean zIsFusionAIPhotoFeatureEnabled = FusionAIUtil.isFusionAIPhotoFeatureEnabled(getClientFeatureService$androidApp());
            WorkfilePhotoCaptureContext workfilePhotoCaptureContext = new WorkfilePhotoCaptureContext(null, null, event.getViewModel().getType().getClassificationType(), zIsFusionAIPhotoFeatureEnabled ? CameraType.FusionAI : CameraType.Normal, event.getViewModel().getType() instanceof PhotoThumbnailType.Additional ? CameraMode.AI : CameraMode.Manual, false, event.isMultiShot(), event.isMultiShot(), false, null, event.getViewModel().getLabel(), null, event.getViewModel().getType() instanceof PhotoThumbnailType.Additional ? "Add Photos Button" : event.getViewModel().getLabel(), event.getViewModel().getType() instanceof PhotoThumbnailType.Additional ? WorkfilePhotoCaptureContextOrigin.PhotosTabAdditional : WorkfilePhotoCaptureContextOrigin.PhotosTabPlaceHolder, event.getScrollToBottom(), false, false, 101155, null);
            WorkfilePhotoCaptureController workfilePhotoCaptureController = this.photoCaptureController;
            if (workfilePhotoCaptureController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
                workfilePhotoCaptureController = null;
            }
            workfilePhotoCaptureController.startSession(workfilePhotoCaptureContext);
        } catch (Exception e) {
            this.appDialog.displayError(e, "Failed to add photo from camera", null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    WorkfilePhotosTabViewController.showCamera$lambda$0(this.f$0, dialogInterface);
                }
            });
        }
    }

    static final void showCamera$lambda$0(WorkfilePhotosTabViewController workfilePhotosTabViewController, DialogInterface dialogInterface) {
        WorkfilePhotoCaptureController workfilePhotoCaptureController = workfilePhotosTabViewController.photoCaptureController;
        if (workfilePhotoCaptureController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
            workfilePhotoCaptureController = null;
        }
        workfilePhotoCaptureController.endSessionByCancellation();
    }

    static /* synthetic */ void endPhotoCapture$default(WorkfilePhotosTabViewController workfilePhotosTabViewController, PhotoCaptureStatus photoCaptureStatus, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        workfilePhotosTabViewController.endPhotoCapture(photoCaptureStatus, z);
    }

    private final void endPhotoCapture(PhotoCaptureStatus status, boolean scrollToBottom) {
        if (status instanceof PhotoCaptureStatus.NewPhoto) {
            this.viewModel.refreshState();
            if (scrollToBottom) {
                scrollToBottom();
                return;
            }
            return;
        }
        if (status instanceof PhotoCaptureStatus.RetakePhoto) {
            this.viewModel.refreshState();
            if (scrollToBottom) {
                scrollToBottom();
                return;
            }
            return;
        }
        if (!(status instanceof PhotoCaptureStatus.CancelCapture)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabSelected(TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.viewModel.onSharingTypeChanged(selectedSharingType(tab));
    }

    private final PhotoSharingViewType selectedSharingType(TabLayout.Tab tab) {
        WorkfilePhotosModel value = this.viewModel.getState().getValue();
        List<PhotoSharingViewType> supportedSharingTypes = value != null ? value.getSupportedSharingTypes() : null;
        Intrinsics.checkNotNull(supportedSharingTypes);
        return supportedSharingTypes.get(tab.getPosition());
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController$showPhotoViewer$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfilePhotosTabViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController$showPhotoViewer$1", f = "WorkfilePhotosTabViewController.kt", i = {}, l = {431}, m = "invokeSuspend", n = {}, nl = {432}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ViewPhoto $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ViewPhoto viewPhoto, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$event = viewPhoto;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotosTabViewController.this.new AnonymousClass1(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = BuildersKt.withContext(WorkfilePhotosTabViewController.this.getDispatcher$androidApp().mo11513default(), new WorkfilePhotosTabViewController$showPhotoViewer$1$result$1(WorkfilePhotosTabViewController.this, this.$event, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                WorkfilePhotosTabViewController.this.onPhotoViewerDismissed((PhotoViewerDialogResult) obj);
            } catch (Exception e) {
                WorkfilePhotosTabViewController.this.appDialog.displayError(e, "Failed displaying Photo Viewer");
            }
            return Unit.INSTANCE;
        }
    }

    private final void showPhotoViewer(ViewPhoto event) {
        BuildersKt__Builders_commonKt.launch$default(this, getDispatcher$androidApp().main(), null, new AnonymousClass1(event, null), 2, null);
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.controller.IPhotoViewerDelegate
    public void onPhotoViewerDismissed(PhotoViewerDialogResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof PhotoViewerResult) {
            this.viewModel.refreshState();
        } else if (!(result instanceof PhotoViewerCancelled)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.cccis.cccone.views.workFile.menu.addPhoto.AddPhotoFromMenuDelegate
    public void onPhotoCapturedFromMenu(WorkfileTabItemIdentifier sourceTabId) {
        Intrinsics.checkNotNullParameter(sourceTabId, "sourceTabId");
        this.viewModel.refreshState();
        if (!getSharedPref$androidApp().isAddPhotoCancelled()) {
            scrollToBottom();
        }
        getSharedPref$androidApp().clearCancelAddPhoto();
    }

    private final void start360PhotoIntro() {
        if (FusionAIUtil.isFusionAIPhotoFeatureEnabled(getClientFeatureService$androidApp())) {
            startFastPhotoWithFusionAI();
        } else {
            if (this.isFastPhotoIntroStarted) {
                return;
            }
            TActivity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            FastPhotoIntroActivityKt.startFastPhotoIntroActivity(activity, getWorkfileId());
            this.isFastPhotoIntroStarted = true;
        }
    }

    private final void startFastPhotoWithFusionAI() {
        IPermissionManager iPermissionManager = this.permissionManager;
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        if (iPermissionManager.isNeverAskAgainPermission("android.permission.CAMERA", activity)) {
            this.appDialog.displayAlertBar(AppPermissions.Camera.CAMERA_PERMISSION_ERROR, AppPermissions.Camera.CAMERA_PERMISSION_ERROR_TITLE);
            return;
        }
        try {
            WorkfilePhotoCaptureController workfilePhotoCaptureController = this.photoCaptureController;
            if (workfilePhotoCaptureController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
                workfilePhotoCaptureController = null;
            }
            workfilePhotoCaptureController.startSession(new FastPhotoCaptureContext(CameraType.FusionAI));
            this.analyticsService.mo11316track(LaunchedFromFastPhoto.INSTANCE);
        } catch (Exception e) {
            this.appDialog.displayError(e, "Failed to add photo from camera", null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    WorkfilePhotosTabViewController.startFastPhotoWithFusionAI$lambda$0(this.f$0, dialogInterface);
                }
            });
        }
    }

    static final void startFastPhotoWithFusionAI$lambda$0(WorkfilePhotosTabViewController workfilePhotosTabViewController, DialogInterface dialogInterface) {
        WorkfilePhotoCaptureController workfilePhotoCaptureController = workfilePhotosTabViewController.photoCaptureController;
        if (workfilePhotoCaptureController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
            workfilePhotoCaptureController = null;
        }
        workfilePhotoCaptureController.endSessionByCancellation();
    }

    private final void start360PhotoCapture() {
        IPermissionManager iPermissionManager = this.permissionManager;
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        if (iPermissionManager.isNeverAskAgainPermission("android.permission.CAMERA", activity)) {
            this.appDialog.displayAlertBar(AppPermissions.Camera.CAMERA_PERMISSION_ERROR, AppPermissions.Camera.CAMERA_PERMISSION_ERROR_TITLE);
            return;
        }
        try {
            WorkfilePhotoCaptureController workfilePhotoCaptureController = this.photoCaptureController;
            if (workfilePhotoCaptureController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
                workfilePhotoCaptureController = null;
            }
            workfilePhotoCaptureController.startSession(new FastPhotoCaptureContext(CameraType.FastPhoto));
            this.analyticsService.mo11316track(LaunchedFromFastPhoto.INSTANCE);
        } catch (Exception e) {
            this.appDialog.displayError(e, "Failed to add photo from camera", null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController$$ExternalSyntheticLambda6
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    WorkfilePhotosTabViewController.start360PhotoCapture$lambda$0(this.f$0, dialogInterface);
                }
            });
        }
    }

    static final void start360PhotoCapture$lambda$0(WorkfilePhotosTabViewController workfilePhotosTabViewController, DialogInterface dialogInterface) {
        WorkfilePhotoCaptureController workfilePhotoCaptureController = workfilePhotosTabViewController.photoCaptureController;
        if (workfilePhotoCaptureController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
            workfilePhotoCaptureController = null;
        }
        workfilePhotoCaptureController.endSessionByCancellation();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 41001) {
            if (resultCode == -1) {
                start360PhotoCapture();
            }
            this.isFastPhotoIntroStarted = false;
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    private final void scrollToBottom() {
        final RecyclerView.Adapter adapter;
        final EpoxyRecyclerView recyclerView = getRecyclerView();
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        recyclerView.post(new Runnable() { // from class: com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                WorkfilePhotosTabViewController.scrollToBottom$lambda$0$0$0(recyclerView, adapter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToBottom$lambda$0$0$0(EpoxyRecyclerView epoxyRecyclerView, RecyclerView.Adapter adapter) {
        epoxyRecyclerView.scrollToPosition(adapter.getItemCount() - 1);
    }

    public final void disableAllViews() {
        ConstraintLayout constraintLayoutRootView = rootView();
        constraintLayoutRootView.setClickable(false);
        constraintLayoutRootView.setEnabled(false);
        ViewUtil.forEachSubView(constraintLayoutRootView, new Action1() { // from class: com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController$$ExternalSyntheticLambda1
            @Override // com.cccis.framework.core.common.objectmodel.Action1
            public final void invoke(Object obj) {
                WorkfilePhotosTabViewController.disableAllViews$lambda$0((View) obj);
            }
        });
    }

    static final void disableAllViews$lambda$0(View view) {
        view.setClickable(false);
        view.setFocusable(false);
    }
}
