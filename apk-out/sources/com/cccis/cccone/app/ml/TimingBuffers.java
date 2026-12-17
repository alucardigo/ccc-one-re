package com.cccis.cccone.app.ml;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TFLiteInterpreterFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/app/ml/TimingBuffers;", "", "inputs", "", "outputs", "", "", "<init>", "([Ljava/lang/Object;Ljava/util/Map;)V", "getInputs", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "getOutputs", "()Ljava/util/Map;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class TimingBuffers {
    private final Object[] inputs;
    private final Map<Integer, Object> outputs;

    public TimingBuffers(Object[] inputs, Map<Integer, ? extends Object> outputs) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        this.inputs = inputs;
        this.outputs = outputs;
    }

    public final Object[] getInputs() {
        return this.inputs;
    }

    public final Map<Integer, Object> getOutputs() {
        return this.outputs;
    }
}
