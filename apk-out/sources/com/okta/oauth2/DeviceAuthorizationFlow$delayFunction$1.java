package com.okta.oauth2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: DeviceAuthorizationFlow.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class DeviceAuthorizationFlow$delayFunction$1 extends FunctionReferenceImpl implements Function2<Long, Continuation<? super Unit>, Object>, SuspendFunction {
    public static final DeviceAuthorizationFlow$delayFunction$1 INSTANCE = new DeviceAuthorizationFlow$delayFunction$1();

    DeviceAuthorizationFlow$delayFunction$1() {
        super(2, DelayKt.class, "delay", "delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    public final Object invoke(long j, Continuation<? super Unit> continuation) {
        return DelayKt.delay(j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
        return invoke(l.longValue(), continuation);
    }
}
