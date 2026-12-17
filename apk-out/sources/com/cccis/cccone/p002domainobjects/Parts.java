package com.cccis.cccone.p002domainobjects;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Parts.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/domainobjects/Parts;", "", "<init>", "()V", "parts", "", "Lcom/cccis/cccone/domainobjects/PartLineItem;", "getParts", "()Ljava/util/List;", "setParts", "(Ljava/util/List;)V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Parts {
    private List<PartLineItem> parts;

    public final List<PartLineItem> getParts() {
        return this.parts;
    }

    public final void setParts(List<PartLineItem> list) {
        this.parts = list;
    }
}
