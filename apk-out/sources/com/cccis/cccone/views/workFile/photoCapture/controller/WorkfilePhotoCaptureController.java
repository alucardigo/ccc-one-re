package com.cccis.cccone.views.workFile.photoCapture.controller;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.camera.CameraFactory;
import com.cccis.cccone.app.camera.CameraLaunchParameters;
import com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivityKt;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.p002domainobjects.PhotoCaptureSource;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.views.workFile.areas.photos.analytics.ErrorUnableToAddPhoto;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoCaptured;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoCapturedMethod;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoRetaken;
import com.cccis.cccone.views.workFile.common.SharedWorkfileViewModelUpdaterKt;
import com.cccis.cccone.views.workFile.photoCapture.API.IAttachmentProcessor;
import com.cccis.cccone.views.workFile.photoCapture.API.ProcessPhotoRequest;
import com.cccis.cccone.views.workFile.photoCapture.CaptureMethodLabel;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureSession;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureStatus;
import com.cccis.cccone.views.workFile.photoCapture.PlaceholderLabel;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.framework.ScopedViewController;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfileKMPSyncUtil;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.cccone.xrfmobile.app.domainObject.WorkfileAttachment_ExtKt;
import com.cccis.framework.camera.CameraActivityKt;
import com.cccis.framework.camera.CameraParameterCache;
import com.cccis.framework.camera.CameraStorageUtil;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.net.UriPair;
import com.cccis.framework.core.android.security.PermissionRequestInfo;
import com.cccis.framework.core.android.tools.ClipDataUtil;
import com.cccis.framework.core.android.tools.FileUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.objectmodel.Action2;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.IViewController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.gson.Gson;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.hildan.krossbow.stomp.headers.HeaderNames;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004BC\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010^\u001a\u00020_H\u0014J\u000e\u0010b\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010c\u001a\u00020_2\u000e\u0010d\u001a\n\u0012\u0004\u0012\u00020f\u0018\u00010eH\u0002J\u0006\u0010g\u001a\u00020_J\u0016\u0010h\u001a\u00020i2\f\u0010j\u001a\b\u0012\u0004\u0012\u00020f0eH\u0002J\b\u0010k\u001a\u00020'H\u0016J\u0018\u0010l\u001a\u00020_2\u0006\u0010m\u001a\u00020'2\u0006\u0010n\u001a\u00020oH\u0002J \u0010p\u001a\u00020\u001e2\u0006\u0010q\u001a\u00020r2\u0006\u0010n\u001a\u00020o2\u0006\u0010m\u001a\u00020'H\u0002J\u001e\u0010s\u001a\u00020'2\u0006\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020fH\u0082@¢\u0006\u0002\u0010wJ\u001e\u0010x\u001a\u00020_2\u0006\u0010q\u001a\u00020y2\u0006\u0010z\u001a\u00020uH\u0082@¢\u0006\u0002\u0010{J6\u0010|\u001a\u00020'2\n\u0010}\u001a\u00060~j\u0002`\u007f2\u0007\u0010\u0080\u0001\u001a\u00020u2\u0010\u0010\u0081\u0001\u001a\u000b\u0012\u0004\u0012\u00020_\u0018\u00010\u0082\u0001H\u0082@¢\u0006\u0003\u0010\u0083\u0001J\t\u0010\u0084\u0001\u001a\u00020_H\u0002J\u0018\u0010\u0085\u0001\u001a\u00020_2\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020y0eH\u0002J#\u0010\u0087\u0001\u001a\u00020\u001e2\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020y0e2\t\b\u0002\u0010\u0088\u0001\u001a\u00020'H\u0002J3\u0010\u0089\u0001\u001a\u00020_2\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\u000e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020u0\u008d\u00012\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0016¢\u0006\u0003\u0010\u0090\u0001J)\u0010\u0091\u0001\u001a\u00020_2\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\b\u0010\u0092\u0001\u001a\u00030\u008b\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0016J\t\u0010\u0095\u0001\u001a\u00020_H\u0002J\t\u0010\u0096\u0001\u001a\u00020_H\u0002J\u0013\u0010\u0097\u0001\u001a\u00020_2\b\u0010\u0098\u0001\u001a\u00030\u0099\u0001H\u0016J\u0015\u0010\u009a\u0001\u001a\u00020_2\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0016J\u0013\u0010\u009c\u0001\u001a\u00020_2\b\u0010\u009b\u0001\u001a\u00030\u0099\u0001H\u0002J\u0015\u0010\u009d\u0001\u001a\u00020_2\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0002J\u0019\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020y0e2\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H\u0002J\u0015\u0010\u009f\u0001\u001a\u00020_2\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0002J\u0012\u0010 \u0001\u001a\u00020_2\u0007\u0010¡\u0001\u001a\u00020uH\u0002J\u0015\u0010¢\u0001\u001a\u00020_2\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u0001H\u0002J\t\u0010£\u0001\u001a\u00020'H\u0002J\u0012\u0010¤\u0001\u001a\u00020_2\u0007\u0010¥\u0001\u001a\u00020'H\u0002J\u0012\u0010¦\u0001\u001a\u00020_2\u0007\u0010§\u0001\u001a\u00020 H\u0002J\t\u0010¨\u0001\u001a\u00020_H\u0002J\t\u0010©\u0001\u001a\u00020_H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00000\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001c\u001a\u0004\b(\u0010)R\u0016\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010.\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00104\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010:\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001e\u0010@\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001e\u0010F\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001e\u0010L\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001e\u0010R\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001e\u0010X\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0011\u0010`\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\ba\u0010\u0014¨\u0006ª\u0001"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;", "Lcom/cccis/cccone/views/workFile/photoCapture/framework/ScopedViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "Lorg/koin/core/component/KoinComponent;", "activity", Promotion.ACTION_VIEW, "parent", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "photosController", "Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;", "attachmentProcessor", "Lcom/cccis/cccone/views/workFile/photoCapture/API/IAttachmentProcessor;", "delegate", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/IPhotoCaptureDelegate;", "<init>", "(Landroid/app/Activity;Landroid/view/View;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;Lcom/cccis/cccone/views/workFile/photoCapture/API/IAttachmentProcessor;Lcom/cccis/cccone/views/workFile/photoCapture/controller/IPhotoCaptureDelegate;)V", "captureContext", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;", "getCaptureContext", "()Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;", "setCaptureContext", "(Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;)V", "loadingViewController", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "getLoadingViewController", "()Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "loadingViewController$delegate", "Lkotlin/Lazy;", "job", "Lkotlinx/coroutines/Job;", "captureSession", "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureSession;", "cameraPermissionGrantedAction", "Lcom/cccis/framework/core/common/objectmodel/Action2;", "requiredRuntimePermissions", "", "Lcom/cccis/framework/core/android/security/PermissionRequestInfo;", "defaultIsVisibleInsurance", "", "getDefaultIsVisibleInsurance", "()Z", "defaultIsVisibleInsurance$delegate", "delegateRef", "Ljava/lang/ref/WeakReference;", "isSessionInUse", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "workfileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getWorkfileViewModel", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "setWorkfileViewModel", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "getWorkfileBusinessLogic", "()Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "setWorkfileBusinessLogic", "(Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;)V", "cameraFactory", "Lcom/cccis/cccone/app/camera/CameraFactory;", "getCameraFactory", "()Lcom/cccis/cccone/app/camera/CameraFactory;", "setCameraFactory", "(Lcom/cccis/cccone/app/camera/CameraFactory;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "sharedPref", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getSharedPref", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setSharedPref", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "cameraParamCache", "Lcom/cccis/framework/camera/CameraParameterCache;", "getCameraParamCache", "()Lcom/cccis/framework/camera/CameraParameterCache;", "setCameraParamCache", "(Lcom/cccis/framework/camera/CameraParameterCache;)V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "setGson", "(Lcom/google/gson/Gson;)V", "run", "", WorkfileCameraActivityKt.EXTRA_PHOTO_CAPTURE_CONTEXT, "getPhotoCaptureContext", "startSession", "endSession", "affectedAttachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "endSessionByCancellation", "getStatus", "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus;", "attachments", "onBackPressed", "onNewPhotoCaptured", "isCustomCamera", "timeStampSeconds", "", "processImage", "photoUri", "Lcom/cccis/framework/core/android/net/UriPair;", "replaceAttachment", "imageGuid", "", "attachment", "(Ljava/lang/String;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCameraParameters", "Landroid/net/Uri;", "photoGuid", "(Landroid/net/Uri;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismissLoadingViewAndDisplayError", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "completion", "Lkotlin/Function0;", "(Ljava/lang/Exception;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackPhotoCapturedAnalytics", "retryImportImages", "photoUris", "importImages", "shouldRetry", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onActivityResult", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onPhotoCaptureCancelled", "onPhotoImportCancelled", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "onRestoreInstanceState", "savedInstanceState", "restoreCaptureSession", "onGalleryPhotosSelected", "getSelectedPhotoUris", "onPhotoCaptureResult", "onFusionAICapturedPhoto", "guid", "onMultiPhotosCaptured", "hasPhotoCapturePermission", "launchPhotoCapture", "isRetake", "launchPhotoCaptureIntent", HeaderNames.SESSION, "launchPhotoPicker", "onDispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoCaptureController extends ScopedViewController<Activity, View> implements KoinComponent {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;
    private final IAttachmentProcessor attachmentProcessor;

    @Inject
    public CameraFactory cameraFactory;

    @Inject
    public CameraParameterCache cameraParamCache;
    private Action2<PhotoCaptureSession, WorkfilePhotoCaptureController> cameraPermissionGrantedAction;
    public WorkfilePhotoCaptureContext captureContext;
    private PhotoCaptureSession captureSession;

    /* JADX INFO: renamed from: defaultIsVisibleInsurance$delegate, reason: from kotlin metadata */
    private final Lazy defaultIsVisibleInsurance;
    private final WeakReference<IPhotoCaptureDelegate> delegateRef;

    @Inject
    public Gson gson;
    private boolean isSessionInUse;
    private Job job;

    /* JADX INFO: renamed from: loadingViewController$delegate, reason: from kotlin metadata */
    private final Lazy loadingViewController;

    @Inject
    public NetworkConnectivityService networkConnectivityService;
    private final IWorkfilePhotoManager photosController;
    private List<PermissionRequestInfo> requiredRuntimePermissions;

    @Inject
    public IRFSharedPreferences sharedPref;

    @Inject
    public IWorkfileBusinessLogic workfileBusinessLogic;

    @Inject
    public WorkfileViewModel workfileViewModel;

    /* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoCaptureSource.values().length];
            try {
                iArr[PhotoCaptureSource.Camera.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoCaptureSource.Library.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$replaceAttachment$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController", f = "WorkfilePhotoCaptureController.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {262, 266}, m = "replaceAttachment", n = {"imageGuid", "attachment", "retakeSuccess", "imageGuid", "attachment", "ex", "retakeSuccess"}, nl = {263, 280}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 2)
    static final class C12141 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12141(Continuation<? super C12141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotoCaptureController.this.replaceAttachment(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$saveCameraParameters$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController", f = "WorkfilePhotoCaptureController.kt", i = {0, 0, 0, 0}, l = {286}, m = "saveCameraParameters", n = {"photoUri", "photoGuid", "key", "$i$a$-let-WorkfilePhotoCaptureController$saveCameraParameters$2"}, nl = {287}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    static final class C12151 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12151(Continuation<? super C12151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotoCaptureController.this.saveCameraParameters(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfilePhotoCaptureController(final Activity activity, View view, ActivityViewController<?, ?> parent, IWorkfilePhotoManager photosController, IAttachmentProcessor attachmentProcessor, IPhotoCaptureDelegate iPhotoCaptureDelegate) {
        super(activity, view, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(photosController, "photosController");
        Intrinsics.checkNotNullParameter(attachmentProcessor, "attachmentProcessor");
        this.photosController = photosController;
        this.attachmentProcessor = attachmentProcessor;
        this.loadingViewController = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoadingViewController.INSTANCE.create(activity, "");
            }
        });
        this.requiredRuntimePermissions = new ArrayList();
        this.defaultIsVisibleInsurance = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(WorkfilePhotoCaptureController.defaultIsVisibleInsurance_delegate$lambda$0(this.f$0));
            }
        });
        this.delegateRef = new WeakReference<>(iPhotoCaptureDelegate);
        this.requiredRuntimePermissions.add(new PermissionRequestInfo("android.permission.CAMERA", AppPermissions.Camera.PERMISSION_REQUEST_REASON, AppPermissions.PERMISSION_REQUEST_TITLE));
        this.cameraPermissionGrantedAction = new Action2() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$$ExternalSyntheticLambda3
            @Override // com.cccis.framework.core.common.objectmodel.Action2
            public final void invoke(Object obj, Object obj2) throws CCCException {
                WorkfilePhotoCaptureController._init_$lambda$0((PhotoCaptureSession) obj, (WorkfilePhotoCaptureController) obj2);
            }
        };
    }

    public /* synthetic */ WorkfilePhotoCaptureController(Activity activity, View view, ActivityViewController activityViewController, IWorkfilePhotoManager iWorkfilePhotoManager, IAttachmentProcessor iAttachmentProcessor, IPhotoCaptureDelegate iPhotoCaptureDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, view, activityViewController, iWorkfilePhotoManager, iAttachmentProcessor, (i & 32) != 0 ? null : iPhotoCaptureDelegate);
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    public final WorkfilePhotoCaptureContext getCaptureContext() {
        WorkfilePhotoCaptureContext workfilePhotoCaptureContext = this.captureContext;
        if (workfilePhotoCaptureContext != null) {
            return workfilePhotoCaptureContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("captureContext");
        return null;
    }

    public final void setCaptureContext(WorkfilePhotoCaptureContext workfilePhotoCaptureContext) {
        Intrinsics.checkNotNullParameter(workfilePhotoCaptureContext, "<set-?>");
        this.captureContext = workfilePhotoCaptureContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoadingViewController getLoadingViewController() {
        return (LoadingViewController) this.loadingViewController.getValue();
    }

    static final boolean defaultIsVisibleInsurance_delegate$lambda$0(WorkfilePhotoCaptureController workfilePhotoCaptureController) {
        return !workfilePhotoCaptureController.getAppViewModel().isUserTechnician();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getDefaultIsVisibleInsurance() {
        return ((Boolean) this.defaultIsVisibleInsurance.getValue()).booleanValue();
    }

    public final NetworkConnectivityService getNetworkConnectivityService() {
        NetworkConnectivityService networkConnectivityService = this.networkConnectivityService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkConnectivityService");
        return null;
    }

    public final void setNetworkConnectivityService(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.networkConnectivityService = networkConnectivityService;
    }

    public final WorkfileViewModel getWorkfileViewModel() {
        WorkfileViewModel workfileViewModel = this.workfileViewModel;
        if (workfileViewModel != null) {
            return workfileViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileViewModel");
        return null;
    }

    public final void setWorkfileViewModel(WorkfileViewModel workfileViewModel) {
        Intrinsics.checkNotNullParameter(workfileViewModel, "<set-?>");
        this.workfileViewModel = workfileViewModel;
    }

    public final IWorkfileBusinessLogic getWorkfileBusinessLogic() {
        IWorkfileBusinessLogic iWorkfileBusinessLogic = this.workfileBusinessLogic;
        if (iWorkfileBusinessLogic != null) {
            return iWorkfileBusinessLogic;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileBusinessLogic");
        return null;
    }

    public final void setWorkfileBusinessLogic(IWorkfileBusinessLogic iWorkfileBusinessLogic) {
        Intrinsics.checkNotNullParameter(iWorkfileBusinessLogic, "<set-?>");
        this.workfileBusinessLogic = iWorkfileBusinessLogic;
    }

    public final CameraFactory getCameraFactory() {
        CameraFactory cameraFactory = this.cameraFactory;
        if (cameraFactory != null) {
            return cameraFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cameraFactory");
        return null;
    }

    public final void setCameraFactory(CameraFactory cameraFactory) {
        Intrinsics.checkNotNullParameter(cameraFactory, "<set-?>");
        this.cameraFactory = cameraFactory;
    }

    public final AppViewModel getAppViewModel() {
        AppViewModel appViewModel = this.appViewModel;
        if (appViewModel != null) {
            return appViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModel");
        return null;
    }

    public final void setAppViewModel(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
        this.appViewModel = appViewModel;
    }

    public final IRFSharedPreferences getSharedPref() {
        IRFSharedPreferences iRFSharedPreferences = this.sharedPref;
        if (iRFSharedPreferences != null) {
            return iRFSharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPref");
        return null;
    }

    public final void setSharedPref(IRFSharedPreferences iRFSharedPreferences) {
        Intrinsics.checkNotNullParameter(iRFSharedPreferences, "<set-?>");
        this.sharedPref = iRFSharedPreferences;
    }

    public final CameraParameterCache getCameraParamCache() {
        CameraParameterCache cameraParameterCache = this.cameraParamCache;
        if (cameraParameterCache != null) {
            return cameraParameterCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cameraParamCache");
        return null;
    }

    public final void setCameraParamCache(CameraParameterCache cameraParameterCache) {
        Intrinsics.checkNotNullParameter(cameraParameterCache, "<set-?>");
        this.cameraParamCache = cameraParameterCache;
    }

    public final Gson getGson() {
        Gson gson = this.gson;
        if (gson != null) {
            return gson;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gson");
        return null;
    }

    public final void setGson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        this.gson = gson;
    }

    static final void _init_$lambda$0(PhotoCaptureSession photoCaptureSession, WorkfilePhotoCaptureController workfilePhotoCaptureController) throws CCCException {
        if (photoCaptureSession != null) {
            workfilePhotoCaptureController.launchPhotoCapture(photoCaptureSession.isRetake());
        }
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        addViewController(getLoadingViewController());
    }

    public final WorkfilePhotoCaptureContext getPhotoCaptureContext() {
        return getCaptureContext();
    }

    public final boolean startSession(WorkfilePhotoCaptureContext captureContext) throws CCCException {
        Intrinsics.checkNotNullParameter(captureContext, "captureContext");
        if (!this.photosController.canAddPhoto() && !captureContext.getIsRetake()) {
            this.isSessionInUse = false;
            this.appDialog.displayAlertBar("Please delete an existing photo if you would like to capture a new one.", "Photos threshold exceeded");
            return false;
        }
        if (this.isSessionInUse) {
            return false;
        }
        this.isSessionInUse = true;
        setCaptureContext(captureContext);
        execute();
        PhotoCaptureSource source = captureContext.getSource();
        if (source == null) {
            source = PhotoCaptureSource.Camera;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[source.ordinal()];
        if (i == 1) {
            launchPhotoCapture(captureContext.getIsRetake());
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            launchPhotoPicker();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endSession(List<? extends WorkFileAttachment> affectedAttachments) {
        this.isSessionInUse = false;
        Unit unit = null;
        this.captureSession = null;
        this.job = null;
        if (affectedAttachments != null) {
            IPhotoCaptureDelegate iPhotoCaptureDelegate = this.delegateRef.get();
            if (iPhotoCaptureDelegate != null) {
                iPhotoCaptureDelegate.onPhotoCaptureSessionEnded(getStatus(affectedAttachments));
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        endSessionByCancellation();
    }

    public final void endSessionByCancellation() {
        this.isSessionInUse = false;
        this.captureSession = null;
        this.job = null;
        getSharedPref().cancelAddPhoto();
        IPhotoCaptureDelegate iPhotoCaptureDelegate = this.delegateRef.get();
        if (iPhotoCaptureDelegate != null) {
            iPhotoCaptureDelegate.onPhotoCaptureSessionEnded(PhotoCaptureStatus.CancelCapture.INSTANCE);
        }
    }

    private final PhotoCaptureStatus getStatus(List<? extends WorkFileAttachment> attachments) {
        return (this.captureContext == null || !getCaptureContext().getIsRetake()) ? new PhotoCaptureStatus.NewPhoto(attachments) : new PhotoCaptureStatus.RetakePhoto(attachments);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public boolean onBackPressed() {
        Job job = this.job;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.job = null;
        return super.onBackPressed();
    }

    private final void onNewPhotoCaptured(boolean isCustomCamera, long timeStampSeconds) {
        PhotoCaptureSession photoCaptureSession = this.captureSession;
        if (photoCaptureSession != null) {
            if ((photoCaptureSession != null ? photoCaptureSession.getOutputImageUriPair() : null) == null) {
                return;
            }
            PhotoCaptureSession photoCaptureSession2 = this.captureSession;
            UriPair outputImageUriPair = photoCaptureSession2 != null ? photoCaptureSession2.getOutputImageUriPair() : null;
            Intrinsics.checkNotNull(outputImageUriPair);
            this.job = processImage(outputImageUriPair, timeStampSeconds, isCustomCamera);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$processImage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$processImage$1", f = "WorkfilePhotoCaptureController.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3}, l = {214, 226, 228, 252}, m = "invokeSuspend", n = {"retakeSuccess", "guid", "request", "retakeSuccess", "guid", "request", "result", "metaData", "retakeSuccess", "guid", "request", "result", "metaData", "attachment", "retakeSuccess", "ex", "message"}, nl = {215, 228, 248, 256}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2"}, v = 2)
    static final class C12131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isCustomCamera;
        final /* synthetic */ UriPair $photoUri;
        final /* synthetic */ long $timeStampSeconds;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12131(UriPair uriPair, long j, boolean z, Continuation<? super C12131> continuation) {
            super(2, continuation);
            this.$photoUri = uriPair;
            this.$timeStampSeconds = j;
            this.$isCustomCamera = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotoCaptureController.this.new C12131(this.$photoUri, this.$timeStampSeconds, this.$isCustomCamera, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x01cc  */
        /* JADX WARN: Code duplicated, block: B:45:0x01de A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:12:0x0048, B:43:0x01ce, B:45:0x01de, B:47:0x01e4, B:35:0x010b), top: B:64:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:46:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:55:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:56:0x01fc  */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0227, code lost:
        
            if (r5.dismissLoadingViewAndDisplayError(r0, r3, new com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$processImage$1$$ExternalSyntheticLambda0(r5), r22) == r2) goto L59;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r4v14, types: [kotlin.jvm.internal.Ref$BooleanRef] */
        /* JADX WARN: Type inference failed for: r4v19 */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v30 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 557
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController.C12131.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$processImage$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$processImage$1$1", f = "WorkfilePhotoCaptureController.kt", i = {}, l = {230, 232}, m = "invokeSuspend", n = {}, nl = {232, 233}, s = {}, v = 2)
        static final class C01371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ WorkFileAttachment $attachment;
            final /* synthetic */ String $guid;
            final /* synthetic */ UriPair $photoUri;
            final /* synthetic */ ProcessPhotoRequest $request;
            final /* synthetic */ Ref.BooleanRef $retakeSuccess;
            Object L$0;
            int label;
            final /* synthetic */ WorkfilePhotoCaptureController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01371(WorkfilePhotoCaptureController workfilePhotoCaptureController, Ref.BooleanRef booleanRef, WorkFileAttachment workFileAttachment, UriPair uriPair, ProcessPhotoRequest processPhotoRequest, String str, Continuation<? super C01371> continuation) {
                super(2, continuation);
                this.this$0 = workfilePhotoCaptureController;
                this.$retakeSuccess = booleanRef;
                this.$attachment = workFileAttachment;
                this.$photoUri = uriPair;
                this.$request = processPhotoRequest;
                this.$guid = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01371(this.this$0, this.$retakeSuccess, this.$attachment, this.$photoUri, this.$request, this.$guid, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01371) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x006c, code lost:
            
                if (r7 == r0) goto L19;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r6.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L22
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L6f
                L12:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1a:
                    java.lang.Object r0 = r6.L$0
                    kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L52
                L22:
                    kotlin.ResultKt.throwOnFailure(r7)
                    com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController r7 = r6.this$0
                    com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext r7 = r7.getCaptureContext()
                    boolean r7 = r7.getIsRetake()
                    if (r7 == 0) goto L5b
                    kotlin.jvm.internal.Ref$BooleanRef r7 = r6.$retakeSuccess
                    com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController r1 = r6.this$0
                    com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext r2 = r1.getCaptureContext()
                    java.lang.String r2 = r2.getImageGuid()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                    com.cccis.cccone.domainobjects.WorkFileAttachment r4 = r6.$attachment
                    r5 = r6
                    kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                    r6.L$0 = r7
                    r6.label = r3
                    java.lang.Object r1 = com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController.access$replaceAttachment(r1, r2, r4, r5)
                    if (r1 != r0) goto L50
                    goto L6e
                L50:
                    r0 = r7
                    r7 = r1
                L52:
                    java.lang.Boolean r7 = (java.lang.Boolean) r7
                    boolean r7 = r7.booleanValue()
                    r0.element = r7
                    goto La5
                L5b:
                    com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController r7 = r6.this$0
                    com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager r7 = com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController.access$getPhotosController$p(r7)
                    com.cccis.cccone.domainobjects.WorkFileAttachment r1 = r6.$attachment
                    r4 = r6
                    kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                    r6.label = r2
                    java.lang.Object r7 = r7.addAttachment(r1, r4)
                    if (r7 != r0) goto L6f
                L6e:
                    return r0
                L6f:
                    com.cccis.cccone.app.async.IResult r7 = (com.cccis.cccone.app.async.IResult) r7
                    java.lang.Throwable r0 = r7.getError()
                    if (r0 == 0) goto La1
                    java.lang.Throwable r7 = r7.getError()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
                    com.cccis.framework.core.android.net.UriPair r0 = r6.$photoUri
                    android.net.Uri r0 = r0.getInternalUri()
                    if (r0 == 0) goto L8b
                    java.lang.String r0 = r0.getPath()
                    goto L8c
                L8b:
                    r0 = 0
                L8c:
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r2 = "Failed to process photo for uri "
                    r1.<init>(r2)
                    r1.append(r0)
                    java.lang.String r0 = r1.toString()
                    r1 = 0
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    com.cccis.framework.core.common.api.Tracer.traceError(r7, r0, r1)
                    goto La5
                La1:
                    kotlin.jvm.internal.Ref$BooleanRef r7 = r6.$retakeSuccess
                    r7.element = r3
                La5:
                    com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController r7 = r6.this$0
                    com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController.access$trackPhotoCapturedAnalytics(r7)
                    com.cccis.cccone.views.workFile.photoCapture.API.ProcessPhotoRequest r6 = r6.$request
                    r6.getUris()
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController.C12131.C01371.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        static final Unit invokeSuspend$lambda$0(WorkfilePhotoCaptureController workfilePhotoCaptureController) {
            workfilePhotoCaptureController.endSession(null);
            return Unit.INSTANCE;
        }
    }

    private final Job processImage(UriPair photoUri, long timeStampSeconds, boolean isCustomCamera) {
        return launchUI(new C12131(photoUri, timeStampSeconds, isCustomCamera, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object replaceAttachment(final String str, WorkFileAttachment workFileAttachment, Continuation<? super Boolean> continuation) {
        C12141 c12141;
        final Exception e;
        final WorkFileAttachment workFileAttachment2;
        int i;
        Function0<Unit> function0;
        int i2;
        if (continuation instanceof C12141) {
            c12141 = (C12141) continuation;
            if ((c12141.label & Integer.MIN_VALUE) != 0) {
                c12141.label -= Integer.MIN_VALUE;
            } else {
                c12141 = new C12141(continuation);
            }
        } else {
            c12141 = new C12141(continuation);
        }
        Object obj = c12141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c12141.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                IWorkfilePhotoManager iWorkfilePhotoManager = this.photosController;
                c12141.L$0 = str;
                c12141.L$1 = workFileAttachment;
                c12141.I$0 = 0;
                c12141.label = 1;
                if (iWorkfilePhotoManager.replaceAttachment(str, workFileAttachment, c12141) != coroutine_suspended) {
                    workFileAttachment2 = workFileAttachment;
                    i = 0;
                    Tracer.traceInfo("Replace attachment: " + str + " was successful!", new Object[0]);
                    i2 = 1;
                }
            } catch (Exception e2) {
                e = e2;
                workFileAttachment2 = workFileAttachment;
                i = 0;
                function0 = new Function0() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfilePhotoCaptureController.replaceAttachment$lambda$0(e, this, str, workFileAttachment2);
                    }
                };
                c12141.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c12141.L$1 = SpillingKt.nullOutSpilledVariable(workFileAttachment2);
                c12141.L$2 = SpillingKt.nullOutSpilledVariable(e);
                c12141.I$0 = i;
                c12141.label = 2;
                if (dismissLoadingViewAndDisplayError(e, "Failed to retake photo", function0, c12141) != coroutine_suspended) {
                    i2 = i;
                    return Boxing.boxBoolean(i2 != 0);
                }
                return coroutine_suspended;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            int i4 = c12141.I$0;
            WorkFileAttachment workFileAttachment3 = (WorkFileAttachment) c12141.L$1;
            String str2 = (String) c12141.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                workFileAttachment2 = workFileAttachment3;
                i = i4;
                str = str2;
                try {
                    Tracer.traceInfo("Replace attachment: " + str + " was successful!", new Object[0]);
                    i2 = 1;
                } catch (Exception e3) {
                    e = e3;
                    function0 = new Function0() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfilePhotoCaptureController.replaceAttachment$lambda$0(e, this, str, workFileAttachment2);
                        }
                    };
                    c12141.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    c12141.L$1 = SpillingKt.nullOutSpilledVariable(workFileAttachment2);
                    c12141.L$2 = SpillingKt.nullOutSpilledVariable(e);
                    c12141.I$0 = i;
                    c12141.label = 2;
                    if (dismissLoadingViewAndDisplayError(e, "Failed to retake photo", function0, c12141) != coroutine_suspended) {
                        i2 = i;
                    }
                    return coroutine_suspended;
                }
            } catch (Exception e4) {
                e = e4;
                workFileAttachment2 = workFileAttachment3;
                i = i4;
                str = str2;
                function0 = new Function0() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfilePhotoCaptureController.replaceAttachment$lambda$0(e, this, str, workFileAttachment2);
                    }
                };
                c12141.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c12141.L$1 = SpillingKt.nullOutSpilledVariable(workFileAttachment2);
                c12141.L$2 = SpillingKt.nullOutSpilledVariable(e);
                c12141.I$0 = i;
                c12141.label = 2;
                if (dismissLoadingViewAndDisplayError(e, "Failed to retake photo", function0, c12141) != coroutine_suspended) {
                    i2 = i;
                    return Boxing.boxBoolean(i2 != 0);
                }
                return coroutine_suspended;
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = c12141.I$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(i2 != 0);
    }

    static final Unit replaceAttachment$lambda$0(Exception exc, WorkfilePhotoCaptureController workfilePhotoCaptureController, String str, WorkFileAttachment workFileAttachment) {
        if (!ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc)) {
            workfilePhotoCaptureController.endSession(null);
        } else {
            workfilePhotoCaptureController.launchUI(new WorkfilePhotoCaptureController$replaceAttachment$2$1(workfilePhotoCaptureController, str, workFileAttachment, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object saveCameraParameters(Uri uri, String str, Continuation<? super Unit> continuation) {
        C12151 c12151;
        String str2;
        if (continuation instanceof C12151) {
            c12151 = (C12151) continuation;
            if ((c12151.label & Integer.MIN_VALUE) != 0) {
                c12151.label -= Integer.MIN_VALUE;
            } else {
                c12151 = new C12151(continuation);
            }
        } else {
            c12151 = new C12151(continuation);
        }
        Object obj = c12151.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12151.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String path = uri.getPath();
            if (path != null) {
                try {
                    CameraParameterCache cameraParamCache = getCameraParamCache();
                    c12151.L$0 = SpillingKt.nullOutSpilledVariable(uri);
                    c12151.L$1 = str;
                    c12151.L$2 = path;
                    c12151.I$0 = 0;
                    c12151.label = 1;
                    Object objPersistToDisk = cameraParamCache.persistToDisk(path, str, c12151);
                    if (objPersistToDisk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objPersistToDisk;
                    str2 = path;
                } catch (Exception e) {
                    e = e;
                    str2 = path;
                    Tracer.traceError(e, "Failed to save camera parameters for guid: " + str + ", keuy: " + str2, new Object[0]);
                    Unit unit = Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = c12151.I$0;
        str2 = (String) c12151.L$2;
        str = (String) c12151.L$1;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Exception e2) {
            e = e2;
            Tracer.traceError(e, "Failed to save camera parameters for guid: " + str + ", keuy: " + str2, new Object[0]);
            Unit unit2 = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackPhotoCapturedAnalytics() {
        this.analyticsService.mo11316track(new PhotoCaptured(new PlaceholderLabel(getCaptureContext().getClassificationType(), getCaptureContext().getIsPrimary())));
        this.analyticsService.mo11316track(new PhotoCapturedMethod(CaptureMethodLabel.INSTANCE.create(getCaptureContext().getUiEventOrigin())));
        if (getCaptureContext().getIsRetake()) {
            this.analyticsService.mo11316track(new PhotoRetaken(getCaptureContext().getClassificationType().toString()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryImportImages(List<? extends Uri> photoUris) {
        importImages(photoUris, false);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$importImages$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$importImages$1", f = "WorkfilePhotoCaptureController.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {341, 343, 364}, m = "invokeSuspend", n = {"headers", "classificationType", "lastException", "$this$forEachIndexed$iv", "item$iv", "uri", "request", "guid", "isFirstImportNewPrimaryPhoto", "$i$f$forEachIndexed", "index$iv", FirebaseAnalytics.Param.INDEX, "$i$a$-forEachIndexed-WorkfilePhotoCaptureController$importImages$1$1", "headers", "classificationType", "lastException", "$this$forEachIndexed$iv", "item$iv", "uri", "request", "guid", "result", "isFirstImportNewPrimaryPhoto", "$i$f$forEachIndexed", "index$iv", FirebaseAnalytics.Param.INDEX, "$i$a$-forEachIndexed-WorkfilePhotoCaptureController$importImages$1$1", "headers", "classificationType", "lastException", "isFirstImportNewPrimaryPhoto"}, nl = {343, 354, 366}, s = {"L$0", "L$1", "L$2", "L$3", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "I$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Uri> $photoUris;
        final /* synthetic */ boolean $shouldRetry;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<? extends Uri> list, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$photoUris = list;
            this.$shouldRetry = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotoCaptureController.this.new AnonymousClass1(this.$photoUris, this.$shouldRetry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x0170 A[Catch: Exception -> 0x0029, TryCatch #5 {Exception -> 0x0029, blocks: (B:8:0x0021, B:123:0x045a, B:125:0x0462, B:127:0x0470, B:128:0x0490, B:130:0x0496, B:131:0x04ca, B:132:0x04e0, B:133:0x04e7, B:35:0x016a, B:37:0x0170, B:39:0x0178, B:40:0x017b, B:117:0x03f1, B:113:0x03bb, B:119:0x041a, B:34:0x0145), top: B:142:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0178 A[Catch: Exception -> 0x0029, TryCatch #5 {Exception -> 0x0029, blocks: (B:8:0x0021, B:123:0x045a, B:125:0x0462, B:127:0x0470, B:128:0x0490, B:130:0x0496, B:131:0x04ca, B:132:0x04e0, B:133:0x04e7, B:35:0x016a, B:37:0x0170, B:39:0x0178, B:40:0x017b, B:117:0x03f1, B:113:0x03bb, B:119:0x041a, B:34:0x0145), top: B:142:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:50:0x01fb  */
        /* JADX WARN: Code duplicated, block: B:51:0x01fe  */
        /* JADX WARN: Code duplicated, block: B:57:0x0221  */
        /* JADX WARN: Code duplicated, block: B:58:0x0224  */
        /* JADX WARN: Code duplicated, block: B:67:0x0289  */
        /* JADX WARN: Code duplicated, block: B:68:0x028c  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x028c -> B:140:0x0297). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r35) {
            /*
                Method dump skipped, instruction units count: 1279
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        static final void invokeSuspend$lambda$2(Ref.ObjectRef objectRef, WorkfilePhotoCaptureController workfilePhotoCaptureController) {
            Exception exc = (Exception) objectRef.element;
            if (exc != null) {
                workfilePhotoCaptureController.appDialog.displayError(exc, "One or more photos failed to import");
            }
        }

        static final void invokeSuspend$lambda$3(final Exception exc, final WorkfilePhotoCaptureController workfilePhotoCaptureController, final boolean z, final List list) {
            Exception exc2 = exc;
            if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc2)) {
                workfilePhotoCaptureController.appDialog.displayError(exc2, WorkfilePhotoCaptureControllerKt.IMPORT_PHOTO_ERROR_MESSAGE, null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$importImages$1$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        WorkfilePhotoCaptureController.AnonymousClass1.invokeSuspend$lambda$3$0(exc, z, workfilePhotoCaptureController, list, dialogInterface);
                    }
                });
            } else if (ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(exc2)) {
                workfilePhotoCaptureController.appDialog.displayAlertBar(WorkfilePhotoCaptureControllerKt.IMPORT_PHOTO_OFFLINE_ERROR_MESSAGE, ErrorAlertType.InternetConnection.toString());
            } else {
                workfilePhotoCaptureController.appDialog.displayError(exc2, WorkfilePhotoCaptureControllerKt.IMPORT_PHOTO_ERROR_MESSAGE, null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$importImages$1$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        WorkfilePhotoCaptureController.AnonymousClass1.invokeSuspend$lambda$3$1(workfilePhotoCaptureController, dialogInterface);
                    }
                });
            }
            workfilePhotoCaptureController.endSession(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3$0(Exception exc, boolean z, WorkfilePhotoCaptureController workfilePhotoCaptureController, List list, DialogInterface dialogInterface) {
            if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc) && z) {
                workfilePhotoCaptureController.retryImportImages(list);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$3$1(WorkfilePhotoCaptureController workfilePhotoCaptureController, DialogInterface dialogInterface) {
            workfilePhotoCaptureController.analyticsService.mo11315track(new ErrorUnableToAddPhoto(WorkfilePhotoCaptureControllerKt.IMPORT_PHOTO_ERROR_MESSAGE));
        }
    }

    private final Job importImages(List<? extends Uri> photoUris, boolean shouldRetry) {
        return launchUI(new AnonymousClass1(photoUris, shouldRetry, null));
    }

    static /* synthetic */ Job importImages$default(WorkfilePhotoCaptureController workfilePhotoCaptureController, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return workfilePhotoCaptureController.importImages(list, z);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == 10) {
            if (!(grantResults.length == 0) && grantResults[0] == 0) {
                Tracer.traceInfo("Permissions granted", new Object[0]);
                PhotoCaptureSession photoCaptureSession = this.captureSession;
                if (photoCaptureSession != null) {
                    this.cameraPermissionGrantedAction.invoke(photoCaptureSession, this);
                    return;
                }
                return;
            }
            this.permissionManager.setRejectedPermissions(permissions);
            this.isSessionInUse = false;
            return;
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        this.isSessionInUse = false;
        if (requestCode == 3001) {
            if (resultCode == -1) {
                onPhotoCaptureResult(data);
                return;
            } else {
                if (resultCode != 0) {
                    return;
                }
                onPhotoCaptureCancelled();
                return;
            }
        }
        if (requestCode != 3002) {
            super.onActivityResult(requestCode, resultCode, data);
        } else if (resultCode == -1) {
            onGalleryPhotosSelected(data);
        } else {
            if (resultCode != 0) {
                return;
            }
            onPhotoImportCancelled();
        }
    }

    private final void onPhotoCaptureCancelled() {
        UriPair outputImageUriPair;
        PhotoCaptureSession photoCaptureSession = this.captureSession;
        if (photoCaptureSession != null && (outputImageUriPair = photoCaptureSession.getOutputImageUriPair()) != null) {
            Uri internalUri = outputImageUriPair.getInternalUri();
            Intrinsics.checkNotNull(internalUri);
            FileUtil.deleteFile(internalUri);
        }
        endSessionByCancellation();
    }

    private final void onPhotoImportCancelled() {
        endSessionByCancellation();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outState) {
        Class<?> cls;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        PhotoCaptureSession photoCaptureSession = this.captureSession;
        if (photoCaptureSession != null) {
            PhotoCaptureSession.SavedState saveState = photoCaptureSession.getSaveState();
            Intrinsics.checkNotNullExpressionValue(saveState, "getSaveState(...)");
            String strSerialize = new JsonSerializer().serialize(saveState);
            IViewController iViewController = this.parentViewController;
            outState.putString(((iViewController == null || (cls = iViewController.getClass()) == null) ? null : cls.getCanonicalName()) + " photoCaptureController.photoCaptureSession", strSerialize);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        if (savedInstanceState != null) {
            restoreCaptureSession(savedInstanceState);
        }
    }

    private final void restoreCaptureSession(Bundle savedInstanceState) {
        PhotoCaptureSession.SavedState savedState;
        Class<?> cls;
        IViewController iViewController = this.parentViewController;
        String string = savedInstanceState.getString(((iViewController == null || (cls = iViewController.getClass()) == null) ? null : cls.getCanonicalName()) + " photoCaptureController.photoCaptureSession");
        if (TextUtils.isEmpty(string) || (savedState = (PhotoCaptureSession.SavedState) new JsonSerializer().deserialize(string, PhotoCaptureSession.SavedState.class)) == null) {
            return;
        }
        PhotoCaptureSession photoCaptureSession = new PhotoCaptureSession(savedState);
        photoCaptureSession.restoreUriSavedState(savedState, this.activity);
        this.captureSession = photoCaptureSession;
        WorkfilePhotoCaptureContext workfilePhotoCaptureContext = photoCaptureSession.captureContext;
        Intrinsics.checkNotNull(workfilePhotoCaptureContext);
        setCaptureContext(workfilePhotoCaptureContext);
    }

    private final void onGalleryPhotosSelected(Intent data) {
        if (data == null) {
            this.appDialog.displayOkAlert("Cannot import selected images because they are invalid", "Import photo failed", (DialogInterface.OnClickListener) null);
            return;
        }
        try {
            List<Uri> selectedPhotoUris = getSelectedPhotoUris(data);
            if (!this.photosController.canAddPhotosFromLibrary(selectedPhotoUris.size())) {
                this.appDialog.displayAlertBar("Please delete an existing photo if you would like to capture a new one.", "Photos threshold exceeded");
            } else {
                this.job = importImages$default(this, selectedPhotoUris, false, 2, null);
            }
        } catch (Exception e) {
            this.appDialog.displayError(e, "An error occurred while trying to import photos from gallery");
        }
    }

    private final List<Uri> getSelectedPhotoUris(Intent data) {
        ClipData clipData = data.getClipData();
        if (clipData == null) {
            Uri data2 = data.getData();
            Intrinsics.checkNotNull(data2);
            return CollectionsKt.listOf(data2);
        }
        ClipDataUtil clipDataUtil = ClipDataUtil.INSTANCE;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return clipDataUtil.getSortedUriList(clipData, context);
    }

    private final void onPhotoCaptureResult(Intent data) {
        Bundle extras;
        String stringExtra;
        if (data != null && (stringExtra = data.getStringExtra(WorkfileFusionAICameraActivityKt.EXTRA_FUSION_AI_CAPTURED_PHOTO_GUID)) != null) {
            onFusionAICapturedPhoto(stringExtra);
            return;
        }
        boolean z = false;
        if (data != null && (extras = data.getExtras()) != null && extras.getBoolean(CameraActivityKt.EXTRA_CUSTOM_CAMERA_FLAG)) {
            z = true;
        }
        if (getCaptureContext().getAllowsMultiplePhotoCapture() && z) {
            onMultiPhotosCaptured(data);
        } else {
            onNewPhotoCaptured(z, new Date().getTime() / 1000);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$onFusionAICapturedPhoto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$onFusionAICapturedPhoto$1", f = "WorkfilePhotoCaptureController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $guid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12111(String str, Continuation<? super C12111> continuation) {
            super(2, continuation);
            this.$guid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotoCaptureController.this.new C12111(this.$guid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Scope rootScope;
            Class<SharedWorkfileViewModel> cls;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                KoinComponent koinComponent = WorkfilePhotoCaptureController.this;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                    cls = SharedWorkfileViewModel.class;
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                    cls = SharedWorkfileViewModel.class;
                }
                SharedWorkfileViewModel sharedWorkfileViewModel = (SharedWorkfileViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null);
                List<AttachmentHeader> attachments = sharedWorkfileViewModel.getModel().getValue().getAttachments();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(attachments, 10));
                Iterator<T> it = attachments.iterator();
                while (it.hasNext()) {
                    arrayList.add(WorkfileAttachment_ExtKt.toWorkFileAttachment((AttachmentHeader) it.next()));
                }
                BuildersKt__Builders_commonKt.launch$default(WorkfilePhotoCaptureController.this.getMainScope(), null, null, new C01351(sharedWorkfileViewModel, WorkfilePhotoCaptureController.this, arrayList, this.$guid, null), 3, null);
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to process Fusion AI capture result", new Object[0]);
                WorkfilePhotoCaptureController.this.endSessionByCancellation();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$onFusionAICapturedPhoto$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$onFusionAICapturedPhoto$1$1", f = "WorkfilePhotoCaptureController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $guid;
            final /* synthetic */ SharedWorkfileViewModel $sharedWorkfileVM;
            final /* synthetic */ List<WorkFileAttachment> $updatedAttachments;
            int label;
            final /* synthetic */ WorkfilePhotoCaptureController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C01351(SharedWorkfileViewModel sharedWorkfileViewModel, WorkfilePhotoCaptureController workfilePhotoCaptureController, List<? extends WorkFileAttachment> list, String str, Continuation<? super C01351> continuation) {
                super(2, continuation);
                this.$sharedWorkfileVM = sharedWorkfileViewModel;
                this.this$0 = workfilePhotoCaptureController;
                this.$updatedAttachments = list;
                this.$guid = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01351(this.$sharedWorkfileVM, this.this$0, this.$updatedAttachments, this.$guid, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object next;
                List<WorkFileAttachment> listListOf;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                new WorkfileKMPSyncUtil(this.$sharedWorkfileVM, this.this$0.getWorkfileBusinessLogic()).syncKMPVehicleData();
                this.this$0.getWorkfileBusinessLogic().updateAttachments(this.$updatedAttachments);
                List<WorkFileAttachment> list = this.$updatedAttachments;
                String str = this.$guid;
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((WorkFileAttachment) next).guid, str));
                WorkFileAttachment workFileAttachment = (WorkFileAttachment) next;
                WorkfilePhotoCaptureController workfilePhotoCaptureController = this.this$0;
                if (workFileAttachment == null || (listListOf = CollectionsKt.listOf(workFileAttachment)) == null) {
                    listListOf = this.$updatedAttachments;
                }
                workfilePhotoCaptureController.endSession(listListOf);
                return Unit.INSTANCE;
            }
        }
    }

    private final void onFusionAICapturedPhoto(String guid) {
        BuildersKt__Builders_commonKt.launch$default(getAsyncScope(), null, null, new C12111(guid, null), 3, null);
    }

    private final void onMultiPhotosCaptured(Intent data) {
        Tracer.traceDebug("Multi-photo capture has completed.  Updating workfile with latest attachments", new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(getAsyncScope(), null, null, new C12121(data, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$onMultiPhotosCaptured$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$onMultiPhotosCaptured$1", f = "WorkfilePhotoCaptureController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Intent $data;
        int label;
        final /* synthetic */ WorkfilePhotoCaptureController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12121(Intent intent, WorkfilePhotoCaptureController workfilePhotoCaptureController, Continuation<? super C12121> continuation) {
            super(2, continuation);
            this.$data = intent;
            this.this$0 = workfilePhotoCaptureController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12121(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Intent intent = this.$data;
                Object objFromJson = this.this$0.getGson().fromJson(intent != null ? intent.getStringExtra(WorkfileCameraActivityKt.WORKFILE_CAMERA_ACTIVITY_RESULT) : null, (Class<Object>) WorkFileAttachment[].class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                BuildersKt__Builders_commonKt.launch$default(this.this$0.getMainScope(), null, null, new C01361(this.this$0, ArraysKt.toList((Object[]) objFromJson), null), 3, null);
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to update workfile with photos captured from multi-shot camera", new Object[0]);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$onMultiPhotosCaptured$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WorkfilePhotoCaptureController.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$onMultiPhotosCaptured$1$1", f = "WorkfilePhotoCaptureController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<WorkFileAttachment> $attachments;
            int label;
            final /* synthetic */ WorkfilePhotoCaptureController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C01361(WorkfilePhotoCaptureController workfilePhotoCaptureController, List<? extends WorkFileAttachment> list, Continuation<? super C01361> continuation) {
                super(2, continuation);
                this.this$0 = workfilePhotoCaptureController;
                this.$attachments = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01361(this.this$0, this.$attachments, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getWorkfileBusinessLogic().updateAttachments(this.$attachments);
                this.this$0.endSession(this.$attachments);
                return Unit.INSTANCE;
            }
        }
    }

    private final boolean hasPhotoCapturePermission() {
        return this.permissionManager.requestPermissions(this.requiredRuntimePermissions, 10);
    }

    private final void launchPhotoCapture(boolean isRetake) throws CCCException {
        PhotoCaptureSession photoCaptureSession = new PhotoCaptureSession(getCaptureContext(), isRetake);
        this.captureSession = photoCaptureSession;
        if (!hasPhotoCapturePermission()) {
            Tracer.traceWarning("One or more Photo Capture required runtime permissions are missing.", new Object[0]);
        } else {
            launchPhotoCaptureIntent(photoCaptureSession);
        }
    }

    private final void launchPhotoCaptureIntent(PhotoCaptureSession session) throws CCCException {
        File fileCreateOutputImageFile;
        CameraLaunchParameters cameraLaunchParameters = new CameraLaunchParameters(getCaptureContext().getAllowsMultiplePhotoCapture(), getCaptureContext().getAllowsMultiplePhotoCapture() ? 300 : 1, getCaptureContext().getShouldDisplayThumbnails(), getCaptureContext().getImageLabel(), getWorkfileViewModel().getId(), getCaptureContext());
        boolean zIsWorkfileFusionAICamera = getCameraFactory().isWorkfileFusionAICamera(cameraLaunchParameters);
        if (zIsWorkfileFusionAICamera) {
            SharedWorkfileViewModelUpdaterKt.updateSharedWorkfileViewModel(this, getWorkfileViewModel(), getAppViewModel(), getWorkfileBusinessLogic());
        }
        CameraFactory cameraFactory = getCameraFactory();
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        Intent intentCreateCameraIntent = cameraFactory.createCameraIntent(activity, cameraLaunchParameters);
        if (intentCreateCameraIntent.resolveActivity(this.activity.getPackageManager()) == null) {
            throw new CCCException("This device doesn't support native image capture.", null, 2, null);
        }
        if (zIsWorkfileFusionAICamera) {
            TActivity activity2 = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity2, "activity");
            WorkfileFusionAICameraActivityKt.startWorkfileFusionAICameraActivity$default(activity2, cameraLaunchParameters, cameraLaunchParameters.getWorkfileId(), null, 3001, 4, null);
            return;
        }
        try {
            CameraStorageUtil.Companion companion = CameraStorageUtil.INSTANCE;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            fileCreateOutputImageFile = companion.createOutputImageFile(context);
        } catch (Exception e) {
            Tracer.traceError(e, "createFullSizeImageFile", new Object[0]);
            fileCreateOutputImageFile = null;
        }
        if (fileCreateOutputImageFile != null) {
            session.setFileUris(fileCreateOutputImageFile, this.activity);
            intentCreateCameraIntent.putExtra("output", session.getSafeOutputImageUriPair().getExternalUri());
            this.activity.startActivityForResult(intentCreateCameraIntent, 3001);
            return;
        }
        throw new CCCException("Failed to create destination file for captured image.", null, 2, null);
    }

    private final void launchPhotoPicker() {
        this.captureSession = new PhotoCaptureSession(getCaptureContext(), false);
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", getCaptureContext().getAllowMultiPhotoImport());
        intent.setAction("android.intent.action.PICK");
        this.activity.startActivityForResult(Intent.createChooser(intent, "Select Picture"), 3002);
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.framework.ScopedViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        Job job = this.job;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.job = null;
        this.captureSession = null;
        getLoadingViewController().dispose();
        super.onDispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dismissLoadingViewAndDisplayError(final Exception exc, final String str, final Function0<Unit> function0, Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        getLoadingViewController().hide(new Action() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$dismissLoadingViewAndDisplayError$2$1
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                if (!ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc)) {
                    this.analyticsService.mo11315track(new ErrorUnableToAddPhoto(str));
                }
                ApplicationDialog applicationDialog = this.appDialog;
                Exception exc2 = exc;
                String str2 = str;
                final Function0<Unit> function1 = function0;
                final CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                applicationDialog.displayError(exc2, str2, "", new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController$dismissLoadingViewAndDisplayError$2$1.1
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        Function0<Unit> function2 = function1;
                        if (function2 != null) {
                            function2.invoke();
                        }
                        CancellableContinuation<Boolean> cancellableContinuation2 = cancellableContinuation;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation2.resumeWith(Result.m12054constructorimpl(true));
                    }
                });
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
