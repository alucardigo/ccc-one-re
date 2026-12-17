package com.cccis.cccone.xrfmobile.common;

import com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse;
import com.cccis.cccone.domainObjects.rfcloud.authentication.UserCredential;
import com.cccis.cccone.xrfmobile.common.services.ISharedBitmapCacheProvider;
import com.cccis.cccone.xrfmobile.common.services.ISharedReferenceDataService;
import com.cccis.cccone.xrfmobile.common.services.IWorkfileSearchService;
import com.cccis.cccone.xrfmobile.common.util.IPermissionsUtil;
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

/* JADX INFO: compiled from: AuthenticatedAppModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"authenticatedAppModule", "Lorg/koin/core/module/Module;", "authenticationResponse", "Lcom/cccis/cccone/domainObjects/rfcloud/authentication/AuthenticationResponse;", "authenticatedAppComponentFactory", "Lcom/cccis/cccone/xrfmobile/common/IAuthenticatedAppComponentFactory;", "common"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AuthenticatedAppModuleKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthenticationResponse authenticatedAppModule$lambda$0$0(AuthenticationResponse authenticationResponse, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return authenticationResponse;
    }

    public static final Module authenticatedAppModule(final AuthenticationResponse authenticationResponse, final IAuthenticatedAppComponentFactory authenticatedAppComponentFactory) {
        Intrinsics.checkNotNullParameter(authenticationResponse, "authenticationResponse");
        Intrinsics.checkNotNullParameter(authenticatedAppComponentFactory, "authenticatedAppComponentFactory");
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.xrfmobile.common.AuthenticatedAppModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthenticatedAppModuleKt.authenticatedAppModule$lambda$0(authenticationResponse, authenticatedAppComponentFactory, (Module) obj);
            }
        }, 1, null);
    }

    static final Unit authenticatedAppModule$lambda$0(final AuthenticationResponse authenticationResponse, final IAuthenticatedAppComponentFactory iAuthenticatedAppComponentFactory, Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.cccis.cccone.xrfmobile.common.AuthenticatedAppModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedAppModuleKt.authenticatedAppModule$lambda$0$0(authenticationResponse, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(AuthenticationResponse.class), null, function2, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        Function2 function3 = new Function2() { // from class: com.cccis.cccone.xrfmobile.common.AuthenticatedAppModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedAppModuleKt.authenticatedAppModule$lambda$0$1(authenticationResponse, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory3 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(UserCredential.class), null, function3, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory4 = singleInstanceFactory3;
        module.indexPrimaryType(singleInstanceFactory4);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        new KoinDefinition(module, singleInstanceFactory4);
        Function2 function4 = new Function2() { // from class: com.cccis.cccone.xrfmobile.common.AuthenticatedAppModuleKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedAppModuleKt.authenticatedAppModule$lambda$0$2(authenticationResponse, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory5 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, function4, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory6 = singleInstanceFactory5;
        module.indexPrimaryType(singleInstanceFactory6);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory5);
        }
        new KoinDefinition(module, singleInstanceFactory6);
        Function2 function5 = new Function2() { // from class: com.cccis.cccone.xrfmobile.common.AuthenticatedAppModuleKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedAppModuleKt.authenticatedAppModule$lambda$0$3(iAuthenticatedAppComponentFactory, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory7 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IWorkfileSearchService.class), null, function5, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory8 = singleInstanceFactory7;
        module.indexPrimaryType(singleInstanceFactory8);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory7);
        }
        new KoinDefinition(module, singleInstanceFactory8);
        Function2 function6 = new Function2() { // from class: com.cccis.cccone.xrfmobile.common.AuthenticatedAppModuleKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedAppModuleKt.authenticatedAppModule$lambda$0$4(iAuthenticatedAppComponentFactory, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory9 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ISharedReferenceDataService.class), null, function6, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory10 = singleInstanceFactory9;
        module.indexPrimaryType(singleInstanceFactory10);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory9);
        }
        new KoinDefinition(module, singleInstanceFactory10);
        Function2 function7 = new Function2() { // from class: com.cccis.cccone.xrfmobile.common.AuthenticatedAppModuleKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedAppModuleKt.authenticatedAppModule$lambda$0$5(iAuthenticatedAppComponentFactory, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory11 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(IPermissionsUtil.class), null, function7, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory12 = singleInstanceFactory11;
        module.indexPrimaryType(singleInstanceFactory12);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory11);
        }
        new KoinDefinition(module, singleInstanceFactory12);
        Function2 function8 = new Function2() { // from class: com.cccis.cccone.xrfmobile.common.AuthenticatedAppModuleKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AuthenticatedAppModuleKt.authenticatedAppModule$lambda$0$6(iAuthenticatedAppComponentFactory, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory13 = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ISharedBitmapCacheProvider.class), null, function8, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory14 = singleInstanceFactory13;
        module.indexPrimaryType(singleInstanceFactory14);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory13);
        }
        new KoinDefinition(module, singleInstanceFactory14);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserCredential authenticatedAppModule$lambda$0$1(AuthenticationResponse authenticationResponse, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new UserCredential(authenticationResponse.getUserID(), authenticationResponse.getSessionKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedAppViewModel authenticatedAppModule$lambda$0$2(AuthenticationResponse authenticationResponse, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SharedAppViewModel(authenticationResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IWorkfileSearchService authenticatedAppModule$lambda$0$3(IAuthenticatedAppComponentFactory iAuthenticatedAppComponentFactory, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return iAuthenticatedAppComponentFactory.getWorkfileSearchService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ISharedReferenceDataService authenticatedAppModule$lambda$0$4(IAuthenticatedAppComponentFactory iAuthenticatedAppComponentFactory, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return iAuthenticatedAppComponentFactory.getReferenceDataService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IPermissionsUtil authenticatedAppModule$lambda$0$5(IAuthenticatedAppComponentFactory iAuthenticatedAppComponentFactory, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return iAuthenticatedAppComponentFactory.getPermissionsUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ISharedBitmapCacheProvider authenticatedAppModule$lambda$0$6(IAuthenticatedAppComponentFactory iAuthenticatedAppComponentFactory, Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return iAuthenticatedAppComponentFactory.getBitmapCacheProvider();
    }
}
