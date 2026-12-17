package com.cccis.cccone.rfmobilex.timemanagement;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunchModuleKt;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: compiled from: TimeManagementModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"createTimeManagementModule", "Lorg/koin/core/module/Module;", "timeClockHomeCardModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;", "timeClockHomeCardContentModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "timemanagement"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeManagementModuleKt {
    public static final Module createTimeManagementModule(final TimeClockHomeCardModel timeClockHomeCardModel, final ITimeClockContentBaseModel timeClockHomeCardContentModel) {
        Intrinsics.checkNotNullParameter(timeClockHomeCardModel, "timeClockHomeCardModel");
        Intrinsics.checkNotNullParameter(timeClockHomeCardContentModel, "timeClockHomeCardContentModel");
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.TimeManagementModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeManagementModuleKt.createTimeManagementModule$lambda$0(timeClockHomeCardModel, timeClockHomeCardContentModel, (Module) obj);
            }
        }, 1, null);
    }

    static final Unit createTimeManagementModule$lambda$0(final TimeClockHomeCardModel timeClockHomeCardModel, final ITimeClockContentBaseModel iTimeClockContentBaseModel, Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.includes(TimeClockPunchModuleKt.getTimeClockPunchModule());
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TimeClockHomeCardViewModel.class), null, new Function2() { // from class: com.cccis.cccone.rfmobilex.timemanagement.TimeManagementModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TimeManagementModuleKt.createTimeManagementModule$lambda$0$0(timeClockHomeCardModel, iTimeClockContentBaseModel, (Scope) obj, (ParametersHolder) obj2);
            }
        }, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SelectPunchTypeViewModel.class), null, new Function2() { // from class: com.cccis.cccone.rfmobilex.timemanagement.TimeManagementModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TimeManagementModuleKt.createTimeManagementModule$lambda$0$1((Scope) obj, (ParametersHolder) obj2);
            }
        }, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeClockHomeCardViewModel createTimeManagementModule$lambda$0$0(TimeClockHomeCardModel timeClockHomeCardModel, ITimeClockContentBaseModel iTimeClockContentBaseModel, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TimeClockHomeCardViewModel(timeClockHomeCardModel, iTimeClockContentBaseModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelectPunchTypeViewModel createTimeManagementModule$lambda$0$1(Scope factory, ParametersHolder parameter) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        return new SelectPunchTypeViewModel((SelectPunchTypeModel) parameter.get(0));
    }
}
