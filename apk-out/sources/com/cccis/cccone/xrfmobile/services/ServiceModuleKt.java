package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.xrfmobile.core.crypto.ICryptoService;
import com.cccis.cccone.xrfmobile.services.aiModelPackage.IModelPackageService;
import com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService;
import com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient;
import com.cccis.cccone.xrfmobile.services.environment.EnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService;
import io.ktor.client.HttpClient;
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

/* JADX INFO: compiled from: ServiceModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"serviceModule", "Lorg/koin/core/module/Module;", "getServiceModule", "()Lorg/koin/core/module/Module;", "services"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ServiceModuleKt {
    private static final Module serviceModule = ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.xrfmobile.services.ServiceModuleKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ServiceModuleKt.serviceModule$lambda$0((Module) obj);
        }
    }, 1, null);

    public static final Module getServiceModule() {
        return serviceModule;
    }

    static final Unit serviceModule$lambda$0(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.cccis.cccone.xrfmobile.services.ServiceModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ServiceModuleKt.serviceModule$lambda$0$0((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, function2, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        Function2 function3 = new Function2() { // from class: com.cccis.cccone.xrfmobile.services.ServiceModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ServiceModuleKt.serviceModule$lambda$0$1((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IModelPackageService.class), null, function3, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function4 = new Function2() { // from class: com.cccis.cccone.xrfmobile.services.ServiceModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ServiceModuleKt.serviceModule$lambda$0$2((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(HttpClient.class), null, function4, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module, factoryInstanceFactory2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IEnvironmentSettingsService serviceModule$lambda$0$0(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new EnvironmentSettingsService((IApplicationSettingsService) single.get(Reflection.getOrCreateKotlinClass(IApplicationSettingsService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IModelPackageService serviceModule$lambda$0$1(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ModelPackageService((IEnvironmentSettingsService) factory.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null), (ICryptoService) factory.get(Reflection.getOrCreateKotlinClass(ICryptoService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpClient serviceModule$lambda$0$2(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return RFHttpClient.INSTANCE.create(null, (IHttpInterceptorClient) factory.get(Reflection.getOrCreateKotlinClass(IHttpInterceptorClient.class), null, null));
    }
}
