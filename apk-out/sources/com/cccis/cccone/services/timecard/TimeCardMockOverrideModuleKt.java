package com.cccis.cccone.services.timecard;

import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MockTimeCardService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.MutableScenarioProvider;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.mock.StaticTimecardStore;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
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
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: compiled from: TimeCardMockOverrideModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, d2 = {"timeCardMockOverrideModule", "Lorg/koin/core/module/Module;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeCardMockOverrideModuleKt {
    public static final Module timeCardMockOverrideModule() {
        return ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.services.timecard.TimeCardMockOverrideModuleKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeCardMockOverrideModuleKt.timeCardMockOverrideModule$lambda$0((Module) obj);
            }
        }, 1, null);
    }

    static final Unit timeCardMockOverrideModule$lambda$0(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.cccis.cccone.services.timecard.TimeCardMockOverrideModuleKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TimeCardMockOverrideModuleKt.timeCardMockOverrideModule$lambda$0$0((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory<?> singleInstanceFactory = new SingleInstanceFactory<>(new BeanDefinition(ScopeRegistry.INSTANCE.getRootScopeQualifier(), Reflection.getOrCreateKotlinClass(ITimeCardService.class), null, function2, Kind.Singleton, CollectionsKt.emptyList(), null, 64, null));
        SingleInstanceFactory<?> singleInstanceFactory2 = singleInstanceFactory;
        module.indexPrimaryType(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ITimeCardService timeCardMockOverrideModule$lambda$0$0(Scope single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter(single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new TimeCardServiceRouter(new TimeCardService((IEnvironmentSettingsService) single.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), null, null)), new MockTimeCardService(new StaticTimecardStore(null, MutableScenarioProvider.INSTANCE, 1, null), 0L, null, 6, null), new Function0() { // from class: com.cccis.cccone.services.timecard.TimeCardMockOverrideModuleKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TimeCardMockOverrideModuleKt.timeCardMockOverrideModule$lambda$0$0$0());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean timeCardMockOverrideModule$lambda$0$0$0() {
        Boolean bool;
        UserSettingsService currentUserSettingsService$androidApp = CCCOneApplication.INSTANCE.getInstance().getCurrentUserSettingsService$androidApp();
        if (currentUserSettingsService$androidApp == null || (bool = (Boolean) currentUserSettingsService$androidApp.getSetting(SettingKeys.User.UseMockTimeCardData, false)) == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
