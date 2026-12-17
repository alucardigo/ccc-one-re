package com.cccis.cccone.views.workFile.viewModels;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.window.core.layout.WindowSizeClass;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt;
import com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.PerfTraceNames;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.p002domainobjects.CustomerVisitStageType;
import com.cccis.cccone.p002domainobjects.FeatureCodes;
import com.cccis.cccone.p002domainobjects.HttpWorkfileWithLockResponse;
import com.cccis.cccone.p002domainobjects.PermissionCodes;
import com.cccis.cccone.p002domainobjects.TechUserPermissionCode;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkfileUpdateRequest;
import com.cccis.cccone.p002domainobjects.WorkfileWithLockResponse;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.p002domainobjects.workfile.predictTotalLoss.TotalLossPredictionResult;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.cxpQuickChat.CxpQuickChatApi;
import com.cccis.cccone.services.estimating.EstimatingSessionStateChangedEvent;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.services.estimating.IEstimatingServiceKt;
import com.cccis.cccone.services.estimating.VehicleOptionError;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.services.totalLoss.ITotalLossService;
import com.cccis.cccone.services.vehicleOption.VehicleOptionsService;
import com.cccis.cccone.services.workfile.ITasksService;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.services.workfile.WorkFileRestApi;
import com.cccis.cccone.views.workFile.areas.checklistTab.WorkfileChecklistTabViewModel;
import com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesViewModel;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.WorkfileOverviewViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.WorkfilePhotosTabViewModel;
import com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel;
import com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.WorkfileTasksTabViewModel;
import com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction;
import com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewModelKt;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.WorkfileVehicleTabViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel;
import com.cccis.cccone.views.workFile.events.NewNoteCreated;
import com.cccis.cccone.views.workFile.events.NewNoteSaved;
import com.cccis.cccone.views.workFile.events.NewTaskCreated;
import com.cccis.cccone.views.workFile.events.NewTaskSaved;
import com.cccis.cccone.views.workFile.events.TaskChange;
import com.cccis.cccone.views.workFile.events.TaskChangeSaved;
import com.cccis.cccone.views.workFile.events.WorkfileSaved;
import com.cccis.cccone.views.workFile.models.ImmutableModelsKt;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.objectModel.BaseModel;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.FileSystemCache;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.cccis.framework.core.common.objectmodel.IPersistable;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.gson.Gson;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import io.ktor.http.LinkHeader;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: compiled from: WorkfileViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0092\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ç\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002ç\u0001Bó\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010#\u001a\u00020$\u0012\u0006\u0010%\u001a\u00020&\u0012\u0006\u0010'\u001a\u00020(\u0012\u0006\u0010)\u001a\u00020*\u0012\u0006\u0010+\u001a\u00020,\u0012\u0006\u0010-\u001a\u00020.\u0012\u0006\u0010/\u001a\u000200\u0012\u0006\u00101\u001a\u000202\u0012\u0006\u00103\u001a\u000204\u0012\n\u00105\u001a\u0006\u0012\u0002\b\u000306\u0012\u0006\u00107\u001a\u000208\u0012\u0006\u00109\u001a\u00020:\u0012\u0006\u0010;\u001a\u00020<¢\u0006\u0004\b=\u0010>J\u0007\u0010¡\u0001\u001a\u00020\u0012J\u0014\u0010¢\u0001\u001a\u00030£\u00012\b\u0010¤\u0001\u001a\u00030¥\u0001H\u0007J\t\u0010¦\u0001\u001a\u00020\u0003H\u0016J\u0019\u0010§\u0001\u001a\u00030£\u00012\u0006\u00107\u001a\u000208H\u0082@¢\u0006\u0003\u0010¨\u0001J#\u0010©\u0001\u001a\u00030£\u00012\b\u0010ª\u0001\u001a\u00030«\u00012\u0006\u00107\u001a\u000208H\u0082@¢\u0006\u0003\u0010¬\u0001J\u0019\u0010\u00ad\u0001\u001a\u00030£\u00012\u0006\u00107\u001a\u000208H\u0082@¢\u0006\u0003\u0010¨\u0001J/\u0010®\u0001\u001a\u0005\u0018\u00010¯\u00012\b\u0010°\u0001\u001a\u00030±\u00012\u0007\u0010²\u0001\u001a\u00020O2\u0007\u0010³\u0001\u001a\u00020OH\u0082@¢\u0006\u0003\u0010´\u0001J8\u0010µ\u0001\u001a\u0005\u0018\u00010¯\u00012\u0006\u00107\u001a\u0002082\u0007\u0010¶\u0001\u001a\u00020O2\u0007\u0010³\u0001\u001a\u00020O2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010JH\u0082@¢\u0006\u0003\u0010·\u0001J\u001d\u0010¸\u0001\u001a\u0005\u0018\u00010¯\u00012\b\u0010°\u0001\u001a\u00030±\u0001H\u0082@¢\u0006\u0003\u0010¹\u0001JU\u0010º\u0001\u001a\u0005\u0018\u00010¯\u00012\t\b\u0002\u0010²\u0001\u001a\u00020O2\t\b\u0002\u0010»\u0001\u001a\u00020O2\t\b\u0002\u0010¼\u0001\u001a\u00020O2\t\b\u0002\u0010³\u0001\u001a\u00020O2\t\b\u0002\u0010¶\u0001\u001a\u00020O2\t\b\u0002\u0010½\u0001\u001a\u00020OH\u0086@¢\u0006\u0003\u0010¾\u0001Jb\u0010¿\u0001\u001a\u00030£\u00012\r\u0010À\u0001\u001a\b0Á\u0001j\u0003`Â\u00012\u0007\u0010Ã\u0001\u001a\u00020J27\b\u0002\u0010Ä\u0001\u001a0\b\u0001\u0012\n\u0012\b0Á\u0001j\u0003`Â\u0001\u0012\u0004\u0012\u00020J\u0012\f\u0012\n\u0012\u0005\u0012\u00030£\u00010Æ\u0001\u0012\u0007\u0012\u0005\u0018\u00010Ç\u0001\u0018\u00010Å\u0001H\u0082@¢\u0006\u0003\u0010È\u0001JC\u0010É\u0001\u001a\u0005\u0018\u00010¯\u00012\r\u0010À\u0001\u001a\b0Á\u0001j\u0003`Â\u00012\t\b\u0002\u0010²\u0001\u001a\u00020O2\t\b\u0002\u0010»\u0001\u001a\u00020O2\t\b\u0002\u0010½\u0001\u001a\u00020OH\u0082@¢\u0006\u0003\u0010Ê\u0001J(\u0010Ë\u0001\u001a\u00020O2\r\u0010À\u0001\u001a\b0Á\u0001j\u0003`Â\u00012\u0007\u0010»\u0001\u001a\u00020OH\u0082@¢\u0006\u0003\u0010Ì\u0001J\u0012\u0010Í\u0001\u001a\u00030£\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0014\u0010Î\u0001\u001a\u00030£\u00012\b\u0010¤\u0001\u001a\u00030Ï\u0001H\u0007J\t\u0010Ð\u0001\u001a\u00020OH\u0016J\n\u0010Ñ\u0001\u001a\u00030£\u0001H\u0016J\b\u0010Õ\u0001\u001a\u00030£\u0001J\u0014\u0010Ý\u0001\u001a\u00030£\u00012\b\u0010¤\u0001\u001a\u00030Þ\u0001H\u0007J\u0014\u0010ß\u0001\u001a\u00030£\u00012\b\u0010¤\u0001\u001a\u00030à\u0001H\u0007J\u0014\u0010á\u0001\u001a\u00030£\u00012\b\u0010¤\u0001\u001a\u00030â\u0001H\u0007J\n\u0010ã\u0001\u001a\u00030£\u0001H\u0014J\b\u0010ä\u0001\u001a\u00030£\u0001J\b\u0010å\u0001\u001a\u00030£\u0001J\u0007\u0010æ\u0001\u001a\u00020OR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010;\u001a\u00020<¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0011\u0010E\u001a\u00020F¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0011\u0010I\u001a\u00020J¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u000e\u0010M\u001a\u00020JX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010N\u001a\u00020O¢\u0006\b\n\u0000\u001a\u0004\bN\u0010PR\u0011\u0010Q\u001a\u00020O8F¢\u0006\u0006\u001a\u0004\bR\u0010PR\u0011\u0010S\u001a\u00020O¢\u0006\b\n\u0000\u001a\u0004\bS\u0010PR\u0011\u0010T\u001a\u00020O¢\u0006\b\n\u0000\u001a\u0004\bU\u0010PR\u0011\u0010V\u001a\u00020W¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u001c\u0010Z\u001a\u0004\u0018\u00010[X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001a\u0010`\u001a\u00020aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u0011\u0010f\u001a\u00020g¢\u0006\b\n\u0000\u001a\u0004\bh\u0010iR\u0011\u0010j\u001a\u00020k¢\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u0013\u0010n\u001a\u0004\u0018\u00010o¢\u0006\b\n\u0000\u001a\u0004\bp\u0010qR\u0013\u0010r\u001a\u0004\u0018\u00010s¢\u0006\b\n\u0000\u001a\u0004\bt\u0010uR\u0011\u0010v\u001a\u00020w¢\u0006\b\n\u0000\u001a\u0004\bx\u0010yR\u001c\u0010z\u001a\u0004\u0018\u00010{X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR!\u0010\u0080\u0001\u001a\u00030\u0081\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0013\u0010\u0086\u0001\u001a\u00020J¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010LR\u001e\u0010\u0088\u0001\u001a\u00020OX\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0089\u0001\u0010P\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0013\u0010\u008c\u0001\u001a\u00020O8F¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010PR\u0013\u0010\u008e\u0001\u001a\u00020O8F¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010PR\u0013\u0010\u0090\u0001\u001a\u00020O8F¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010PR\u0013\u0010\u0092\u0001\u001a\u00020O8F¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010PR\u0016\u0010\u0094\u0001\u001a\u00020O8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010PR\u0013\u0010\u0095\u0001\u001a\u00020O8F¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010PR\u0016\u0010\u0096\u0001\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010@R \u0010\u0098\u0001\u001a\u0004\u0018\u00010JX\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0099\u0001\u0010L\"\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0013\u0010\u009c\u0001\u001a\u00020O8F¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010PR\u0017\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009e\u00018F¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010Ò\u0001\u001a\u00020O8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÒ\u0001\u0010PR\u0016\u0010Ó\u0001\u001a\u00020O8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÔ\u0001\u0010PR\u0018\u0010Ö\u0001\u001a\u00030×\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bØ\u0001\u0010Ù\u0001R\u0013\u0010Ú\u0001\u001a\u00020O8F¢\u0006\u0007\u001a\u0005\bÛ\u0001\u0010PR\u0013\u0010Ü\u0001\u001a\u00020O8F¢\u0006\u0007\u001a\u0005\bÜ\u0001\u0010P¨\u0006è\u0001"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "Lcom/cccis/framework/core/android/objectModel/BaseModel;", "Lcom/cccis/framework/core/common/objectmodel/IPersistable;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workfile", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "tasksService", "Lcom/cccis/cccone/services/workfile/ITasksService;", "quickChatApi", "Lcom/cccis/cccone/services/cxpQuickChat/CxpQuickChatApi;", "workFileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "workfileRestApi", "Lcom/cccis/cccone/services/workfile/WorkFileRestApi;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "context", "Landroid/content/Context;", "vehicleTabViewModelFactory", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/WorkfileVehicleTabViewModel$Factory;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "eventBus", "Lcom/squareup/otto/Bus;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "gson", "Lcom/google/gson/Gson;", "resResolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "timeFormatter", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "eaaSSessionAlertViewController", "Lcom/cccis/cccone/app/ui/views/alerts/session/EaaSSessionAlertViewController;", "vehicleOptionsService", "Lcom/cccis/cccone/services/vehicleOption/VehicleOptionsService;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/FileSystemCache;", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "totalLossService", "Lcom/cccis/cccone/services/totalLoss/ITotalLossService;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;Lcom/cccis/cccone/services/workfile/ITasksService;Lcom/cccis/cccone/services/cxpQuickChat/CxpQuickChatApi;Lcom/cccis/cccone/services/workfile/IWorkfileService;Lcom/cccis/cccone/services/workfile/WorkFileRestApi;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/cccone/app/AppViewModel;Landroid/content/Context;Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/WorkfileVehicleTabViewModel$Factory;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/cccone/services/authorization/AuthorizationService;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;Lcom/squareup/otto/Bus;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;Lcom/google/gson/Gson;Lcom/cccis/framework/core/android/tools/ResourceResolver;Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;Lcom/cccis/cccone/app/ui/views/alerts/session/EaaSSessionAlertViewController;Lcom/cccis/cccone/services/vehicleOption/VehicleOptionsService;Lcom/cccis/cccone/services/attachment/AttachmentService;Lcom/cccis/framework/core/common/caching/FileSystemCache;Lcom/cccis/cccone/services/estimating/IEstimatingService;Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;Lcom/cccis/cccone/services/totalLoss/ITotalLossService;)V", "getWorkfile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getTotalLossService", "()Lcom/cccis/cccone/services/totalLoss/ITotalLossService;", "id", "", "getId", "()J", "repairOrderNumber", "", "getRepairOrderNumber", "()Ljava/lang/String;", "jobNumber", "isCarwiseEnabled", "", "()Z", "hasChecklistFeature", "getHasChecklistFeature", "isTechnician", "canViewWorkOrders", "getCanViewWorkOrders", "currentUserType", "Lcom/cccis/cccone/constants/EventNames$UserType;", "getCurrentUserType", "()Lcom/cccis/cccone/constants/EventNames$UserType;", "vehicleScheduledOutDateTime", "Ljava/util/Date;", "getVehicleScheduledOutDateTime", "()Ljava/util/Date;", "setVehicleScheduledOutDateTime", "(Ljava/util/Date;)V", "overviewViewModel", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/WorkfileOverviewViewModel;", "getOverviewViewModel", "()Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/WorkfileOverviewViewModel;", "setOverviewViewModel", "(Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/WorkfileOverviewViewModel;)V", "notesViewModel", "Lcom/cccis/cccone/views/workFile/areas/notes/WorkfileNotesViewModel;", "getNotesViewModel", "()Lcom/cccis/cccone/views/workFile/areas/notes/WorkfileNotesViewModel;", "repairPlanViewModel", "Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPlanViewModel;", "getRepairPlanViewModel", "()Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPlanViewModel;", "checklistViewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/WorkfileChecklistTabViewModel;", "getChecklistViewModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/WorkfileChecklistTabViewModel;", "tasksTabViewModel", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/WorkfileTasksTabViewModel;", "getTasksTabViewModel", "()Lcom/cccis/cccone/views/workFile/areas/tasksTab/viewModels/WorkfileTasksTabViewModel;", "vehicleOptionViewModel", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/WorkfileVehicleOptionsViewModel;", "getVehicleOptionViewModel", "()Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/WorkfileVehicleOptionsViewModel;", "photosTabViewModel", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/WorkfilePhotosTabViewModel;", "getPhotosTabViewModel", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/WorkfilePhotosTabViewModel;", "setPhotosTabViewModel", "(Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/WorkfilePhotosTabViewModel;)V", "vehicleViewModel", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/WorkfileVehicleTabViewModel;", "getVehicleViewModel", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/WorkfileVehicleTabViewModel;", "vehicleViewModel$delegate", "Lkotlin/Lazy;", LinkHeader.Parameters.Title, "getTitle", "shouldCancelClosing", "getShouldCancelClosing", "setShouldCancelClosing", "(Z)V", "hasViewPartsPermissions", "getHasViewPartsPermissions", "hasViewWorkOrdersTabPermissions", "getHasViewWorkOrdersTabPermissions", "canOverrideLock", "getCanOverrideLock", "canLockEstimate", "getCanLockEstimate", "isRepairOrder", "isAssignment", "latestWorkfile", "getLatestWorkfile", "eaasSessionId", "getEaasSessionId", "setEaasSessionId", "(Ljava/lang/String;)V", "isTotalLossAvailable", "totalLossPrediction", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/result/TotalLossPrediction;", "getTotalLossPrediction", "()Lcom/cccis/cccone/views/workFile/areas/totalLoss/result/TotalLossPrediction;", "exposeAppViewModel", "onSessionStateChanged", "", "event", "Lcom/cccis/cccone/services/estimating/EstimatingSessionStateChangedEvent;", EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, "openEstimatingSession", "(Lcom/cccis/cccone/services/estimating/IEstimatingService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInspectedVehicle", "standardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "(Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;Lcom/cccis/cccone/services/estimating/IEstimatingService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setVehicleOptions", "updateWorkfileWithLockAsync", "Lcom/cccis/cccone/domainobjects/WorkfileWithLockResponse;", "request", "Lcom/cccis/cccone/domainobjects/WorkfileUpdateRequest;", "saveVehicleOptions", "shouldCloseSession", "(Lcom/cccis/cccone/domainobjects/WorkfileUpdateRequest;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveToEaaS", "overrideLock", "(Lcom/cccis/cccone/services/estimating/IEstimatingService;ZZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveToRFCloud", "(Lcom/cccis/cccone/domainobjects/WorkfileUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveWorkFileAsync", "shouldRetry", "showSaveDialog", "isJumpStarting", "(ZZZZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "displayError", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "onDisplayErrorAsync", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/Exception;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSaveWorkfileError", "(Ljava/lang/Exception;ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onEaaSError", "(Ljava/lang/Exception;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateWorkfileForUpdate", "onWorkfileSavedEvent", "Lcom/cccis/cccone/views/workFile/events/WorkfileSaved;", "isDirty", "resetDirtyState", "isBuildSheetDirty", "photoSharingStateIsDirty", "getPhotoSharingStateIsDirty", "onWorkfileTabAnimationCompleted", "workfileTabAnimationCount", "", "getWorkfileTabAnimationCount", "()I", "shouldDisplayNavigationAnimation", "getShouldDisplayNavigationAnimation", "isAlternateLanguageEnabled", "onWorkfileTasksUpdated", "Lcom/cccis/cccone/views/workFile/events/TaskChange;", "onNewTaskCreated", "Lcom/cccis/cccone/views/workFile/events/NewTaskCreated;", "onNewNoteCreated", "Lcom/cccis/cccone/views/workFile/events/NewNoteCreated;", "onDispose", "onJumpStartReady", "onEstimateCreated", "shouldShowPTLButton", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileViewModel extends BaseModel implements IPersistable<WorkFile> {
    public static final int TabBarAnimationLimit = 5;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final AppViewModel appViewModel;
    private final AuthorizationService authorizationService;
    private final boolean canViewWorkOrders;
    private final WorkfileChecklistTabViewModel checklistViewModel;
    private final Context context;
    private final EventNames.UserType currentUserType;
    private final EaaSSessionAlertViewController eaaSSessionAlertViewController;
    private String eaasSessionId;
    private final IEstimatingService estimatingService;
    private final Bus eventBus;
    private final long id;
    private final boolean isCarwiseEnabled;
    private final boolean isTechnician;
    private final String jobNumber;
    private final WorkfileNotesViewModel notesViewModel;
    private WorkfileOverviewViewModel overviewViewModel;
    private WorkfilePhotosTabViewModel photosTabViewModel;
    private final String repairOrderNumber;
    private final WorkFileRepairPlanViewModel repairPlanViewModel;
    private boolean shouldCancelClosing;
    private final WorkfileTasksTabViewModel tasksTabViewModel;
    private final String title;
    private final ITotalLossService totalLossService;
    private final UserSettingsService userSettingsService;
    private final WorkfileVehicleOptionsViewModel vehicleOptionViewModel;
    private Date vehicleScheduledOutDateTime;
    private final WorkfileVehicleTabViewModel.Factory vehicleTabViewModelFactory;

    /* JADX INFO: renamed from: vehicleViewModel$delegate, reason: from kotlin metadata */
    private final Lazy vehicleViewModel;
    private final IWorkfileService workFileService;
    private final WorkFile workfile;
    private final IWorkfileRepository workfileRepository;
    private final WorkFileRestApi workfileRestApi;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$onEaaSError$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel", f = "WorkfileViewModel.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {672, 684, 690}, m = "onEaaSError", n = {"ex", "shouldRetry", "ex", "workfileLockError", "name", "shouldRetry", "ex", "workfileLockError", "shouldRetry"}, nl = {675, 690, 693}, s = {"L$0", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileViewModel.this.onEaaSError(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$onSaveWorkfileError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel", f = "WorkfileViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15, 15, 15, 16, 16, 16, 16, 17, 17, 17, 17}, l = {561, 578, 583, 596, 600, 615, 619, 622, 626, 627, 631, 635, 637, 640, 644, 647, 651, 654}, m = "onSaveWorkfileError", n = {"ex", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "ex", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "ex", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "ex", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "result", "ex", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "ex", "response", "cause", "httpEx", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "$i$a$-let-WorkfileViewModel$onSaveWorkfileError$2", "ex", "response", "cause", "httpEx", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "$i$a$-let-WorkfileViewModel$onSaveWorkfileError$2", "ex", "response", "cause", "httpEx", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "$i$a$-let-WorkfileViewModel$onSaveWorkfileError$2", "ex", "response", "cause", "httpEx", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "$i$a$-let-WorkfileViewModel$onSaveWorkfileError$2", "ex", "response", "cause", "httpEx", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "$i$a$-let-WorkfileViewModel$onSaveWorkfileError$2", "ex", "response", "cause", "httpEx", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "$i$a$-let-WorkfileViewModel$onSaveWorkfileError$2", "ex", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "ex", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "ex", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "ex", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "ex", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "shouldRetry", "ex", "saveVehicleOptions", "shouldRetry", "isJumpStarting", "ex", "saveVehicleOptions", "shouldRetry", "isJumpStarting"}, nl = {568, 581, 590, 600, TypedValues.MotionType.TYPE_EASING, 618, 621, 625, 627, 631, 633, 636, 639, 643, 646, 651, 653, 658}, s = {"L$0", "Z$0", "Z$1", "Z$2", "L$0", "Z$0", "Z$1", "Z$2", "L$0", "Z$0", "Z$1", "Z$2", "L$0", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "I$0", "L$0", "Z$0", "Z$1", "Z$2", "L$0", "Z$0", "Z$1", "Z$2", "L$0", "Z$0", "Z$1", "Z$2", "L$0", "Z$0", "Z$1", "Z$2", "L$0", "Z$0", "Z$1", "Z$2", "Z$3", "L$0", "Z$0", "Z$1", "Z$2", "L$0", "Z$0", "Z$1", "Z$2"}, v = 2)
    static final class C12241 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        boolean Z$3;
        int label;
        /* synthetic */ Object result;

        C12241(Continuation<? super C12241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileViewModel.this.onSaveWorkfileError(null, false, false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$saveToEaaS$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel", f = "WorkfileViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {431, 463}, m = "saveToEaaS", n = {"estimatingService", "eaasSessionId", "perfTrace", "overrideLock", "shouldCloseSession", "estimatingService", "eaasSessionId", "perfTrace", "response", "overrideLock", "shouldCloseSession"}, nl = {432, 464}, s = {"L$0", "L$1", "L$2", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1"}, v = 2)
    static final class C12251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C12251(Continuation<? super C12251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileViewModel.this.saveToEaaS(null, false, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$saveWorkFileAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel", f = "WorkfileViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8}, l = {517, 518, 536, 522, 524, 536, 531, 536, 536}, m = "saveWorkFileAsync", n = {"overlay", "request", "saveVehicleOptions", "shouldRetry", "showSaveDialog", "shouldCloseSession", "overrideLock", "isJumpStarting", "overlay", "request", "response", "saveVehicleOptions", "shouldRetry", "showSaveDialog", "shouldCloseSession", "overrideLock", "isJumpStarting", "overlay", "saveVehicleOptions", "shouldRetry", "showSaveDialog", "shouldCloseSession", "overrideLock", "isJumpStarting", "overlay", "ex", "saveVehicleOptions", "shouldRetry", "showSaveDialog", "shouldCloseSession", "overrideLock", "isJumpStarting", "overlay", "ex", "saveVehicleOptions", "shouldRetry", "showSaveDialog", "shouldCloseSession", "overrideLock", "isJumpStarting", "overlay", "saveVehicleOptions", "shouldRetry", "showSaveDialog", "shouldCloseSession", "overrideLock", "isJumpStarting", "overlay", "ex", "ex", "saveVehicleOptions", "shouldRetry", "showSaveDialog", "shouldCloseSession", "overrideLock", "isJumpStarting", "overlay", "saveVehicleOptions", "shouldRetry", "showSaveDialog", "shouldCloseSession", "overrideLock", "isJumpStarting", "overlay", "saveVehicleOptions", "shouldRetry", "showSaveDialog", "shouldCloseSession", "overrideLock", "isJumpStarting"}, nl = {518, 520, 520, 523, 536, 524, 532, 536, 514}, s = {"L$0", "L$1", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5", "L$0", "L$1", "L$2", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5", "L$0", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5", "L$0", "L$1", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5", "L$0", "L$1", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5", "L$0", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5", "L$0", "L$1", "L$2", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5", "L$0", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5", "L$0", "Z$0", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5"}, v = 2)
    static final class C12261 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        boolean Z$3;
        boolean Z$4;
        boolean Z$5;
        int label;
        /* synthetic */ Object result;

        C12261(Continuation<? super C12261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileViewModel.this.saveWorkFileAsync(false, false, false, false, false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$setInspectedVehicle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel", f = "WorkfileViewModel.kt", i = {0, 0, 1, 1}, l = {334, 337}, m = "setInspectedVehicle", n = {"standardVehicle", "estimatingService", "standardVehicle", "estimatingService"}, nl = {336, 338}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C12271 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12271(Continuation<? super C12271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileViewModel.this.setInspectedVehicle(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$setVehicleOptions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel", f = "WorkfileViewModel.kt", i = {0, 1}, l = {341, 345}, m = "setVehicleOptions", n = {"estimatingService", "estimatingService"}, nl = {343, 349}, s = {"L$0", "L$0"}, v = 2)
    static final class C12281 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12281(Continuation<? super C12281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileViewModel.this.setVehicleOptions(null, this);
        }
    }

    public WorkfileViewModel(WorkFile workfile, ReferenceDataService referenceDataService, ITasksService tasksService, CxpQuickChatApi quickChatApi, IWorkfileService workFileService, WorkFileRestApi workfileRestApi, ApplicationDialog appDialog, AppViewModel appViewModel, Context context, WorkfileVehicleTabViewModel.Factory vehicleTabViewModelFactory, UserSettingsService userSettingsService, AuthorizationService authorizationService, IWorkfileRepository workfileRepository, IWorkfileBusinessLogic workfileBusinessLogic, Bus eventBus, IAnalyticsService analyticsService, IEnvironmentSettingsService environmentSettingsService, NetworkConnectivityService networkConnectivityService, IClientFeatureService clientFeatureService, Gson gson, ResourceResolver resResolver, ITimeFormatProvider timeFormatter, EaaSSessionAlertViewController eaaSSessionAlertViewController, VehicleOptionsService vehicleOptionsService, AttachmentService attachmentService, FileSystemCache<?> fileSystemCache, IEstimatingService estimatingService, BuildSheetUtil buildSheetUtil, ITotalLossService totalLossService) {
        WorkFile workFile;
        Bus bus;
        String str;
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(tasksService, "tasksService");
        Intrinsics.checkNotNullParameter(quickChatApi, "quickChatApi");
        Intrinsics.checkNotNullParameter(workFileService, "workFileService");
        Intrinsics.checkNotNullParameter(workfileRestApi, "workfileRestApi");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vehicleTabViewModelFactory, "vehicleTabViewModelFactory");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(authorizationService, "authorizationService");
        Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(resResolver, "resResolver");
        Intrinsics.checkNotNullParameter(timeFormatter, "timeFormatter");
        Intrinsics.checkNotNullParameter(eaaSSessionAlertViewController, "eaaSSessionAlertViewController");
        Intrinsics.checkNotNullParameter(vehicleOptionsService, "vehicleOptionsService");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        Intrinsics.checkNotNullParameter(estimatingService, "estimatingService");
        Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
        Intrinsics.checkNotNullParameter(totalLossService, "totalLossService");
        this.workfile = workfile;
        this.workFileService = workFileService;
        this.workfileRestApi = workfileRestApi;
        this.appDialog = appDialog;
        this.appViewModel = appViewModel;
        this.context = context;
        this.vehicleTabViewModelFactory = vehicleTabViewModelFactory;
        this.userSettingsService = userSettingsService;
        this.authorizationService = authorizationService;
        this.workfileRepository = workfileRepository;
        this.eventBus = eventBus;
        this.analyticsService = analyticsService;
        this.eaaSSessionAlertViewController = eaaSSessionAlertViewController;
        this.estimatingService = estimatingService;
        this.totalLossService = totalLossService;
        Long id = workfile.id;
        Intrinsics.checkNotNullExpressionValue(id, "id");
        this.id = id.longValue();
        String str2 = workfile.repairOrderNumber;
        String str3 = str2 == null ? "" : str2;
        this.repairOrderNumber = str3;
        String str4 = workfile.jobNumber;
        str4 = str4 == null ? "" : str4;
        this.jobNumber = str4;
        this.isCarwiseEnabled = workfile.isCarwiseEnabled;
        this.isTechnician = appViewModel.isUserTechnician();
        this.canViewWorkOrders = appViewModel.getUser().hasPermission(TechUserPermissionCode.ViewWorkOrders.getValue());
        EventNames.UserType currentUserType = appViewModel.getCurrentUserType();
        Intrinsics.checkNotNullExpressionValue(currentUserType, "getCurrentUserType(...)");
        this.currentUserType = currentUserType;
        this.vehicleScheduledOutDateTime = workfile.vehicleScheduledOutDateTime;
        this.vehicleViewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileViewModel.vehicleViewModel_delegate$lambda$0(this.f$0);
            }
        });
        if (workfile.originalBuildSheetApplied == null) {
            workfile.originalBuildSheetApplied = workfile.buildSheetApplied;
        }
        boolean z = !appViewModel.isUserTechnician();
        boolean zIsUserTechnician = appViewModel.isUserTechnician();
        String str5 = str4;
        String str6 = str3;
        this.overviewViewModel = new WorkfileOverviewViewModel(resResolver, workfile, appViewModel, quickChatApi, authorizationService, z, zIsUserTechnician);
        this.vehicleOptionViewModel = new WorkfileVehicleOptionsViewModel(appViewModel, eventBus, gson, clientFeatureService, networkConnectivityService, workfileRepository, analyticsService, workfileBusinessLogic, this, vehicleOptionsService, attachmentService, fileSystemCache, estimatingService, buildSheetUtil);
        this.notesViewModel = new WorkfileNotesViewModel(this, referenceDataService, timeFormatter);
        WorkFileRepairPlanViewModel workFileRepairPlanViewModel = new WorkFileRepairPlanViewModel(this, workfileRestApi, appDialog);
        addDisposable(workFileRepairPlanViewModel);
        this.repairPlanViewModel = workFileRepairPlanViewModel;
        if (appViewModel.isUserTechnician()) {
            if (getHasChecklistFeature() && appViewModel.getUser().hasPermission(TechUserPermissionCode.ManageChecklist.getValue())) {
                workFile = workfile;
                Vehicle vehicleInfo = workFile.vehicleInfo;
                Intrinsics.checkNotNullExpressionValue(vehicleInfo, "vehicleInfo");
                WorkfileChecklistTabViewModel workfileChecklistTabViewModel = new WorkfileChecklistTabViewModel(this, ImmutableModelsKt.immutable(vehicleInfo), authorizationService, eventBus, timeFormatter, isAlternateLanguageEnabled());
                bus = eventBus;
                addDisposable(workfileChecklistTabViewModel);
                this.checklistViewModel = workfileChecklistTabViewModel;
                this.tasksTabViewModel = null;
            } else {
                workFile = workfile;
                bus = eventBus;
                this.tasksTabViewModel = new WorkfileTasksTabViewModel(this, tasksService, timeFormatter, bus);
                this.checklistViewModel = null;
            }
        } else {
            workFile = workfile;
            bus = eventBus;
            if (getHasChecklistFeature()) {
                Vehicle vehicleInfo2 = workFile.vehicleInfo;
                Intrinsics.checkNotNullExpressionValue(vehicleInfo2, "vehicleInfo");
                WorkfileChecklistTabViewModel workfileChecklistTabViewModel2 = new WorkfileChecklistTabViewModel(this, ImmutableModelsKt.immutable(vehicleInfo2), authorizationService, bus, timeFormatter, isAlternateLanguageEnabled());
                addDisposable(workfileChecklistTabViewModel2);
                this.checklistViewModel = workfileChecklistTabViewModel2;
                this.tasksTabViewModel = null;
            } else {
                this.tasksTabViewModel = new WorkfileTasksTabViewModel(this, tasksService, timeFormatter, bus);
                this.checklistViewModel = null;
            }
        }
        String displayName = workFile.getOwner(zIsUserTechnician).getDisplayName(zIsUserTechnician);
        if (appViewModel.getRepairer().isEstimatingOnly) {
            String str7 = str5;
            str = StringsKt.isBlank(str7) ? displayName : str7;
        } else {
            String str8 = str6;
            str = StringsKt.isBlank(str8) ? displayName : str8;
        }
        this.title = str;
        bus.register(this);
        if (getTotalLossPrediction() != null) {
            TotalLossPrediction totalLossPrediction = getTotalLossPrediction();
            Intrinsics.checkNotNull(totalLossPrediction);
            analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_PTL_FOUND, TotalLossResultViewModelKt.toAnalyticsLabel(totalLossPrediction));
        }
    }

    public final WorkFile getWorkfile() {
        return this.workfile;
    }

    public final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    public final ITotalLossService getTotalLossService() {
        return this.totalLossService;
    }

    public final long getId() {
        return this.id;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: isCarwiseEnabled, reason: from getter */
    public final boolean getIsCarwiseEnabled() {
        return this.isCarwiseEnabled;
    }

    public final boolean getHasChecklistFeature() {
        return this.appViewModel.hasChecklistFeature();
    }

    /* JADX INFO: renamed from: isTechnician, reason: from getter */
    public final boolean getIsTechnician() {
        return this.isTechnician;
    }

    public final boolean getCanViewWorkOrders() {
        return this.canViewWorkOrders;
    }

    public final EventNames.UserType getCurrentUserType() {
        return this.currentUserType;
    }

    public final Date getVehicleScheduledOutDateTime() {
        return this.vehicleScheduledOutDateTime;
    }

    public final void setVehicleScheduledOutDateTime(Date date) {
        this.vehicleScheduledOutDateTime = date;
    }

    public final WorkfileOverviewViewModel getOverviewViewModel() {
        return this.overviewViewModel;
    }

    public final void setOverviewViewModel(WorkfileOverviewViewModel workfileOverviewViewModel) {
        Intrinsics.checkNotNullParameter(workfileOverviewViewModel, "<set-?>");
        this.overviewViewModel = workfileOverviewViewModel;
    }

    public final WorkfileNotesViewModel getNotesViewModel() {
        return this.notesViewModel;
    }

    public final WorkFileRepairPlanViewModel getRepairPlanViewModel() {
        return this.repairPlanViewModel;
    }

    public final WorkfileChecklistTabViewModel getChecklistViewModel() {
        return this.checklistViewModel;
    }

    public final WorkfileTasksTabViewModel getTasksTabViewModel() {
        return this.tasksTabViewModel;
    }

    public final WorkfileVehicleOptionsViewModel getVehicleOptionViewModel() {
        return this.vehicleOptionViewModel;
    }

    public final WorkfilePhotosTabViewModel getPhotosTabViewModel() {
        return this.photosTabViewModel;
    }

    public final void setPhotosTabViewModel(WorkfilePhotosTabViewModel workfilePhotosTabViewModel) {
        this.photosTabViewModel = workfilePhotosTabViewModel;
    }

    public final WorkfileVehicleTabViewModel getVehicleViewModel() {
        return (WorkfileVehicleTabViewModel) this.vehicleViewModel.getValue();
    }

    static final WorkfileVehicleTabViewModel vehicleViewModel_delegate$lambda$0(WorkfileViewModel workfileViewModel) {
        Context context = workfileViewModel.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (WorkfileVehicleTabViewModel) ViewModelProviders.of((FragmentActivity) context, workfileViewModel.vehicleTabViewModelFactory).get(WorkfileVehicleTabViewModel.class);
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getShouldCancelClosing() {
        return this.shouldCancelClosing;
    }

    public final void setShouldCancelClosing(boolean z) {
        this.shouldCancelClosing = z;
    }

    public final boolean getHasViewPartsPermissions() {
        return this.authorizationService.hasFeatureCode(FeatureCodes.CCWPT) && isRepairOrder();
    }

    public final boolean getHasViewWorkOrdersTabPermissions() {
        return this.authorizationService.hasFeatureCode(FeatureCodes.CCWLB) && isRepairOrder();
    }

    public final boolean getCanOverrideLock() {
        return this.appViewModel.getUser().hasPermission(PermissionCodes.canOverrideWorkfileLock);
    }

    public final boolean getCanLockEstimate() {
        return this.appViewModel.getUser().hasPermission(PermissionCodes.canLockEstimate);
    }

    private final boolean isRepairOrder() {
        return this.workfile.stage == CustomerVisitStageType.CUSTOMER_VISIT_STAGE_REPAIR_ORDER && !this.appViewModel.getRepairer().isEstimatingOnly;
    }

    public final boolean isAssignment() {
        return this.workfile.stage == CustomerVisitStageType.CUSTOMER_VISIT_STAGE_ASSIGNMENT;
    }

    private final WorkFile getLatestWorkfile() {
        WorkFile workfile$default = IWorkfileRepository.getWorkfile$default(this.workfileRepository, this.id, false, 2, null);
        return workfile$default == null ? this.workfile : workfile$default;
    }

    public final String getEaasSessionId() {
        return this.eaasSessionId;
    }

    public final void setEaasSessionId(String str) {
        this.eaasSessionId = str;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    public final boolean isTotalLossAvailable() {
        boolean z;
        if (this.isTechnician) {
            TracerKt.getTracerX().traceInfo("Workfile# " + getLatestWorkfile().id + " is not TotalLossAvailable because user is a technician.");
            return false;
        }
        boolean zIsTotalLossFeatureEnabled = WorkfileViewModelKt.isTotalLossFeatureEnabled(getLatestWorkfile());
        String str = getLatestWorkfile().estimateSupplementNumber;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null || !StringsKt.startsWith$default(lowerCase, "s", false, 2, (Object) null)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        boolean z2 = !z;
        boolean z3 = getLatestWorkfile().isEstimateLocked;
        boolean z4 = !z3;
        TracerKt.getTracerX().traceInfo("Latest Workfile# " + getLatestWorkfile().id + " isTotalLossFeatureEnabled = " + zIsTotalLossFeatureEnabled + ", estimateSupplementNumber does not start with 'S' = " + z2 + ", and isNotEstimateLocked = " + z4 + ". It isTotalLossAvailable = " + ((!zIsTotalLossFeatureEnabled || z || z3) ? false : true));
        return (!zIsTotalLossFeatureEnabled || z || z3) ? false : true;
    }

    public final TotalLossPrediction getTotalLossPrediction() {
        if (this.workfile.totalLossPredictionResult == null) {
            return null;
        }
        TotalLossPredictionResult totalLossPredictionResult = this.workfile.totalLossPredictionResult;
        Intrinsics.checkNotNull(totalLossPredictionResult);
        String totalLossPredictionCode = totalLossPredictionResult.getTotalLossPredictionCode();
        if (totalLossPredictionCode != null) {
            return TotalLossResultViewModelKt.toTotalLossPrediction(totalLossPredictionCode);
        }
        return null;
    }

    /* JADX INFO: renamed from: exposeAppViewModel, reason: from getter */
    public final AppViewModel getAppViewModel() {
        return this.appViewModel;
    }

    @Subscribe
    public final void onSessionStateChanged(EstimatingSessionStateChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.id == event.getState().getWorkfileId()) {
            this.eaasSessionId = event.getState().isSessionOpen() ? event.getState().getSessionId() : null;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.IPersistable
    public WorkFile save() {
        WorkFile latestWorkfile = getLatestWorkfile();
        latestWorkfile.vehicleInfo = getVehicleViewModel().save();
        return latestWorkfile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object openEstimatingSession(IEstimatingService iEstimatingService, Continuation<? super Unit> continuation) {
        if (!iEstimatingService.getIsSessionOpen()) {
            Object objOpenSession = iEstimatingService.openSession(continuation);
            return objOpenSession == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOpenSession : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0086, code lost:
    
        if (r7.setInspectedVehicle(r6, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setInspectedVehicle(com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle r6, com.cccis.cccone.services.estimating.IEstimatingService r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel.C12271
            if (r0 == 0) goto L14
            r0 = r8
            com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$setInspectedVehicle$1 r0 = (com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel.C12271) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$setInspectedVehicle$1 r0 = new com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$setInspectedVehicle$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.L$1
            com.cccis.cccone.services.estimating.IEstimatingService r5 = (com.cccis.cccone.services.estimating.IEstimatingService) r5
            java.lang.Object r5 = r0.L$0
            com.cccis.cccone.domainobjects.vehicle.StandardVehicle r5 = (com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L89
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            com.cccis.cccone.services.estimating.IEstimatingService r7 = (com.cccis.cccone.services.estimating.IEstimatingService) r7
            java.lang.Object r6 = r0.L$0
            com.cccis.cccone.domainobjects.vehicle.StandardVehicle r6 = (com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L4a:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r5.openEstimatingSession(r7, r0)
            if (r8 != r1) goto L5a
            goto L88
        L5a:
            com.cccis.cccone.domainobjects.WorkFile r5 = r5.workfile
            java.lang.Long r5 = r5.id
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "Setting standard vehicle to EaaS, workfileId "
            r8.<init>(r2)
            r8.append(r5)
            java.lang.String r5 = r8.toString()
            r8 = 0
            java.lang.Object[] r8 = new java.lang.Object[r8]
            java.lang.String r2 = "EaaS"
            com.cccis.framework.core.common.api.Tracer.traceDebugC(r2, r5, r8)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r5 = r7.setInspectedVehicle(r6, r0)
            if (r5 != r1) goto L89
        L88:
            return r1
        L89:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel.setInspectedVehicle(com.cccis.cccone.domainobjects.vehicle.StandardVehicle, com.cccis.cccone.services.estimating.IEstimatingService, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
    
        if (r7.setVehicleOptions(r8, r2, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setVehicleOptions(com.cccis.cccone.services.estimating.IEstimatingService r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel.C12281
            if (r0 == 0) goto L14
            r0 = r8
            com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$setVehicleOptions$1 r0 = (com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel.C12281) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$setVehicleOptions$1 r0 = new com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$setVehicleOptions$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L42
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r7 = r0.L$0
            com.cccis.cccone.services.estimating.IEstimatingService r7 = (com.cccis.cccone.services.estimating.IEstimatingService) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L91
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.lang.Object r7 = r0.L$0
            com.cccis.cccone.services.estimating.IEstimatingService r7 = (com.cccis.cccone.services.estimating.IEstimatingService) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L50
        L42:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r6.openEstimatingSession(r7, r0)
            if (r8 != r1) goto L50
            goto L90
        L50:
            com.cccis.cccone.domainobjects.WorkFile r8 = r6.workfile
            java.lang.Long r8 = r8.id
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "Setting workfile vehicle options to EaaS, workfileId "
            r2.<init>(r5)
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r5 = "EaaS"
            com.cccis.framework.core.common.api.Tracer.traceDebugC(r5, r8, r2)
            com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel r8 = r6.vehicleOptionViewModel
            java.util.Set r8 = r8.getCurrentSelectedCodes()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.List r8 = kotlin.collections.CollectionsKt.toList(r8)
            com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel r2 = r6.vehicleOptionViewModel
            com.cccis.cccone.domainobjects.Vehicle r2 = r2.getVehicle()
            if (r2 == 0) goto L81
            java.util.List<java.lang.String> r2 = r2.selectedPackages
            goto L82
        L81:
            r2 = r3
        L82:
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r7 = r7.setVehicleOptions(r8, r2, r0)
            if (r7 != r1) goto L91
        L90:
            return r1
        L91:
            com.cccis.framework.core.common.analytics.IAnalyticsService r6 = r6.analyticsService
            java.lang.String r7 = "Vehicle"
            java.lang.String r8 = "options_saved"
            r6.mo11317trackEvent(r7, r8, r3)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel.setVehicleOptions(com.cccis.cccone.services.estimating.IEstimatingService, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$updateWorkfileWithLockAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/WorkfileWithLockResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$updateWorkfileWithLockAsync$2", f = "WorkfileViewModel.kt", i = {0, 0, 2, 3, 4}, l = {363, 368, 384, 395, 412}, m = "invokeSuspend", n = {"stdVehicle", "$i$a$-let-WorkfileViewModel$updateWorkfileWithLockAsync$2$1", "eaasSessionId", "eaasSessionId", "response"}, nl = {364, 372, 385, 396, 415}, s = {"L$0", "I$0", "L$0", "L$0", "L$0"}, v = 2)
    static final class C12292 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkfileWithLockResponse>, Object> {
        final /* synthetic */ WorkfileUpdateRequest $request;
        final /* synthetic */ boolean $saveVehicleOptions;
        final /* synthetic */ boolean $shouldCloseSession;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12292(boolean z, WorkfileUpdateRequest workfileUpdateRequest, boolean z2, Continuation<? super C12292> continuation) {
            super(2, continuation);
            this.$saveVehicleOptions = z;
            this.$request = workfileUpdateRequest;
            this.$shouldCloseSession = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileViewModel.this.new C12292(this.$saveVehicleOptions, this.$request, this.$shouldCloseSession, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkfileWithLockResponse> continuation) {
            return ((C12292) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:40:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:42:0x00d9 A[Catch: Exception -> 0x0048, CancellationException -> 0x015f, TRY_ENTER, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x015f, Exception -> 0x0048, blocks: (B:18:0x0043, B:42:0x00d9), top: B:74:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0166 A[PHI: r3
  0x0166: PHI (r3v4 ??) = (r3v3 ??), (r3v25 ??), (r3v26 ??) binds: [B:47:0x015f, B:41:0x00d7, B:76:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:51:0x0187  */
        /* JADX WARN: Code duplicated, block: B:52:0x0188 A[Catch: Exception -> 0x003b, PHI: r0
  0x0188: PHI (r0v19 java.lang.Object) = (r0v8 java.lang.Object), (r0v29 java.lang.Object) binds: [B:50:0x0185, B:14:0x0037] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {Exception -> 0x003b, blocks: (B:13:0x0034, B:52:0x0188, B:49:0x0167), top: B:74:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x01b5 A[PHI: r10
  0x01b5: PHI (r10v4 com.cccis.cccone.domainobjects.WorkfileWithLockResponse) = 
  (r10v5 com.cccis.cccone.domainobjects.WorkfileWithLockResponse)
  (r10v8 com.cccis.cccone.domainobjects.WorkfileWithLockResponse)
 binds: [B:53:0x018a, B:39:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:65:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:67:0x01cd  */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x010f, code lost:
        
            if (r17.this$0.estimatingService.setVehicleInfo(r17.this$0.getVehicleViewModel().save(), r17) == r2) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x01e8, code lost:
        
            if (r0 == r2) goto L71;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:42:0x00d9, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v0, types: [int] */
        /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v25, types: [java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v26 */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v31 */
        /* JADX WARN: Type inference failed for: r3v32 */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.StringBuilder] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 495
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel.C12292.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateWorkfileWithLockAsync(WorkfileUpdateRequest workfileUpdateRequest, boolean z, boolean z2, Continuation<? super WorkfileWithLockResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C12292(z, workfileUpdateRequest, z2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public final Object saveToEaaS(IEstimatingService iEstimatingService, boolean z, boolean z2, String str, Continuation<? super WorkfileWithLockResponse> continuation) throws WorkfileSaveError {
        C12251 c12251;
        IPerfTrace iPerfTraceNewPerfTrace$default;
        String str2;
        IEstimatingService iEstimatingService2;
        boolean z3;
        WorkfileWithLockResponse workfileWithLockResponse;
        IEstimatingService iEstimatingService3 = iEstimatingService;
        boolean z4 = z;
        if (continuation instanceof C12251) {
            c12251 = (C12251) continuation;
            if ((c12251.label & Integer.MIN_VALUE) != 0) {
                c12251.label -= Integer.MIN_VALUE;
            } else {
                c12251 = new C12251(continuation);
            }
        } else {
            c12251 = new C12251(continuation);
        }
        Object obj = c12251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12251.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                iPerfTraceNewPerfTrace$default = IAnalyticsService.newPerfTrace$default(this.analyticsService, PerfTraceNames.WORKFILE_SAVE_EAAS, "Workfile", null, 4, null);
                iPerfTraceNewPerfTrace$default.start();
                try {
                    Tracer.traceDebugC("EaaS", "Saving workfile to EaaS, workfileId " + this.workfile.id, new Object[0]);
                    c12251.L$0 = iEstimatingService3;
                    str2 = str;
                    try {
                        c12251.L$1 = str2;
                        c12251.L$2 = iPerfTraceNewPerfTrace$default;
                        c12251.Z$0 = z4;
                        c12251.Z$1 = z2;
                        c12251.label = 1;
                        if (iEstimatingService3.saveSession(z4, c12251) != coroutine_suspended) {
                            iEstimatingService2 = iEstimatingService3;
                            z3 = z2;
                        }
                        return coroutine_suspended;
                    } catch (Exception e) {
                        e = e;
                        throw new WorkfileSaveError(WorkfileSaveStrategyType.EaaS, "An error occurred saving workfile.  workfileId: " + this.workfile.id + ", overrideLock: " + z4, new CCCException("An error occurred when attempting to save session from workfile save.  SessionId = " + str2 + ", CurrentSessionId = " + iEstimatingService3.getSessionManager().getSessionID(this.id) + ", Workfile.EaaSSessionId = " + str2 + ", isSessionOpen = " + iEstimatingService3.getIsSessionOpen(), e));
                    }
                } catch (Exception e2) {
                    e = e2;
                    str2 = str;
                }
            } else {
                if (i == 1) {
                    z3 = c12251.Z$1;
                    z4 = c12251.Z$0;
                    IPerfTrace iPerfTrace = (IPerfTrace) c12251.L$2;
                    String str3 = (String) c12251.L$1;
                    iEstimatingService2 = (IEstimatingService) c12251.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        iPerfTraceNewPerfTrace$default = iPerfTrace;
                        str2 = str3;
                    } catch (Exception e3) {
                        e = e3;
                        str2 = str3;
                        iEstimatingService3 = iEstimatingService2;
                        throw new WorkfileSaveError(WorkfileSaveStrategyType.EaaS, "An error occurred saving workfile.  workfileId: " + this.workfile.id + ", overrideLock: " + z4, new CCCException("An error occurred when attempting to save session from workfile save.  SessionId = " + str2 + ", CurrentSessionId = " + iEstimatingService3.getSessionManager().getSessionID(this.id) + ", Workfile.EaaSSessionId = " + str2 + ", isSessionOpen = " + iEstimatingService3.getIsSessionOpen(), e));
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z5 = c12251.Z$1;
                    boolean z6 = c12251.Z$0;
                    workfileWithLockResponse = (WorkfileWithLockResponse) c12251.L$3;
                    try {
                        ResultKt.throwOnFailure(obj);
                        return workfileWithLockResponse;
                    } catch (Exception e4) {
                        e = e4;
                    }
                }
                Tracer.traceError(e, "Failed to close session from workfile save", new Object[0]);
                return workfileWithLockResponse;
            }
            iPerfTraceNewPerfTrace$default.stop();
            WorkfileWithLockResponse workfileWithLockResponse2 = new WorkfileWithLockResponse();
            workfileWithLockResponse2.setWorkFile(this.workfile);
            this.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_SAVED, "eaas");
            iEstimatingService2.getSessionManager().setSessionStateIsDirty(this.id, false);
            if (z3 && iEstimatingService2.getIsSessionOpen()) {
                try {
                    Tracer.traceDebugC("EaaS", "Attempting to close session for workfileId " + this.workfile.id, new Object[0]);
                    c12251.L$0 = SpillingKt.nullOutSpilledVariable(iEstimatingService2);
                    c12251.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    c12251.L$2 = SpillingKt.nullOutSpilledVariable(iPerfTraceNewPerfTrace$default);
                    c12251.L$3 = workfileWithLockResponse2;
                    c12251.Z$0 = z4;
                    c12251.Z$1 = z3;
                    c12251.label = 2;
                    if (iEstimatingService2.closeSession(c12251) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception e5) {
                    e = e5;
                    workfileWithLockResponse = workfileWithLockResponse2;
                }
            }
            return workfileWithLockResponse2;
        } catch (Exception e6) {
            e = e6;
            iEstimatingService3 = iEstimatingService2;
            throw new WorkfileSaveError(WorkfileSaveStrategyType.EaaS, "An error occurred saving workfile.  workfileId: " + this.workfile.id + ", overrideLock: " + z4, new CCCException("An error occurred when attempting to save session from workfile save.  SessionId = " + str2 + ", CurrentSessionId = " + iEstimatingService3.getSessionManager().getSessionID(this.id) + ", Workfile.EaaSSessionId = " + str2 + ", isSessionOpen = " + iEstimatingService3.getIsSessionOpen(), e));
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$saveToRFCloud$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/WorkfileWithLockResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$saveToRFCloud$2", f = "WorkfileViewModel.kt", i = {0, 0}, l = {479}, m = "invokeSuspend", n = {"response", "perfTrace"}, nl = {WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkfileWithLockResponse>, Object> {
        final /* synthetic */ WorkfileUpdateRequest $request;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WorkfileUpdateRequest workfileUpdateRequest, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = workfileUpdateRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileViewModel.this.new AnonymousClass2(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkfileWithLockResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v8, types: [T, com.cccis.cccone.domainobjects.WorkfileWithLockResponse] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws WorkfileSaveError {
            Ref.ObjectRef objectRef;
            IPerfTrace iPerfTrace;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    objectRef = new Ref.ObjectRef();
                    IPerfTrace iPerfTraceNewPerfTrace$default = IAnalyticsService.newPerfTrace$default(WorkfileViewModel.this.getAnalyticsService(), PerfTraceNames.WORKFILE_SAVE_RFCLOUD, "Workfile", null, 4, null);
                    iPerfTraceNewPerfTrace$default.start();
                    this.L$0 = objectRef;
                    this.L$1 = iPerfTraceNewPerfTrace$default;
                    this.label = 1;
                    Object objUpdateWorkFileWithLockAsync = WorkfileViewModel.this.workfileRestApi.updateWorkFileWithLockAsync(this.$request, this);
                    if (objUpdateWorkFileWithLockAsync == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    iPerfTrace = iPerfTraceNewPerfTrace$default;
                    obj = objUpdateWorkFileWithLockAsync;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iPerfTrace = (IPerfTrace) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                ?? r10 = (WorkfileWithLockResponse) ((ApiResult) obj).response;
                if (r10 != 0) {
                    WorkfileViewModel workfileViewModel = WorkfileViewModel.this;
                    objectRef.element = r10;
                    if (r10.getWorkFile() != null) {
                        workfileViewModel.getAnalyticsService().mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_SAVED, "rf_cloud");
                    }
                }
                iPerfTrace.stop();
                return objectRef.element;
            } catch (Exception e) {
                throw new WorkfileSaveError(WorkfileSaveStrategyType.RFCloud, "An error occurred while saving workfile.  workfileId: " + this.$request.getWorkFile().id + ", overrideLock: " + this.$request.getOverrideLock(), e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveToRFCloud(WorkfileUpdateRequest workfileUpdateRequest, Continuation<? super WorkfileWithLockResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(workfileUpdateRequest, null), continuation);
    }

    public static /* synthetic */ Object saveWorkFileAsync$default(WorkfileViewModel workfileViewModel, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        if ((i & 8) != 0) {
            z4 = true;
        }
        if ((i & 16) != 0) {
            z5 = false;
        }
        if ((i & 32) != 0) {
            z6 = false;
        }
        return workfileViewModel.saveWorkFileAsync(z, z2, z3, z4, z5, z6, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:104:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:120:0x0332  */
    /* JADX WARN: Code duplicated, block: B:122:0x033c  */
    /* JADX WARN: Code duplicated, block: B:131:0x036a  */
    /* JADX WARN: Code duplicated, block: B:133:0x038c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Code duplicated, block: B:85:0x0235 A[Catch: all -> 0x0266, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x0266, blocks: (B:85:0x0235, B:54:0x01a4), top: B:142:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0254  */
    /* JADX WARN: Code duplicated, block: B:92:0x0268  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a2  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0212, code lost:
    
        if (com.cccis.cccone.app.ui.Overlay_AsyncKt.dismissAsync$default(r15, false, r6, 1, null) == r7) goto L141;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v13, types: [com.cccis.framework.ui.android.Overlay, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v31, types: [com.cccis.framework.ui.android.Overlay, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v54 */
    /* JADX WARN: Type inference failed for: r12v55 */
    /* JADX WARN: Type inference failed for: r12v56 */
    /* JADX WARN: Type inference failed for: r12v57 */
    /* JADX WARN: Type inference failed for: r12v58 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v50 */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [com.cccis.framework.ui.android.Overlay] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [com.cccis.framework.ui.android.Overlay, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v25, types: [com.cccis.framework.ui.android.Overlay, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [com.cccis.framework.ui.android.Overlay, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v24, types: [com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v41, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r20v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v30, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Type inference failed for: r8v52 */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v54 */
    /* JADX WARN: Type inference failed for: r8v55 */
    /* JADX WARN: Type inference failed for: r8v56 */
    /* JADX WARN: Type inference failed for: r8v57 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object saveWorkFileAsync(boolean r18, boolean r19, boolean r20, boolean r21, boolean r22, boolean r23, kotlin.coroutines.Continuation<? super com.cccis.cccone.p002domainobjects.WorkfileWithLockResponse> r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel.saveWorkFileAsync(boolean, boolean, boolean, boolean, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object displayError$default(WorkfileViewModel workfileViewModel, Exception exc, String str, Function3 function3, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function3 = null;
        }
        return workfileViewModel.displayError(exc, str, function3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object displayError(Exception exc, String str, Function3<? super Exception, ? super String, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super Unit> continuation) {
        if (function3 != null) {
            Object objInvoke = function3.invoke(exc, str, continuation);
            return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }
        Object objDisplayErrorAsync$default = ApplicationDialog_AsyncKt.displayErrorAsync$default(this.appDialog, exc, str, null, continuation, 4, null);
        return objDisplayErrorAsync$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDisplayErrorAsync$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:107:0x034a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x038e  */
    /* JADX WARN: Code duplicated, block: B:119:0x03c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:156:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:159:0x04d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:160:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x018b  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:59:0x0214 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Type inference failed for: r0v44, types: [T, com.cccis.cccone.domainobjects.WorkfileWithLockResponse] */
    public final Object onSaveWorkfileError(Exception exc, boolean z, boolean z2, boolean z3, Continuation<? super WorkfileWithLockResponse> continuation) throws Throwable {
        C12241 c12241;
        Exception exc2;
        Exception exc3;
        boolean z4;
        boolean z5;
        boolean z6;
        Object obj;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i;
        Object objOnEaaSError;
        boolean z13;
        boolean z14;
        Ref.ObjectRef objectRef;
        Throwable th;
        Exception exc4;
        boolean z15;
        HttpException httpException;
        boolean z16;
        boolean z17;
        Ref.ObjectRef objectRef2;
        Throwable th2;
        int i2;
        Exception exc5;
        boolean z18;
        HttpException httpException2;
        Object obj2;
        boolean z19;
        Exception exc6;
        Object obj3;
        boolean z20;
        boolean z21;
        int iIntValue;
        Object obj4;
        Object objSaveWorkFileAsync$default;
        Object objSaveWorkFileAsync$default2;
        Object objSaveWorkFileAsync$default3;
        boolean zBooleanValue;
        Object objSaveWorkFileAsync$default4;
        WorkfileViewModel workfileViewModel = this;
        if (continuation instanceof C12241) {
            c12241 = (C12241) continuation;
            if ((c12241.label & Integer.MIN_VALUE) != 0) {
                c12241.label -= Integer.MIN_VALUE;
            } else {
                c12241 = workfileViewModel.new C12241(continuation);
            }
        } else {
            c12241 = workfileViewModel.new C12241(continuation);
        }
        C12241 c12242 = c12241;
        Object objDisplayNegativePositivePickerDialogAsync = c12242.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12242.label) {
            case 0:
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                Exception exc7 = exc;
                if (ExceptionUtilExtensions.INSTANCE.isCancellationError(exc7)) {
                    Unit unit = Unit.INSTANCE;
                } else if (ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(exc7)) {
                    if (!z3) {
                        ApplicationDialog applicationDialog = workfileViewModel.appDialog;
                        int i3 = R.string.empty;
                        int i4 = R.string.workfile_save_offline_error_message;
                        int i5 = R.string.no_all_caps;
                        int i6 = R.string.yes_all_caps;
                        c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc);
                        c12242.Z$0 = z;
                        c12242.Z$1 = z2;
                        c12242.Z$2 = z3;
                        c12242.label = 1;
                        objDisplayNegativePositivePickerDialogAsync = ApplicationDialog_AsyncKt.displayNegativePositivePickerDialogAsync(applicationDialog, i3, i4, i5, i6, c12242);
                        if (objDisplayNegativePositivePickerDialogAsync == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Number) objDisplayNegativePositivePickerDialogAsync).intValue() == -2) {
                            workfileViewModel.shouldCancelClosing = true;
                        }
                    } else {
                        c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc);
                        c12242.Z$0 = z;
                        c12242.Z$1 = z2;
                        c12242.Z$2 = z3;
                        c12242.label = 2;
                        if (displayError$default(workfileViewModel, exc, IEstimatingServiceKt.UNABLE_TO_SAVE_WORKFILE_MESSAGE, null, c12242, 4, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                } else if (ExceptionUtilExtensions.INSTANCE.isNetworkError(exc7)) {
                    if (!z3) {
                        ApplicationDialog applicationDialog2 = workfileViewModel.appDialog;
                        int i7 = R.string.empty;
                        int i8 = R.string.workfile_save_network_error_message;
                        int i9 = R.string.close_all_caps;
                        int i10 = R.string.retry_all_caps;
                        c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc);
                        c12242.Z$0 = z;
                        c12242.Z$1 = z2;
                        c12242.Z$2 = z3;
                        c12242.label = 3;
                        Object objDisplayNegativePositivePickerDialogAsync2 = ApplicationDialog_AsyncKt.displayNegativePositivePickerDialogAsync(applicationDialog2, i7, i8, i9, i10, c12242);
                        if (objDisplayNegativePositivePickerDialogAsync2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = coroutine_suspended;
                        z19 = z;
                        exc6 = exc;
                        obj3 = objDisplayNegativePositivePickerDialogAsync2;
                        z20 = z2;
                        z21 = z3;
                        iIntValue = ((Number) obj3).intValue();
                        if (iIntValue == -1) {
                            c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc6);
                            c12242.Z$0 = z19;
                            c12242.Z$1 = z20;
                            c12242.Z$2 = z21;
                            c12242.I$0 = iIntValue;
                            c12242.label = 4;
                            obj4 = obj2;
                            objSaveWorkFileAsync$default = saveWorkFileAsync$default(workfileViewModel, z19, true, false, false, false, false, c12242, 60, null);
                            if (objSaveWorkFileAsync$default == obj4) {
                                return obj4;
                            }
                            return objSaveWorkFileAsync$default;
                        }
                    } else {
                        c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc);
                        c12242.Z$0 = z;
                        c12242.Z$1 = z2;
                        c12242.Z$2 = z3;
                        c12242.label = 5;
                        if (displayError$default(this, exc, IEstimatingServiceKt.UNABLE_TO_SAVE_WORKFILE_MESSAGE, null, c12242, 4, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    Unit unit3 = Unit.INSTANCE;
                } else {
                    exc2 = exc;
                    if (exc2 instanceof WorkfileSaveError) {
                        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                        Throwable cause = exc2.getCause();
                        if (cause != null) {
                            HttpException httpException3 = cause instanceof HttpException ? (HttpException) cause : null;
                            i = 0;
                            if (httpException3 != null) {
                                if (httpException3.code() == 409) {
                                    Response<?> response = httpException3.response();
                                    ResponseBody responseBodyErrorBody = response != null ? response.errorBody() : null;
                                    ?? response2 = ((HttpWorkfileWithLockResponse) new Gson().fromJson(responseBodyErrorBody != null ? responseBodyErrorBody.charStream() : null, HttpWorkfileWithLockResponse.class)).getResponse();
                                    if (response2 != 0) {
                                        objectRef3.element = response2;
                                        Unit unit4 = Unit.INSTANCE;
                                    }
                                    return objectRef3.element;
                                }
                                c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc2);
                                c12242.L$1 = SpillingKt.nullOutSpilledVariable(objectRef3);
                                c12242.L$2 = SpillingKt.nullOutSpilledVariable(cause);
                                c12242.L$3 = SpillingKt.nullOutSpilledVariable(httpException3);
                                c12242.Z$0 = z;
                                c12242.Z$1 = z2;
                                c12242.Z$2 = z3;
                                c12242.I$0 = 0;
                                c12242.label = 6;
                                if (displayError$default(this, exc2, IEstimatingServiceKt.UNABLE_TO_SAVE_WORKFILE_MESSAGE, null, c12242, 4, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else if (ExceptionUtilKt.isCCCBusinessLogicException(cause)) {
                                String message = exc2.getMessage();
                                String str = message == null ? IEstimatingServiceKt.UNABLE_TO_SAVE_WORKFILE_MESSAGE : message;
                                c12242.L$0 = exc2;
                                c12242.L$1 = SpillingKt.nullOutSpilledVariable(objectRef3);
                                c12242.L$2 = SpillingKt.nullOutSpilledVariable(cause);
                                c12242.L$3 = SpillingKt.nullOutSpilledVariable(httpException3);
                                c12242.Z$0 = z;
                                c12242.Z$1 = z2;
                                c12242.Z$2 = z3;
                                c12242.I$0 = 0;
                                c12242.label = 7;
                                if (displayError$default(this, exc2, str, null, c12242, 4, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                z16 = z2;
                                z17 = z3;
                                objectRef2 = objectRef3;
                                th2 = cause;
                                i2 = 0;
                                exc5 = exc2;
                                z18 = z;
                                httpException2 = httpException3;
                                if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc5) && z16) {
                                    c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc5);
                                    c12242.L$1 = SpillingKt.nullOutSpilledVariable(objectRef2);
                                    c12242.L$2 = SpillingKt.nullOutSpilledVariable(th2);
                                    c12242.L$3 = SpillingKt.nullOutSpilledVariable(httpException2);
                                    c12242.Z$0 = z18;
                                    c12242.Z$1 = z16;
                                    c12242.Z$2 = z17;
                                    c12242.I$0 = i2;
                                    c12242.label = 8;
                                    objSaveWorkFileAsync$default2 = saveWorkFileAsync$default(this, z18, false, false, false, false, false, c12242, 60, null);
                                    if (objSaveWorkFileAsync$default2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return objSaveWorkFileAsync$default2;
                                }
                            } else {
                                workfileViewModel = this;
                                if (WorkfileViewModelKt.isEaaSError(cause)) {
                                    c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc2);
                                    c12242.L$1 = SpillingKt.nullOutSpilledVariable(objectRef3);
                                    c12242.L$2 = SpillingKt.nullOutSpilledVariable(cause);
                                    c12242.L$3 = SpillingKt.nullOutSpilledVariable(httpException3);
                                    c12242.Z$0 = z;
                                    c12242.Z$1 = z2;
                                    c12242.Z$2 = z3;
                                    c12242.I$0 = 0;
                                    c12242.label = 9;
                                    objOnEaaSError = workfileViewModel.onEaaSError(exc2, z2, c12242);
                                    if (objOnEaaSError == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    z13 = z2;
                                    z14 = z3;
                                    objectRef = objectRef3;
                                    th = cause;
                                    exc4 = exc2;
                                    z15 = z;
                                    httpException = httpException3;
                                    if (((Boolean) objOnEaaSError).booleanValue()) {
                                        c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc4);
                                        c12242.L$1 = SpillingKt.nullOutSpilledVariable(objectRef);
                                        c12242.L$2 = SpillingKt.nullOutSpilledVariable(th);
                                        c12242.L$3 = SpillingKt.nullOutSpilledVariable(httpException);
                                        c12242.Z$0 = z15;
                                        c12242.Z$1 = z13;
                                        c12242.Z$2 = z14;
                                        c12242.I$0 = i;
                                        c12242.label = 10;
                                        objSaveWorkFileAsync$default3 = saveWorkFileAsync$default(workfileViewModel, z15, false, false, false, false, false, c12242, 60, null);
                                        if (objSaveWorkFileAsync$default3 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        return objSaveWorkFileAsync$default3;
                                    }
                                } else {
                                    c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc2);
                                    c12242.L$1 = SpillingKt.nullOutSpilledVariable(objectRef3);
                                    c12242.L$2 = SpillingKt.nullOutSpilledVariable(cause);
                                    c12242.L$3 = SpillingKt.nullOutSpilledVariable(httpException3);
                                    c12242.Z$0 = z;
                                    c12242.Z$1 = z2;
                                    c12242.Z$2 = z3;
                                    c12242.I$0 = 0;
                                    c12242.label = 11;
                                    if (displayError$default(this, exc2, IEstimatingServiceKt.UNABLE_TO_SAVE_WORKFILE_MESSAGE, null, c12242, 4, null) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            }
                            Unit unit5 = Unit.INSTANCE;
                        }
                    } else if (exc2 instanceof VehicleOptionError) {
                        c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc2);
                        c12242.Z$0 = z;
                        c12242.Z$1 = z2;
                        c12242.Z$2 = z3;
                        c12242.label = 12;
                        if (displayError$default(this, exc2, IEstimatingServiceKt.UNABLE_TO_SAVE_OPTIONS_MESSAGE, null, c12242, 4, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Unit unit6 = Unit.INSTANCE;
                    } else if (exc2 instanceof CCCBusinessLogicException) {
                        String message2 = exc2.getMessage();
                        String str2 = message2 == null ? IEstimatingServiceKt.UNABLE_TO_SAVE_WORKFILE_MESSAGE : message2;
                        c12242.L$0 = exc2;
                        c12242.Z$0 = z;
                        c12242.Z$1 = z2;
                        c12242.Z$2 = z3;
                        c12242.label = 13;
                        if (displayError$default(this, exc2, str2, null, c12242, 4, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z10 = z;
                        z11 = z2;
                        z12 = z3;
                        if (!ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc2) && z11) {
                            c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc2);
                            c12242.Z$0 = z10;
                            c12242.Z$1 = z11;
                            c12242.Z$2 = z12;
                            c12242.label = 14;
                            Object objSaveWorkFileAsync$default5 = saveWorkFileAsync$default(this, z10, false, false, false, false, false, c12242, 60, null);
                            return objSaveWorkFileAsync$default5 == coroutine_suspended ? coroutine_suspended : objSaveWorkFileAsync$default5;
                        }
                        Unit unit7 = Unit.INSTANCE;
                    } else {
                        workfileViewModel = this;
                        if (WorkfileViewModelKt.isEaaSError(exc7)) {
                            c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc2);
                            c12242.Z$0 = z;
                            c12242.Z$1 = z2;
                            c12242.Z$2 = z3;
                            c12242.label = 15;
                            Object objOnEaaSError2 = workfileViewModel.onEaaSError(exc2, z2, c12242);
                            if (objOnEaaSError2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = objOnEaaSError2;
                            z7 = z;
                            z8 = z2;
                            z9 = z3;
                            zBooleanValue = ((Boolean) obj).booleanValue();
                            if (!zBooleanValue) {
                                c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc2);
                                c12242.Z$0 = z7;
                                c12242.Z$1 = z8;
                                c12242.Z$2 = z9;
                                c12242.Z$3 = zBooleanValue;
                                c12242.label = 16;
                                objSaveWorkFileAsync$default4 = saveWorkFileAsync$default(workfileViewModel, z7, false, false, false, false, false, c12242, 60, null);
                                if (objSaveWorkFileAsync$default4 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objSaveWorkFileAsync$default4;
                            }
                            Unit unit8 = Unit.INSTANCE;
                        } else {
                            c12242.L$0 = exc2;
                            c12242.Z$0 = z;
                            c12242.Z$1 = z2;
                            c12242.Z$2 = z3;
                            c12242.label = 17;
                            if (displayError$default(this, exc2, IEstimatingServiceKt.UNABLE_TO_SAVE_WORKFILE_MESSAGE, null, c12242, 4, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            exc3 = exc;
                            z4 = z;
                            z5 = z2;
                            z6 = z3;
                            if (!ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc3) && z5) {
                                c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc3);
                                c12242.Z$0 = z4;
                                c12242.Z$1 = z5;
                                c12242.Z$2 = z6;
                                c12242.label = 18;
                                Object objSaveWorkFileAsync$default6 = saveWorkFileAsync$default(this, z4, false, false, false, false, false, c12242, 60, null);
                                return objSaveWorkFileAsync$default6 == coroutine_suspended ? coroutine_suspended : objSaveWorkFileAsync$default6;
                            }
                            Unit unit9 = Unit.INSTANCE;
                        }
                    }
                }
                return null;
            case 1:
                boolean z22 = c12242.Z$2;
                boolean z23 = c12242.Z$1;
                boolean z24 = c12242.Z$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                if (((Number) objDisplayNegativePositivePickerDialogAsync).intValue() == -2) {
                    workfileViewModel.shouldCancelClosing = true;
                }
                Unit unit10 = Unit.INSTANCE;
                return null;
            case 2:
                boolean z25 = c12242.Z$2;
                boolean z26 = c12242.Z$1;
                boolean z27 = c12242.Z$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                Unit unit11 = Unit.INSTANCE;
                return null;
            case 3:
                z21 = c12242.Z$2;
                z20 = c12242.Z$1;
                boolean z28 = c12242.Z$0;
                exc6 = (Exception) c12242.L$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                obj3 = objDisplayNegativePositivePickerDialogAsync;
                z19 = z28;
                obj2 = coroutine_suspended;
                iIntValue = ((Number) obj3).intValue();
                if (iIntValue == -1) {
                    c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc6);
                    c12242.Z$0 = z19;
                    c12242.Z$1 = z20;
                    c12242.Z$2 = z21;
                    c12242.I$0 = iIntValue;
                    c12242.label = 4;
                    obj4 = obj2;
                    objSaveWorkFileAsync$default = saveWorkFileAsync$default(workfileViewModel, z19, true, false, false, false, false, c12242, 60, null);
                    if (objSaveWorkFileAsync$default == obj4) {
                        return obj4;
                    }
                    return objSaveWorkFileAsync$default;
                }
                Unit unit12 = Unit.INSTANCE;
                return null;
            case 4:
                int i11 = c12242.I$0;
                boolean z29 = c12242.Z$2;
                boolean z30 = c12242.Z$1;
                boolean z31 = c12242.Z$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                return objDisplayNegativePositivePickerDialogAsync;
            case 5:
                boolean z32 = c12242.Z$2;
                boolean z33 = c12242.Z$1;
                boolean z34 = c12242.Z$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                Unit unit13 = Unit.INSTANCE;
                return null;
            case 6:
            case 11:
                int i12 = c12242.I$0;
                boolean z35 = c12242.Z$2;
                boolean z36 = c12242.Z$1;
                boolean z37 = c12242.Z$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                Unit unit14 = Unit.INSTANCE;
                return null;
            case 7:
                i2 = c12242.I$0;
                z17 = c12242.Z$2;
                z16 = c12242.Z$1;
                boolean z38 = c12242.Z$0;
                httpException2 = (HttpException) c12242.L$3;
                th2 = (Throwable) c12242.L$2;
                objectRef2 = (Ref.ObjectRef) c12242.L$1;
                exc5 = (Exception) c12242.L$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                z18 = z38;
                if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc5)) {
                    c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc5);
                    c12242.L$1 = SpillingKt.nullOutSpilledVariable(objectRef2);
                    c12242.L$2 = SpillingKt.nullOutSpilledVariable(th2);
                    c12242.L$3 = SpillingKt.nullOutSpilledVariable(httpException2);
                    c12242.Z$0 = z18;
                    c12242.Z$1 = z16;
                    c12242.Z$2 = z17;
                    c12242.I$0 = i2;
                    c12242.label = 8;
                    objSaveWorkFileAsync$default2 = saveWorkFileAsync$default(this, z18, false, false, false, false, false, c12242, 60, null);
                    if (objSaveWorkFileAsync$default2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objSaveWorkFileAsync$default2;
                }
                Unit unit15 = Unit.INSTANCE;
                return null;
            case 8:
            case 10:
                int i13 = c12242.I$0;
                boolean z39 = c12242.Z$2;
                boolean z40 = c12242.Z$1;
                boolean z41 = c12242.Z$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                return objDisplayNegativePositivePickerDialogAsync;
            case 9:
                int i14 = c12242.I$0;
                z14 = c12242.Z$2;
                z13 = c12242.Z$1;
                boolean z42 = c12242.Z$0;
                httpException = (HttpException) c12242.L$3;
                th = (Throwable) c12242.L$2;
                objectRef = (Ref.ObjectRef) c12242.L$1;
                exc4 = (Exception) c12242.L$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                i = i14;
                objOnEaaSError = objDisplayNegativePositivePickerDialogAsync;
                z15 = z42;
                if (((Boolean) objOnEaaSError).booleanValue()) {
                    c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc4);
                    c12242.L$1 = SpillingKt.nullOutSpilledVariable(objectRef);
                    c12242.L$2 = SpillingKt.nullOutSpilledVariable(th);
                    c12242.L$3 = SpillingKt.nullOutSpilledVariable(httpException);
                    c12242.Z$0 = z15;
                    c12242.Z$1 = z13;
                    c12242.Z$2 = z14;
                    c12242.I$0 = i;
                    c12242.label = 10;
                    objSaveWorkFileAsync$default3 = saveWorkFileAsync$default(workfileViewModel, z15, false, false, false, false, false, c12242, 60, null);
                    if (objSaveWorkFileAsync$default3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objSaveWorkFileAsync$default3;
                }
                Unit unit16 = Unit.INSTANCE;
                return null;
            case 12:
                boolean z43 = c12242.Z$2;
                boolean z44 = c12242.Z$1;
                boolean z45 = c12242.Z$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                Unit unit17 = Unit.INSTANCE;
                return null;
            case 13:
                z12 = c12242.Z$2;
                z11 = c12242.Z$1;
                z10 = c12242.Z$0;
                Exception exc8 = (Exception) c12242.L$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                exc2 = exc8;
                if (!ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc2)) {
                }
                Unit unit18 = Unit.INSTANCE;
                return null;
            case 14:
            case 18:
                boolean z210 = c12242.Z$2;
                boolean z310 = c12242.Z$1;
                boolean z311 = c12242.Z$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                return objDisplayNegativePositivePickerDialogAsync;
            case 15:
                z9 = c12242.Z$2;
                z8 = c12242.Z$1;
                z7 = c12242.Z$0;
                Exception exc9 = (Exception) c12242.L$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                obj = objDisplayNegativePositivePickerDialogAsync;
                exc2 = exc9;
                zBooleanValue = ((Boolean) obj).booleanValue();
                if (!zBooleanValue) {
                    Unit unit19 = Unit.INSTANCE;
                    return null;
                }
                c12242.L$0 = SpillingKt.nullOutSpilledVariable(exc2);
                c12242.Z$0 = z7;
                c12242.Z$1 = z8;
                c12242.Z$2 = z9;
                c12242.Z$3 = zBooleanValue;
                c12242.label = 16;
                objSaveWorkFileAsync$default4 = saveWorkFileAsync$default(workfileViewModel, z7, false, false, false, false, false, c12242, 60, null);
                if (objSaveWorkFileAsync$default4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objSaveWorkFileAsync$default4;
            case 16:
                boolean z46 = c12242.Z$3;
                boolean z211 = c12242.Z$2;
                boolean z312 = c12242.Z$1;
                boolean z313 = c12242.Z$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                return objDisplayNegativePositivePickerDialogAsync;
            case 17:
                z6 = c12242.Z$2;
                z5 = c12242.Z$1;
                boolean z47 = c12242.Z$0;
                exc3 = (Exception) c12242.L$0;
                ResultKt.throwOnFailure(objDisplayNegativePositivePickerDialogAsync);
                z4 = z47;
                if (!ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc3)) {
                }
                Unit unit20 = Unit.INSTANCE;
                return null;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static /* synthetic */ Object onSaveWorkfileError$default(WorkfileViewModel workfileViewModel, Exception exc, boolean z, boolean z2, boolean z3, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        return workfileViewModel.onSaveWorkfileError(exc, z, z2, z3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008c, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayViewControllerAsync(r13, r10, r5) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0100, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync(r4, r1, r6, r10, r5) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x011e, code lost:
    
        if (displayError$default(r10, r11, com.cccis.cccone.services.estimating.IEstimatingServiceKt.UNABLE_TO_SAVE_WORKFILE_MESSAGE, null, r5, 4, null) == r0) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onEaaSError(java.lang.Exception r11, boolean r12, kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel.onEaaSError(java.lang.Exception, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void validateWorkfileForUpdate(WorkFile workfile) throws CCCBusinessLogicException {
        if (workfile.stage == null) {
            throw new CCCBusinessLogicException("Failed to update workfile.  Trying to update a Workfile which contains an invalid Customer Visit stage. (id=" + workfile.id + ", stageId=" + workfile.customerVisitID + ")", null, 0, 6, null);
        }
        String str = workfile.vehicleInfo.licensePlateStateCode;
        if (str != null && str.length() == 0) {
            workfile.vehicleInfo.licensePlateStateCode = null;
        }
        if (workfile.vehicleInfo.licensePlateStateCode != null) {
            String str2 = workfile.vehicleInfo.licensePlateStateCode;
            if (str2 == null || str2.length() != 2) {
                throw new CCCBusinessLogicException("Failed to update workfile.  Invalid vehicle license plate state", null, 0, 6, null);
            }
        }
    }

    @Subscribe
    public final void onWorkfileSavedEvent(WorkfileSaved event) {
        Intrinsics.checkNotNullParameter(event, "event");
        resetDirtyState();
    }

    @Override // com.cccis.framework.core.common.objectmodel.IPersistable
    public boolean isDirty() {
        return getVehicleViewModel().isDirty() || getPhotoSharingStateIsDirty() || this.vehicleOptionViewModel.isDirty() || isBuildSheetDirty();
    }

    @Override // com.cccis.framework.core.common.objectmodel.IPersistable
    public void resetDirtyState() {
        getVehicleViewModel().resetDirtyState();
    }

    private final boolean isBuildSheetDirty() {
        return !Intrinsics.areEqual(this.workfile.buildSheetApplied, this.workfile.originalBuildSheetApplied);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[RETURN] */
    public final boolean getPhotoSharingStateIsDirty() {
        List<WorkFileAttachment> attachments = getLatestWorkfile().attachments;
        Intrinsics.checkNotNullExpressionValue(attachments, "attachments");
        for (Object obj : attachments) {
            if (((WorkFileAttachment) obj).isDirty()) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final void onWorkfileTabAnimationCompleted() {
        this.userSettingsService.setSetting(SettingKeys.User.WorkfileTabBarAnimationCount, Integer.valueOf(getWorkfileTabAnimationCount() + 1));
    }

    private final int getWorkfileTabAnimationCount() {
        Object setting = this.userSettingsService.getSetting(SettingKeys.User.WorkfileTabBarAnimationCount, 0);
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        return ((Number) setting).intValue();
    }

    public final boolean getShouldDisplayNavigationAnimation() {
        return getWorkfileTabAnimationCount() < 5;
    }

    public final boolean isAlternateLanguageEnabled() {
        Object setting = this.userSettingsService.getSetting(SettingKeys.User.IsChecklistSpanishEnabled, false);
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        return ((Boolean) setting).booleanValue();
    }

    @Subscribe
    public final void onWorkfileTasksUpdated(final TaskChange event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<WorkerTask> workerTasks = this.workfile.workerTasks;
        Intrinsics.checkNotNullExpressionValue(workerTasks, "workerTasks");
        CollectionExtensionsKt.replaceIf(workerTasks, event.getTask(), new Function1() { // from class: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Intrinsics.areEqual(((WorkerTask) obj).getId(), event.getTask().getId()));
            }
        });
        this.eventBus.post(new TaskChangeSaved(event.getTask()));
    }

    @Subscribe
    public final void onNewTaskCreated(NewTaskCreated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.workfile.workerTasks.add(event.getTask());
        this.eventBus.post(new NewTaskSaved(event.getTask()));
    }

    @Subscribe
    public final void onNewNoteCreated(NewNoteCreated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.workfile.notes.add(event.getNote());
        this.eventBus.post(new NewNoteSaved(event.getNote()));
    }

    @Override // com.cccis.framework.core.android.objectModel.BaseModel
    protected void onDispose() {
        this.eaaSSessionAlertViewController.dispose();
        this.eventBus.unregister(this);
        super.onDispose();
    }

    public final void onJumpStartReady() {
        this.workfile.vehicleInfo.setOptionsCodes(CollectionsKt.toList(this.vehicleOptionViewModel.getCurrentSelectedCodes()));
    }

    public final void onEstimateCreated() {
        this.workfile.linesExist = true;
    }

    public final boolean shouldShowPTLButton() {
        TotalLossPredictionResult totalLossPredictionResult = this.workfile.totalLossPredictionResult;
        String totalLossPredictionCode = totalLossPredictionResult != null ? totalLossPredictionResult.getTotalLossPredictionCode() : null;
        boolean z = totalLossPredictionCode == null || totalLossPredictionCode.length() == 0;
        com.cccis.cccone.xrfmobile.core.tracing.Tracer tracerX = TracerKt.getTracerX();
        Long l = this.workfile.id;
        boolean zIsTotalLossAvailable = isTotalLossAvailable();
        StringBuilder sb = new StringBuilder("Workfile# ");
        sb.append(l);
        sb.append(" has TotalLossPredictionCode = ");
        sb.append(!z);
        sb.append(", isTotalLossAvailable = ");
        sb.append(zIsTotalLossAvailable);
        tracerX.traceInfo(sb.toString());
        return !z && isTotalLossAvailable();
    }
}
