package com.cccis.cccone.app.ml;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TFLiteInterpreterFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class TFLiteInterpreterFactory$select$result$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    final /* synthetic */ long $startMs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TFLiteInterpreterFactory$select$result$1(long j) {
        super(0, Intrinsics.Kotlin.class, "overBudget", "select$overBudget(J)Z", 0);
        this.$startMs = j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(TFLiteInterpreterFactory.select$overBudget(this.$startMs));
    }
}
