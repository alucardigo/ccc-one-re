package com.cccis.cccone.rfmobilex.workfilecommon.camera;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DataDetectorResult;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.EmptyPlatformDataDetectionEngineRegistry;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.PlatformDataDetectionEngineRegistry;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.fuel.FuelData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.odometer.OdometerData;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAISessionState;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.IFusionAISessionCache;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagFramePrediction;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.OmniTagPredictionResult;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIClassifiedPhotoArtifact;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIUnclassifiedPhotoArtifact;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraMode;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModelFactory;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel;
import com.cccis.cccone.rfmobilex.photos.util.PhotoCountMatcher;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModelFactory;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.analytics.WorkfilePhotoViewerAnalytics;
import com.cccis.cccone.rfmobilex.workfilecommon.photoservice.IWorkfilePhotoService;
import com.cccis.cccone.rfmobilex.workfilecommon.photoservice.PhotoServiceQualifiersKt;
import com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import com.google.firebase.messaging.Constants;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.datetime.LocalDateTime;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: WorkfileFusionAICameraViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 y2\u00020\u00012\u00020\u0002:\u0001yB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010.\u001a\u00020/H\u0094@¢\u0006\u0002\u00100J\u001c\u00101\u001a\u00020/2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000403H\u0004J\u0006\u00108\u001a\u00020/J\u000e\u00109\u001a\u00020/2\u0006\u0010:\u001a\u00020;J\u0016\u0010<\u001a\u00020/2\u0006\u0010=\u001a\u00020>H\u0086@¢\u0006\u0002\u0010?J\u0006\u0010@\u001a\u00020/J\b\u0010A\u001a\u00020/H\u0016J,\u0010B\u001a\u00020;2\b\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010=\u001a\u00020>2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010>H\u0086@¢\u0006\u0002\u0010FJ*\u0010G\u001a\u00020H2\b\u0010C\u001a\u0004\u0018\u00010D2\b\u0010I\u001a\u0004\u0018\u00010+2\u0006\u0010J\u001a\u00020KH\u0082@¢\u0006\u0002\u0010LJ\u001c\u0010M\u001a\u0004\u0018\u00010%2\b\u0010I\u001a\u0004\u0018\u00010+2\u0006\u0010N\u001a\u000205H\u0002J\u0016\u0010O\u001a\u00020H2\u0006\u0010J\u001a\u00020KH\u0082@¢\u0006\u0002\u0010PJ\u0010\u0010Q\u001a\u00020/2\u0006\u0010R\u001a\u00020HH\u0002J\u0012\u0010S\u001a\u00020/2\b\u0010T\u001a\u0004\u0018\u00010%H\u0002J\u0018\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020YH\u0002J\u0018\u0010Z\u001a\u00020V2\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020[H\u0002J\u0018\u0010\\\u001a\u00020V2\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020]H\u0002J\b\u0010^\u001a\u00020/H\u0014J\u001e\u0010_\u001a\u00020/2\u0006\u0010`\u001a\u00020a2\u0006\u0010=\u001a\u00020>H\u0096@¢\u0006\u0002\u0010bJ8\u0010c\u001a\u00020H2\b\u0010d\u001a\u0004\u0018\u00010>2\u0006\u0010e\u001a\u00020+2\b\u0010f\u001a\u0004\u0018\u00010;2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020;0hH\u0082@¢\u0006\u0002\u0010iJ\u000e\u0010j\u001a\u00020/H\u0096@¢\u0006\u0002\u00100J\u0014\u0010k\u001a\u00020/2\f\u0010l\u001a\b\u0012\u0004\u0012\u00020H0hJ\u000e\u0010m\u001a\b\u0012\u0004\u0012\u00020K0hH\u0014J\u000e\u0010n\u001a\b\u0012\u0004\u0012\u00020o0hH\u0014J\u0016\u0010p\u001a\u00020/2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020K0hH\u0014J\u0016\u0010r\u001a\u00020/2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020o0hH\u0014J\u0010\u0010t\u001a\u0004\u0018\u00010>H\u0096@¢\u0006\u0002\u00100J\u0016\u0010t\u001a\u00020>2\u0006\u0010:\u001a\u00020;H\u0096@¢\u0006\u0002\u0010uJ\u001d\u0010v\u001a\u00020/2\u0006\u0010:\u001a\u00020;2\u0006\u0010w\u001a\u000205H\u0000¢\u0006\u0002\bxR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0011\u001a\u00020\u00128DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b\u001f\u0010 R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020+0-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\u0002058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006z"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraViewModel;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/core/BaseFusionAIViewModel;", "Lcom/cccis/cccone/rfmobilx/feature/common/IPhotoDownloader;", "initialState", "Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraModel;", "platformDataDetectionEngineRegistry", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;", "<init>", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraModel;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "get_model", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "workfileViewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel;", "getWorkfileViewModel", "()Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel;", "workfileViewModel$delegate", "Lkotlin/Lazy;", "fusionAISessionCache", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/IFusionAISessionCache;", "cameraViewModel", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;", "getCameraViewModel", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;", "attachmentService", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "attachmentService$delegate", "workfilePhotoService", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoservice/IWorkfilePhotoService;", "lastCapturedDataDetectorResult", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;", "photoCountMatcher", "Lcom/cccis/cccone/rfmobilex/photos/util/PhotoCountMatcher;", "captureProcessingMutex", "Lkotlinx/coroutines/sync/Mutex;", "lastDetectionClassification", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "lastDetectionClassificationSet", "", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateModel", "update", "Lkotlin/Function1;", "shouldCachePhotos", "", "getShouldCachePhotos", "()Z", "onPhotoViewerDismissed", "onThumbnailTapped", "guid", "", "onDataDetectorFrame", ContentType.Image.TYPE, "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDataDetectorInactive", "onShowFusionAICamera", "onPhotoCaptured", "photoClassificationResult", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;", "thumbnailImage", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;[B[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCapturedClassifiedPhoto", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "classification", "artifact", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveDetectorResultForCapturedPhoto", "isClassifiedCapture", "handleCapturedUnclassifiedPhoto", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWorkfileAttachments", "attachment", "applyCapturedDetectorResultToVehicle", "result", "applyLicensePlateToVehicle", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "vehicle", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateData;", "applyOdometerToVehicle", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/odometer/OdometerData;", "applyFuelToVehicle", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/fuel/FuelData;", "onCleared", "onPhotoClassified", "predictionResult", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/OmniTagPredictionResult;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processAndUploadArtifactData", "byteData", "classificationType", "label", "parts", "", "([BLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDismissed", "addPhotos", "attachments", "getCurrentArtifacts", "getCurrentClassifiedArtifacts", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;", "updateArtifacts", "artifacts", "updateClassifiedArtifacts", "classifiedArtifacts", "downloadPhoto", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPhotoDeleted", "closePhotoViewer", "onPhotoDeleted$workfileCommon", "Companion", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkfileFusionAICameraViewModel extends BaseFusionAIViewModel implements IPhotoDownloader {
    private static final long CAPTURE_RESULT_MAX_AGE_MS = 1500;
    private static final Companion Companion = new Companion(null);
    private final MutableStateFlow<WorkfileFusionAICameraModel> _model;

    /* JADX INFO: renamed from: attachmentService$delegate, reason: from kotlin metadata */
    private final Lazy attachmentService;
    private final FusionAICameraViewModel cameraViewModel;
    private final Mutex captureProcessingMutex;
    private final IFusionAISessionCache fusionAISessionCache;
    private DataDetectorResult lastCapturedDataDetectorResult;
    private AttachmentClassificationType lastDetectionClassification;
    private Set<? extends AttachmentClassificationType> lastDetectionClassificationSet;
    private final StateFlow<WorkfileFusionAICameraModel> model;
    private final PhotoCountMatcher photoCountMatcher;
    private final PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry;
    private final IWorkfilePhotoService workfilePhotoService;

    /* JADX INFO: renamed from: workfileViewModel$delegate, reason: from kotlin metadata */
    private final Lazy workfileViewModel;

    /* JADX INFO: compiled from: WorkfileFusionAICameraViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$handleCapturedClassifiedPhoto$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileFusionAICameraViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel", f = "WorkfileFusionAICameraViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {415, TypedValues.CycleType.TYPE_WAVE_PHASE}, m = "handleCapturedClassifiedPhoto", n = {"photoClassificationResult", "classification", "artifact", "effectiveClassification", "preferredLabel", "generatedLabel", "classifiedPhotoArtifact", "photoClassificationResult", "classification", "artifact", "effectiveClassification", "preferredLabel", "generatedLabel"}, nl = {TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE, 433}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileFusionAICameraViewModel.this.handleCapturedClassifiedPhoto(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$handleCapturedUnclassifiedPhoto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileFusionAICameraViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel", f = "WorkfileFusionAICameraViewModel.kt", i = {0, 0}, l = {482}, m = "handleCapturedUnclassifiedPhoto", n = {"artifact", "unclassifiedPhotoArtifact"}, nl = {489}, s = {"L$0", "L$1"}, v = 2)
    static final class C09491 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C09491(Continuation<? super C09491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileFusionAICameraViewModel.this.handleCapturedUnclassifiedPhoto(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$onActivated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileFusionAICameraViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel", f = "WorkfileFusionAICameraViewModel.kt", i = {0, 1}, l = {99, 101}, m = "onActivated$suspendImpl", n = {"$this", "$this"}, nl = {101, 103}, s = {"L$0", "L$0"}, v = 2)
    static final class C09501 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09501(Continuation<? super C09501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileFusionAICameraViewModel.onActivated$suspendImpl(WorkfileFusionAICameraViewModel.this, (Continuation<? super Unit>) this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$onDataDetectorFrame$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileFusionAICameraViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel", f = "WorkfileFusionAICameraViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {209, 222}, m = "onDataDetectorFrame", n = {ContentType.Image.TYPE, "mode", "pendingPrediction", "triggerPrediction", "classification", "detectorSet", "vehicle", "multiPrediction", ContentType.Image.TYPE, "mode", "pendingPrediction", "triggerPrediction", "classification", "detectorSet", "vehicle", "multiPrediction"}, nl = {222, 208}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, v = 2)
    static final class C09511 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C09511(Continuation<? super C09511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileFusionAICameraViewModel.this.onDataDetectorFrame(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$onPhotoCaptured$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileFusionAICameraViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel", f = "WorkfileFusionAICameraViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}, l = {265, 693, 336, 341, 363, 368, 372, 373}, m = "onPhotoCaptured", n = {"photoClassificationResult", ContentType.Image.TYPE, "thumbnailImage", "it", "$i$a$-let-WorkfileFusionAICameraViewModel$onPhotoCaptured$2", "photoClassificationResult", ContentType.Image.TYPE, "thumbnailImage", "$this$withLock_u24default$iv", "$i$f$withLock", "photoClassificationResult", ContentType.Image.TYPE, "thumbnailImage", "$this$withLock_u24default$iv", "analyticClassificationLabel", "classificationType", "captureMode", "captureMultiPrediction", "artifact", "firstGuid", "firstFailure", "mappedEntry", "syntheticResult", "$i$f$withLock", "$i$a$-withLock$default-WorkfileFusionAICameraViewModel$onPhotoCaptured$3", "isClassifiedCapture", "hasPredictionClassification", "photoClassificationResult", ContentType.Image.TYPE, "thumbnailImage", "$this$withLock_u24default$iv", "analyticClassificationLabel", "classificationType", "captureMode", "captureMultiPrediction", "artifact", "firstGuid", "firstFailure", "mappedEntry", "syntheticResult", "attachment", "$i$f$withLock", "$i$a$-withLock$default-WorkfileFusionAICameraViewModel$onPhotoCaptured$3", "isClassifiedCapture", "hasPredictionClassification", "photoClassificationResult", ContentType.Image.TYPE, "thumbnailImage", "$this$withLock_u24default$iv", "analyticClassificationLabel", "classificationType", "captureMode", "captureMultiPrediction", "artifact", "$i$f$withLock", "$i$a$-withLock$default-WorkfileFusionAICameraViewModel$onPhotoCaptured$3", "isClassifiedCapture", "hasPredictionClassification", "photoClassificationResult", ContentType.Image.TYPE, "thumbnailImage", "$this$withLock_u24default$iv", "analyticClassificationLabel", "classificationType", "captureMode", "captureMultiPrediction", "artifact", "it", "$i$f$withLock", "$i$a$-withLock$default-WorkfileFusionAICameraViewModel$onPhotoCaptured$3", "isClassifiedCapture", "hasPredictionClassification", "$i$a$-also-WorkfileFusionAICameraViewModel$onPhotoCaptured$3$2", "photoClassificationResult", ContentType.Image.TYPE, "thumbnailImage", "$this$withLock_u24default$iv", "analyticClassificationLabel", "classificationType", "captureMode", "captureMultiPrediction", "artifact", "$i$f$withLock", "$i$a$-withLock$default-WorkfileFusionAICameraViewModel$onPhotoCaptured$3", "isClassifiedCapture", "hasPredictionClassification", "photoClassificationResult", ContentType.Image.TYPE, "thumbnailImage", "$this$withLock_u24default$iv", "analyticClassificationLabel", "classificationType", "captureMode", "captureMultiPrediction", "artifact", "it", "$i$f$withLock", "$i$a$-withLock$default-WorkfileFusionAICameraViewModel$onPhotoCaptured$3", "isClassifiedCapture", "hasPredictionClassification", "$i$a$-also-WorkfileFusionAICameraViewModel$onPhotoCaptured$3$3"}, nl = {266, 694, 341, 342, 367, 369, 373, 374}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$12", "L$13", "L$14", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 2)
    static final class C09521 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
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

        C09521(Continuation<? super C09521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileFusionAICameraViewModel.this.onPhotoCaptured(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$processAndUploadArtifactData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileFusionAICameraViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel", f = "WorkfileFusionAICameraViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {TypedValues.MotionType.TYPE_DRAW_PATH, 615}, m = "processAndUploadArtifactData", n = {"byteData", "classificationType", "label", "parts", "bytes", "guid", "byteData", "classificationType", "label", "parts", "bytes", "guid", "processedFullSize", "processedThumbnail"}, nl = {615, 625}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, v = 2)
    static final class C09531 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C09531(Continuation<? super C09531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileFusionAICameraViewModel.this.processAndUploadArtifactData(null, null, null, null, this);
        }
    }

    static /* synthetic */ Object downloadPhoto$suspendImpl(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, Continuation<? super byte[]> continuation) {
        return null;
    }

    @Override // com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader
    public Object downloadPhoto(String str, Continuation<? super byte[]> continuation) {
        return downloadPhoto$suspendImpl(this, str, continuation);
    }

    @Override // com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader
    public Object downloadPhoto(Continuation<? super byte[]> continuation) {
        return downloadPhoto$suspendImpl(this, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    protected boolean getShouldCachePhotos() {
        return false;
    }

    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected Object onActivated(Continuation<? super Unit> continuation) {
        return onActivated$suspendImpl(this, continuation);
    }

    public Object onDismissed(Continuation<? super Unit> continuation) throws Exception {
        return onDismissed$suspendImpl(this, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    public Object onPhotoClassified(OmniTagPredictionResult omniTagPredictionResult, byte[] bArr, Continuation<? super Unit> continuation) throws Exception {
        return onPhotoClassified$suspendImpl(this, omniTagPredictionResult, bArr, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    protected void updateArtifacts(List<FusionAIArtifact> artifacts) {
        Intrinsics.checkNotNullParameter(artifacts, "artifacts");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WorkfileFusionAICameraViewModel(WorkfileFusionAICameraModel initialState, PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry) {
        Scope rootScope;
        Object objM12054constructorimpl;
        Scope rootScope2;
        Scope rootScope3;
        Class<IWorkfilePhotoService> cls;
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(platformDataDetectionEngineRegistry, "platformDataDetectionEngineRegistry");
        this.platformDataDetectionEngineRegistry = platformDataDetectionEngineRegistry;
        MutableStateFlow<WorkfileFusionAICameraModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        StateFlow<WorkfileFusionAICameraModel> stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.model = stateFlowAsStateFlow;
        final WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.workfileViewModel = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<SharedWorkfileViewModel>() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedWorkfileViewModel invoke() {
                Scope rootScope4;
                KoinComponent koinComponent = workfileFusionAICameraViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope4 = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope4 = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope4.get(Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), qualifier2, function0);
            }
        });
        boolean z = workfileFusionAICameraViewModel instanceof KoinScopeComponent;
        if (z) {
            rootScope = ((KoinScopeComponent) workfileFusionAICameraViewModel).getScope();
        } else {
            rootScope = workfileFusionAICameraViewModel.getKoin().getScopeRegistry().getRootScope();
        }
        this.fusionAISessionCache = (IFusionAISessionCache) rootScope.get(Reflection.getOrCreateKotlinClass(IFusionAISessionCache.class), null, null);
        FusionAICameraViewModel fusionAICameraViewModel = new FusionAICameraViewModel(FusionAICameraModelFactory.createInstance$default(new FusionAICameraModelFactory(), stateFlowAsStateFlow.getValue().getAttachments(), stateFlowAsStateFlow.getValue().getSelectedAttachmentType(), initialState.getCameraMode(), false, platformDataDetectionEngineRegistry, 8, null));
        fusionAICameraViewModel.setDetectionVehicleProvider(new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileFusionAICameraViewModel.cameraViewModel$lambda$0$0(this.f$0);
            }
        });
        if (fusionAICameraViewModel.getModel().getValue().getMode() == FusionAICameraMode.MANUAL || MutableStateFlow.getValue().isChecklistPhotoCapture()) {
            fusionAICameraViewModel.switchToManualMode(fusionAICameraViewModel.getHudModel().getValue().getActiveClassifiedPhotoCaptureItem());
        }
        this.cameraViewModel = fusionAICameraViewModel;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode2 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr4 = objArr2 == true ? 1 : 0;
        final Object[] objArr5 = objArr == true ? 1 : 0;
        this.attachmentService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode2, (Function0) new Function0<IAttachmentService>() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IAttachmentService invoke() {
                Scope rootScope4;
                KoinComponent koinComponent = workfileFusionAICameraViewModel;
                Qualifier qualifier2 = objArr4;
                Function0<? extends ParametersHolder> function0 = objArr5;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope4 = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope4 = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope4.get(Reflection.getOrCreateKotlinClass(IAttachmentService.class), qualifier2, function0);
            }
        });
        try {
            Result.Companion companion = Result.INSTANCE;
            WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel2 = this;
            WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel3 = this;
            StringQualifier stringQualifierNamed = QualifierKt.named(PhotoServiceQualifiersKt.FUSION_AI_WORKFILE_PHOTO_SERVICE_QUALIFIER);
            if (workfileFusionAICameraViewModel3 instanceof KoinScopeComponent) {
                rootScope3 = ((KoinScopeComponent) workfileFusionAICameraViewModel3).getScope();
                cls = IWorkfilePhotoService.class;
            } else {
                rootScope3 = workfileFusionAICameraViewModel3.getKoin().getScopeRegistry().getRootScope();
                cls = IWorkfilePhotoService.class;
            }
            objM12054constructorimpl = Result.m12054constructorimpl((IWorkfilePhotoService) rootScope3.get(Reflection.getOrCreateKotlinClass(cls), stringQualifierNamed, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m12057exceptionOrNullimpl(objM12054constructorimpl) != null) {
            if (z) {
                rootScope2 = ((KoinScopeComponent) workfileFusionAICameraViewModel).getScope();
            } else {
                rootScope2 = workfileFusionAICameraViewModel.getKoin().getScopeRegistry().getRootScope();
            }
            objM12054constructorimpl = (IWorkfilePhotoService) rootScope2.get(Reflection.getOrCreateKotlinClass(IWorkfilePhotoService.class), null, null);
        }
        this.workfilePhotoService = (IWorkfilePhotoService) objM12054constructorimpl;
        this.photoCountMatcher = new PhotoCountMatcher();
        this.captureProcessingMutex = MutexKt.Mutex$default(false, 1, null);
        this.lastDetectionClassificationSet = SetsKt.emptySet();
    }

    public /* synthetic */ WorkfileFusionAICameraViewModel(WorkfileFusionAICameraModel workfileFusionAICameraModel, EmptyPlatformDataDetectionEngineRegistry emptyPlatformDataDetectionEngineRegistry, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workfileFusionAICameraModel, (i & 2) != 0 ? EmptyPlatformDataDetectionEngineRegistry.INSTANCE : emptyPlatformDataDetectionEngineRegistry);
    }

    protected final MutableStateFlow<WorkfileFusionAICameraModel> get_model() {
        return this._model;
    }

    public final StateFlow<WorkfileFusionAICameraModel> getModel() {
        return this.model;
    }

    protected final SharedWorkfileViewModel getWorkfileViewModel() {
        return (SharedWorkfileViewModel) this.workfileViewModel.getValue();
    }

    public final FusionAICameraViewModel getCameraViewModel() {
        return this.cameraViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Vehicle cameraViewModel$lambda$0$0(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel) {
        return workfileFusionAICameraViewModel.getWorkfileViewModel().getModel().getValue().getVehicle();
    }

    private final IAttachmentService getAttachmentService() {
        return (IAttachmentService) this.attachmentService.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r6.activate(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object onActivated$suspendImpl(com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            boolean r0 = r6 instanceof com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel.C09501
            if (r0 == 0) goto L14
            r0 = r6
            com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$onActivated$1 r0 = (com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel.C09501) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$onActivated$1 r0 = new com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$onActivated$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$0
            com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel r5 = (com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5c
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            java.lang.Object r5 = r0.L$0
            com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel r5 = (com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L41:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = super.onActivated(r0)
            if (r6 != r1) goto L4f
            goto L5b
        L4f:
            com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel r6 = r5.cameraViewModel
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.activate(r0)
            if (r6 != r1) goto L5c
        L5b:
            return r1
        L5c:
            com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel r6 = r5.cameraViewModel
            kotlinx.coroutines.flow.StateFlow r6 = r6.getModel()
            java.lang.Object r6 = r6.getValue()
            com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel r6 = (com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel) r6
            com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraMode r6 = r6.getMode()
            int[] r0 = com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r6 = r0[r6]
            if (r6 == r4) goto L92
            if (r6 == r3) goto L82
            r5 = 3
            if (r6 != r5) goto L7c
            goto La1
        L7c:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L82:
            com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService r5 = r5.getAnalyticsService()
            com.cccis.cccone.rfmobilex.fusionai.analytics.FusionPhotoCaptureAnalytics r6 = com.cccis.cccone.rfmobilex.fusionai.analytics.FusionPhotoCaptureAnalytics.INSTANCE
            com.cccis.cccone.rfmobilex.fusionai.analytics.FusionPhotoCaptureAnalyticsEvent r6 = r6.getPhotoLaunchModeManual()
            com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsEvent r6 = (com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsEvent) r6
            r5.trackEvent(r6)
            goto La1
        L92:
            com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService r5 = r5.getAnalyticsService()
            com.cccis.cccone.rfmobilex.fusionai.analytics.FusionPhotoCaptureAnalytics r6 = com.cccis.cccone.rfmobilex.fusionai.analytics.FusionPhotoCaptureAnalytics.INSTANCE
            com.cccis.cccone.rfmobilex.fusionai.analytics.FusionPhotoCaptureAnalyticsEvent r6 = r6.getPhotoLaunchModeAuto()
            com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsEvent r6 = (com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsEvent) r6
            r5.trackEvent(r6)
        La1:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel.onActivated$suspendImpl(com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    protected final void updateModel(Function1<? super WorkfileFusionAICameraModel, WorkfileFusionAICameraModel> update) {
        WorkfileFusionAICameraModel value;
        Intrinsics.checkNotNullParameter(update, "update");
        MutableStateFlow<WorkfileFusionAICameraModel> mutableStateFlow = this._model;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, update.invoke(value)));
    }

    public final void onPhotoViewerDismissed() {
        updateModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileFusionAICameraViewModel.onPhotoViewerDismissed$lambda$0((WorkfileFusionAICameraModel) obj);
            }
        });
    }

    static final WorkfileFusionAICameraModel onPhotoViewerDismissed$lambda$0(WorkfileFusionAICameraModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WorkfileFusionAICameraModel.copy$default(it, null, null, null, false, false, false, false, null, null, null, false, false, false, null, null, null, null, false, false, false, false, 2096959, null);
    }

    public final void onThumbnailTapped(String guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        List<AttachmentHeader> attachments = getWorkfileViewModel().getModel().getValue().getAttachments();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(attachments, 10)), 16));
        for (Object obj : attachments) {
            linkedHashMap.put(((AttachmentHeader) obj).getGuid(), obj);
        }
        List<String> sessionCapturedImageGuids = this.cameraViewModel.getModel().getValue().getSessionCapturedImageGuids();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = sessionCapturedImageGuids.iterator();
        while (it.hasNext()) {
            AttachmentHeader attachmentHeader = (AttachmentHeader) linkedHashMap.get((String) it.next());
            if (attachmentHeader != null) {
                arrayList.add(attachmentHeader);
            }
        }
        final ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            TracerKt.getTracerX().traceWarning("WorkfileFusionAICameraViewModel.onThumbnailTapped ignored because no valid session attachments were found");
            return;
        }
        for (Object obj2 : arrayList2) {
            if (Intrinsics.areEqual(((AttachmentHeader) obj2).getGuid(), guid)) {
                final AttachmentHeader attachmentHeader2 = (AttachmentHeader) obj2;
                updateModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return WorkfileFusionAICameraViewModel.onThumbnailTapped$lambda$3(arrayList2, attachmentHeader2, (WorkfileFusionAICameraModel) obj3);
                    }
                });
            }
        }
        obj2 = null;
        final AttachmentHeader attachmentHeader3 = (AttachmentHeader) obj2;
        updateModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return WorkfileFusionAICameraViewModel.onThumbnailTapped$lambda$3(arrayList2, attachmentHeader3, (WorkfileFusionAICameraModel) obj3);
            }
        });
    }

    static final WorkfileFusionAICameraModel onThumbnailTapped$lambda$3(List list, AttachmentHeader attachmentHeader, WorkfileFusionAICameraModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WorkfileFusionAICameraModel.copy$default(it, null, null, null, false, false, false, true, SharedWorkfilePhotoViewerModelFactory.INSTANCE.createInstance(list, attachmentHeader), null, null, false, false, false, null, null, null, null, false, false, false, false, 2096959, null);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0186  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x028d, code lost:
    
        if (r0 == r7) goto L79;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onDataDetectorFrame(byte[] r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instruction units count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel.onDataDetectorFrame(byte[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onDataDetectorInactive() {
        ITracer.traceDebug$default(TracerKt.getTracerX(), "onDataDetectorInactive: clearing overlay", null, 2, null);
        this.lastDetectionClassification = null;
        this.lastDetectionClassificationSet = SetsKt.emptySet();
        this.cameraViewModel.clearDataDetectorOverlay();
    }

    public void onShowFusionAICamera() {
        updateModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileFusionAICameraViewModel.onShowFusionAICamera$lambda$0((WorkfileFusionAICameraModel) obj);
            }
        });
    }

    static final WorkfileFusionAICameraModel onShowFusionAICamera$lambda$0(WorkfileFusionAICameraModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WorkfileFusionAICameraModel.copy$default(it, null, null, null, false, false, true, false, null, null, null, false, false, false, null, null, null, null, false, false, false, false, 2097119, null);
    }

    public static /* synthetic */ Object onPhotoCaptured$default(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, PhotoClassificationResult photoClassificationResult, byte[] bArr, byte[] bArr2, Continuation continuation, int i, Object obj) throws Exception {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPhotoCaptured");
        }
        if ((i & 4) != 0) {
            bArr2 = null;
        }
        return workfileFusionAICameraViewModel.onPhotoCaptured(photoClassificationResult, bArr, bArr2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:137:0x047e A[Catch: all -> 0x0645, TRY_LEAVE, TryCatch #2 {all -> 0x0645, blocks: (B:135:0x0478, B:137:0x047e), top: B:245:0x0478 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:157:0x056d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0579 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x033c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:87:0x036c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x020c: MOVE (r1 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:37:0x020c */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x0213: MOVE (r2 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:40:0x0212 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x0223: MOVE (r1 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:43:0x0223 */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x0215: MOVE (r17 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]), block:B:40:0x0212 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel] */
    /* JADX WARN: Type inference failed for: r1v18, types: [com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v76 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v13, types: [com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel] */
    /* JADX WARN: Type inference failed for: r6v17, types: [com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20, types: [com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r9v11, types: [int] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [int] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:157:0x056d -> B:158:0x0577). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object onPhotoCaptured(com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult r27, byte[] r28, byte[] r29, kotlin.coroutines.Continuation<? super java.lang.String> r30) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 2032
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel.onPhotoCaptured(com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult, byte[], byte[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object handleCapturedClassifiedPhoto(PhotoClassificationResult photoClassificationResult, AttachmentClassificationType attachmentClassificationType, FusionAIArtifact fusionAIArtifact, Continuation<? super AttachmentHeader> continuation) throws CCCException {
        AnonymousClass1 anonymousClass1;
        String displayLabel;
        AttachmentClassificationType attachmentClassificationType2;
        PhotoPredictionClassification classification;
        AttachmentHeader attachmentHeader;
        int iCountMatchingAttachments;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objProcessAndUploadArtifactData = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objProcessAndUploadArtifactData);
            AttachmentClassificationType attachmentClassificationType3 = attachmentClassificationType == null ? AttachmentClassificationType.Undefined : attachmentClassificationType;
            if (attachmentClassificationType3 != AttachmentClassificationType.Undefined || photoClassificationResult == null || (classification = photoClassificationResult.getClassification()) == null || (displayLabel = classification.getPredictionLabel()) == null) {
                displayLabel = attachmentClassificationType3.getDisplayLabel();
            }
            SharedWorkfileViewModel.AttachmentLabelGenerationResult attachmentLabelGenerationResultGenerateAttachmentLabel = getWorkfileViewModel().generateAttachmentLabel(attachmentClassificationType3, displayLabel, this.cameraViewModel.getModel().getValue().isRetakeMode());
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Classified photo being stored for upload.  GeneratedLabel: " + attachmentLabelGenerationResultGenerateAttachmentLabel.getLabel() + ", PreferredLabel: " + displayLabel, null, 2, null);
            if (photoClassificationResult != null) {
                final FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact = new FusionAIClassifiedPhotoArtifact(photoClassificationResult.getClassification(), photoClassificationResult.getPrediction(), fusionAIArtifact, (OmniTagFramePrediction) null, 8, (DefaultConstructorMarker) null);
                updateModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkfileFusionAICameraViewModel.handleCapturedClassifiedPhoto$lambda$0(fusionAIClassifiedPhotoArtifact, (WorkfileFusionAICameraModel) obj);
                    }
                });
                byte[] byteData = fusionAIClassifiedPhotoArtifact.getArtifact().getByteData();
                AttachmentClassificationType classificationType = attachmentLabelGenerationResultGenerateAttachmentLabel.getClassificationType();
                String label = attachmentLabelGenerationResultGenerateAttachmentLabel.getLabel();
                List<String> visiblePanels = photoClassificationResult.getVisiblePanels();
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(photoClassificationResult);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(attachmentClassificationType);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(fusionAIArtifact);
                anonymousClass2.L$3 = attachmentClassificationType3;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(displayLabel);
                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(attachmentLabelGenerationResultGenerateAttachmentLabel);
                anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(fusionAIClassifiedPhotoArtifact);
                anonymousClass2.label = 1;
                objProcessAndUploadArtifactData = processAndUploadArtifactData(byteData, classificationType, label, visiblePanels, anonymousClass2);
                if (objProcessAndUploadArtifactData != coroutine_suspended) {
                    attachmentClassificationType2 = attachmentClassificationType3;
                    attachmentHeader = (AttachmentHeader) objProcessAndUploadArtifactData;
                    this.fusionAISessionCache.addPredictionPhoto(attachmentHeader.getGuid());
                }
            } else {
                String str = displayLabel;
                byte[] byteData2 = fusionAIArtifact.getByteData();
                AttachmentClassificationType classificationType2 = attachmentLabelGenerationResultGenerateAttachmentLabel.getClassificationType();
                String label2 = attachmentLabelGenerationResultGenerateAttachmentLabel.getLabel();
                List<String> listEmptyList = CollectionsKt.emptyList();
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(photoClassificationResult);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(attachmentClassificationType);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(fusionAIArtifact);
                anonymousClass2.L$3 = attachmentClassificationType3;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(attachmentLabelGenerationResultGenerateAttachmentLabel);
                anonymousClass2.label = 2;
                objProcessAndUploadArtifactData = processAndUploadArtifactData(byteData2, classificationType2, label2, listEmptyList, anonymousClass2);
                if (objProcessAndUploadArtifactData != coroutine_suspended) {
                    attachmentClassificationType2 = attachmentClassificationType3;
                    attachmentHeader = (AttachmentHeader) objProcessAndUploadArtifactData;
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            attachmentClassificationType2 = (AttachmentClassificationType) anonymousClass2.L$3;
            ResultKt.throwOnFailure(objProcessAndUploadArtifactData);
            attachmentHeader = (AttachmentHeader) objProcessAndUploadArtifactData;
            this.fusionAISessionCache.addPredictionPhoto(attachmentHeader.getGuid());
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            attachmentClassificationType2 = (AttachmentClassificationType) anonymousClass2.L$3;
            ResultKt.throwOnFailure(objProcessAndUploadArtifactData);
            attachmentHeader = (AttachmentHeader) objProcessAndUploadArtifactData;
        }
        updateWorkfileAttachments(attachmentHeader);
        AttachmentClassificationType attachmentClassificationType4 = AttachmentClassificationType.Undefined;
        PhotoCountMatcher photoCountMatcher = this.photoCountMatcher;
        if (attachmentClassificationType2 == attachmentClassificationType4) {
            iCountMatchingAttachments = photoCountMatcher.countUndefinedAttachments(this.model.getValue().getAttachments());
        } else {
            iCountMatchingAttachments = photoCountMatcher.countMatchingAttachments(this.model.getValue().getAttachments(), attachmentClassificationType2, attachmentClassificationType2.getDisplayLabel());
        }
        this.cameraViewModel.updatePhotoCapturedState(attachmentClassificationType2, iCountMatchingAttachments);
        return attachmentHeader;
    }

    static final WorkfileFusionAICameraModel handleCapturedClassifiedPhoto$lambda$0(FusionAIClassifiedPhotoArtifact fusionAIClassifiedPhotoArtifact, WorkfileFusionAICameraModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WorkfileFusionAICameraModel.copy$default(it, null, null, null, false, false, false, false, null, null, null, false, false, false, null, null, CollectionsKt.plus((Collection<? extends FusionAIClassifiedPhotoArtifact>) it.getClassifiedArtifacts(), fusionAIClassifiedPhotoArtifact), null, false, false, false, false, 2064383, null);
    }

    /* JADX INFO: compiled from: WorkfileFusionAICameraViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraViewModel$Companion;", "", "<init>", "()V", "CAPTURE_RESULT_MAX_AGE_MS", "", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final DataDetectorResult resolveDetectorResultForCapturedPhoto(AttachmentClassificationType classification, boolean isClassifiedCapture) {
        if (isClassifiedCapture) {
            return this.cameraViewModel.ownedDetectorResultFresh(classification, 1500L);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object handleCapturedUnclassifiedPhoto(FusionAIArtifact fusionAIArtifact, Continuation<? super AttachmentHeader> continuation) throws CCCException {
        C09491 c09491;
        WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel;
        if (continuation instanceof C09491) {
            c09491 = (C09491) continuation;
            if ((c09491.label & Integer.MIN_VALUE) != 0) {
                c09491.label -= Integer.MIN_VALUE;
            } else {
                c09491 = new C09491(continuation);
            }
        } else {
            c09491 = new C09491(continuation);
        }
        C09491 c09492 = c09491;
        Object objProcessAndUploadArtifactData = c09492.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09492.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objProcessAndUploadArtifactData);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Non-classified photo was captured.", null, 2, null);
            final FusionAIUnclassifiedPhotoArtifact fusionAIUnclassifiedPhotoArtifact = new FusionAIUnclassifiedPhotoArtifact(0.0f, fusionAIArtifact);
            updateModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WorkfileFusionAICameraViewModel.handleCapturedUnclassifiedPhoto$lambda$0(fusionAIUnclassifiedPhotoArtifact, (WorkfileFusionAICameraModel) obj);
                }
            });
            byte[] byteData = fusionAIUnclassifiedPhotoArtifact.getArtifact().getByteData();
            AttachmentClassificationType attachmentClassificationType = AttachmentClassificationType.Undefined;
            List<String> listEmptyList = CollectionsKt.emptyList();
            c09492.L$0 = SpillingKt.nullOutSpilledVariable(fusionAIArtifact);
            c09492.L$1 = SpillingKt.nullOutSpilledVariable(fusionAIUnclassifiedPhotoArtifact);
            c09492.label = 1;
            workfileFusionAICameraViewModel = this;
            objProcessAndUploadArtifactData = workfileFusionAICameraViewModel.processAndUploadArtifactData(byteData, attachmentClassificationType, null, listEmptyList, c09492);
            if (objProcessAndUploadArtifactData == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objProcessAndUploadArtifactData);
            workfileFusionAICameraViewModel = this;
        }
        AttachmentHeader attachmentHeader = (AttachmentHeader) objProcessAndUploadArtifactData;
        workfileFusionAICameraViewModel.updateWorkfileAttachments(attachmentHeader);
        workfileFusionAICameraViewModel.cameraViewModel.updatePhotoCapturedState(AttachmentClassificationType.Undefined, workfileFusionAICameraViewModel.photoCountMatcher.countUndefinedAttachments(workfileFusionAICameraViewModel.model.getValue().getAttachments()));
        return attachmentHeader;
    }

    static final WorkfileFusionAICameraModel handleCapturedUnclassifiedPhoto$lambda$0(FusionAIUnclassifiedPhotoArtifact fusionAIUnclassifiedPhotoArtifact, WorkfileFusionAICameraModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WorkfileFusionAICameraModel.copy$default(it, null, null, null, false, false, false, false, null, null, null, false, false, false, null, null, null, CollectionsKt.plus((Collection<? extends FusionAIUnclassifiedPhotoArtifact>) it.getUnclassifiedArtifacts(), fusionAIUnclassifiedPhotoArtifact), false, false, false, false, 2031615, null);
    }

    private final void updateWorkfileAttachments(final AttachmentHeader attachment) {
        updateModel(new Function1() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileFusionAICameraViewModel.updateWorkfileAttachments$lambda$0(attachment, (WorkfileFusionAICameraModel) obj);
            }
        });
        getWorkfileViewModel().updateAttachments(this.model.getValue().getAttachments());
    }

    static final WorkfileFusionAICameraModel updateWorkfileAttachments$lambda$0(AttachmentHeader attachmentHeader, WorkfileFusionAICameraModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WorkfileFusionAICameraModel.copy$default(it, null, null, null, false, false, false, false, null, CollectionsKt.plus((Collection<? extends AttachmentHeader>) it.getAttachments(), attachmentHeader), null, false, false, false, null, null, null, null, false, false, false, false, 2096895, null);
    }

    private final void applyCapturedDetectorResultToVehicle(DataDetectorResult result) {
        Object data;
        Vehicle vehicleApplyFuelToVehicle;
        if (result == null || (data = result.getData()) == null) {
            return;
        }
        Vehicle vehicle = getWorkfileViewModel().getModel().getValue().getVehicle();
        if (vehicle == null) {
            vehicle = new Vehicle((String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (List) null, (String) null, (LocalDateTime) null, (LocalDateTime) null, (String) null, -1, 255, (DefaultConstructorMarker) null);
        }
        if (data instanceof LicensePlateData) {
            vehicleApplyFuelToVehicle = applyLicensePlateToVehicle(vehicle, (LicensePlateData) data);
        } else if (data instanceof OdometerData) {
            vehicleApplyFuelToVehicle = applyOdometerToVehicle(vehicle, (OdometerData) data);
        } else {
            vehicleApplyFuelToVehicle = data instanceof FuelData ? applyFuelToVehicle(vehicle, (FuelData) data) : vehicle;
        }
        if (Intrinsics.areEqual(vehicleApplyFuelToVehicle, vehicle)) {
            return;
        }
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Applying captured detector result to workfile vehicle data: " + result.getKind(), null, 2, null);
        getWorkfileViewModel().updateVehicleInfo(vehicleApplyFuelToVehicle);
    }

    private final Vehicle applyLicensePlateToVehicle(Vehicle vehicle, LicensePlateData data) {
        String string;
        Vehicle vehicleCopy$default;
        String string2;
        String licensePlateNumber = data.getLicensePlateNumber();
        String str = null;
        if (licensePlateNumber == null || (string = StringsKt.trim((CharSequence) licensePlateNumber).toString()) == null || string.length() <= 0) {
            string = null;
        }
        String stateCode = data.getStateCode();
        if (stateCode != null && (string2 = StringsKt.trim((CharSequence) stateCode).toString()) != null && string2.length() > 0) {
            str = string2;
        }
        String licensePlateNumber2 = vehicle.getLicensePlateNumber();
        if ((licensePlateNumber2 == null || StringsKt.isBlank(licensePlateNumber2)) && string != null) {
            getWorkfileViewModel().getFusionAISessionCache().updateState(FusionAISessionState.copy$default(getWorkfileViewModel().getFusionAISessionCache().getSessionState().getValue(), true, false, false, false, null, 30, null));
            getAnalyticsService().trackEvent(WorkfilePhotoViewerAnalytics.INSTANCE.PhotoLicensePlateNumberDetected(string));
            vehicleCopy$default = Vehicle.copy$default(vehicle, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, string, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -16777217, 255, null);
        } else {
            vehicleCopy$default = vehicle;
        }
        String licensePlateStateCode = vehicleCopy$default.getLicensePlateStateCode();
        if ((licensePlateStateCode == null || StringsKt.isBlank(licensePlateStateCode)) && str != null) {
            getWorkfileViewModel().getFusionAISessionCache().updateState(FusionAISessionState.copy$default(getWorkfileViewModel().getFusionAISessionCache().getSessionState().getValue(), false, true, false, false, null, 29, null));
            getAnalyticsService().trackEvent(WorkfilePhotoViewerAnalytics.INSTANCE.PhotoLicensePlateStateDetected(str));
            vehicleCopy$default = Vehicle.copy$default(vehicleCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -8388609, 255, null);
        }
        Vehicle vehicle2 = vehicleCopy$default;
        return (vehicle2.getLicensePlateExpirationDate() != null || data.getLicensePlateExpirationDate() == null) ? vehicle2 : Vehicle.copy$default(vehicle2, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, data.getLicensePlateExpirationDate(), null, -1, 191, null);
    }

    private final Vehicle applyOdometerToVehicle(Vehicle vehicle, OdometerData data) {
        Integer value = data.getValue();
        if (value != null) {
            long jIntValue = value.intValue();
            if (vehicle.getMileageIn() == null) {
                getWorkfileViewModel().getFusionAISessionCache().updateState(FusionAISessionState.copy$default(getWorkfileViewModel().getFusionAISessionCache().getSessionState().getValue(), false, false, true, false, null, 27, null));
                getAnalyticsService().trackEvent(WorkfilePhotoViewerAnalytics.INSTANCE.PhotoOdometerDetected(String.valueOf(jIntValue)));
                return Vehicle.copy$default(vehicle, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(jIntValue), null, null, null, null, null, null, null, null, null, null, null, null, null, null, -33554433, 255, null);
            }
        }
        return vehicle;
    }

    private final Vehicle applyFuelToVehicle(Vehicle vehicle, FuelData data) {
        Integer value = data.getValue();
        if (value != null) {
            int iIntValue = value.intValue();
            if (vehicle.getFuelLevel() == null) {
                getWorkfileViewModel().getFusionAISessionCache().updateState(FusionAISessionState.copy$default(getWorkfileViewModel().getFusionAISessionCache().getSessionState().getValue(), false, false, false, true, null, 23, null));
                getAnalyticsService().trackEvent(WorkfilePhotoViewerAnalytics.INSTANCE.PhotoFuelLevelDetected(String.valueOf(iIntValue)));
                return Vehicle.copy$default(vehicle, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -262145, 255, null);
            }
        }
        return vehicle;
    }

    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase, androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.cameraViewModel.clearSharedViewModel();
        super.onCleared();
    }

    static /* synthetic */ Object onPhotoClassified$suspendImpl(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, OmniTagPredictionResult omniTagPredictionResult, byte[] bArr, Continuation<? super Unit> continuation) throws Exception {
        if (!workfileFusionAICameraViewModel.model.getValue().getAutoCapturePhoto()) {
            return Unit.INSTANCE;
        }
        Object objOnPhotoClassified = super.onPhotoClassified(omniTagPredictionResult, bArr, continuation);
        return objOnPhotoClassified == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnPhotoClassified : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to calculate best type for var: r2v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v15 ??, new type: com.cccis.cccone.rfmobilex.workfilecommon.photouploader.PhotoUploadResult
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v15 ??, new type: com.cccis.cccone.rfmobilex.workfilecommon.photouploader.PhotoUploadResult
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v11 ??, new type: com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v12 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v13 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v16 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v4 ??, new type: com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v5 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v6 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v7 ??, new type: com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v8 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v2 ??, new type: java.lang.StringBuilder
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v2 ??, new type: java.lang.Long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v2 ??, new type: java.lang.Long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v3 ??, new type: java.lang.Object
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v5 ??, new type: java.lang.Long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v2 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderAllow(TypeUpdate.java:66)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryWiderObjects(FixTypesVisitor.java:795)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:249)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final java.lang.Object processAndUploadArtifactData(byte[] r17, com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType r18, java.lang.String r19, java.util.List<java.lang.String> r20, kotlin.coroutines.Continuation<? super com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader> r21) throws com.cccis.cccone.xrfmobile.core.exceptions.CCCException {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel.processAndUploadArtifactData(byte[], com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object onDismissed$suspendImpl(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, Continuation<? super Unit> continuation) throws Exception {
        workfileFusionAICameraViewModel.onDataDetectorInactive();
        workfileFusionAICameraViewModel.cameraViewModel.onDismissed();
        return Unit.INSTANCE;
    }

    public final void addPhotos(List<AttachmentHeader> attachments) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        this._model.setValue(WorkfileFusionAICameraModel.copy$default(this.model.getValue(), null, null, null, false, false, false, false, null, attachments, null, false, false, false, null, null, null, null, false, false, false, false, 2096895, null));
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Added Workfile Photos.  Total = " + attachments.size(), null, 2, null);
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    protected List<FusionAIArtifact> getCurrentArtifacts() {
        return CollectionsKt.emptyList();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    protected List<FusionAIClassifiedPhotoArtifact> getCurrentClassifiedArtifacts() {
        return this.model.getValue().getClassifiedArtifacts();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    protected void updateClassifiedArtifacts(List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts) {
        Intrinsics.checkNotNullParameter(classifiedArtifacts, "classifiedArtifacts");
        if (this.model.getValue().isCapturingPhotos()) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Updating classified artifacts.  " + classifiedArtifacts.size(), null, 2, null);
            this._model.setValue(WorkfileFusionAICameraModel.copy$default(this.model.getValue(), null, null, null, false, false, false, false, null, null, null, false, false, false, null, null, classifiedArtifacts, null, false, false, false, false, 2064383, null));
        }
    }

    static /* synthetic */ Object downloadPhoto$suspendImpl(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, String str, Continuation<? super byte[]> continuation) {
        return workfileFusionAICameraViewModel.getAttachmentService().downloadBitmap(str, false, continuation);
    }

    public final void onPhotoDeleted$workfileCommon(String guid, boolean closePhotoViewer) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        List<AttachmentHeader> attachments = this._model.getValue().getAttachments();
        ArrayList arrayList = new ArrayList();
        for (Object obj : attachments) {
            if (!Intrinsics.areEqual(((AttachmentHeader) obj).getGuid(), guid)) {
                arrayList.add(obj);
            }
        }
        MutableStateFlow<WorkfileFusionAICameraModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(WorkfileFusionAICameraModel.copy$default(mutableStateFlow.getValue(), null, null, null, false, false, false, !closePhotoViewer, null, arrayList, null, false, false, false, null, null, null, null, false, false, false, false, 2096831, null));
        this.cameraViewModel.onPhotoDeleted(guid);
    }
}
