package com.cccis.cccone.p002domainobjects.jumpstart;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisambiguationRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;", "", "operations", "", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyOperation;", "<init>", "(Ljava/util/List;)V", "getOperations", "()Ljava/util/List;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DisambiguationRequest {
    private final List<UniversalKeyOperation> operations;

    public DisambiguationRequest(List<UniversalKeyOperation> operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        this.operations = operations;
    }

    public final List<UniversalKeyOperation> getOperations() {
        return this.operations;
    }
}
