package com.cccis.cccone.p002domainobjects.jumpstart;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: GraphicDataReference.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0004\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/GraphicDataReference;", "", "referenceId", "", "callouts", "", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getReferenceId", "()Ljava/lang/String;", "getCallouts", "()Ljava/util/List;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GraphicDataReference {
    private final List<Number> callouts;
    private final String referenceId;

    /* JADX WARN: Multi-variable type inference failed */
    public GraphicDataReference(String str, List<? extends Number> list) {
        this.referenceId = str;
        this.callouts = list;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final List<Number> getCallouts() {
        return this.callouts;
    }
}
