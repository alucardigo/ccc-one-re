package com.cccis.cccone.views.workFile;

import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.viewpager.widget.ViewPager;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.viewControllers.AdjustableTabViewController;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.p002domainobjects.Claim;
import com.cccis.cccone.p002domainobjects.ClientDeploymentFeatureCodes;
import com.cccis.cccone.p002domainobjects.RepairPhase;
import com.cccis.cccone.p002domainobjects.TechUserPermissionCode;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkFileSopPhase;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.p002domainobjects.WorkfileExtensions;
import com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.IPhotoProcessor;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.IPhotoUploader;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.estimating.EstimatingSessionObserver;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.views.AuthenticatedViewControllerComponent;
import com.cccis.cccone.views.repairMethods.RepairMethodsCache;
import com.cccis.cccone.views.vinScan.AddVinToWorkfileSource;
import com.cccis.cccone.views.workFile.areas.checklistTab.WorkfileChecklistTabViewController;
import com.cccis.cccone.views.workFile.areas.checklistTab.WorkfileChecklistTabViewModel;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabBindingViewController;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabMaterialSheetViewController;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController;
import com.cccis.cccone.views.workFile.areas.estimate.EstimateViewController;
import com.cccis.cccone.views.workFile.areas.estimate.EstimateViewModel;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModelFactory;
import com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesTabViewController;
import com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController;
import com.cccis.cccone.views.workFile.areas.parts.IPartsViewModelFactory;
import com.cccis.cccone.views.workFile.areas.parts.PartsViewController;
import com.cccis.cccone.views.workFile.areas.parts.PartsViewModel;
import com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.WorkfilePhotosTabViewModel;
import com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPhasesView;
import com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewController;
import com.cccis.cccone.views.workFile.areas.tasksTab.WorkfileTasksTabViewController;
import com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.WorkfileTasksTabViewModel;
import com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossActivityKt;
import com.cccis.cccone.views.workFile.areas.totalLoss.navigation.PredictTotalLossFromMenu;
import com.cccis.cccone.views.workFile.areas.totalLoss.navigation.PredictionStartSource;
import com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.WorkfileVehicleTabViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController;
import com.cccis.cccone.views.workFile.common.SharedWorkfileModelBuilderKt;
import com.cccis.cccone.views.workFile.common.WorkfileKoinModuleStore;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.cccone.views.workFile.events.EstimateCreated;
import com.cccis.cccone.views.workFile.events.VehicleChanged;
import com.cccis.cccone.views.workFile.menu.addPhoto.AddPhotoFromMenuDelegate;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.cccone.xrfmobile.core.messaging.EventBus;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.framework.core.android.async.CoroutineActivity;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.IController;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.IViewController;
import com.cccis.framework.ui.android.IViewControllerNavigatationListener;
import com.cccis.framework.ui.android.ViewController;
import com.cccis.framework.ui.widget.IDrawerController;
import com.cccis.framework.ui.widget.ViewPagerEx;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.context.DefaultContextExtKt;
import org.koin.core.module.Module;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: WorkfileViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¬\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B/\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\n\u0010²\u0001\u001a\u00030³\u0001H\u0014J\n\u0010´\u0001\u001a\u00030µ\u0001H\u0002J\n\u0010¶\u0001\u001a\u00030µ\u0001H\u0002J\n\u0010·\u0001\u001a\u00030µ\u0001H\u0002J\u0012\u0010¸\u0001\u001a\u00030µ\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0002J \u0010¹\u0001\u001a\u00030µ\u00012\b\u0010º\u0001\u001a\u00030»\u00012\n\u0010¼\u0001\u001a\u0005\u0018\u00010½\u0001H\u0016J\u0018\u0010¾\u0001\u001a\u0005\u0018\u00010½\u00012\n\u0010¿\u0001\u001a\u0005\u0018\u00010½\u0001H\u0016J\n\u0010À\u0001\u001a\u00030µ\u0001H\u0014J\n\u0010Ã\u0001\u001a\u00030µ\u0001H\u0003J\u0014\u0010Ä\u0001\u001a\u00030µ\u00012\b\u0010Å\u0001\u001a\u00030Æ\u0001H\u0007J\u0014\u0010Ç\u0001\u001a\u00030µ\u00012\b\u0010È\u0001\u001a\u00030É\u0001H\u0016J\n\u0010Ê\u0001\u001a\u00030µ\u0001H\u0014J\n\u0010Ë\u0001\u001a\u00030µ\u0001H\u0014J\n\u0010Ì\u0001\u001a\u00030µ\u0001H\u0014J1\u0010Í\u0001\u001a\u00030³\u00012\u000e\u0010Î\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010Ï\u00012\u000e\u0010Ð\u0001\u001a\t\u0012\u0002\b\u0003\u0018\u00010Ï\u0001H\u0096@¢\u0006\u0003\u0010Ñ\u0001J\u0014\u0010Õ\u0001\u001a\u00030µ\u00012\b\u0010Ö\u0001\u001a\u00030³\u0001H\u0016J\n\u0010Ú\u0001\u001a\u00030£\u0001H\u0002J\u0014\u0010Û\u0001\u001a\u00030µ\u00012\b\u0010Ü\u0001\u001a\u00030Ý\u0001H\u0016J\b\u0010Þ\u0001\u001a\u00030µ\u0001J\n\u0010ß\u0001\u001a\u00030µ\u0001H\u0002J\u0014\u0010à\u0001\u001a\u00030³\u00012\b\u0010á\u0001\u001a\u00030â\u0001H\u0016J\n\u0010è\u0001\u001a\u00030µ\u0001H\u0014J\u0014\u0010é\u0001\u001a\u00030µ\u00012\b\u0010ê\u0001\u001a\u00030ë\u0001H\u0016J\u0014\u0010ì\u0001\u001a\u00030µ\u00012\b\u0010Å\u0001\u001a\u00030í\u0001H\u0007J\u0016\u0010î\u0001\u001a\u00030µ\u00012\f\u0010ï\u0001\u001a\u0007\u0012\u0002\b\u00030Ï\u0001J\b\u0010ð\u0001\u001a\u00030µ\u0001J\u0014\u0010ñ\u0001\u001a\u00030µ\u00012\b\u0010Å\u0001\u001a\u00030ò\u0001H\u0007J\u0014\u0010ó\u0001\u001a\u00030µ\u00012\b\u0010Å\u0001\u001a\u00030ô\u0001H\u0007J\u0012\u0010õ\u0001\u001a\u00030µ\u00012\b\u0010ö\u0001\u001a\u00030÷\u0001J\u0014\u0010ø\u0001\u001a\u00030µ\u00012\b\u0010ö\u0001\u001a\u00030÷\u0001H\u0002J\b\u0010ù\u0001\u001a\u00030³\u0001R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010&\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010,\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u00102\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u00108\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010>\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001e\u0010D\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001e\u0010J\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001e\u0010P\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001e\u0010V\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001e\u0010\\\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001e\u0010b\u001a\u00020c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001e\u0010h\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001e\u0010n\u001a\u00020o8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001e\u0010t\u001a\u00020u8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u001e\u0010z\u001a\u00020{8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR$\u0010\u0080\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R$\u0010\u0086\u0001\u001a\u00030\u0087\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0012\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009d\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009f\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u0001\u001a\u0005\u0018\u00010¡\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010¢\u0001\u001a\u0005\u0018\u00010£\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010¤\u0001\u001a\u00030¥\u0001X\u0082.¢\u0006\u0002\n\u0000R!\u0010¦\u0001\u001a\u00030§\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010¬\u0001\u001a\u00030\u00ad\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b®\u0001\u0010¯\u0001R\u0010\u0010°\u0001\u001a\u00030±\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010Á\u0001\u001a\u0005\u0018\u00010Â\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010Ò\u0001\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÓ\u0001\u0010Ô\u0001R\u0015\u0010×\u0001\u001a\u00030£\u00018F¢\u0006\b\u001a\u0006\bØ\u0001\u0010Ù\u0001R \u0010ã\u0001\u001a\u00030³\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001¨\u0006ú\u0001"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/AdjustableTabViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/workFile/WorkfileView;", "Lcom/cccis/framework/ui/android/IViewControllerNavigatationListener;", "Lcom/cccis/cccone/views/workFile/menu/addPhoto/AddPhotoFromMenuDelegate;", "Lkotlinx/coroutines/CoroutineScope;", "Lorg/koin/core/component/KoinComponent;", "activity", Promotion.ACTION_VIEW, "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "parent", "Lcom/cccis/cccone/views/workFile/WorkfileLayoutViewController;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/workFile/WorkfileView;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/views/workFile/WorkfileLayoutViewController;)V", "getWorkfile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "viewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "analytic", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalytic", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalytic", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "getAuthorizationService", "()Lcom/cccis/cccone/services/authorization/AuthorizationService;", "setAuthorizationService", "(Lcom/cccis/cccone/services/authorization/AuthorizationService;)V", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "getAuthenticationResponseProvider", "()Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "setAuthenticationResponseProvider", "(Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;)V", "estimateViewModelFactory", "Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateViewModelFactory;", "getEstimateViewModelFactory", "()Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateViewModelFactory;", "setEstimateViewModelFactory", "(Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateViewModelFactory;)V", "partsViewModelFactory", "Lcom/cccis/cccone/views/workFile/areas/parts/IPartsViewModelFactory;", "getPartsViewModelFactory", "()Lcom/cccis/cccone/views/workFile/areas/parts/IPartsViewModelFactory;", "setPartsViewModelFactory", "(Lcom/cccis/cccone/views/workFile/areas/parts/IPartsViewModelFactory;)V", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "getWorkfileBusinessLogic", "()Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "setWorkfileBusinessLogic", "(Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;)V", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "photosTabViewModelFactory", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/WorkfilePhotosTabViewModel$Factory;", "getPhotosTabViewModelFactory", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/WorkfilePhotosTabViewModel$Factory;", "setPhotosTabViewModelFactory", "(Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/WorkfilePhotosTabViewModel$Factory;)V", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "getClientFeatureService", "()Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "setClientFeatureService", "(Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "repairMethodsCache", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;", "getRepairMethodsCache", "()Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;", "setRepairMethodsCache", "(Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;)V", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "setGson", "(Lcom/google/gson/Gson;)V", "estimatingSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "getEstimatingSessionManager", "()Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "setEstimatingSessionManager", "(Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;)V", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "getEstimatingService", "()Lcom/cccis/cccone/services/estimating/IEstimatingService;", "setEstimatingService", "(Lcom/cccis/cccone/services/estimating/IEstimatingService;)V", "photoProcessor", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/IPhotoProcessor;", "getPhotoProcessor", "()Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/IPhotoProcessor;", "setPhotoProcessor", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/IPhotoProcessor;)V", "photoUploader", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/IPhotoUploader;", "getPhotoUploader", "()Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/IPhotoUploader;", "setPhotoUploader", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/IPhotoUploader;)V", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "getWorkfileLockPromptProvider", "()Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "setWorkfileLockPromptProvider", "(Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;)V", "workfileController", "Lcom/cccis/cccone/views/workFile/WorkfileController;", "getWorkfileController", "()Lcom/cccis/cccone/views/workFile/WorkfileController;", "setWorkfileController", "(Lcom/cccis/cccone/views/workFile/WorkfileController;)V", "contactsViewController", "Lcom/cccis/cccone/views/workFile/areas/overview/WorkfileOverviewViewController;", "vehicleViewController", "Lcom/cccis/cccone/views/workFile/areas/vehicle/WorkfileVehicleViewController;", "vehicleOptionViewController", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/WorkfileVehicleOptionViewController;", "photosTabViewController", "Lcom/cccis/cccone/views/workFile/areas/photos/WorkfilePhotosTabViewController;", "checklistViewController", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/WorkfileChecklistTabViewController;", "repairPlanViewController", "Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPlanViewController;", "notesViewController", "Lcom/cccis/cccone/views/workFile/areas/notes/WorkfileNotesTabViewController;", "tasksTabViewController", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/WorkfileTasksTabViewController;", "estimateTabViewController", "Lcom/cccis/cccone/views/workFile/areas/estimate/EstimateViewController;", "partsTabViewController", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewController;", "workOrdersViewController", "Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersViewController;", "menuViewController", "Lcom/cccis/cccone/views/workFile/WorkfileMenuViewController;", "estimatingSessionObserver", "Lcom/cccis/cccone/services/estimating/EstimatingSessionObserver;", "sharedEventBus", "Lcom/cccis/cccone/xrfmobile/core/messaging/EventBus;", "getSharedEventBus", "()Lcom/cccis/cccone/xrfmobile/core/messaging/EventBus;", "sharedEventBus$delegate", "Lkotlin/Lazy;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "module", "Lorg/koin/core/module/Module;", "onPreExecute", "", "initializeSharedWorkfileViewModel", "", "constructTabsForTechnician", "constructTabsForUser", "initAllTabs", "inject", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "run", "syncSharedWorkfileJob", "Lkotlinx/coroutines/Job;", "observeSharedWorkfileChanges", "onAcquireWorkfileViewModel", "event", "Lcom/cccis/cccone/views/workFile/AcquireWorkfileViewModelEvent;", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "onActivated", "onDeactivated", "onDispose", "onNavigatingAsync", "fromViewController", "Lcom/cccis/framework/ui/android/ViewController;", "toViewController", "(Lcom/cccis/framework/ui/android/ViewController;Lcom/cccis/framework/ui/android/ViewController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rootController", "getRootController", "()Lcom/cccis/cccone/views/workFile/WorkfileLayoutViewController;", "setHasMenuOptions", "hasMenuOptions", "menuController", "getMenuController", "()Lcom/cccis/cccone/views/workFile/WorkfileMenuViewController;", "createMenuController", "onPhotoCapturedFromMenu", "sourceTabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "startNavigationBounceAnimation", "disableViewsForEndAnimations", "onPrepareOptionsMenu", "menu", "Landroid/view/Menu;", "executeBounceAnimation", "getExecuteBounceAnimation", "()Z", "setExecuteBounceAnimation", "(Z)V", "onViewFinishedLayout", "onPageSelected", "position", "", "onVehicleChanged", "Lcom/cccis/cccone/views/workFile/events/VehicleChanged;", "enableViewController", "viewController", "navigateToPhotosTab", "onEstimateCreated", "Lcom/cccis/cccone/views/workFile/events/EstimateCreated;", "onPredictTotalLossFromMenu", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/navigation/PredictTotalLossFromMenu;", "beginPredictTotalLoss", "startSource", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/navigation/PredictionStartSource;", "launchPredictTotalLoss", "isJumpStartPermitted", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileViewController extends AdjustableTabViewController<BaseActivity, WorkfileView> implements IViewControllerNavigatationListener, AddPhotoFromMenuDelegate, CoroutineScope, KoinComponent {
    public static final int $stable = 8;

    @Inject
    public IAnalyticsService analytic;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public AuthenticationResponseProvider authenticationResponseProvider;

    @Inject
    public AuthorizationService authorizationService;
    private WorkfileChecklistTabViewController checklistViewController;

    @Inject
    public IClientFeatureService clientFeatureService;
    private WorkfileOverviewViewController contactsViewController;
    private final CoroutineContext coroutineContext;
    private EstimateViewController estimateTabViewController;

    @Inject
    public IEstimateViewModelFactory estimateViewModelFactory;

    @Inject
    public IEstimatingService estimatingService;

    @Inject
    public EstimatingSessionManager estimatingSessionManager;
    private EstimatingSessionObserver estimatingSessionObserver;
    private volatile boolean executeBounceAnimation;

    @Inject
    public Gson gson;
    private WorkfileMenuViewController menuViewController;
    private Module module;

    @Inject
    public NetworkConnectivityService networkConnectivityService;
    private WorkfileNotesTabViewController notesViewController;
    private PartsViewController partsTabViewController;

    @Inject
    public IPartsViewModelFactory partsViewModelFactory;

    @Inject
    public IPhotoProcessor photoProcessor;

    @Inject
    public IPhotoUploader photoUploader;
    private WorkfilePhotosTabViewController photosTabViewController;

    @Inject
    public WorkfilePhotosTabViewModel.Factory photosTabViewModelFactory;

    @Inject
    public RepairMethodsCache repairMethodsCache;
    private WorkFileRepairPlanViewController repairPlanViewController;

    /* JADX INFO: renamed from: sharedEventBus$delegate, reason: from kotlin metadata */
    private final Lazy sharedEventBus;
    private Job syncSharedWorkfileJob;
    private WorkfileTasksTabViewController tasksTabViewController;

    @Inject
    public UserSettingsService userSettingsService;
    private WorkfileVehicleOptionViewController vehicleOptionViewController;
    private WorkfileVehicleViewController vehicleViewController;

    @Inject
    public WorkfileViewModel viewModel;
    private WorkOrdersViewController workOrdersViewController;
    private final WorkFile workfile;

    @Inject
    public IWorkfileBusinessLogic workfileBusinessLogic;

    @Inject
    public WorkfileController workfileController;

    @Inject
    public WorkfileLockPromptProvider workfileLockPromptProvider;

    /* JADX INFO: compiled from: WorkfileViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AddVinToWorkfileSource.values().length];
            try {
                iArr[AddVinToWorkfileSource.OptionTab.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileViewController$onNavigatingAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileViewController", f = "WorkfileViewController.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {489, 495, TypedValues.PositionType.TYPE_CURVE_FIT}, m = "onNavigatingAsync", n = {"fromViewController", "toViewController", "navigator", "fromViewController", "toViewController", "navigator", "fromViewController", "toViewController", "navigator"}, nl = {490, 498, 516}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
    static final class C11441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11441(Continuation<? super C11441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileViewController.this.onNavigatingAsync(null, null, this);
        }
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    public final WorkFile getWorkfile() {
        return this.workfile;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileViewController(BaseActivity activity, WorkfileView view, INavigationController navigator, WorkFile workfile, WorkfileLayoutViewController parent) {
        super(activity, view, navigator, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.workfile = workfile;
        this.sharedEventBus = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileViewController.sharedEventBus_delegate$lambda$0(this.f$0);
            }
        });
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        navigator.addListener(this);
    }

    public final WorkfileViewModel getViewModel() {
        WorkfileViewModel workfileViewModel = this.viewModel;
        if (workfileViewModel != null) {
            return workfileViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(WorkfileViewModel workfileViewModel) {
        Intrinsics.checkNotNullParameter(workfileViewModel, "<set-?>");
        this.viewModel = workfileViewModel;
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

    public final IAnalyticsService getAnalytic() {
        IAnalyticsService iAnalyticsService = this.analytic;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytic");
        return null;
    }

    public final void setAnalytic(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analytic = iAnalyticsService;
    }

    public final AuthorizationService getAuthorizationService() {
        AuthorizationService authorizationService = this.authorizationService;
        if (authorizationService != null) {
            return authorizationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authorizationService");
        return null;
    }

    public final void setAuthorizationService(AuthorizationService authorizationService) {
        Intrinsics.checkNotNullParameter(authorizationService, "<set-?>");
        this.authorizationService = authorizationService;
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

    public final IEstimateViewModelFactory getEstimateViewModelFactory() {
        IEstimateViewModelFactory iEstimateViewModelFactory = this.estimateViewModelFactory;
        if (iEstimateViewModelFactory != null) {
            return iEstimateViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("estimateViewModelFactory");
        return null;
    }

    public final void setEstimateViewModelFactory(IEstimateViewModelFactory iEstimateViewModelFactory) {
        Intrinsics.checkNotNullParameter(iEstimateViewModelFactory, "<set-?>");
        this.estimateViewModelFactory = iEstimateViewModelFactory;
    }

    public final IPartsViewModelFactory getPartsViewModelFactory() {
        IPartsViewModelFactory iPartsViewModelFactory = this.partsViewModelFactory;
        if (iPartsViewModelFactory != null) {
            return iPartsViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("partsViewModelFactory");
        return null;
    }

    public final void setPartsViewModelFactory(IPartsViewModelFactory iPartsViewModelFactory) {
        Intrinsics.checkNotNullParameter(iPartsViewModelFactory, "<set-?>");
        this.partsViewModelFactory = iPartsViewModelFactory;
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

    public final UserSettingsService getUserSettingsService() {
        UserSettingsService userSettingsService = this.userSettingsService;
        if (userSettingsService != null) {
            return userSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userSettingsService");
        return null;
    }

    public final void setUserSettingsService(UserSettingsService userSettingsService) {
        Intrinsics.checkNotNullParameter(userSettingsService, "<set-?>");
        this.userSettingsService = userSettingsService;
    }

    public final WorkfilePhotosTabViewModel.Factory getPhotosTabViewModelFactory() {
        WorkfilePhotosTabViewModel.Factory factory = this.photosTabViewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photosTabViewModelFactory");
        return null;
    }

    public final void setPhotosTabViewModelFactory(WorkfilePhotosTabViewModel.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.photosTabViewModelFactory = factory;
    }

    public final IClientFeatureService getClientFeatureService() {
        IClientFeatureService iClientFeatureService = this.clientFeatureService;
        if (iClientFeatureService != null) {
            return iClientFeatureService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clientFeatureService");
        return null;
    }

    public final void setClientFeatureService(IClientFeatureService iClientFeatureService) {
        Intrinsics.checkNotNullParameter(iClientFeatureService, "<set-?>");
        this.clientFeatureService = iClientFeatureService;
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

    public final EstimatingSessionManager getEstimatingSessionManager() {
        EstimatingSessionManager estimatingSessionManager = this.estimatingSessionManager;
        if (estimatingSessionManager != null) {
            return estimatingSessionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("estimatingSessionManager");
        return null;
    }

    public final void setEstimatingSessionManager(EstimatingSessionManager estimatingSessionManager) {
        Intrinsics.checkNotNullParameter(estimatingSessionManager, "<set-?>");
        this.estimatingSessionManager = estimatingSessionManager;
    }

    public final IEstimatingService getEstimatingService() {
        IEstimatingService iEstimatingService = this.estimatingService;
        if (iEstimatingService != null) {
            return iEstimatingService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("estimatingService");
        return null;
    }

    public final void setEstimatingService(IEstimatingService iEstimatingService) {
        Intrinsics.checkNotNullParameter(iEstimatingService, "<set-?>");
        this.estimatingService = iEstimatingService;
    }

    public final IPhotoProcessor getPhotoProcessor() {
        IPhotoProcessor iPhotoProcessor = this.photoProcessor;
        if (iPhotoProcessor != null) {
            return iPhotoProcessor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoProcessor");
        return null;
    }

    public final void setPhotoProcessor(IPhotoProcessor iPhotoProcessor) {
        Intrinsics.checkNotNullParameter(iPhotoProcessor, "<set-?>");
        this.photoProcessor = iPhotoProcessor;
    }

    public final IPhotoUploader getPhotoUploader() {
        IPhotoUploader iPhotoUploader = this.photoUploader;
        if (iPhotoUploader != null) {
            return iPhotoUploader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoUploader");
        return null;
    }

    public final void setPhotoUploader(IPhotoUploader iPhotoUploader) {
        Intrinsics.checkNotNullParameter(iPhotoUploader, "<set-?>");
        this.photoUploader = iPhotoUploader;
    }

    public final WorkfileLockPromptProvider getWorkfileLockPromptProvider() {
        WorkfileLockPromptProvider workfileLockPromptProvider = this.workfileLockPromptProvider;
        if (workfileLockPromptProvider != null) {
            return workfileLockPromptProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileLockPromptProvider");
        return null;
    }

    public final void setWorkfileLockPromptProvider(WorkfileLockPromptProvider workfileLockPromptProvider) {
        Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "<set-?>");
        this.workfileLockPromptProvider = workfileLockPromptProvider;
    }

    public final WorkfileController getWorkfileController() {
        WorkfileController workfileController = this.workfileController;
        if (workfileController != null) {
            return workfileController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileController");
        return null;
    }

    public final void setWorkfileController(WorkfileController workfileController) {
        Intrinsics.checkNotNullParameter(workfileController, "<set-?>");
        this.workfileController = workfileController;
    }

    private final EventBus getSharedEventBus() {
        return (EventBus) this.sharedEventBus.getValue();
    }

    static final EventBus sharedEventBus_delegate$lambda$0(WorkfileViewController workfileViewController) {
        Scope rootScope;
        WorkfileViewController workfileViewController2 = workfileViewController;
        if (workfileViewController2 instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) workfileViewController2).getScope();
        } else {
            rootScope = workfileViewController2.getKoin().getScopeRegistry().getRootScope();
        }
        return (EventBus) rootScope.get(Reflection.getOrCreateKotlinClass(EventBus.class), null, null);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected boolean onPreExecute() {
        super.onPreExecute();
        INavigationController navigator = getNavigator();
        if (navigator == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        initAllTabs(navigator);
        if (getViewModel().getIsTechnician()) {
            constructTabsForTechnician();
        } else {
            constructTabsForUser();
        }
        initializeSharedWorkfileViewModel();
        return true;
    }

    private final void initializeSharedWorkfileViewModel() {
        String repairOrderNumber;
        Claim claimInfo;
        List<WorkfileContact> contacts;
        String primaryPhotoGuid;
        Vehicle vehicleInfo;
        List<WorkFileAttachment> attachments;
        List<RepairPhase> repairPhases;
        List<WorkFileSopPhase> sopPhases;
        WorkFileModel value = getWorkfileBusinessLogic().getWorkfileState().getValue();
        WorkFile workfile = getViewModel().getWorkfile();
        boolean zIsUserTechnician = getAppViewModel().isUserTechnician();
        if (value == null || (repairOrderNumber = value.getRepairOrderNumber()) == null) {
            repairOrderNumber = getViewModel().getWorkfile().repairOrderNumber;
        }
        String str = repairOrderNumber;
        boolean zIsNative = value != null ? value.isNative() : getViewModel().getWorkfile().isNative;
        if (value == null || (claimInfo = value.getClaimInfo()) == null) {
            claimInfo = getViewModel().getWorkfile().claimInfo;
            Intrinsics.checkNotNullExpressionValue(claimInfo, "claimInfo");
        }
        Claim claim = claimInfo;
        if (value == null || (contacts = value.getContacts()) == null) {
            contacts = getViewModel().getWorkfile().contacts;
            Intrinsics.checkNotNullExpressionValue(contacts, "contacts");
        }
        List<WorkfileContact> list = contacts;
        if (value == null || (primaryPhotoGuid = value.getPrimaryPhotoGuid()) == null) {
            primaryPhotoGuid = getViewModel().getWorkfile().primaryPhotoGuid;
        }
        String str2 = primaryPhotoGuid;
        if (value == null || (vehicleInfo = value.getVehicleInfo()) == null) {
            vehicleInfo = getViewModel().getWorkfile().vehicleInfo;
        }
        Vehicle vehicle = vehicleInfo;
        if (value == null || (attachments = value.getAttachments()) == null) {
            attachments = getViewModel().getWorkfile().attachments;
            Intrinsics.checkNotNullExpressionValue(attachments, "attachments");
        }
        List<WorkFileAttachment> list2 = attachments;
        if (value == null || (repairPhases = value.getRepairPhases()) == null) {
            repairPhases = getViewModel().getWorkfile().repairPhases;
            Intrinsics.checkNotNullExpressionValue(repairPhases, "repairPhases");
        }
        List<RepairPhase> list3 = repairPhases;
        if (value == null || (sopPhases = value.getSopPhases()) == null) {
            sopPhases = getViewModel().getWorkfile().sopPhases;
            Intrinsics.checkNotNullExpressionValue(sopPhases, "sopPhases");
        }
        Module moduleCreateWorkfileModule = CreateWorkfileModuleKt.createWorkfileModule(new WorkfileComponentFactory(getEstimatingService(), getPhotoProcessor(), getPhotoUploader()), SharedWorkfileModelBuilderKt.buildSharedWorkfileModel$default(workfile, zIsUserTechnician, str, zIsNative, claim, list, str2, vehicle, null, list2, list3, sopPhases, value != null ? value.isCarwiseEnabled() : getViewModel().getWorkfile().isCarwiseEnabled, value != null ? value.isCommunicating() : getViewModel().getWorkfile().isCommunicating, 256, null));
        this.module = moduleCreateWorkfileModule;
        Module module = null;
        if (moduleCreateWorkfileModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("module");
            moduleCreateWorkfileModule = null;
        }
        DefaultContextExtKt.loadKoinModules(moduleCreateWorkfileModule);
        WorkfileKoinModuleStore workfileKoinModuleStore = WorkfileKoinModuleStore.INSTANCE;
        Module module2 = this.module;
        if (module2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("module");
        } else {
            module = module2;
        }
        workfileKoinModuleStore.registerActiveModule(module);
        getSharedEventBus().register(this);
    }

    private final void constructTabsForTechnician() {
        WorkfileVehicleViewController workfileVehicleViewController = this.vehicleViewController;
        Intrinsics.checkNotNull(workfileVehicleViewController);
        addViewController(workfileVehicleViewController);
        WorkfileVehicleViewController workfileVehicleViewController2 = this.vehicleViewController;
        Intrinsics.checkNotNull(workfileVehicleViewController2);
        workfileVehicleViewController2.execute();
        WorkfilePhotosTabViewController workfilePhotosTabViewController = this.photosTabViewController;
        Intrinsics.checkNotNull(workfilePhotosTabViewController);
        addViewController(workfilePhotosTabViewController);
        WorkfilePhotosTabViewController workfilePhotosTabViewController2 = this.photosTabViewController;
        Intrinsics.checkNotNull(workfilePhotosTabViewController2);
        workfilePhotosTabViewController2.execute();
        if (getAppViewModel().getUser().hasPermission(TechUserPermissionCode.ViewEstimate.getValue())) {
            EstimateViewController estimateViewController = this.estimateTabViewController;
            Intrinsics.checkNotNull(estimateViewController);
            addViewController(estimateViewController);
        }
        if (getViewModel().getHasViewPartsPermissions() && getAppViewModel().getUser().hasPermission(TechUserPermissionCode.ViewPartsStatus.getValue())) {
            PartsViewController partsViewController = this.partsTabViewController;
            Intrinsics.checkNotNull(partsViewController);
            addViewController(partsViewController);
        }
        if (getViewModel().getHasViewWorkOrdersTabPermissions() && getAppViewModel().getUser().hasPermission(TechUserPermissionCode.ViewWorkOrders.getValue())) {
            WorkOrdersViewController workOrdersViewController = this.workOrdersViewController;
            Intrinsics.checkNotNull(workOrdersViewController);
            addViewController(workOrdersViewController);
        }
        if (getViewModel().getHasChecklistFeature() && getAppViewModel().getUser().hasPermission(TechUserPermissionCode.ManageChecklist.getValue())) {
            WorkfileChecklistTabViewController workfileChecklistTabViewController = this.checklistViewController;
            Intrinsics.checkNotNull(workfileChecklistTabViewController);
            addViewController(workfileChecklistTabViewController);
            WorkfileChecklistTabViewController workfileChecklistTabViewController2 = this.checklistViewController;
            if (workfileChecklistTabViewController2 != null) {
                workfileChecklistTabViewController2.execute();
            }
        } else {
            WorkfileTasksTabViewController workfileTasksTabViewController = this.tasksTabViewController;
            Intrinsics.checkNotNull(workfileTasksTabViewController);
            addViewController(workfileTasksTabViewController);
            WorkfileTasksTabViewController workfileTasksTabViewController2 = this.tasksTabViewController;
            if (workfileTasksTabViewController2 != null) {
                workfileTasksTabViewController2.execute();
            }
        }
        if (!getAppViewModel().getRepairer().isEstimatingOnly && getAppViewModel().getUser().hasPermission(TechUserPermissionCode.ManageRepairPhases.getValue())) {
            WorkFileRepairPlanViewController workFileRepairPlanViewController = this.repairPlanViewController;
            Intrinsics.checkNotNull(workFileRepairPlanViewController);
            addViewController(workFileRepairPlanViewController);
        }
        if (getAppViewModel().getUser().hasPermission(TechUserPermissionCode.ViewNotes.getValue())) {
            WorkfileNotesTabViewController workfileNotesTabViewController = this.notesViewController;
            Intrinsics.checkNotNull(workfileNotesTabViewController);
            addViewController(workfileNotesTabViewController);
            WorkfileNotesTabViewController workfileNotesTabViewController2 = this.notesViewController;
            Intrinsics.checkNotNull(workfileNotesTabViewController2);
            workfileNotesTabViewController2.execute();
        }
    }

    private final void constructTabsForUser() {
        WorkfileOverviewViewController workfileOverviewViewController = this.contactsViewController;
        Intrinsics.checkNotNull(workfileOverviewViewController);
        addViewController(workfileOverviewViewController);
        WorkfileVehicleViewController workfileVehicleViewController = this.vehicleViewController;
        Intrinsics.checkNotNull(workfileVehicleViewController);
        addViewController(workfileVehicleViewController);
        WorkfileVehicleOptionViewController workfileVehicleOptionViewController = this.vehicleOptionViewController;
        if (workfileVehicleOptionViewController != null) {
            addViewController(workfileVehicleOptionViewController);
        }
        WorkfilePhotosTabViewController workfilePhotosTabViewController = this.photosTabViewController;
        Intrinsics.checkNotNull(workfilePhotosTabViewController);
        addViewController(workfilePhotosTabViewController);
        EstimateViewController estimateViewController = this.estimateTabViewController;
        Intrinsics.checkNotNull(estimateViewController);
        addViewController(estimateViewController);
        if (getViewModel().getHasViewPartsPermissions()) {
            PartsViewController partsViewController = this.partsTabViewController;
            Intrinsics.checkNotNull(partsViewController);
            addViewController(partsViewController);
        }
        if (getViewModel().getHasViewWorkOrdersTabPermissions()) {
            WorkOrdersViewController workOrdersViewController = this.workOrdersViewController;
            Intrinsics.checkNotNull(workOrdersViewController);
            addViewController(workOrdersViewController);
        }
        if (getViewModel().getHasChecklistFeature()) {
            WorkfileChecklistTabViewController workfileChecklistTabViewController = this.checklistViewController;
            Intrinsics.checkNotNull(workfileChecklistTabViewController);
            addViewController(workfileChecklistTabViewController);
            WorkfileChecklistTabViewController workfileChecklistTabViewController2 = this.checklistViewController;
            if (workfileChecklistTabViewController2 != null) {
                workfileChecklistTabViewController2.execute();
            }
        } else {
            WorkfileTasksTabViewController workfileTasksTabViewController = this.tasksTabViewController;
            Intrinsics.checkNotNull(workfileTasksTabViewController);
            addViewController(workfileTasksTabViewController);
            WorkfileTasksTabViewController workfileTasksTabViewController2 = this.tasksTabViewController;
            if (workfileTasksTabViewController2 != null) {
                workfileTasksTabViewController2.execute();
            }
        }
        WorkFileRepairPlanViewController workFileRepairPlanViewController = this.repairPlanViewController;
        Intrinsics.checkNotNull(workFileRepairPlanViewController);
        addViewController(workFileRepairPlanViewController);
        WorkfileNotesTabViewController workfileNotesTabViewController = this.notesViewController;
        Intrinsics.checkNotNull(workfileNotesTabViewController);
        addViewController(workfileNotesTabViewController);
        WorkfileVehicleViewController workfileVehicleViewController2 = this.vehicleViewController;
        Intrinsics.checkNotNull(workfileVehicleViewController2);
        workfileVehicleViewController2.execute();
        WorkfilePhotosTabViewController workfilePhotosTabViewController2 = this.photosTabViewController;
        Intrinsics.checkNotNull(workfilePhotosTabViewController2);
        workfilePhotosTabViewController2.execute();
        WorkfileNotesTabViewController workfileNotesTabViewController2 = this.notesViewController;
        Intrinsics.checkNotNull(workfileNotesTabViewController2);
        workfileNotesTabViewController2.execute();
        if (getAppViewModel().getRepairer().isEstimatingOnly) {
            WorkFileRepairPlanViewController workFileRepairPlanViewController2 = this.repairPlanViewController;
            Intrinsics.checkNotNull(workFileRepairPlanViewController2);
            removeViewController(workFileRepairPlanViewController2);
            WorkFileRepairPlanViewController workFileRepairPlanViewController3 = this.repairPlanViewController;
            Intrinsics.checkNotNull(workFileRepairPlanViewController3);
            workFileRepairPlanViewController3.dispose();
        }
    }

    private final void initAllTabs(INavigationController navigator) {
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        Long id = this.workfile.id;
        Intrinsics.checkNotNullExpressionValue(id, "id");
        WorkfileOverviewViewController workfileOverviewViewController = new WorkfileOverviewViewController((BaseActivity) activity, id.longValue(), navigator);
        this.preInitializedViewControllers.add(workfileOverviewViewController);
        this.contactsViewController = workfileOverviewViewController;
        TActivity activity2 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity2, "activity");
        WorkfileVehicleViewController workfileVehicleViewController = new WorkfileVehicleViewController((BaseActivity) activity2, navigator, this, getViewModel().getVehicleViewModel());
        this.preInitializedViewControllers.add(workfileVehicleViewController);
        this.vehicleViewController = workfileVehicleViewController;
        if (!getClientFeatureService().isClientFeatureEnabled(ClientDeploymentFeatureCodes.DisableVehicleOptions) && this.workfile.isNative) {
            TActivity activity3 = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity3, "activity");
            WorkfileVehicleOptionViewController workfileVehicleOptionViewController = new WorkfileVehicleOptionViewController((BaseActivity) activity3, navigator, getViewModel().getVehicleOptionViewModel());
            this.preInitializedViewControllers.add(workfileVehicleOptionViewController);
            this.vehicleOptionViewController = workfileVehicleOptionViewController;
        }
        getViewModel().setPhotosTabViewModel(getPhotosTabViewModelFactory().create(this.workfile));
        TActivity activity4 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity4, "activity");
        WorkfilePhotosTabViewModel photosTabViewModel = getViewModel().getPhotosTabViewModel();
        Intrinsics.checkNotNull(photosTabViewModel);
        Long id2 = this.workfile.id;
        Intrinsics.checkNotNullExpressionValue(id2, "id");
        WorkfilePhotosTabViewController workfilePhotosTabViewController = new WorkfilePhotosTabViewController((BaseActivity) activity4, navigator, photosTabViewModel, id2.longValue());
        this.preInitializedViewControllers.add(workfilePhotosTabViewController);
        this.photosTabViewController = workfilePhotosTabViewController;
        EstimateViewModel estimateViewModel = (EstimateViewModel) getEstimateViewModelFactory().create(EstimateViewModel.class);
        WorkfileVehicleTabViewModel vehicleViewModel = getViewModel().getVehicleViewModel();
        TActivity activity5 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity5, "activity");
        WorkfileViewController workfileViewController = this;
        EstimateViewController estimateViewController = new EstimateViewController(estimateViewModel, vehicleViewModel, (BaseActivity) activity5, navigator, workfileViewController);
        this.preInitializedViewControllers.add(estimateViewController);
        this.estimateTabViewController = estimateViewController;
        PartsViewModel partsViewModel = (PartsViewModel) getPartsViewModelFactory().create(PartsViewModel.class);
        TActivity activity6 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity6, "activity");
        PartsViewController partsViewController = new PartsViewController(partsViewModel, (BaseActivity) activity6, navigator, workfileViewController);
        this.preInitializedViewControllers.add(partsViewController);
        this.partsTabViewController = partsViewController;
        TActivity activity7 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity7, "activity");
        WorkOrdersViewController workOrdersViewController = new WorkOrdersViewController((BaseActivity) activity7);
        this.preInitializedViewControllers.add(workOrdersViewController);
        this.workOrdersViewController = workOrdersViewController;
        if (getAppViewModel().isUserTechnician()) {
            if (getViewModel().getHasChecklistFeature() && getAppViewModel().getUser().hasPermission(TechUserPermissionCode.ManageChecklist.getValue())) {
                TActivity activity8 = this.activity;
                Intrinsics.checkNotNullExpressionValue(activity8, "activity");
                WorkfileChecklistTabViewModel checklistViewModel = getViewModel().getChecklistViewModel();
                Intrinsics.checkNotNull(checklistViewModel);
                WorkfileChecklistTabViewController workfileChecklistTabViewController = new WorkfileChecklistTabViewController((BaseActivity) activity8, navigator, this, checklistViewModel);
                this.preInitializedViewControllers.add(workfileChecklistTabViewController);
                this.checklistViewController = workfileChecklistTabViewController;
            } else {
                TActivity activity9 = this.activity;
                Intrinsics.checkNotNullExpressionValue(activity9, "activity");
                WorkfileTasksTabViewModel tasksTabViewModel = getViewModel().getTasksTabViewModel();
                Intrinsics.checkNotNull(tasksTabViewModel);
                WorkfileTasksTabViewController workfileTasksTabViewController = new WorkfileTasksTabViewController((BaseActivity) activity9, tasksTabViewModel);
                this.preInitializedViewControllers.add(workfileTasksTabViewController);
                this.tasksTabViewController = workfileTasksTabViewController;
            }
        } else if (getViewModel().getHasChecklistFeature()) {
            TActivity activity10 = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity10, "activity");
            WorkfileChecklistTabViewModel checklistViewModel2 = getViewModel().getChecklistViewModel();
            Intrinsics.checkNotNull(checklistViewModel2);
            WorkfileChecklistTabViewController workfileChecklistTabViewController2 = new WorkfileChecklistTabViewController((BaseActivity) activity10, navigator, this, checklistViewModel2);
            this.preInitializedViewControllers.add(workfileChecklistTabViewController2);
            this.checklistViewController = workfileChecklistTabViewController2;
        } else {
            TActivity activity11 = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity11, "activity");
            WorkfileTasksTabViewModel tasksTabViewModel2 = getViewModel().getTasksTabViewModel();
            Intrinsics.checkNotNull(tasksTabViewModel2);
            WorkfileTasksTabViewController workfileTasksTabViewController2 = new WorkfileTasksTabViewController((BaseActivity) activity11, tasksTabViewModel2);
            this.preInitializedViewControllers.add(workfileTasksTabViewController2);
            this.tasksTabViewController = workfileTasksTabViewController2;
        }
        TActivity activity12 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity12, "activity");
        WorkFileRepairPlanViewController workFileRepairPlanViewController = new WorkFileRepairPlanViewController((BaseActivity) activity12, new WorkFileRepairPhasesView(this.activity), navigator);
        this.preInitializedViewControllers.add(workFileRepairPlanViewController);
        this.repairPlanViewController = workFileRepairPlanViewController;
        TActivity activity13 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity13, "activity");
        WorkfileNotesTabViewController workfileNotesTabViewController = new WorkfileNotesTabViewController((BaseActivity) activity13, getMenuController());
        this.preInitializedViewControllers.add(workfileNotesTabViewController);
        this.notesViewController = workfileNotesTabViewController;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof WorkfileComponent) {
            WorkfileComponent.INSTANCE.inject(instance, (WorkfileComponent) component);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedViewControllerComponent) {
            WorkfileComponent.Factory workfileComponentFactory = ((AuthenticatedViewControllerComponent) parentComponent).getWorkfileComponentFactory();
            WorkFile workFile = this.workfile;
            TActivity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            TActivity tactivity = this.activity;
            Intrinsics.checkNotNull(tactivity, "null cannot be cast to non-null type com.cccis.framework.core.android.async.CoroutineActivity");
            return workfileComponentFactory.create(workFile, (AppCompatActivity) activity, ((CoroutineActivity) tactivity).getJob());
        }
        return super.createComponent(parentComponent);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        setTitle(getViewModel().getTitle());
        ViewPager viewPager = ((WorkfileView) this.view).getViewPager();
        Intrinsics.checkNotNull(viewPager, "null cannot be cast to non-null type com.cccis.framework.ui.widget.ViewPagerEx");
        ((ViewPagerEx) viewPager).setPagingEnabled(false);
        WorkfileSmartNavigatorFactory workfileSmartNavigatorFactory = WorkfileSmartNavigatorFactory.INSTANCE;
        WorkfileViewModel viewModel = getViewModel();
        WorkfileVehicleViewController workfileVehicleViewController = this.vehicleViewController;
        Intrinsics.checkNotNull(workfileVehicleViewController);
        WorkfilePhotosTabViewController workfilePhotosTabViewController = this.photosTabViewController;
        Intrinsics.checkNotNull(workfilePhotosTabViewController);
        workfileSmartNavigatorFactory.create(this, viewModel, workfileVehicleViewController, workfilePhotosTabViewController, this.contactsViewController, this.workOrdersViewController, this.savedInstanceState, getAuthorizationService(), getRootController(), getClientFeatureService()).navigateIfNeeded();
        long id = getViewModel().getId();
        Bus eventBus = this.eventBus;
        Intrinsics.checkNotNullExpressionValue(eventBus, "eventBus");
        this.estimatingSessionObserver = new EstimatingSessionObserver(id, eventBus, getEstimatingSessionManager());
    }

    private final void observeSharedWorkfileChanges() {
        Job job = this.syncSharedWorkfileJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.syncSharedWorkfileJob = BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileViewController$observeSharedWorkfileChanges$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileViewController$observeSharedWorkfileChanges$1", f = "WorkfileViewController.kt", i = {0}, l = {404}, m = "invokeSuspend", n = {"sharedWorkfileModel"}, nl = {TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileViewController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Scope rootScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KoinComponent koinComponent = WorkfileViewController.this;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                SharedWorkfileViewModel sharedWorkfileViewModel = (SharedWorkfileViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), null, null);
                Flow flowDrop = FlowKt.drop(sharedWorkfileViewModel.getModel(), 1);
                final WorkfileViewController workfileViewController = WorkfileViewController.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(sharedWorkfileViewModel);
                this.label = 1;
                if (flowDrop.collect(new FlowCollector() { // from class: com.cccis.cccone.views.workFile.WorkfileViewController.observeSharedWorkfileChanges.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SharedWorkfileModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(SharedWorkfileModel sharedWorkfileModel, Continuation<? super Unit> continuation) {
                        com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact adjuster;
                        com.cccis.cccone.domainObjects.rfcloud.claim.Claim claimInfo = sharedWorkfileModel.getClaimInfo();
                        if (claimInfo != null && (adjuster = claimInfo.getAdjuster()) != null) {
                            WorkfileViewController workfileViewController2 = workfileViewController;
                            WorkfileContact workfileContact = (WorkfileContact) new JsonSerializer().deserialize(JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.cccis.cccone.views.workFile.WorkfileViewController$observeSharedWorkfileChanges$1$1$emit$lambda$0$$inlined$toJson$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
                                    invoke2(jsonBuilder);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(JsonBuilder Json) {
                                    Intrinsics.checkNotNullParameter(Json, "$this$Json");
                                    Json.setIgnoreUnknownKeys(true);
                                }
                            }, 1, null).encodeToString(com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact.INSTANCE.serializer(), adjuster), (Class) WorkfileContact.class);
                            if (workfileContact != null) {
                                WorkfileExtensions.INSTANCE.updateAdjusterContact(workfileViewController2.getWorkfile(), workfileContact);
                                IWorkfileBusinessLogic workfileBusinessLogic = workfileViewController2.getWorkfileBusinessLogic();
                                List<WorkfileContact> contacts = workfileViewController2.getWorkfile().contacts;
                                Intrinsics.checkNotNullExpressionValue(contacts, "contacts");
                                workfileBusinessLogic.updateContacts(CollectionsKt.toList(contacts));
                                workfileViewController2.getViewModel().getOverviewViewModel().updateInsurance(workfileContact);
                                WorkfileOverviewViewController workfileOverviewViewController = workfileViewController2.contactsViewController;
                                if (workfileOverviewViewController != null) {
                                    workfileOverviewViewController.refreshView$androidApp();
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

    @Subscribe
    public final void onAcquireWorkfileViewModel(AcquireWorkfileViewModelEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.setCurrentState(getViewModel());
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.TabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.isPreExecuted) {
            getViewModel().save();
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.TabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        observeSharedWorkfileChanges();
        EdgeToEdgeUtil edgeToEdgeUtil = EdgeToEdgeUtil.INSTANCE;
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        edgeToEdgeUtil.configureSystemBarsColor(activity, R.color.primaryBlue, true);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.TabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        super.onDeactivated();
        IDrawerController drawerNavigator = getDrawerNavigator();
        if (drawerNavigator != null) {
            drawerNavigator.unlockDrawers();
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.TabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        String str;
        if (this.viewModel != null) {
            getViewModel().dispose();
        }
        Job job = this.syncSharedWorkfileJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Vehicle vehicle = getViewModel().getWorkfile().vehicleInfo;
        if (vehicle != null && (str = vehicle.cccRefID) != null) {
            getRepairMethodsCache().removeVehicleId(str);
            Tracer.traceDebugC("RepairMethods", "Removed cached vehicleId for cccRefId: " + str, new Object[0]);
        }
        INavigationController navigator = getNavigator();
        if (navigator != null) {
            navigator.removeListener(this);
        }
        WorkfileMenuViewController workfileMenuViewController = this.menuViewController;
        if (workfileMenuViewController != null) {
            workfileMenuViewController.dispose();
        }
        getSharedEventBus().unregister(this);
        super.onDispose();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b0, code lost:
    
        if (r0.closeSession(r11) == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e1, code lost:
    
        if (com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel_PredictTotalLossKt.attemptPredictTotalLoss(r0, r11) == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x015c, code lost:
    
        if (r0 == r1) goto L53;
     */
    @Override // com.cccis.framework.ui.android.IViewControllerNavigatationListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onNavigatingAsync(com.cccis.framework.ui.android.ViewController<?> r15, com.cccis.framework.ui.android.ViewController<?> r16, kotlin.coroutines.Continuation<? super java.lang.Boolean> r17) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.WorkfileViewController.onNavigatingAsync(com.cccis.framework.ui.android.ViewController, com.cccis.framework.ui.android.ViewController, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final Unit onNavigatingAsync$lambda$0(WorkfileViewController workfileViewController) {
        Module module = null;
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Unloading Koin Modules from WorkfileVC", null, 2, null);
        Module module2 = workfileViewController.module;
        if (module2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("module");
            module2 = null;
        }
        DefaultContextExtKt.unloadKoinModules(module2);
        WorkfileKoinModuleStore workfileKoinModuleStore = WorkfileKoinModuleStore.INSTANCE;
        Module module3 = workfileViewController.module;
        if (module3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("module");
        } else {
            module = module3;
        }
        workfileKoinModuleStore.clearActiveModule(module);
        return Unit.INSTANCE;
    }

    private final WorkfileLayoutViewController getRootController() {
        IViewController iViewController = this.parentViewController;
        Intrinsics.checkNotNull(iViewController, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.WorkfileLayoutViewController");
        return (WorkfileLayoutViewController) iViewController;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void setHasMenuOptions(boolean hasMenuOptions) {
        super.setHasMenuOptions(hasMenuOptions);
    }

    public final WorkfileMenuViewController getMenuController() {
        WorkfileMenuViewController workfileMenuViewController = this.menuViewController;
        if (workfileMenuViewController != null) {
            return workfileMenuViewController;
        }
        WorkfileMenuViewController workfileMenuViewControllerCreateMenuController = createMenuController();
        this.menuViewController = workfileMenuViewControllerCreateMenuController;
        return workfileMenuViewControllerCreateMenuController;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final WorkfileMenuViewController createMenuController() {
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        TView view = getRootController().getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        INavigationController navigator = getNavigator();
        Intrinsics.checkNotNull(navigator);
        WorkfileMenuViewController workfileMenuViewController = new WorkfileMenuViewController((BaseActivity) activity, (WorkfileLayoutView) view, this, navigator, getRootController(), this, this, getAppViewModel());
        this.menuViewController = workfileMenuViewController;
        workfileMenuViewController.execute(this.savedInstanceState);
        return workfileMenuViewController;
    }

    @Override // com.cccis.cccone.views.workFile.menu.addPhoto.AddPhotoFromMenuDelegate
    public void onPhotoCapturedFromMenu(WorkfileTabItemIdentifier sourceTabId) {
        Intrinsics.checkNotNullParameter(sourceTabId, "sourceTabId");
        List<ViewController> viewControllers = this.viewControllers;
        Intrinsics.checkNotNullExpressionValue(viewControllers, "viewControllers");
        for (IController iController : viewControllers) {
            AddPhotoFromMenuDelegate addPhotoFromMenuDelegate = iController instanceof AddPhotoFromMenuDelegate ? (AddPhotoFromMenuDelegate) iController : null;
            if (addPhotoFromMenuDelegate != null) {
                addPhotoFromMenuDelegate.onPhotoCapturedFromMenu(sourceTabId);
            }
        }
    }

    public final void startNavigationBounceAnimation() {
        ViewGroup internalTabStrip = ((WorkfileView) this.view).getAdjustableTabLayout().getInternalTabStrip();
        if (internalTabStrip != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.activity, com.cccis.framework.ui.R.anim.bounce_animation);
            Intrinsics.checkNotNull(animationLoadAnimation, "null cannot be cast to non-null type android.view.animation.AnimationSet");
            internalTabStrip.startAnimation((AnimationSet) animationLoadAnimation);
        }
        getViewModel().onWorkfileTabAnimationCompleted();
    }

    private final void disableViewsForEndAnimations() {
        WorkfilePhotosTabViewController workfilePhotosTabViewController = this.photosTabViewController;
        if (workfilePhotosTabViewController != null) {
            workfilePhotosTabViewController.disableAllViews();
        }
        WorkfileTasksTabViewController workfileTasksTabViewController = this.tasksTabViewController;
        if (workfileTasksTabViewController != null) {
            workfileTasksTabViewController.disableAllViews();
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.TabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public boolean onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        menu.findItem(R.id.sessionIndicator).setVisible(false);
        return super.onPrepareOptionsMenu(menu);
    }

    public final boolean getExecuteBounceAnimation() {
        return this.executeBounceAnimation;
    }

    public final void setExecuteBounceAnimation(boolean z) {
        this.executeBounceAnimation = z;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.AdjustableTabViewController, com.cccis.framework.ui.android.ViewController
    protected void onViewFinishedLayout() {
        super.onViewFinishedLayout();
        if (this.executeBounceAnimation && getViewModel().getShouldDisplayNavigationAnimation()) {
            this.executeBounceAnimation = false;
            startNavigationBounceAnimation();
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.TabViewController, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        if (this.isDisposed) {
            return;
        }
        ViewController viewController = this.viewControllers.get(position);
        if (viewController != null) {
            if (!getInitialPageSelectCompleted()) {
                WorkfileOverviewViewController workfileOverviewViewController = viewController instanceof WorkfileOverviewViewController ? (WorkfileOverviewViewController) viewController : null;
                if (workfileOverviewViewController != null) {
                    workfileOverviewViewController.setInitialActivationExecuted(false);
                }
            } else if (viewController instanceof WorkfileTabViewController) {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11451(viewController, null), 3, null);
            } else if (viewController instanceof WorkfileTabBindingViewController) {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass2(viewController, null), 3, null);
            } else if (viewController instanceof WorkfileTabMaterialSheetViewController) {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass3(viewController, null), 3, null);
            }
        }
        super.onPageSelected(position);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileViewController$onPageSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileViewController$onPageSelected$1", f = "WorkfileViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C11451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ViewController $selectingVC;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11451(ViewController viewController, Continuation<? super C11451> continuation) {
            super(2, continuation);
            this.$selectingVC = viewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11451(this.$selectingVC, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((WorkfileTabViewController) this.$selectingVC).trackAnalyticsScreenView();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileViewController$onPageSelected$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileViewController$onPageSelected$2", f = "WorkfileViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ViewController $selectingVC;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ViewController viewController, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$selectingVC = viewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$selectingVC, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((WorkfileTabBindingViewController) this.$selectingVC).trackAnalyticsScreenView();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileViewController$onPageSelected$3, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileViewController$onPageSelected$3", f = "WorkfileViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ViewController $selectingVC;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ViewController viewController, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$selectingVC = viewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$selectingVC, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((WorkfileTabMaterialSheetViewController) this.$selectingVC).trackAnalyticsScreenView();
            return Unit.INSTANCE;
        }
    }

    @Subscribe
    public final void onVehicleChanged(VehicleChanged event) {
        List<WorkFileAttachment> attachments;
        Intrinsics.checkNotNullParameter(event, "event");
        Vehicle vehicle = event.getVehicle();
        if (vehicle != null) {
            this.workfile.vehicleInfo = vehicle;
            getViewModel().getWorkfile().buildSheetApplied = Boolean.valueOf(event.getBuildSheetApplied());
            getViewModel().getWorkfile().vehicleInfo = vehicle;
            getViewModel().getVehicleViewModel().setStandardVehicle(event.getStandardVehicle());
            IWorkfileBusinessLogic.updateVehicleInfo$default(getWorkfileBusinessLogic(), vehicle, false, 2, null);
        }
        WorkFileAttachment vinAttachment = event.getVinAttachment();
        if (vinAttachment != null) {
            WorkFileModel value = getWorkfileBusinessLogic().getWorkfileState().getValue();
            List<? extends WorkFileAttachment> mutableList = (value == null || (attachments = value.getAttachments()) == null) ? null : CollectionsKt.toMutableList((Collection) attachments);
            if (mutableList != null) {
                mutableList.add(vinAttachment);
                getWorkfileBusinessLogic().updateAttachments(mutableList);
            }
        }
        this.executeBounceAnimation = true;
        AddVinToWorkfileSource addVinSource = event.getAddVinSource();
        if ((addVinSource == null ? -1 : WhenMappings.$EnumSwitchMapping$0[addVinSource.ordinal()]) == 1) {
            WorkfileVehicleOptionViewController workfileVehicleOptionViewController = this.vehicleOptionViewController;
            if (workfileVehicleOptionViewController != null) {
                WorkfileVehicleOptionViewController.refresh$default(workfileVehicleOptionViewController, false, 1, null);
                return;
            }
            return;
        }
        WorkfileVehicleViewController workfileVehicleViewController = this.vehicleViewController;
        Intrinsics.checkNotNull(workfileVehicleViewController);
        enableViewController(workfileVehicleViewController);
    }

    public final void enableViewController(ViewController<?> viewController) {
        TabLayout.Tab tabAt;
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        if (this.isDisposed || viewController.getDidDispose()) {
            return;
        }
        int iIndexOf = this.viewControllers.indexOf(viewController);
        if (iIndexOf == -1) {
            throw new IllegalStateException(("invalid view controller [" + viewController.getSimpleClassName() + "]").toString());
        }
        if (iIndexOf == this.viewControllers.indexOf(getSelectedTabViewController()) || (tabAt = ((WorkfileView) this.view).getTabLayout().getTabAt(iIndexOf)) == null) {
            return;
        }
        tabAt.select();
    }

    public final void navigateToPhotosTab() {
        WorkfilePhotosTabViewController workfilePhotosTabViewController = this.photosTabViewController;
        Intrinsics.checkNotNull(workfilePhotosTabViewController);
        enableViewController(workfilePhotosTabViewController);
    }

    @Subscribe
    public final void onEstimateCreated(EstimateCreated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EstimateViewController estimateViewController = this.estimateTabViewController;
        if (estimateViewController != null) {
            estimateViewController.shouldReloadContent();
        }
        PartsViewController partsViewController = this.partsTabViewController;
        if (partsViewController != null) {
            partsViewController.shouldReloadContent();
        }
        getViewModel().onEstimateCreated();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileViewController$onPredictTotalLossFromMenu$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileViewController$onPredictTotalLossFromMenu$1", f = "WorkfileViewController.kt", i = {}, l = {687}, m = "invokeSuspend", n = {}, nl = {688}, s = {}, v = 2)
    static final class C11461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11461(Continuation<? super C11461> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileViewController.this.new C11461(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            WorkfileViewController.this.beginPredictTotalLoss(PredictionStartSource.FromMenu);
            return Unit.INSTANCE;
        }
    }

    @Subscribe
    public final void onPredictTotalLossFromMenu(PredictTotalLossFromMenu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new C11461(null), 2, null);
    }

    public final void beginPredictTotalLoss(PredictionStartSource startSource) {
        Intrinsics.checkNotNullParameter(startSource, "startSource");
        launchPredictTotalLoss(startSource);
    }

    private final void launchPredictTotalLoss(PredictionStartSource startSource) {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_PTL_VIEWED, startSource.getAnalyticsLabel());
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        TotalLossActivityKt.startTotalLossActivity(activity, getViewModel().getId(), isJumpStartPermitted());
    }

    public final boolean isJumpStartPermitted() {
        return (getClientFeatureService().isClientFeatureEnabled(ClientDeploymentFeatureCodes.DisableJumpstart) || getAppViewModel().isUserTechnician() || !getViewModel().getWorkfile().isNative) ? false : true;
    }
}
