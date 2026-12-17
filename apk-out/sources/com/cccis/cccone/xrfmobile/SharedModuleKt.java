package com.cccis.cccone.xrfmobile;

import com.cccis.cccone.diagnostics.service.DiagnosticsService;
import com.cccis.cccone.diagnostics.service.IDiagnosticsService;
import com.cccis.cccone.rfmobilex.error.ErrorReportingService;
import com.cccis.cccone.rfmobilex.error.IErrorReportBackgroundTaskFactory;
import com.cccis.cccone.rfmobilex.error.IErrorReportFactory;
import com.cccis.cccone.rfmobilex.error.IErrorReportingService;
import com.cccis.cccone.rfmobilex.parts.PartsModuleKt;
import com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService;
import com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.io.IFileSystemPaths;
import com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache;
import com.cccis.cccone.xrfmobile.core.io.SecureFileSystemCache;
import com.cccis.cccone.xrfmobile.core.pendo.IPendoService;
import com.cccis.cccone.xrfmobile.exceptions.IErrorTypeChecker;
import com.cccis.cccone.xrfmobile.services.ServiceModuleKt;
import com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTaskService;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.services.error.ICrashlyticsService;
import com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService;
import com.cccis.cccone.xrfmobile.traceListener.FirebaseErrorTraceListener;
import com.cccis.cccone.xrfmobile.traceListener.WSTErrorTraceListener;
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

/* JADX INFO: compiled from: SharedModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"sharedModule", "Lorg/koin/core/module/Module;", "getSharedModule", "()Lorg/koin/core/module/Module;", "shared"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SharedModuleKt {
    private static final Module sharedModule = ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.xrfmobile.SharedModuleKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return SharedModuleKt.sharedModule$lambda$0((Module) obj);
        }
    }, 1, null);

    public static final Module getSharedModule() {
        return sharedModule;
    }

    static final Unit sharedModule$lambda$0(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        module.includes(ServiceModuleKt.getServiceModule(), PartsModuleKt.getPartsModule());
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ISecureFileSystemCache.class), null, new Function2() { // from class: com.cccis.cccone.xrfmobile.SharedModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SharedModuleKt.sharedModule$lambda$0$0((Scope) obj, (ParametersHolder) obj2);
            }
        }, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IDiagnosticsService.class), null, new Function2() { // from class: com.cccis.cccone.xrfmobile.SharedModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SharedModuleKt.sharedModule$lambda$0$1((Scope) obj, (ParametersHolder) obj2);
            }
        }, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ITimeCardService.class), null, new Function2() { // from class: com.cccis.cccone.xrfmobile.SharedModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SharedModuleKt.sharedModule$lambda$0$2((Scope) obj, (ParametersHolder) obj2);
            }
        }, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
        module.indexPrimaryType(singleInstanceFactory4);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        new KoinDefinition(module, singleInstanceFactory4);
        SingleInstanceFactory<?> singleInstanceFactory5 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IPartsService.class), null, new Function2() { // from class: com.cccis.cccone.xrfmobile.SharedModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SharedModuleKt.sharedModule$lambda$0$3((Scope) obj, (ParametersHolder) obj2);
            }
        }, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory6 = singleInstanceFactory5;
        module.indexPrimaryType(singleInstanceFactory6);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory5);
        }
        new KoinDefinition(module, singleInstanceFactory6);
        SingleInstanceFactory<?> singleInstanceFactory7 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IErrorReportingService.class), null, new Function2() { // from class: com.cccis.cccone.xrfmobile.SharedModuleKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SharedModuleKt.sharedModule$lambda$0$4((Scope) obj, (ParametersHolder) obj2);
            }
        }, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory8 = singleInstanceFactory7;
        module.indexPrimaryType(singleInstanceFactory8);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory7);
        }
        new KoinDefinition(module, singleInstanceFactory8);
        SingleInstanceFactory<?> singleInstanceFactory9 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(WSTErrorTraceListener.class), null, new Function2() { // from class: com.cccis.cccone.xrfmobile.SharedModuleKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SharedModuleKt.sharedModule$lambda$0$5((Scope) obj, (ParametersHolder) obj2);
            }
        }, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory10 = singleInstanceFactory9;
        module.indexPrimaryType(singleInstanceFactory10);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory9);
        }
        new KoinDefinition(module, singleInstanceFactory10);
        SingleInstanceFactory<?> singleInstanceFactory11 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(FirebaseErrorTraceListener.class), null, new Function2() { // from class: com.cccis.cccone.xrfmobile.SharedModuleKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SharedModuleKt.sharedModule$lambda$0$6((Scope) obj, (ParametersHolder) obj2);
            }
        }, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory12 = singleInstanceFactory11;
        module.indexPrimaryType(singleInstanceFactory12);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory11);
        }
        new KoinDefinition(module, singleInstanceFactory12);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ISecureFileSystemCache sharedModule$lambda$0$0(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SecureFileSystemCache((IFileSystemPaths) factory.get(Reflection.getOrCreateKotlinClass(IFileSystemPaths.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IDiagnosticsService sharedModule$lambda$0$1(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DiagnosticsService((IEnvironmentSettingsService) single.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ITimeCardService sharedModule$lambda$0$2(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TimeCardService((IEnvironmentSettingsService) single.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IPartsService sharedModule$lambda$0$3(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PartsService((IEnvironmentSettingsService) single.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null), (IAnalyticsService) single.get(Reflection.getOrCreateKotlinClass(IAnalyticsService.class), null, null), (ISecureFileSystemCache) single.get(Reflection.getOrCreateKotlinClass(ISecureFileSystemCache.class), null, null), (IPendoService) single.get(Reflection.getOrCreateKotlinClass(IPendoService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IErrorReportingService sharedModule$lambda$0$4(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ErrorReportingService((IApplicationSettingsService) single.get(Reflection.getOrCreateKotlinClass(IApplicationSettingsService.class), null, null), (IBackgroundTaskService) single.get(Reflection.getOrCreateKotlinClass(IBackgroundTaskService.class), null, null), (IErrorReportBackgroundTaskFactory) single.get(Reflection.getOrCreateKotlinClass(IErrorReportBackgroundTaskFactory.class), null, null), (ISecureFileSystemCache) single.get(Reflection.getOrCreateKotlinClass(ISecureFileSystemCache.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WSTErrorTraceListener sharedModule$lambda$0$5(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new WSTErrorTraceListener((IErrorReportingService) single.get(Reflection.getOrCreateKotlinClass(IErrorReportingService.class), null, null), (IErrorReportFactory) single.get(Reflection.getOrCreateKotlinClass(IErrorReportFactory.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FirebaseErrorTraceListener sharedModule$lambda$0$6(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new FirebaseErrorTraceListener((IAnalyticsService) single.get(Reflection.getOrCreateKotlinClass(IAnalyticsService.class), null, null), (ICrashlyticsService) single.get(Reflection.getOrCreateKotlinClass(ICrashlyticsService.class), null, null), (IErrorTypeChecker) single.get(Reflection.getOrCreateKotlinClass(IErrorTypeChecker.class), null, null));
    }
}
