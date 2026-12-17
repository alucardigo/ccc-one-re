package com.cccis.cccone.rfmobilex.workfilecommon.photoViewer;

import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeaderTagType;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraMode;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModelFactory;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.analytics.WorkfilePhotoViewerAnalytics;
import com.cccis.cccone.rfmobilex.workfilecommon.photoservice.IWorkfilePhotoService;
import com.cccis.cccone.rfmobilex.workfilecommon.photoservice.PhotoServiceQualifiersKt;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.DeletePhotoResult;
import com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import external.sdk.pendo.io.mozilla.javascript.Token;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: SharedWorkfilePhotoViewerViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0000¢\u0006\u0002\b-J\b\u0010.\u001a\u00020*H\u0002J\u0006\u0010/\u001a\u00020*J\u0006\u00100\u001a\u00020*J\u0006\u00101\u001a\u00020*J\b\u00102\u001a\u00020*H\u0002J\b\u00103\u001a\u00020*H\u0002J$\u00104\u001a\b\u0012\u0004\u0012\u0002050\u00162\f\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00162\u0006\u00107\u001a\u000208H\u0002J\u001e\u00109\u001a\u00020*2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0086@¢\u0006\u0002\u0010>J\u0015\u0010?\u001a\u00020*2\u0006\u0010@\u001a\u000208H\u0000¢\u0006\u0002\bAJ\u0016\u0010B\u001a\u00020*2\u0006\u0010<\u001a\u00020=H\u0086@¢\u0006\u0002\u0010CJ\u0016\u0010D\u001a\u00020E2\u0006\u0010<\u001a\u00020=H\u0086@¢\u0006\u0002\u0010CJ(\u0010F\u001a\u00020*2\u0006\u0010G\u001a\u00020,2\f\u0010H\u001a\b\u0012\u0004\u0012\u0002050\u00162\b\u0010I\u001a\u0004\u0018\u000105H\u0002J\u001a\u0010J\u001a\u0004\u0018\u00010K2\u0006\u0010<\u001a\u00020=2\u0006\u0010L\u001a\u000205H\u0002J\u0019\u0010M\u001a\u0004\u0018\u00010,2\b\u0010N\u001a\u0004\u0018\u00010,H\u0000¢\u0006\u0002\bOJ\u0006\u0010P\u001a\u00020*J\u0006\u0010Q\u001a\u00020*J\u0010\u0010R\u001a\u00020*2\b\u0010S\u001a\u0004\u0018\u00010,J\u0010\u0010T\u001a\u0004\u0018\u00010;H\u0096@¢\u0006\u0002\u0010UJ\u0018\u0010T\u001a\u0004\u0018\u00010;2\u0006\u0010+\u001a\u00020,H\u0096@¢\u0006\u0002\u0010VJ\u0006\u0010W\u001a\u00020*R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000eR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010$\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b&\u0010'¨\u0006X"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "Lcom/cccis/cccone/rfmobilx/feature/common/IPhotoDownloader;", "initialState", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;", "workfileCameraViewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraViewModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraViewModel;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "cameraViewModel", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;", "getCameraViewModel", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;", "setCameraViewModel", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;)V", "_photoDetails", "", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailViewModel;", "photoDetails", "getPhotoDetails", "currentPhotoDetailViewModel", "getCurrentPhotoDetailViewModel", "attachmentService", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "attachmentService$delegate", "Lkotlin/Lazy;", "workfilePhotoService", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoservice/IWorkfilePhotoService;", "workfileViewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel;", "getWorkfileViewModel", "()Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel;", "workfileViewModel$delegate", "onPhotoDeleted", "", "guid", "", "onPhotoDeleted$workfileCommon", "syncVehicleDataToWorkfileFromPhotoDetails", "onCameraDismissed", "syncSharedAttachmentState", "onDismissed", "trackDirtyFieldAnalytics", "initializeCameraViewModel", "applyDetailToAttachments", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "attachments", "photoDetail", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel;", "onPhotoCaptured", ContentType.Image.TYPE, "", "photoModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;", "([BLcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCurrentPhotoDetailModelChanged", "detailModel", "onCurrentPhotoDetailModelChanged$workfileCommon", "onRetakeAttachment", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDeleteAttachment", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/DeleteAttachmentResult;", "applyDeletedAttachmentState", "deletedGuid", "updatedAttachments", "favoriteAttachment", "resolvedClassification", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "attachment", "normalizedAttachmentLabel", "label", "normalizedAttachmentLabel$workfileCommon", "onViewNextPhoto", "onViewPreviousPhoto", "onPhotoSelected", "photoGuid", "downloadPhoto", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeCamera", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SharedWorkfilePhotoViewerViewModel extends CCCSharedViewModelBase implements IPhotoDownloader {
    private final MutableStateFlow<SharedWorkfilePhotoViewerModel> _model;
    private final MutableStateFlow<List<PhotoDetailViewModel>> _photoDetails;

    /* JADX INFO: renamed from: attachmentService$delegate, reason: from kotlin metadata */
    private final Lazy attachmentService;
    public FusionAICameraViewModel cameraViewModel;
    private final StateFlow<PhotoDetailViewModel> currentPhotoDetailViewModel;
    private final StateFlow<SharedWorkfilePhotoViewerModel> model;
    private final StateFlow<List<PhotoDetailViewModel>> photoDetails;
    private final WorkfileFusionAICameraViewModel workfileCameraViewModel;
    private final IWorkfilePhotoService workfilePhotoService;

    /* JADX INFO: renamed from: workfileViewModel$delegate, reason: from kotlin metadata */
    private final Lazy workfileViewModel;

    /* JADX INFO: compiled from: SharedWorkfilePhotoViewerViewModel.kt */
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

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel$onDeleteAttachment$1, reason: invalid class name */
    /* JADX INFO: compiled from: SharedWorkfilePhotoViewerViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel", f = "SharedWorkfilePhotoViewerViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {288, 311}, m = "onDeleteAttachment", n = {"photoModel", "attachment", "guid", "targetClassification", "photoModel", "attachment", "guid", "targetClassification", "result"}, nl = {290, 315}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedWorkfilePhotoViewerViewModel.this.onDeleteAttachment(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel$onPhotoCaptured$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedWorkfilePhotoViewerViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel", f = "SharedWorkfilePhotoViewerViewModel.kt", i = {0, 0, 1, 1, 1, 1}, l = {Token.TAGGED_TEMPLATE_LITERAL, 193}, m = "onPhotoCaptured", n = {ContentType.Image.TYPE, "photoModel", ContentType.Image.TYPE, "photoModel", "preferredLabel", "generatedLabel"}, nl = {184, Token.TEMPLATE_CHARS}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C09541 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C09541(Continuation<? super C09541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedWorkfilePhotoViewerViewModel.this.onPhotoCaptured(null, null, this);
        }
    }

    @Override // com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader
    public Object downloadPhoto(Continuation<? super byte[]> continuation) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SharedWorkfilePhotoViewerViewModel(SharedWorkfilePhotoViewerModel initialState, WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel) {
        Object next;
        Object objM12054constructorimpl;
        Scope rootScope;
        Scope rootScope2;
        Class<IWorkfilePhotoService> cls;
        String guid;
        PhotoDetailModel currentPhotoDetail;
        WorkfilePhotoModel photo;
        AttachmentHeader attachment;
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.workfileCameraViewModel = workfileFusionAICameraViewModel;
        MutableStateFlow<SharedWorkfilePhotoViewerModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        final Qualifier qualifier = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        ITracer.traceDebug$default(TracerKt.getTracerX(), "SharedWorkfilePhotoViewerViewModel initialized with attachments:  Count = " + initialState.getPhotoDetails().size(), null, 2, null);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        initializeCameraViewModel();
        List<PhotoDetailModel> photoDetails = initialState.getPhotoDetails();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(photoDetails, 10));
        Iterator<T> it = photoDetails.iterator();
        while (it.hasNext()) {
            arrayList.add(new PhotoDetailViewModel((PhotoDetailModel) it.next(), this));
        }
        MutableStateFlow<List<PhotoDetailViewModel>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(arrayList);
        this._photoDetails = MutableStateFlow2;
        this.photoDetails = FlowKt.asStateFlow(MutableStateFlow2);
        Flow flowCombine = FlowKt.combine(this._model, MutableStateFlow2, new SharedWorkfilePhotoViewerViewModel$currentPhotoDetailViewModel$1(null));
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        SharingStarted eagerly = SharingStarted.INSTANCE.getEagerly();
        Iterator<T> it2 = MutableStateFlow2.getValue().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            AttachmentHeader attachment2 = ((PhotoDetailViewModel) next).getModel().getValue().getPhoto().getAttachment();
            guid = attachment2 != null ? attachment2.getGuid() : null;
            currentPhotoDetail = initialState.getCurrentPhotoDetail();
        } while (!StringsKt.equals(guid, (currentPhotoDetail == null || (photo = currentPhotoDetail.getPhoto()) == null || (attachment = photo.getAttachment()) == null) ? null : attachment.getGuid(), true));
        this.currentPhotoDetailViewModel = FlowKt.stateIn(flowCombine, viewModelScope, eagerly, next);
        final SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr4 = objArr3 == true ? 1 : 0;
        this.attachmentService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IAttachmentService>() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IAttachmentService invoke() {
                Scope rootScope3;
                KoinComponent koinComponent = sharedWorkfilePhotoViewerViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr4;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope3 = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope3 = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope3.get(Reflection.getOrCreateKotlinClass(IAttachmentService.class), qualifier2, function0);
            }
        });
        try {
            Result.Companion companion = Result.INSTANCE;
            SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel2 = this;
            SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel3 = this;
            StringQualifier stringQualifierNamed = QualifierKt.named(PhotoServiceQualifiersKt.FUSION_AI_WORKFILE_PHOTO_SERVICE_QUALIFIER);
            if (sharedWorkfilePhotoViewerViewModel3 instanceof KoinScopeComponent) {
                rootScope2 = ((KoinScopeComponent) sharedWorkfilePhotoViewerViewModel3).getScope();
                cls = IWorkfilePhotoService.class;
            } else {
                rootScope2 = sharedWorkfilePhotoViewerViewModel3.getKoin().getScopeRegistry().getRootScope();
                cls = IWorkfilePhotoService.class;
            }
            objM12054constructorimpl = Result.m12054constructorimpl((IWorkfilePhotoService) rootScope2.get(Reflection.getOrCreateKotlinClass(cls), stringQualifierNamed, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m12057exceptionOrNullimpl(objM12054constructorimpl) != null) {
            if (sharedWorkfilePhotoViewerViewModel instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) sharedWorkfilePhotoViewerViewModel).getScope();
            } else {
                rootScope = sharedWorkfilePhotoViewerViewModel.getKoin().getScopeRegistry().getRootScope();
            }
            objM12054constructorimpl = (IWorkfilePhotoService) rootScope.get(Reflection.getOrCreateKotlinClass(IWorkfilePhotoService.class), null, null);
        }
        this.workfilePhotoService = (IWorkfilePhotoService) objM12054constructorimpl;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode2 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr5 = objArr2 == true ? 1 : 0;
        final Object[] objArr6 = objArr == true ? 1 : 0;
        this.workfileViewModel = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode2, (Function0) new Function0<SharedWorkfileViewModel>() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedWorkfileViewModel invoke() {
                Scope rootScope3;
                KoinComponent koinComponent = sharedWorkfilePhotoViewerViewModel;
                Qualifier qualifier2 = objArr5;
                Function0<? extends ParametersHolder> function0 = objArr6;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope3 = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope3 = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope3.get(Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), qualifier2, function0);
            }
        });
    }

    public /* synthetic */ SharedWorkfilePhotoViewerViewModel(SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel, WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedWorkfilePhotoViewerModel, (i & 2) != 0 ? null : workfileFusionAICameraViewModel);
    }

    public final StateFlow<SharedWorkfilePhotoViewerModel> getModel() {
        return this.model;
    }

    public final FusionAICameraViewModel getCameraViewModel() {
        FusionAICameraViewModel fusionAICameraViewModel = this.cameraViewModel;
        if (fusionAICameraViewModel != null) {
            return fusionAICameraViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cameraViewModel");
        return null;
    }

    public final void setCameraViewModel(FusionAICameraViewModel fusionAICameraViewModel) {
        Intrinsics.checkNotNullParameter(fusionAICameraViewModel, "<set-?>");
        this.cameraViewModel = fusionAICameraViewModel;
    }

    public final StateFlow<List<PhotoDetailViewModel>> getPhotoDetails() {
        return this.photoDetails;
    }

    public final StateFlow<PhotoDetailViewModel> getCurrentPhotoDetailViewModel() {
        return this.currentPhotoDetailViewModel;
    }

    private final IAttachmentService getAttachmentService() {
        return (IAttachmentService) this.attachmentService.getValue();
    }

    private final SharedWorkfileViewModel getWorkfileViewModel() {
        return (SharedWorkfileViewModel) this.workfileViewModel.getValue();
    }

    public final void onPhotoDeleted$workfileCommon(String guid) {
        if (guid != null) {
            getWorkfileViewModel().removeAttachment(guid);
        }
    }

    private final void syncVehicleDataToWorkfileFromPhotoDetails() {
        Object next;
        Object next2;
        Object next3;
        Integer num;
        String licensePlateNumber;
        String licensePlateStateCode;
        LocalDateTime licensePlateExpirationDate;
        FormFieldProperty<Integer> mileage;
        Integer value;
        FormFieldProperty<LocalDateTime> licensePlateExpirationDate2;
        DropDownFieldProperty<String> licensePlateStateCode2;
        PickerItem<String> selectedItem;
        FormFieldProperty<String> licensePlateNumber2;
        Vehicle vehicle = getWorkfileViewModel().getModel().getValue().getVehicle();
        Vehicle vehicle2 = vehicle == null ? new Vehicle((String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (List) null, (String) null, (LocalDateTime) null, (LocalDateTime) null, (String) null, -1, 255, (DefaultConstructorMarker) null) : vehicle;
        List<PhotoDetailViewModel> value2 = this._photoDetails.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value2, 10));
        Iterator<T> it = value2.iterator();
        while (it.hasNext()) {
            arrayList.add(((PhotoDetailViewModel) it.next()).getModel().getValue());
        }
        ArrayList arrayList2 = arrayList;
        Iterator it2 = arrayList2.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((PhotoDetailModel) next).getPhoto().getClassification() != AttachmentClassificationType.LicensePlate);
        PhotoDetailModel photoDetailModel = (PhotoDetailModel) next;
        Iterator it3 = arrayList2.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
        } while (((PhotoDetailModel) next2).getPhoto().getClassification() != AttachmentClassificationType.Odometer);
        PhotoDetailModel photoDetailModel2 = (PhotoDetailModel) next2;
        Iterator it4 = arrayList2.iterator();
        do {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
        } while (((PhotoDetailModel) next3).getPhoto().getClassification() != AttachmentClassificationType.Fuel);
        PhotoDetailModel photoDetailModel3 = (PhotoDetailModel) next3;
        Integer numValueOf = photoDetailModel3 != null ? Integer.valueOf(photoDetailModel3.getFuel()) : null;
        if (numValueOf != null && numValueOf.intValue() == -1) {
            num = null;
        } else {
            if (numValueOf == null) {
                numValueOf = vehicle2.getFuelLevel();
            }
            num = numValueOf;
        }
        if (photoDetailModel == null || (licensePlateNumber2 = photoDetailModel.getLicensePlateNumber()) == null || (licensePlateNumber = licensePlateNumber2.getValue()) == null) {
            licensePlateNumber = vehicle2.getLicensePlateNumber();
        }
        String str = licensePlateNumber;
        if (photoDetailModel == null || (licensePlateStateCode2 = photoDetailModel.getLicensePlateStateCode()) == null || (selectedItem = licensePlateStateCode2.getSelectedItem()) == null || (licensePlateStateCode = selectedItem.getValue()) == null) {
            licensePlateStateCode = vehicle2.getLicensePlateStateCode();
        }
        String str2 = licensePlateStateCode;
        if (photoDetailModel == null || (licensePlateExpirationDate2 = photoDetailModel.getLicensePlateExpirationDate()) == null || (licensePlateExpirationDate = licensePlateExpirationDate2.getValue()) == null) {
            licensePlateExpirationDate = vehicle2.getLicensePlateExpirationDate();
        }
        Vehicle vehicleCopy$default = Vehicle.copy$default(vehicle2, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, num, null, null, null, null, str2, str, (photoDetailModel2 == null || (mileage = photoDetailModel2.getMileage()) == null || (value = mileage.getValue()) == null) ? vehicle2.getMileageIn() : Long.valueOf(value.intValue()), null, null, null, null, null, null, null, null, null, null, null, null, licensePlateExpirationDate, null, -58982401, 191, null);
        ITracer.traceDebug$default(TracerKt.getTracerX(), "SharedWorkfilePhotoViewerViewModel.syncVehicleDataToWorkfileFromPhotoDetails updatedVehicleInfo: " + vehicleCopy$default, null, 2, null);
        getWorkfileViewModel().updateVehicleInfo(vehicleCopy$default);
    }

    public final void onCameraDismissed() {
        FusionAICameraViewModel.setIsRetakeMode$default(getCameraViewModel(), false, null, 2, null);
        MutableStateFlow<SharedWorkfilePhotoViewerModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(SharedWorkfilePhotoViewerModel.copy$default(mutableStateFlow.getValue(), null, null, null, false, false, 23, null));
    }

    public final void syncSharedAttachmentState() {
        List<PhotoDetailViewModel> value = this._photoDetails.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(((PhotoDetailViewModel) it.next()).getModel().getValue());
        }
        List<AttachmentHeader> attachments = getWorkfileViewModel().getModel().getValue().getAttachments();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            attachments = applyDetailToAttachments(attachments, (PhotoDetailModel) it2.next());
        }
        getWorkfileViewModel().updateAttachments(attachments);
        syncVehicleDataToWorkfileFromPhotoDetails();
    }

    public final void onDismissed() {
        syncSharedAttachmentState();
        trackDirtyFieldAnalytics();
    }

    private final void trackDirtyFieldAnalytics() {
        Iterator<T> it = this._photoDetails.getValue().iterator();
        while (it.hasNext()) {
            ((PhotoDetailViewModel) it.next()).trackDirtyFieldAnalytics$workfileCommon(getAnalyticsService());
        }
    }

    private final void initializeCameraViewModel() {
        FusionAICameraModelFactory fusionAICameraModelFactory = new FusionAICameraModelFactory();
        List<PhotoDetailModel> photoDetails = this.model.getValue().getPhotoDetails();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = photoDetails.iterator();
        while (it.hasNext()) {
            AttachmentHeader attachment = ((PhotoDetailModel) it.next()).getPhoto().getAttachment();
            if (attachment != null) {
                arrayList.add(attachment);
            }
        }
        setCameraViewModel(new FusionAICameraViewModel(FusionAICameraModelFactory.createInstance$default(fusionAICameraModelFactory, arrayList, null, FusionAICameraMode.MANUAL, false, null, 24, null)));
        getCameraViewModel().switchToManualMode(getCameraViewModel().getHudModel().getValue().getActiveClassifiedPhotoCaptureItem());
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d9  */
    private final List<AttachmentHeader> applyDetailToAttachments(List<AttachmentHeader> attachments, PhotoDetailModel photoDetail) {
        String repairPhaseName;
        Object next;
        AttachmentHeaderTagType tagType;
        RepairPhase value;
        List<AttachmentHeader> list = attachments;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AttachmentHeader attachmentHeaderCopy$default : list) {
            String guid = attachmentHeaderCopy$default.getGuid();
            AttachmentHeader attachment = photoDetail.getPhoto().getAttachment();
            Object obj = null;
            if (Intrinsics.areEqual(guid, attachment != null ? attachment.getGuid() : null)) {
                String value2 = photoDetail.getNotes().getValue();
                PickerItem<RepairPhase> selectedItem = photoDetail.getRepairPhase().getSelectedItem();
                if (selectedItem == null || (value = selectedItem.getValue()) == null || (repairPhaseName = value.getName()) == null) {
                    repairPhaseName = attachmentHeaderCopy$default.getRepairPhaseName();
                }
                String value3 = photoDetail.getName().getValue();
                Iterator<T> it = photoDetail.getShareItems().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((PickerItem) next).getId(), "customer"));
                PickerItem pickerItem = (PickerItem) next;
                boolean z = pickerItem != null && pickerItem.isSelected();
                for (Object obj2 : photoDetail.getShareItems()) {
                    if (Intrinsics.areEqual(((PickerItem) obj2).getId(), "insurance")) {
                        obj = obj2;
                        break;
                    }
                }
                PickerItem pickerItem2 = (PickerItem) obj;
                if (pickerItem2 == null) {
                    tagType = attachmentHeaderCopy$default.getTagType();
                } else {
                    tagType = pickerItem2.isSelected() ? AttachmentHeaderTagType.IncludeWithWorkFile : AttachmentHeaderTagType.InternalOnly;
                    if (tagType == null) {
                        tagType = attachmentHeaderCopy$default.getTagType();
                    }
                }
                attachmentHeaderCopy$default = AttachmentHeader.copy$default(attachmentHeaderCopy$default, false, repairPhaseName, value3, z, null, tagType, null, null, null, null, null, null, null, null, null, value2, null, null, false, false, false, null, photoDetail.isDirty(), 4161489, null);
            }
            arrayList.add(attachmentHeaderCopy$default);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b5, code lost:
    
        if (r4 == r3) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onPhotoCaptured(byte[] r28, com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel r29, kotlin.coroutines.Continuation<? super kotlin.Unit> r30) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel.onPhotoCaptured(byte[], com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onCurrentPhotoDetailModelChanged$workfileCommon(PhotoDetailModel detailModel) {
        Intrinsics.checkNotNullParameter(detailModel, "detailModel");
        MutableStateFlow<SharedWorkfilePhotoViewerModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(SharedWorkfilePhotoViewerModel.copy$default(mutableStateFlow.getValue(), null, null, detailModel, false, false, 27, null));
    }

    public final Object onRetakeAttachment(WorkfilePhotoModel workfilePhotoModel, Continuation<? super Unit> continuation) throws Exception {
        getCameraViewModel().onPhotoCaptureItemClassificationSelected(workfilePhotoModel.getClassification());
        FusionAICameraViewModel cameraViewModel = getCameraViewModel();
        AttachmentHeader attachment = workfilePhotoModel.getAttachment();
        Object obj = null;
        cameraViewModel.setIsRetakeMode(true, attachment != null ? attachment.getLabel() : null);
        MutableStateFlow<SharedWorkfilePhotoViewerModel> mutableStateFlow = this._model;
        SharedWorkfilePhotoViewerModel value = this.model.getValue();
        PhotoDetailModel currentPhotoDetail = this.model.getValue().getCurrentPhotoDetail();
        if (currentPhotoDetail == null) {
            List<PhotoDetailViewModel> value2 = this._photoDetails.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value2, 10));
            Iterator<T> it = value2.iterator();
            while (it.hasNext()) {
                arrayList.add(((PhotoDetailViewModel) it.next()).getModel().getValue());
            }
            for (Object obj2 : arrayList) {
                AttachmentHeader attachment2 = ((PhotoDetailModel) obj2).getPhoto().getAttachment();
                String guid = attachment2 != null ? attachment2.getGuid() : null;
                AttachmentHeader attachment3 = workfilePhotoModel.getAttachment();
                if (Intrinsics.areEqual(guid, attachment3 != null ? attachment3.getGuid() : null)) {
                    obj = obj2;
                    break;
                }
            }
            currentPhotoDetail = (PhotoDetailModel) obj;
        }
        mutableStateFlow.setValue(SharedWorkfilePhotoViewerModel.copy$default(value, null, null, currentPhotoDetail, true, false, 19, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x010a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0110  */
    /* JADX WARN: Code duplicated, block: B:49:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0160  */
    /* JADX WARN: Code duplicated, block: B:58:0x0166  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object onDeleteAttachment(WorkfilePhotoModel workfilePhotoModel, Continuation<? super DeleteAttachmentResult> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        String guid;
        AttachmentHeader attachmentHeader;
        AttachmentClassificationType attachmentClassificationType;
        String str;
        Exception exc;
        AttachmentClassificationType attachmentClassificationType2;
        String str2;
        AttachmentHeader attachmentHeader2;
        int iCountMatchingAttachments;
        WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel;
        FusionAICameraViewModel cameraViewModel;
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
        Object objUpdateFavoriteAttachmentForClassification$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        AttachmentHeader attachmentHeader3 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(objUpdateFavoriteAttachmentForClassification$default);
            AttachmentHeader attachment = workfilePhotoModel.getAttachment();
            if (attachment == null) {
                throw new CCCException("Cannot delete the photo.  Missing attachment.", null, 2, null);
            }
            guid = attachment.getGuid();
            AttachmentClassificationType attachmentClassificationTypeResolvedClassification = resolvedClassification(workfilePhotoModel, attachment);
            IWorkfilePhotoService iWorkfilePhotoService = this.workfilePhotoService;
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(workfilePhotoModel);
            anonymousClass2.L$1 = attachment;
            anonymousClass2.L$2 = guid;
            anonymousClass2.L$3 = attachmentClassificationTypeResolvedClassification;
            anonymousClass2.label = 1;
            Object objDeletePhoto = iWorkfilePhotoService.deletePhoto(guid, anonymousClass2);
            if (objDeletePhoto != coroutine_suspended) {
                attachmentHeader = attachment;
                objUpdateFavoriteAttachmentForClassification$default = objDeletePhoto;
                attachmentClassificationType = attachmentClassificationTypeResolvedClassification;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            attachmentClassificationType2 = (AttachmentClassificationType) anonymousClass2.L$3;
            str2 = (String) anonymousClass2.L$2;
            attachmentHeader2 = (AttachmentHeader) anonymousClass2.L$1;
            try {
                ResultKt.throwOnFailure(objUpdateFavoriteAttachmentForClassification$default);
                attachmentHeader3 = (AttachmentHeader) objUpdateFavoriteAttachmentForClassification$default;
                exc = null;
            } catch (Exception e) {
                exc = e;
            }
            str = str2;
            attachmentHeader = attachmentHeader2;
            attachmentClassificationType = attachmentClassificationType2;
            applyDeletedAttachmentState(str, getWorkfileViewModel().getModel().getValue().getAttachments(), attachmentHeader3);
            if (attachmentClassificationType == null) {
                attachmentClassificationType = AttachmentClassificationType.Undefined;
            }
            if (attachmentClassificationType == AttachmentClassificationType.Undefined) {
                iCountMatchingAttachments = getWorkfileViewModel().getPhotoCountMatcher().countUndefinedAttachments(getWorkfileViewModel().getModel().getValue().getAttachments());
            } else {
                iCountMatchingAttachments = getWorkfileViewModel().getPhotoCountMatcher().countMatchingAttachments(getWorkfileViewModel().getModel().getValue().getAttachments(), attachmentClassificationType, attachmentClassificationType.getDisplayLabel());
            }
            workfileFusionAICameraViewModel = this.workfileCameraViewModel;
            if (workfileFusionAICameraViewModel != null && (cameraViewModel = workfileFusionAICameraViewModel.getCameraViewModel()) != null) {
                cameraViewModel.updatePhotoCapturedState(attachmentClassificationType, iCountMatchingAttachments);
            }
            if (exc == null) {
                throw new CCCException("Photo deleted but failed to promote the replacement attachment", exc);
            }
            return new DeleteAttachmentResult(attachmentHeader, attachmentHeader3);
        }
        AttachmentClassificationType attachmentClassificationType3 = (AttachmentClassificationType) anonymousClass2.L$3;
        guid = (String) anonymousClass2.L$2;
        AttachmentHeader attachmentHeader4 = (AttachmentHeader) anonymousClass2.L$1;
        WorkfilePhotoModel workfilePhotoModel2 = (WorkfilePhotoModel) anonymousClass2.L$0;
        ResultKt.throwOnFailure(objUpdateFavoriteAttachmentForClassification$default);
        attachmentHeader = attachmentHeader4;
        attachmentClassificationType = attachmentClassificationType3;
        workfilePhotoModel = workfilePhotoModel2;
        str = guid;
        DeletePhotoResult deletePhotoResult = (DeletePhotoResult) objUpdateFavoriteAttachmentForClassification$default;
        if (!deletePhotoResult.getSuccess()) {
            throw new CCCException("Failed to delete photo.", deletePhotoResult.getError());
        }
        getAnalyticsService().trackEvent(WorkfilePhotoViewerAnalytics.INSTANCE.getPhotoDeleted());
        getWorkfileViewModel().removeAttachmentAndUpdatePrimaryAttachment(str, deletePhotoResult.getNewPrimaryAttachment());
        if (attachmentClassificationType == null || attachmentClassificationType == AttachmentClassificationType.Undefined) {
            exc = null;
        } else {
            try {
                SharedWorkfileViewModel workfileViewModel = getWorkfileViewModel();
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(workfilePhotoModel);
                anonymousClass2.L$1 = attachmentHeader;
                anonymousClass2.L$2 = str;
                anonymousClass2.L$3 = attachmentClassificationType;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(deletePhotoResult);
                anonymousClass2.label = 2;
                objUpdateFavoriteAttachmentForClassification$default = SharedWorkfileViewModel.updateFavoriteAttachmentForClassification$default(workfileViewModel, attachmentClassificationType, null, str, anonymousClass2, 2, null);
                if (objUpdateFavoriteAttachmentForClassification$default != coroutine_suspended) {
                    attachmentClassificationType2 = attachmentClassificationType;
                    str2 = str;
                    attachmentHeader2 = attachmentHeader;
                    attachmentHeader3 = (AttachmentHeader) objUpdateFavoriteAttachmentForClassification$default;
                    exc = null;
                    str = str2;
                    attachmentHeader = attachmentHeader2;
                    attachmentClassificationType = attachmentClassificationType2;
                }
                return coroutine_suspended;
            } catch (Exception e2) {
                exc = e2;
                attachmentClassificationType2 = attachmentClassificationType;
                str2 = str;
                attachmentHeader2 = attachmentHeader;
            }
        }
        applyDeletedAttachmentState(str, getWorkfileViewModel().getModel().getValue().getAttachments(), attachmentHeader3);
        if (attachmentClassificationType == null) {
            attachmentClassificationType = AttachmentClassificationType.Undefined;
        }
        if (attachmentClassificationType == AttachmentClassificationType.Undefined) {
            iCountMatchingAttachments = getWorkfileViewModel().getPhotoCountMatcher().countUndefinedAttachments(getWorkfileViewModel().getModel().getValue().getAttachments());
        } else {
            iCountMatchingAttachments = getWorkfileViewModel().getPhotoCountMatcher().countMatchingAttachments(getWorkfileViewModel().getModel().getValue().getAttachments(), attachmentClassificationType, attachmentClassificationType.getDisplayLabel());
        }
        workfileFusionAICameraViewModel = this.workfileCameraViewModel;
        if (workfileFusionAICameraViewModel != null) {
            cameraViewModel.updatePhotoCapturedState(attachmentClassificationType, iCountMatchingAttachments);
        }
        if (exc == null) {
            throw new CCCException("Photo deleted but failed to promote the replacement attachment", exc);
        }
        return new DeleteAttachmentResult(attachmentHeader, attachmentHeader3);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x016a  */
    private final void applyDeletedAttachmentState(String deletedGuid, List<AttachmentHeader> updatedAttachments, AttachmentHeader favoriteAttachment) {
        Object obj;
        Object next;
        WorkfilePhotoModel photo;
        AttachmentHeader attachment;
        String guid;
        WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel;
        AttachmentHeader attachment2;
        Iterator<PhotoDetailModel> it = this._model.getValue().getPhotoDetails().iterator();
        int i = 0;
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            AttachmentHeader attachment3 = it.next().getPhoto().getAttachment();
            if (Intrinsics.areEqual(attachment3 != null ? attachment3.getGuid() : null, deletedGuid)) {
                break;
            } else {
                i++;
            }
        }
        Iterator<T> it2 = this._photoDetails.getValue().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            } else {
                next = it2.next();
                attachment2 = ((PhotoDetailViewModel) next).getModel().getValue().getPhoto().getAttachment();
            }
        } while (!Intrinsics.areEqual(attachment2 != null ? attachment2.getGuid() : null, deletedGuid));
        PhotoDetailViewModel photoDetailViewModel = (PhotoDetailViewModel) next;
        List<PhotoDetailViewModel> value = this._photoDetails.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : value) {
            if (!Intrinsics.areEqual((PhotoDetailViewModel) obj2, photoDetailViewModel)) {
                arrayList.add(obj2);
            }
        }
        ArrayList<PhotoDetailViewModel> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (PhotoDetailViewModel photoDetailViewModel2 : arrayList2) {
            if (favoriteAttachment != null) {
                AttachmentHeader attachment4 = photoDetailViewModel2.getModel().getValue().getPhoto().getAttachment();
                if (Intrinsics.areEqual(attachment4 != null ? attachment4.getGuid() : null, favoriteAttachment.getGuid())) {
                    WorkfilePhotoModel photo2 = photoDetailViewModel2.getModel().getValue().getPhoto();
                    AttachmentClassificationType classification = favoriteAttachment.getClassification();
                    if (classification == null) {
                        classification = photoDetailViewModel2.getModel().getValue().getPhoto().getClassification();
                    }
                    photoDetailViewModel2.onPhotoChanged(WorkfilePhotoModel.copy$default(photo2, favoriteAttachment, classification, false, false, false, false, false, false, false, false, false, 2044, null));
                }
            }
            arrayList3.add(photoDetailViewModel2);
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = arrayList4;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            arrayList6.add(((PhotoDetailViewModel) it3.next()).getModel().getValue());
        }
        ArrayList arrayList7 = arrayList6;
        if (arrayList7.isEmpty()) {
            guid = null;
        } else if (i < arrayList7.size()) {
            AttachmentHeader attachment5 = ((PhotoDetailModel) arrayList7.get(i)).getPhoto().getAttachment();
            if (attachment5 != null) {
                guid = attachment5.getGuid();
            } else {
                guid = null;
            }
        } else {
            PhotoDetailModel photoDetailModel = (PhotoDetailModel) CollectionsKt.firstOrNull((List) arrayList7);
            if (photoDetailModel == null || (photo = photoDetailModel.getPhoto()) == null || (attachment = photo.getAttachment()) == null) {
                guid = null;
            } else {
                guid = attachment.getGuid();
            }
        }
        this._photoDetails.setValue(arrayList4);
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            arrayList8.add(((PhotoDetailViewModel) it4.next()).getModel().getValue());
        }
        for (Object obj3 : arrayList8) {
            AttachmentHeader attachment6 = ((PhotoDetailModel) obj3).getPhoto().getAttachment();
            if (Intrinsics.areEqual(attachment6 != null ? attachment6.getGuid() : null, guid)) {
                obj = obj3;
                break;
            }
        }
        PhotoDetailModel photoDetailModel2 = (PhotoDetailModel) obj;
        MutableStateFlow<SharedWorkfilePhotoViewerModel> mutableStateFlow = this._model;
        SharedWorkfilePhotoViewerModel value2 = mutableStateFlow.getValue();
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList9.add(((PhotoDetailViewModel) it5.next()).getModel().getValue());
        }
        mutableStateFlow.setValue(SharedWorkfilePhotoViewerModel.copy$default(value2, arrayList9, null, photoDetailModel2, false, guid == null, 10, null));
        getWorkfileViewModel().updateAttachments(updatedAttachments);
        if (photoDetailViewModel == null || (workfileFusionAICameraViewModel = this.workfileCameraViewModel) == null) {
            return;
        }
        workfileFusionAICameraViewModel.onPhotoDeleted$workfileCommon(deletedGuid, this._model.getValue().getDismissPhotoViewer());
    }

    private final AttachmentClassificationType resolvedClassification(WorkfilePhotoModel photoModel, AttachmentHeader attachment) {
        AttachmentClassificationType next;
        AttachmentClassificationType classification = attachment.getClassification();
        if (classification != null && classification != AttachmentClassificationType.Undefined) {
            return classification;
        }
        if (photoModel.getClassification() != AttachmentClassificationType.Undefined) {
            return photoModel.getClassification();
        }
        String strNormalizedAttachmentLabel$workfileCommon = normalizedAttachmentLabel$workfileCommon(attachment.getLabel());
        Iterator<AttachmentClassificationType> it = AttachmentClassificationType.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            AttachmentClassificationType attachmentClassificationType = next;
            if (attachmentClassificationType != AttachmentClassificationType.Undefined && Intrinsics.areEqual(attachmentClassificationType.getDisplayLabel(), strNormalizedAttachmentLabel$workfileCommon)) {
                return next;
            }
        }
        next = null;
        return next;
    }

    public final String normalizedAttachmentLabel$workfileCommon(String label) {
        String string;
        if (label == null || (string = StringsKt.trim((CharSequence) label).toString()) == null) {
            return null;
        }
        String strReplace = new Regex(" \\(\\d+\\)$").replace(string, "");
        if (strReplace != null) {
            return StringsKt.trim((CharSequence) strReplace).toString();
        }
        return null;
    }

    public final void onViewNextPhoto() {
        WorkfilePhotoModel photo;
        AttachmentHeader attachment;
        PhotoDetailModel currentPhotoDetail = this._model.getValue().getCurrentPhotoDetail();
        Object obj = null;
        String guid = (currentPhotoDetail == null || (photo = currentPhotoDetail.getPhoto()) == null || (attachment = photo.getAttachment()) == null) ? null : attachment.getGuid();
        List<PhotoDetailModel> photoDetails = this._model.getValue().getPhotoDetails();
        Iterator<PhotoDetailModel> it = photoDetails.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            AttachmentHeader attachment2 = it.next().getPhoto().getAttachment();
            if (Intrinsics.areEqual(attachment2 != null ? attachment2.getGuid() : null, guid)) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i + 1;
        List<PhotoDetailModel> list = photoDetails;
        int i3 = i2 < list.size() ? i2 : 0;
        if (list.isEmpty() || i3 < 0 || i3 >= list.size()) {
            return;
        }
        AttachmentHeader attachment3 = photoDetails.get(i3).getPhoto().getAttachment();
        String guid2 = attachment3 != null ? attachment3.getGuid() : null;
        List<PhotoDetailViewModel> value = this._photoDetails.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        Iterator<T> it2 = value.iterator();
        while (it2.hasNext()) {
            arrayList.add(((PhotoDetailViewModel) it2.next()).getModel().getValue());
        }
        for (Object obj2 : arrayList) {
            AttachmentHeader attachment4 = ((PhotoDetailModel) obj2).getPhoto().getAttachment();
            if (Intrinsics.areEqual(attachment4 != null ? attachment4.getGuid() : null, guid2)) {
                obj = obj2;
                break;
            }
        }
        this._model.setValue(SharedWorkfilePhotoViewerModel.copy$default(this.model.getValue(), null, null, (PhotoDetailModel) obj, false, false, 27, null));
    }

    public final void onViewPreviousPhoto() {
        WorkfilePhotoModel photo;
        AttachmentHeader attachment;
        PhotoDetailModel currentPhotoDetail = this.model.getValue().getCurrentPhotoDetail();
        Object obj = null;
        String guid = (currentPhotoDetail == null || (photo = currentPhotoDetail.getPhoto()) == null || (attachment = photo.getAttachment()) == null) ? null : attachment.getGuid();
        List<PhotoDetailModel> photoDetails = this._model.getValue().getPhotoDetails();
        Iterator<PhotoDetailModel> it = photoDetails.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            AttachmentHeader attachment2 = it.next().getPhoto().getAttachment();
            if (Intrinsics.areEqual(attachment2 != null ? attachment2.getGuid() : null, guid)) {
                break;
            } else {
                i++;
            }
        }
        int size = i - 1;
        if (size < 0) {
            size = photoDetails.size() - 1;
        }
        if (photoDetails.isEmpty()) {
            return;
        }
        AttachmentHeader attachment3 = photoDetails.get(size).getPhoto().getAttachment();
        String guid2 = attachment3 != null ? attachment3.getGuid() : null;
        List<PhotoDetailViewModel> value = this._photoDetails.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        Iterator<T> it2 = value.iterator();
        while (it2.hasNext()) {
            arrayList.add(((PhotoDetailViewModel) it2.next()).getModel().getValue());
        }
        for (Object obj2 : arrayList) {
            AttachmentHeader attachment4 = ((PhotoDetailModel) obj2).getPhoto().getAttachment();
            if (Intrinsics.areEqual(attachment4 != null ? attachment4.getGuid() : null, guid2)) {
                obj = obj2;
                break;
            }
        }
        this._model.setValue(SharedWorkfilePhotoViewerModel.copy$default(this.model.getValue(), null, null, (PhotoDetailModel) obj, false, false, 27, null));
    }

    public final void onPhotoSelected(String photoGuid) {
        Object obj;
        Object next;
        AttachmentHeader attachment;
        List<PhotoDetailViewModel> value = this._photoDetails.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(((PhotoDetailViewModel) it.next()).getModel().getValue());
        }
        Iterator it2 = arrayList.iterator();
        do {
            obj = null;
            if (it2.hasNext()) {
                next = it2.next();
                attachment = ((PhotoDetailModel) next).getPhoto().getAttachment();
            }
            MutableStateFlow<SharedWorkfilePhotoViewerModel> mutableStateFlow = this._model;
            mutableStateFlow.setValue(SharedWorkfilePhotoViewerModel.copy$default(mutableStateFlow.getValue(), null, null, (PhotoDetailModel) obj, false, false, 27, null));
        } while (!StringsKt.equals(attachment != null ? attachment.getGuid() : null, photoGuid, true));
        obj = next;
        MutableStateFlow<SharedWorkfilePhotoViewerModel> mutableStateFlow2 = this._model;
        mutableStateFlow2.setValue(SharedWorkfilePhotoViewerModel.copy$default(mutableStateFlow2.getValue(), null, null, (PhotoDetailModel) obj, false, false, 27, null));
    }

    @Override // com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader
    public Object downloadPhoto(String str, Continuation<? super byte[]> continuation) {
        return getAttachmentService().downloadBitmap(str, false, continuation);
    }

    public final void closeCamera() {
        this._model.setValue(SharedWorkfilePhotoViewerModel.copy$default(this.model.getValue(), null, null, null, false, false, 23, null));
    }
}
