package com.cccis.cccone.rfmobilex.workfile;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAISessionCache;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.IFusionAISessionCache;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationOfficeConfigService;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationReportService;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService;
import com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationOfficeConfigService;
import com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationReportService;
import com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationService;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestModelFactory;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.IPhotoProcessor;
import com.cccis.cccone.rfmobilex.workfilecommon.photoservice.IWorkfilePhotoService;
import com.cccis.cccone.rfmobilex.workfilecommon.photoservice.WorkfilePhotoService;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.IPhotoUploader;
import com.cccis.cccone.rfmobilex.workfilecommon.services.ISharedWorkfileService;
import com.cccis.cccone.rfmobilex.workfilecommon.services.IWorkfileValidationService;
import com.cccis.cccone.rfmobilex.workfilecommon.services.SharedWorkfileService;
import com.cccis.cccone.rfmobilex.workfilecommon.services.WorkfileValidationService;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache;
import com.cccis.cccone.xrfmobile.core.messaging.EventBus;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.services.estimating.IEaasService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.error.DefinitionParameterException;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
import org.koin.ext.KClassExtKt;

/* JADX INFO: compiled from: createWorkfileModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"createWorkfileModule", "Lorg/koin/core/module/Module;", "workfileComponentFactory", "Lcom/cccis/cccone/rfmobilex/workfile/IWorkfileComponentFactory;", "workfileModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;", "workfile"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CreateWorkfileModuleKt {
    public static final Module createWorkfileModule(final IWorkfileComponentFactory workfileComponentFactory, final SharedWorkfileModel workfileModel) {
        Intrinsics.checkNotNullParameter(workfileComponentFactory, "workfileComponentFactory");
        Intrinsics.checkNotNullParameter(workfileModel, "workfileModel");
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0(workfileComponentFactory, workfileModel, (Module) obj);
            }
        }, 1, null);
    }

    static final Unit createWorkfileModule$lambda$0(final IWorkfileComponentFactory iWorkfileComponentFactory, final SharedWorkfileModel sharedWorkfileModel, Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$0((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IFusionAISessionCache.class), null, function2, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        Function2 function3 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$1(iWorkfileComponentFactory, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IEaasService.class), null, function3, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function4 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$2(iWorkfileComponentFactory, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IPhotoProcessor.class), null, function4, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module, factoryInstanceFactory2);
        Function2 function5 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$3(iWorkfileComponentFactory, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IPhotoUploader.class), null, function5, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory3);
        new KoinDefinition(module, factoryInstanceFactory3);
        Function2 function6 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$4((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IWorkfilePhotoService.class), null, function6, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory4);
        new KoinDefinition(module, factoryInstanceFactory4);
        Function2 function7 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$5(sharedWorkfileModel, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ISharedWorkfileService.class), null, function7, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory5);
        new KoinDefinition(module, factoryInstanceFactory5);
        Function2 function8 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$6(sharedWorkfileModel, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IWorkfileValidationService.class), null, function8, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
        module.indexPrimaryType(singleInstanceFactory4);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        new KoinDefinition(module, singleInstanceFactory4);
        Function2 function9 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$7(sharedWorkfileModel, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory5 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), null, function9, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory6 = singleInstanceFactory5;
        module.indexPrimaryType(singleInstanceFactory6);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory5);
        }
        new KoinDefinition(module, singleInstanceFactory6);
        Function2 function10 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$8(sharedWorkfileModel, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ITLValuationService.class), null, function10, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory6);
        new KoinDefinition(module, factoryInstanceFactory6);
        Function2 function11 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$9((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory7 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ITLValuationOfficeConfigService.class), null, function11, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory8 = singleInstanceFactory7;
        module.indexPrimaryType(singleInstanceFactory8);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory7);
        }
        new KoinDefinition(module, singleInstanceFactory8);
        Function2 function12 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$10((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory9 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ITLValuationReportService.class), null, function12, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory10 = singleInstanceFactory9;
        module.indexPrimaryType(singleInstanceFactory10);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory9);
        }
        new KoinDefinition(module, singleInstanceFactory10);
        Function2 function13 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$11((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TLValuationRequestModelFactory.class), null, function13, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory7);
        new KoinDefinition(module, factoryInstanceFactory7);
        Function2 function14 = new Function2() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$12((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(TLValuationRequestViewModel.class), null, function14, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory8);
        new KoinDefinition(module, factoryInstanceFactory8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IFusionAISessionCache createWorkfileModule$lambda$0$0(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new FusionAISessionCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IEaasService createWorkfileModule$lambda$0$1(IWorkfileComponentFactory iWorkfileComponentFactory, Scope factory, ParametersHolder parameter) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        return iWorkfileComponentFactory.eaasService(((Number) parameter.get(0)).longValue(), ((Boolean) parameter.get(1)).booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IPhotoProcessor createWorkfileModule$lambda$0$2(IWorkfileComponentFactory iWorkfileComponentFactory, Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return iWorkfileComponentFactory.getPhotoProcessor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IPhotoUploader createWorkfileModule$lambda$0$3(IWorkfileComponentFactory iWorkfileComponentFactory, Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return iWorkfileComponentFactory.getPhotoUploader();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IWorkfilePhotoService createWorkfileModule$lambda$0$4(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new WorkfilePhotoService((IPhotoProcessor) factory.get(Reflection.getOrCreateKotlinClass(IPhotoProcessor.class), null, null), (IPhotoUploader) factory.get(Reflection.getOrCreateKotlinClass(IPhotoUploader.class), null, null), (SharedAppViewModel) factory.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ISharedWorkfileService createWorkfileModule$lambda$0$5(final SharedWorkfileModel sharedWorkfileModel, Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SharedWorkfileService((IEaasService) factory.get(Reflection.getOrCreateKotlinClass(IEaasService.class), null, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$5$0(sharedWorkfileModel);
            }
        }), (IEnvironmentSettingsService) factory.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder createWorkfileModule$lambda$0$5$0(SharedWorkfileModel sharedWorkfileModel) {
        return ParametersHolderKt.parametersOf(Long.valueOf(sharedWorkfileModel.getWorkfileId()), Boolean.valueOf(sharedWorkfileModel.isNative()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IWorkfileValidationService createWorkfileModule$lambda$0$6(final SharedWorkfileModel sharedWorkfileModel, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new WorkfileValidationService((IEaasService) single.get(Reflection.getOrCreateKotlinClass(IEaasService.class), null, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$6$0(sharedWorkfileModel);
            }
        }), (IEnvironmentSettingsService) single.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder createWorkfileModule$lambda$0$6$0(SharedWorkfileModel sharedWorkfileModel) {
        return ParametersHolderKt.parametersOf(Long.valueOf(sharedWorkfileModel.getWorkfileId()), Boolean.valueOf(sharedWorkfileModel.isNative()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedWorkfileViewModel createWorkfileModule$lambda$0$7(SharedWorkfileModel sharedWorkfileModel, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SharedWorkfileViewModel(sharedWorkfileModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ITLValuationService createWorkfileModule$lambda$0$8(final SharedWorkfileModel sharedWorkfileModel, Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TLValuationService(sharedWorkfileModel.getWorkfileId(), (IEaasService) factory.get(Reflection.getOrCreateKotlinClass(IEaasService.class), null, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateWorkfileModuleKt.createWorkfileModule$lambda$0$8$0(sharedWorkfileModel);
            }
        }), (IEnvironmentSettingsService) factory.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder createWorkfileModule$lambda$0$8$0(SharedWorkfileModel sharedWorkfileModel) {
        return ParametersHolderKt.parametersOf(Long.valueOf(sharedWorkfileModel.getWorkfileId()), Boolean.valueOf(sharedWorkfileModel.isNative()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ITLValuationOfficeConfigService createWorkfileModule$lambda$0$9(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TLValuationOfficeConfigService((ITLValuationService) single.get(Reflection.getOrCreateKotlinClass(ITLValuationService.class), null, null), (IEnvironmentSettingsService) single.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ITLValuationReportService createWorkfileModule$lambda$0$10(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TLValuationReportService((ISecureFileSystemCache) single.get(Reflection.getOrCreateKotlinClass(ISecureFileSystemCache.class), null, null), (ITLValuationService) single.get(Reflection.getOrCreateKotlinClass(ITLValuationService.class), null, null), (EventBus) single.get(Reflection.getOrCreateKotlinClass(EventBus.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TLValuationRequestModelFactory createWorkfileModule$lambda$0$11(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TLValuationRequestModelFactory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TLValuationRequestViewModel createWorkfileModule$lambda$0$12(Scope factory, ParametersHolder parameter) throws DefinitionParameterException {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Object orNull = parameter.getOrNull(Reflection.getOrCreateKotlinClass(TLValuationRequestModel.class));
        if (orNull != null) {
            return new TLValuationRequestViewModel((TLValuationRequestModel) orNull);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(TLValuationRequestModel.class)) + '\'');
    }
}
