package com.cccis.cccone.rfmobilex.fusionai;

import com.cccis.cccone.rfmobilex.fusionai.dataDetector.EmptyPlatformDataDetectionEngineRegistry;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDataDetectorOrchestrator;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.PlatformDataDetectionEngineRegistry;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.IGraphDistanceProviding;
import com.cccis.cccone.rfmobilex.fusionai.stabilizers.VehicleGraphManager;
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

/* JADX INFO: compiled from: FusionAICameraModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"fusionAICameraModule", "Lorg/koin/core/module/Module;", "platformDataDetectionEngineRegistry", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;", "fusionai"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FusionAICameraModuleKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final PlatformDataDetectionEngineRegistry fusionAICameraModule$lambda$0$0(PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return platformDataDetectionEngineRegistry;
    }

    public static /* synthetic */ Module fusionAICameraModule$default(PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry, int i, Object obj) {
        if ((i & 1) != 0) {
            platformDataDetectionEngineRegistry = EmptyPlatformDataDetectionEngineRegistry.INSTANCE;
        }
        return fusionAICameraModule(platformDataDetectionEngineRegistry);
    }

    public static final Module fusionAICameraModule(final PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry) {
        Intrinsics.checkNotNullParameter(platformDataDetectionEngineRegistry, "platformDataDetectionEngineRegistry");
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.FusionAICameraModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAICameraModuleKt.fusionAICameraModule$lambda$0(platformDataDetectionEngineRegistry, (Module) obj);
            }
        }, 1, null);
    }

    static final Unit fusionAICameraModule$lambda$0(final PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry, Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.cccis.cccone.rfmobilex.fusionai.FusionAICameraModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FusionAICameraModuleKt.fusionAICameraModule$lambda$0$0(platformDataDetectionEngineRegistry, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(PlatformDataDetectionEngineRegistry.class), null, function2, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        Function2 function3 = new Function2() { // from class: com.cccis.cccone.rfmobilex.fusionai.FusionAICameraModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FusionAICameraModuleKt.fusionAICameraModule$lambda$0$1((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IGraphDistanceProviding.class), null, function3, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
        module.indexPrimaryType(singleInstanceFactory4);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        new KoinDefinition(module, singleInstanceFactory4);
        Function2 function4 = new Function2() { // from class: com.cccis.cccone.rfmobilex.fusionai.FusionAICameraModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FusionAICameraModuleKt.fusionAICameraModule$lambda$0$2((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FusionAIDataDetectorOrchestrator.class), null, function4, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IGraphDistanceProviding fusionAICameraModule$lambda$0$1(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new VehicleGraphManager(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FusionAIDataDetectorOrchestrator fusionAICameraModule$lambda$0$2(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new FusionAIDataDetectorOrchestrator((PlatformDataDetectionEngineRegistry) factory.get(Reflection.getOrCreateKotlinClass(PlatformDataDetectionEngineRegistry.class), null, null));
    }
}
