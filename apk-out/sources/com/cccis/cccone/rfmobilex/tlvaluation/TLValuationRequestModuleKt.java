package com.cccis.cccone.rfmobilex.tlvaluation;

import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailViewModel;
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
import org.koin.core.error.DefinitionParameterException;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
import org.koin.ext.KClassExtKt;

/* JADX INFO: compiled from: TLValuationRequestModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"tlValuationRequestModule", "Lorg/koin/core/module/Module;", "viewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;", "tlvaluation"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRequestModuleKt {
    public static final Module tlValuationRequestModule(final TLValuationRequestViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.TLValuationRequestModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TLValuationRequestModuleKt.tlValuationRequestModule$lambda$0(viewModel, (Module) obj);
            }
        }, 1, null);
    }

    static final Unit tlValuationRequestModule$lambda$0(final TLValuationRequestViewModel tLValuationRequestViewModel, Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.TLValuationRequestModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TLValuationRequestModuleKt.tlValuationRequestModule$lambda$0$0(tLValuationRequestViewModel, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VehicleConditionDetailViewModel.class), null, function2, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function3 = new Function2() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.TLValuationRequestModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TLValuationRequestModuleKt.tlValuationRequestModule$lambda$0$1(tLValuationRequestViewModel, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TLValuationRefurbishmentDetailViewModel.class), null, function3, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module, factoryInstanceFactory2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TLValuationRefurbishmentDetailViewModel tlValuationRequestModule$lambda$0$1(TLValuationRequestViewModel tLValuationRequestViewModel, Scope factory, ParametersHolder parameter) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        return new TLValuationRefurbishmentDetailViewModel((TLValuationRefurbishmentDetailModel) parameter.get(0), tLValuationRequestViewModel.getRefurbishmentsViewModel(), (ITLValuationService) factory.get(Reflection.getOrCreateKotlinClass(ITLValuationService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VehicleConditionDetailViewModel tlValuationRequestModule$lambda$0$0(TLValuationRequestViewModel tLValuationRequestViewModel, Scope factory, ParametersHolder parameter) throws DefinitionParameterException {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Object orNull = parameter.getOrNull(Reflection.getOrCreateKotlinClass(VehicleConditionDetailModel.class));
        if (orNull != null) {
            return new VehicleConditionDetailViewModel((VehicleConditionDetailModel) orNull, tLValuationRequestViewModel.getVehicleConditionViewModel());
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VehicleConditionDetailModel.class)) + '\'');
    }
}
