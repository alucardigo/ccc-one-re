package com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart;

import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.EmptyPlatformDataDetectionEngineRegistry;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.PlatformDataDetectionEngineRegistry;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifactStatus;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifactType;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIAgentSession;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIViewModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.FusionAIAgentType;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModelFactory;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModelKt;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.google.firebase.messaging.Constants;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0018\u001a\u00020\u0019H\u0094@¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u0019J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020'J\u000e\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u001fJ\u000e\u0010*\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001aJ\u000e\u0010+\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001aJ\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00190-H\u0082@¢\u0006\u0002\u0010\u001aJ\u000e\u0010.\u001a\b\u0012\u0004\u0012\u00020'0-H\u0014J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020$0-H\u0014J\u0016\u00100\u001a\u00020\u00192\f\u00101\u001a\b\u0012\u0004\u0012\u00020'0-H\u0014J\u0016\u00102\u001a\u00020\u00192\f\u00103\u001a\b\u0012\u0004\u0012\u00020$0-H\u0014J\u0010\u00104\u001a\u00020\u00192\u0006\u00105\u001a\u000206H\u0014J\u0010\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u000209H\u0002J\u0012\u0010:\u001a\u0004\u0018\u00010;2\u0006\u00108\u001a\u000209H\u0002J0\u0010<\u001a\u00020\u00192\u0006\u00108\u001a\u00020\u001f2\u0006\u0010=\u001a\u00020>2\u0010\b\u0002\u0010?\u001a\n\u0018\u00010@j\u0004\u0018\u0001`AH\u0082@¢\u0006\u0002\u0010BR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006C"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartViewModel;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/core/BaseFusionAIViewModel;", "initialState", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartModel;", "parent", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIViewModel;", "platformDataDetectionEngineRegistry", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartModel;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIViewModel;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "shouldCachePhotos", "", "getShouldCachePhotos", "()Z", "cameraViewModel", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;", "getCameraViewModel", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDismissed", "getCachedArtifactImage", "", "key", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadArtifacts", "onClassifiedArtifactSelected", "classifiedArtifact", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIClassifiedPhotoArtifact;", "onArtifactSelected", "artifact", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "onVideoCaptured", "videoUrl", "runWorkflowSteps", "runAnalyzeVideoSubSteps2", "runAnalyzeVideoSubSteps1", "", "getCurrentArtifacts", "getCurrentClassifiedArtifacts", "updateArtifacts", "artifacts", "updateClassifiedArtifacts", "classifiedArtifacts", "onClassificationWorkflowUpdated", "classifiedCount", "", "isWorkflowStepCompleted", "stepId", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartWorkflowStepId;", "getWorkflowStep", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartWorkflowStep;", "updateWorkflowStep", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkflowStepStatus;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIWorkflowStepStatus;Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAIJumpstartViewModel extends BaseFusionAIViewModel {
    private final MutableStateFlow<FusionAIJumpstartModel> _model;
    private final FusionAICameraViewModel cameraViewModel;
    private final StateFlow<FusionAIJumpstartModel> model;
    private final FusionAIViewModel parent;
    private final PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel", f = "FusionAIJumpstartViewModel.kt", i = {}, l = {52}, m = "onActivated", n = {}, nl = {54}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAIJumpstartViewModel.this.onActivated(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$runAnalyzeVideoSubSteps2$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel", f = "FusionAIJumpstartViewModel.kt", i = {}, l = {199, ComposerKt.providerValuesKey, 204, 211, 215, 216, 223, 227, 228, 235, 239, 240}, m = "runAnalyzeVideoSubSteps2", n = {}, nl = {ComposerKt.providerValuesKey, 204, 210, 215, 216, 222, 227, 228, 234, 239, 240, 245}, s = {}, v = 2)
    static final class C08611 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C08611(Continuation<? super C08611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAIJumpstartViewModel.this.runAnalyzeVideoSubSteps2(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$runWorkflowSteps$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel", f = "FusionAIJumpstartViewModel.kt", i = {}, l = {155, 159, 160, Token.GENEXPR, Token.METHOD}, m = "runWorkflowSteps", n = {}, nl = {159, 160, Token.GENEXPR, Token.METHOD, 170}, s = {}, v = 2)
    static final class C08621 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C08621(Continuation<? super C08621> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAIJumpstartViewModel.this.runWorkflowSteps(this);
        }
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    protected boolean getShouldCachePhotos() {
        return true;
    }

    public FusionAIJumpstartViewModel(FusionAIJumpstartModel initialState, FusionAIViewModel parent, PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(platformDataDetectionEngineRegistry, "platformDataDetectionEngineRegistry");
        this.parent = parent;
        this.platformDataDetectionEngineRegistry = platformDataDetectionEngineRegistry;
        MutableStateFlow<FusionAIJumpstartModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        this.cameraViewModel = new FusionAICameraViewModel(FusionAICameraModelFactory.createInstance$default(new FusionAICameraModelFactory(), null, null, null, false, platformDataDetectionEngineRegistry, 15, null));
    }

    public /* synthetic */ FusionAIJumpstartViewModel(FusionAIJumpstartModel fusionAIJumpstartModel, FusionAIViewModel fusionAIViewModel, EmptyPlatformDataDetectionEngineRegistry emptyPlatformDataDetectionEngineRegistry, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fusionAIJumpstartModel, fusionAIViewModel, (i & 4) != 0 ? EmptyPlatformDataDetectionEngineRegistry.INSTANCE : emptyPlatformDataDetectionEngineRegistry);
    }

    public final StateFlow<FusionAIJumpstartModel> getModel() {
        return this.model;
    }

    public final FusionAICameraViewModel getCameraViewModel() {
        return this.cameraViewModel;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected Object onActivated(Continuation<? super Unit> continuation) {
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.label = 1;
            if (super.onActivated(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08572(null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onActivated$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onActivated$2", f = "FusionAIJumpstartViewModel.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, nl = {58}, s = {}, v = 2)
    static final class C08572 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C08572(Continuation<? super C08572> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAIJumpstartViewModel.this.new C08572(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08572) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (FusionAIJumpstartViewModel.this.parent.isSessionInProcess$fusionai(FusionAIJumpstartViewModel.this.getModel().getValue().getFusionSessionId())) {
                    this.label = 1;
                    if (FusionAIJumpstartViewModel.this.runWorkflowSteps(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public final void onDismissed() {
        this.cameraViewModel.onDismissed();
        String fusionSessionId = this.model.getValue().getFusionSessionId();
        if (fusionSessionId != null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FusionAIJumpstartViewModel$onDismissed$1$1(this, fusionSessionId, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$getCachedArtifactImage$2, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$getCachedArtifactImage$2", f = "FusionAIJumpstartViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ String $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAIJumpstartViewModel.this.new AnonymousClass2(this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return FusionAIJumpstartViewModel.this.getFileSystemCache().getBytes(this.$key);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object getCachedArtifactImage(String str, Continuation<? super byte[]> continuation) throws Exception {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$uploadArtifacts$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$uploadArtifacts$2", f = "FusionAIJumpstartViewModel.kt", i = {1, 1, 1, 1, 1}, l = {79, 83, 86}, m = "invokeSuspend", n = {"$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-FusionAIJumpstartViewModel$uploadArtifacts$2$1"}, nl = {82, 84, 87}, s = {"L$0", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    static final class C08642 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        C08642(Continuation<? super C08642> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAIJumpstartViewModel.this.new C08642(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08642) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x007b  */
        /* JADX WARN: Code duplicated, block: B:27:0x00cc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:29:? A[LOOP:0: B:16:0x0075->B:29:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0054, code lost:
        
            if (com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.updateWorkflowStep$default(r16.this$0, com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartWorkflowStepId.UploadArtifacts.getId(), com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIWorkflowStepStatus.Started, null, r16, 4, null) == r1) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x00ca, code lost:
        
            if (com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.updateWorkflowStep$default(r16.this$0, com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartWorkflowStepId.UploadArtifacts.getId(), com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIWorkflowStepStatus.Completed, null, r16, 4, null) == r1) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 208
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.C08642.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object uploadArtifacts(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C08642(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void onClassifiedArtifactSelected(FusionAIClassifiedPhotoArtifact classifiedArtifact) {
        Intrinsics.checkNotNullParameter(classifiedArtifact, "classifiedArtifact");
        this._model.setValue(FusionAIJumpstartModel.copy$default(this.model.getValue(), false, null, null, null, null, null, null, null, classifiedArtifact, 127, null));
    }

    public final void onArtifactSelected(FusionAIArtifact artifact) {
        Intrinsics.checkNotNullParameter(artifact, "artifact");
        this._model.setValue(FusionAIJumpstartModel.copy$default(this.model.getValue(), false, null, null, null, null, null, null, artifact, null, 127, null));
    }

    public final void onVideoCaptured(String videoUrl) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        FusionAIArtifact fusionAIArtifact = new FusionAIArtifact(Uuid.INSTANCE.random().toString(), FusionAIArtifactType.Video, "Video", Float.valueOf(1.0f), videoUrl, null, FusionAIArtifactStatus.New, 32, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08591(fusionAIArtifact, CollectionsKt.plus((Collection<? extends FusionAIArtifact>) this.model.getValue().getArtifacts(), fusionAIArtifact), null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onVideoCaptured$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onVideoCaptured$1", f = "FusionAIJumpstartViewModel.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, nl = {119}, s = {}, v = 2)
    static final class C08591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FusionAIArtifact $artifact;
        final /* synthetic */ List<FusionAIArtifact> $artifacts;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08591(FusionAIArtifact fusionAIArtifact, List<FusionAIArtifact> list, Continuation<? super C08591> continuation) {
            super(2, continuation);
            this.$artifact = fusionAIArtifact;
            this.$artifacts = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAIJumpstartViewModel.this.new C08591(this.$artifact, this.$artifacts, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objStartFusionSession;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    objStartFusionSession = FusionAIJumpstartViewModel.this.parent.startFusionSession(FusionAIAgentType.JumpstartAgent, this);
                    if (objStartFusionSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objStartFusionSession = obj;
                }
                FusionAIAgentSession fusionAIAgentSession = (FusionAIAgentSession) objStartFusionSession;
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(FusionAIJumpstartViewModel.this), null, null, new C01121(FusionAIJumpstartViewModel.this, this.$artifacts, this.$artifact, fusionAIAgentSession, null), 3, null);
                FusionAIJumpstartViewModel.this._model.setValue(FusionAIJumpstartModel.copy$default(FusionAIJumpstartViewModel.this.getModel().getValue(), false, fusionAIAgentSession.getSessionId(), this.$artifacts, null, null, null, null, FusionAIArtifact.copy$default(this.$artifact, null, null, null, null, null, null, FusionAIArtifactStatus.Uploaded, 63, null), null, 120, null));
            } catch (Exception e) {
                TracerKt.getTracerX().traceError("Failed to start FusionAi session", e);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onVideoCaptured$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onVideoCaptured$1$1", f = "FusionAIJumpstartViewModel.kt", i = {}, l = {120, 129}, m = "invokeSuspend", n = {}, nl = {122, 133}, s = {}, v = 2)
        static final class C01121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FusionAIArtifact $artifact;
            final /* synthetic */ List<FusionAIArtifact> $artifacts;
            final /* synthetic */ FusionAIAgentSession $session;
            int label;
            final /* synthetic */ FusionAIJumpstartViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01121(FusionAIJumpstartViewModel fusionAIJumpstartViewModel, List<FusionAIArtifact> list, FusionAIArtifact fusionAIArtifact, FusionAIAgentSession fusionAIAgentSession, Continuation<? super C01121> continuation) {
                super(2, continuation);
                this.this$0 = fusionAIJumpstartViewModel;
                this.$artifacts = list;
                this.$artifact = fusionAIArtifact;
                this.$session = fusionAIAgentSession;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01121(this.this$0, this.$artifacts, this.$artifact, this.$session, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0082, code lost:
            
                if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.C08591.C01121.C01131(r19.this$0, r19.$session, null), r19) == r1) goto L17;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r20) {
                /*
                    r19 = this;
                    r0 = r19
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L21
                    if (r2 == r4) goto L1d
                    if (r2 != r3) goto L15
                    kotlin.ResultKt.throwOnFailure(r20)     // Catch: java.lang.Exception -> L85
                    goto L8f
                L15:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r1)
                    throw r0
                L1d:
                    kotlin.ResultKt.throwOnFailure(r20)
                    goto L32
                L21:
                    kotlin.ResultKt.throwOnFailure(r20)
                    com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel r2 = r0.this$0
                    r5 = r0
                    kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                    r0.label = r4
                    java.lang.Object r2 = r2.uploadArtifacts(r5)
                    if (r2 != r1) goto L32
                    goto L84
                L32:
                    com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel r2 = r0.this$0
                    kotlinx.coroutines.flow.MutableStateFlow r2 = com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.access$get_model$p(r2)
                    com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel r4 = r0.this$0
                    kotlinx.coroutines.flow.StateFlow r4 = r4.getModel()
                    java.lang.Object r4 = r4.getValue()
                    r5 = r4
                    com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartModel r5 = (com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartModel) r5
                    java.util.List<com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact> r8 = r0.$artifacts
                    com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact r9 = r0.$artifact
                    com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifactStatus r16 = com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifactStatus.Uploaded
                    r17 = 63
                    r18 = 0
                    r10 = 0
                    r11 = 0
                    r12 = 0
                    r13 = 0
                    r14 = 0
                    r15 = 0
                    com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact r13 = com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact.copy$default(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
                    r15 = 123(0x7b, float:1.72E-43)
                    r16 = 0
                    r6 = 0
                    r7 = 0
                    r9 = 0
                    com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartModel r4 = com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartModel.copy$default(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                    r2.setValue(r4)
                    kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Exception -> L85
                    kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2     // Catch: java.lang.Exception -> L85
                    com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onVideoCaptured$1$1$1 r4 = new com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onVideoCaptured$1$1$1     // Catch: java.lang.Exception -> L85
                    com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel r5 = r0.this$0     // Catch: java.lang.Exception -> L85
                    com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIAgentSession r6 = r0.$session     // Catch: java.lang.Exception -> L85
                    r7 = 0
                    r4.<init>(r5, r6, r7)     // Catch: java.lang.Exception -> L85
                    kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4     // Catch: java.lang.Exception -> L85
                    r5 = r0
                    kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Exception -> L85
                    r0.label = r3     // Catch: java.lang.Exception -> L85
                    java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r5)     // Catch: java.lang.Exception -> L85
                    if (r0 != r1) goto L8f
                L84:
                    return r1
                L85:
                    r0 = move-exception
                    com.cccis.cccone.xrfmobile.core.tracing.Tracer r1 = com.cccis.cccone.xrfmobile.core.tracing.TracerKt.getTracerX()
                    java.lang.String r2 = "Failed to start FusionAi session"
                    r1.traceError(r2, r0)
                L8f:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.C08591.C01121.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onVideoCaptured$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onVideoCaptured$1$1$1", f = "FusionAIJumpstartViewModel.kt", i = {}, l = {130, 131}, m = "invokeSuspend", n = {}, nl = {131, 132}, s = {}, v = 2)
            static final class C01131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ FusionAIAgentSession $session;
                int label;
                final /* synthetic */ FusionAIJumpstartViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01131(FusionAIJumpstartViewModel fusionAIJumpstartViewModel, FusionAIAgentSession fusionAIAgentSession, Continuation<? super C01131> continuation) {
                    super(2, continuation);
                    this.this$0 = fusionAIJumpstartViewModel;
                    this.$session = fusionAIAgentSession;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C01131(this.this$0, this.$session, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C01131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
                
                    if (r4.this$0.parent.endFusionSession(r4.$session.getSessionId(), r4) == r0) goto L15;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    /*
                        r4 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r4.label
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L1e
                        if (r1 == r3) goto L1a
                        if (r1 != r2) goto L12
                        kotlin.ResultKt.throwOnFailure(r5)
                        goto L47
                    L12:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L1a:
                        kotlin.ResultKt.throwOnFailure(r5)
                        goto L2f
                    L1e:
                        kotlin.ResultKt.throwOnFailure(r5)
                        com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel r5 = r4.this$0
                        r1 = r4
                        kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                        r4.label = r3
                        java.lang.Object r5 = com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.access$runWorkflowSteps(r5, r1)
                        if (r5 != r0) goto L2f
                        goto L46
                    L2f:
                        com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel r5 = r4.this$0
                        com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIViewModel r5 = com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.access$getParent$p(r5)
                        com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIAgentSession r1 = r4.$session
                        java.lang.String r1 = r1.getSessionId()
                        r3 = r4
                        kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                        r4.label = r2
                        java.lang.Object r4 = r5.endFusionSession(r1, r3)
                        if (r4 != r0) goto L47
                    L46:
                        return r0
                    L47:
                        kotlin.Unit r4 = kotlin.Unit.INSTANCE
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.C08591.C01121.C01131.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[PHI: r0
  0x0094: PHI (r0v5 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel) = 
  (r0v0 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r0v4 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r0v0 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
 binds: [B:23:0x005d, B:31:0x0091, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x009d A[PHI: r0
  0x009d: PHI (r0v6 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel) = 
  (r0v5 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r0v0 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
 binds: [B:34:0x009a, B:18:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a3, code lost:
    
        if (r0.runAnalyzeVideoSubSteps2(r4) == r7) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runWorkflowSteps(kotlin.coroutines.Continuation<? super kotlin.Unit> r65) {
        /*
            Method dump skipped, instruction units count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.runWorkflowSteps(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x009f A[PHI: r1
  0x009f: PHI (r1v4 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel) = 
  (r1v2 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r1v5 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
 binds: [B:30:0x009b, B:22:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6 A[PHI: r1
  0x00b6: PHI (r1v6 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel) = 
  (r1v4 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r1v7 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
 binds: [B:33:0x00b1, B:35:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4 A[PHI: r1
  0x00d4: PHI (r1v8 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel) = 
  (r1v6 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r1v9 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
 binds: [B:39:0x00d0, B:20:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1 A[PHI: r1
  0x00e1: PHI (r1v10 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel) = 
  (r1v8 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r1v11 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
 binds: [B:42:0x00dd, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7 A[PHI: r1
  0x00f7: PHI (r1v12 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel) = 
  (r1v6 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r1v10 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r1v13 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
 binds: [B:37:0x00bc, B:45:0x00f3, B:18:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:52:0x0114 A[PHI: r1
  0x0114: PHI (r1v14 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel) = 
  (r1v12 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r1v15 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
 binds: [B:50:0x0111, B:17:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0121 A[PHI: r1
  0x0121: PHI (r1v16 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel) = 
  (r1v14 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r1v17 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
 binds: [B:53:0x011e, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0137 A[PHI: r1
  0x0137: PHI (r1v18 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel) = 
  (r1v12 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r1v16 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r1v19 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
 binds: [B:48:0x00fd, B:56:0x0134, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x013f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0155 A[PHI: r1
  0x0155: PHI (r1v20 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel) = 
  (r1v18 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r1v21 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
 binds: [B:61:0x0152, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0162 A[PHI: r1
  0x0162: PHI (r1v22 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel) = 
  (r1v20 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
  (r1v23 com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel)
 binds: [B:64:0x015f, B:13:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x017b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0175, code lost:
    
        if (updateWorkflowStep$default(r1, r2, r3, null, r5, 4, null) == r0) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runAnalyzeVideoSubSteps2(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel.runAnalyzeVideoSubSteps2(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$runAnalyzeVideoSubSteps1$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$runAnalyzeVideoSubSteps1$2", f = "FusionAIJumpstartViewModel.kt", i = {0, 0, 0}, l = {274}, m = "invokeSuspend", n = {"$this$coroutineScope", "labelPhotos", "decodeVin"}, nl = {-1}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C08602 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Unit>>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C08602(Continuation<? super C08602> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08602 c08602 = FusionAIJumpstartViewModel.this.new C08602(continuation);
            c08602.L$0 = obj;
            return c08602;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Unit>> continuation) {
            return ((C08602) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new FusionAIJumpstartViewModel$runAnalyzeVideoSubSteps1$2$labelPhotos$1(FusionAIJumpstartViewModel.this, null), 3, null);
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new FusionAIJumpstartViewModel$runAnalyzeVideoSubSteps1$2$decodeVin$1(FusionAIJumpstartViewModel.this, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
            this.label = 1;
            Object objAwaitAll = AwaitKt.awaitAll(new Deferred[]{deferredAsync$default, deferredAsync$default2}, this);
            return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object runAnalyzeVideoSubSteps1(Continuation<? super List<Unit>> continuation) {
        return CoroutineScopeKt.coroutineScope(new C08602(null), continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    protected List<FusionAIArtifact> getCurrentArtifacts() {
        return this.model.getValue().getArtifacts();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    protected List<FusionAIClassifiedPhotoArtifact> getCurrentClassifiedArtifacts() {
        return this.model.getValue().getClassifiedArtifacts();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    protected void updateArtifacts(List<FusionAIArtifact> artifacts) {
        Intrinsics.checkNotNullParameter(artifacts, "artifacts");
        this._model.setValue(FusionAIJumpstartModel.copy$default(this.model.getValue(), false, null, artifacts, null, null, null, null, null, null, TypedValues.PositionType.TYPE_PERCENT_Y, null));
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    protected void updateClassifiedArtifacts(List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts) {
        Intrinsics.checkNotNullParameter(classifiedArtifacts, "classifiedArtifacts");
        this._model.setValue(FusionAIJumpstartModel.copy$default(this.model.getValue(), false, null, null, classifiedArtifacts, null, null, null, null, null, TypedValues.PositionType.TYPE_PERCENT_WIDTH, null));
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.viewModels.core.BaseFusionAIViewModel
    protected void onClassificationWorkflowUpdated(int classifiedCount) {
        List<PhotoPredictionClassification> poiClassifications = FusionAICameraViewModelKt.getPoiClassifications();
        List<FusionAIClassifiedPhotoArtifact> classifiedArtifacts = this.model.getValue().getClassifiedArtifacts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(classifiedArtifacts, 10));
        Iterator<T> it = classifiedArtifacts.iterator();
        while (it.hasNext()) {
            arrayList.add(((FusionAIClassifiedPhotoArtifact) it.next()).getClassification());
        }
        Set set = CollectionsKt.toSet(arrayList);
        List<PhotoPredictionClassification> list = poiClassifications;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (!set.contains((PhotoPredictionClassification) it2.next())) {
                    return;
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08582(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onClassificationWorkflowUpdated$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$onClassificationWorkflowUpdated$2", f = "FusionAIJumpstartViewModel.kt", i = {}, l = {303}, m = "invokeSuspend", n = {}, nl = {307}, s = {}, v = 2)
    static final class C08582 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C08582(Continuation<? super C08582> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAIJumpstartViewModel.this.new C08582(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08582) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FusionAIJumpstartViewModel.updateWorkflowStep$default(FusionAIJumpstartViewModel.this, FusionAIJumpstartWorkflowStepId.ClassifyPhotos.getId(), FusionAIWorkflowStepStatus.Completed, null, this, 4, null) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isWorkflowStepCompleted(FusionAIJumpstartWorkflowStepId stepId) {
        FusionAIJumpstartWorkflowStep workflowStep = getWorkflowStep(stepId);
        return (workflowStep != null ? workflowStep.getStatus() : null) == FusionAIWorkflowStepStatus.Completed;
    }

    private final FusionAIJumpstartWorkflowStep getWorkflowStep(FusionAIJumpstartWorkflowStepId stepId) {
        Object next;
        Iterator<T> it = this.model.getValue().getWorkflowSteps().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((FusionAIJumpstartWorkflowStep) next).getId(), stepId.getId())) {
                return (FusionAIJumpstartWorkflowStep) next;
            }
        }
        next = null;
        return (FusionAIJumpstartWorkflowStep) next;
    }

    static /* synthetic */ Object updateWorkflowStep$default(FusionAIJumpstartViewModel fusionAIJumpstartViewModel, String str, FusionAIWorkflowStepStatus fusionAIWorkflowStepStatus, Exception exc, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            exc = null;
        }
        return fusionAIJumpstartViewModel.updateWorkflowStep(str, fusionAIWorkflowStepStatus, exc, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$updateWorkflowStep$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAIJumpstartViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart.FusionAIJumpstartViewModel$updateWorkflowStep$2", f = "FusionAIJumpstartViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C08632 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FusionAIWorkflowStepStatus $status;
        final /* synthetic */ String $stepId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08632(String str, FusionAIWorkflowStepStatus fusionAIWorkflowStepStatus, Continuation<? super C08632> continuation) {
            super(2, continuation);
            this.$stepId = str;
            this.$status = fusionAIWorkflowStepStatus;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAIJumpstartViewModel.this.new C08632(this.$stepId, this.$status, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08632) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<FusionAIJumpstartWorkflowStep> workflowSteps = FusionAIJumpstartViewModel.this.getModel().getValue().getWorkflowSteps();
            String str = this.$stepId;
            FusionAIWorkflowStepStatus fusionAIWorkflowStepStatus = this.$status;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(workflowSteps, 10));
            for (FusionAIJumpstartWorkflowStep fusionAIJumpstartWorkflowStepCopy$default : workflowSteps) {
                if (Intrinsics.areEqual(fusionAIJumpstartWorkflowStepCopy$default.getId(), str)) {
                    fusionAIJumpstartWorkflowStepCopy$default = FusionAIJumpstartWorkflowStep.copy$default(fusionAIJumpstartWorkflowStepCopy$default, null, null, fusionAIWorkflowStepStatus, null, 11, null);
                }
                arrayList.add(fusionAIJumpstartWorkflowStepCopy$default);
            }
            FusionAIJumpstartViewModel.this._model.setValue(FusionAIJumpstartModel.copy$default(FusionAIJumpstartViewModel.this.getModel().getValue(), false, null, null, null, arrayList, null, null, null, null, 495, null));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateWorkflowStep(String str, FusionAIWorkflowStepStatus fusionAIWorkflowStepStatus, Exception exc, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C08632(str, fusionAIWorkflowStepStatus, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
