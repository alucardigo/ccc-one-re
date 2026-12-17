package com.cccis.cccone.views.workFile.areas.overview;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyItemSpacingDecorator;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.cccis.cccone.OverviewContactCardBindingModel_;
import com.cccis.cccone.OverviewInsuranceCardBindingModel_;
import com.cccis.cccone.OverviewPrimaryContactCardBindingModel_;
import com.cccis.cccone.OverviewQuickchatCardBindingModel_;
import com.cccis.cccone.R;
import com.cccis.cccone.WorkfileCardVehicleBindingModel_;
import com.cccis.cccone.WorkfileTabBottomSpaceBindingModel_;
import com.cccis.cccone.app.camera.fusionai.FusionAIUtil;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.databinding.WorkfileTabOverviewBinding;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.Claim;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.cxpQuickChat.QuickChatResult;
import com.cccis.cccone.services.workfile.QuickChatError;
import com.cccis.cccone.tools.Launcher;
import com.cccis.cccone.views.workFile.IWorkfileAreaViewController;
import com.cccis.cccone.views.workFile.WorkfileTabItemIdentifier;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabBindingViewController;
import com.cccis.cccone.views.workFile.areas.overview.analytics.OverviewContactDetail;
import com.cccis.cccone.views.workFile.areas.overview.analytics.OverviewQuickChatLaunched;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardDelegate;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardViewModel;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardViewModelKt;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewInsuranceDetailsViewModel;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewInsuranceViewModel;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewInsuranceViewModelKt;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewPrimaryContactViewModel;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewQuickChatViewModel;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.QuickChatDelegate;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.WorkfileOverviewViewModel;
import com.cccis.cccone.views.workFile.areas.photos.PhotosTabDelegate;
import com.cccis.cccone.views.workFile.areas.photos.analytics.LaunchedFromOverviewTabAddButton;
import com.cccis.cccone.views.workFile.areas.photos.analytics.LaunchedFromOverviewTabPlaceholder;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType;
import com.cccis.cccone.views.workFile.menu.addPhoto.AddPhotoFromMenuDelegate;
import com.cccis.cccone.views.workFile.photoCapture.CameraMode;
import com.cccis.cccone.views.workFile.photoCapture.CameraType;
import com.cccis.cccone.views.workFile.photoCapture.IPhotoCaptureControllerFactory;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureStatus;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContextOrigin;
import com.cccis.cccone.views.workFile.photoCapture.controller.IPhotoCaptureDelegate;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController;
import com.cccis.cccone.views.workFile.photoViewer.controller.IPhotoViewerDelegate;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerCancelled;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerDialogResult;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerLauncher;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerResult;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModelKt;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.common.objectmodel.Function1;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.firebase.messaging.Constants;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;

/* JADX INFO: compiled from: WorkfileOverviewViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¨\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000fB\u001f\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010f\u001a\u00020gH\u0014J\b\u0010h\u001a\u00020gH\u0014J\b\u0010i\u001a\u00020gH\u0016J\u0010\u0010j\u001a\u00020g2\u0006\u0010k\u001a\u00020lH\u0016J\r\u0010m\u001a\u00020gH\u0000¢\u0006\u0002\bnJ\u0010\u0010o\u001a\u00020g2\u0006\u0010p\u001a\u00020\u0003H\u0002J\b\u0010q\u001a\u00020gH\u0014J\u0010\u0010r\u001a\u00020g2\u0006\u0010s\u001a\u00020tH\u0016J\u0010\u0010u\u001a\u00020g2\u0006\u0010v\u001a\u00020wH\u0016J\u0010\u0010x\u001a\u00020g2\u0006\u0010y\u001a\u00020zH\u0016J\u0010\u0010{\u001a\u00020g2\u0006\u0010|\u001a\u00020zH\u0016J\u0010\u0010}\u001a\u00020g2\u0006\u0010~\u001a\u00020\u007fH\u0016J\u0014\u0010\u0080\u0001\u001a\u00030\u0081\u00012\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001H\u0002J\u0011\u0010\u0084\u0001\u001a\u00020g2\u0006\u0010~\u001a\u00020\u007fH\u0002J\u0013\u0010\u0085\u0001\u001a\u00020g2\b\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0016J\u001c\u0010\u0088\u0001\u001a\u00020g2\u0007\u0010v\u001a\u00030\u0089\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001H\u0002J\u0012\u0010\u008c\u0001\u001a\u00020g2\u0007\u0010v\u001a\u00030\u008d\u0001H\u0002J\u000f\u0010\u008e\u0001\u001a\u00020\u0003H\u0000¢\u0006\u0003\b\u008f\u0001J\u0012\u0010\u0090\u0001\u001a\u00020g2\u0007\u0010\u0091\u0001\u001a\u00020cH\u0016J\t\u0010\u0092\u0001\u001a\u00020gH\u0016J\u0010\u0010\u0093\u0001\u001a\u00020gH\u0082@¢\u0006\u0003\u0010\u0094\u0001J\u0013\u0010\u0095\u0001\u001a\u00020g2\b\u0010\u0096\u0001\u001a\u00030\u0097\u0001H\u0002J\t\u0010\u0098\u0001\u001a\u00020gH\u0002R\u001e\u0010\u0017\u001a\u00020\u00188\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00030\u001e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001e\u00100\u001a\u0002018\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u00106\u001a\u0002078\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010<\u001a\u00020=8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001e\u0010B\u001a\u00020C8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001e\u0010H\u001a\u00020I8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001e\u0010N\u001a\u00020O8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001b\u0010T\u001a\u00020U8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bV\u0010WR\u000e\u0010Z\u001a\u00020[X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020]X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010^\u001a\u00020_X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b`\u0010aR\u0014\u0010b\u001a\u00020cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bd\u0010e¨\u0006\u0099\u0001"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/WorkfileOverviewViewController;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabBindingViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/WorkfileOverviewViewModel;", "Lcom/cccis/cccone/databinding/WorkfileTabOverviewBinding;", "Lcom/cccis/cccone/views/workFile/IWorkfileAreaViewController;", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/ContactCardDelegate;", "Lcom/cccis/cccone/views/workFile/menu/addPhoto/AddPhotoFromMenuDelegate;", "Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailDelegate;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/IPhotoCaptureDelegate;", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/IPhotoViewerDelegate;", "Lcom/cccis/cccone/views/workFile/areas/photos/PhotosTabDelegate;", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/QuickChatDelegate;", "Lorg/koin/core/component/KoinComponent;", "activity", "workfileId", "", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;JLcom/cccis/framework/ui/android/INavigationController;)V", "workFileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getWorkFileViewModel$androidApp", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "setWorkFileViewModel$androidApp", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "viewModelProducer", "Lcom/cccis/framework/core/common/objectmodel/Function1;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "getViewModelProducer$androidApp", "()Lcom/cccis/framework/core/common/objectmodel/Function1;", "setViewModelProducer$androidApp", "(Lcom/cccis/framework/core/common/objectmodel/Function1;)V", "launcher", "Lcom/cccis/cccone/tools/Launcher;", "getLauncher$androidApp", "()Lcom/cccis/cccone/tools/Launcher;", "setLauncher$androidApp", "(Lcom/cccis/cccone/tools/Launcher;)V", "loader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "getLoader$androidApp", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "setLoader$androidApp", "(Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "attachmentResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "getAttachmentResolver$androidApp", "()Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "setAttachmentResolver$androidApp", "(Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;)V", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "getAuthorizationService$androidApp", "()Lcom/cccis/cccone/services/authorization/AuthorizationService;", "setAuthorizationService$androidApp", "(Lcom/cccis/cccone/services/authorization/AuthorizationService;)V", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "getClientFeatureService$androidApp", "()Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "setClientFeatureService$androidApp", "(Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "dispatcher", "Lcom/cccis/framework/core/android/async/Dispatcher;", "getDispatcher$androidApp", "()Lcom/cccis/framework/core/android/async/Dispatcher;", "setDispatcher$androidApp", "(Lcom/cccis/framework/core/android/async/Dispatcher;)V", "photoCaptureControllerFactory", "Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "getPhotoCaptureControllerFactory$androidApp", "()Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "setPhotoCaptureControllerFactory$androidApp", "(Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;)V", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "getWorkfileRepository$androidApp", "()Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "setWorkfileRepository$androidApp", "(Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "recyclerView", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "getRecyclerView", "()Lcom/airbnb/epoxy/EpoxyRecyclerView;", "recyclerView$delegate", "Lkotlin/Lazy;", "photoCaptureController", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;", "photoViewerLauncher", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/PhotoViewerLauncher;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "tabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "getTabId", "()Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "run", "", "onActivated", "onAddPhotoClicked", "onPhotoCaptureSessionEnded", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus;", "refreshView", "refreshView$androidApp", "buildCards", "viewModel", "onDispose", "onDestroy", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onCardMenuClicked", "model", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "onEmailClicked", HintConstants.AUTOFILL_HINT_EMAIL_ADDRESS, "", "onPhoneClicked", "dialablePhoneNumber", "selectPhotoThumbnail", "thumbnail", "Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "showCamera", "", "captureContext", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;", "showPhotoViewer", "onPhotoViewerDismissed", "result", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/PhotoViewerDialogResult;", "showContactDetails", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/ContactCardViewModel;", "claim", "Lcom/cccis/cccone/domainobjects/Claim;", "showInsuranceDetails", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewInsuranceViewModel;", "invokeViewModelFactory", "invokeViewModelFactory$androidApp", "onPhotoCapturedFromMenu", "sourceTabId", "onQuickChatClicked", "tryLaunchQuickChatLink", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleQuickChatError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "showQuickChatPermissionPrompt", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileOverviewViewController extends WorkfileTabBindingViewController<BaseActivity, WorkfileOverviewViewModel, WorkfileTabOverviewBinding> implements IWorkfileAreaViewController, ContactCardDelegate, AddPhotoFromMenuDelegate, ThumbnailDelegate, CoroutineScope, DefaultLifecycleObserver, IPhotoCaptureDelegate, IPhotoViewerDelegate, PhotosTabDelegate, QuickChatDelegate, KoinComponent {
    public static final int $stable = 8;

    @Inject
    public AttachmentResourceResolver attachmentResolver;

    @Inject
    public AuthorizationService authorizationService;

    @Inject
    public IClientFeatureService clientFeatureService;
    private final CoroutineContext coroutineContext;

    @Inject
    public Dispatcher dispatcher;

    @Inject
    public Launcher launcher;

    @Inject
    public ImageLoader loader;
    private WorkfilePhotoCaptureController photoCaptureController;

    @Inject
    public IPhotoCaptureControllerFactory photoCaptureControllerFactory;
    private PhotoViewerLauncher photoViewerLauncher;

    /* JADX INFO: renamed from: recyclerView$delegate, reason: from kotlin metadata */
    private final Lazy recyclerView;
    private final WorkfileTabItemIdentifier tabId;

    @Inject
    public Function1<WorkFile, WorkfileOverviewViewModel> viewModelProducer;

    @Inject
    public WorkfileViewModel workFileViewModel;

    @Inject
    public IWorkfileRepository workfileRepository;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController$tryLaunchQuickChatLink$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileOverviewViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController", f = "WorkfileOverviewViewController.kt", i = {0, 0, 0, 0, 0, 0}, l = {334}, m = "tryLaunchQuickChatLink", n = {"$this$letUsing$iv", "disposable$iv$iv", "loadingVC", "$i$f$letUsing", "$i$f$using", "$i$a$-letUsing-WorkfileOverviewViewController$tryLaunchQuickChatLink$2"}, nl = {336}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2"}, v = 2)
    static final class C11701 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11701(Continuation<? super C11701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileOverviewViewController.this.tryLaunchQuickChatLink(this);
        }
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileOverviewViewController(BaseActivity activity, long j, INavigationController navigator) {
        super(activity, navigator, j, R.layout.workfile_tab_overview);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        this.recyclerView = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileOverviewViewController.recyclerView_delegate$lambda$0(this.f$0);
            }
        });
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.tabId = WorkfileTabItemIdentifier.Overview;
        this.title = getTabId().title();
        setBackIndicatorDrawable(ResourcesCompat.getDrawable(activity.getResources(), com.cccis.framework.ui.R.drawable.ic_close_white_22dp, null));
        setScreenName(ScreenNames.SCREEN_NAME_WORKFILE_OVERVIEW);
    }

    public final WorkfileViewModel getWorkFileViewModel$androidApp() {
        WorkfileViewModel workfileViewModel = this.workFileViewModel;
        if (workfileViewModel != null) {
            return workfileViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workFileViewModel");
        return null;
    }

    public final void setWorkFileViewModel$androidApp(WorkfileViewModel workfileViewModel) {
        Intrinsics.checkNotNullParameter(workfileViewModel, "<set-?>");
        this.workFileViewModel = workfileViewModel;
    }

    public final Function1<WorkFile, WorkfileOverviewViewModel> getViewModelProducer$androidApp() {
        Function1<WorkFile, WorkfileOverviewViewModel> function1 = this.viewModelProducer;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelProducer");
        return null;
    }

    public final void setViewModelProducer$androidApp(Function1<WorkFile, WorkfileOverviewViewModel> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.viewModelProducer = function1;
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

    public final IWorkfileRepository getWorkfileRepository$androidApp() {
        IWorkfileRepository iWorkfileRepository = this.workfileRepository;
        if (iWorkfileRepository != null) {
            return iWorkfileRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileRepository");
        return null;
    }

    public final void setWorkfileRepository$androidApp(IWorkfileRepository iWorkfileRepository) {
        Intrinsics.checkNotNullParameter(iWorkfileRepository, "<set-?>");
        this.workfileRepository = iWorkfileRepository;
    }

    static final EpoxyRecyclerView recyclerView_delegate$lambda$0(WorkfileOverviewViewController workfileOverviewViewController) {
        return (EpoxyRecyclerView) workfileOverviewViewController.view.findViewById(R.id.recyclerView);
    }

    public final EpoxyRecyclerView getRecyclerView() {
        Object value = this.recyclerView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EpoxyRecyclerView) value;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public CoroutineContext getJob() {
        return this.coroutineContext;
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileAreaViewController
    public WorkfileTabItemIdentifier getTabId() {
        return this.tabId;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        getRecyclerView().addItemDecoration(new EpoxyItemSpacingDecorator(((BaseActivity) this.activity).getResources().getDimensionPixelSize(R.dimen.card_view_list_item_spacing)));
        WorkfileOverviewViewController workfileOverviewViewController = this;
        WorkfilePhotoCaptureController workfilePhotoCaptureControllerCreateInstance = getPhotoCaptureControllerFactory$androidApp().createInstance(workfileOverviewViewController, this);
        this.photoCaptureController = workfilePhotoCaptureControllerCreateInstance;
        PhotoViewerLauncher photoViewerLauncher = null;
        if (workfilePhotoCaptureControllerCreateInstance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
            workfilePhotoCaptureControllerCreateInstance = null;
        }
        workfilePhotoCaptureControllerCreateInstance.execute();
        WorkfilePhotoCaptureController workfilePhotoCaptureController = this.photoCaptureController;
        if (workfilePhotoCaptureController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
            workfilePhotoCaptureController = null;
        }
        addViewController(workfilePhotoCaptureController);
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        PhotoViewerLauncher photoViewerLauncher2 = new PhotoViewerLauncher(workfileOverviewViewController, (BaseActivity) activity, this);
        this.photoViewerLauncher = photoViewerLauncher2;
        photoViewerLauncher2.execute();
        PhotoViewerLauncher photoViewerLauncher3 = this.photoViewerLauncher;
        if (photoViewerLauncher3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoViewerLauncher");
        } else {
            photoViewerLauncher = photoViewerLauncher3;
        }
        addViewController(photoViewerLauncher);
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabBindingViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        buildCards(invokeViewModelFactory$androidApp());
    }

    @Override // com.cccis.cccone.views.workFile.areas.photos.PhotosTabDelegate
    public void onAddPhotoClicked() {
        CameraType cameraType;
        if (FusionAIUtil.isFusionAIPhotoFeatureEnabled(getClientFeatureService$androidApp())) {
            cameraType = CameraType.FusionAI;
        } else {
            cameraType = CameraType.Normal;
        }
        if (showCamera(new WorkfilePhotoCaptureContext(null, null, null, cameraType, CameraMode.AI, false, true, true, false, null, null, null, String.valueOf(WorkfilePhotoCaptureContextOrigin.OverviewTab), WorkfilePhotoCaptureContextOrigin.OverviewTab, false, false, false, 118567, null))) {
            this.analyticsService.mo11316track(LaunchedFromOverviewTabAddButton.INSTANCE);
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.IPhotoCaptureDelegate
    public void onPhotoCaptureSessionEnded(PhotoCaptureStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        buildCards(invokeViewModelFactory$androidApp());
    }

    public final void refreshView$androidApp() {
        if (this.isPreExecuted) {
            buildCards(invokeViewModelFactory$androidApp());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void buildCards(final WorkfileOverviewViewModel viewModel) {
        ((WorkfileTabOverviewBinding) getBinding()).setViewModel(viewModel);
        ((WorkfileTabOverviewBinding) getBinding()).setDelegate(this);
        getRecyclerView().withModels(new kotlin.jvm.functions.Function1() { // from class: com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileOverviewViewController.buildCards$lambda$0(this.f$0, viewModel, (EpoxyController) obj);
            }
        });
    }

    static final Unit buildCards$lambda$0(WorkfileOverviewViewController workfileOverviewViewController, WorkfileOverviewViewModel workfileOverviewViewModel, EpoxyController withModels) {
        Intrinsics.checkNotNullParameter(withModels, "$this$withModels");
        if (!workfileOverviewViewController.getWorkFileViewModel$androidApp().getIsTechnician() && workfileOverviewViewModel.getHasQuickChat()) {
            OverviewQuickchatCardBindingModel_ overviewQuickchatCardBindingModel_ = new OverviewQuickchatCardBindingModel_();
            OverviewQuickchatCardBindingModel_ overviewQuickchatCardBindingModel_2 = overviewQuickchatCardBindingModel_;
            overviewQuickchatCardBindingModel_2.mo10355id((CharSequence) "wf-quick-chat-card");
            overviewQuickchatCardBindingModel_2.viewModel(workfileOverviewViewModel.getQuickChat());
            overviewQuickchatCardBindingModel_2.delegate((QuickChatDelegate) workfileOverviewViewController);
            withModels.add(overviewQuickchatCardBindingModel_);
        }
        EpoxyController epoxyController = withModels;
        WorkfileCardVehicleBindingModel_ workfileCardVehicleBindingModel_ = new WorkfileCardVehicleBindingModel_();
        WorkfileCardVehicleBindingModel_ workfileCardVehicleBindingModel_2 = workfileCardVehicleBindingModel_;
        workfileCardVehicleBindingModel_2.mo10491id((CharSequence) "wf-vehicle-card");
        workfileCardVehicleBindingModel_2.viewModel(workfileOverviewViewModel.getVehicle());
        workfileCardVehicleBindingModel_2.loader(workfileOverviewViewController.getLoader$androidApp());
        workfileCardVehicleBindingModel_2.resolver(workfileOverviewViewController.getAttachmentResolver$androidApp());
        workfileCardVehicleBindingModel_2.delegate((ThumbnailDelegate) workfileOverviewViewController);
        epoxyController.add(workfileCardVehicleBindingModel_);
        OverviewPrimaryContactCardBindingModel_ overviewPrimaryContactCardBindingModel_ = new OverviewPrimaryContactCardBindingModel_();
        OverviewPrimaryContactCardBindingModel_ overviewPrimaryContactCardBindingModel_2 = overviewPrimaryContactCardBindingModel_;
        overviewPrimaryContactCardBindingModel_2.mo10347id((CharSequence) "wf-owner-card");
        overviewPrimaryContactCardBindingModel_2.viewModel(workfileOverviewViewModel.getPrimaryContact());
        WorkfileOverviewViewController workfileOverviewViewController2 = workfileOverviewViewController;
        overviewPrimaryContactCardBindingModel_2.delegate((ContactCardDelegate) workfileOverviewViewController2);
        epoxyController.add(overviewPrimaryContactCardBindingModel_);
        OverviewInsuranceCardBindingModel_ overviewInsuranceCardBindingModel_ = new OverviewInsuranceCardBindingModel_();
        OverviewInsuranceCardBindingModel_ overviewInsuranceCardBindingModel_2 = overviewInsuranceCardBindingModel_;
        overviewInsuranceCardBindingModel_2.mo10339id((CharSequence) "wf-insurance-card");
        overviewInsuranceCardBindingModel_2.viewModel(workfileOverviewViewModel.getInsurance());
        overviewInsuranceCardBindingModel_2.delegate((ContactCardDelegate) workfileOverviewViewController2);
        epoxyController.add(overviewInsuranceCardBindingModel_);
        for (ContactCardViewModel contactCardViewModel : workfileOverviewViewModel.getAdditionalContacts()) {
            OverviewContactCardBindingModel_ overviewContactCardBindingModel_ = new OverviewContactCardBindingModel_();
            OverviewContactCardBindingModel_ overviewContactCardBindingModel_2 = overviewContactCardBindingModel_;
            overviewContactCardBindingModel_2.mo10331id((CharSequence) ("wf-contact-card-" + contactCardViewModel.getId()));
            overviewContactCardBindingModel_2.viewModel(contactCardViewModel);
            overviewContactCardBindingModel_2.delegate((ContactCardDelegate) workfileOverviewViewController2);
            epoxyController.add(overviewContactCardBindingModel_);
        }
        WorkfileTabBottomSpaceBindingModel_ workfileTabBottomSpaceBindingModel_ = new WorkfileTabBottomSpaceBindingModel_();
        workfileTabBottomSpaceBindingModel_.mo10555id((CharSequence) "wf-overview-bottom");
        epoxyController.add(workfileTabBottomSpaceBindingModel_);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.BindingViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        getRecyclerView().setAdapter(null);
        super.onDispose();
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabBindingViewController, androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        JobKt__JobKt.cancel$default(getJob(), (CancellationException) null, 1, (Object) null);
        owner.getLifecycle().removeObserver(this);
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleDelegate
    public void onCardMenuClicked(WorkfileCardTitleViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof OverviewInsuranceViewModel) {
            showInsuranceDetails((OverviewInsuranceViewModel) model);
            return;
        }
        if (model instanceof OverviewPrimaryContactViewModel) {
            Claim claimInfo = getWorkFileViewModel$androidApp().getWorkfile().claimInfo;
            Intrinsics.checkNotNullExpressionValue(claimInfo, "claimInfo");
            showContactDetails((ContactCardViewModel) model, claimInfo);
        } else if (model instanceof ContactCardViewModel) {
            Claim claimInfo2 = getWorkFileViewModel$androidApp().getWorkfile().claimInfo;
            Intrinsics.checkNotNullExpressionValue(claimInfo2, "claimInfo");
            showContactDetails((ContactCardViewModel) model, claimInfo2);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardDelegate
    public void onEmailClicked(String emailAddress) {
        Intrinsics.checkNotNullParameter(emailAddress, "emailAddress");
        getLauncher$androidApp().launchEmail(emailAddress, "", "", EventNames.Source.TILE);
    }

    @Override // com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardDelegate
    public void onPhoneClicked(String dialablePhoneNumber) {
        Intrinsics.checkNotNullParameter(dialablePhoneNumber, "dialablePhoneNumber");
        if (dialablePhoneNumber.length() > 0) {
            getLauncher$androidApp().launchDialer(dialablePhoneNumber, EventNames.Source.TILE);
        }
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate
    public void selectPhotoThumbnail(ThumbnailViewModel thumbnail) {
        CameraType cameraType;
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        if (thumbnail.getCanCaptureNewPhoto()) {
            boolean z = thumbnail.getType() instanceof PhotoThumbnailType.PrimaryPhoto;
            if (FusionAIUtil.isFusionAIPhotoFeatureEnabled(getClientFeatureService$androidApp())) {
                cameraType = CameraType.FusionAI;
            } else {
                cameraType = CameraType.Normal;
            }
            AttachmentClassificationType classificationType = thumbnail.getType().getClassificationType();
            showCamera(new WorkfilePhotoCaptureContext(null, null, classificationType, cameraType, null, false, false, false, false, null, null, Boolean.valueOf(z), ThumbnailViewModelKt.toAnalyticsLabel(thumbnail), WorkfilePhotoCaptureContextOrigin.PhotoCard, false, false, false, 116723, null));
            this.analyticsService.mo11316track(LaunchedFromOverviewTabPlaceholder.INSTANCE);
            return;
        }
        showPhotoViewer(thumbnail);
    }

    private final boolean showCamera(WorkfilePhotoCaptureContext captureContext) {
        IPermissionManager iPermissionManager = this.permissionManager;
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        if (iPermissionManager.isNeverAskAgainPermission("android.permission.CAMERA", activity)) {
            this.appDialog.displayAlertBar(AppPermissions.Camera.CAMERA_PERMISSION_ERROR, AppPermissions.Camera.CAMERA_PERMISSION_ERROR_TITLE);
            return false;
        }
        try {
            WorkfilePhotoCaptureController workfilePhotoCaptureController = this.photoCaptureController;
            if (workfilePhotoCaptureController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
                workfilePhotoCaptureController = null;
            }
            workfilePhotoCaptureController.startSession(captureContext);
            return true;
        } catch (Exception e) {
            this.appDialog.displayError(e, "Failed to add photo from camera", null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    WorkfileOverviewViewController.showCamera$lambda$0(this.f$0, dialogInterface);
                }
            });
            return false;
        }
    }

    static final void showCamera$lambda$0(WorkfileOverviewViewController workfileOverviewViewController, DialogInterface dialogInterface) {
        WorkfilePhotoCaptureController workfilePhotoCaptureController = workfileOverviewViewController.photoCaptureController;
        if (workfilePhotoCaptureController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
            workfilePhotoCaptureController = null;
        }
        workfilePhotoCaptureController.endSessionByCancellation();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController$showPhotoViewer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileOverviewViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController$showPhotoViewer$1", f = "WorkfileOverviewViewController.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, nl = {282}, s = {}, v = 2)
    static final class C11691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ThumbnailViewModel $thumbnail;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11691(ThumbnailViewModel thumbnailViewModel, Continuation<? super C11691> continuation) {
            super(2, continuation);
            this.$thumbnail = thumbnailViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileOverviewViewController.this.new C11691(this.$thumbnail, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = BuildersKt.withContext(WorkfileOverviewViewController.this.getDispatcher$androidApp().mo11513default(), new WorkfileOverviewViewController$showPhotoViewer$1$result$1(WorkfileOverviewViewController.this, this.$thumbnail, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                WorkfileOverviewViewController.this.onPhotoViewerDismissed((PhotoViewerDialogResult) obj);
            } catch (Exception e) {
                WorkfileOverviewViewController.this.appDialog.displayError(e, "Failed displaying Photo Viewer");
            }
            return Unit.INSTANCE;
        }
    }

    private final void showPhotoViewer(ThumbnailViewModel thumbnail) {
        BuildersKt__Builders_commonKt.launch$default(this, getDispatcher$androidApp().main(), null, new C11691(thumbnail, null), 2, null);
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.controller.IPhotoViewerDelegate
    public void onPhotoViewerDismissed(PhotoViewerDialogResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof PhotoViewerResult) {
            buildCards(invokeViewModelFactory$androidApp());
        } else if (!(result instanceof PhotoViewerCancelled)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    private final void showContactDetails(ContactCardViewModel model, Claim claim) {
        this.analyticsService.mo11315track(new OverviewContactDetail(model.getTitle()));
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        OverviewContactDetailsViewControllerKt.startContactDetailsActivity(activity, ContactCardViewModelKt.toContactDetails(model, getAuthorizationService$androidApp(), claim));
    }

    private final void showInsuranceDetails(OverviewInsuranceViewModel model) {
        OverviewInsuranceDetailsViewModel insuranceDetails = OverviewInsuranceViewModelKt.toInsuranceDetails(model);
        this.analyticsService.mo11315track(new OverviewContactDetail(insuranceDetails.getTitle()));
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        OverviewInsuranceDetailsViewControllerKt.startInsuranceDetailsActivity(activity, insuranceDetails);
    }

    public final WorkfileOverviewViewModel invokeViewModelFactory$androidApp() {
        WorkfileOverviewViewModel workfileOverviewViewModelInvoke = getViewModelProducer$androidApp().invoke(IWorkfileRepository.getWorkfile$default(getWorkfileRepository$androidApp(), getWorkFileViewModel$androidApp().getId(), false, 2, null));
        WorkfileOverviewViewModel workfileOverviewViewModel = workfileOverviewViewModelInvoke;
        WorkfileViewModel workFileViewModel$androidApp = getWorkFileViewModel$androidApp();
        Intrinsics.checkNotNull(workfileOverviewViewModel);
        workFileViewModel$androidApp.setOverviewViewModel(workfileOverviewViewModel);
        Intrinsics.checkNotNullExpressionValue(workfileOverviewViewModelInvoke, "also(...)");
        return workfileOverviewViewModel;
    }

    @Override // com.cccis.cccone.views.workFile.menu.addPhoto.AddPhotoFromMenuDelegate
    public void onPhotoCapturedFromMenu(WorkfileTabItemIdentifier sourceTabId) {
        Intrinsics.checkNotNullParameter(sourceTabId, "sourceTabId");
        onActivated();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController$onQuickChatClicked$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileOverviewViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController$onQuickChatClicked$1", f = "WorkfileOverviewViewController.kt", i = {}, l = {322}, m = "invokeSuspend", n = {}, nl = {323}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileOverviewViewController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WorkfileOverviewViewController.this.tryLaunchQuickChatLink(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.overview.viewModels.QuickChatDelegate
    public void onQuickChatClicked() {
        if (getWorkFileViewModel$androidApp().getCanLockEstimate()) {
            BuildersKt__Builders_commonKt.launch$default(this, getDispatcher$androidApp().main(), null, new AnonymousClass1(null), 2, null);
        } else {
            showQuickChatPermissionPrompt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0097 A[Catch: all -> 0x003f, Exception -> 0x0042, TryCatch #2 {Exception -> 0x0042, blocks: (B:12:0x003b, B:26:0x008f, B:28:0x0097, B:29:0x00a1), top: B:47:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1 A[Catch: all -> 0x003f, Exception -> 0x0042, TRY_LEAVE, TryCatch #2 {Exception -> 0x0042, blocks: (B:12:0x003b, B:26:0x008f, B:28:0x0097, B:29:0x00a1), top: B:47:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.cccis.framework.core.android.objectModel.IDisposable, int] */
    public final Object tryLaunchQuickChatLink(Continuation<? super Unit> continuation) {
        C11701 c11701;
        LoadingViewController loadingViewControllerCreate;
        LoadingViewController loadingViewController;
        Exception e;
        QuickChatResult quickChatResult;
        if (continuation instanceof C11701) {
            c11701 = (C11701) continuation;
            if ((c11701.label & Integer.MIN_VALUE) != 0) {
                c11701.label -= Integer.MIN_VALUE;
            } else {
                c11701 = new C11701(continuation);
            }
        } else {
            c11701 = new C11701(continuation);
        }
        Object obj = c11701.result;
        LoadingViewController coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = c11701.label;
        try {
            try {
                if (r2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
                    Activity activity = this.activity;
                    Intrinsics.checkNotNullExpressionValue(activity, "activity");
                    loadingViewControllerCreate = companion.create(activity, "Launching chat");
                    LoadingViewController loadingViewController2 = loadingViewControllerCreate;
                    loadingViewController2.show();
                    try {
                        OverviewQuickChatViewModel quickChat = getWorkFileViewModel$androidApp().getOverviewViewModel().getQuickChat();
                        c11701.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewControllerCreate);
                        c11701.L$1 = loadingViewControllerCreate;
                        c11701.L$2 = loadingViewController2;
                        c11701.I$0 = 0;
                        c11701.I$1 = 0;
                        c11701.I$2 = 0;
                        c11701.label = 1;
                        Object quickChatLink = quickChat.getQuickChatLink(c11701);
                        if (quickChatLink == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        loadingViewController = loadingViewController2;
                        obj = quickChatLink;
                        quickChatResult = (QuickChatResult) obj;
                        if (quickChatResult.getError() != null) {
                            handleQuickChatError(quickChatResult.getError());
                        } else {
                            this.analyticsService.mo11315track(OverviewQuickChatLaunched.INSTANCE);
                            Launcher launcher$androidApp = getLauncher$androidApp();
                            String result = quickChatResult.getResult();
                            Intrinsics.checkNotNull(result);
                            launcher$androidApp.launchWebPage(result, "");
                        }
                    } catch (Exception e2) {
                        loadingViewController = loadingViewController2;
                        e = e2;
                        handleQuickChatError(e);
                    } catch (Throwable th) {
                        th = th;
                        coroutine_suspended = loadingViewController2;
                        LoadingViewController.hide$default(coroutine_suspended, false, null, 3, null);
                        throw th;
                    }
                } else {
                    if (r2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i = c11701.I$2;
                    int i2 = c11701.I$1;
                    int i3 = c11701.I$0;
                    loadingViewController = (LoadingViewController) c11701.L$2;
                    loadingViewControllerCreate = (IDisposable) c11701.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        quickChatResult = (QuickChatResult) obj;
                        if (quickChatResult.getError() != null) {
                            handleQuickChatError(quickChatResult.getError());
                        } else {
                            this.analyticsService.mo11315track(OverviewQuickChatLaunched.INSTANCE);
                            Launcher launcher$androidApp2 = getLauncher$androidApp();
                            String result2 = quickChatResult.getResult();
                            Intrinsics.checkNotNull(result2);
                            launcher$androidApp2.launchWebPage(result2, "");
                        }
                    } catch (Exception e3) {
                        e = e3;
                        handleQuickChatError(e);
                    }
                }
                LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
                Unit unit = Unit.INSTANCE;
                loadingViewControllerCreate.dispose();
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                r2.dispose();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private final void handleQuickChatError(Throwable error) {
        if (error instanceof QuickChatError) {
            QuickChatError quickChatError = (QuickChatError) error;
            if (quickChatError.getThrowable() != null) {
                error = quickChatError.getThrowable();
            }
        }
        this.appDialog.displayError(error, null, WorkfileOverviewViewControllerKt.QUICK_CHAT_LAUNCH_ERROR_TITLE);
    }

    private final void showQuickChatPermissionPrompt() {
        String string = this.context.getString(R.string.insufficient_permission);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R.string.insufficient_permission_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = this.context.getString(R.string.insufficient_permission_name);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        SpannableString spannableString = new SpannableString(string2 + "\n\n" + string3);
        spannableString.setSpan(new StyleSpan(1), string2.length(), spannableString.length(), 33);
        this.appDialog.displayOkAlert(spannableString, string, (DialogInterface.OnClickListener) null);
    }
}
