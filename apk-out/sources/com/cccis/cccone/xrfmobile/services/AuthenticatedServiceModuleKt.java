package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse;
import com.cccis.cccone.domainObjects.rfcloud.authentication.UserCredential;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.services.attachment.AttachmentService;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.services.keyVault.IModelAccessTokenService;
import com.cccis.cccone.xrfmobile.services.keyVault.ModelAccessTokenService;
import com.cccis.cccone.xrfmobile.services.vendor.IVendorService;
import com.cccis.cccone.xrfmobile.services.vendor.VendorService;
import com.cccis.cccone.xrfmobile.services.workfile.IWorkfileManagementService;
import com.cccis.cccone.xrfmobile.services.workfile.WorkfileManagementService;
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
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: compiled from: AuthenticatedServiceModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"authenticatedServiceModule", "Lorg/koin/core/module/Module;", "authenticationResponse", "Lcom/cccis/cccone/domainObjects/rfcloud/authentication/AuthenticationResponse;", "accessToken", "", "services"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AuthenticatedServiceModuleKt {
    public static final Module authenticatedServiceModule(AuthenticationResponse authenticationResponse, final String accessToken) {
        Intrinsics.checkNotNullParameter(authenticationResponse, "authenticationResponse");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.xrfmobile.services.AuthenticatedServiceModuleKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthenticatedServiceModuleKt.authenticatedServiceModule$lambda$0(accessToken, (Module) obj);
            }
        }, 1, null);
    }

    static final Unit authenticatedServiceModule$lambda$0(final String str, Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.cccis.cccone.xrfmobile.services.AuthenticatedServiceModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedServiceModuleKt.authenticatedServiceModule$lambda$0$0((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(HttpClient.class), null, function2, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        StringQualifier stringQualifierNamed = QualifierKt.named("Okta");
        Function2 function3 = new Function2() { // from class: com.cccis.cccone.xrfmobile.services.AuthenticatedServiceModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedServiceModuleKt.authenticatedServiceModule$lambda$0$1(str, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierNamed, function3, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory2);
        new KoinDefinition(module, factoryInstanceFactory2);
        StringQualifier stringQualifierNamed2 = QualifierKt.named("OneCore");
        Function2 function4 = new Function2() { // from class: com.cccis.cccone.xrfmobile.services.AuthenticatedServiceModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedServiceModuleKt.authenticatedServiceModule$lambda$0$2((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierNamed2, function4, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory3);
        new KoinDefinition(module, factoryInstanceFactory3);
        StringQualifier stringQualifierNamed3 = QualifierKt.named("EaaS");
        Function2 function5 = new Function2() { // from class: com.cccis.cccone.xrfmobile.services.AuthenticatedServiceModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedServiceModuleKt.authenticatedServiceModule$lambda$0$3((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierNamed3, function5, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory4);
        new KoinDefinition(module, factoryInstanceFactory4);
        Function2 function6 = new Function2() { // from class: com.cccis.cccone.xrfmobile.services.AuthenticatedServiceModuleKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedServiceModuleKt.authenticatedServiceModule$lambda$0$4((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IAttachmentService.class), null, function6, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory5);
        new KoinDefinition(module, factoryInstanceFactory5);
        Function2 function7 = new Function2() { // from class: com.cccis.cccone.xrfmobile.services.AuthenticatedServiceModuleKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedServiceModuleKt.authenticatedServiceModule$lambda$0$5((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IModelAccessTokenService.class), null, function7, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory6);
        new KoinDefinition(module, factoryInstanceFactory6);
        Function2 function8 = new Function2() { // from class: com.cccis.cccone.xrfmobile.services.AuthenticatedServiceModuleKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedServiceModuleKt.authenticatedServiceModule$lambda$0$6((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IWorkfileManagementService.class), null, function8, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory7);
        new KoinDefinition(module, factoryInstanceFactory7);
        Function2 function9 = new Function2() { // from class: com.cccis.cccone.xrfmobile.services.AuthenticatedServiceModuleKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedServiceModuleKt.authenticatedServiceModule$lambda$0$7((Scope) obj, (ParametersHolder) obj2);
            }
        };
        FactoryInstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IVendorService.class), null, function9, Kind.Factory, CollectionsKt.emptyList(), null, 64, null));
        module.indexPrimaryType(factoryInstanceFactory8);
        new KoinDefinition(module, factoryInstanceFactory8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpClient authenticatedServiceModule$lambda$0$0(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return RFHttpClient.INSTANCE.create((UserCredential) factory.get(Reflection.getOrCreateKotlinClass(UserCredential.class), null, null), (IHttpInterceptorClient) factory.get(Reflection.getOrCreateKotlinClass(IHttpInterceptorClient.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpClient authenticatedServiceModule$lambda$0$1(String str, Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return OktaHttpClient.INSTANCE.create(str, (IHttpInterceptorClient) factory.get(Reflection.getOrCreateKotlinClass(IHttpInterceptorClient.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpClient authenticatedServiceModule$lambda$0$2(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return OneCoreHttpClient.INSTANCE.create((SharedAppViewModel) factory.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null), (IHttpInterceptorClient) factory.get(Reflection.getOrCreateKotlinClass(IHttpInterceptorClient.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpClient authenticatedServiceModule$lambda$0$3(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return EaaSHttpClient.INSTANCE.create((SharedAppViewModel) factory.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null), (IHttpInterceptorClient) factory.get(Reflection.getOrCreateKotlinClass(IHttpInterceptorClient.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IAttachmentService authenticatedServiceModule$lambda$0$4(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AttachmentService((IEnvironmentSettingsService) factory.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IModelAccessTokenService authenticatedServiceModule$lambda$0$5(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new ModelAccessTokenService((IEnvironmentSettingsService) factory.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IWorkfileManagementService authenticatedServiceModule$lambda$0$6(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new WorkfileManagementService((IEnvironmentSettingsService) factory.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IVendorService authenticatedServiceModule$lambda$0$7(Scope factory, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(factory, "$this$factory");
        Intrinsics.checkNotNullParameter(it, "it");
        return new VendorService((IEnvironmentSettingsService) factory.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null));
    }
}
