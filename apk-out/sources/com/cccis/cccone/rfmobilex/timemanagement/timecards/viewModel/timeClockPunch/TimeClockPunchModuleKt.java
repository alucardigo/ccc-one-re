package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.AssignedToMeFilterModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.RepairOrderFilterModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.ResumeLastROsFilterModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.ScannedROInfo;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.SharedVinCaptureMode;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockVinScannerModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockVinScannerViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType.TimeClockSelectLaborTypeModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType.TimeClockSelectLaborTypeViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.teamClockIn.SelectTeamItemModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.teamClockIn.SelectTeamModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.teamClockIn.SelectTeamViewModel;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
import org.koin.dsl.ScopeDSL;

/* JADX INFO: compiled from: TimeClockPunchModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"timeClockPunchModule", "Lorg/koin/core/module/Module;", "getTimeClockPunchModule", "()Lorg/koin/core/module/Module;", "timemanagement"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockPunchModuleKt {
    private static final Module timeClockPunchModule = ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunchModuleKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return TimeClockPunchModuleKt.timeClockPunchModule$lambda$0((Module) obj);
        }
    }, 1, null);

    public static final Module getTimeClockPunchModule() {
        return timeClockPunchModule;
    }

    static final Unit timeClockPunchModule$lambda$0(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.scope(QualifierKt.named(TimeClockPunchScopes.INSTANCE.getPunch()), new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunchModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockPunchModuleKt.timeClockPunchModule$lambda$0$0((ScopeDSL) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit timeClockPunchModule$lambda$0$0(ScopeDSL scope) {
        Intrinsics.checkNotNullParameter(scope, "$this$scope");
        Function2 function2 = new Function2() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunchModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TimeClockPunchModuleKt.timeClockPunchModule$lambda$0$0$0((Scope) obj, (ParametersHolder) obj2);
            }
        };
        Module module = scope.getModule();
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(scope.getScopeQualifier(), Reflection.getOrCreateKotlinClass(TimeClockSelectRepairOrderViewModel.class), null, function2, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function3 = new Function2() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunchModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TimeClockPunchModuleKt.timeClockPunchModule$lambda$0$0$1((Scope) obj, (ParametersHolder) obj2);
            }
        };
        Module module2 = scope.getModule();
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(scope.getScopeQualifier(), Reflection.getOrCreateKotlinClass(TimeClockSelectLaborTypeViewModel.class), null, function3, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module2.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module2, factoryInstanceFactory2);
        Function2 function4 = new Function2() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunchModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TimeClockPunchModuleKt.timeClockPunchModule$lambda$0$0$2((Scope) obj, (ParametersHolder) obj2);
            }
        };
        Module module3 = scope.getModule();
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(scope.getScopeQualifier(), Reflection.getOrCreateKotlinClass(TimeClockVinScannerViewModel.class), null, function4, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module3.indexPrimaryType(factoryInstanceFactory3);
        new KoinDefinition(module3, factoryInstanceFactory3);
        Function2 function5 = new Function2() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunchModuleKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TimeClockPunchModuleKt.timeClockPunchModule$lambda$0$0$3((Scope) obj, (ParametersHolder) obj2);
            }
        };
        Module module4 = scope.getModule();
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(scope.getScopeQualifier(), Reflection.getOrCreateKotlinClass(SelectTeamViewModel.class), null, function5, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module4.indexPrimaryType(factoryInstanceFactory4);
        new KoinDefinition(module4, factoryInstanceFactory4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeClockSelectRepairOrderViewModel timeClockPunchModule$lambda$0$0$0(Scope factory, ParametersHolder parameters) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        PunchFlowConfig punchFlowConfig = (PunchFlowConfig) factory.get(Reflection.getOrCreateKotlinClass(PunchFlowConfig.class), null, null);
        List list = (List) parameters.get(1);
        List listMutableListOf = CollectionsKt.mutableListOf(new AssignedToMeFilterModel());
        if (list.size() > 0) {
            listMutableListOf.add(new ResumeLastROsFilterModel());
        }
        return new TimeClockSelectRepairOrderViewModel(new TimeClockSelectRepairOrderModel((List) parameters.get(0), (List) punchFlowConfig.getTeams(), punchFlowConfig.isRepairOrderEligible(), punchFlowConfig.getMultipleRoAndTeamClockingEnabled(), "", "CLOCK IN", false, (List) null, (RepairOrderFilterModel) null, (List) punchFlowConfig.getLastPunchRepairOrderIds(), listMutableListOf, 256, (DefaultConstructorMarker) null), (IAttachmentService) factory.get(Reflection.getOrCreateKotlinClass(IAttachmentService.class), null, null), (TimeClockPunch) factory.get(Reflection.getOrCreateKotlinClass(TimeClockPunch.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeClockSelectLaborTypeViewModel timeClockPunchModule$lambda$0$0$1(Scope factory, ParametersHolder parameters) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        TimeClockPunch timeClockPunch = (TimeClockPunch) factory.get(Reflection.getOrCreateKotlinClass(TimeClockPunch.class), null, null);
        return new TimeClockSelectLaborTypeViewModel(TimeClockSelectLaborTypeModel.INSTANCE.create(timeClockPunch.getModel().getValue().getSelectedRepairOrders(), (List) parameters.get(0)), (IAttachmentService) factory.get(Reflection.getOrCreateKotlinClass(IAttachmentService.class), null, null), timeClockPunch);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeClockVinScannerViewModel timeClockPunchModule$lambda$0$0$2(Scope factory, ParametersHolder parameters) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return new TimeClockVinScannerViewModel(new TimeClockVinScannerModel((List) parameters.get(0), (SharedVinCaptureMode) null, (ScannedROInfo) null, ((PunchFlowConfig) factory.get(Reflection.getOrCreateKotlinClass(PunchFlowConfig.class), null, null)).getMultipleRoAndTeamClockingEnabled(), 6, (DefaultConstructorMarker) null), (TimeClockPunch) factory.get(Reflection.getOrCreateKotlinClass(TimeClockPunch.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelectTeamViewModel timeClockPunchModule$lambda$0$0$3(Scope factory, ParametersHolder it) {
        String str;
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        SelectTeamItemModel selectTeamItemModelFromEligibleTeam = null;
        PunchFlowConfig punchFlowConfig = (PunchFlowConfig) factory.get(Reflection.getOrCreateKotlinClass(PunchFlowConfig.class), null, null);
        TimeClockPunch timeClockPunch = (TimeClockPunch) factory.get(Reflection.getOrCreateKotlinClass(TimeClockPunch.class), null, null);
        if (timeClockPunch.getModel().getValue().getTeam() != null) {
            SelectTeamItemModel.Companion companion = SelectTeamItemModel.INSTANCE;
            EligibleTeam team = timeClockPunch.getModel().getValue().getTeam();
            Intrinsics.checkNotNull(team);
            selectTeamItemModelFromEligibleTeam = companion.fromEligibleTeam(team);
        }
        SelectTeamItemModel selectTeamItemModel = selectTeamItemModelFromEligibleTeam;
        int size = timeClockPunch.getModel().getValue().getSelectedRepairOrders().size();
        if (size > 1) {
            str = "CLOCK INTO " + size + " ROS & TEAM";
        } else {
            str = size == 1 ? "CLOCK INTO RO & TEAM" : "CLOCK INTO TEAM";
        }
        String str2 = str;
        List<EligibleTeam> teams = punchFlowConfig.getTeams();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(teams, 10));
        Iterator<T> it2 = teams.iterator();
        while (it2.hasNext()) {
            arrayList.add(SelectTeamItemModel.INSTANCE.fromEligibleTeam((EligibleTeam) it2.next()));
        }
        return new SelectTeamViewModel(new SelectTeamModel(arrayList, selectTeamItemModel, str2, selectTeamItemModel != null, punchFlowConfig.getMultipleRoAndTeamClockingEnabled()), timeClockPunch);
    }
}
