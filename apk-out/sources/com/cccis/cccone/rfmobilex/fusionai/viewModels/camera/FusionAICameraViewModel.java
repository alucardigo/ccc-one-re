package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.FrameMetricsAggregator;
import androidx.lifecycle.ViewModelKt;
import androidx.webkit.Profile;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.fusionai.FusionAICameraModuleKt;
import com.cccis.cccone.rfmobilex.fusionai.analytics.FusionPhotoCaptureAnalytics;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.CharacterConfidence;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DataDetectorResult;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectedBoundingBox;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectionContext;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectionEligibility;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectorKind;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDataDetectorOrchestrator;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDetectedBoundingBox;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDetectedOverlayData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.OverlayText;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.PlatformDataDetectionEngineRegistry;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.RealTimeDetectionState;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.fuel.FuelData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateExpirationFormat;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.odometer.OdometerData;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PredictionRelevancy;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PredictionTask;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.VehiclePanel;
import com.cccis.cccone.rfmobilex.fusionai.models.AIModelRegistry;
import com.cccis.cccone.rfmobilex.fusionai.models.AutoLabelModel;
import com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader;
import com.cccis.cccone.rfmobilex.fusionai.models.IAIModel;
import com.cccis.cccone.rfmobilex.fusionai.models.PaddleOCRModel;
import com.cccis.cccone.rfmobilex.fusionai.models.YoloxNanoModel;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.HysteresisVoteStabilizer;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.IGraphDistanceProviding;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.PredictionState;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.ExteriorPanelStabilizerPipeline;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.InteriorPanelStabilizerPipeline;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.LocationStabilizerPipeline;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.StabilizerPipelineResult;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.pipelines.VehicleInfoStabilizerPipeline;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.util.PhotoClassificationUtil;
import com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.Tracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.date.DateJvmKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.context.DefaultContextExtKt;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: FusionAICameraViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tJ \u0010s\u001a\u00020t2\u0016\u0010u\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010r\u0012\u0006\u0012\u0004\u0018\u00010r0vH\u0002J\b\u0010w\u001a\u00020tH\u0002J\u0016\u0010x\u001a\u00020t2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020{0zH\u0002J\u001c\u0010|\u001a\u0004\u0018\u00010r*\u00020r2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020{0zH\u0002J\u0010\u0010}\u001a\u00020t2\u0006\u0010~\u001a\u00020'H\u0002J\u001c\u0010\u007f\u001a\u00020t2\u0012\u0010u\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0vH\u0002J\u0010\u0010\u0080\u0001\u001a\u00020tH\u0094@¢\u0006\u0003\u0010\u0081\u0001J\t\u0010\u0082\u0001\u001a\u00020tH\u0002J\u001b\u0010\u0083\u0001\u001a\u00020t2\t\b\u0002\u0010\u0084\u0001\u001a\u00020LH\u0086@¢\u0006\u0003\u0010\u0085\u0001J\u0007\u0010\u0086\u0001\u001a\u00020LJ\u0007\u0010\u0087\u0001\u001a\u00020tJ\u000f\u0010\u0088\u0001\u001a\u00020tH\u0000¢\u0006\u0003\b\u0089\u0001J\t\u0010\u008a\u0001\u001a\u00020LH\u0002J\u0013\u0010\u008b\u0001\u001a\u00020tH\u0080@¢\u0006\u0006\b\u008c\u0001\u0010\u0081\u0001J\u0007\u0010\u008d\u0001\u001a\u00020tJ\t\u0010\u008e\u0001\u001a\u00020tH\u0002J\t\u0010\u008f\u0001\u001a\u00020tH\u0002J\u0011\u0010\u0090\u0001\u001a\u00020t2\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001J\u0012\u0010\u0093\u0001\u001a\u00020t2\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010{J\u0012\u0010\u0095\u0001\u001a\u00020t2\u0007\u0010\u0096\u0001\u001a\u00020/H\u0002J\u0010\u0010\u0097\u0001\u001a\u00020t2\u0007\u0010\u0098\u0001\u001a\u00020LJ\u001b\u0010\u0099\u0001\u001a\u00020t2\b\u0010\u009a\u0001\u001a\u00030\u009b\u00012\b\u0010\u009c\u0001\u001a\u00030\u009d\u0001J<\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009f\u00012\u0007\u0010\u0094\u0001\u001a\u00020{2\b\u0010\u009c\u0001\u001a\u00030\u009d\u00012\t\u0010 \u0001\u001a\u0004\u0018\u00010S2\t\b\u0002\u0010¡\u0001\u001a\u00020LH\u0086@¢\u0006\u0003\u0010¢\u0001JC\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009f\u00012\u0007\u0010\u0094\u0001\u001a\u00020{2\b\u0010\u009c\u0001\u001a\u00030\u009d\u00012\t\u0010 \u0001\u001a\u0004\u0018\u00010S2\u0007\u0010¡\u0001\u001a\u00020L2\u0007\u0010£\u0001\u001a\u00020]H\u0082@¢\u0006\u0003\u0010¤\u0001J?\u0010¥\u0001\u001a\u00020t2\r\u0010y\u001a\t\u0012\u0004\u0012\u00020{0¦\u00012\b\u0010\u009c\u0001\u001a\u00030\u009d\u00012\t\u0010 \u0001\u001a\u0004\u0018\u00010S2\t\b\u0002\u0010¡\u0001\u001a\u00020LH\u0086@¢\u0006\u0003\u0010§\u0001J\u0014\u0010¨\u0001\u001a\u00020t2\t\u0010©\u0001\u001a\u0004\u0018\u00010\u001fH\u0002J\n\u0010ª\u0001\u001a\u0005\u0018\u00010\u009f\u0001J\u001e\u0010«\u0001\u001a\u0005\u0018\u00010\u009f\u00012\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010{2\u0007\u0010¬\u0001\u001a\u00020[J/\u0010\u00ad\u0001\u001a\u0005\u0018\u00010\u009f\u00012\b\u0010®\u0001\u001a\u00030¯\u00012\u0007\u0010¡\u0001\u001a\u00020L2\u0007\u0010£\u0001\u001a\u00020]H\u0082@¢\u0006\u0003\u0010°\u0001J/\u0010±\u0001\u001a\u0005\u0018\u00010\u009f\u00012\b\u0010®\u0001\u001a\u00030¯\u00012\u0007\u0010¡\u0001\u001a\u00020L2\u0007\u0010£\u0001\u001a\u00020]H\u0082@¢\u0006\u0003\u0010°\u0001J\t\u0010²\u0001\u001a\u00020tH\u0002J\u0007\u0010³\u0001\u001a\u00020tJ\u0007\u0010´\u0001\u001a\u00020tJ\u0007\u0010µ\u0001\u001a\u00020tJ\t\u0010¶\u0001\u001a\u00020tH\u0002J\u0013\u0010·\u0001\u001a\u00020t2\b\u0010¸\u0001\u001a\u00030\u009b\u0001H\u0002J\t\u0010¹\u0001\u001a\u00020tH\u0002J,\u0010º\u0001\u001a\u0004\u0018\u00010Y2\b\u0010¸\u0001\u001a\u00030\u009b\u00012\n\u0010»\u0001\u001a\u0005\u0018\u00010¼\u00012\t\u0010½\u0001\u001a\u0004\u0018\u00010YH\u0002J\u001f\u0010¾\u0001\u001a\u00020t2\b\u0010¸\u0001\u001a\u00030\u009b\u00012\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010¿\u0001H\u0002J\u001f\u0010À\u0001\u001a\u00020t2\b\u0010¸\u0001\u001a\u00030\u009b\u00012\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010¿\u0001H\u0002J\u0014\u0010Á\u0001\u001a\u00030Â\u00012\b\u0010¸\u0001\u001a\u00030\u009b\u0001H\u0002J\u0014\u0010Ã\u0001\u001a\u00030Â\u00012\b\u0010¸\u0001\u001a\u00030\u009b\u0001H\u0002J\u0014\u0010Ä\u0001\u001a\u00030Â\u00012\b\u0010¸\u0001\u001a\u00030\u009b\u0001H\u0002J\u0014\u0010Å\u0001\u001a\u00030Â\u00012\b\u0010¸\u0001\u001a\u00030\u009b\u0001H\u0002J\u001f\u0010Æ\u0001\u001a\u00020t2\b\u0010Ç\u0001\u001a\u00030Â\u00012\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010¿\u0001H\u0002J\u0014\u0010È\u0001\u001a\u00030É\u00012\b\u0010Ç\u0001\u001a\u00030Ê\u0001H\u0002J%\u0010Ë\u0001\u001a\u00020t2\u0006\u0010 \u001a\u00020\u001f2\b\u0010Ç\u0001\u001a\u00030Ê\u00012\b\u0010Ì\u0001\u001a\u00030É\u0001H\u0002J\u0011\u0010Í\u0001\u001a\u00020L2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0011\u0010Î\u0001\u001a\u00020L2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0011\u0010Ï\u0001\u001a\u00020L2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0013\u0010Ð\u0001\u001a\u00020L2\b\u0010Ñ\u0001\u001a\u00030Ò\u0001H\u0002J\u0015\u0010Ó\u0001\u001a\u00020t2\n\u0010Ì\u0001\u001a\u0005\u0018\u00010É\u0001H\u0002J;\u0010Ô\u0001\u001a\u00020#2\b\u0010¸\u0001\u001a\u00030\u009b\u00012\b\u0010Õ\u0001\u001a\u00030Â\u00012\b\u0010Ö\u0001\u001a\u00030Â\u00012\b\u0010×\u0001\u001a\u00030Â\u00012\b\u0010Ø\u0001\u001a\u00030Â\u0001H\u0002J2\u0010Ù\u0001\u001a\u00030Â\u00012\b\u0010Õ\u0001\u001a\u00030Â\u00012\b\u0010Ö\u0001\u001a\u00030Â\u00012\b\u0010×\u0001\u001a\u00030Â\u00012\b\u0010Ø\u0001\u001a\u00030Â\u0001H\u0002J\u0010\u0010Ú\u0001\u001a\u00020t2\u0007\u0010Û\u0001\u001a\u00020/J\u0007\u0010Ü\u0001\u001a\u00020tJ\u0007\u0010Ý\u0001\u001a\u00020tJ\u0010\u0010Þ\u0001\u001a\u00020t2\u0007\u0010ß\u0001\u001a\u00020LJ\u0010\u0010à\u0001\u001a\u00020t2\u0007\u0010á\u0001\u001a\u00020LJ\u0010\u0010â\u0001\u001a\u00020t2\u0007\u0010ã\u0001\u001a\u00020LJ\u0010\u0010ä\u0001\u001a\u00020t2\u0007\u0010å\u0001\u001a\u00020LJ\u0007\u0010æ\u0001\u001a\u00020tJ\u001a\u0010ç\u0001\u001a\u00020t2\b\u0010\u009c\u0001\u001a\u00030\u009d\u0001H\u0086@¢\u0006\u0003\u0010è\u0001J\u001e\u0010é\u0001\u001a\u00020t2\t\u0010ê\u0001\u001a\u0004\u0018\u00010/2\n\u0010ë\u0001\u001a\u0005\u0018\u00010\u009d\u0001J)\u0010ì\u0001\u001a\u00020t2\t\u0010í\u0001\u001a\u0004\u0018\u00010/2\u0007\u0010î\u0001\u001a\u00020/2\f\b\u0002\u0010ë\u0001\u001a\u0005\u0018\u00010\u009d\u0001J$\u0010ï\u0001\u001a\u00020t2\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010{2\u0007\u0010ê\u0001\u001a\u00020/H\u0086@¢\u0006\u0003\u0010ð\u0001J\u001b\u0010ñ\u0001\u001a\u00020t2\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010{2\u0007\u0010ò\u0001\u001a\u00020]J\u0007\u0010ó\u0001\u001a\u00020tJ\u0015\u0010ô\u0001\u001a\u00020t2\f\b\u0002\u0010õ\u0001\u001a\u0005\u0018\u00010ö\u0001J\t\u0010÷\u0001\u001a\u00020tH\u0002J\t\u0010ø\u0001\u001a\u00020tH\u0002J\u0013\u0010ù\u0001\u001a\u0005\u0018\u00010\u009d\u0001H\u0096@¢\u0006\u0003\u0010\u0081\u0001J\u001a\u0010ù\u0001\u001a\u00030\u009d\u00012\u0007\u0010ê\u0001\u001a\u00020/H\u0096@¢\u0006\u0003\u0010ú\u0001J\u001a\u0010û\u0001\u001a\u00030\u009d\u00012\u0007\u0010ê\u0001\u001a\u00020/H\u0086@¢\u0006\u0003\u0010ú\u0001J\u0010\u0010ü\u0001\u001a\u00020t2\u0007\u0010ê\u0001\u001a\u00020/J\u001d\u0010ý\u0001\u001a\u00020t2\u0007\u0010þ\u0001\u001a\u00020L2\u000b\b\u0002\u0010ÿ\u0001\u001a\u0004\u0018\u00010/J$\u0010\u0080\u0002\u001a\u0005\u0018\u00010\u0081\u00022\n\u0010\u0082\u0002\u001a\u0005\u0018\u00010\u0081\u00022\n\u0010\u0083\u0002\u001a\u0005\u0018\u00010\u0081\u0002H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020/X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u001b\u00102\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010-\u001a\u0004\b4\u00105R\u001b\u00107\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010-\u001a\u0004\b9\u0010:R\u001b\u0010<\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010-\u001a\u0004\b>\u0010?R\u001b\u0010A\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010-\u001a\u0004\bC\u0010DR\u001b\u0010F\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010-\u001a\u0004\bH\u0010IR\u001a\u0010K\u001a\u00020LX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010Q\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010S\u0018\u00010RX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0010\u0010X\u001a\u0004\u0018\u00010YX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020[X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020]X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010^\u001a\b\u0012\u0004\u0012\u00020Y0_X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020'0\u001b¢\u0006\u000e\n\u0000\u0012\u0004\bc\u0010d\u001a\u0004\be\u0010\u001dR\u000e\u0010f\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010g\u001a\u0004\u0018\u00010hX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010i\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bk\u0010-\u001a\u0004\bj\u0010\u0013R\u000e\u0010l\u001a\u00020mX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020]X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020pX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010q\u001a\u0004\u0018\u00010rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0084\u0002"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "Lcom/cccis/cccone/rfmobilx/feature/common/IPhotoDownloader;", "initialState", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel;)V", "orchestratorOverride", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDataDetectorOrchestrator;", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDataDetectorOrchestrator;)V", "modelLoader", "Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoader;", "downloadModelJob", "Lkotlinx/coroutines/CompletableJob;", "downloadModelScope", "Lkotlinx/coroutines/CoroutineScope;", "platformRegistry", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;", "getOrchestratorOverride$fusionai", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDataDetectorOrchestrator;", "setOrchestratorOverride$fusionai", "(Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDataDetectorOrchestrator;)V", "cameraModule", "Lorg/koin/core/module/Module;", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "_photoClassificationResult", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;", "photoClassificationResult", "getPhotoClassificationResult", "_predictionState", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/PredictionState;", "predictionState", "getPredictionState", "_hudModel", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraHUDModel;", "attachmentService", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "attachmentService$delegate", "Lkotlin/Lazy;", "modelLoadErrorMessage", "", "getModelLoadErrorMessage", "()Ljava/lang/String;", "vehicleGraph", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/IGraphDistanceProviding;", "getVehicleGraph", "()Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/IGraphDistanceProviding;", "vehicleGraph$delegate", "locationStabilizerPipeline", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/LocationStabilizerPipeline;", "getLocationStabilizerPipeline", "()Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/LocationStabilizerPipeline;", "locationStabilizerPipeline$delegate", "interiorPanelStabilizerPipeline", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/InteriorPanelStabilizerPipeline;", "getInteriorPanelStabilizerPipeline", "()Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/InteriorPanelStabilizerPipeline;", "interiorPanelStabilizerPipeline$delegate", "exteriorPanelStabilizerPipeline", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/ExteriorPanelStabilizerPipeline;", "getExteriorPanelStabilizerPipeline", "()Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/ExteriorPanelStabilizerPipeline;", "exteriorPanelStabilizerPipeline$delegate", "vehicleInfoStabilizerPipeline", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/VehicleInfoStabilizerPipeline;", "getVehicleInfoStabilizerPipeline", "()Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/VehicleInfoStabilizerPipeline;", "vehicleInfoStabilizerPipeline$delegate", "useStabilizerPipeline", "", "getUseStabilizerPipeline", "()Z", "setUseStabilizerPipeline", "(Z)V", "detectionVehicleProvider", "Lkotlin/Function0;", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "getDetectionVehicleProvider", "()Lkotlin/jvm/functions/Function0;", "setDetectionVehicleProvider", "(Lkotlin/jvm/functions/Function0;)V", "lastDetectorHint", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "lastDetectorHintAtMs", "", "allClearStreak", "", "classificationHistory", "", "predictionClassificationStabilizer", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/HysteresisVoteStabilizer;", "hudModel", "getHudModel$annotations", "()V", "getHudModel", "timerScope", "timerJob", "Lkotlinx/coroutines/Job;", "dataDetectorOrchestrator", "getDataDetectorOrchestrator", "dataDetectorOrchestrator$delegate", "realTimeDetectionState", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/RealTimeDetectionState;", "detectionEpoch", "detectionStateMutex", "Lkotlinx/coroutines/sync/Mutex;", "detectedDataAll", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIDetectedData;", "setDetectedData", "", "transform", "Lkotlin/Function1;", "clearDetectorOverlayInHud", "retainDetectorOverlayInHud", "classifications", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "retainingOnly", "setHudModel", "updatedHudModel", "updateHudModel", "onActivated", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logCameraLaunchAnalytics", "ensureAIModelsLoaded", "retry", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onBackPressed", "onDismissed", "onAIModelLoadFailed", "onAIModelLoadFailed$fusionai", "handleAutoLabelModelNotAvailable", "refreshAIModelEngineReadiness", "refreshAIModelEngineReadiness$fusionai", "onAIModelLoadSucceeded", "onAutoLabelReady", "onDetectorEnginesReady", "onCameraModeChanged", "mode", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;", "onPhotoCaptureItemClassificationSelected", "classification", "trackManualModelSelectedEvent", "origin", "onManualSwipeGesture", "isNext", "onPhotoClassified", "predictionResult", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;", ContentType.Image.TYPE, "", "detectDataForClassification", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;", "vehicle", "clearOnFailure", "(Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;[BLcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "epochAtStart", "(Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;[BLcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectDataForClassifications", "", "(Ljava/util/List;[BLcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolvePendingMultiPredictionClassification", "snapshot", "latestDataDetectorResult", "ownedDetectorResultFresh", "maxAgeMs", "runDataDetection", "detectionContext", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext;", "(Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runDataDetectionLocked", "clearDataDetectorStateAndOverlayLocked", "clearDataDetectorStateAndOverlay", "resetDataDetectorHistory", "clearDataDetectorOverlay", "clearPendingDetectorPhotoClassification", "updateDetectorHint", "omniTagPredictionResult", "clearDetectorHint", "vehicleInfoClassification", "top", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagFramePrediction;", "topClassification", "onPhotoClassifiedStreak", "", "onPhotoClassifiedInternal", "runLocationStabilizerPipeline", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult;", "runInteriorPanelStabilizerPipeline", "runExteriorPanelStabilizerPipeline", "runVehicleInfoStabilizerPipeline", "processStabilizerPipelineResult", "result", "calculateDistance", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/DistancePosition;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/pipelines/StabilizerPipelineResult$Stabilized;", "applyClassification", "distancePosition", "canApplyOdometerClassification", "canApplyFuelClassification", "canApplyOdometerAndFuelClassification", "requiresDetectorData", "kind", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "resetClassification", "buildPredictionState", "locationResult", "interiorResult", "exteriorResult", "vehicleInfoResult", "selectWinningPipelineResult", "onOutputUrlChanged", ImagesContract.URL, "onRecordStart", "onRecordStop", "setIsDetecting", "isDetecting", "setIsPreviewing", "isPreviewing", "setIsRecording", "isRecording", "setRecordEnabled", Constants.ENABLE_DISABLE, "clearLastClassificationResult", "addCapturedPhotoThumbnail", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setLastCapturedThumbnailState", "guid", "thumbnail", "replaceSessionCapturedPhotoGuid", "previousGuid", "newGuid", "addCapturedPhoto", "(Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePhotoCapturedState", "photoCount", "switchToAIMode", "switchToManualMode", "activePhotoCaptureItem", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/ClassifiedPhotoCaptureState;", "resetStabilizerPipelines", "switchToVideoMode", "downloadPhoto", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadPhotoThumbnail", "onPhotoDeleted", "setIsRetakeMode", "isRetakeMode", "retakeLabelOverride", "mergeOverlayData", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDetectedOverlayData;", "existing", "incoming", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAICameraViewModel extends CCCSharedViewModelBase implements IPhotoDownloader {
    private final MutableStateFlow<FusionAICameraHUDModel> _hudModel;
    private final MutableStateFlow<FusionAICameraModel> _model;
    private final MutableStateFlow<PhotoClassificationResult> _photoClassificationResult;
    private final MutableStateFlow<PredictionState> _predictionState;
    private int allClearStreak;

    /* JADX INFO: renamed from: attachmentService$delegate, reason: from kotlin metadata */
    private final Lazy attachmentService;
    private final Module cameraModule;
    private final List<PhotoPredictionClassification> classificationHistory;

    /* JADX INFO: renamed from: dataDetectorOrchestrator$delegate, reason: from kotlin metadata */
    private final Lazy dataDetectorOrchestrator;
    private FusionAIDetectedData detectedDataAll;
    private int detectionEpoch;
    private final Mutex detectionStateMutex;
    private Function0<Vehicle> detectionVehicleProvider;
    private final CompletableJob downloadModelJob;
    private final CoroutineScope downloadModelScope;

    /* JADX INFO: renamed from: exteriorPanelStabilizerPipeline$delegate, reason: from kotlin metadata */
    private final Lazy exteriorPanelStabilizerPipeline;
    private final StateFlow<FusionAICameraHUDModel> hudModel;

    /* JADX INFO: renamed from: interiorPanelStabilizerPipeline$delegate, reason: from kotlin metadata */
    private final Lazy interiorPanelStabilizerPipeline;
    private PhotoPredictionClassification lastDetectorHint;
    private long lastDetectorHintAtMs;

    /* JADX INFO: renamed from: locationStabilizerPipeline$delegate, reason: from kotlin metadata */
    private final Lazy locationStabilizerPipeline;
    private final StateFlow<FusionAICameraModel> model;
    private final String modelLoadErrorMessage;
    private final FusionAIModelLoader modelLoader;
    private FusionAIDataDetectorOrchestrator orchestratorOverride;
    private final StateFlow<PhotoClassificationResult> photoClassificationResult;
    private final PlatformDataDetectionEngineRegistry platformRegistry;
    private final HysteresisVoteStabilizer predictionClassificationStabilizer;
    private final StateFlow<PredictionState> predictionState;
    private RealTimeDetectionState realTimeDetectionState;
    private Job timerJob;
    private final CoroutineScope timerScope;
    private boolean useStabilizerPipeline;

    /* JADX INFO: renamed from: vehicleGraph$delegate, reason: from kotlin metadata */
    private final Lazy vehicleGraph;

    /* JADX INFO: renamed from: vehicleInfoStabilizerPipeline$delegate, reason: from kotlin metadata */
    private final Lazy vehicleInfoStabilizerPipeline;

    /* JADX INFO: compiled from: FusionAICameraViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FusionAICameraMode.values().length];
            try {
                iArr[FusionAICameraMode.AI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FusionAICameraMode.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FusionAICameraMode.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PhotoPredictionClassification.values().length];
            try {
                iArr2[PhotoPredictionClassification.OdometerAndFuelGauge.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PhotoPredictionClassification.OdometerAndVin.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PhotoPredictionClassification.Odometer.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PhotoPredictionClassification.FuelGauge.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$detectDataForClassifications$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAICameraViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel", f = "FusionAICameraViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {637}, m = "detectDataForClassifications", n = {"classifications", ContentType.Image.TYPE, "vehicle", "pendingSnapshot", "clearOnFailure", "epochAtStart"}, nl = {654}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "I$0"}, v = 2)
    static final class C08651 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08651(Continuation<? super C08651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAICameraViewModel.this.detectDataForClassifications(null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$onActivated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAICameraViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel", f = "FusionAICameraViewModel.kt", i = {}, l = {323}, m = "onActivated", n = {}, nl = {325}, s = {}, v = 2)
    static final class C08681 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C08681(Continuation<? super C08681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAICameraViewModel.this.onActivated(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$runDataDetection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAICameraViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel", f = "FusionAICameraViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {1607, 738}, m = "runDataDetection", n = {"detectionContext", "$this$withLock_u24default$iv", "clearOnFailure", "epochAtStart", "$i$f$withLock", "detectionContext", "$this$withLock_u24default$iv", "clearOnFailure", "epochAtStart", "$i$f$withLock", "$i$a$-withLock$default-FusionAICameraViewModel$runDataDetection$2"}, nl = {1608, 1609}, s = {"L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "I$0", "I$1", "I$2"}, v = 2)
    static final class C08701 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08701(Continuation<? super C08701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAICameraViewModel.this.runDataDetection(null, false, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$runDataDetectionLocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAICameraViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel", f = "FusionAICameraViewModel.kt", i = {0, 0, 0, 0, 0}, l = {755}, m = "runDataDetectionLocked", n = {"detectionContext", "$this$runDataDetectionLocked_u24lambda_u241", "clearOnFailure", "epochAtStart", "$i$a$-runCatching-FusionAICameraViewModel$runDataDetectionLocked$updatedState$1"}, nl = {757}, s = {"L$0", "L$1", "Z$0", "I$0", "I$1"}, v = 2)
    static final class C08711 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08711(Continuation<? super C08711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAICameraViewModel.this.runDataDetectionLocked(null, false, 0, this);
        }
    }

    static final FusionAIDetectedData clearDetectorOverlayInHud$lambda$0(FusionAIDetectedData fusionAIDetectedData) {
        return null;
    }

    public static /* synthetic */ void getHudModel$annotations() {
    }

    static final FusionAICameraHUDModel setDetectedData$lambda$0(FusionAICameraHUDModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    @Override // com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader
    public Object downloadPhoto(Continuation<? super byte[]> continuation) {
        return null;
    }

    public final boolean onBackPressed() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FusionAICameraViewModel(FusionAICameraModel initialState) {
        Scope rootScope;
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        final FusionAICameraViewModel fusionAICameraViewModel = this;
        final Qualifier qualifier = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (fusionAICameraViewModel instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) fusionAICameraViewModel).getScope();
        } else {
            rootScope = fusionAICameraViewModel.getKoin().getScopeRegistry().getRootScope();
        }
        this.modelLoader = (FusionAIModelLoader) rootScope.get(Reflection.getOrCreateKotlinClass(FusionAIModelLoader.class), null, null);
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.downloadModelJob = completableJobSupervisorJob$default;
        this.downloadModelScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(completableJobSupervisorJob$default));
        this.platformRegistry = initialState.getPlatformDataDetectionEngineRegistry();
        Module moduleFusionAICameraModule = FusionAICameraModuleKt.fusionAICameraModule(initialState.getPlatformDataDetectionEngineRegistry());
        this.cameraModule = moduleFusionAICameraModule;
        DefaultContextExtKt.loadKoinModules(moduleFusionAICameraModule);
        MutableStateFlow<FusionAICameraModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<PhotoClassificationResult> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._photoClassificationResult = MutableStateFlow2;
        this.photoClassificationResult = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<PredictionState> MutableStateFlow3 = StateFlowKt.MutableStateFlow(new PredictionState(null, 0.0f, null, 0.0f, null, 0.0f, null, 0.0f, false, null, 1023, null));
        this._predictionState = MutableStateFlow3;
        this.predictionState = FlowKt.asStateFlow(MutableStateFlow3);
        this._hudModel = StateFlowKt.MutableStateFlow(initialState.getHudModel());
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr4 = objArr3 == true ? 1 : 0;
        this.attachmentService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IAttachmentService>() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IAttachmentService invoke() {
                Scope rootScope2;
                KoinComponent koinComponent = fusionAICameraViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr4;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope2 = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope2 = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope2.get(Reflection.getOrCreateKotlinClass(IAttachmentService.class), qualifier2, function0);
            }
        });
        this.modelLoadErrorMessage = "One or more AI features are unavailable at this time.  Please try again.";
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode2 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr5 = objArr2 == true ? 1 : 0;
        final Object[] objArr6 = objArr == true ? 1 : 0;
        this.vehicleGraph = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode2, (Function0) new Function0<IGraphDistanceProviding>() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.rfmobilex.fusionai.stabilizers.IGraphDistanceProviding, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IGraphDistanceProviding invoke() {
                Scope rootScope2;
                KoinComponent koinComponent = fusionAICameraViewModel;
                Qualifier qualifier2 = objArr5;
                Function0<? extends ParametersHolder> function0 = objArr6;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope2 = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope2 = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope2.get(Reflection.getOrCreateKotlinClass(IGraphDistanceProviding.class), qualifier2, function0);
            }
        });
        this.locationStabilizerPipeline = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FusionAICameraViewModel.locationStabilizerPipeline_delegate$lambda$0(this.f$0);
            }
        });
        this.interiorPanelStabilizerPipeline = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FusionAICameraViewModel.interiorPanelStabilizerPipeline_delegate$lambda$0();
            }
        });
        this.exteriorPanelStabilizerPipeline = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FusionAICameraViewModel.exteriorPanelStabilizerPipeline_delegate$lambda$0();
            }
        });
        this.vehicleInfoStabilizerPipeline = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FusionAICameraViewModel.vehicleInfoStabilizerPipeline_delegate$lambda$0();
            }
        });
        this.useStabilizerPipeline = true;
        this.classificationHistory = new ArrayList();
        this.predictionClassificationStabilizer = new HysteresisVoteStabilizer(3, 0.08f, true);
        final MutableStateFlow<FusionAICameraModel> mutableStateFlow = MutableStateFlow;
        this.hudModel = FlowKt.stateIn(FlowKt.transformLatest(FlowKt.distinctUntilChanged(new Flow<FusionAICameraMode>() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$special$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super FusionAICameraMode> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$special$$inlined$map$1$2", f = "FusionAICameraViewModel.kt", i = {0, 0, 0, 0, 0}, l = {217}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, nl = {47}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        FusionAICameraMode mode = ((FusionAICameraModel) obj).getMode();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(mode, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }), new FusionAICameraViewModel$special$$inlined$flatMapLatest$1(null, this)), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), initialState.getHudModel());
        this.timerScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault());
        this.dataDetectorOrchestrator = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FusionAICameraViewModel.dataDetectorOrchestrator_delegate$lambda$0(this.f$0);
            }
        });
        this.realTimeDetectionState = new RealTimeDetectionState(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
        this.detectionStateMutex = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FusionAICameraViewModel(FusionAICameraModel initialState, FusionAIDataDetectorOrchestrator fusionAIDataDetectorOrchestrator) {
        this(initialState);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.orchestratorOverride = fusionAIDataDetectorOrchestrator;
    }

    /* JADX INFO: renamed from: getOrchestratorOverride$fusionai, reason: from getter */
    public final FusionAIDataDetectorOrchestrator getOrchestratorOverride() {
        return this.orchestratorOverride;
    }

    public final void setOrchestratorOverride$fusionai(FusionAIDataDetectorOrchestrator fusionAIDataDetectorOrchestrator) {
        this.orchestratorOverride = fusionAIDataDetectorOrchestrator;
    }

    public final StateFlow<FusionAICameraModel> getModel() {
        return this.model;
    }

    public final StateFlow<PhotoClassificationResult> getPhotoClassificationResult() {
        return this.photoClassificationResult;
    }

    public final StateFlow<PredictionState> getPredictionState() {
        return this.predictionState;
    }

    private final IAttachmentService getAttachmentService() {
        return (IAttachmentService) this.attachmentService.getValue();
    }

    public final String getModelLoadErrorMessage() {
        return this.modelLoadErrorMessage;
    }

    private final IGraphDistanceProviding getVehicleGraph() {
        return (IGraphDistanceProviding) this.vehicleGraph.getValue();
    }

    private final LocationStabilizerPipeline getLocationStabilizerPipeline() {
        return (LocationStabilizerPipeline) this.locationStabilizerPipeline.getValue();
    }

    static final LocationStabilizerPipeline locationStabilizerPipeline_delegate$lambda$0(FusionAICameraViewModel fusionAICameraViewModel) {
        return new LocationStabilizerPipeline(fusionAICameraViewModel.getVehicleGraph());
    }

    private final InteriorPanelStabilizerPipeline getInteriorPanelStabilizerPipeline() {
        return (InteriorPanelStabilizerPipeline) this.interiorPanelStabilizerPipeline.getValue();
    }

    static final InteriorPanelStabilizerPipeline interiorPanelStabilizerPipeline_delegate$lambda$0() {
        return new InteriorPanelStabilizerPipeline();
    }

    static final ExteriorPanelStabilizerPipeline exteriorPanelStabilizerPipeline_delegate$lambda$0() {
        return new ExteriorPanelStabilizerPipeline();
    }

    private final ExteriorPanelStabilizerPipeline getExteriorPanelStabilizerPipeline() {
        return (ExteriorPanelStabilizerPipeline) this.exteriorPanelStabilizerPipeline.getValue();
    }

    private final VehicleInfoStabilizerPipeline getVehicleInfoStabilizerPipeline() {
        return (VehicleInfoStabilizerPipeline) this.vehicleInfoStabilizerPipeline.getValue();
    }

    static final VehicleInfoStabilizerPipeline vehicleInfoStabilizerPipeline_delegate$lambda$0() {
        return new VehicleInfoStabilizerPipeline();
    }

    public final boolean getUseStabilizerPipeline() {
        return this.useStabilizerPipeline;
    }

    public final void setUseStabilizerPipeline(boolean z) {
        this.useStabilizerPipeline = z;
    }

    public final Function0<Vehicle> getDetectionVehicleProvider() {
        return this.detectionVehicleProvider;
    }

    public final void setDetectionVehicleProvider(Function0<Vehicle> function0) {
        this.detectionVehicleProvider = function0;
    }

    public final StateFlow<FusionAICameraHUDModel> getHudModel() {
        return this.hudModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FusionAIDataDetectorOrchestrator getDataDetectorOrchestrator() {
        return (FusionAIDataDetectorOrchestrator) this.dataDetectorOrchestrator.getValue();
    }

    static final FusionAIDataDetectorOrchestrator dataDetectorOrchestrator_delegate$lambda$0(FusionAICameraViewModel fusionAICameraViewModel) {
        Scope rootScope;
        FusionAIDataDetectorOrchestrator fusionAIDataDetectorOrchestrator = fusionAICameraViewModel.orchestratorOverride;
        if (fusionAIDataDetectorOrchestrator != null) {
            return fusionAIDataDetectorOrchestrator;
        }
        FusionAICameraViewModel fusionAICameraViewModel2 = fusionAICameraViewModel;
        if (fusionAICameraViewModel2 instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) fusionAICameraViewModel2).getScope();
        } else {
            rootScope = fusionAICameraViewModel2.getKoin().getScopeRegistry().getRootScope();
        }
        return (FusionAIDataDetectorOrchestrator) rootScope.get(Reflection.getOrCreateKotlinClass(FusionAIDataDetectorOrchestrator.class), null, null);
    }

    private final void setDetectedData(Function1<? super FusionAIDetectedData, FusionAIDetectedData> transform) {
        this.detectedDataAll = transform.invoke(this.detectedDataAll);
        updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewModel.setDetectedData$lambda$0((FusionAICameraHUDModel) obj);
            }
        });
    }

    private final void clearDetectorOverlayInHud() {
        setDetectedData(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewModel.clearDetectorOverlayInHud$lambda$0((FusionAIDetectedData) obj);
            }
        });
    }

    private final void retainDetectorOverlayInHud(final Collection<? extends AttachmentClassificationType> classifications) {
        setDetectedData(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewModel.retainDetectorOverlayInHud$lambda$0(this.f$0, classifications, (FusionAIDetectedData) obj);
            }
        });
    }

    static final FusionAIDetectedData retainDetectorOverlayInHud$lambda$0(FusionAICameraViewModel fusionAICameraViewModel, Collection collection, FusionAIDetectedData fusionAIDetectedData) {
        if (fusionAIDetectedData != null) {
            return fusionAICameraViewModel.retainingOnly(fusionAIDetectedData, collection);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0124  */
    private final FusionAIDetectedData retainingOnly(FusionAIDetectedData fusionAIDetectedData, Collection<? extends AttachmentClassificationType> collection) {
        FusionAIDetectedOverlayData fusionAIDetectedOverlayData;
        FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox;
        Set set = CollectionsKt.toSet(collection);
        boolean zContains = set.contains(AttachmentClassificationType.LicensePlate);
        boolean zContains2 = set.contains(AttachmentClassificationType.Odometer);
        boolean zContains3 = set.contains(AttachmentClassificationType.Fuel);
        Map<AttachmentClassificationType, DataDetectorResult> detectorResults = fusionAIDetectedData.getDetectorResults();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<AttachmentClassificationType, DataDetectorResult> entry : detectorResults.entrySet()) {
            if (set.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        FusionAIDetectedOverlayData detectedOverlayData = fusionAIDetectedData.getDetectedOverlayData();
        if (detectedOverlayData != null) {
            Iterator<T> it = linkedHashMap2.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    fusionAIDetectedBoundingBox = null;
                    break;
                }
                DetectedBoundingBox boundingBox = ((DataDetectorResult) it.next()).getBoundingBox();
                FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox2 = boundingBox != null ? new FusionAIDetectedBoundingBox(boundingBox.getLeft(), boundingBox.getTop(), boundingBox.getWidth(), boundingBox.getHeight(), boundingBox.getImageAspectRatio()) : null;
                if (fusionAIDetectedBoundingBox2 != null) {
                    fusionAIDetectedBoundingBox = fusionAIDetectedBoundingBox2;
                    break;
                }
            }
            FusionAIDetectedOverlayData fusionAIDetectedOverlayDataCopy$default = FusionAIDetectedOverlayData.copy$default(detectedOverlayData, false, fusionAIDetectedBoundingBox, zContains ? fusionAIDetectedData.getDetectedOverlayData().getPlate() : null, zContains ? fusionAIDetectedData.getDetectedOverlayData().getLicensePlateExpirationMonth() : null, zContains ? fusionAIDetectedData.getDetectedOverlayData().getLicensePlateExpirationYear() : null, zContains2 ? fusionAIDetectedData.getDetectedOverlayData().getOdometer() : null, zContains3 ? fusionAIDetectedData.getDetectedOverlayData().getFuel() : null, zContains ? fusionAIDetectedData.getDetectedOverlayData().getTitleCharConfidences() : CollectionsKt.emptyList(), 1, null);
            if (fusionAIDetectedOverlayDataCopy$default == null || ((fusionAIDetectedOverlayDataCopy$default.getBoundingBox() == null && fusionAIDetectedOverlayDataCopy$default.getFuel() == null && fusionAIDetectedOverlayDataCopy$default.getOdometer() == null) || (fusionAIDetectedOverlayDataCopy$default.getPlate() == null && fusionAIDetectedOverlayDataCopy$default.getOdometer() == null && fusionAIDetectedOverlayDataCopy$default.getFuel() == null))) {
                fusionAIDetectedOverlayData = null;
            } else {
                fusionAIDetectedOverlayData = fusionAIDetectedOverlayDataCopy$default;
            }
        } else {
            fusionAIDetectedOverlayData = null;
        }
        FusionAIDetectedData fusionAIDetectedDataCopy = fusionAIDetectedData.copy(fusionAIDetectedOverlayData, zContains2 ? fusionAIDetectedData.getDetectedOdometer() : null, zContains ? fusionAIDetectedData.getDetectedLicensePlate() : null, zContains3 ? fusionAIDetectedData.getDetectedFuel() : null, linkedHashMap2);
        if (fusionAIDetectedDataCopy.getDetectedOverlayData() == null && fusionAIDetectedDataCopy.getDetectedOdometer() == null && fusionAIDetectedDataCopy.getDetectedLicensePlate() == null && fusionAIDetectedDataCopy.getDetectedFuel() == null) {
            return null;
        }
        return fusionAIDetectedDataCopy;
    }

    private final void setHudModel(FusionAICameraHUDModel updatedHudModel) {
        FusionAICameraHUDModel fusionAICameraHUDModel = updatedHudModel;
        this._hudModel.setValue(fusionAICameraHUDModel);
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        while (true) {
            FusionAICameraModel value = mutableStateFlow.getValue();
            if (mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, false, false, false, false, null, null, null, null, fusionAICameraHUDModel, null, null, null, null, false, null, false, false, false, null, 8384511, null))) {
                return;
            } else {
                fusionAICameraHUDModel = updatedHudModel;
            }
        }
    }

    private final void updateHudModel(Function1<? super FusionAICameraHUDModel, FusionAICameraHUDModel> transform) {
        FusionAICameraHUDModel fusionAICameraHUDModelInvoke = transform.invoke(this._hudModel.getValue());
        List<AttachmentClassificationType> listResolveDataDetectorClassifications = this._model.getValue().resolveDataDetectorClassifications(fusionAICameraHUDModelInvoke.getActivePredictionClassification(), fusionAICameraHUDModelInvoke);
        FusionAIDetectedData fusionAIDetectedData = this.detectedDataAll;
        FusionAICameraHUDModel fusionAICameraHUDModelCopy$default = FusionAICameraHUDModel.copy$default(fusionAICameraHUDModelInvoke, false, false, null, null, null, fusionAIDetectedData != null ? retainingOnly(fusionAIDetectedData, listResolveDataDetectorClassifications) : null, null, null, null, null, null, null, null, 8159, null);
        this._hudModel.setValue(fusionAICameraHUDModelCopy$default);
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        while (true) {
            FusionAICameraModel value = mutableStateFlow.getValue();
            FusionAICameraHUDModel fusionAICameraHUDModel = fusionAICameraHUDModelCopy$default;
            if (mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, false, false, false, false, null, null, null, null, fusionAICameraHUDModel, null, null, null, null, false, null, false, false, false, null, 8384511, null))) {
                return;
            } else {
                fusionAICameraHUDModelCopy$default = fusionAICameraHUDModel;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected Object onActivated(Continuation<? super Unit> continuation) {
        C08681 c08681;
        if (continuation instanceof C08681) {
            c08681 = (C08681) continuation;
            if ((c08681.label & Integer.MIN_VALUE) != 0) {
                c08681.label -= Integer.MIN_VALUE;
            } else {
                c08681 = new C08681(continuation);
            }
        } else {
            c08681 = new C08681(continuation);
        }
        Object obj = c08681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08681.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c08681.label = 1;
            if (super.onActivated(c08681) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        logCameraLaunchAnalytics();
        return Unit.INSTANCE;
    }

    private final void logCameraLaunchAnalytics() {
        Object obj;
        Object next;
        Object next2;
        Iterator<T> it = AIModelRegistry.INSTANCE.getFusionAIModels().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((IAIModel) next) instanceof AutoLabelModel));
        IAIModel iAIModel = (IAIModel) next;
        if (iAIModel != null && !iAIModel.isLoadedIntoMemory()) {
            getAnalyticsService().trackEvent(FusionPhotoCaptureAnalytics.INSTANCE.modelNotLoadedAtCameraLaunch("OmniTag"));
        }
        Iterator<T> it2 = AIModelRegistry.INSTANCE.getFusionAIModels().iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!(((IAIModel) next2) instanceof YoloxNanoModel));
        IAIModel iAIModel2 = (IAIModel) next2;
        if (iAIModel2 != null && !iAIModel2.isLoadedIntoMemory()) {
            getAnalyticsService().trackEvent(FusionPhotoCaptureAnalytics.INSTANCE.modelNotLoadedAtCameraLaunch("YoloxNano"));
        }
        for (Object obj2 : AIModelRegistry.INSTANCE.getFusionAIModels()) {
            if (((IAIModel) obj2) instanceof PaddleOCRModel) {
                obj = obj2;
                break;
            }
        }
        IAIModel iAIModel3 = (IAIModel) obj;
        if (iAIModel3 == null || iAIModel3.isLoadedIntoMemory()) {
            return;
        }
        getAnalyticsService().trackEvent(FusionPhotoCaptureAnalytics.INSTANCE.modelNotLoadedAtCameraLaunch("PaddleOCR"));
    }

    public static /* synthetic */ Object ensureAIModelsLoaded$default(FusionAICameraViewModel fusionAICameraViewModel, boolean z, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 1) != 0) {
            z = true;
        }
        return fusionAICameraViewModel.ensureAIModelsLoaded(z, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$ensureAIModelsLoaded$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAICameraViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$ensureAIModelsLoaded$2", f = "FusionAICameraViewModel.kt", i = {}, l = {351}, m = "invokeSuspend", n = {}, nl = {352}, s = {}, v = 2)
    static final class C08662 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C08662(Continuation<? super C08662> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAICameraViewModel.this.new C08662(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08662) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FusionAICameraViewModel.this.refreshAIModelEngineReadiness$fusionai(this) == coroutine_suspended) {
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

    public final Object ensureAIModelsLoaded(boolean z, Continuation<? super Unit> continuation) throws Exception {
        if (AIModelRegistry.INSTANCE.getAllFusionAIModelsLoadedIntoMemory()) {
            BuildersKt__Builders_commonKt.launch$default(this.downloadModelScope, null, null, new C08662(null), 3, null);
            return Unit.INSTANCE;
        }
        handleAutoLabelModelNotAvailable();
        TracerKt.getTracerX().traceDebug("Starting AI model downloads...", "FusionAI");
        BuildersKt__Builders_commonKt.launch$default(this.downloadModelScope, null, null, new AnonymousClass3(z, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$ensureAIModelsLoaded$3, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAICameraViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$ensureAIModelsLoaded$3", f = "FusionAICameraViewModel.kt", i = {2}, l = {363, 374, 388}, m = "invokeSuspend", n = {"e"}, nl = {366, 377, 391}, s = {"L$0"}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $retry;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(boolean z, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$retry = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAICameraViewModel.this.new AnonymousClass3(this.$retry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
        
            if (r6.this$0.ensureAIModelsLoaded(false, r6) == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
        
            if (r6.this$0.ensureAIModelsLoaded(false, r6) == r0) goto L32;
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
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2d
                if (r1 == r5) goto L27
                if (r1 == r4) goto L23
                if (r1 != r3) goto L1b
                java.lang.Object r6 = r6.L$0
                java.lang.Exception r6 = (java.lang.Exception) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L8b
            L1b:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L23:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                goto L8b
            L27:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                goto L42
            L2b:
                r7 = move-exception
                goto L65
            L2d:
                kotlin.ResultKt.throwOnFailure(r7)
                com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel r7 = com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel.this     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader r7 = com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel.access$getModelLoader$p(r7)     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                r1 = r6
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                r6.label = r5     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                java.lang.Object r7 = r7.downloadPendingModels(r1)     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                if (r7 != r0) goto L42
                goto L8a
            L42:
                com.cccis.cccone.rfmobilex.fusionai.models.AIModelRegistry r7 = com.cccis.cccone.rfmobilex.fusionai.models.AIModelRegistry.INSTANCE     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                boolean r7 = r7.getAllFusionAIModelsLoadedIntoMemory()     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel r1 = com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel.this
                if (r7 == 0) goto L50
                r1.onAIModelLoadSucceeded()     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                goto L8b
            L50:
                r1.onAIModelLoadFailed$fusionai()     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                boolean r7 = r6.$retry     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                if (r7 == 0) goto L8b
                com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel r7 = com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel.this     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                r1 = r6
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                r6.label = r4     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                java.lang.Object r6 = r7.ensureAIModelsLoaded(r2, r1)     // Catch: java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L8e
                if (r6 != r0) goto L8b
                goto L8a
            L65:
                com.cccis.cccone.xrfmobile.core.tracing.Tracer r1 = com.cccis.cccone.xrfmobile.core.tracing.TracerKt.getTracerX()
                java.lang.String r4 = "Background download scope failed"
                r1.traceError(r4, r7)
                com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel r1 = com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel.this
                r1.onAIModelLoadFailed$fusionai()
                boolean r1 = r6.$retry
                if (r1 == 0) goto L8b
                com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel r1 = com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel.this
                r4 = r6
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r6.L$0 = r7
                r6.label = r3
                java.lang.Object r6 = r1.ensureAIModelsLoaded(r2, r4)
                if (r6 != r0) goto L8b
            L8a:
                return r0
            L8b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L8e:
                r6 = move-exception
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void onDismissed() {
        Job.cancel$default((Job) this.downloadModelJob, (CancellationException) null, 1, (Object) null);
        DefaultContextExtKt.unloadKoinModules(this.cameraModule);
    }

    public final void onAIModelLoadFailed$fusionai() {
        ITracer.traceDebug$default(TracerKt.getTracerX(), "onAIModelLoadFailed invoked", null, 2, null);
        if (this._model.getValue().getMode() == FusionAICameraMode.AI) {
            getAnalyticsService().trackEvent(FusionPhotoCaptureAnalytics.INSTANCE.getErrorLaunchModeAuto());
        }
        boolean zHandleAutoLabelModelNotAvailable = handleAutoLabelModelNotAvailable();
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(FusionAICameraModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, false, null, !zHandleAutoLabelModelNotAvailable, true, false, null, 6815743, null));
    }

    private final boolean handleAutoLabelModelNotAvailable() {
        Object next;
        Iterator<T> it = AIModelRegistry.INSTANCE.getFusionAIModels().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((IAIModel) next) instanceof AutoLabelModel));
        IAIModel iAIModel = (IAIModel) next;
        boolean z = false;
        if (iAIModel != null && !iAIModel.isLoadedIntoMemory()) {
            z = true;
        }
        if (z && this._model.getValue().getMode() != FusionAICameraMode.MANUAL) {
            onCameraModeChanged(FusionAICameraMode.MANUAL);
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object refreshAIModelEngineReadiness$fusionai(Continuation<? super Unit> continuation) {
        FusionAICameraViewModel$refreshAIModelEngineReadiness$1 fusionAICameraViewModel$refreshAIModelEngineReadiness$1;
        Object next;
        if (continuation instanceof FusionAICameraViewModel$refreshAIModelEngineReadiness$1) {
            fusionAICameraViewModel$refreshAIModelEngineReadiness$1 = (FusionAICameraViewModel$refreshAIModelEngineReadiness$1) continuation;
            if ((fusionAICameraViewModel$refreshAIModelEngineReadiness$1.label & Integer.MIN_VALUE) != 0) {
                fusionAICameraViewModel$refreshAIModelEngineReadiness$1.label -= Integer.MIN_VALUE;
            } else {
                fusionAICameraViewModel$refreshAIModelEngineReadiness$1 = new FusionAICameraViewModel$refreshAIModelEngineReadiness$1(this, continuation);
            }
        } else {
            fusionAICameraViewModel$refreshAIModelEngineReadiness$1 = new FusionAICameraViewModel$refreshAIModelEngineReadiness$1(this, continuation);
        }
        Object objBuildEngines = fusionAICameraViewModel$refreshAIModelEngineReadiness$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = fusionAICameraViewModel$refreshAIModelEngineReadiness$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objBuildEngines);
            PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry = this.platformRegistry;
            fusionAICameraViewModel$refreshAIModelEngineReadiness$1.label = 1;
            objBuildEngines = platformDataDetectionEngineRegistry.buildEngines(fusionAICameraViewModel$refreshAIModelEngineReadiness$1);
            if (objBuildEngines == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objBuildEngines);
        }
        if (((Boolean) objBuildEngines).booleanValue()) {
            onDetectorEnginesReady();
        }
        Iterator<T> it = AIModelRegistry.INSTANCE.getFusionAIModels().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((IAIModel) next) instanceof AutoLabelModel));
        IAIModel iAIModel = (IAIModel) next;
        if (iAIModel != null && iAIModel.isLoadedIntoMemory()) {
            onAutoLabelReady();
        }
        return Unit.INSTANCE;
    }

    public final void onAIModelLoadSucceeded() {
        ITracer.traceDebug$default(TracerKt.getTracerX(), "onAIModelLoadSucceeded invoked", null, 2, null);
        BuildersKt__Builders_commonKt.launch$default(this.downloadModelScope, null, null, new C08671(null), 3, null);
        updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewModel.onAIModelLoadSucceeded$lambda$0((FusionAICameraHUDModel) obj);
            }
        });
        if (this._model.getValue().getDidAIModelLoadFail() || !this._model.getValue().isModeSwitchVisible()) {
            MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
            mutableStateFlow.setValue(FusionAICameraModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, false, null, true, false, false, null, 6815743, null));
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$onAIModelLoadSucceeded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAICameraViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$onAIModelLoadSucceeded$1", f = "FusionAICameraViewModel.kt", i = {}, l = {448}, m = "invokeSuspend", n = {}, nl = {449}, s = {}, v = 2)
    static final class C08671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C08671(Continuation<? super C08671> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAICameraViewModel.this.new C08671(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FusionAICameraViewModel.this.refreshAIModelEngineReadiness$fusionai(this) == coroutine_suspended) {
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

    static final FusionAICameraHUDModel onAIModelLoadSucceeded$lambda$0(FusionAICameraHUDModel current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return FusionAICameraHUDModel.copy$default(current, false, false, null, null, null, null, null, null, null, null, null, null, AIModelRegistry.INSTANCE.buildModelStatusInfo(), 4095, null);
    }

    private final void onAutoLabelReady() {
        setIsDetecting(this._model.getValue().getMode() == FusionAICameraMode.AI);
    }

    private final void onDetectorEnginesReady() {
        if (this._model.getValue().getAreDetectorEnginesReady()) {
            return;
        }
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(FusionAICameraModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, false, true, null, 6291455, null));
    }

    public final void onCameraModeChanged(FusionAICameraMode mode) {
        AttachmentClassificationType classificationType;
        Object next;
        Intrinsics.checkNotNullParameter(mode, "mode");
        ITracer.traceDebug$default(TracerKt.getTracerX(), "onCameraModeChanged: " + mode.name(), null, 2, null);
        int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            switchToAIMode();
            return;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            switchToVideoMode();
            return;
        }
        ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem = this._hudModel.getValue().getActiveClassifiedPhotoCaptureItem();
        if (activeClassifiedPhotoCaptureItem == null) {
            Iterator<T> it = this._hudModel.getValue().getPhotoCaptureList().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ClassifiedPhotoCaptureState) next).getClassificationType() != AttachmentClassificationType.Undefined);
            activeClassifiedPhotoCaptureItem = (ClassifiedPhotoCaptureState) next;
        }
        Tracer tracerX = TracerKt.getTracerX();
        String displayLabel = (activeClassifiedPhotoCaptureItem == null || (classificationType = activeClassifiedPhotoCaptureItem.getClassificationType()) == null) ? null : classificationType.getDisplayLabel();
        ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem2 = this._hudModel.getValue().getActiveClassifiedPhotoCaptureItem();
        ITracer.traceDebug$default(tracerX, displayLabel + ", activeClassifiedPhotoCaptureItem = " + (activeClassifiedPhotoCaptureItem2 != null ? activeClassifiedPhotoCaptureItem2.getClassificationType() : null), null, 2, null);
        switchToManualMode(activeClassifiedPhotoCaptureItem);
        Unit unit = Unit.INSTANCE;
        trackManualModelSelectedEvent("switch");
    }

    public final void onPhotoCaptureItemClassificationSelected(AttachmentClassificationType classification) {
        Object obj = null;
        ITracer.traceDebug$default(TracerKt.getTracerX(), "onPhotoCaptureItemClassificationSelected invoked: " + (classification != null ? classification.getDisplayLabel() : null), null, 2, null);
        ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem = this._hudModel.getValue().getActiveClassifiedPhotoCaptureItem();
        if ((activeClassifiedPhotoCaptureItem != null ? activeClassifiedPhotoCaptureItem.getClassificationType() : null) != classification) {
            if (classification != null) {
                getAnalyticsService().trackEvent(FusionPhotoCaptureAnalytics.INSTANCE.photoGraphicMenu(classification.getDisplayLabel()));
            }
            for (Object obj2 : this._hudModel.getValue().getPhotoCaptureList()) {
                if (((ClassifiedPhotoCaptureState) obj2).getClassificationType() == classification) {
                    obj = obj2;
                    break;
                }
            }
            switchToManualMode((ClassifiedPhotoCaptureState) obj);
            Unit unit = Unit.INSTANCE;
            trackManualModelSelectedEvent("classification_menu");
        }
    }

    private final void trackManualModelSelectedEvent(String origin) {
        ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem = this._hudModel.getValue().getActiveClassifiedPhotoCaptureItem();
        String displayText = activeClassifiedPhotoCaptureItem != null ? activeClassifiedPhotoCaptureItem.getDisplayText() : null;
        if (displayText != null) {
            getAnalyticsService().trackEvent(FusionPhotoCaptureAnalytics.INSTANCE.PhotoManualModeSelected(origin, displayText));
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    public final void onManualSwipeGesture(boolean isNext) {
        int iIntValue;
        int iMax;
        if (this._model.getValue().getMode() != FusionAICameraMode.MANUAL || this._model.getValue().isRetakeMode()) {
            return;
        }
        List<ClassifiedPhotoCaptureState> photoCaptureList = this._hudModel.getValue().getPhotoCaptureList();
        if (photoCaptureList.isEmpty()) {
            return;
        }
        ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem = this._hudModel.getValue().getActiveClassifiedPhotoCaptureItem();
        AttachmentClassificationType classificationType = activeClassifiedPhotoCaptureItem != null ? activeClassifiedPhotoCaptureItem.getClassificationType() : null;
        if (classificationType != null) {
            Iterator<ClassifiedPhotoCaptureState> it = photoCaptureList.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (it.next().getClassificationType() == classificationType) {
                    break;
                } else {
                    i++;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        if (isNext) {
            iMax = Math.min(iIntValue + 1, CollectionsKt.getLastIndex(photoCaptureList));
        } else {
            iMax = Math.max(iIntValue - 1, 0);
        }
        if (iMax == iIntValue) {
            return;
        }
        onPhotoCaptureItemClassificationSelected(photoCaptureList.get(iMax).getClassificationType());
    }

    public final void onPhotoClassified(OmniTagPredictionResult predictionResult, byte[] image) {
        Intrinsics.checkNotNullParameter(predictionResult, "predictionResult");
        Intrinsics.checkNotNullParameter(image, "image");
        if (this._model.getValue().getMode() != FusionAICameraMode.AI) {
            clearDetectorOverlayInHud();
            return;
        }
        if (predictionResult.getHeads().isEmpty()) {
            clearDetectorOverlayInHud();
            return;
        }
        if (PhotoClassificationUtil.INSTANCE.isExplicitlyIrrelevant(predictionResult.getHeads())) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Photo classified but relevancy is not true, ignoring classification", null, 2, null);
            this._photoClassificationResult.setValue(null);
            resetStabilizerPipelines();
            clearDetectorOverlayInHud();
            clearPendingDetectorPhotoClassification();
            updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FusionAICameraViewModel.onPhotoClassified$lambda$0((FusionAICameraHUDModel) obj);
                }
            });
            return;
        }
        updateDetectorHint(predictionResult);
        if (this.useStabilizerPipeline) {
            onPhotoClassifiedInternal(predictionResult, image);
        } else {
            onPhotoClassifiedStreak(predictionResult, image);
        }
    }

    static final FusionAICameraHUDModel onPhotoClassified$lambda$0(FusionAICameraHUDModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FusionAICameraHUDModel.copy$default(it, false, false, PhotoPredictionClassification.Other, null, null, null, null, null, null, null, null, null, null, 8187, null);
    }

    public static /* synthetic */ Object detectDataForClassification$default(FusionAICameraViewModel fusionAICameraViewModel, AttachmentClassificationType attachmentClassificationType, byte[] bArr, Vehicle vehicle, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        return fusionAICameraViewModel.detectDataForClassification(attachmentClassificationType, bArr, vehicle, z, continuation);
    }

    public final Object detectDataForClassification(AttachmentClassificationType attachmentClassificationType, byte[] bArr, Vehicle vehicle, boolean z, Continuation<? super DataDetectorResult> continuation) {
        return detectDataForClassification(attachmentClassificationType, bArr, vehicle, z, this.detectionEpoch, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object detectDataForClassification(AttachmentClassificationType attachmentClassificationType, byte[] bArr, Vehicle vehicle, boolean z, int i, Continuation<? super DataDetectorResult> continuation) {
        Tracer tracerX = TracerKt.getTracerX();
        if (!BuildConfigKt.getBuildConfig().isProd()) {
            tracerX.traceDebug("detectDataForClassification: classification=" + attachmentClassificationType.getDisplayLabel() + ", imageBytes=" + bArr.length + ", vehicle.licensePlate=" + (vehicle != null ? vehicle.getLicensePlateNumber() : null) + ", vehicle.mileage=" + (vehicle != null ? vehicle.getMileageIn() : null), Profile.DEFAULT_PROFILE_NAME);
        }
        return runDataDetection(new DetectionContext(bArr, attachmentClassificationType, vehicle), z, i, continuation);
    }

    public static /* synthetic */ Object detectDataForClassifications$default(FusionAICameraViewModel fusionAICameraViewModel, List list, byte[] bArr, Vehicle vehicle, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        return fusionAICameraViewModel.detectDataForClassifications(list, bArr, vehicle, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object detectDataForClassifications(List<? extends AttachmentClassificationType> list, byte[] bArr, Vehicle vehicle, boolean z, Continuation<? super Unit> continuation) {
        C08651 c08651;
        int i;
        PhotoClassificationResult photoClassificationResult;
        if (continuation instanceof C08651) {
            c08651 = (C08651) continuation;
            if ((c08651.label & Integer.MIN_VALUE) != 0) {
                c08651.label -= Integer.MIN_VALUE;
            } else {
                c08651 = new C08651(continuation);
            }
        } else {
            c08651 = new C08651(continuation);
        }
        C08651 c08652 = c08651;
        Object obj = c08652.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c08652.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            int i3 = this.detectionEpoch;
            PhotoClassificationResult pendingDetectorPhotoClassification = this._model.getValue().getPendingDetectorPhotoClassification();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(list, this, bArr, vehicle, z, i3, null);
            c08652.L$0 = SpillingKt.nullOutSpilledVariable(list);
            c08652.L$1 = SpillingKt.nullOutSpilledVariable(bArr);
            c08652.L$2 = SpillingKt.nullOutSpilledVariable(vehicle);
            c08652.L$3 = pendingDetectorPhotoClassification;
            c08652.Z$0 = z;
            c08652.I$0 = i3;
            c08652.label = 1;
            if (CoroutineScopeKt.coroutineScope(anonymousClass2, c08652) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = i3;
            photoClassificationResult = pendingDetectorPhotoClassification;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c08652.I$0;
            boolean z2 = c08652.Z$0;
            photoClassificationResult = (PhotoClassificationResult) c08652.L$3;
            ResultKt.throwOnFailure(obj);
        }
        if (this.detectionEpoch == i) {
            resolvePendingMultiPredictionClassification(photoClassificationResult);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$detectDataForClassifications$2, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAICameraViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$detectDataForClassifications$2", f = "FusionAICameraViewModel.kt", i = {0}, l = {648}, m = "invokeSuspend", n = {"$this$coroutineScope"}, nl = {-1}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends DataDetectorResult>>, Object> {
        final /* synthetic */ List<AttachmentClassificationType> $classifications;
        final /* synthetic */ boolean $clearOnFailure;
        final /* synthetic */ int $epochAtStart;
        final /* synthetic */ byte[] $image;
        final /* synthetic */ Vehicle $vehicle;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ FusionAICameraViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<? extends AttachmentClassificationType> list, FusionAICameraViewModel fusionAICameraViewModel, byte[] bArr, Vehicle vehicle, boolean z, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$classifications = list;
            this.this$0 = fusionAICameraViewModel;
            this.$image = bArr;
            this.$vehicle = vehicle;
            this.$clearOnFailure = z;
            this.$epochAtStart = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$classifications, this.this$0, this.$image, this.$vehicle, this.$clearOnFailure, this.$epochAtStart, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends DataDetectorResult>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<DataDetectorResult>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<DataDetectorResult>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            List<AttachmentClassificationType> list = this.$classifications;
            FusionAICameraViewModel fusionAICameraViewModel = this.this$0;
            byte[] bArr = this.$image;
            Vehicle vehicle = this.$vehicle;
            boolean z = this.$clearOnFailure;
            int i2 = this.$epochAtStart;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new FusionAICameraViewModel$detectDataForClassifications$2$1$1(fusionAICameraViewModel, (AttachmentClassificationType) it.next(), bArr, vehicle, z, i2, null), 3, null));
                arrayList = arrayList2;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
        }
    }

    private final void resolvePendingMultiPredictionClassification(PhotoClassificationResult snapshot) {
        Map<AttachmentClassificationType, DataDetectorResult> mapEmptyMap;
        PhotoPredictionClassification photoPredictionClassification;
        FusionAICameraModel value;
        PhotoClassificationResult pendingDetectorPhotoClassification = this._model.getValue().getPendingDetectorPhotoClassification();
        if (pendingDetectorPhotoClassification == null) {
            return;
        }
        if (pendingDetectorPhotoClassification.getClassification() != (snapshot != null ? snapshot.getClassification() : null)) {
            return;
        }
        FusionAIDetectedData fusionAIDetectedData = this.detectedDataAll;
        if (fusionAIDetectedData == null || (mapEmptyMap = fusionAIDetectedData.getDetectorResults()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        int i = WhenMappings.$EnumSwitchMapping$1[pendingDetectorPhotoClassification.getClassification().ordinal()];
        if (i == 1) {
            boolean zResolvePendingMultiPredictionClassification$satisfied = resolvePendingMultiPredictionClassification$satisfied(this, mapEmptyMap, AttachmentClassificationType.Fuel, DetectorKind.FUEL);
            boolean zResolvePendingMultiPredictionClassification$satisfied2 = resolvePendingMultiPredictionClassification$satisfied(this, mapEmptyMap, AttachmentClassificationType.Odometer, DetectorKind.ODOMETER);
            if (zResolvePendingMultiPredictionClassification$satisfied && zResolvePendingMultiPredictionClassification$satisfied2) {
                photoPredictionClassification = PhotoPredictionClassification.OdometerAndFuelGauge;
            } else if (zResolvePendingMultiPredictionClassification$satisfied) {
                photoPredictionClassification = PhotoPredictionClassification.FuelGauge;
            } else if (zResolvePendingMultiPredictionClassification$satisfied2) {
                photoPredictionClassification = PhotoPredictionClassification.Odometer;
            } else {
                photoPredictionClassification = PhotoPredictionClassification.Other;
            }
        } else if (i != 2) {
            return;
        } else {
            photoPredictionClassification = resolvePendingMultiPredictionClassification$satisfied(this, mapEmptyMap, AttachmentClassificationType.Odometer, DetectorKind.ODOMETER) ? PhotoPredictionClassification.OdometerAndVin : PhotoPredictionClassification.Vin;
        }
        final PhotoPredictionClassification photoPredictionClassification2 = photoPredictionClassification;
        this._photoClassificationResult.setValue(PhotoClassificationResult.copy$default(pendingDetectorPhotoClassification, photoPredictionClassification2, 0.0f, null, null, 14, null));
        updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewModel.resolvePendingMultiPredictionClassification$lambda$0(photoPredictionClassification2, (FusionAICameraHUDModel) obj);
            }
        });
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, 4194303, null)));
    }

    private static final boolean resolvePendingMultiPredictionClassification$satisfied(FusionAICameraViewModel fusionAICameraViewModel, Map<AttachmentClassificationType, DataDetectorResult> map, AttachmentClassificationType attachmentClassificationType, DetectorKind detectorKind) {
        if (!fusionAICameraViewModel.requiresDetectorData(detectorKind)) {
            return true;
        }
        DataDetectorResult dataDetectorResult = map.get(attachmentClassificationType);
        return (dataDetectorResult != null ? dataDetectorResult.getData() : null) != null;
    }

    static final FusionAICameraHUDModel resolvePendingMultiPredictionClassification$lambda$0(PhotoPredictionClassification photoPredictionClassification, FusionAICameraHUDModel hud) {
        Intrinsics.checkNotNullParameter(hud, "hud");
        return FusionAICameraHUDModel.copy$default(hud, false, false, photoPredictionClassification, null, null, null, null, null, null, null, null, null, null, 8187, null);
    }

    public final DataDetectorResult latestDataDetectorResult() {
        return this.realTimeDetectionState.getActiveResult();
    }

    public final DataDetectorResult ownedDetectorResultFresh(AttachmentClassificationType classification, long maxAgeMs) {
        FusionAIDetectedData detectedData;
        Map<AttachmentClassificationType, DataDetectorResult> detectorResults;
        if (classification != null) {
            EnumEntries<DetectorKind> entries = DetectorKind.getEntries();
            if (!(entries instanceof Collection) || !entries.isEmpty()) {
                Iterator<DetectorKind> it = entries.iterator();
                while (it.hasNext()) {
                    if (it.next().getAttachmentClassification() == classification) {
                        Long activeResultTimestampMs = this.realTimeDetectionState.getActiveResultTimestampMs();
                        if (activeResultTimestampMs == null) {
                            break;
                        }
                        if (DateJvmKt.getTimeMillis() - activeResultTimestampMs.longValue() <= maxAgeMs && (detectedData = this._hudModel.getValue().getDetectedData()) != null && (detectorResults = detectedData.getDetectorResults()) != null) {
                            return detectorResults.get(classification);
                        }
                        break;
                        break;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object runDataDetection(DetectionContext detectionContext, boolean z, int i, Continuation<? super DataDetectorResult> continuation) throws Throwable {
        C08701 c08701;
        Mutex mutex;
        int i2;
        boolean z2;
        int i3;
        Mutex mutex2;
        if (continuation instanceof C08701) {
            c08701 = (C08701) continuation;
            if ((c08701.label & Integer.MIN_VALUE) != 0) {
                c08701.label -= Integer.MIN_VALUE;
            } else {
                c08701 = new C08701(continuation);
            }
        } else {
            c08701 = new C08701(continuation);
        }
        Object obj = c08701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c08701.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.detectionStateMutex;
                c08701.L$0 = detectionContext;
                c08701.L$1 = mutex;
                c08701.Z$0 = z;
                c08701.I$0 = i;
                c08701.I$1 = 0;
                c08701.label = 1;
                if (mutex.lock(null, c08701) != coroutine_suspended) {
                    i2 = i;
                    z2 = z;
                    i3 = 0;
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i5 = c08701.I$2;
                int i6 = c08701.I$1;
                int i7 = c08701.I$0;
                boolean z3 = c08701.Z$0;
                mutex2 = (Mutex) c08701.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    DataDetectorResult dataDetectorResult = (DataDetectorResult) obj;
                    mutex2.unlock(null);
                    return dataDetectorResult;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            int i8 = c08701.I$1;
            int i9 = c08701.I$0;
            boolean z4 = c08701.Z$0;
            Mutex mutex3 = (Mutex) c08701.L$1;
            DetectionContext detectionContext2 = (DetectionContext) c08701.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            i2 = i9;
            z2 = z4;
            i3 = i8;
            detectionContext = detectionContext2;
            c08701.L$0 = SpillingKt.nullOutSpilledVariable(detectionContext);
            c08701.L$1 = mutex;
            c08701.Z$0 = z2;
            c08701.I$0 = i2;
            c08701.I$1 = i3;
            c08701.I$2 = 0;
            c08701.label = 2;
            Object objRunDataDetectionLocked = runDataDetectionLocked(detectionContext, z2, i2, c08701);
            if (objRunDataDetectionLocked != coroutine_suspended) {
                Mutex mutex4 = mutex;
                obj = objRunDataDetectionLocked;
                mutex2 = mutex4;
                DataDetectorResult dataDetectorResult2 = (DataDetectorResult) obj;
                mutex2.unlock(null);
                return dataDetectorResult2;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:73:0x020a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object runDataDetectionLocked(DetectionContext detectionContext, boolean z, int i, Continuation<? super DataDetectorResult> continuation) {
        C08711 c08711;
        boolean z2;
        Object objM12054constructorimpl;
        String str;
        String str2;
        String str3;
        List<CharacterConfidence> listEmptyList;
        String string;
        String string2;
        Integer value;
        Integer value2;
        String str4;
        DetectionContext detectionContext2 = detectionContext;
        int i2 = i;
        if (continuation instanceof C08711) {
            c08711 = (C08711) continuation;
            if ((c08711.label & Integer.MIN_VALUE) != 0) {
                c08711.label -= Integer.MIN_VALUE;
            } else {
                c08711 = new C08711(continuation);
            }
        } else {
            c08711 = new C08711(continuation);
        }
        Object objWithContext = c08711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c08711.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (this.detectionEpoch != i2) {
                Tracer tracerX = TracerKt.getTracerX();
                if (!BuildConfigKt.getBuildConfig().isProd()) {
                    tracerX.traceDebug("runDataDetection: queued frame epoch changed (" + i2 + " -> " + this.detectionEpoch + "), discarding stale frame", Profile.DEFAULT_PROFILE_NAME);
                }
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                FusionAICameraViewModel fusionAICameraViewModel = this;
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                FusionAICameraViewModel$runDataDetectionLocked$updatedState$1$1 fusionAICameraViewModel$runDataDetectionLocked$updatedState$1$1 = new FusionAICameraViewModel$runDataDetectionLocked$updatedState$1$1(this, detectionContext2, null);
                c08711.L$0 = detectionContext2;
                c08711.L$1 = SpillingKt.nullOutSpilledVariable(this);
                z2 = z;
                try {
                    c08711.Z$0 = z2;
                    c08711.I$0 = i2;
                    c08711.I$1 = 0;
                    c08711.label = 1;
                    objWithContext = BuildersKt.withContext(coroutineDispatcher, fusionAICameraViewModel$runDataDetectionLocked$updatedState$1$1, c08711);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM12054constructorimpl = Result.m12054constructorimpl((RealTimeDetectionState) objWithContext);
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
                z2 = z;
                Result.Companion companion3 = Result.INSTANCE;
                objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = c08711.I$1;
            int i5 = c08711.I$0;
            boolean z3 = c08711.Z$0;
            DetectionContext detectionContext3 = (DetectionContext) c08711.L$0;
            try {
                ResultKt.throwOnFailure(objWithContext);
                z2 = z3;
                i2 = i5;
                detectionContext2 = detectionContext3;
                objM12054constructorimpl = Result.m12054constructorimpl((RealTimeDetectionState) objWithContext);
            } catch (Throwable th3) {
                th = th3;
                z2 = z3;
                i2 = i5;
                detectionContext2 = detectionContext3;
                Result.Companion companion4 = Result.INSTANCE;
                objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
            }
        }
        Throwable thM12057exceptionOrNullimpl = Result.m12057exceptionOrNullimpl(objM12054constructorimpl);
        if (thM12057exceptionOrNullimpl != null) {
            if (thM12057exceptionOrNullimpl instanceof CancellationException) {
                return null;
            }
            TracerKt.getTracerX().traceError("Data detector orchestration failed: " + thM12057exceptionOrNullimpl.getMessage(), thM12057exceptionOrNullimpl);
            if (z2) {
                clearDataDetectorStateAndOverlayLocked();
            }
        }
        if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
            objM12054constructorimpl = null;
        }
        RealTimeDetectionState realTimeDetectionState = (RealTimeDetectionState) objM12054constructorimpl;
        if (realTimeDetectionState == null) {
            return null;
        }
        if (this.detectionEpoch != i2) {
            Tracer tracerX2 = TracerKt.getTracerX();
            if (!BuildConfigKt.getBuildConfig().isProd()) {
                tracerX2.traceDebug("runDataDetection: epoch changed (" + i2 + " -> " + this.detectionEpoch + "), discarding stale result", Profile.DEFAULT_PROFILE_NAME);
            }
            return null;
        }
        final List<AttachmentClassificationType> listResolveDataDetectorClassifications = this._model.getValue().resolveDataDetectorClassifications(this._model.getValue().detectorTriggerClassification(this._hudModel.getValue()), this._hudModel.getValue());
        if (!listResolveDataDetectorClassifications.contains(detectionContext2.getClassification())) {
            Tracer tracerX3 = TracerKt.getTracerX();
            if (!BuildConfigKt.getBuildConfig().isProd()) {
                tracerX3.traceDebug("runDataDetection: discarding result, classification=" + detectionContext2.getClassification().getDisplayLabel() + " no longer active (now=" + CollectionsKt.joinToString$default(listResolveDataDetectorClassifications, null, null, null, 0, null, new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FusionAICameraViewModel.runDataDetectionLocked$lambda$4$0((AttachmentClassificationType) obj);
                    }
                }, 31, null) + ")", Profile.DEFAULT_PROFILE_NAME);
            }
            retainDetectorOverlayInHud(CollectionsKt.minus(listResolveDataDetectorClassifications, detectionContext2.getClassification()));
            return null;
        }
        DataDetectorResult latestResult = realTimeDetectionState.getLatestResult();
        DataDetectorResult activeResult = realTimeDetectionState.getActiveResult();
        Tracer tracerX4 = TracerKt.getTracerX();
        if (!BuildConfigKt.getBuildConfig().isProd()) {
            String str5 = AbstractJsonLexerKt.NULL;
            if (latestResult != null) {
                str4 = "kind=" + latestResult.getKind() + ", confidence=" + latestResult.getConfidence() + ", hasBoundingBox=" + (latestResult.getBoundingBox() != null);
                if (str4 == null) {
                    str4 = AbstractJsonLexerKt.NULL;
                }
            } else {
                str4 = AbstractJsonLexerKt.NULL;
            }
            if (activeResult != null) {
                String str6 = "kind=" + activeResult.getKind() + ", confidence=" + activeResult.getConfidence();
                if (str6 != null) {
                    str5 = str6;
                }
            }
            tracerX4.traceDebug("runDataDetection: orchestrator returned latestResult=" + str4 + ", activeResult=" + str5, Profile.DEFAULT_PROFILE_NAME);
        }
        this.realTimeDetectionState = RealTimeDetectionState.copy$default(realTimeDetectionState, null, null, Boxing.boxLong(DateJvmKt.getTimeMillis()), null, null, null, null, null, null, TypedValues.PositionType.TYPE_PERCENT_Y, null);
        if (activeResult == null) {
            final OdometerData lastKnownOdometer = realTimeDetectionState.getLastKnownOdometer();
            boolean z4 = detectionContext2.getClassification() == AttachmentClassificationType.Odometer;
            if (lastKnownOdometer != null && z4) {
                Tracer tracerX5 = TracerKt.getTracerX();
                if (!BuildConfigKt.getBuildConfig().isProd()) {
                    tracerX5.traceDebug("runDataDetection: activeResult is null but lastKnownOdometer=" + lastKnownOdometer.getValue() + " — pinning to HUD", Profile.DEFAULT_PROFILE_NAME);
                }
                setDetectedData(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FusionAICameraViewModel.runDataDetectionLocked$lambda$7(lastKnownOdometer, this, listResolveDataDetectorClassifications, (FusionAIDetectedData) obj);
                    }
                });
                return null;
            }
            Tracer tracerX6 = TracerKt.getTracerX();
            if (!BuildConfigKt.getBuildConfig().isProd()) {
                tracerX6.traceDebug("runDataDetection: activeResult is null, clearing overlay for " + detectionContext2.getClassification().getDisplayLabel(), Profile.DEFAULT_PROFILE_NAME);
            }
            retainDetectorOverlayInHud(CollectionsKt.minus(listResolveDataDetectorClassifications, detectionContext2.getClassification()));
            return null;
        }
        DetectedBoundingBox boundingBox = activeResult.getBoundingBox();
        FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox = boundingBox != null ? new FusionAIDetectedBoundingBox(boundingBox.getLeft(), boundingBox.getTop(), boundingBox.getWidth(), boundingBox.getHeight(), boundingBox.getImageAspectRatio()) : null;
        Object data = activeResult.getData();
        OdometerData odometerData = data instanceof OdometerData ? (OdometerData) data : null;
        String strValueOf = (odometerData == null || (value2 = odometerData.getValue()) == null) ? null : String.valueOf(value2.intValue());
        Object data2 = activeResult.getData();
        LicensePlateData licensePlateData = data2 instanceof LicensePlateData ? (LicensePlateData) data2 : null;
        Object data3 = activeResult.getData();
        FuelData fuelData = data3 instanceof FuelData ? (FuelData) data3 : null;
        if (fuelData == null || (value = fuelData.getValue()) == null) {
            str = null;
        } else {
            str = value.intValue() + "%";
        }
        String strMonthLabel = LicensePlateExpirationFormat.INSTANCE.monthLabel(licensePlateData != null ? licensePlateData.getLicensePlateExpirationDate() : null);
        String strYearLabel = LicensePlateExpirationFormat.INSTANCE.yearLabel(licensePlateData != null ? licensePlateData.getLicensePlateExpirationDate() : null);
        if (strValueOf == null || (string2 = StringsKt.trim((CharSequence) strValueOf).toString()) == null) {
            str2 = null;
        } else {
            String str7 = string2;
            if (str7.length() == 0) {
                str7 = null;
            }
            str2 = str7;
        }
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
            str3 = null;
        } else {
            String str8 = string;
            if (str8.length() == 0) {
                str8 = null;
            }
            str3 = str8;
        }
        OverlayText overlayText = activeResult.getOverlayText();
        if (overlayText == null || (listEmptyList = overlayText.getTitleCharConfidences()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        FusionAIDetectedOverlayData fusionAIDetectedOverlayData = new FusionAIDetectedOverlayData(false, fusionAIDetectedBoundingBox, licensePlateData, strMonthLabel, strYearLabel, str2, str3, (List) listEmptyList, 1, (DefaultConstructorMarker) null);
        FusionAIDetectedOverlayData fusionAIDetectedOverlayData2 = ((fusionAIDetectedOverlayData.getBoundingBox() == null && fusionAIDetectedOverlayData.getFuel() == null) || (fusionAIDetectedOverlayData.getPlate() == null && fusionAIDetectedOverlayData.getOdometer() == null && fusionAIDetectedOverlayData.getFuel() == null)) ? null : fusionAIDetectedOverlayData;
        Tracer tracerX7 = TracerKt.getTracerX();
        if (!BuildConfigKt.getBuildConfig().isProd()) {
            tracerX7.traceDebug("runDataDetection: detectedOdometer=" + strValueOf + ", detectedLicensePlate=" + (licensePlateData != null ? licensePlateData.getLicensePlateNumber() : null) + ", detectedFuel=" + str + ", detectedBoundingBox=" + (fusionAIDetectedBoundingBox != null) + ", detectedOverlayData=" + (fusionAIDetectedOverlayData2 != null), Profile.DEFAULT_PROFILE_NAME);
        }
        Tracer tracerX8 = TracerKt.getTracerX();
        if (!BuildConfigKt.getBuildConfig().isProd()) {
            Object data4 = activeResult.getData();
            OdometerData odometerData2 = data4 instanceof OdometerData ? (OdometerData) data4 : null;
            tracerX8.traceDebug("runDataDetection: detectedOdometerRaw=" + (odometerData2 != null ? odometerData2.getRawText() : null), Profile.DEFAULT_PROFILE_NAME);
        }
        FusionAIDetectedData fusionAIDetectedData = new FusionAIDetectedData(fusionAIDetectedOverlayData2, strValueOf, licensePlateData, str, MapsKt.mapOf(TuplesKt.to(detectionContext2.getClassification(), activeResult)));
        final FusionAIDetectedData fusionAIDetectedData2 = (fusionAIDetectedData.getDetectedOverlayData() == null && fusionAIDetectedData.getDetectedOdometer() == null && fusionAIDetectedData.getDetectedLicensePlate() == null && fusionAIDetectedData.getDetectedFuel() == null) ? null : fusionAIDetectedData;
        Tracer tracerX9 = TracerKt.getTracerX();
        if (!BuildConfigKt.getBuildConfig().isProd()) {
            tracerX9.traceDebug("runDataDetection: updating hudModel with detectedData=" + (fusionAIDetectedData2 != null), Profile.DEFAULT_PROFILE_NAME);
        }
        setDetectedData(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewModel.runDataDetectionLocked$lambda$18(fusionAIDetectedData2, this, listResolveDataDetectorClassifications, (FusionAIDetectedData) obj);
            }
        });
        return activeResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence runDataDetectionLocked$lambda$4$0(AttachmentClassificationType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayLabel();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    static final FusionAIDetectedData runDataDetectionLocked$lambda$7(OdometerData odometerData, FusionAICameraViewModel fusionAICameraViewModel, List list, FusionAIDetectedData fusionAIDetectedData) {
        FusionAIDetectedData fusionAIDetectedData2;
        Integer value = odometerData.getValue();
        FusionAIDetectedOverlayData fusionAIDetectedOverlayData = new FusionAIDetectedOverlayData(false, (FusionAIDetectedBoundingBox) null, (LicensePlateData) null, (String) null, (String) null, value != null ? String.valueOf(value.intValue()) : null, (String) null, (List) null, 221, (DefaultConstructorMarker) null);
        if (fusionAIDetectedData != null) {
            FusionAIDetectedOverlayData fusionAIDetectedOverlayDataMergeOverlayData = fusionAICameraViewModel.mergeOverlayData(fusionAIDetectedData.getDetectedOverlayData(), fusionAIDetectedOverlayData);
            Integer value2 = odometerData.getValue();
            fusionAIDetectedData2 = FusionAIDetectedData.copy$default(fusionAIDetectedData, fusionAIDetectedOverlayDataMergeOverlayData, value2 != null ? String.valueOf(value2.intValue()) : null, null, null, null, 28, null);
            if (fusionAIDetectedData2 == null) {
                Integer value3 = odometerData.getValue();
                fusionAIDetectedData2 = new FusionAIDetectedData(fusionAIDetectedOverlayData, value3 != null ? String.valueOf(value3.intValue()) : null, null, null, null, 28, null);
            }
        } else {
            Integer value4 = odometerData.getValue();
            fusionAIDetectedData2 = new FusionAIDetectedData(fusionAIDetectedOverlayData, value4 != null ? String.valueOf(value4.intValue()) : null, null, null, null, 28, null);
        }
        return fusionAICameraViewModel.retainingOnly(fusionAIDetectedData2, list);
    }

    static final FusionAIDetectedData runDataDetectionLocked$lambda$18(FusionAIDetectedData fusionAIDetectedData, FusionAICameraViewModel fusionAICameraViewModel, List list, FusionAIDetectedData fusionAIDetectedData2) {
        String detectedOdometer;
        LicensePlateData detectedLicensePlate;
        String detectedFuel;
        Map<AttachmentClassificationType, DataDetectorResult> mapEmptyMap;
        if (fusionAIDetectedData2 != null) {
            FusionAIDetectedOverlayData fusionAIDetectedOverlayDataMergeOverlayData = fusionAICameraViewModel.mergeOverlayData(fusionAIDetectedData2.getDetectedOverlayData(), fusionAIDetectedData != null ? fusionAIDetectedData.getDetectedOverlayData() : null);
            if (fusionAIDetectedData == null || (detectedOdometer = fusionAIDetectedData.getDetectedOdometer()) == null) {
                detectedOdometer = fusionAIDetectedData2.getDetectedOdometer();
            }
            String str = detectedOdometer;
            if (fusionAIDetectedData == null || (detectedLicensePlate = fusionAIDetectedData.getDetectedLicensePlate()) == null) {
                detectedLicensePlate = fusionAIDetectedData2.getDetectedLicensePlate();
            }
            LicensePlateData licensePlateData = detectedLicensePlate;
            if (fusionAIDetectedData == null || (detectedFuel = fusionAIDetectedData.getDetectedFuel()) == null) {
                detectedFuel = fusionAIDetectedData2.getDetectedFuel();
            }
            String str2 = detectedFuel;
            Map<AttachmentClassificationType, DataDetectorResult> detectorResults = fusionAIDetectedData2.getDetectorResults();
            if (fusionAIDetectedData == null || (mapEmptyMap = fusionAIDetectedData.getDetectorResults()) == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            fusionAIDetectedData = fusionAIDetectedData2.copy(fusionAIDetectedOverlayDataMergeOverlayData, str, licensePlateData, str2, MapsKt.plus(detectorResults, mapEmptyMap));
        }
        if (fusionAIDetectedData != null) {
            return fusionAICameraViewModel.retainingOnly(fusionAIDetectedData, list);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearDataDetectorStateAndOverlayLocked() {
        this.detectionEpoch++;
        this.realTimeDetectionState = new RealTimeDetectionState(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
        clearDetectorOverlayInHud();
        clearPendingDetectorPhotoClassification();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$clearDataDetectorStateAndOverlay$1, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAICameraViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$clearDataDetectorStateAndOverlay$1", f = "FusionAICameraViewModel.kt", i = {0, 0}, l = {1607}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {1608}, s = {"L$0", "I$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAICameraViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            FusionAICameraViewModel fusionAICameraViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = FusionAICameraViewModel.this.detectionStateMutex;
                FusionAICameraViewModel fusionAICameraViewModel2 = FusionAICameraViewModel.this;
                this.L$0 = mutex2;
                this.L$1 = fusionAICameraViewModel2;
                this.I$0 = 0;
                this.label = 1;
                if (mutex2.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                fusionAICameraViewModel = fusionAICameraViewModel2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fusionAICameraViewModel = (FusionAICameraViewModel) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                fusionAICameraViewModel.clearDataDetectorStateAndOverlayLocked();
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mutex.unlock(null);
            }
        }
    }

    public final void clearDataDetectorStateAndOverlay() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void resetDataDetectorHistory() {
        this.realTimeDetectionState = new RealTimeDetectionState(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public final void clearDataDetectorOverlay() {
        clearDetectorOverlayInHud();
    }

    private final void clearPendingDetectorPhotoClassification() {
        FusionAICameraModel value;
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, 4194303, null)));
    }

    private final void updateDetectorHint(OmniTagPredictionResult omniTagPredictionResult) {
        long timeMillis = DateJvmKt.getTimeMillis();
        PhotoPredictionClassification photoPredictionClassificationDetectorHintClassification = omniTagPredictionResult.detectorHintClassification();
        if (photoPredictionClassificationDetectorHintClassification != null) {
            this.lastDetectorHint = photoPredictionClassificationDetectorHintClassification;
            this.lastDetectorHintAtMs = timeMillis;
        } else if (this.lastDetectorHint != null && timeMillis - this.lastDetectorHintAtMs >= 2000) {
            this.lastDetectorHint = null;
        }
        if (this._hudModel.getValue().getDetectorHintClassification() != this.lastDetectorHint) {
            updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FusionAICameraViewModel.updateDetectorHint$lambda$0(this.f$0, (FusionAICameraHUDModel) obj);
                }
            });
        }
    }

    static final FusionAICameraHUDModel updateDetectorHint$lambda$0(FusionAICameraViewModel fusionAICameraViewModel, FusionAICameraHUDModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FusionAICameraHUDModel.copy$default(it, false, false, null, null, fusionAICameraViewModel.lastDetectorHint, null, null, null, null, null, null, null, null, 8175, null);
    }

    private final void clearDetectorHint() {
        this.lastDetectorHint = null;
        this.lastDetectorHintAtMs = 0L;
        if (this._hudModel.getValue().getDetectorHintClassification() != null) {
            updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FusionAICameraViewModel.clearDetectorHint$lambda$0((FusionAICameraHUDModel) obj);
                }
            });
        }
    }

    static final FusionAICameraHUDModel clearDetectorHint$lambda$0(FusionAICameraHUDModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FusionAICameraHUDModel.copy$default(it, false, false, null, null, null, null, null, null, null, null, null, null, null, 8175, null);
    }

    private final PhotoPredictionClassification vehicleInfoClassification(OmniTagPredictionResult omniTagPredictionResult, OmniTagFramePrediction top, PhotoPredictionClassification topClassification) {
        if ((top != null ? top.getRelevancy() : null) == PredictionRelevancy.False) {
            return null;
        }
        if ((top != null ? top.getTask() : null) == PredictionTask.Location && topClassification != null && topClassification != PhotoPredictionClassification.Other) {
            return null;
        }
        PhotoPredictionClassification photoPredictionClassificationDetectorHintClassification = omniTagPredictionResult.detectorHintClassification();
        if (photoPredictionClassificationDetectorHintClassification == PhotoPredictionClassification.FuelGauge || photoPredictionClassificationDetectorHintClassification == PhotoPredictionClassification.OdometerAndFuelGauge || (photoPredictionClassificationDetectorHintClassification == PhotoPredictionClassification.Odometer && topClassification != PhotoPredictionClassification.OdometerAndVin)) {
            return photoPredictionClassificationDetectorHintClassification;
        }
        return null;
    }

    private final void onPhotoClassifiedStreak(OmniTagPredictionResult omniTagPredictionResult, Object image) {
        PhotoPredictionClassification photoPredictionClassification;
        DistancePosition distancePosition;
        ArrayList arrayListEmptyList;
        List<VehiclePanel> vehiclePanels;
        OmniTagFramePrediction omniTagFramePredictionSelectTopPrediction = PhotoClassificationUtil.INSTANCE.selectTopPrediction(omniTagPredictionResult);
        PhotoPredictionClassification photoPredictionClassification2 = null;
        if (omniTagFramePredictionSelectTopPrediction != null) {
            OmniTagFramePrediction omniTagFramePrediction = omniTagFramePredictionSelectTopPrediction.getRelevancy() != PredictionRelevancy.False ? omniTagFramePredictionSelectTopPrediction : null;
            if (omniTagFramePrediction != null) {
                photoPredictionClassification2 = omniTagFramePrediction.getPhotoPredictionClassification();
            }
        }
        PhotoPredictionClassification photoPredictionClassificationVehicleInfoClassification = vehicleInfoClassification(omniTagPredictionResult, omniTagFramePredictionSelectTopPrediction, photoPredictionClassification2);
        if (photoPredictionClassificationVehicleInfoClassification == null) {
            if (photoPredictionClassification2 == null) {
                photoPredictionClassification2 = PhotoPredictionClassification.Other;
            }
            photoPredictionClassification = photoPredictionClassification2;
        } else {
            photoPredictionClassification = photoPredictionClassificationVehicleInfoClassification;
        }
        if (CollectionsKt.lastOrNull((List) this.classificationHistory) != photoPredictionClassification) {
            this.classificationHistory.clear();
        }
        this.classificationHistory.add(photoPredictionClassification);
        if (FusionAICameraViewModelKt.getZoomClassifications().contains(photoPredictionClassification)) {
            distancePosition = DistancePosition.TooClose;
        } else {
            distancePosition = photoPredictionClassification == PhotoPredictionClassification.FullView ? DistancePosition.TooFar : DistancePosition.Good;
        }
        final DistancePosition distancePosition2 = distancePosition;
        if (this.classificationHistory.size() < 3) {
            updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FusionAICameraViewModel.onPhotoClassifiedStreak$lambda$1(distancePosition2, (FusionAICameraHUDModel) obj);
                }
            });
            return;
        }
        this.classificationHistory.clear();
        float probability = omniTagFramePredictionSelectTopPrediction != null ? omniTagFramePredictionSelectTopPrediction.getProbability() : 0.0f;
        if (omniTagFramePredictionSelectTopPrediction == null || (vehiclePanels = omniTagFramePredictionSelectTopPrediction.getVehiclePanels()) == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            List<VehiclePanel> list = vehiclePanels;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((VehiclePanel) it.next()).name());
            }
            arrayListEmptyList = arrayList;
        }
        processStabilizerPipelineResult(new StabilizerPipelineResult.Stabilized(photoPredictionClassification, probability, arrayListEmptyList, distancePosition2, photoPredictionClassification == PhotoPredictionClassification.OdometerAndFuelGauge || photoPredictionClassification == PhotoPredictionClassification.OdometerAndVin), image);
    }

    static final FusionAICameraHUDModel onPhotoClassifiedStreak$lambda$1(DistancePosition distancePosition, FusionAICameraHUDModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FusionAICameraHUDModel.copy$default(it, false, false, null, null, null, null, null, null, null, null, distancePosition, null, null, 7167, null);
    }

    private final void onPhotoClassifiedInternal(OmniTagPredictionResult omniTagPredictionResult, Object image) {
        StabilizerPipelineResult stabilizerPipelineResultRunLocationStabilizerPipeline = runLocationStabilizerPipeline(omniTagPredictionResult);
        StabilizerPipelineResult stabilizerPipelineResultRunInteriorPanelStabilizerPipeline = runInteriorPanelStabilizerPipeline(omniTagPredictionResult);
        StabilizerPipelineResult stabilizerPipelineResultRunExteriorPanelStabilizerPipeline = runExteriorPanelStabilizerPipeline(omniTagPredictionResult);
        StabilizerPipelineResult stabilizerPipelineResultRunVehicleInfoStabilizerPipeline = runVehicleInfoStabilizerPipeline(omniTagPredictionResult);
        this._predictionState.setValue(buildPredictionState(omniTagPredictionResult, stabilizerPipelineResultRunLocationStabilizerPipeline, stabilizerPipelineResultRunInteriorPanelStabilizerPipeline, stabilizerPipelineResultRunExteriorPanelStabilizerPipeline, stabilizerPipelineResultRunVehicleInfoStabilizerPipeline));
        processStabilizerPipelineResult(selectWinningPipelineResult(stabilizerPipelineResultRunLocationStabilizerPipeline, stabilizerPipelineResultRunInteriorPanelStabilizerPipeline, stabilizerPipelineResultRunExteriorPanelStabilizerPipeline, stabilizerPipelineResultRunVehicleInfoStabilizerPipeline), image);
    }

    private final StabilizerPipelineResult runLocationStabilizerPipeline(OmniTagPredictionResult omniTagPredictionResult) {
        getLocationStabilizerPipeline().prepare(omniTagPredictionResult);
        StabilizerPipelineResult stabilizerPipelineResultStep = getLocationStabilizerPipeline().step();
        if (!(stabilizerPipelineResultStep instanceof StabilizerPipelineResult.Stabilized)) {
            return stabilizerPipelineResultStep;
        }
        StabilizerPipelineResult.Stabilized stabilized = (StabilizerPipelineResult.Stabilized) stabilizerPipelineResultStep;
        return new StabilizerPipelineResult.Stabilized(stabilized.getClassification(), stabilized.getConfidence(), stabilized.getVisiblePanels(), null, false, 16, null);
    }

    private final StabilizerPipelineResult runInteriorPanelStabilizerPipeline(OmniTagPredictionResult omniTagPredictionResult) {
        getInteriorPanelStabilizerPipeline().prepare(omniTagPredictionResult);
        return getInteriorPanelStabilizerPipeline().step();
    }

    private final StabilizerPipelineResult runExteriorPanelStabilizerPipeline(OmniTagPredictionResult omniTagPredictionResult) {
        getExteriorPanelStabilizerPipeline().prepare(omniTagPredictionResult);
        return getExteriorPanelStabilizerPipeline().step();
    }

    private final StabilizerPipelineResult runVehicleInfoStabilizerPipeline(OmniTagPredictionResult omniTagPredictionResult) {
        getVehicleInfoStabilizerPipeline().prepare(omniTagPredictionResult);
        StabilizerPipelineResult stabilizerPipelineResultStep = getVehicleInfoStabilizerPipeline().step();
        if (!(stabilizerPipelineResultStep instanceof StabilizerPipelineResult.Stabilized)) {
            return stabilizerPipelineResultStep;
        }
        StabilizerPipelineResult.Stabilized stabilized = (StabilizerPipelineResult.Stabilized) stabilizerPipelineResultStep;
        return new StabilizerPipelineResult.Stabilized(stabilized.getClassification(), stabilized.getConfidence(), null, null, stabilized.getClassification() == PhotoPredictionClassification.OdometerAndFuelGauge || stabilized.getClassification() == PhotoPredictionClassification.OdometerAndVin, 12, null);
    }

    private final void processStabilizerPipelineResult(StabilizerPipelineResult result, Object image) {
        if (result instanceof StabilizerPipelineResult.Stabilized) {
            StabilizerPipelineResult.Stabilized stabilized = (StabilizerPipelineResult.Stabilized) result;
            final PhotoClassificationResult photoClassificationResultCopy$default = PhotoClassificationResult.copy$default(PhotoClassificationResult.INSTANCE.fromStabilizedPipelineResult$fusionai(stabilized), null, 0.0f, null, image, 7, null);
            DistancePosition distancePositionCalculateDistance = calculateDistance(stabilized);
            boolean z = stabilized.getClassification() == PhotoPredictionClassification.Document;
            if (stabilized.isMultiPredictionPending()) {
                MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
                while (true) {
                    FusionAICameraModel value = mutableStateFlow.getValue();
                    PhotoClassificationResult photoClassificationResult = photoClassificationResultCopy$default;
                    if (mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, false, false, photoClassificationResultCopy$default, 4194303, null))) {
                        return;
                    } else {
                        photoClassificationResultCopy$default = photoClassificationResult;
                    }
                }
            } else if (stabilized.getClassification().isVehicleClassification() || z) {
                updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FusionAICameraViewModel.processStabilizerPipelineResult$lambda$1(photoClassificationResultCopy$default, (FusionAICameraHUDModel) obj);
                    }
                });
                applyClassification(photoClassificationResultCopy$default, stabilized, distancePositionCalculateDistance);
            } else {
                resetClassification(distancePositionCalculateDistance);
            }
        } else {
            if (result instanceof StabilizerPipelineResult.CoarseUpdate) {
                final PhotoPredictionClassification classification = ((StabilizerPipelineResult.CoarseUpdate) result).getClassification();
                if (classification != null) {
                    updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FusionAICameraViewModel.processStabilizerPipelineResult$lambda$2$0(classification, (FusionAICameraHUDModel) obj);
                        }
                    });
                    return;
                }
                return;
            }
            if (result instanceof StabilizerPipelineResult.Clear) {
                resetClassification(((StabilizerPipelineResult.Clear) result).getDistancePosition());
            } else if (!Intrinsics.areEqual(result, StabilizerPipelineResult.Hold.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    static final FusionAICameraHUDModel processStabilizerPipelineResult$lambda$1(PhotoClassificationResult photoClassificationResult, FusionAICameraHUDModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FusionAICameraHUDModel.copy$default(it, false, false, null, photoClassificationResult.getClassification(), null, null, null, null, null, null, null, null, null, 8183, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FusionAICameraHUDModel processStabilizerPipelineResult$lambda$2$0(PhotoPredictionClassification photoPredictionClassification, FusionAICameraHUDModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FusionAICameraHUDModel.copy$default(it, false, false, photoPredictionClassification, null, null, null, null, null, null, null, null, null, null, 8187, null);
    }

    private final DistancePosition calculateDistance(StabilizerPipelineResult.Stabilized result) {
        DistancePosition distancePosition = result.getDistancePosition();
        if (distancePosition != null) {
            return distancePosition;
        }
        if (FusionAICameraViewModelKt.getZoomClassifications().contains(result.getClassification())) {
            return DistancePosition.TooClose;
        }
        return result.getClassification() == PhotoPredictionClassification.FullView ? DistancePosition.TooFar : DistancePosition.Good;
    }

    private final void applyClassification(PhotoClassificationResult photoClassificationResult, final StabilizerPipelineResult.Stabilized result, final DistancePosition distancePosition) {
        PhotoPredictionClassification classification;
        Tracer tracerX = TracerKt.getTracerX();
        if (!BuildConfigKt.getBuildConfig().isProd()) {
            tracerX.traceDebug("Apply classification, result = " + photoClassificationResult.getClassification().getPredictionLabel() + ", confidence = " + photoClassificationResult.getPrediction(), Profile.DEFAULT_PROFILE_NAME);
        }
        int i = WhenMappings.$EnumSwitchMapping$1[photoClassificationResult.getClassification().ordinal()];
        boolean zCanApplyOdometerAndFuelClassification = true;
        if (i == 1) {
            zCanApplyOdometerAndFuelClassification = canApplyOdometerAndFuelClassification(photoClassificationResult);
        } else if (i == 3) {
            zCanApplyOdometerAndFuelClassification = canApplyOdometerClassification(photoClassificationResult);
        } else if (i == 4) {
            zCanApplyOdometerAndFuelClassification = canApplyFuelClassification(photoClassificationResult);
        }
        if (this._model.getValue().resolveDataDetectorClassifications(result.getClassification(), this._hudModel.getValue()).isEmpty() && this._model.getValue().resolveDataDetectorClassifications(this._hudModel.getValue().getDetectorHintClassification(), this._hudModel.getValue()).isEmpty()) {
            clearDataDetectorStateAndOverlay();
        } else {
            clearPendingDetectorPhotoClassification();
        }
        if (!zCanApplyOdometerAndFuelClassification) {
            Tracer tracerX2 = TracerKt.getTracerX();
            if (BuildConfigKt.getBuildConfig().isProd()) {
                return;
            }
            tracerX2.traceDebug("Classification is not allowed.", Profile.DEFAULT_PROFILE_NAME);
            return;
        }
        this._photoClassificationResult.setValue(photoClassificationResult);
        Tracer tracerX3 = TracerKt.getTracerX();
        if (!BuildConfigKt.getBuildConfig().isProd()) {
            PhotoClassificationResult value = this._photoClassificationResult.getValue();
            tracerX3.traceDebug("Set active photo classification to " + ((value == null || (classification = value.getClassification()) == null) ? null : classification.getPredictionLabel()), Profile.DEFAULT_PROFILE_NAME);
        }
        updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewModel.applyClassification$lambda$3(result, distancePosition, (FusionAICameraHUDModel) obj);
            }
        });
    }

    static final FusionAICameraHUDModel applyClassification$lambda$3(StabilizerPipelineResult.Stabilized stabilized, DistancePosition distancePosition, FusionAICameraHUDModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FusionAICameraHUDModel.copy$default(it, false, false, stabilized.getClassification(), null, null, null, null, null, null, null, distancePosition, null, null, 7163, null);
    }

    private final boolean canApplyOdometerClassification(PhotoClassificationResult photoClassificationResult) {
        Map<AttachmentClassificationType, DataDetectorResult> detectorResults;
        Set<Map.Entry<AttachmentClassificationType, DataDetectorResult>> setEntrySet;
        Object next;
        DataDetectorResult dataDetectorResult;
        boolean z = photoClassificationResult.getClassification() == PhotoPredictionClassification.Odometer;
        FusionAIDetectedData fusionAIDetectedData = this.detectedDataAll;
        Object data = null;
        if (fusionAIDetectedData != null && (detectorResults = fusionAIDetectedData.getDetectorResults()) != null && (setEntrySet = detectorResults.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((DataDetectorResult) ((Map.Entry) next).getValue()).getKind() != DetectorKind.ODOMETER);
            Map.Entry entry = (Map.Entry) next;
            if (entry != null && (dataDetectorResult = (DataDetectorResult) entry.getValue()) != null) {
                data = dataDetectorResult.getData();
            }
        }
        return z && !(requiresDetectorData(DetectorKind.ODOMETER) && data == null);
    }

    private final boolean canApplyFuelClassification(PhotoClassificationResult photoClassificationResult) {
        Map<AttachmentClassificationType, DataDetectorResult> detectorResults;
        Set<Map.Entry<AttachmentClassificationType, DataDetectorResult>> setEntrySet;
        Object next;
        DataDetectorResult dataDetectorResult;
        boolean z = photoClassificationResult.getClassification() == PhotoPredictionClassification.FuelGauge;
        FusionAIDetectedData fusionAIDetectedData = this.detectedDataAll;
        Object data = null;
        if (fusionAIDetectedData != null && (detectorResults = fusionAIDetectedData.getDetectorResults()) != null && (setEntrySet = detectorResults.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((DataDetectorResult) ((Map.Entry) next).getValue()).getKind() != DetectorKind.FUEL);
            Map.Entry entry = (Map.Entry) next;
            if (entry != null && (dataDetectorResult = (DataDetectorResult) entry.getValue()) != null) {
                data = dataDetectorResult.getData();
            }
        }
        return z && !(requiresDetectorData(DetectorKind.FUEL) && data == null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    private final boolean canApplyOdometerAndFuelClassification(PhotoClassificationResult photoClassificationResult) {
        Object data;
        Map<AttachmentClassificationType, DataDetectorResult> detectorResults;
        Set<Map.Entry<AttachmentClassificationType, DataDetectorResult>> setEntrySet;
        Object next;
        DataDetectorResult dataDetectorResult;
        Map<AttachmentClassificationType, DataDetectorResult> detectorResults2;
        Set<Map.Entry<AttachmentClassificationType, DataDetectorResult>> setEntrySet2;
        Object next2;
        DataDetectorResult dataDetectorResult2;
        boolean z = photoClassificationResult.getClassification() == PhotoPredictionClassification.OdometerAndFuelGauge;
        FusionAIDetectedData fusionAIDetectedData = this.detectedDataAll;
        Object data2 = null;
        if (fusionAIDetectedData == null || (detectorResults2 = fusionAIDetectedData.getDetectorResults()) == null || (setEntrySet2 = detectorResults2.entrySet()) == null) {
            data = null;
        } else {
            Iterator<T> it = setEntrySet2.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (((DataDetectorResult) ((Map.Entry) next2).getValue()).getKind() != DetectorKind.ODOMETER);
            Map.Entry entry = (Map.Entry) next2;
            if (entry == null || (dataDetectorResult2 = (DataDetectorResult) entry.getValue()) == null) {
                data = null;
            } else {
                data = dataDetectorResult2.getData();
            }
        }
        FusionAIDetectedData fusionAIDetectedData2 = this.detectedDataAll;
        if (fusionAIDetectedData2 != null && (detectorResults = fusionAIDetectedData2.getDetectorResults()) != null && (setEntrySet = detectorResults.entrySet()) != null) {
            Iterator<T> it2 = setEntrySet.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((DataDetectorResult) ((Map.Entry) next).getValue()).getKind() != DetectorKind.FUEL);
            Map.Entry entry2 = (Map.Entry) next;
            if (entry2 != null && (dataDetectorResult = (DataDetectorResult) entry2.getValue()) != null) {
                data2 = dataDetectorResult.getData();
            }
        }
        return z && !((requiresDetectorData(DetectorKind.FUEL) && data2 == null) || (requiresDetectorData(DetectorKind.ODOMETER) && data == null));
    }

    private final boolean requiresDetectorData(DetectorKind kind) {
        DetectionEligibility detectionEligibility = DetectionEligibility.INSTANCE;
        Function0<Vehicle> function0 = this.detectionVehicleProvider;
        return detectionEligibility.isEligible(kind, function0 != null ? function0.invoke() : null);
    }

    private final void resetClassification(final DistancePosition distancePosition) {
        this._photoClassificationResult.setValue(null);
        boolean zIsEmpty = this._model.getValue().resolveDataDetectorClassifications(this._hudModel.getValue().getDetectorHintClassification(), this._hudModel.getValue()).isEmpty();
        clearPendingDetectorPhotoClassification();
        if (zIsEmpty) {
            clearDataDetectorStateAndOverlay();
        }
        updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewModel.resetClassification$lambda$0(distancePosition, (FusionAICameraHUDModel) obj);
            }
        });
    }

    static final FusionAICameraHUDModel resetClassification$lambda$0(DistancePosition distancePosition, FusionAICameraHUDModel hud) {
        Intrinsics.checkNotNullParameter(hud, "hud");
        return FusionAICameraHUDModel.copy$default(hud, false, false, PhotoPredictionClassification.Other, null, null, null, null, null, null, null, distancePosition == null ? hud.getDistancePosition() : distancePosition, null, null, 7155, null);
    }

    private final PredictionState buildPredictionState(OmniTagPredictionResult omniTagPredictionResult, StabilizerPipelineResult locationResult, StabilizerPipelineResult interiorResult, StabilizerPipelineResult exteriorResult, StabilizerPipelineResult vehicleInfoResult) {
        Object next;
        StabilizerPipelineResult.Stabilized stabilized = locationResult instanceof StabilizerPipelineResult.Stabilized ? (StabilizerPipelineResult.Stabilized) locationResult : null;
        StabilizerPipelineResult.Stabilized stabilized2 = interiorResult instanceof StabilizerPipelineResult.Stabilized ? (StabilizerPipelineResult.Stabilized) interiorResult : null;
        StabilizerPipelineResult.Stabilized stabilized3 = exteriorResult instanceof StabilizerPipelineResult.Stabilized ? (StabilizerPipelineResult.Stabilized) exteriorResult : null;
        StabilizerPipelineResult.Stabilized stabilized4 = vehicleInfoResult instanceof StabilizerPipelineResult.Stabilized ? (StabilizerPipelineResult.Stabilized) vehicleInfoResult : null;
        Iterator<T> it = omniTagPredictionResult.getHeads().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((OmniTagFramePrediction) next).getTask() != PredictionTask.VehicleInfo);
        return new PredictionState(stabilized != null ? stabilized.getClassification() : null, stabilized != null ? stabilized.getConfidence() : 0.0f, stabilized4 != null ? stabilized4.getClassification() : null, stabilized4 != null ? stabilized4.getConfidence() : 0.0f, stabilized3 != null ? stabilized3.getClassification() : null, stabilized3 != null ? stabilized3.getConfidence() : 0.0f, stabilized2 != null ? stabilized2.getClassification() : null, stabilized2 != null ? stabilized2.getConfidence() : 0.0f, ((OmniTagFramePrediction) next) != null ? omniTagPredictionResult.predictsFuel() : false, this.predictionClassificationStabilizer.getDisplayedCategory());
    }

    private final StabilizerPipelineResult selectWinningPipelineResult(StabilizerPipelineResult locationResult, StabilizerPipelineResult interiorResult, StabilizerPipelineResult exteriorResult, StabilizerPipelineResult vehicleInfoResult) {
        boolean z;
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to(FirebaseAnalytics.Param.LOCATION, locationResult), TuplesKt.to("interior", interiorResult), TuplesKt.to("exterior", exteriorResult), TuplesKt.to("vehicle_info", vehicleInfoResult));
        ArrayList arrayList = new ArrayList();
        Iterator it = mapMapOf.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            StabilizerPipelineResult stabilizerPipelineResult = (StabilizerPipelineResult) entry.getValue();
            StabilizerPipelineResult.Stabilized stabilized = stabilizerPipelineResult instanceof StabilizerPipelineResult.Stabilized ? (StabilizerPipelineResult.Stabilized) stabilizerPipelineResult : null;
            Pair pair = stabilized != null ? TuplesKt.to(str, Float.valueOf(stabilized.getConfidence())) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        String strStep = this.predictionClassificationStabilizer.step(arrayList, false);
        Collection collectionValues = mapMapOf.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it2 = collectionValues.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                }
                if (!(((StabilizerPipelineResult) it2.next()) instanceof StabilizerPipelineResult.Clear)) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (!z) {
            this.allClearStreak = 0;
        }
        if (strStep != null) {
            StabilizerPipelineResult stabilizerPipelineResult2 = (StabilizerPipelineResult) mapMapOf.get(strStep);
            return stabilizerPipelineResult2 instanceof StabilizerPipelineResult.Stabilized ? stabilizerPipelineResult2 : StabilizerPipelineResult.Hold.INSTANCE;
        }
        Collection collectionValues2 = mapMapOf.values();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionValues2) {
            if (obj instanceof StabilizerPipelineResult.CoarseUpdate) {
                arrayList2.add(obj);
            }
        }
        StabilizerPipelineResult.CoarseUpdate coarseUpdate = (StabilizerPipelineResult.CoarseUpdate) CollectionsKt.firstOrNull((List) arrayList2);
        if (coarseUpdate != null) {
            return coarseUpdate;
        }
        if (z) {
            this.allClearStreak++;
            if (this.allClearStreak < (Intrinsics.areEqual(this.predictionClassificationStabilizer.getDisplayedCategory(), FirebaseAnalytics.Param.LOCATION) ? 6 : 2)) {
                return StabilizerPipelineResult.Hold.INSTANCE;
            }
            this.allClearStreak = 0;
            this.predictionClassificationStabilizer.reset();
            return new StabilizerPipelineResult.Clear(null, 1, null);
        }
        return StabilizerPipelineResult.Hold.INSTANCE;
    }

    public final void onOutputUrlChanged(String url) {
        String url2 = url;
        Intrinsics.checkNotNullParameter(url2, "url");
        TracerKt.getTracerX().traceDebug("Video camera output url is " + url2, "FusionAI");
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        while (true) {
            FusionAICameraModel value = mutableStateFlow.getValue();
            if (mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, false, false, false, false, null, null, null, url2, null, null, null, null, null, false, null, false, false, false, null, 8386559, null))) {
                return;
            } else {
                url2 = url;
            }
        }
    }

    public final void onRecordStart() {
        FusionAICameraModel value;
        LocalDateTime localDateTimeNow = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, true, false, false, false, localDateTimeNow, null, "00:00", null, null, null, null, null, null, false, null, false, false, false, null, 8387311, null)));
        Job job = this.timerJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timerJob = BuildersKt__Builders_commonKt.launch$default(this.timerScope, null, null, new C08692(localDateTimeNow, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$onRecordStart$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAICameraViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$onRecordStart$2", f = "FusionAICameraViewModel.kt", i = {0, 0, 0, 0, 0}, l = {1369}, m = "invokeSuspend", n = {"now", RemoteConfigConstants.RequestFieldKey.TIME_ZONE, "minutes", "seconds", "duration"}, nl = {1371}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"}, v = 2)
    static final class C08692 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocalDateTime $startTime;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08692(LocalDateTime localDateTime, Continuation<? super C08692> continuation) {
            super(2, continuation);
            this.$startTime = localDateTime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAICameraViewModel.this.new C08692(this.$startTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08692) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            ResultKt.throwOnFailure(obj);
            while (((FusionAICameraModel) FusionAICameraViewModel.this._model.getValue()).isRecording()) {
                LocalDateTime localDateTimeNow = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
                TimeZone timeZoneCurrentSystemDefault = TimeZone.INSTANCE.currentSystemDefault();
                long jM13515minusUwyO8pc = TimeZoneKt__TimeZoneJvmKt.toInstant$default(localDateTimeNow, timeZoneCurrentSystemDefault, (OverloadMarker) null, 2, (Object) null).m13515minusUwyO8pc(TimeZoneKt__TimeZoneJvmKt.toInstant$default(this.$startTime, timeZoneCurrentSystemDefault, (OverloadMarker) null, 2, (Object) null));
                String strPadStart = FusionAICameraViewModelKt.padStart(Duration.m13423getInWholeMinutesimpl(jM13515minusUwyO8pc), 2);
                String strPadStart2 = FusionAICameraViewModelKt.padStart(Duration.m13425getInWholeSecondsimpl(jM13515minusUwyO8pc), 2);
                MutableStateFlow mutableStateFlow = FusionAICameraViewModel.this._model;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default((FusionAICameraModel) value, null, null, null, null, false, false, false, false, null, null, strPadStart + ServerSentEventKt.COLON + strPadStart2, null, null, null, null, null, null, false, null, false, false, false, null, 8387583, null)));
                Duration.Companion companion = Duration.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(localDateTimeNow);
                this.L$1 = SpillingKt.nullOutSpilledVariable(timeZoneCurrentSystemDefault);
                this.L$2 = SpillingKt.nullOutSpilledVariable(strPadStart);
                this.L$3 = SpillingKt.nullOutSpilledVariable(strPadStart2);
                this.J$0 = jM13515minusUwyO8pc;
                this.label = 1;
                if (DelayKt.m13559delayVtjQ1oo(DurationKt.toDuration(1000, DurationUnit.MILLISECONDS), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void onRecordStop() {
        String str;
        FusionAICameraModel value;
        Job job = this.timerJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        LocalDateTime localDateTimeNow = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
        LocalDateTime recordStartTime = this._model.getValue().getRecordStartTime();
        TimeZone timeZoneCurrentSystemDefault = TimeZone.INSTANCE.currentSystemDefault();
        if (recordStartTime != null) {
            long jM13515minusUwyO8pc = TimeZoneKt__TimeZoneJvmKt.toInstant$default(localDateTimeNow, timeZoneCurrentSystemDefault, (OverloadMarker) null, 2, (Object) null).m13515minusUwyO8pc(TimeZoneKt__TimeZoneJvmKt.toInstant$default(recordStartTime, timeZoneCurrentSystemDefault, (OverloadMarker) null, 2, (Object) null));
            str = FusionAICameraViewModelKt.padStart(Duration.m13423getInWholeMinutesimpl(jM13515minusUwyO8pc), 2) + ServerSentEventKt.COLON + FusionAICameraViewModelKt.padStart(Duration.m13425getInWholeSecondsimpl(jM13515minusUwyO8pc), 2);
        } else {
            str = "00:00";
        }
        String str2 = str;
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, false, false, false, false, null, localDateTimeNow, str2, null, null, null, null, null, null, false, null, false, false, false, null, 8387055, null)));
    }

    public final void setIsDetecting(boolean isDetecting) {
        FusionAICameraModel value;
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, false, false, isDetecting, false, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, 8388543, null)));
    }

    public final void setIsPreviewing(boolean isPreviewing) {
        FusionAICameraModel value;
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, false, isPreviewing, false, false, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, 8388575, null)));
    }

    public final void setIsRecording(boolean isRecording) {
        FusionAICameraModel value;
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, isRecording, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, 8388591, null)));
    }

    public final void setRecordEnabled(boolean isEnabled) {
        FusionAICameraModel value;
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, false, false, false, isEnabled, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, 8388479, null)));
    }

    public final void clearLastClassificationResult() {
        this._photoClassificationResult.setValue(null);
    }

    public final Object addCapturedPhotoThumbnail(byte[] bArr, Continuation<? super Unit> continuation) {
        FusionAICameraModel value;
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, false, false, false, false, null, null, null, null, null, null, null, bArr, null, false, null, false, false, false, null, 8355839, null)));
        return Unit.INSTANCE;
    }

    public final void setLastCapturedThumbnailState(String guid, byte[] thumbnail) {
        FusionAICameraModel value;
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, null, null, null, null, false, false, false, false, null, null, null, null, null, null, guid, thumbnail, null, false, null, false, false, false, null, 8339455, null)));
    }

    public static /* synthetic */ void replaceSessionCapturedPhotoGuid$default(FusionAICameraViewModel fusionAICameraViewModel, String str, String str2, byte[] bArr, int i, Object obj) {
        if ((i & 4) != 0) {
            bArr = null;
        }
        fusionAICameraViewModel.replaceSessionCapturedPhotoGuid(str, str2, bArr);
    }

    public final void replaceSessionCapturedPhotoGuid(String previousGuid, String newGuid, byte[] thumbnail) {
        FusionAICameraModel value;
        FusionAICameraModel fusionAICameraModel;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(newGuid, "newGuid");
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
            fusionAICameraModel = value;
            List<String> sessionCapturedImageGuids = fusionAICameraModel.getSessionCapturedImageGuids();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sessionCapturedImageGuids, 10));
            for (String str : sessionCapturedImageGuids) {
                if (Intrinsics.areEqual(str, previousGuid)) {
                    str = newGuid;
                }
                arrayList.add(str);
            }
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(fusionAICameraModel, null, null, null, null, false, false, false, false, null, null, null, null, null, arrayList, newGuid, thumbnail == null ? fusionAICameraModel.getLastCapturedImageThumbnail() : thumbnail, Intrinsics.areEqual(fusionAICameraModel.getLatestSessionCapturedImageGuid(), previousGuid) ? newGuid : fusionAICameraModel.getLatestSessionCapturedImageGuid(), false, null, false, false, false, null, 8265727, null)));
    }

    public final Object addCapturedPhoto(final AttachmentClassificationType attachmentClassificationType, String str, Continuation<? super Unit> continuation) {
        FusionAICameraModel value;
        FusionAICameraModel fusionAICameraModel;
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
            fusionAICameraModel = value;
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(fusionAICameraModel, null, null, null, null, false, false, false, false, null, null, null, null, null, CollectionsKt.plus((Collection<? extends String>) fusionAICameraModel.getSessionCapturedImageGuids(), str), str, null, str, false, null, false, false, false, null, 8298495, null)));
        updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewModel.addCapturedPhoto$lambda$1(attachmentClassificationType, (FusionAICameraHUDModel) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final FusionAICameraHUDModel addCapturedPhoto$lambda$1(AttachmentClassificationType attachmentClassificationType, FusionAICameraHUDModel it) {
        List<AttachmentClassificationType> capturedClassifications;
        Intrinsics.checkNotNullParameter(it, "it");
        if (attachmentClassificationType != null) {
            capturedClassifications = CollectionsKt.plus((Collection<? extends AttachmentClassificationType>) it.getCapturedClassifications(), attachmentClassificationType);
        } else {
            capturedClassifications = it.getCapturedClassifications();
        }
        return FusionAICameraHUDModel.copy$default(it, false, false, null, null, null, null, null, capturedClassifications, null, null, null, null, null, 7807, null);
    }

    public final void updatePhotoCapturedState(final AttachmentClassificationType classification, final int photoCount) {
        updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewModel.updatePhotoCapturedState$lambda$0(classification, photoCount, (FusionAICameraHUDModel) obj);
            }
        });
    }

    static final FusionAICameraHUDModel updatePhotoCapturedState$lambda$0(AttachmentClassificationType attachmentClassificationType, int i, FusionAICameraHUDModel current) {
        Intrinsics.checkNotNullParameter(current, "current");
        List<ClassifiedPhotoCaptureState> photoCaptureList = current.getPhotoCaptureList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(photoCaptureList, 10));
        for (ClassifiedPhotoCaptureState classifiedPhotoCaptureStateCopy$default : photoCaptureList) {
            if (classifiedPhotoCaptureStateCopy$default.getClassificationType() == attachmentClassificationType) {
                classifiedPhotoCaptureStateCopy$default = ClassifiedPhotoCaptureState.copy$default(classifiedPhotoCaptureStateCopy$default, null, i > 0, i, 1, null);
            }
            arrayList.add(classifiedPhotoCaptureStateCopy$default);
        }
        return FusionAICameraHUDModel.copy$default(current, false, false, null, null, null, null, null, null, null, null, null, arrayList, null, 6143, null);
    }

    public final void switchToAIMode() {
        FusionAICameraModel value;
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, FusionAICameraMode.AI, null, null, null, false, false, true, false, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, 8388542, null)));
        updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewModel.switchToAIMode$lambda$1((FusionAICameraHUDModel) obj);
            }
        });
    }

    static final FusionAICameraHUDModel switchToAIMode$lambda$1(FusionAICameraHUDModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FusionAICameraHUDModel.copy$default(it, false, false, null, null, null, null, null, null, null, null, null, null, null, 8099, null);
    }

    public static /* synthetic */ void switchToManualMode$default(FusionAICameraViewModel fusionAICameraViewModel, ClassifiedPhotoCaptureState classifiedPhotoCaptureState, int i, Object obj) {
        if ((i & 1) != 0) {
            classifiedPhotoCaptureState = null;
        }
        fusionAICameraViewModel.switchToManualMode(classifiedPhotoCaptureState);
    }

    public final void switchToManualMode(final ClassifiedPhotoCaptureState activePhotoCaptureItem) {
        FusionAICameraModel value;
        AttachmentClassificationType classificationType;
        resetStabilizerPipelines();
        clearDetectorOverlayInHud();
        clearPendingDetectorPhotoClassification();
        updateHudModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraViewModel.switchToManualMode$lambda$0(activePhotoCaptureItem, (FusionAICameraHUDModel) obj);
            }
        });
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, FusionAICameraMode.MANUAL, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, 8388542, null)));
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Active Photo Capture Item: " + ((activePhotoCaptureItem == null || (classificationType = activePhotoCaptureItem.getClassificationType()) == null) ? null : classificationType.getDisplayLabel()), null, 2, null);
    }

    static final FusionAICameraHUDModel switchToManualMode$lambda$0(ClassifiedPhotoCaptureState classifiedPhotoCaptureState, FusionAICameraHUDModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FusionAICameraHUDModel.copy$default(it, false, false, null, null, null, null, classifiedPhotoCaptureState, null, null, null, null, null, null, 8115, null);
    }

    private final void resetStabilizerPipelines() {
        getLocationStabilizerPipeline().clear();
        getInteriorPanelStabilizerPipeline().clear();
        getExteriorPanelStabilizerPipeline().clear();
        getVehicleInfoStabilizerPipeline().clear();
        this.predictionClassificationStabilizer.reset();
        this.classificationHistory.clear();
        this.allClearStreak = 0;
        clearDetectorHint();
        this._predictionState.setValue(new PredictionState(null, 0.0f, null, 0.0f, null, 0.0f, null, 0.0f, false, null, 1023, null));
        this._photoClassificationResult.setValue(null);
    }

    private final void switchToVideoMode() {
        FusionAICameraModel value;
        clearPendingDetectorPhotoClassification();
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(value, FusionAICameraMode.VIDEO, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, 8388606, null)));
    }

    @Override // com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader
    public Object downloadPhoto(String str, Continuation<? super byte[]> continuation) {
        return getAttachmentService().downloadBitmap(str, false, continuation);
    }

    public final Object downloadPhotoThumbnail(String str, Continuation<? super byte[]> continuation) {
        return getAttachmentService().downloadBitmap(str, true, continuation);
    }

    public final void onPhotoDeleted(String guid) {
        FusionAICameraModel value;
        FusionAICameraModel fusionAICameraModel;
        ArrayList arrayList;
        String str;
        Intrinsics.checkNotNullParameter(guid, "guid");
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
            fusionAICameraModel = value;
            List<String> sessionCapturedImageGuids = fusionAICameraModel.getSessionCapturedImageGuids();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : sessionCapturedImageGuids) {
                if (!Intrinsics.areEqual((String) obj, guid)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
            str = (String) CollectionsKt.lastOrNull((List) arrayList);
        } while (!mutableStateFlow.compareAndSet(value, FusionAICameraModel.copy$default(fusionAICameraModel, null, null, null, null, false, false, false, false, null, null, null, null, null, arrayList, str, null, str, false, null, false, false, false, null, 8265727, null)));
    }

    public static /* synthetic */ void setIsRetakeMode$default(FusionAICameraViewModel fusionAICameraViewModel, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        fusionAICameraViewModel.setIsRetakeMode(z, str);
    }

    public final void setIsRetakeMode(boolean isRetakeMode, String retakeLabelOverride) {
        MutableStateFlow<FusionAICameraModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(FusionAICameraModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, isRetakeMode, retakeLabelOverride, false, false, false, null, 7995391, null));
    }

    private final FusionAIDetectedOverlayData mergeOverlayData(FusionAIDetectedOverlayData existing, FusionAIDetectedOverlayData incoming) {
        if (incoming == null) {
            return existing;
        }
        if (existing == null) {
            return incoming;
        }
        FusionAIDetectedBoundingBox boundingBox = incoming.getBoundingBox();
        if (boundingBox == null) {
            boundingBox = existing.getBoundingBox();
        }
        FusionAIDetectedBoundingBox fusionAIDetectedBoundingBox = boundingBox;
        String odometer = incoming.getOdometer();
        if (odometer == null) {
            odometer = existing.getOdometer();
        }
        String str = odometer;
        String fuel = incoming.getFuel();
        if (fuel == null) {
            fuel = existing.getFuel();
        }
        String str2 = fuel;
        LicensePlateData plate = incoming.getPlate();
        if (plate == null) {
            plate = existing.getPlate();
        }
        LicensePlateData licensePlateData = plate;
        String licensePlateExpirationMonth = incoming.getLicensePlateExpirationMonth();
        if (licensePlateExpirationMonth == null) {
            licensePlateExpirationMonth = existing.getLicensePlateExpirationMonth();
        }
        String str3 = licensePlateExpirationMonth;
        String licensePlateExpirationYear = incoming.getLicensePlateExpirationYear();
        if (licensePlateExpirationYear == null) {
            licensePlateExpirationYear = existing.getLicensePlateExpirationYear();
        }
        String str4 = licensePlateExpirationYear;
        List<CharacterConfidence> titleCharConfidences = incoming.getTitleCharConfidences();
        if (titleCharConfidences.isEmpty()) {
            titleCharConfidences = null;
        }
        if (titleCharConfidences == null) {
            titleCharConfidences = existing.getTitleCharConfidences();
        }
        return FusionAIDetectedOverlayData.copy$default(existing, false, fusionAIDetectedBoundingBox, licensePlateData, str3, str4, str, str2, titleCharConfidences, 1, null);
    }
}
