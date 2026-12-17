package com.cccis.cccone.p002domainobjects.workfile.assignmentFeature;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssignmentFeature.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0004HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/domainobjects/workfile/assignmentFeature/AssignmentFeature;", "", "enabledModels", "", "", "<init>", "(Ljava/util/List;)V", "getEnabledModels", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AssignmentFeature {
    private final List<String> enabledModels;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AssignmentFeature copy$default(AssignmentFeature assignmentFeature, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = assignmentFeature.enabledModels;
        }
        return assignmentFeature.copy(list);
    }

    public final List<String> component1() {
        return this.enabledModels;
    }

    public final AssignmentFeature copy(List<String> enabledModels) {
        return new AssignmentFeature(enabledModels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AssignmentFeature) && Intrinsics.areEqual(this.enabledModels, ((AssignmentFeature) other).enabledModels);
    }

    public int hashCode() {
        List<String> list = this.enabledModels;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "AssignmentFeature(enabledModels=" + this.enabledModels + ")";
    }

    public AssignmentFeature(List<String> list) {
        this.enabledModels = list;
    }

    public final List<String> getEnabledModels() {
        return this.enabledModels;
    }
}
