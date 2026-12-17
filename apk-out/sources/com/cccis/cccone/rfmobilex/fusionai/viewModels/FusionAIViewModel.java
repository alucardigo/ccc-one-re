package com.cccis.cccone.rfmobilex.fusionai.viewModels;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhaseKt;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.FusionAIAgentType;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;
import org.hildan.krossbow.stomp.headers.HeaderNames;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: FusionAIViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010!J\"\u0010\"\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00172\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0002\u0010$J\u0018\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020'H\u0080@¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0002\b-R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006."}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIModel;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "fileSystemCache", "Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "getFileSystemCache", "()Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "fileSystemCache$delegate", "Lkotlin/Lazy;", "onAgentSelected", "", "agent", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentType;", "savedState", "", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endFusionSession", "sessionId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startFusionSession", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIAgentSession;", "agentType", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveFusionSession", RemoteConfigConstants.ResponseFieldKey.STATE, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadArtifact", "artifact", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;", "uploadArtifact$fusionai", "(Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/FusionAIArtifact;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSessionInProcess", "", "fusionSessionId", "isSessionInProcess$fusionai", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAIViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<FusionAIModel> _model;

    /* JADX INFO: renamed from: fileSystemCache$delegate, reason: from kotlin metadata */
    private final Lazy fileSystemCache;
    private final StateFlow<FusionAIModel> model;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIViewModel$startFusionSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAIViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIViewModel", f = "FusionAIViewModel.kt", i = {0, 0, 0}, l = {77}, m = "startFusionSession", n = {"agentType", "now", HeaderNames.SESSION}, nl = {78}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAIViewModel.this.startFusionSession(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FusionAIViewModel(FusionAIModel initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        MutableStateFlow<FusionAIModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        final FusionAIViewModel fusionAIViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.fileSystemCache = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<ISecureFileSystemCache>() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ISecureFileSystemCache invoke() {
                Scope rootScope;
                KoinComponent koinComponent = fusionAIViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ISecureFileSystemCache.class), qualifier2, function0);
            }
        });
    }

    public final StateFlow<FusionAIModel> getModel() {
        return this.model;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ISecureFileSystemCache getFileSystemCache() {
        return (ISecureFileSystemCache) this.fileSystemCache.getValue();
    }

    public static /* synthetic */ Object onAgentSelected$default(FusionAIViewModel fusionAIViewModel, FusionAIAgentType fusionAIAgentType, String str, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 2) != 0) {
            str = null;
        }
        return fusionAIViewModel.onAgentSelected(fusionAIAgentType, str, continuation);
    }

    public final Object onAgentSelected(FusionAIAgentType fusionAIAgentType, String str, Continuation<? super Unit> continuation) throws Exception {
        this._model.setValue(FusionAIModel.copy$default(this.model.getValue(), null, null, fusionAIAgentType, str, 3, null));
        return Unit.INSTANCE;
    }

    public final Object endFusionSession(String str, Continuation<? super Unit> continuation) throws Exception {
        Object next;
        Iterator<T> it = this.model.getValue().getSessions().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((FusionAIAgentSession) next).getSessionId(), str));
        FusionAIAgentSession fusionAIAgentSession = (FusionAIAgentSession) next;
        if (fusionAIAgentSession != null) {
            MutableStateFlow<FusionAIModel> mutableStateFlow = this._model;
            FusionAIModel value = this.model.getValue();
            List<FusionAIAgentSession> sessions = this.model.getValue().getSessions();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sessions, 10));
            for (FusionAIAgentSession fusionAIAgentSessionCopy$default : sessions) {
                if (Intrinsics.areEqual(fusionAIAgentSessionCopy$default.getSessionId(), str)) {
                    fusionAIAgentSessionCopy$default = FusionAIAgentSession.copy$default(fusionAIAgentSession, null, RepairPhaseKt.CompletedPhaseName, null, null, DateTime_ExtKt.now(LocalDateTime.INSTANCE), null, null, 109, null);
                }
                arrayList.add(fusionAIAgentSessionCopy$default);
            }
            mutableStateFlow.setValue(FusionAIModel.copy$default(value, null, arrayList, null, null, 1, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object startFusionSession(FusionAIAgentType fusionAIAgentType, Continuation<? super FusionAIAgentSession> continuation) throws Exception {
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            FusionAIAgentSession fusionAIAgentSession = (FusionAIAgentSession) anonymousClass2.L$2;
            ResultKt.throwOnFailure(obj);
            return fusionAIAgentSession;
        }
        ResultKt.throwOnFailure(obj);
        LocalDateTime localDateTimeNow = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
        FusionAIAgentSession fusionAIAgentSession2 = new FusionAIAgentSession((String) null, "Processing", fusionAIAgentType, localDateTimeNow, (LocalDateTime) null, localDateTimeNow, (String) null, 65, (DefaultConstructorMarker) null);
        this._model.setValue(FusionAIModel.copy$default(this.model.getValue(), null, CollectionsKt.plus((Collection<? extends FusionAIAgentSession>) this.model.getValue().getSessions(), fusionAIAgentSession2), null, null, 13, null));
        String sessionId = fusionAIAgentSession2.getSessionId();
        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(fusionAIAgentType);
        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(localDateTimeNow);
        anonymousClass2.L$2 = fusionAIAgentSession2;
        anonymousClass2.label = 1;
        return saveFusionSession$default(this, sessionId, null, anonymousClass2, 2, null) == coroutine_suspended ? coroutine_suspended : fusionAIAgentSession2;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIViewModel$save$2, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAIViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIViewModel$save$2", f = "FusionAIViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAIViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Scope rootScope;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            KoinComponent koinComponent = FusionAIViewModel.this;
            if (koinComponent instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) koinComponent).getScope();
            } else {
                rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
            }
            ((ISecureFileSystemCache) rootScope.get(Reflection.getOrCreateKotlinClass(ISecureFileSystemCache.class), null, null)).set(FusionAIViewModelKt.getFusionAIStateKey(), FusionAIViewModel.this.getModel().getValue(), FusionAIModel.INSTANCE.serializer());
            return Unit.INSTANCE;
        }
    }

    public final Object save(Continuation<? super Unit> continuation) throws Exception {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static /* synthetic */ Object saveFusionSession$default(FusionAIViewModel fusionAIViewModel, String str, String str2, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return fusionAIViewModel.saveFusionSession(str, str2, continuation);
    }

    public final Object saveFusionSession(String str, String str2, Continuation<? super Unit> continuation) throws Exception {
        Object next;
        Iterator<T> it = this.model.getValue().getSessions().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((FusionAIAgentSession) next).getSessionId(), str));
        if (((FusionAIAgentSession) next) == null) {
            throw new CCCException("Cannot find Fusion Session by Id: " + str, null, 2, null);
        }
        List<FusionAIAgentSession> sessions = this.model.getValue().getSessions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sessions, 10));
        for (FusionAIAgentSession fusionAIAgentSessionCopy$default : sessions) {
            if (Intrinsics.areEqual(fusionAIAgentSessionCopy$default.getSessionId(), str)) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Saved Session State for sessionId: " + str + ", state = " + str2, null, 2, null);
                fusionAIAgentSessionCopy$default = FusionAIAgentSession.copy$default(fusionAIAgentSessionCopy$default, null, null, null, null, null, null, str2, 63, null);
            }
            arrayList.add(fusionAIAgentSessionCopy$default);
        }
        this._model.setValue(FusionAIModel.copy$default(this.model.getValue(), null, arrayList, null, null, 13, null));
        Object objSave = save(continuation);
        return objSave == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSave : Unit.INSTANCE;
    }

    public final Object uploadArtifact$fusionai(FusionAIArtifact fusionAIArtifact, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new FusionAIViewModel$uploadArtifact$2(fusionAIArtifact, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final boolean isSessionInProcess$fusionai(String fusionSessionId) {
        Object next;
        Iterator<T> it = this.model.getValue().getSessions().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((FusionAIAgentSession) next).getSessionId(), fusionSessionId));
        FusionAIAgentSession fusionAIAgentSession = (FusionAIAgentSession) next;
        return Intrinsics.areEqual(fusionAIAgentSession != null ? fusionAIAgentSession.getStatus() : null, "Processing");
    }
}
