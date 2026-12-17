package com.cccis.cccone.xrfmobile.util;

import com.cccis.cccone.xrfmobile.SharedModuleKt;
import com.cccis.cccone.xrfmobile.core.CoreModuleKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;
import org.koin.core.context.DefaultContextExtKt;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: KoinHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n\u001a\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r\u001a\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n\u001a\u0014\u0010\u000f\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r\u001aA\u0010\u0010\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016j\u0004\u0018\u0001`\u0018¢\u0006\u0002\u0010\u0019*2\u0010\u0000\u001a\u0004\b\u0000\u0010\u0001\"\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0002¢\u0006\u0002\b\u00042\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0002¢\u0006\u0002\b\u0004¨\u0006\u001a"}, d2 = {"NativeInjectionFactory", "T", "Lkotlin/Function1;", "Lorg/koin/core/scope/Scope;", "Lkotlin/ExtensionFunctionType;", "initKoin", "Lorg/koin/core/Koin;", "addModule", "", "module", "Lorg/koin/core/module/Module;", "addModules", "modules", "", "removeModule", "removeModules", "koinGet", "clazz", "Lkotlin/reflect/KClass;", "qualifier", "Lorg/koin/core/qualifier/Qualifier;", "parameters", "Lkotlin/Function0;", "Lorg/koin/core/parameter/ParametersHolder;", "Lorg/koin/core/parameter/ParametersDefinition;", "(Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "shared"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class KoinHelperKt {
    public static final Koin initKoin() {
        return DefaultContextExtKt.startKoin((Function1<? super KoinApplication, Unit>) new Function1() { // from class: com.cccis.cccone.xrfmobile.util.KoinHelperKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KoinHelperKt.initKoin$lambda$0((KoinApplication) obj);
            }
        }).getKoin();
    }

    static final Unit initKoin$lambda$0(KoinApplication startKoin) {
        Intrinsics.checkNotNullParameter(startKoin, "$this$startKoin");
        startKoin.allowOverride(true);
        startKoin.modules(CoreModuleKt.getCoreModule(), SharedModuleKt.getSharedModule());
        return Unit.INSTANCE;
    }

    public static final void addModule(Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        DefaultContextExtKt.loadKoinModules(module);
    }

    public static final void addModules(List<Module> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        DefaultContextExtKt.loadKoinModules(modules);
    }

    public static final void removeModule(Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        DefaultContextExtKt.unloadKoinModules(module);
    }

    public static final void removeModules(List<Module> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        DefaultContextExtKt.unloadKoinModules(modules);
    }

    public static /* synthetic */ Object koinGet$default(KClass kClass, Qualifier qualifier, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            qualifier = null;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        return koinGet(kClass, qualifier, function0);
    }

    public static final <T> T koinGet(KClass<?> clazz, Qualifier qualifier, Function0<? extends ParametersHolder> function0) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) KoinPlatformTools.INSTANCE.defaultContext().get().get(clazz, qualifier, function0);
    }
}
