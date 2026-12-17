package com.cccis.framework.core.common.domainObjects;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StatesList.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/cccis/framework/core/common/domainObjects/StatesList;", "", "list", "", "Lcom/cccis/framework/core/common/domainObjects/USState;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StatesList {
    private final List<USState> list;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StatesList copy$default(StatesList statesList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = statesList.list;
        }
        return statesList.copy(list);
    }

    public final List<USState> component1() {
        return this.list;
    }

    public final StatesList copy(List<USState> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new StatesList(list);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StatesList) && Intrinsics.areEqual(this.list, ((StatesList) other).list);
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return "StatesList(list=" + this.list + ")";
    }

    public StatesList(List<USState> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
    }

    public final List<USState> getList() {
        return this.list;
    }
}
