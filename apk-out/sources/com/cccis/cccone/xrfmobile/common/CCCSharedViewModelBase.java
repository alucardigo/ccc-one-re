package com.cccis.cccone.xrfmobile.common;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.messaging.EventBus;
import com.cccis.cccone.xrfmobile.core.pendo.IPendoService;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.IViewModel;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: CCCSharedViewModelBase.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010#\u001a\u00020$H\u0096@¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020$H\u0016J\b\u0010'\u001a\u00020$H\u0014J\u000e\u0010(\u001a\u00020$H\u0094@¢\u0006\u0002\u0010%J\u0006\u0010)\u001a\u00020$J\b\u0010*\u001a\u00020$H\u0014R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00108DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0013\u001a\u00020\u00148DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u001a8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b \u0010!¨\u0006+"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/cccone/xrfmobile/core/ui/IViewModel;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "_isActivated", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isActivated", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "setActivated", "(Lkotlinx/coroutines/flow/StateFlow;)V", "hasBeenCleared", "appViewModel", "Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "analyticsService", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "analyticsService$delegate", "Lkotlin/Lazy;", "pendoService", "Lcom/cccis/cccone/xrfmobile/core/pendo/IPendoService;", "getPendoService", "()Lcom/cccis/cccone/xrfmobile/core/pendo/IPendoService;", "pendoService$delegate", "eventBus", "Lcom/cccis/cccone/xrfmobile/core/messaging/EventBus;", "getEventBus", "()Lcom/cccis/cccone/xrfmobile/core/messaging/EventBus;", "eventBus$delegate", RemoteConfigComponent.ACTIVATE_FILE_NAME, "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deactivate", "onDeactivated", "onActivated", "clearSharedViewModel", "onCleared", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CCCSharedViewModelBase extends ViewModel implements IViewModel, KoinComponent {
    private MutableStateFlow<Boolean> _isActivated;

    /* JADX INFO: renamed from: analyticsService$delegate, reason: from kotlin metadata */
    private final Lazy analyticsService;

    /* JADX INFO: renamed from: eventBus$delegate, reason: from kotlin metadata */
    private final Lazy eventBus;
    private boolean hasBeenCleared;
    private StateFlow<Boolean> isActivated;

    /* JADX INFO: renamed from: pendoService$delegate, reason: from kotlin metadata */
    private final Lazy pendoService;

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase$activate$1, reason: invalid class name */
    /* JADX INFO: compiled from: CCCSharedViewModelBase.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase", f = "CCCSharedViewModelBase.kt", i = {0}, l = {46}, m = "activate$suspendImpl", n = {"$this"}, nl = {51}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CCCSharedViewModelBase.activate$suspendImpl(CCCSharedViewModelBase.this, this);
        }
    }

    @Override // com.cccis.cccone.xrfmobile.core.ui.IViewModel
    public Object activate(Continuation<? super Unit> continuation) throws Exception {
        return activate$suspendImpl(this, continuation);
    }

    protected Object onActivated(Continuation<? super Unit> continuation) {
        return onActivated$suspendImpl(this, continuation);
    }

    protected void onDeactivated() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CCCSharedViewModelBase() {
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._isActivated = MutableStateFlow;
        this.isActivated = FlowKt.asStateFlow(MutableStateFlow);
        final CCCSharedViewModelBase cCCSharedViewModelBase = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = null == true ? 1 : 0;
        this.analyticsService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IAnalyticsService>() { // from class: com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IAnalyticsService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = cCCSharedViewModelBase;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IAnalyticsService.class), qualifier2, function0);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode2 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr2 = null == true ? 1 : 0;
        final Object[] objArr3 = null == true ? 1 : 0;
        this.pendoService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode2, (Function0) new Function0<IPendoService>() { // from class: com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.core.pendo.IPendoService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IPendoService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = cCCSharedViewModelBase;
                Qualifier qualifier2 = objArr2;
                Function0<? extends ParametersHolder> function0 = objArr3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IPendoService.class), qualifier2, function0);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode3 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr4 = null == true ? 1 : 0;
        final Object[] objArr5 = null == true ? 1 : 0;
        this.eventBus = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode3, (Function0) new Function0<EventBus>() { // from class: com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.core.messaging.EventBus, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final EventBus invoke() {
                Scope rootScope;
                KoinComponent koinComponent = cCCSharedViewModelBase;
                Qualifier qualifier2 = objArr4;
                Function0<? extends ParametersHolder> function0 = objArr5;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(EventBus.class), qualifier2, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    public final StateFlow<Boolean> isActivated() {
        return this.isActivated;
    }

    public final void setActivated(StateFlow<Boolean> stateFlow) {
        Intrinsics.checkNotNullParameter(stateFlow, "<set-?>");
        this.isActivated = stateFlow;
    }

    protected final SharedAppViewModel getAppViewModel() {
        Scope rootScope;
        CCCSharedViewModelBase cCCSharedViewModelBase = this;
        if (cCCSharedViewModelBase instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) cCCSharedViewModelBase).getScope();
        } else {
            rootScope = cCCSharedViewModelBase.getKoin().getScopeRegistry().getRootScope();
        }
        return (SharedAppViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null);
    }

    protected final IAnalyticsService getAnalyticsService() {
        return (IAnalyticsService) this.analyticsService.getValue();
    }

    protected final IPendoService getPendoService() {
        return (IPendoService) this.pendoService.getValue();
    }

    protected final EventBus getEventBus() {
        return (EventBus) this.eventBus.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object, kotlin.Unit] */
    static /* synthetic */ Object activate$suspendImpl(CCCSharedViewModelBase cCCSharedViewModelBase, Continuation<? super Unit> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        ?? r4;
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
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (((CCCSharedViewModelBase) cCCSharedViewModelBase)._isActivated.getValue().booleanValue()) {
                        return Unit.INSTANCE;
                    }
                    cCCSharedViewModelBase.getEventBus().register(cCCSharedViewModelBase);
                    anonymousClass1.L$0 = cCCSharedViewModelBase;
                    anonymousClass1.label = 1;
                    Object objOnActivated = cCCSharedViewModelBase.onActivated(anonymousClass1);
                    r4 = cCCSharedViewModelBase;
                    if (objOnActivated == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    CCCSharedViewModelBase cCCSharedViewModelBase2 = (CCCSharedViewModelBase) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj);
                    r4 = cCCSharedViewModelBase2;
                }
                ((CCCSharedViewModelBase) r4)._isActivated.setValue(Boxing.boxBoolean(true));
                cCCSharedViewModelBase = Unit.INSTANCE;
                return cCCSharedViewModelBase;
            } catch (Exception e) {
                throw e;
            }
        } catch (Throwable th) {
            ((CCCSharedViewModelBase) cCCSharedViewModelBase)._isActivated.setValue(Boxing.boxBoolean(true));
            throw th;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.core.ui.IViewModel
    public void deactivate() {
        if (this._isActivated.getValue().booleanValue()) {
            onDeactivated();
            this._isActivated.setValue(false);
        }
    }

    static /* synthetic */ Object onActivated$suspendImpl(CCCSharedViewModelBase cCCSharedViewModelBase, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    public final void clearSharedViewModel() {
        if (this.hasBeenCleared) {
            return;
        }
        this.hasBeenCleared = true;
        CCCSharedViewModelBase cCCSharedViewModelBase = this;
        if (CoroutineScopeKt.isActive(ViewModelKt.getViewModelScope(cCCSharedViewModelBase))) {
            CoroutineScopeKt.cancel$default(ViewModelKt.getViewModelScope(cCCSharedViewModelBase), "Cancelling viewModelScope for the iOS target. " + this, null, 2, null);
            ITracer.traceDebug$default(TracerKt.getTracerX(), this + " viewModelScope has been cancelled", null, 2, null);
        }
        getEventBus().unregister(this);
        deactivate();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        clearSharedViewModel();
    }
}
