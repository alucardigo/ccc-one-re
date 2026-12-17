package com.cccis.cccone.rfmobilex.parts;

import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModelFactory;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceScanDetailViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchModelFactory;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.common.services.ISharedReferenceDataService;
import com.cccis.cccone.xrfmobile.common.services.IWorkfileSearchService;
import com.cccis.cccone.xrfmobile.services.vendor.IVendorService;
import com.cccis.cccone.xrfmobile.services.workfile.IWorkfileManagementService;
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
import org.koin.core.instance.ScopedInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;
import org.koin.dsl.ScopeDSL;
import org.koin.ext.KClassExtKt;

/* JADX INFO: compiled from: PartsModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"partsModule", "Lorg/koin/core/module/Module;", "getPartsModule", "()Lorg/koin/core/module/Module;", "parts"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PartsModuleKt {
    private static final Module partsModule = ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.PartsModuleKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PartsModuleKt.partsModule$lambda$0((Module) obj);
        }
    }, 1, null);

    public static final Module getPartsModule() {
        return partsModule;
    }

    static final Unit partsModule$lambda$0(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.cccis.cccone.rfmobilex.parts.PartsModuleKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PartsModuleKt.partsModule$lambda$0$0((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VendorSearchModelFactory.class), null, function2, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function3 = new Function2() { // from class: com.cccis.cccone.rfmobilex.parts.PartsModuleKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PartsModuleKt.partsModule$lambda$0$1((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(VendorSearchViewModel.class), null, function3, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module, factoryInstanceFactory2);
        Function2 function4 = new Function2() { // from class: com.cccis.cccone.rfmobilex.parts.PartsModuleKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PartsModuleKt.partsModule$lambda$0$2((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InvoiceDetailModelFactory.class), null, function4, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory3);
        new KoinDefinition(module, factoryInstanceFactory3);
        Function2 function5 = new Function2() { // from class: com.cccis.cccone.rfmobilex.parts.PartsModuleKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PartsModuleKt.partsModule$lambda$0$3((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InvoicesViewModel.class), null, function5, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory4);
        new KoinDefinition(module, factoryInstanceFactory4);
        Function2 function6 = new Function2() { // from class: com.cccis.cccone.rfmobilex.parts.PartsModuleKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PartsModuleKt.partsModule$lambda$0$4((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(InvoiceDetailViewModel.class), null, function6, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory5);
        new KoinDefinition(module, factoryInstanceFactory5);
        module.scope(QualifierKt.named(InvoicingScopes.INSTANCE.getInvoiceDetail()), new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.PartsModuleKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartsModuleKt.partsModule$lambda$0$5((ScopeDSL) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VendorSearchModelFactory partsModule$lambda$0$0(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new VendorSearchModelFactory((ISharedReferenceDataService) factory.get(Reflection.getOrCreateKotlinClass(ISharedReferenceDataService.class), null, null), (SharedAppViewModel) factory.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VendorSearchViewModel partsModule$lambda$0$1(Scope factory, ParametersHolder parameter) throws DefinitionParameterException {
        VendorSearchModel vendorSearchModel;
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        if (parameter.isNotEmpty()) {
            Object orNull = parameter.getOrNull(Reflection.getOrCreateKotlinClass(VendorSearchModel.class));
            if (orNull == null) {
                throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(VendorSearchModel.class)) + '\'');
            }
            vendorSearchModel = (VendorSearchModel) orNull;
        } else {
            vendorSearchModel = null;
        }
        return new VendorSearchViewModel(vendorSearchModel, (IVendorService) factory.get(Reflection.getOrCreateKotlinClass(IVendorService.class), null, null), (VendorSearchModelFactory) factory.get(Reflection.getOrCreateKotlinClass(VendorSearchModelFactory.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InvoiceDetailModelFactory partsModule$lambda$0$2(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new InvoiceDetailModelFactory((IWorkfileManagementService) factory.get(Reflection.getOrCreateKotlinClass(IWorkfileManagementService.class), null, null), (IWorkfileSearchService) factory.get(Reflection.getOrCreateKotlinClass(IWorkfileSearchService.class), null, null), (ISharedReferenceDataService) factory.get(Reflection.getOrCreateKotlinClass(ISharedReferenceDataService.class), null, null), (SharedAppViewModel) factory.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InvoicesViewModel partsModule$lambda$0$3(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new InvoicesViewModel((IPartsService) factory.get(Reflection.getOrCreateKotlinClass(IPartsService.class), null, null), (InvoiceDetailModelFactory) factory.get(Reflection.getOrCreateKotlinClass(InvoiceDetailModelFactory.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit partsModule$lambda$0$5(ScopeDSL scope) {
        Intrinsics.checkNotNullParameter(scope, "$this$scope");
        Function2 function2 = new Function2() { // from class: com.cccis.cccone.rfmobilex.parts.PartsModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PartsModuleKt.partsModule$lambda$0$5$0((Scope) obj, (ParametersHolder) obj2);
            }
        };
        ScopedInstanceFactory scopedInstanceFactory = new ScopedInstanceFactory(new BeanDefinition(scope.getScopeQualifier(), Reflection.getOrCreateKotlinClass(InvoiceItemsViewModel.class), null, function2, Kind.Scoped, CollectionsKt.emptyList(), null, 64, null), false, 2, null);
        scope.getModule().indexPrimaryType(scopedInstanceFactory);
        new KoinDefinition(scope.getModule(), scopedInstanceFactory);
        Function2 function3 = new Function2() { // from class: com.cccis.cccone.rfmobilex.parts.PartsModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PartsModuleKt.partsModule$lambda$0$5$1((Scope) obj, (ParametersHolder) obj2);
            }
        };
        Module module = scope.getModule();
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(scope.getScopeQualifier(), Reflection.getOrCreateKotlinClass(InvoiceItemViewModel.class), null, function3, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function4 = new Function2() { // from class: com.cccis.cccone.rfmobilex.parts.PartsModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PartsModuleKt.partsModule$lambda$0$5$2((Scope) obj, (ParametersHolder) obj2);
            }
        };
        Module module2 = scope.getModule();
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(scope.getScopeQualifier(), Reflection.getOrCreateKotlinClass(PartDetailViewModel.class), null, function4, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module2.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module2, factoryInstanceFactory2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InvoiceItemViewModel partsModule$lambda$0$5$1(Scope factory, ParametersHolder parameters) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        InvoiceItemModel invoiceItemModel = (InvoiceItemModel) parameters.get(0);
        InvoiceItemsViewModel invoiceItemsViewModel = (InvoiceItemsViewModel) parameters.get(1);
        Object sourceValue = factory.getSourceValue();
        if (!(sourceValue instanceof InvoiceDetailViewModel)) {
            sourceValue = null;
        }
        InvoiceDetailViewModel invoiceDetailViewModel = (InvoiceDetailViewModel) sourceValue;
        Intrinsics.checkNotNull(invoiceDetailViewModel);
        return new InvoiceItemViewModel(invoiceItemModel, invoiceItemsViewModel, invoiceDetailViewModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InvoiceItemsViewModel partsModule$lambda$0$5$0(Scope scoped, ParametersHolder parameter) throws DefinitionParameterException {
        Intrinsics.checkNotNullParameter(scoped, "$this$scoped");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Object orNull = parameter.getOrNull(Reflection.getOrCreateKotlinClass(InvoiceItemsModel.class));
        if (orNull != null) {
            InvoiceItemsModel invoiceItemsModel = (InvoiceItemsModel) orNull;
            Object sourceValue = scoped.getSourceValue();
            if (!(sourceValue instanceof InvoiceDetailViewModel)) {
                sourceValue = null;
            }
            InvoiceDetailViewModel invoiceDetailViewModel = (InvoiceDetailViewModel) sourceValue;
            Intrinsics.checkNotNull(invoiceDetailViewModel);
            return new InvoiceItemsViewModel(invoiceItemsModel, invoiceDetailViewModel);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(InvoiceItemsModel.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PartDetailViewModel partsModule$lambda$0$5$2(Scope factory, ParametersHolder parameter) throws DefinitionParameterException {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Object orNull = parameter.getOrNull(Reflection.getOrCreateKotlinClass(PartDetailModel.class));
        if (orNull != null) {
            PartDetailModel partDetailModel = (PartDetailModel) orNull;
            Object orNull2 = parameter.getOrNull(Reflection.getOrCreateKotlinClass(InvoiceItemsViewModel.class));
            if (orNull2 != null) {
                InvoiceItemsViewModel invoiceItemsViewModel = (InvoiceItemsViewModel) orNull2;
                Object orNull3 = parameter.getOrNull(Reflection.getOrCreateKotlinClass(Boolean.class));
                if (orNull3 != null) {
                    boolean zBooleanValue = ((Boolean) orNull3).booleanValue();
                    Object sourceValue = factory.getSourceValue();
                    Object obj = null;
                    if (!(sourceValue instanceof InvoiceDetailViewModel)) {
                        sourceValue = null;
                    }
                    InvoiceDetailViewModel invoiceDetailViewModel = (InvoiceDetailViewModel) sourceValue;
                    Intrinsics.checkNotNull(invoiceDetailViewModel);
                    for (Object obj2 : invoiceItemsViewModel.getItems().getValue()) {
                        if (Intrinsics.areEqual(((InvoiceItemViewModel) obj2).getModel().getValue().getId(), partDetailModel.getId())) {
                            obj = obj2;
                            break;
                        }
                    }
                    return new PartDetailViewModel(partDetailModel, (InvoiceItemViewModel) obj, invoiceDetailViewModel, zBooleanValue);
                }
                throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Boolean.class)) + '\'');
            }
            throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(InvoiceItemsViewModel.class)) + '\'');
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(PartDetailModel.class)) + '\'');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InvoiceDetailViewModel partsModule$lambda$0$4(Scope factory, ParametersHolder parameter) throws DefinitionParameterException {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Object orNull = parameter.getOrNull(Reflection.getOrCreateKotlinClass(InvoiceDetailModel.class));
        if (orNull != null) {
            return new InvoiceScanDetailViewModel((InvoiceDetailModel) orNull);
        }
        throw new DefinitionParameterException("No value found for type '" + KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(InvoiceDetailModel.class)) + '\'');
    }
}
