package com.cccis.cccone.app.ml;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TFLiteInterpreterFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/app/ml/ParityContext;", "", "probes", "Lcom/cccis/cccone/app/ml/TFLiteParity$Probes;", TypedValues.Custom.S_REFERENCE, "Lcom/cccis/cccone/app/ml/TFLiteParity$Fingerprint;", "<init>", "(Lcom/cccis/cccone/app/ml/TFLiteParity$Probes;Lcom/cccis/cccone/app/ml/TFLiteParity$Fingerprint;)V", "getProbes", "()Lcom/cccis/cccone/app/ml/TFLiteParity$Probes;", "getReference", "()Lcom/cccis/cccone/app/ml/TFLiteParity$Fingerprint;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class ParityContext {
    private final TFLiteParity.Probes probes;
    private final TFLiteParity.Fingerprint reference;

    public ParityContext(TFLiteParity.Probes probes, TFLiteParity.Fingerprint reference) {
        Intrinsics.checkNotNullParameter(probes, "probes");
        Intrinsics.checkNotNullParameter(reference, "reference");
        this.probes = probes;
        this.reference = reference;
    }

    public final TFLiteParity.Probes getProbes() {
        return this.probes;
    }

    public final TFLiteParity.Fingerprint getReference() {
        return this.reference;
    }
}
