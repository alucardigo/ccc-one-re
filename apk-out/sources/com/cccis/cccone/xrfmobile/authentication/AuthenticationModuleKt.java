package com.cccis.cccone.xrfmobile.authentication;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.module.Module;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: compiled from: AuthenticationModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"authenticationModule", "Lorg/koin/core/module/Module;", "getAuthenticationModule", "()Lorg/koin/core/module/Module;", "authentication"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AuthenticationModuleKt {
    private static final Module authenticationModule = ModuleDSLKt.module$default(false, new Function1() { // from class: com.cccis.cccone.xrfmobile.authentication.AuthenticationModuleKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AuthenticationModuleKt.authenticationModule$lambda$0((Module) obj);
        }
    }, 1, null);

    public static final Module getAuthenticationModule() {
        return authenticationModule;
    }

    static final Unit authenticationModule$lambda$0(Module module) {
        Intrinsics.checkNotNullParameter(module, "$this$module");
        return Unit.INSTANCE;
    }
}
