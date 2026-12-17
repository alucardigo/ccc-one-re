package com.cccis.cccone.rfmobilex.fusionai;

import com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader;
import com.cccis.cccone.xrfmobile.core.io.IFileSystemPaths;
import com.cccis.cccone.xrfmobile.core.io.IZipExtractor;
import com.cccis.cccone.xrfmobile.services.aiModelPackage.IModelPackageService;
import com.cccis.cccone.xrfmobile.services.keyVault.IKeyVaultService;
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
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: compiled from: FusionAIModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"fusionAIModule", "Lorg/koin/core/module/Module;", "fusionai"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FusionAIModuleKt {
    public static final Module fusionAIModule() {
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.FusionAIModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FusionAIModuleKt.fusionAIModule$lambda$0((Module) obj);
            }
        }, 1, null);
    }

    static final Unit fusionAIModule$lambda$0(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.cccis.cccone.rfmobilex.fusionai.FusionAIModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FusionAIModuleKt.fusionAIModule$lambda$0$0((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FusionAIModelLoader.class), null, function2, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FusionAIModelLoader fusionAIModule$lambda$0$0(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new FusionAIModelLoader((IZipExtractor) single.get(Reflection.getOrCreateKotlinClass(IZipExtractor.class), null, null), (IModelPackageService) single.get(Reflection.getOrCreateKotlinClass(IModelPackageService.class), null, null), (IKeyVaultService) single.get(Reflection.getOrCreateKotlinClass(IKeyVaultService.class), null, null), (IFileSystemPaths) single.get(Reflection.getOrCreateKotlinClass(IFileSystemPaths.class), null, null));
    }
}
