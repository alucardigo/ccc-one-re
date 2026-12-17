package com.cccis.cccone.p002domainobjects.payroll;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayStatementsResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/PayStatementsResponse;", "Ljava/io/Serializable;", "nextPage", "", "previousPage", "payStatements", "", "Lcom/cccis/cccone/domainobjects/payroll/PayStatement;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getNextPage", "()Ljava/lang/String;", "getPreviousPage", "getPayStatements", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayStatementsResponse implements Serializable {
    private final String nextPage;
    private final List<PayStatement> payStatements;
    private final String previousPage;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayStatementsResponse copy$default(PayStatementsResponse payStatementsResponse, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payStatementsResponse.nextPage;
        }
        if ((i & 2) != 0) {
            str2 = payStatementsResponse.previousPage;
        }
        if ((i & 4) != 0) {
            list = payStatementsResponse.payStatements;
        }
        return payStatementsResponse.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNextPage() {
        return this.nextPage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final List<PayStatement> component3() {
        return this.payStatements;
    }

    public final PayStatementsResponse copy(String nextPage, String previousPage, List<PayStatement> payStatements) {
        return new PayStatementsResponse(nextPage, previousPage, payStatements);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayStatementsResponse)) {
            return false;
        }
        PayStatementsResponse payStatementsResponse = (PayStatementsResponse) other;
        return Intrinsics.areEqual(this.nextPage, payStatementsResponse.nextPage) && Intrinsics.areEqual(this.previousPage, payStatementsResponse.previousPage) && Intrinsics.areEqual(this.payStatements, payStatementsResponse.payStatements);
    }

    public int hashCode() {
        String str = this.nextPage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.previousPage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PayStatement> list = this.payStatements;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "PayStatementsResponse(nextPage=" + this.nextPage + ", previousPage=" + this.previousPage + ", payStatements=" + this.payStatements + ")";
    }

    public PayStatementsResponse(String str, String str2, List<PayStatement> list) {
        this.nextPage = str;
        this.previousPage = str2;
        this.payStatements = list;
    }

    public final String getNextPage() {
        return this.nextPage;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final List<PayStatement> getPayStatements() {
        return this.payStatements;
    }
}
