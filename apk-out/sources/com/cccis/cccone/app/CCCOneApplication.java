package com.cccis.cccone.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.cccis.cccone.BuildConfig;
import com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel;
import com.cccis.cccone.app.camera.fusionai.models.AndroidFuelGaugeClassifierModel;
import com.cccis.cccone.app.camera.fusionai.models.AndroidFuelGaugeDetectorAIModel;
import com.cccis.cccone.app.camera.fusionai.models.AndroidPaddleOCRAIModel;
import com.cccis.cccone.app.camera.fusionai.models.AndroidYoloxNanoAIModel;
import com.cccis.cccone.app.error.CrashReporter;
import com.cccis.cccone.app.pendo.AndroidPendoService;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.preferences.RFSharedPreferences;
import com.cccis.cccone.app.startup.AppStartupUtil;
import com.cccis.cccone.app.tasks.BackgroundTaskServiceConnection;
import com.cccis.cccone.app.ui.IViewControllerComponentProvider;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.events.LocationChangedCompleted;
import com.cccis.cccone.events.LogoutEvent;
import com.cccis.cccone.events.UserAuthenticatedEvent;
import com.cccis.cccone.events.UserLoggedOutEvent;
import com.cccis.cccone.events.UserReauthenticatedEvent;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.modules.error.ErrorReportUploadBackgroundTask;
import com.cccis.cccone.modules.error.ErrorReportUploadBackgroundTaskProcessor;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.authentication.AuthenticationResponse_ExtKt;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.rfmobilex.error.IErrorReportingService;
import com.cccis.cccone.rfmobilex.fusionai.FusionAIModuleKt;
import com.cccis.cccone.rfmobilex.fusionai.models.AIModelRegistry;
import com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader;
import com.cccis.cccone.rfmobilex.timemanagement.TimeManagementModuleKt;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModelFactory;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockInitialModels;
import com.cccis.cccone.services.analytics.AnalyticsServiceKt;
import com.cccis.cccone.services.appInstall.ApplicationPackageChangedEvent;
import com.cccis.cccone.services.appInstall.IApplicationInstallService;
import com.cccis.cccone.services.applicationMigration.ApplicationMigrationService;
import com.cccis.cccone.services.attachment.tasks.AttachmentImportBackgroundTask;
import com.cccis.cccone.services.attachment.tasks.AttachmentImportBackgroundTaskProcessor;
import com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTask;
import com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTaskProcessor;
import com.cccis.cccone.services.attachment.tasks.AttachmentUpsertBackgroundTask;
import com.cccis.cccone.services.attachment.tasks.AttachmentUpsertBackgroundTaskProcessor;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.crashlytics.FabricCrashlyticsAdapter;
import com.cccis.cccone.services.crashlytics.FabricCrashlyticsAdapterImpl;
import com.cccis.cccone.services.notification.IBackgroundPushNotificationService;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.services.settings.RFApplicationSettingsService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.services.userCredentials.UserCredentialService;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.tools.ApplicationUtil;
import com.cccis.cccone.views.ActivityComponent;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.AuthenticatedViewControllerComponent;
import com.cccis.cccone.views.ViewControllerComponent;
import com.cccis.cccone.views.authentication.LoginActivity;
import com.cccis.cccone.views.authentication.pinCode.PinLoginActivity;
import com.cccis.cccone.views.authentication.pinCode.PinResetEvent;
import com.cccis.cccone.views.error.ErrorReportDialogFactory;
import com.cccis.cccone.views.logs.RFTraceWatcher;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.cccone.views.repairMethods.RepairMethodsCache;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerActivity;
import com.cccis.cccone.xrfmobile.AppComponentFactory;
import com.cccis.cccone.xrfmobile.AppModuleKt;
import com.cccis.cccone.xrfmobile.SharedModuleKt;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
import com.cccis.cccone.xrfmobile.app.tracing.ConsoleTraceListener;
import com.cccis.cccone.xrfmobile.app.tracing.RFLogTraceListener;
import com.cccis.cccone.xrfmobile.common.AuthenticatedAppModuleKt;
import com.cccis.cccone.xrfmobile.common.IAuthenticatedAppComponentFactory;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.common.notifications.LocationChangedEvent;
import com.cccis.cccone.xrfmobile.core.CoreModuleKt;
import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import com.cccis.cccone.xrfmobile.core.messaging.EventBus;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.AuthenticatedServiceModuleKt;
import com.cccis.cccone.xrfmobile.services.environment.EnvironmentSetting;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.traceListener.FirebaseErrorTraceListener;
import com.cccis.cccone.xrfmobile.traceListener.WSTErrorTraceListener;
import com.cccis.core.android.tasks.BackgroundTaskService;
import com.cccis.core.android.tasks.IBackgroundTaskProcessorFactory;
import com.cccis.core.android.tasks.IBackgroundTaskService;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.async.AsyncResultCallback;
import com.cccis.framework.core.common.caching.BitmapCache;
import com.cccis.framework.core.common.caching.CacheFileDescriptor;
import com.cccis.framework.core.common.caching.FileSystemCache;
import com.cccis.framework.core.common.caching.SecureBitmapCache;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.core.common.collections.Predicate;
import com.cccis.framework.core.common.dependencyInjection.IActivityComponentProvider;
import com.cccis.framework.core.common.dependencyInjection.IAppComponentProvider;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.core.common.logs.TraceWatcher;
import com.cccis.framework.core.common.objectmodel.Tracer;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import com.cccis.framework.ui.android.ActivityUINavigator;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.CCCApplication;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.jakewharton.threetenabp.AndroidThreeTen;
import com.okta.authfoundation.credential.Token;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.android.ext.android.ComponentCallbackExtKt;
import org.koin.android.ext.koin.KoinExtKt;
import org.koin.core.KoinApplication;
import org.koin.core.context.DefaultContextExtKt;
import org.koin.core.context.GlobalContext;
import org.koin.core.module.Module;

/* JADX INFO: compiled from: CCCOneApplication.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ì\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ¶\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002¶\u0002B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010Í\u0001\u001a\u00020\u0017H\u0002J\t\u0010Î\u0001\u001a\u00020\u0017H\u0016J\t\u0010Ï\u0001\u001a\u00020\u0017H\u0002J\t\u0010Ð\u0001\u001a\u00020\u0017H\u0002J\u0013\u0010Ñ\u0001\u001a\u00020\u00172\b\u0010Ò\u0001\u001a\u00030Ó\u0001H\u0007J\t\u0010Ô\u0001\u001a\u00020\u0017H\u0002J\t\u0010Õ\u0001\u001a\u00020\u0017H\u0014J\t\u0010Ö\u0001\u001a\u00020\u0017H\u0002J\t\u0010×\u0001\u001a\u00020\u0017H\u0002J\t\u0010Ø\u0001\u001a\u00020\u0017H\u0002J\u0013\u0010Ù\u0001\u001a\u00020\u00172\b\u0010Ò\u0001\u001a\u00030Ú\u0001H\u0007J\t\u0010ß\u0001\u001a\u00020\u0017H\u0002J\t\u0010à\u0001\u001a\u00020\u0017H\u0014J\t\u0010á\u0001\u001a\u00020\u0017H\u0014J\u0013\u0010â\u0001\u001a\u00020\u00172\b\u0010Ò\u0001\u001a\u00030ã\u0001H\u0007J\u0013\u0010ä\u0001\u001a\u00020\u00172\b\u0010Ò\u0001\u001a\u00030å\u0001H\u0007J\u0013\u0010æ\u0001\u001a\u00020\u00172\b\u0010Ò\u0001\u001a\u00030ç\u0001H\u0007J\u0013\u0010è\u0001\u001a\u00020\u00172\b\u0010Ò\u0001\u001a\u00030é\u0001H\u0007J\u001e\u0010ê\u0001\u001a\u00020\u00172\b\u0010ë\u0001\u001a\u00030ì\u00012\t\b\u0002\u0010í\u0001\u001a\u00020\u001eH\u0002J\u0016\u0010ô\u0001\u001a\u00020\u00172\r\u0010õ\u0001\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0012\u0010ö\u0001\u001a\u00020\u001e2\u0007\u0010÷\u0001\u001a\u00020\fH\u0002J \u0010ø\u0001\u001a\u00020\u00172\n\u0010ë\u0001\u001a\u0005\u0018\u00010ì\u00012\t\b\u0002\u0010í\u0001\u001a\u00020\u001eH\u0002J8\u0010ù\u0001\u001a\u00020\u00172\b\u0010ë\u0001\u001a\u00030ì\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010ú\u0001\u001a\u00030û\u00012\n\u0010ü\u0001\u001a\u0005\u0018\u00010ý\u0001H\u0082@¢\u0006\u0003\u0010þ\u0001J\t\u0010ÿ\u0001\u001a\u00020\u0017H\u0002J\u000f\u0010\u0080\u0002\u001a\u00020\u0013H\u0000¢\u0006\u0003\b\u0081\u0002J\t\u0010\u0082\u0002\u001a\u00020\u0017H\u0002J\u001f\u0010\u0083\u0002\u001a\u00020\u00172\n\u0010ü\u0001\u001a\u0005\u0018\u00010ý\u00012\b\u0010ë\u0001\u001a\u00030ì\u0001H\u0002J\t\u0010\u0084\u0002\u001a\u00020\u0017H\u0014J\u001e\u0010\u0085\u0002\u001a\u00020\u00172\u0007\u0010÷\u0001\u001a\u00020\f2\n\u0010\u0086\u0002\u001a\u0005\u0018\u00010\u0087\u0002H\u0016J\u0012\u0010\u0088\u0002\u001a\u00020\u00172\u0007\u0010÷\u0001\u001a\u00020\fH\u0016J\u0012\u0010\u0089\u0002\u001a\u00020\u00172\u0007\u0010÷\u0001\u001a\u00020\fH\u0016J\t\u0010\u008d\u0002\u001a\u00020\u0017H\u0002J\t\u0010\u008e\u0002\u001a\u00020\u001eH\u0002J\t\u0010\u008f\u0002\u001a\u00020\u0017H\u0002J\u0013\u0010\u0090\u0002\u001a\u00020\u00172\b\u0010\u0091\u0002\u001a\u00030Ü\u0001H\u0002J\u0012\u0010\u0092\u0002\u001a\u00020\u00172\u0007\u0010÷\u0001\u001a\u00020\fH\u0002J\u0012\u0010\u0093\u0002\u001a\u00020\u00172\u0007\u0010÷\u0001\u001a\u00020\fH\u0016J\u0012\u0010\u0094\u0002\u001a\u00020\u00172\u0007\u0010÷\u0001\u001a\u00020\fH\u0016J\u001c\u0010\u0095\u0002\u001a\u00020\u00172\u0007\u0010÷\u0001\u001a\u00020\f2\b\u0010\u0096\u0002\u001a\u00030\u0087\u0002H\u0016J\u0012\u0010\u0097\u0002\u001a\u00020\u00172\u0007\u0010÷\u0001\u001a\u00020\fH\u0016J\t\u0010\u0098\u0002\u001a\u00020\u0017H\u0016J\u0013\u0010\u0099\u0002\u001a\u00020\u00172\b\u0010\u009a\u0002\u001a\u00030\u009b\u0002H\u0016J\t\u0010\u009c\u0002\u001a\u00020\u0017H\u0002J\t\u0010\u009d\u0002\u001a\u00020\u0017H\u0002J\t\u0010\u009e\u0002\u001a\u00020\u0017H\u0002J\t\u0010\u009f\u0002\u001a\u00020\u0017H\u0002J\t\u0010 \u0002\u001a\u00020\u0017H\u0002J\t\u0010¡\u0002\u001a\u00020\u0017H\u0002J\u001f\u0010¦\u0002\u001a\u00020\u00172\b\u0010§\u0002\u001a\u00030¨\u00022\n\u0010©\u0002\u001a\u0005\u0018\u00010ª\u0002H\u0016J\u0016\u0010«\u0002\u001a\u00030ª\u00022\n\u0010¬\u0002\u001a\u0005\u0018\u00010ª\u0002H\u0016J\u0013\u0010°\u0002\u001a\u00030ª\u00022\u0007\u0010÷\u0001\u001a\u00020\fH\u0016J#\u0010±\u0002\u001a\u0005\u0018\u00010ª\u00022\u0015\u0010²\u0002\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0005\u0012\u00030´\u00020³\u0002H\u0016J\t\u0010µ\u0002\u001a\u00020\u0017H\u0016R*\u0010\t\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0014\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0017 \u0018*\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00160\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u0004\u0018\u00010\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u00107\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010=\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001e\u0010C\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010I\u001a\u00020JX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001a\u0010O\u001a\u00020PX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010U\u001a\u00020VX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001a\u0010[\u001a\u00020\\X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001a\u0010a\u001a\u00020bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001a\u0010g\u001a\u00020hX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u001e\u0010m\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u001e\u0010s\u001a\u00020t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u001e\u0010y\u001a\u00020z8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R#\u0010\u007f\u001a\u00030\u0080\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R \u0010\u0085\u0001\u001a\u00030\u0086\u0001X\u0086.¢\u0006\u0012\n\u0000\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R$\u0010\u008b\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R(\u0010\u0091\u0001\u001a\u0007\u0012\u0002\b\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R \u0010\u0097\u0001\u001a\u00030\u0098\u0001X\u0086.¢\u0006\u0012\n\u0000\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R$\u0010\u009d\u0001\u001a\u00030\u009e\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R$\u0010£\u0001\u001a\u00030¤\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R$\u0010©\u0001\u001a\u00030ª\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R$\u0010¯\u0001\u001a\u00030°\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R$\u0010µ\u0001\u001a\u00030¶\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R$\u0010»\u0001\u001a\u00030¼\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R(\u0010Á\u0001\u001a\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010Â\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R$\u0010Ç\u0001\u001a\u00030È\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R\u0017\u0010Û\u0001\u001a\u0005\u0018\u00010Ü\u00018F¢\u0006\b\u001a\u0006\bÝ\u0001\u0010Þ\u0001R\u0015\u0010î\u0001\u001a\u0004\u0018\u00010\"8F¢\u0006\u0007\u001a\u0005\bï\u0001\u0010$R\u0017\u0010ð\u0001\u001a\u0005\u0018\u00010ñ\u00018F¢\u0006\b\u001a\u0006\bò\u0001\u0010ó\u0001R\u0017\u0010\u008a\u0002\u001a\u00020\u00178BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008b\u0002\u0010\u008c\u0002R\u0018\u0010¢\u0002\u001a\u00030£\u0002X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b¤\u0002\u0010¥\u0002R\u0018\u0010\u00ad\u0002\u001a\u00030ª\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b®\u0002\u0010¯\u0002¨\u0006·\u0002"}, d2 = {"Lcom/cccis/cccone/app/CCCOneApplication;", "Lcom/cccis/framework/ui/android/CCCApplication;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroidx/lifecycle/ViewModelStoreOwner;", "Lcom/cccis/framework/core/common/dependencyInjection/IAppComponentProvider;", "Lcom/cccis/framework/core/common/dependencyInjection/IActivityComponentProvider;", "Lcom/cccis/cccone/app/ui/IViewControllerComponentProvider;", "<init>", "()V", "photoCaptureActivityTypes", "Ljava/util/ArrayList;", "Ljava/lang/Class;", "Landroid/app/Activity;", "Lkotlin/collections/ArrayList;", "userComponent", "Lcom/cccis/cccone/app/UserComponent;", "authenticatedModuleMutex", "Lkotlinx/coroutines/sync/Mutex;", "timeManagementRefreshJob", "Lkotlinx/coroutines/Job;", "_authenticatedModulesReady", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlinx/coroutines/CompletableDeferred;", "", "kotlin.jvm.PlatformType", "authenticatedModulesReady", "Lkotlinx/coroutines/Deferred;", "getAuthenticatedModulesReady", "()Lkotlinx/coroutines/Deferred;", "hasAuthenticatedComponent", "", "getHasAuthenticatedComponent", "()Z", "currentUserSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getCurrentUserSettingsService$androidApp", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "tracer", "Lcom/cccis/framework/core/common/objectmodel/Tracer;", "getTracer", "()Lcom/cccis/framework/core/common/objectmodel/Tracer;", "setTracer", "(Lcom/cccis/framework/core/common/objectmodel/Tracer;)V", "backgroundTaskServiceConnection", "Lcom/cccis/cccone/app/tasks/BackgroundTaskServiceConnection;", "getBackgroundTaskServiceConnection", "()Lcom/cccis/cccone/app/tasks/BackgroundTaskServiceConnection;", "setBackgroundTaskServiceConnection", "(Lcom/cccis/cccone/app/tasks/BackgroundTaskServiceConnection;)V", "backgroundTaskProcessFactory", "Lcom/cccis/core/android/tasks/IBackgroundTaskProcessorFactory;", "getBackgroundTaskProcessFactory", "()Lcom/cccis/core/android/tasks/IBackgroundTaskProcessorFactory;", "setBackgroundTaskProcessFactory", "(Lcom/cccis/core/android/tasks/IBackgroundTaskProcessorFactory;)V", "passcodeService", "Lcom/cccis/cccone/services/passcode/PasscodeService;", "getPasscodeService", "()Lcom/cccis/cccone/services/passcode/PasscodeService;", "setPasscodeService", "(Lcom/cccis/cccone/services/passcode/PasscodeService;)V", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalyticsService", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "appViewModelProvider", "Lcom/cccis/cccone/app/IAppViewModelProvider;", "getAppViewModelProvider", "()Lcom/cccis/cccone/app/IAppViewModelProvider;", "setAppViewModelProvider", "(Lcom/cccis/cccone/app/IAppViewModelProvider;)V", "traceWatcher", "Lcom/cccis/framework/core/common/logs/TraceWatcher;", "getTraceWatcher", "()Lcom/cccis/framework/core/common/logs/TraceWatcher;", "setTraceWatcher", "(Lcom/cccis/framework/core/common/logs/TraceWatcher;)V", "crashlyticsAdapter", "Lcom/cccis/cccone/services/crashlytics/FabricCrashlyticsAdapter;", "getCrashlyticsAdapter", "()Lcom/cccis/cccone/services/crashlytics/FabricCrashlyticsAdapter;", "setCrashlyticsAdapter", "(Lcom/cccis/cccone/services/crashlytics/FabricCrashlyticsAdapter;)V", "sharedPreferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getSharedPreferences", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setSharedPreferences", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "getPendoService", "()Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "setPendoService", "(Lcom/cccis/cccone/app/pendo/IAndroidPendoService;)V", "bitmapCache", "Lcom/cccis/framework/core/common/caching/BitmapCache;", "getBitmapCache", "()Lcom/cccis/framework/core/common/caching/BitmapCache;", "setBitmapCache", "(Lcom/cccis/framework/core/common/caching/BitmapCache;)V", "secureBitmapCache", "Lcom/cccis/framework/core/common/caching/SecureBitmapCache;", "getSecureBitmapCache", "()Lcom/cccis/framework/core/common/caching/SecureBitmapCache;", "setSecureBitmapCache", "(Lcom/cccis/framework/core/common/caching/SecureBitmapCache;)V", "svgCache", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;", "getSvgCache", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;", "setSvgCache", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;)V", "authenticationService", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "getAuthenticationService", "()Lcom/cccis/cccone/services/authentication/AuthenticationService;", "setAuthenticationService", "(Lcom/cccis/cccone/services/authentication/AuthenticationService;)V", "sharedStateManager", "Lcom/cccis/framework/core/common/app/SharedStateManager;", "getSharedStateManager", "()Lcom/cccis/framework/core/common/app/SharedStateManager;", "setSharedStateManager", "(Lcom/cccis/framework/core/common/app/SharedStateManager;)V", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "getAuthenticationResponseProvider", "()Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "setAuthenticationResponseProvider", "(Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;)V", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/FileSystemCache;", "getFileSystemCache", "()Lcom/cccis/framework/core/common/caching/FileSystemCache;", "setFileSystemCache", "(Lcom/cccis/framework/core/common/caching/FileSystemCache;)V", "appSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "getAppSettingsService", "()Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "setAppSettingsService", "(Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;)V", "applicationMigrationService", "Lcom/cccis/cccone/services/applicationMigration/ApplicationMigrationService;", "getApplicationMigrationService", "()Lcom/cccis/cccone/services/applicationMigration/ApplicationMigrationService;", "setApplicationMigrationService", "(Lcom/cccis/cccone/services/applicationMigration/ApplicationMigrationService;)V", "userCredentialService", "Lcom/cccis/cccone/services/userCredentials/UserCredentialService;", "getUserCredentialService", "()Lcom/cccis/cccone/services/userCredentials/UserCredentialService;", "setUserCredentialService", "(Lcom/cccis/cccone/services/userCredentials/UserCredentialService;)V", "appInstallService", "Lcom/cccis/cccone/services/appInstall/IApplicationInstallService;", "getAppInstallService", "()Lcom/cccis/cccone/services/appInstall/IApplicationInstallService;", "setAppInstallService", "(Lcom/cccis/cccone/services/appInstall/IApplicationInstallService;)V", "pushNotificationService", "Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "getPushNotificationService", "()Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "setPushNotificationService", "(Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;)V", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "appStartupUtil", "Lcom/cccis/cccone/app/startup/AppStartupUtil;", "getAppStartupUtil", "()Lcom/cccis/cccone/app/startup/AppStartupUtil;", "setAppStartupUtil", "(Lcom/cccis/cccone/app/startup/AppStartupUtil;)V", "lastForegroundActivityRef", "Ljava/lang/ref/WeakReference;", "getLastForegroundActivityRef", "()Ljava/lang/ref/WeakReference;", "setLastForegroundActivityRef", "(Ljava/lang/ref/WeakReference;)V", "repairMethodsCache", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;", "getRepairMethodsCache", "()Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;", "setRepairMethodsCache", "(Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;)V", "configureCommonDependencies", "onCreate", "configureKMP", "preloadFusionAIModelsAsync", "onLocationChangedCompleted", "event", "Lcom/cccis/cccone/events/LocationChangedCompleted;", "configureSharedDI", "onConfigure", "configureSharedBuildConfig", "configureSharedTracing", "configureSharedServices", "onAppPackageChanged", "Lcom/cccis/cccone/services/appInstall/ApplicationPackageChangedEvent;", "foregroundActivity", "Landroid/content/Context;", "getForegroundActivity", "()Landroid/content/Context;", "configurePushNotifications", "onConfigureTracing", "onPreConfigure", "onUserLoggedOut", "Lcom/cccis/cccone/events/UserLoggedOutEvent;", "onPinReset", "Lcom/cccis/cccone/views/authentication/pinCode/PinResetEvent;", "onUserReauthenticated", "Lcom/cccis/cccone/events/UserReauthenticatedEvent;", "onUserAuthenticated", "Lcom/cccis/cccone/events/UserAuthenticatedEvent;", "onUserAuthenticatedInternal", "authenticationResponse", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "isReauthentication", "userSettingsService", "getUserSettingsService", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "getWorkfileSearchService", "()Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "registerPhotoCaptureActivityType", "activityType", "isPhotoCaptureActivity", "activity", "configureAuthenticatedServices", "createSharedAuthenticatedModules", "oktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "(Lcom/cccis/cccone/domainobjects/AuthenticationResponse;Lcom/cccis/cccone/app/UserComponent;Lcom/cccis/cccone/services/sso/IOktaService;Lcom/cccis/cccone/app/AppViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadTimeManagementModule", "startTimeManagementRefresh", "startTimeManagementRefresh$androidApp", "resetTimeManagementRefresh", "setupSharedAppViewModel", "onPostConfigure", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityResumed", "notificationTokenIfNecessary", "getNotificationTokenIfNecessary", "()Lkotlin/Unit;", "forceReauthenticationIfNecessary", "verifyFileSystemAccess", "ensureCache", "displayFileSystemError", "context", "processLastCrashReportAsync", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", "onLowMemory", "onTrimMemory", FirebaseAnalytics.Param.LEVEL, "", "configureStaticData", "registerBackgroundTaskProcessors", "registerApplicationMigrationSteps", "createBackgroundTaskService", "cleanBitmapCacheAsync", "cleanSVGCacheAsync", "viewModelStore", "Landroidx/lifecycle/ViewModelStore;", "getViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "inject", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "appComponent", "getAppComponent", "()Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "getActivityComponent", "getViewControllerComponent", "viewController", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/view/View;", "handleInterruptedException", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCOneApplication extends CCCApplication implements Application.ActivityLifecycleCallbacks, ViewModelStoreOwner, IAppComponentProvider, IActivityComponentProvider, IViewControllerComponentProvider {
    private static CCCOneApplication instance;
    public IAnalyticsService analyticsService;

    @Inject
    public IApplicationInstallService appInstallService;
    public ApplicationSettingsService appSettingsService;

    @Inject
    public AppStartupUtil appStartupUtil;
    public IAppViewModelProvider appViewModelProvider;

    @Inject
    public ApplicationMigrationService applicationMigrationService;

    @Inject
    public AssetManager assetManager;

    @Inject
    public AuthenticationResponseProvider authenticationResponseProvider;

    @Inject
    public AuthenticationService authenticationService;

    @Inject
    public IBackgroundTaskProcessorFactory backgroundTaskProcessFactory;

    @Inject
    public BackgroundTaskServiceConnection backgroundTaskServiceConnection;

    @Inject
    public BitmapCache bitmapCache;
    public FabricCrashlyticsAdapter crashlyticsAdapter;

    @Inject
    public Bus eventBus;

    @Inject
    public FileSystemCache<?> fileSystemCache;
    private WeakReference<Activity> lastForegroundActivityRef;

    @Inject
    public NetworkConnectivityService networkConnectivityService;

    @Inject
    public PasscodeService passcodeService;
    public IAndroidPendoService pendoService;

    @Inject
    public IBackgroundPushNotificationService pushNotificationService;

    @Inject
    public RepairMethodsCache repairMethodsCache;

    @Inject
    public SecureBitmapCache secureBitmapCache;
    public IRFSharedPreferences sharedPreferences;
    public SharedStateManager sharedStateManager;

    @Inject
    public SVGCache svgCache;
    private Job timeManagementRefreshJob;
    public TraceWatcher traceWatcher;

    @Inject
    public Tracer tracer;
    private UserComponent userComponent;

    @Inject
    public UserCredentialService userCredentialService;
    private final ViewModelStore viewModelStore;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final ArrayList<Class<Activity>> photoCaptureActivityTypes = new ArrayList<>();
    private final Mutex authenticatedModuleMutex = MutexKt.Mutex$default(false, 1, null);
    private final AtomicReference<CompletableDeferred<Unit>> _authenticatedModulesReady = new AtomicReference<>(CompletableDeferredKt.CompletableDeferred$default(null, 1, null));

    /* JADX INFO: renamed from: com.cccis.cccone.app.CCCOneApplication$createSharedAuthenticatedModules$1, reason: invalid class name */
    /* JADX INFO: compiled from: CCCOneApplication.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.CCCOneApplication", f = "CCCOneApplication.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {576}, m = "createSharedAuthenticatedModules", n = {"authenticationResponse", "userComponent", "oktaService", "appViewModel", "authenticatedAppComponentFactory", "json", "sharedAuthenticationResponse"}, nl = {575}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CCCOneApplication.this.createSharedAuthenticatedModules(null, null, null, null, this);
        }
    }

    @JvmStatic
    public static final CCCOneApplication getCCCOneApplication(Context context) {
        return INSTANCE.getCCCOneApplication(context);
    }

    @Override // com.cccis.framework.ui.android.CCCApplication, com.cccis.framework.core.android.exceptions.UncaughtExceptionInterruptedDelegate
    public void handleInterruptedException() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    public CCCOneApplication() {
        configureSharedBuildConfig();
        configureSharedDI();
        this.viewModelStore = new ViewModelStore();
    }

    public final Deferred<Unit> getAuthenticatedModulesReady() {
        CompletableDeferred<Unit> completableDeferred = this._authenticatedModulesReady.get();
        Intrinsics.checkNotNullExpressionValue(completableDeferred, "get(...)");
        return completableDeferred;
    }

    public final boolean getHasAuthenticatedComponent() {
        return this.userComponent != null;
    }

    public final UserSettingsService getCurrentUserSettingsService$androidApp() {
        UserComponent userComponent = this.userComponent;
        if (userComponent != null) {
            return userComponent.getUserSettingsService();
        }
        return null;
    }

    public final AssetManager getAssetManager() {
        AssetManager assetManager = this.assetManager;
        if (assetManager != null) {
            return assetManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetManager");
        return null;
    }

    public final void setAssetManager(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "<set-?>");
        this.assetManager = assetManager;
    }

    public final Bus getEventBus() {
        Bus bus = this.eventBus;
        if (bus != null) {
            return bus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventBus");
        return null;
    }

    public final void setEventBus(Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "<set-?>");
        this.eventBus = bus;
    }

    public final Tracer getTracer() {
        Tracer tracer = this.tracer;
        if (tracer != null) {
            return tracer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracer");
        return null;
    }

    public final void setTracer(Tracer tracer) {
        Intrinsics.checkNotNullParameter(tracer, "<set-?>");
        this.tracer = tracer;
    }

    public final BackgroundTaskServiceConnection getBackgroundTaskServiceConnection() {
        BackgroundTaskServiceConnection backgroundTaskServiceConnection = this.backgroundTaskServiceConnection;
        if (backgroundTaskServiceConnection != null) {
            return backgroundTaskServiceConnection;
        }
        Intrinsics.throwUninitializedPropertyAccessException("backgroundTaskServiceConnection");
        return null;
    }

    public final void setBackgroundTaskServiceConnection(BackgroundTaskServiceConnection backgroundTaskServiceConnection) {
        Intrinsics.checkNotNullParameter(backgroundTaskServiceConnection, "<set-?>");
        this.backgroundTaskServiceConnection = backgroundTaskServiceConnection;
    }

    public final IBackgroundTaskProcessorFactory getBackgroundTaskProcessFactory() {
        IBackgroundTaskProcessorFactory iBackgroundTaskProcessorFactory = this.backgroundTaskProcessFactory;
        if (iBackgroundTaskProcessorFactory != null) {
            return iBackgroundTaskProcessorFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("backgroundTaskProcessFactory");
        return null;
    }

    public final void setBackgroundTaskProcessFactory(IBackgroundTaskProcessorFactory iBackgroundTaskProcessorFactory) {
        Intrinsics.checkNotNullParameter(iBackgroundTaskProcessorFactory, "<set-?>");
        this.backgroundTaskProcessFactory = iBackgroundTaskProcessorFactory;
    }

    public final PasscodeService getPasscodeService() {
        PasscodeService passcodeService = this.passcodeService;
        if (passcodeService != null) {
            return passcodeService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("passcodeService");
        return null;
    }

    public final void setPasscodeService(PasscodeService passcodeService) {
        Intrinsics.checkNotNullParameter(passcodeService, "<set-?>");
        this.passcodeService = passcodeService;
    }

    public final IAnalyticsService getAnalyticsService() {
        IAnalyticsService iAnalyticsService = this.analyticsService;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsService");
        return null;
    }

    public final void setAnalyticsService(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analyticsService = iAnalyticsService;
    }

    public final IAppViewModelProvider getAppViewModelProvider() {
        IAppViewModelProvider iAppViewModelProvider = this.appViewModelProvider;
        if (iAppViewModelProvider != null) {
            return iAppViewModelProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModelProvider");
        return null;
    }

    public final void setAppViewModelProvider(IAppViewModelProvider iAppViewModelProvider) {
        Intrinsics.checkNotNullParameter(iAppViewModelProvider, "<set-?>");
        this.appViewModelProvider = iAppViewModelProvider;
    }

    public final TraceWatcher getTraceWatcher() {
        TraceWatcher traceWatcher = this.traceWatcher;
        if (traceWatcher != null) {
            return traceWatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("traceWatcher");
        return null;
    }

    public final void setTraceWatcher(TraceWatcher traceWatcher) {
        Intrinsics.checkNotNullParameter(traceWatcher, "<set-?>");
        this.traceWatcher = traceWatcher;
    }

    public final FabricCrashlyticsAdapter getCrashlyticsAdapter() {
        FabricCrashlyticsAdapter fabricCrashlyticsAdapter = this.crashlyticsAdapter;
        if (fabricCrashlyticsAdapter != null) {
            return fabricCrashlyticsAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashlyticsAdapter");
        return null;
    }

    public final void setCrashlyticsAdapter(FabricCrashlyticsAdapter fabricCrashlyticsAdapter) {
        Intrinsics.checkNotNullParameter(fabricCrashlyticsAdapter, "<set-?>");
        this.crashlyticsAdapter = fabricCrashlyticsAdapter;
    }

    public final IRFSharedPreferences getSharedPreferences() {
        IRFSharedPreferences iRFSharedPreferences = this.sharedPreferences;
        if (iRFSharedPreferences != null) {
            return iRFSharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    public final void setSharedPreferences(IRFSharedPreferences iRFSharedPreferences) {
        Intrinsics.checkNotNullParameter(iRFSharedPreferences, "<set-?>");
        this.sharedPreferences = iRFSharedPreferences;
    }

    public final IAndroidPendoService getPendoService() {
        IAndroidPendoService iAndroidPendoService = this.pendoService;
        if (iAndroidPendoService != null) {
            return iAndroidPendoService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pendoService");
        return null;
    }

    public final void setPendoService(IAndroidPendoService iAndroidPendoService) {
        Intrinsics.checkNotNullParameter(iAndroidPendoService, "<set-?>");
        this.pendoService = iAndroidPendoService;
    }

    public final BitmapCache getBitmapCache() {
        BitmapCache bitmapCache = this.bitmapCache;
        if (bitmapCache != null) {
            return bitmapCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bitmapCache");
        return null;
    }

    public final void setBitmapCache(BitmapCache bitmapCache) {
        Intrinsics.checkNotNullParameter(bitmapCache, "<set-?>");
        this.bitmapCache = bitmapCache;
    }

    public final SecureBitmapCache getSecureBitmapCache() {
        SecureBitmapCache secureBitmapCache = this.secureBitmapCache;
        if (secureBitmapCache != null) {
            return secureBitmapCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secureBitmapCache");
        return null;
    }

    public final void setSecureBitmapCache(SecureBitmapCache secureBitmapCache) {
        Intrinsics.checkNotNullParameter(secureBitmapCache, "<set-?>");
        this.secureBitmapCache = secureBitmapCache;
    }

    public final SVGCache getSvgCache() {
        SVGCache sVGCache = this.svgCache;
        if (sVGCache != null) {
            return sVGCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("svgCache");
        return null;
    }

    public final void setSvgCache(SVGCache sVGCache) {
        Intrinsics.checkNotNullParameter(sVGCache, "<set-?>");
        this.svgCache = sVGCache;
    }

    public final AuthenticationService getAuthenticationService() {
        AuthenticationService authenticationService = this.authenticationService;
        if (authenticationService != null) {
            return authenticationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationService");
        return null;
    }

    public final void setAuthenticationService(AuthenticationService authenticationService) {
        Intrinsics.checkNotNullParameter(authenticationService, "<set-?>");
        this.authenticationService = authenticationService;
    }

    public final SharedStateManager getSharedStateManager() {
        SharedStateManager sharedStateManager = this.sharedStateManager;
        if (sharedStateManager != null) {
            return sharedStateManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedStateManager");
        return null;
    }

    public final void setSharedStateManager(SharedStateManager sharedStateManager) {
        Intrinsics.checkNotNullParameter(sharedStateManager, "<set-?>");
        this.sharedStateManager = sharedStateManager;
    }

    public final AuthenticationResponseProvider getAuthenticationResponseProvider() {
        AuthenticationResponseProvider authenticationResponseProvider = this.authenticationResponseProvider;
        if (authenticationResponseProvider != null) {
            return authenticationResponseProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationResponseProvider");
        return null;
    }

    public final void setAuthenticationResponseProvider(AuthenticationResponseProvider authenticationResponseProvider) {
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "<set-?>");
        this.authenticationResponseProvider = authenticationResponseProvider;
    }

    public final FileSystemCache<?> getFileSystemCache() {
        FileSystemCache<?> fileSystemCache = this.fileSystemCache;
        if (fileSystemCache != null) {
            return fileSystemCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fileSystemCache");
        return null;
    }

    public final void setFileSystemCache(FileSystemCache<?> fileSystemCache) {
        Intrinsics.checkNotNullParameter(fileSystemCache, "<set-?>");
        this.fileSystemCache = fileSystemCache;
    }

    public final ApplicationSettingsService getAppSettingsService() {
        ApplicationSettingsService applicationSettingsService = this.appSettingsService;
        if (applicationSettingsService != null) {
            return applicationSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appSettingsService");
        return null;
    }

    public final void setAppSettingsService(ApplicationSettingsService applicationSettingsService) {
        Intrinsics.checkNotNullParameter(applicationSettingsService, "<set-?>");
        this.appSettingsService = applicationSettingsService;
    }

    public final ApplicationMigrationService getApplicationMigrationService() {
        ApplicationMigrationService applicationMigrationService = this.applicationMigrationService;
        if (applicationMigrationService != null) {
            return applicationMigrationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("applicationMigrationService");
        return null;
    }

    public final void setApplicationMigrationService(ApplicationMigrationService applicationMigrationService) {
        Intrinsics.checkNotNullParameter(applicationMigrationService, "<set-?>");
        this.applicationMigrationService = applicationMigrationService;
    }

    public final UserCredentialService getUserCredentialService() {
        UserCredentialService userCredentialService = this.userCredentialService;
        if (userCredentialService != null) {
            return userCredentialService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userCredentialService");
        return null;
    }

    public final void setUserCredentialService(UserCredentialService userCredentialService) {
        Intrinsics.checkNotNullParameter(userCredentialService, "<set-?>");
        this.userCredentialService = userCredentialService;
    }

    public final IApplicationInstallService getAppInstallService() {
        IApplicationInstallService iApplicationInstallService = this.appInstallService;
        if (iApplicationInstallService != null) {
            return iApplicationInstallService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appInstallService");
        return null;
    }

    public final void setAppInstallService(IApplicationInstallService iApplicationInstallService) {
        Intrinsics.checkNotNullParameter(iApplicationInstallService, "<set-?>");
        this.appInstallService = iApplicationInstallService;
    }

    public final IBackgroundPushNotificationService getPushNotificationService() {
        IBackgroundPushNotificationService iBackgroundPushNotificationService = this.pushNotificationService;
        if (iBackgroundPushNotificationService != null) {
            return iBackgroundPushNotificationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pushNotificationService");
        return null;
    }

    public final void setPushNotificationService(IBackgroundPushNotificationService iBackgroundPushNotificationService) {
        Intrinsics.checkNotNullParameter(iBackgroundPushNotificationService, "<set-?>");
        this.pushNotificationService = iBackgroundPushNotificationService;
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

    public final AppStartupUtil getAppStartupUtil() {
        AppStartupUtil appStartupUtil = this.appStartupUtil;
        if (appStartupUtil != null) {
            return appStartupUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appStartupUtil");
        return null;
    }

    public final void setAppStartupUtil(AppStartupUtil appStartupUtil) {
        Intrinsics.checkNotNullParameter(appStartupUtil, "<set-?>");
        this.appStartupUtil = appStartupUtil;
    }

    public final WeakReference<Activity> getLastForegroundActivityRef() {
        return this.lastForegroundActivityRef;
    }

    public final void setLastForegroundActivityRef(WeakReference<Activity> weakReference) {
        this.lastForegroundActivityRef = weakReference;
    }

    public final RepairMethodsCache getRepairMethodsCache() {
        RepairMethodsCache repairMethodsCache = this.repairMethodsCache;
        if (repairMethodsCache != null) {
            return repairMethodsCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repairMethodsCache");
        return null;
    }

    public final void setRepairMethodsCache(RepairMethodsCache repairMethodsCache) {
        Intrinsics.checkNotNullParameter(repairMethodsCache, "<set-?>");
        this.repairMethodsCache = repairMethodsCache;
    }

    private final void configureCommonDependencies() {
        CCCOneApplication cCCOneApplication = this;
        setAppSettingsService(new RFApplicationSettingsService(new SecureFileSystemCache(cCCOneApplication)));
        getAppSettingsService().initialize();
        setAppViewModelProvider(new AppViewModelProvider());
        setAnalyticsService(new AnalyticsServiceKt(cCCOneApplication, getAppViewModelProvider()));
        setSharedStateManager(new SharedStateManager());
        CCCOneApplication cCCOneApplication2 = this;
        setSharedPreferences(new RFSharedPreferences.Factory("CCC").create(cCCOneApplication2));
        FabricCrashlyticsAdapterImpl fabricCrashlyticsAdapterImpl = new FabricCrashlyticsAdapterImpl();
        fabricCrashlyticsAdapterImpl.initialize();
        setCrashlyticsAdapter(fabricCrashlyticsAdapterImpl);
        setPendoService(new AndroidPendoService(cCCOneApplication2, getAppViewModelProvider()));
    }

    @Override // com.cccis.framework.ui.android.CCCApplication, android.app.Application
    public void onCreate() {
        instance = this;
        try {
            configureKMP();
        } catch (Exception e) {
            com.cccis.framework.core.common.api.Tracer.traceError(e, "Failed to configure KMP", new Object[0]);
        }
        super.onCreate();
        AppCompatDelegate.setDefaultNightMode(1);
        getPendoService().configurePendo(((IEnvironmentSettingsService) AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null)).getSelectedEnvironment().getPendoConfig().getKey());
    }

    private final void configureKMP() throws IOException {
        configureCommonDependencies();
        DefaultContextExtKt.loadKoinModules((List<Module>) CollectionsKt.listOf((Object[]) new Module[]{AppModuleKt.createAppModule(new AppComponentFactory(this, getAppSettingsService(), getSharedPreferences(), getAnalyticsService(), getPendoService())), SharedModuleKt.getSharedModule(), FusionAIModuleKt.fusionAIModule()}));
        configureSharedTracing();
        configureSharedServices();
        preloadFusionAIModelsAsync();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.CCCOneApplication$preloadFusionAIModelsAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CCCOneApplication.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.CCCOneApplication$preloadFusionAIModelsAsync$1", f = "CCCOneApplication.kt", i = {0}, l = {325}, m = "invokeSuspend", n = {"fusionAIModelLoader"}, nl = {326}, s = {"L$0"}, v = 2)
    static final class C08331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C08331(Continuation<? super C08331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CCCOneApplication.this.new C08331(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FusionAIModelLoader fusionAIModelLoader = (FusionAIModelLoader) AndroidKoinScopeExtKt.getKoinScope(CCCOneApplication.this).get(Reflection.getOrCreateKotlinClass(FusionAIModelLoader.class), null, null);
                    AIModelRegistry.INSTANCE.register(AndroidAutoLabelAIModel.INSTANCE);
                    AIModelRegistry.INSTANCE.register(AndroidYoloxNanoAIModel.INSTANCE);
                    AIModelRegistry.INSTANCE.register(AndroidPaddleOCRAIModel.INSTANCE);
                    AIModelRegistry.INSTANCE.register(AndroidFuelGaugeDetectorAIModel.INSTANCE);
                    AIModelRegistry.INSTANCE.register(AndroidFuelGaugeClassifierModel.INSTANCE);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(fusionAIModelLoader);
                    this.label = 1;
                    if (fusionAIModelLoader.loadCachedModels(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                TracerKt.getTracerX().traceError("Unable to preload cached fusion AI models", KMPErrorFactory.INSTANCE.createError(e));
            }
            return Unit.INSTANCE;
        }
    }

    private final void preloadFusionAIModelsAsync() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new C08331(null), 3, null);
    }

    @Subscribe
    public final void onLocationChangedCompleted(LocationChangedCompleted event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((EventBus) AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(EventBus.class), null, null)).publish(new LocationChangedEvent(event.repairFacility.id));
    }

    private final void configureSharedDI() {
        if (GlobalContext.INSTANCE.getOrNull() == null) {
            DefaultContextExtKt.startKoin((Function1<? super KoinApplication, Unit>) new Function1() { // from class: com.cccis.cccone.app.CCCOneApplication$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CCCOneApplication.configureSharedDI$lambda$0(this.f$0, (KoinApplication) obj);
                }
            });
        }
    }

    static final Unit configureSharedDI$lambda$0(CCCOneApplication cCCOneApplication, KoinApplication startKoin) {
        Intrinsics.checkNotNullParameter(startKoin, "$this$startKoin");
        KoinExtKt.androidLogger$default(startKoin, null, 1, null);
        KoinExtKt.androidContext(startKoin, cCCOneApplication);
        startKoin.modules(CoreModuleKt.getCoreModule());
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.ui.android.CCCApplication
    protected void onConfigure() {
        super.onConfigure();
        getEventBus().register(this);
        configurePushNotifications();
        getAppInstallService().updateInstallationType();
    }

    private final void configureSharedBuildConfig() {
        BuildConfigKt.setBuildConfig(BuildConfigKt.getBuildConfig().copy(false, true, true, false, BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE, BuildConfig.ENDPOINT));
    }

    private final void configureSharedTracing() {
        CCCOneApplication cCCOneApplication = this;
        WSTErrorTraceListener wSTErrorTraceListener = (WSTErrorTraceListener) AndroidKoinScopeExtKt.getKoinScope(cCCOneApplication).get(Reflection.getOrCreateKotlinClass(WSTErrorTraceListener.class), null, null);
        FirebaseErrorTraceListener firebaseErrorTraceListener = (FirebaseErrorTraceListener) AndroidKoinScopeExtKt.getKoinScope(cCCOneApplication).get(Reflection.getOrCreateKotlinClass(FirebaseErrorTraceListener.class), null, null);
        CCCOneApplication cCCOneApplication2 = this;
        setTraceWatcher(new RFTraceWatcher(cCCOneApplication2, getCrashlyticsAdapter(), getSharedStateManager(), new ErrorReportDialogFactory(cCCOneApplication2), getAppSettingsService()));
        TracerKt.getTracerX().registerListener(new ConsoleTraceListener());
        TracerKt.getTracerX().registerListener(new RFLogTraceListener(getTraceWatcher()));
        TracerKt.getTracerX().registerListener(wSTErrorTraceListener);
        TracerKt.getTracerX().registerListener(firebaseErrorTraceListener);
    }

    private final void configureSharedServices() throws IOException {
        IEnvironmentSettingsService iEnvironmentSettingsService = (IEnvironmentSettingsService) AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null);
        InputStream inputStreamOpen = getAssets().open("environment_config.json");
        try {
            InputStream inputStream = inputStreamOpen;
            byte[] bArr = new byte[inputStream.available()];
            int i = inputStream.read(bArr);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(inputStreamOpen, null);
            if (i <= 0) {
                throw new IOException("0 bytes read from environment_config.json");
            }
            iEnvironmentSettingsService.initialize(new String(bArr, Charsets.UTF_8));
            iEnvironmentSettingsService.setOnSelectedEnvironmentChangedListener(new Function1() { // from class: com.cccis.cccone.app.CCCOneApplication$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CCCOneApplication.configureSharedServices$lambda$1(this.f$0, (EnvironmentSetting) obj);
                }
            });
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    static final Unit configureSharedServices$lambda$1(CCCOneApplication cCCOneApplication, EnvironmentSetting it) {
        Intrinsics.checkNotNullParameter(it, "it");
        cCCOneApplication.getEventBus().post(it);
        return Unit.INSTANCE;
    }

    @Subscribe
    public final void onAppPackageChanged(ApplicationPackageChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        com.cccis.framework.core.common.api.Tracer.traceDebug("AppPackage changed: InstallType = %s, PreviousVersion = %d, CurrentVersion = %d", event.getAppInstallType(), event.getPreviousVersion(), Integer.valueOf(event.getCurrentVersion()));
        getAppInstallService().generateAppInstallIdIfNeccessary();
    }

    public final Context getForegroundActivity() {
        WeakReference<Activity> weakReference = this.lastForegroundActivityRef;
        if (weakReference == null) {
            return null;
        }
        Intrinsics.checkNotNull(weakReference);
        return weakReference.get();
    }

    private final void configurePushNotifications() {
        CCCOneApplication_ExtKt.createNotificationChannel(this);
        CCCOneApplication_ExtKt.fetchFCMRegistrationTokenAsync(this, this, new Function1() { // from class: com.cccis.cccone.app.CCCOneApplication$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CCCOneApplication.configurePushNotifications$lambda$0(this.f$0, (String) obj);
            }
        }, new Function1() { // from class: com.cccis.cccone.app.CCCOneApplication$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CCCOneApplication.configurePushNotifications$lambda$1((Exception) obj);
            }
        });
        CCCOneApplication_ExtKt.listenForNotifications(this, (EventBus) AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(EventBus.class), null, null));
    }

    static final Unit configurePushNotifications$lambda$0(CCCOneApplication cCCOneApplication, String str) {
        com.cccis.framework.core.common.api.Tracer.traceDebug("Successfully received FCM registration token : %s", str);
        IBackgroundPushNotificationService pushNotificationService = cCCOneApplication.getPushNotificationService();
        Intrinsics.checkNotNull(str);
        pushNotificationService.setNotificationToken(str);
        return Unit.INSTANCE;
    }

    static final Unit configurePushNotifications$lambda$1(Exception exc) {
        Intrinsics.checkNotNull(exc);
        com.cccis.framework.core.common.api.Tracer.traceError(exc, "Failed to get FCM registration token", new Object[0]);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.ui.android.CCCApplication
    protected void onConfigureTracing() {
        com.cccis.framework.core.common.api.Tracer.setTracer(getTracer());
        com.cccis.framework.core.common.api.Tracer.traceInfo("CCCONE App tracer configured.  Version is %s", ApplicationUtil.getBuildString());
    }

    @Override // com.cccis.framework.ui.android.CCCApplication
    protected void onPreConfigure() {
        super.onPreConfigure();
        UIThreadExecutor.init(new Handler());
        registerActivityLifecycleCallbacks(this);
    }

    @Subscribe
    public final void onUserLoggedOut(UserLoggedOutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        com.cccis.framework.core.common.api.Tracer.traceInfo("User has logged out, credentials are now required", new Object[0]);
        this.userComponent = null;
        CompletableDeferred<Unit> andSet = this._authenticatedModulesReady.getAndSet(CompletableDeferredKt.CompletableDeferred$default(null, 1, null));
        Intrinsics.checkNotNullExpressionValue(andSet, "getAndSet(...)");
        Job.cancel$default((Job) andSet, (CancellationException) null, 1, (Object) null);
    }

    @Subscribe
    public final void onPinReset(PinResetEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        com.cccis.framework.core.common.api.Tracer.traceInfo("User pin has been reset, credentials are now required", new Object[0]);
        this.userComponent = null;
        CompletableDeferred<Unit> andSet = this._authenticatedModulesReady.getAndSet(CompletableDeferredKt.CompletableDeferred$default(null, 1, null));
        Intrinsics.checkNotNullExpressionValue(andSet, "getAndSet(...)");
        Job.cancel$default((Job) andSet, (CancellationException) null, 1, (Object) null);
    }

    @Subscribe
    public final void onUserReauthenticated(UserReauthenticatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AuthenticationResponse authenticationResponse = event.getAuthenticationResponse();
        Intrinsics.checkNotNullExpressionValue(authenticationResponse, "getAuthenticationResponse(...)");
        onUserAuthenticatedInternal(authenticationResponse, true);
    }

    @Subscribe
    public final void onUserAuthenticated(UserAuthenticatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AuthenticationResponse authenticationResponse = event.getAuthenticationResponse();
        Intrinsics.checkNotNullExpressionValue(authenticationResponse, "getAuthenticationResponse(...)");
        onUserAuthenticatedInternal(authenticationResponse, false);
    }

    static /* synthetic */ void onUserAuthenticatedInternal$default(CCCOneApplication cCCOneApplication, AuthenticationResponse authenticationResponse, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        cCCOneApplication.onUserAuthenticatedInternal(authenticationResponse, z);
    }

    private final void onUserAuthenticatedInternal(AuthenticationResponse authenticationResponse, boolean isReauthentication) {
        try {
            configureAuthenticatedServices(authenticationResponse, isReauthentication);
            getRepairMethodsCache().clearAll();
        } catch (Exception e) {
            com.cccis.framework.core.common.api.Tracer.traceError(e, "Error occurred while handling user authenticated event", new Object[0]);
        }
    }

    public final UserSettingsService getUserSettingsService() {
        UserComponent userComponent = this.userComponent;
        if (userComponent == null) {
            return null;
        }
        Intrinsics.checkNotNull(userComponent);
        return userComponent.getUserSettingsService();
    }

    public final IWorkfileSearchService getWorkfileSearchService() {
        UserComponent userComponent = this.userComponent;
        if (userComponent == null) {
            return null;
        }
        Intrinsics.checkNotNull(userComponent);
        return userComponent.getWorkfileSearchService();
    }

    public final void registerPhotoCaptureActivityType(Class<Activity> activityType) {
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        if (this.photoCaptureActivityTypes.contains(activityType)) {
            return;
        }
        this.photoCaptureActivityTypes.add(activityType);
    }

    private final boolean isPhotoCaptureActivity(Activity activity) {
        return this.photoCaptureActivityTypes.contains(activity.getClass());
    }

    static /* synthetic */ void configureAuthenticatedServices$default(CCCOneApplication cCCOneApplication, AuthenticationResponse authenticationResponse, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        cCCOneApplication.configureAuthenticatedServices(authenticationResponse, z);
    }

    private final void configureAuthenticatedServices(AuthenticationResponse authenticationResponse, boolean isReauthentication) {
        if (authenticationResponse == null) {
            throw new IllegalStateException("Cannot configure app using cached credentials.".toString());
        }
        if (this.userComponent == null && (this.daggerComponent instanceof AppComponent)) {
            IDaggerComponent iDaggerComponent = this.daggerComponent;
            Intrinsics.checkNotNull(iDaggerComponent, "null cannot be cast to non-null type com.cccis.cccone.app.AppComponent");
            this.userComponent = ((AppComponent) iDaggerComponent).getUserComponent().create(authenticationResponse.userID);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C08322(isReauthentication, authenticationResponse, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.CCCOneApplication$configureAuthenticatedServices$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CCCOneApplication.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.CCCOneApplication$configureAuthenticatedServices$2", f = "CCCOneApplication.kt", i = {0, 0, 1, 1, 1}, l = {1096, 535}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-CCCOneApplication$configureAuthenticatedServices$2$1"}, nl = {1097, 541}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"}, v = 2)
    static final class C08322 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AuthenticationResponse $authenticationResponse;
        final /* synthetic */ boolean $isReauthentication;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08322(boolean z, AuthenticationResponse authenticationResponse, Continuation<? super C08322> continuation) {
            super(2, continuation);
            this.$isReauthentication = z;
            this.$authenticationResponse = authenticationResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CCCOneApplication.this.new C08322(this.$isReauthentication, this.$authenticationResponse, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08322) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x008f, code lost:
        
            if (r6.createSharedAuthenticatedModules(r7, r8, r9, r10, r11) == r0) goto L23;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v5, types: [kotlinx.coroutines.sync.Mutex] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 209
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.CCCOneApplication.C08322.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object createSharedAuthenticatedModules(AuthenticationResponse authenticationResponse, UserComponent userComponent, IOktaService iOktaService, AppViewModel appViewModel, Continuation<? super Unit> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        AuthenticationResponse authenticationResponse2;
        com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse authenticationResponse3;
        Module[] moduleArr;
        Module[] moduleArr2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object cachedTokenAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(cachedTokenAsync);
            IAuthenticatedAppComponentFactory authenticatedAppComponentFactory = userComponent.getAuthenticatedAppComponentFactory();
            String strSerialize = new JsonSerializer().serialize(authenticationResponse);
            com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse.Companion companion = com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse.INSTANCE;
            Intrinsics.checkNotNull(strSerialize);
            com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse authenticationResponseFromJson = companion.fromJson(strSerialize);
            Module[] moduleArr3 = new Module[2];
            moduleArr3[0] = AuthenticatedAppModuleKt.authenticatedAppModule(authenticationResponseFromJson, authenticatedAppComponentFactory);
            anonymousClass1.L$0 = authenticationResponse;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(userComponent);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(iOktaService);
            anonymousClass1.L$3 = appViewModel;
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(authenticatedAppComponentFactory);
            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(strSerialize);
            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(authenticationResponseFromJson);
            anonymousClass1.L$7 = moduleArr3;
            anonymousClass1.L$8 = moduleArr3;
            anonymousClass1.L$9 = authenticationResponseFromJson;
            anonymousClass1.I$0 = 1;
            anonymousClass1.label = 1;
            cachedTokenAsync = iOktaService.getCachedTokenAsync(anonymousClass1);
            if (cachedTokenAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
            authenticationResponse2 = authenticationResponse;
            authenticationResponse3 = authenticationResponseFromJson;
            moduleArr = moduleArr3;
            moduleArr2 = moduleArr;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = anonymousClass1.I$0;
            authenticationResponse3 = (com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse) anonymousClass1.L$9;
            moduleArr = (Module[]) anonymousClass1.L$8;
            moduleArr2 = (Module[]) anonymousClass1.L$7;
            appViewModel = (AppViewModel) anonymousClass1.L$3;
            authenticationResponse2 = (AuthenticationResponse) anonymousClass1.L$0;
            ResultKt.throwOnFailure(cachedTokenAsync);
        }
        Intrinsics.checkNotNull(cachedTokenAsync);
        moduleArr[i2] = AuthenticatedServiceModuleKt.authenticatedServiceModule(authenticationResponse3, ((Token) cachedTokenAsync).getAccessToken());
        List listListOf = CollectionsKt.listOf((Object[]) moduleArr2);
        DefaultContextExtKt.unloadKoinModules((List<Module>) listListOf);
        DefaultContextExtKt.loadKoinModules((List<Module>) listListOf);
        setupSharedAppViewModel(appViewModel, authenticationResponse2);
        loadTimeManagementModule();
        this._authenticatedModulesReady.get().complete(Unit.INSTANCE);
        return Unit.INSTANCE;
    }

    private final void loadTimeManagementModule() {
        TimeClockHomeCardViewModel timeClockHomeCardViewModel = (TimeClockHomeCardViewModel) ComponentCallbackExtKt.getKoin(this).getScopeRegistry().getRootScope().getOrNull(Reflection.getOrCreateKotlinClass(TimeClockHomeCardViewModel.class), null, null);
        if (timeClockHomeCardViewModel != null) {
            timeClockHomeCardViewModel.clearSharedViewModel();
        }
        TimeClockInitialModels timeClockInitialModelsBuildInitialPlaceholderModels = new TimeClockHomeCardModelFactory().buildInitialPlaceholderModels();
        List listListOf = CollectionsKt.listOf(TimeManagementModuleKt.createTimeManagementModule(timeClockInitialModelsBuildInitialPlaceholderModels.getTimeClockHomeCardModel(), timeClockInitialModelsBuildInitialPlaceholderModels.getTimeClockHomeCardContentModel()));
        DefaultContextExtKt.unloadKoinModules((List<Module>) listListOf);
        DefaultContextExtKt.loadKoinModules((List<Module>) listListOf);
        Job job = this.timeManagementRefreshJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final Job startTimeManagementRefresh$androidApp() {
        Job job = this.timeManagementRefreshJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new CCCOneApplication$startTimeManagementRefresh$refreshJob$1(this, null), 3, null);
        this.timeManagementRefreshJob = jobLaunch$default;
        return jobLaunch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetTimeManagementRefresh() {
        PermissionUtil permissionUtil;
        UserComponent userComponent = this.userComponent;
        if (userComponent == null || (permissionUtil = userComponent.getPermissionUtil()) == null || !permissionUtil.isTimeClockAvailable()) {
            return;
        }
        startTimeManagementRefresh$androidApp();
    }

    private final void setupSharedAppViewModel(AppViewModel appViewModel, AuthenticationResponse authenticationResponse) {
        String str;
        RepairFacility selectedRepairFacility;
        RepairFacility selectedRepairFacility2;
        SharedAppViewModel sharedAppViewModel = (SharedAppViewModel) AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null);
        RepairFacility defaultRepairFacility = AuthenticationResponse_ExtKt.getDefaultRepairFacility(authenticationResponse);
        int i = (appViewModel == null || (selectedRepairFacility2 = appViewModel.getSelectedRepairFacility()) == null) ? defaultRepairFacility.id : selectedRepairFacility2.id;
        if (appViewModel == null || (selectedRepairFacility = appViewModel.getSelectedRepairFacility()) == null || (str = selectedRepairFacility.stateCode) == null) {
            str = defaultRepairFacility.stateCode;
        }
        sharedAppViewModel.updateSelectedLocation(i, str);
    }

    @Override // com.cccis.framework.ui.android.CCCApplication
    protected void onPostConfigure() {
        super.onPostConfigure();
        com.cccis.framework.core.common.api.Tracer.traceDebug("onPostConfigure", new Object[0]);
        AuthenticationResponse authenticationResponse = getAuthenticationResponseProvider().getAuthenticationResponse();
        try {
            if (!getAppStartupUtil().isLoginRequired()) {
                configureAuthenticatedServices$default(this, authenticationResponse, false, 2, null);
            }
        } catch (IllegalStateException unused) {
            getAuthenticationService().clearCachedCredentials();
            getPasscodeService().pinLogout(true);
        }
        createBackgroundTaskService();
        registerBackgroundTaskProcessors();
        registerApplicationMigrationSteps();
        configureStaticData();
        loadTimeManagementModule();
        verifyFileSystemAccess();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (savedInstanceState != null) {
            try {
                if (activity instanceof MainActivity) {
                    com.cccis.framework.core.common.api.Tracer.traceInfo("MainActivity has been recreated.", new Object[0]);
                }
            } catch (Exception e) {
                com.cccis.framework.core.common.api.Tracer.traceError(e, "failed to handleTimeout from onActivityCreated.", new Object[0]);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        com.cccis.framework.core.common.api.Tracer.traceInfo("%s has been started.", activity.getClass().getSimpleName());
        if ((activity instanceof MainActivity) || (activity instanceof WorkfilePhotoViewerActivity)) {
            activity.bindService(new Intent(this, (Class<?>) BackgroundTaskService.class), getBackgroundTaskServiceConnection(), 1);
        }
        IBackgroundTaskService service = getBackgroundTaskServiceConnection().getService();
        if (service != null) {
            try {
                service.start();
            } catch (Exception e) {
                com.cccis.framework.core.common.api.Tracer.traceError(e, "backgroundTaskService::start", new Object[0]);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.lastForegroundActivityRef = new WeakReference<>(activity);
        if (!verifyFileSystemAccess()) {
            displayFileSystemError(activity);
            return;
        }
        ensureCache();
        cleanBitmapCacheAsync();
        cleanSVGCacheAsync();
        if ((activity instanceof LoginActivity) || (activity instanceof PinLoginActivity)) {
            getNotificationTokenIfNecessary();
        }
        processLastCrashReportAsync(activity);
        if (getPasscodeService().hasPinLoggedIn()) {
            forceReauthenticationIfNecessary();
        }
    }

    private final Unit getNotificationTokenIfNecessary() {
        String notificationToken = getPushNotificationService().get_notificationToken();
        if (notificationToken != null) {
            com.cccis.framework.core.common.api.Tracer.traceDebug("NotificationToken is already present:  %s.  We will not try to retrieve from Firebase again.", notificationToken);
            return Unit.INSTANCE;
        }
        CCCOneApplication_ExtKt.fetchFCMRegistrationTokenAsync(this, this, new Function1() { // from class: com.cccis.cccone.app.CCCOneApplication$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CCCOneApplication._get_notificationTokenIfNecessary_$lambda$0(this.f$0, (String) obj);
            }
        }, new Function1() { // from class: com.cccis.cccone.app.CCCOneApplication$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CCCOneApplication._get_notificationTokenIfNecessary_$lambda$1((Exception) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final Unit _get_notificationTokenIfNecessary_$lambda$0(CCCOneApplication cCCOneApplication, String str) {
        com.cccis.framework.core.common.api.Tracer.traceDebug("Successfully received FCM registration token : %s", str);
        IBackgroundPushNotificationService pushNotificationService = cCCOneApplication.getPushNotificationService();
        Intrinsics.checkNotNull(str);
        pushNotificationService.setNotificationToken(str);
        return Unit.INSTANCE;
    }

    static final Unit _get_notificationTokenIfNecessary_$lambda$1(Exception exc) {
        Intrinsics.checkNotNull(exc);
        com.cccis.framework.core.common.api.Tracer.traceError(exc, "Failed to get FCM registration token from activity resumed.", new Object[0]);
        return Unit.INSTANCE;
    }

    private final void forceReauthenticationIfNecessary() {
        if (getAuthenticationService().didAuthenticateToday()) {
            return;
        }
        getEventBus().post(LogoutEvent.INSTANCE);
    }

    private final boolean verifyFileSystemAccess() {
        return getFileSystemCache().isInitialized();
    }

    private final void ensureCache() {
        getBitmapCache().tryInitialize();
        getSecureBitmapCache().tryInitialize();
        getSvgCache().tryInitialize();
        getFileSystemCache().tryInitialize();
    }

    private final void displayFileSystemError(final Context context) {
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.app.CCCOneApplication$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CCCOneApplication.displayFileSystemError$lambda$0(context);
            }
        });
    }

    static final void displayFileSystemError$lambda$0(final Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR).setMessage("Unable to access file system properly.  Please try again or reinstall app.").setCancelable(false).setPositiveButton("QUIT", new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.app.CCCOneApplication$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CCCOneApplication.displayFileSystemError$lambda$0$0(context, dialogInterface, i);
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayFileSystemError$lambda$0$0(Context context, DialogInterface dialogInterface, int i) {
        if (context instanceof Activity) {
            ((Activity) context).finishAffinity();
        }
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    private final void processLastCrashReportAsync(Activity activity) {
        new CrashReporter((IErrorReportingService) AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(IErrorReportingService.class), null, null), getSharedStateManager(), new ActivityUINavigator(activity)).processLastCrashReportAsync(null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        IBackgroundTaskService service;
        Intrinsics.checkNotNullParameter(activity, "activity");
        com.cccis.framework.core.common.api.Tracer.traceInfo("%s has been stopped.", activity.getClass().getSimpleName());
        boolean z = activity instanceof MainActivity;
        if (z || (activity instanceof WorkfilePhotoViewerActivity)) {
            activity.unbindService(getBackgroundTaskServiceConnection());
        }
        if ((z || isPhotoCaptureActivity(activity)) && (service = getBackgroundTaskServiceConnection().getService()) != null) {
            try {
                service.save();
            } catch (Exception e) {
                com.cccis.framework.core.common.api.Tracer.traceError(e, "failed to save backgroundTaskService from MainActivity stopped event.", new Object[0]);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        com.cccis.framework.core.common.api.Tracer.traceInfo("%s has been destroyed.", activity.getClass().getSimpleName());
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        com.cccis.framework.core.common.api.Tracer.traceWarning("onLowMemory issued.", new Object[0]);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        com.cccis.framework.core.common.api.Tracer.traceInfo("onTrimMemory issued level(%d)", Integer.valueOf(level));
    }

    private final void configureStaticData() {
        AndroidThreeTen.init((Application) this);
    }

    private final void registerBackgroundTaskProcessors() {
        ContractUtils.requireNotNull(getBackgroundTaskProcessFactory(), "backgroundTaskProcessorFactory is null");
        getBackgroundTaskProcessFactory().registerProcessorTypeForBackgroundTaskType(ErrorReportUploadBackgroundTaskProcessor.class, ErrorReportUploadBackgroundTask.class);
        getBackgroundTaskProcessFactory().registerProcessorTypeForBackgroundTaskType(AttachmentUploadBackgroundTaskProcessor.class, AttachmentUploadBackgroundTask.class);
        getBackgroundTaskProcessFactory().registerProcessorTypeForBackgroundTaskType(AttachmentImportBackgroundTaskProcessor.class, AttachmentImportBackgroundTask.class);
        getBackgroundTaskProcessFactory().registerProcessorTypeForBackgroundTaskType(AttachmentUpsertBackgroundTaskProcessor.class, AttachmentUpsertBackgroundTask.class);
    }

    private final void registerApplicationMigrationSteps() {
        IDaggerComponent iDaggerComponentRequireDaggerComponent = requireDaggerComponent();
        Intrinsics.checkNotNull(iDaggerComponentRequireDaggerComponent, "null cannot be cast to non-null type com.cccis.cccone.app.AppComponent");
        AppComponent appComponent = (AppComponent) iDaggerComponentRequireDaggerComponent;
        getApplicationMigrationService().registerStep(appComponent.getMigrateAuthenticationInfoStepController());
        getApplicationMigrationService().registerStep(appComponent.getMigrateInsureCacheFilesStepController());
        getApplicationMigrationService().registerStep(appComponent.getMigrateBackgroundTaskStepController());
        getApplicationMigrationService().registerStep(appComponent.getMigrateErrorReportStepController());
    }

    private final void createBackgroundTaskService() {
        if (getBackgroundTaskServiceConnection().getService() == null) {
            bindService(new Intent(this, (Class<?>) BackgroundTaskService.class), getBackgroundTaskServiceConnection(), 1);
            com.cccis.framework.core.common.api.Tracer.traceInfo("BackgroundTaskService binded.", new Object[0]);
        }
    }

    private final void cleanBitmapCacheAsync() {
        Iterator it = CollectionsKt.listOf((Object[]) new BitmapCache[]{getBitmapCache(), getSecureBitmapCache()}).iterator();
        while (it.hasNext()) {
            final int i = 7;
            ((BitmapCache) it.next()).performCleanAsync(new Predicate() { // from class: com.cccis.cccone.app.CCCOneApplication$$ExternalSyntheticLambda0
                @Override // com.cccis.framework.core.common.collections.Predicate
                public final boolean filter(Object obj) {
                    return CCCOneApplication.cleanBitmapCacheAsync$lambda$0(i, (CacheFileDescriptor) obj);
                }
            }, new AsyncResultCallback<Boolean>() { // from class: com.cccis.cccone.app.CCCOneApplication.cleanBitmapCacheAsync.2
                @Override // com.cccis.framework.core.common.async.AsyncResultCallback
                public /* bridge */ /* synthetic */ void onSuccess(Boolean bool) {
                    onSuccess(bool.booleanValue());
                }

                public void onSuccess(boolean result) {
                    com.cccis.framework.core.common.api.Tracer.traceInfo(result ? "removed from cache one or more bitmaps" : "no bitmaps removed from cache.", new Object[0]);
                }

                @Override // com.cccis.framework.core.common.async.AsyncResultCallback
                public void onFailure(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    com.cccis.framework.core.common.api.Tracer.traceError(throwable, "failed to cleanup bitmap cache.", new Object[0]);
                }
            });
        }
    }

    static final boolean cleanBitmapCacheAsync$lambda$0(int i, CacheFileDescriptor item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return DateTimeUtil.daysBetween(new Date(), item.getCreateDateTime()) > ((long) i);
    }

    private final void cleanSVGCacheAsync() {
        final int i = 3;
        getSvgCache().performCleanAsync(new Predicate() { // from class: com.cccis.cccone.app.CCCOneApplication$$ExternalSyntheticLambda9
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return CCCOneApplication.cleanSVGCacheAsync$lambda$0(i, (CacheFileDescriptor) obj);
            }
        }, new AsyncResultCallback<Boolean>() { // from class: com.cccis.cccone.app.CCCOneApplication.cleanSVGCacheAsync.2
            @Override // com.cccis.framework.core.common.async.AsyncResultCallback
            public /* bridge */ /* synthetic */ void onSuccess(Boolean bool) {
                onSuccess(bool.booleanValue());
            }

            public void onSuccess(boolean result) {
                com.cccis.framework.core.common.api.Tracer.traceInfo(result ? "removed from cache one or more SVGs" : "no SVG removed from cache.", new Object[0]);
            }

            @Override // com.cccis.framework.core.common.async.AsyncResultCallback
            public void onFailure(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                com.cccis.framework.core.common.api.Tracer.traceError(throwable, "failed to cleanup SVG cache.", new Object[0]);
            }
        });
    }

    static final boolean cleanSVGCacheAsync$lambda$0(int i, CacheFileDescriptor item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return DateTimeUtil.daysBetween(new Date(), item.getCreateDateTime()) > ((long) i);
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return this.viewModelStore;
    }

    @Override // com.cccis.framework.ui.android.CCCApplication, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance2, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance2, "instance");
        if (component instanceof AppComponent) {
            AppComponent.INSTANCE.inject(instance2, (AppComponent) component);
            return;
        }
        if (component instanceof AuthenticatedActivityComponent) {
            AuthenticatedActivityComponent.INSTANCE.inject(instance2, (AuthenticatedActivityComponent) component);
            return;
        }
        if (component instanceof ActivityComponent) {
            ActivityComponent.INSTANCE.inject(instance2, (ActivityComponent) component);
        } else if (component instanceof AuthenticatedViewControllerComponent) {
            AuthenticatedViewControllerComponent.INSTANCE.inject(instance2, (AuthenticatedViewControllerComponent) component);
        } else if (component instanceof ViewControllerComponent) {
            ViewControllerComponent.INSTANCE.inject(instance2, (ViewControllerComponent) component);
        }
    }

    @Override // com.cccis.framework.ui.android.CCCApplication, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        return DaggerAppComponent.factory().create(this, getAppSettingsService(), (IEnvironmentSettingsService) AndroidKoinScopeExtKt.getKoinScope(this).get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null), getAppViewModelProvider(), getAnalyticsService(), getSharedStateManager(), getCrashlyticsAdapter(), getTraceWatcher(), getSharedPreferences(), getPendoService());
    }

    @Override // com.cccis.framework.core.common.dependencyInjection.IAppComponentProvider
    public IDaggerComponent getAppComponent() {
        IDaggerComponent iDaggerComponentRequireDaggerComponent = requireDaggerComponent();
        Intrinsics.checkNotNullExpressionValue(iDaggerComponentRequireDaggerComponent, "requireDaggerComponent(...)");
        return iDaggerComponentRequireDaggerComponent;
    }

    @Override // com.cccis.framework.core.common.dependencyInjection.IActivityComponentProvider
    public IDaggerComponent getActivityComponent(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AppComponent appComponent = (AppComponent) this.daggerComponent;
        UserComponent userComponent = this.userComponent;
        if (userComponent == null && appComponent != null) {
            return appComponent.getRootActivityComponentFactory().create((BaseActivity) activity);
        }
        if (userComponent != null) {
            Intrinsics.checkNotNull(userComponent);
            return userComponent.getActivityComponentFactory().create((BaseActivity) activity);
        }
        throw new IllegalStateException("user-component and app-component both null");
    }

    @Override // com.cccis.cccone.app.ui.IViewControllerComponentProvider
    public IDaggerComponent getViewControllerComponent(ActivityViewController<Activity, View> viewController) {
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        ComponentCallbacks2 activity = viewController.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "<get-activity>(...)");
        if (!(activity instanceof IInjector)) {
            return null;
        }
        IDaggerComponent daggerComponent = ((IInjector) activity).getDaggerComponent();
        if (daggerComponent instanceof AuthenticatedActivityComponent) {
            return ((AuthenticatedActivityComponent) daggerComponent).getVcComponentFactory().create(viewController);
        }
        return daggerComponent instanceof ActivityComponent ? ((ActivityComponent) daggerComponent).getVcComponentFactory().create(viewController) : daggerComponent;
    }

    /* JADX INFO: compiled from: CCCOneApplication.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/app/CCCOneApplication$Companion;", "", "<init>", "()V", "value", "Lcom/cccis/cccone/app/CCCOneApplication;", "instance", "getInstance", "()Lcom/cccis/cccone/app/CCCOneApplication;", "getCCCOneApplication", "context", "Landroid/content/Context;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CCCOneApplication getInstance() {
            CCCOneApplication cCCOneApplication = CCCOneApplication.instance;
            if (cCCOneApplication != null) {
                return cCCOneApplication;
            }
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
        }

        @JvmStatic
        public final CCCOneApplication getCCCOneApplication(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.cccis.cccone.app.CCCOneApplication");
            return (CCCOneApplication) applicationContext;
        }
    }
}
