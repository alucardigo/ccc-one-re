package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType;

import com.cccis.cccone.domainObjects.rfcloud.workfileSearch.WorkfileSearchResult;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchVoidReasonType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchLaborAccount;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchRequest;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResult;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.PunchProcessType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.PunchFlowConfig;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunchScopes;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.common.services.IWorkfileSearchService;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.uuid.Uuid;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.ScopedInstanceFactory;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.registry.InstanceRegistry;
import org.koin.core.scope.Scope;
import org.koin.ext.KClassExtKt;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: SelectPunchTypeViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u00107\u001a\u000208H\u0014J\u000e\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020%J\u0016\u0010;\u001a\u0002082\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010=J\u0014\u0010>\u001a\u0002082\f\u0010?\u001a\b\u0012\u0004\u0012\u00020%0@J\u001a\u0010A\u001a\u0002082\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190=0@J\u0010\u0010B\u001a\u0002082\b\u0010\u001c\u001a\u0004\u0018\u00010\bJ\u0006\u0010C\u001a\u000208J\u0006\u0010D\u001a\u000208J\u000e\u0010E\u001a\u000208H\u0086@¢\u0006\u0002\u0010FJ\u000e\u0010G\u001a\u000208H\u0086@¢\u0006\u0002\u0010FR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\nR\u0014\u0010\"\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\nR\u0013\u0010$\u001a\u0004\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0010\u001a\u0004\b*\u0010+R\u001b\u0010-\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u0010\u001a\u0004\b/\u00100R\u001b\u00102\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u0010\u001a\u0004\b4\u00105¨\u0006H"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "Lorg/koin/core/component/KoinScopeComponent;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;)V", "scopeId", "", "getScopeId", "()Ljava/lang/String;", "scope", "Lorg/koin/core/scope/Scope;", "getScope", "()Lorg/koin/core/scope/Scope;", "scope$delegate", "Lkotlin/Lazy;", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "punchTypeNote", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeNote;", "getPunchTypeNote", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "notes", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "getNotes", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "instructionMessage", "getInstructionMessage", "id", "getId", "selectedPunchTypeItem", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "getSelectedPunchTypeItem", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "timeCardService", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "getTimeCardService", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "timeCardService$delegate", "workfileSearchService", "Lcom/cccis/cccone/xrfmobile/common/services/IWorkfileSearchService;", "getWorkfileSearchService", "()Lcom/cccis/cccone/xrfmobile/common/services/IWorkfileSearchService;", "workfileSearchService$delegate", "sharedAppViewModel", "Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "getSharedAppViewModel", "()Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "sharedAppViewModel$delegate", "onCleared", "", "onPunchTypeItemSelected", "item", "onPunchTypeNoteChanged", "value", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "updatePunchTypeItems", FirebaseAnalytics.Param.ITEMS, "", "updatePunchTypeNotes", "onNoteChanged", "onReset", "updatePunch", "refreshPunchTypes", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadRepairOrderSearchResults", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectPunchTypeViewModel extends CCCSharedViewModelBase implements KoinScopeComponent {
    private final MutableStateFlow<SelectPunchTypeModel> _model;
    private final String id;
    private final SelectPunchTypeModel initialState;
    private final String instructionMessage;
    private final StateFlow<SelectPunchTypeModel> model;
    private final FormFieldPropertyViewModel<String> notes;
    private final DropDownFormFieldPropertyViewModel<PunchTypeNote> punchTypeNote;

    /* JADX INFO: renamed from: scope$delegate, reason: from kotlin metadata */
    private final Lazy scope;
    private final String scopeId;

    /* JADX INFO: renamed from: sharedAppViewModel$delegate, reason: from kotlin metadata */
    private final Lazy sharedAppViewModel;

    /* JADX INFO: renamed from: timeCardService$delegate, reason: from kotlin metadata */
    private final Lazy timeCardService;

    /* JADX INFO: renamed from: workfileSearchService$delegate, reason: from kotlin metadata */
    private final Lazy workfileSearchService;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel$loadRepairOrderSearchResults$1, reason: invalid class name */
    /* JADX INFO: compiled from: SelectPunchTypeViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel", f = "SelectPunchTypeViewModel.kt", i = {0, 0, 1, 1, 1}, l = {215, 228}, m = "loadRepairOrderSearchResults", n = {"selectedItem", "repairFacilityId", "selectedItem", "roSearchResponse", "repairFacilityId"}, nl = {228, 229}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelectPunchTypeViewModel.this.loadRepairOrderSearchResults(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel$refreshPunchTypes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectPunchTypeViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel", f = "SelectPunchTypeViewModel.kt", i = {}, l = {195}, m = "refreshPunchTypes", n = {}, nl = {200}, s = {}, v = 2)
    static final class C09251 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09251(Continuation<? super C09251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelectPunchTypeViewModel.this.refreshPunchTypes(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SelectPunchTypeViewModel(SelectPunchTypeModel initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.initialState = initialState;
        this.scopeId = Uuid.INSTANCE.random() + "_SelectPunchType";
        this.scope = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SelectPunchTypeViewModel selectPunchTypeViewModel = this.f$0;
                return selectPunchTypeViewModel.getKoin().getOrCreateScope(selectPunchTypeViewModel.scopeId, QualifierKt.named(TimeClockPunchScopes.INSTANCE.getPunch()), selectPunchTypeViewModel);
            }
        });
        MutableStateFlow<SelectPunchTypeModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        int i = 2;
        this.punchTypeNote = new DropDownFormFieldPropertyViewModel<>(initialState.getPunchTypeNote(), null, i, 0 == true ? 1 : 0);
        this.notes = new FormFieldPropertyViewModel<>(initialState.getNotes(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.instructionMessage = "Select punch type that you want to log into.";
        this.id = "SelectPunchTypeViewModel";
        this.timeCardService = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SelectPunchTypeViewModel.timeCardService_delegate$lambda$0(this.f$0);
            }
        });
        this.workfileSearchService = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SelectPunchTypeViewModel.workfileSearchService_delegate$lambda$0(this.f$0);
            }
        });
        this.sharedAppViewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SelectPunchTypeViewModel.sharedAppViewModel_delegate$lambda$0(this.f$0);
            }
        });
        final Scope scope = getScope();
        final TimeClockPunch timeClockPunch = new TimeClockPunch(new PunchTypeItem((String) null, (Long) null, (Long) null, "Default Punch Type", PunchType.Work, (Long) null, (Long) null, (List) null, (EligibleTeam) null, false, false, false, false, (PunchVoidReasonType) null, (List) null, (String) null, (String) null, (PreDefinedPunchType) null, 262119, (DefaultConstructorMarker) null));
        final List listEmptyList = CollectionsKt.emptyList();
        final Qualifier qualifier = null;
        final boolean z = true;
        final boolean z2 = false;
        KoinPlatformTools.INSTANCE.m13961synchronized(scope, new Function0<Unit>() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel$special$$inlined$declare$default$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String value;
                String value2;
                InstanceRegistry instanceRegistry = scope.get_koin().getInstanceRegistry();
                final Object obj = timeClockPunch;
                Qualifier scopeQualifier = scope.getScopeQualifier();
                String id = scope.getId();
                Qualifier qualifier2 = qualifier;
                List list = listEmptyList;
                boolean z3 = z;
                boolean z4 = z2;
                final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(TimeClockPunch.class);
                StringBuilder sb = new StringBuilder();
                sb.append(KClassExtKt.getFullName(orCreateKotlinClass));
                sb.append(AbstractJsonLexerKt.COLON);
                if (qualifier2 == null || (value = qualifier2.getValue()) == null) {
                    value = "";
                }
                sb.append(value);
                sb.append(AbstractJsonLexerKt.COLON);
                sb.append(scopeQualifier);
                String string = sb.toString();
                InstanceFactory<?> instanceFactory = instanceRegistry.getInstances().get(string);
                ScopedInstanceFactory scopedInstanceFactory = instanceFactory instanceof ScopedInstanceFactory ? (ScopedInstanceFactory) instanceFactory : null;
                if (scopedInstanceFactory != null) {
                    scopedInstanceFactory.saveValue(id, obj);
                    return;
                }
                BeanDefinition beanDefinition = new BeanDefinition(scopeQualifier, Reflection.getOrCreateKotlinClass(TimeClockPunch.class), qualifier2, !z4 ? new Function2<Scope, ParametersHolder, TimeClockPunch>() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel$special$$inlined$declare$default$1.1
                    @Override // kotlin.jvm.functions.Function2
                    public final TimeClockPunch invoke(Scope scope2, ParametersHolder it) {
                        Intrinsics.checkNotNullParameter(scope2, "<this>");
                        Intrinsics.checkNotNullParameter(it, "it");
                        throw new IllegalStateException(("Declared definition of type '" + orCreateKotlinClass + "' shouldn't be executed").toString());
                    }
                } : new Function2<Scope, ParametersHolder, TimeClockPunch>() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel$special$$inlined$declare$default$1.2
                    /* JADX WARN: Type inference failed for: r1v1, types: [com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public final TimeClockPunch invoke(Scope scope2, ParametersHolder it) {
                        Intrinsics.checkNotNullParameter(scope2, "<this>");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return obj;
                    }
                }, Kind.Scoped, list, null, 64, null);
                ScopedInstanceFactory scopedInstanceFactory2 = new ScopedInstanceFactory(beanDefinition, z4);
                boolean zAreEqual = Intrinsics.areEqual((Object) scopedInstanceFactory2.getBeanDefinition().getAllowOverride(), (Object) true);
                ScopedInstanceFactory scopedInstanceFactory3 = scopedInstanceFactory2;
                InstanceRegistry.saveMapping$default(instanceRegistry, z3 || zAreEqual, string, scopedInstanceFactory3, false, 8, null);
                Iterator<T> it = beanDefinition.getSecondaryTypes().iterator();
                while (it.hasNext()) {
                    KClass kClass = (KClass) it.next();
                    Qualifier qualifier3 = beanDefinition.getQualifier();
                    Qualifier scopeQualifier2 = beanDefinition.getScopeQualifier();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(KClassExtKt.getFullName(kClass));
                    sb2.append(AbstractJsonLexerKt.COLON);
                    if (qualifier3 == null || (value2 = qualifier3.getValue()) == null) {
                        value2 = "";
                    }
                    sb2.append(value2);
                    sb2.append(AbstractJsonLexerKt.COLON);
                    sb2.append(scopeQualifier2);
                    InstanceRegistry.saveMapping$default(instanceRegistry, z3 || zAreEqual, sb2.toString(), scopedInstanceFactory3, false, 8, null);
                }
                scopedInstanceFactory2.saveValue(id, obj);
            }
        });
        final Scope scope2 = getScope();
        final PunchFlowConfig punchFlowConfig = new PunchFlowConfig(initialState.getTeams(), initialState.isRepairOrderEligible(), initialState.getMultipleRoAndTeamClockingEnabled(), initialState.getLastPunchRepairOrderIds());
        final List listEmptyList2 = CollectionsKt.emptyList();
        final Qualifier qualifier2 = null;
        final boolean z3 = true;
        final boolean z4 = false;
        KoinPlatformTools.INSTANCE.m13961synchronized(scope2, new Function0<Unit>() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel$special$$inlined$declare$default$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String value;
                String value2;
                InstanceRegistry instanceRegistry = scope2.get_koin().getInstanceRegistry();
                final Object obj = punchFlowConfig;
                Qualifier scopeQualifier = scope2.getScopeQualifier();
                String id = scope2.getId();
                Qualifier qualifier3 = qualifier2;
                List list = listEmptyList2;
                boolean z5 = z3;
                boolean z6 = z4;
                final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PunchFlowConfig.class);
                StringBuilder sb = new StringBuilder();
                sb.append(KClassExtKt.getFullName(orCreateKotlinClass));
                sb.append(AbstractJsonLexerKt.COLON);
                if (qualifier3 == null || (value = qualifier3.getValue()) == null) {
                    value = "";
                }
                sb.append(value);
                sb.append(AbstractJsonLexerKt.COLON);
                sb.append(scopeQualifier);
                String string = sb.toString();
                InstanceFactory<?> instanceFactory = instanceRegistry.getInstances().get(string);
                ScopedInstanceFactory scopedInstanceFactory = instanceFactory instanceof ScopedInstanceFactory ? (ScopedInstanceFactory) instanceFactory : null;
                if (scopedInstanceFactory != null) {
                    scopedInstanceFactory.saveValue(id, obj);
                    return;
                }
                BeanDefinition beanDefinition = new BeanDefinition(scopeQualifier, Reflection.getOrCreateKotlinClass(PunchFlowConfig.class), qualifier3, !z6 ? new Function2<Scope, ParametersHolder, PunchFlowConfig>() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel$special$$inlined$declare$default$2.1
                    @Override // kotlin.jvm.functions.Function2
                    public final PunchFlowConfig invoke(Scope scope3, ParametersHolder it) {
                        Intrinsics.checkNotNullParameter(scope3, "<this>");
                        Intrinsics.checkNotNullParameter(it, "it");
                        throw new IllegalStateException(("Declared definition of type '" + orCreateKotlinClass + "' shouldn't be executed").toString());
                    }
                } : new Function2<Scope, ParametersHolder, PunchFlowConfig>() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel$special$$inlined$declare$default$2.2
                    /* JADX WARN: Type inference failed for: r1v1, types: [com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.PunchFlowConfig, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public final PunchFlowConfig invoke(Scope scope3, ParametersHolder it) {
                        Intrinsics.checkNotNullParameter(scope3, "<this>");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return obj;
                    }
                }, Kind.Scoped, list, null, 64, null);
                ScopedInstanceFactory scopedInstanceFactory2 = new ScopedInstanceFactory(beanDefinition, z6);
                boolean zAreEqual = Intrinsics.areEqual((Object) scopedInstanceFactory2.getBeanDefinition().getAllowOverride(), (Object) true);
                ScopedInstanceFactory scopedInstanceFactory3 = scopedInstanceFactory2;
                InstanceRegistry.saveMapping$default(instanceRegistry, z5 || zAreEqual, string, scopedInstanceFactory3, false, 8, null);
                Iterator<T> it = beanDefinition.getSecondaryTypes().iterator();
                while (it.hasNext()) {
                    KClass kClass = (KClass) it.next();
                    Qualifier qualifier4 = beanDefinition.getQualifier();
                    Qualifier scopeQualifier2 = beanDefinition.getScopeQualifier();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(KClassExtKt.getFullName(kClass));
                    sb2.append(AbstractJsonLexerKt.COLON);
                    if (qualifier4 == null || (value2 = qualifier4.getValue()) == null) {
                        value2 = "";
                    }
                    sb2.append(value2);
                    sb2.append(AbstractJsonLexerKt.COLON);
                    sb2.append(scopeQualifier2);
                    InstanceRegistry.saveMapping$default(instanceRegistry, z5 || zAreEqual, sb2.toString(), scopedInstanceFactory3, false, 8, null);
                }
                scopedInstanceFactory2.saveValue(id, obj);
            }
        });
        TimeClockPunch.INSTANCE.setActiveScope(getScope());
    }

    public final String getScopeId() {
        return this.scopeId;
    }

    @Override // org.koin.core.component.KoinScopeComponent
    public Scope getScope() {
        return (Scope) this.scope.getValue();
    }

    public final StateFlow<SelectPunchTypeModel> getModel() {
        return this.model;
    }

    public final DropDownFormFieldPropertyViewModel<PunchTypeNote> getPunchTypeNote() {
        return this.punchTypeNote;
    }

    public final FormFieldPropertyViewModel<String> getNotes() {
        return this.notes;
    }

    public final String getInstructionMessage() {
        return this.instructionMessage;
    }

    public final String getId() {
        return this.id;
    }

    public final PunchTypeItem getSelectedPunchTypeItem() {
        Object next;
        Iterator<T> it = this._model.getValue().getPunchTypeItems().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((PunchTypeItem) next).isSelected()) {
                return (PunchTypeItem) next;
            }
        }
        next = null;
        return (PunchTypeItem) next;
    }

    private final ITimeCardService getTimeCardService() {
        return (ITimeCardService) this.timeCardService.getValue();
    }

    static final ITimeCardService timeCardService_delegate$lambda$0(SelectPunchTypeViewModel selectPunchTypeViewModel) {
        Scope rootScope;
        SelectPunchTypeViewModel selectPunchTypeViewModel2 = selectPunchTypeViewModel;
        if (selectPunchTypeViewModel2 instanceof KoinScopeComponent) {
            rootScope = selectPunchTypeViewModel2.getScope();
        } else {
            rootScope = selectPunchTypeViewModel2.getKoin().getScopeRegistry().getRootScope();
        }
        return (ITimeCardService) rootScope.get(Reflection.getOrCreateKotlinClass(ITimeCardService.class), null, null);
    }

    private final IWorkfileSearchService getWorkfileSearchService() {
        return (IWorkfileSearchService) this.workfileSearchService.getValue();
    }

    static final IWorkfileSearchService workfileSearchService_delegate$lambda$0(SelectPunchTypeViewModel selectPunchTypeViewModel) {
        Scope rootScope;
        SelectPunchTypeViewModel selectPunchTypeViewModel2 = selectPunchTypeViewModel;
        if (selectPunchTypeViewModel2 instanceof KoinScopeComponent) {
            rootScope = selectPunchTypeViewModel2.getScope();
        } else {
            rootScope = selectPunchTypeViewModel2.getKoin().getScopeRegistry().getRootScope();
        }
        return (IWorkfileSearchService) rootScope.get(Reflection.getOrCreateKotlinClass(IWorkfileSearchService.class), null, null);
    }

    private final SharedAppViewModel getSharedAppViewModel() {
        return (SharedAppViewModel) this.sharedAppViewModel.getValue();
    }

    static final SharedAppViewModel sharedAppViewModel_delegate$lambda$0(SelectPunchTypeViewModel selectPunchTypeViewModel) {
        Scope rootScope;
        SelectPunchTypeViewModel selectPunchTypeViewModel2 = selectPunchTypeViewModel;
        if (selectPunchTypeViewModel2 instanceof KoinScopeComponent) {
            rootScope = selectPunchTypeViewModel2.getScope();
        } else {
            rootScope = selectPunchTypeViewModel2.getKoin().getScopeRegistry().getRootScope();
        }
        return (SharedAppViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null);
    }

    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase, androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        TimeClockPunch.INSTANCE.clearActiveScope(getScope());
        if (getScope().get_closed()) {
            return;
        }
        getScope().close();
    }

    public final void onPunchTypeItemSelected(PunchTypeItem item) {
        boolean z;
        Intrinsics.checkNotNullParameter(item, "item");
        List<PunchTypeItem> punchTypeItems = this._model.getValue().getPunchTypeItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(punchTypeItems, 10));
        for (PunchTypeItem punchTypeItem : punchTypeItems) {
            arrayList.add(PunchTypeItem.copy$default(punchTypeItem, null, null, null, null, null, null, null, null, null, Intrinsics.areEqual(punchTypeItem.getId(), item.getId()) && !punchTypeItem.isSelected(), false, false, false, null, null, null, null, null, 261631, null));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
            Iterator it = arrayList3.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((PunchTypeItem) it.next()).isSelected()) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        for (Object obj : arrayList3) {
            if (((PunchTypeItem) obj).isSelected()) {
                MutableStateFlow<SelectPunchTypeModel> mutableStateFlow = this._model;
                mutableStateFlow.setValue(SelectPunchTypeModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, arrayList2, null, 0, (PunchTypeItem) obj, null, z, false, null, null, false, null, null, 64879, null));
                ITracer.traceDebug$default(TracerKt.getTracerX(), "SelectPunchTypeViewModel: item selected -> name=" + item.getName(), null, 2, null);
            }
        }
        obj = null;
        MutableStateFlow<SelectPunchTypeModel> mutableStateFlow2 = this._model;
        mutableStateFlow2.setValue(SelectPunchTypeModel.copy$default(mutableStateFlow2.getValue(), null, null, null, null, arrayList2, null, 0, (PunchTypeItem) obj, null, z, false, null, null, false, null, null, 64879, null));
        ITracer.traceDebug$default(TracerKt.getTracerX(), "SelectPunchTypeViewModel: item selected -> name=" + item.getName(), null, 2, null);
    }

    public final void onPunchTypeNoteChanged(PickerItem<PunchTypeNote> value) {
        this.punchTypeNote.onValueChanged(value);
        MutableStateFlow<SelectPunchTypeModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(SelectPunchTypeModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, null, this.punchTypeNote.getModel().getValue(), 0, null, null, false, false, null, null, false, null, null, 65503, null));
        ITracer.traceDebug$default(TracerKt.getTracerX(), "SelectPunchTypeViewModel: note selected -> " + (value != null ? value.getDisplay() : null), null, 2, null);
    }

    public final void updatePunchTypeItems(List<PunchTypeItem> items) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator<T> it = this._model.getValue().getPunchTypeItems().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((PunchTypeItem) next).isSelected());
        PunchTypeItem punchTypeItem = (PunchTypeItem) next;
        String id = punchTypeItem != null ? punchTypeItem.getId() : null;
        List<PunchTypeItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PunchTypeItem punchTypeItem2 : list) {
            arrayList.add(PunchTypeItem.copy$default(punchTypeItem2, null, null, null, null, null, null, null, null, null, Intrinsics.areEqual(punchTypeItem2.getId(), id), false, false, false, null, null, null, null, null, 261631, null));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        boolean z = false;
        if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                if (((PunchTypeItem) it2.next()).isSelected()) {
                    z = true;
                    break;
                }
            }
        }
        boolean z2 = z;
        for (Object obj2 : arrayList3) {
            if (((PunchTypeItem) obj2).isSelected()) {
                obj = obj2;
                break;
            }
        }
        MutableStateFlow<SelectPunchTypeModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(SelectPunchTypeModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, arrayList2, null, 0, (PunchTypeItem) obj, null, z2, false, null, null, false, null, null, 64879, null));
    }

    public final void updatePunchTypeNotes(List<PickerItem<PunchTypeNote>> notes) {
        Intrinsics.checkNotNullParameter(notes, "notes");
        PickerItem<PunchTypeNote> selectedItem = this.punchTypeNote.getModel().getValue().getSelectedItem();
        String id = selectedItem != null ? selectedItem.getId() : null;
        List<PickerItem<PunchTypeNote>> list = notes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            PickerItem pickerItem = (PickerItem) it.next();
            arrayList.add(PickerItem.copy$default(pickerItem, null, null, null, Intrinsics.areEqual(pickerItem.getId(), id), 7, null));
        }
        this.punchTypeNote.updateItems(arrayList);
        MutableStateFlow<SelectPunchTypeModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(SelectPunchTypeModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, null, this.punchTypeNote.getModel().getValue(), 0, null, null, false, false, null, null, false, null, null, 65503, null));
    }

    public final void onNoteChanged(String notes) {
        this.notes.onValueChanged(notes, notes == null ? "" : notes);
        MutableStateFlow<SelectPunchTypeModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(SelectPunchTypeModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, null, null, 0, null, this.notes.getModel().getValue(), false, false, null, null, false, null, null, 65279, null));
    }

    public final void onReset() {
        this.punchTypeNote.reset();
        this._model.setValue(this.initialState);
    }

    public final void updatePunch() {
        TimeClockPunch timeClockPunch;
        PunchTypeItem selectedPunchTypeItem = getSelectedPunchTypeItem();
        if (selectedPunchTypeItem == null || (timeClockPunch = (TimeClockPunch) getScope().getOrNull(Reflection.getOrCreateKotlinClass(TimeClockPunch.class), null, null)) == null) {
            return;
        }
        timeClockPunch.updatePunchType(selectedPunchTypeItem);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object refreshPunchTypes(Continuation<? super Unit> continuation) throws Exception {
        C09251 c09251;
        if (continuation instanceof C09251) {
            c09251 = (C09251) continuation;
            if ((c09251.label & Integer.MIN_VALUE) != 0) {
                c09251.label -= Integer.MIN_VALUE;
            } else {
                c09251 = new C09251(continuation);
            }
        } else {
            c09251 = new C09251(continuation);
        }
        C09251 c09252 = c09251;
        Object objBuildPunchTypeModel$default = c09252.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09252.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objBuildPunchTypeModel$default);
            SelectPunchTypeModelFactory selectPunchTypeModelFactory = new SelectPunchTypeModelFactory();
            PunchProcessType process = this._model.getValue().getProcess();
            Long timecardId = this._model.getValue().getTimecardId();
            List<Long> lastPunchRepairOrderIds = this._model.getValue().getLastPunchRepairOrderIds();
            c09252.label = 1;
            objBuildPunchTypeModel$default = SelectPunchTypeModelFactory.buildPunchTypeModel$default(selectPunchTypeModelFactory, process, timecardId, lastPunchRepairOrderIds, null, c09252, 8, null);
            if (objBuildPunchTypeModel$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objBuildPunchTypeModel$default);
        }
        this._model.setValue((SelectPunchTypeModel) objBuildPunchTypeModel$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e1 A[LOOP:0: B:33:0x00db->B:35:0x00e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x010c  */
    /* JADX WARN: Code duplicated, block: B:51:0x014f A[LOOP:2: B:49:0x0149->B:51:0x014f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:60:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:69:0x0175 A[EDGE_INSN: B:69:0x0175->B:55:0x0175 BREAK  A[LOOP:1: B:37:0x0105->B:71:0x0105], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object loadRepairOrderSearchResults(Continuation<? super Unit> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        PunchTypeItem punchTypeItem;
        int i;
        ROSearchResponse rOSearchResponse;
        PunchTypeItem punchTypeItem2;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        Iterator<T> it;
        TimeClockRepairOrderModel timeClockRepairOrderModelFromWorkfileSearchResult$default;
        PunchTypeItem punchTypeItemCopy$default;
        ArrayList arrayList2;
        ROSearchResult rOSearchResult;
        WorkfileSearchResult workfileSearchResult;
        List<ROSearchLaborAccount> laborAccounts;
        ArrayList arrayList3;
        Iterator<T> it2;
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
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                i = anonymousClass1.I$0;
                punchTypeItem = (PunchTypeItem) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = anonymousClass1.I$0;
                rOSearchResponse = (ROSearchResponse) anonymousClass1.L$1;
                PunchTypeItem punchTypeItem3 = (PunchTypeItem) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                punchTypeItem2 = punchTypeItem3;
            }
            List list = (List) obj;
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj2 : list) {
                linkedHashMap.put(Boxing.boxLong(((WorkfileSearchResult) obj2).getId()), obj2);
            }
            List<ROSearchResult> repairOrders = rOSearchResponse.getRepairOrders();
            arrayList = new ArrayList();
            it = repairOrders.iterator();
            while (true) {
                timeClockRepairOrderModelFromWorkfileSearchResult$default = null;
                if (it.hasNext()) {
                    break;
                }
                rOSearchResult = (ROSearchResult) it.next();
                workfileSearchResult = (WorkfileSearchResult) linkedHashMap.get(Boxing.boxLong(rOSearchResult.getRepairOrderId()));
                if (workfileSearchResult != null && (laborAccounts = rOSearchResult.getLaborAccounts()) != null && !laborAccounts.isEmpty()) {
                    TimeClockRepairOrderModel.Companion companion = TimeClockRepairOrderModel.INSTANCE;
                    SharedAppViewModel sharedAppViewModel = getSharedAppViewModel();
                    List<ROSearchLaborAccount> list2 = laborAccounts;
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(TimecardLaborAccount.INSTANCE.fromROSearchLaborAccount((ROSearchLaborAccount) it2.next()));
                    }
                    timeClockRepairOrderModelFromWorkfileSearchResult$default = TimeClockRepairOrderModel.Companion.fromWorkfileSearchResult$default(companion, workfileSearchResult, sharedAppViewModel, arrayList3, rOSearchResult.getAssignedToMe(), null, 16, null);
                }
                if (timeClockRepairOrderModelFromWorkfileSearchResult$default != null) {
                    arrayList.add(timeClockRepairOrderModelFromWorkfileSearchResult$default);
                }
            }
            ArrayList arrayList4 = arrayList;
            punchTypeItemCopy$default = PunchTypeItem.copy$default(punchTypeItem2, null, null, null, null, null, null, null, arrayList4, null, false, false, false, false, null, null, null, null, null, 262015, null);
            MutableStateFlow<SelectPunchTypeModel> mutableStateFlow = this._model;
            SelectPunchTypeModel value = mutableStateFlow.getValue();
            List<PunchTypeItem> punchTypeItems = this._model.getValue().getPunchTypeItems();
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(punchTypeItems, 10));
            for (PunchTypeItem punchTypeItem4 : punchTypeItems) {
                if (Intrinsics.areEqual(punchTypeItem4.getId(), punchTypeItem2.getId())) {
                    punchTypeItem4 = punchTypeItemCopy$default;
                }
                arrayList2.add(punchTypeItem4);
            }
            mutableStateFlow.setValue(SelectPunchTypeModel.copy$default(value, null, null, null, null, arrayList2, null, 0, punchTypeItemCopy$default, null, false, false, arrayList4, null, false, null, null, 63343, null));
            ((TimeClockPunch) getScope().get(Reflection.getOrCreateKotlinClass(TimeClockPunch.class), null, null)).updatePunchType(punchTypeItemCopy$default);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "SelectPunchTypeViewModel: loaded " + arrayList4.size() + " repair orders from RO search + cached workfiles", null, 2, null);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        PunchTypeItem selectedPunchTypeItem = getSelectedPunchTypeItem();
        if (selectedPunchTypeItem == null) {
            throw new IllegalStateException("A punch type must be selected before loading repair orders");
        }
        if (selectedPunchTypeItem.getType() != PunchType.Repair) {
            return Unit.INSTANCE;
        }
        Integer selectedRepairFacilityId = getSharedAppViewModel().getSelectedRepairFacilityId();
        if (selectedRepairFacilityId == null) {
            throw new IllegalStateException("Repair facility is required to search repair orders");
        }
        int iIntValue = selectedRepairFacilityId.intValue();
        ITimeCardService timeCardService = getTimeCardService();
        int userId = (int) getSharedAppViewModel().getUserId();
        ROSearchRequest rOSearchRequest = new ROSearchRequest(getSharedAppViewModel().getWorkerID(), iIntValue, null, false, 99, CollectionsKt.emptyList(), true);
        anonymousClass1.L$0 = selectedPunchTypeItem;
        anonymousClass1.I$0 = iIntValue;
        anonymousClass1.label = 1;
        Object objSearchRepairOrders = timeCardService.searchRepairOrders(userId, rOSearchRequest, anonymousClass1);
        if (objSearchRepairOrders != coroutine_suspended) {
            punchTypeItem = selectedPunchTypeItem;
            obj = objSearchRepairOrders;
            i = iIntValue;
        }
        return coroutine_suspended;
        ROSearchResponse rOSearchResponse2 = (ROSearchResponse) obj;
        IWorkfileSearchService workfileSearchService = getWorkfileSearchService();
        anonymousClass1.L$0 = punchTypeItem;
        anonymousClass1.L$1 = rOSearchResponse2;
        anonymousClass1.I$0 = i;
        anonymousClass1.label = 2;
        Object objSearch = workfileSearchService.search(i, true, anonymousClass1);
        if (objSearch != coroutine_suspended) {
            rOSearchResponse = rOSearchResponse2;
            obj = objSearch;
            punchTypeItem2 = punchTypeItem;
            List list3 = (List) obj;
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
            while (r1.hasNext()) {
                linkedHashMap.put(Boxing.boxLong(((WorkfileSearchResult) obj2).getId()), obj2);
            }
            List<ROSearchResult> repairOrders2 = rOSearchResponse.getRepairOrders();
            arrayList = new ArrayList();
            it = repairOrders2.iterator();
            while (true) {
                timeClockRepairOrderModelFromWorkfileSearchResult$default = null;
                if (it.hasNext()) {
                    break;
                    break;
                }
                rOSearchResult = (ROSearchResult) it.next();
                workfileSearchResult = (WorkfileSearchResult) linkedHashMap.get(Boxing.boxLong(rOSearchResult.getRepairOrderId()));
                if (workfileSearchResult != null) {
                    TimeClockRepairOrderModel.Companion companion2 = TimeClockRepairOrderModel.INSTANCE;
                    SharedAppViewModel sharedAppViewModel2 = getSharedAppViewModel();
                    List<ROSearchLaborAccount> list4 = laborAccounts;
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    it2 = list4.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(TimecardLaborAccount.INSTANCE.fromROSearchLaborAccount((ROSearchLaborAccount) it2.next()));
                    }
                    timeClockRepairOrderModelFromWorkfileSearchResult$default = TimeClockRepairOrderModel.Companion.fromWorkfileSearchResult$default(companion2, workfileSearchResult, sharedAppViewModel2, arrayList3, rOSearchResult.getAssignedToMe(), null, 16, null);
                }
                if (timeClockRepairOrderModelFromWorkfileSearchResult$default != null) {
                    arrayList.add(timeClockRepairOrderModelFromWorkfileSearchResult$default);
                }
            }
            ArrayList arrayList5 = arrayList;
            punchTypeItemCopy$default = PunchTypeItem.copy$default(punchTypeItem2, null, null, null, null, null, null, null, arrayList5, null, false, false, false, false, null, null, null, null, null, 262015, null);
            MutableStateFlow<SelectPunchTypeModel> mutableStateFlow2 = this._model;
            SelectPunchTypeModel value2 = mutableStateFlow2.getValue();
            List<PunchTypeItem> punchTypeItems2 = this._model.getValue().getPunchTypeItems();
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(punchTypeItems2, 10));
            while (r2.hasNext()) {
                if (Intrinsics.areEqual(punchTypeItem4.getId(), punchTypeItem2.getId())) {
                    punchTypeItem4 = punchTypeItemCopy$default;
                }
                arrayList2.add(punchTypeItem4);
            }
            mutableStateFlow2.setValue(SelectPunchTypeModel.copy$default(value2, null, null, null, null, arrayList2, null, 0, punchTypeItemCopy$default, null, false, false, arrayList5, null, false, null, null, 63343, null));
            ((TimeClockPunch) getScope().get(Reflection.getOrCreateKotlinClass(TimeClockPunch.class), null, null)).updatePunchType(punchTypeItemCopy$default);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "SelectPunchTypeViewModel: loaded " + arrayList5.size() + " repair orders from RO search + cached workfiles", null, 2, null);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
