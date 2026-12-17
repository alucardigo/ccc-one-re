package com.cccis.cccone.p002domainobjects.payroll.payChange;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetLaborPayRequestHistoryResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/payChange/GetLaborPayRequestHistoryResponse;", "", "submittedRequests", "", "Lcom/cccis/cccone/domainobjects/payroll/payChange/SubmittedLaborPayRequest;", "reviewedRequests", "Lcom/cccis/cccone/domainobjects/payroll/payChange/ReviewedLaborPayRequest;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getSubmittedRequests", "()Ljava/util/List;", "getReviewedRequests", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetLaborPayRequestHistoryResponse {
    private final List<ReviewedLaborPayRequest> reviewedRequests;
    private final List<SubmittedLaborPayRequest> submittedRequests;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetLaborPayRequestHistoryResponse copy$default(GetLaborPayRequestHistoryResponse getLaborPayRequestHistoryResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = getLaborPayRequestHistoryResponse.submittedRequests;
        }
        if ((i & 2) != 0) {
            list2 = getLaborPayRequestHistoryResponse.reviewedRequests;
        }
        return getLaborPayRequestHistoryResponse.copy(list, list2);
    }

    public final List<SubmittedLaborPayRequest> component1() {
        return this.submittedRequests;
    }

    public final List<ReviewedLaborPayRequest> component2() {
        return this.reviewedRequests;
    }

    public final GetLaborPayRequestHistoryResponse copy(List<SubmittedLaborPayRequest> submittedRequests, List<ReviewedLaborPayRequest> reviewedRequests) {
        Intrinsics.checkNotNullParameter(submittedRequests, "submittedRequests");
        Intrinsics.checkNotNullParameter(reviewedRequests, "reviewedRequests");
        return new GetLaborPayRequestHistoryResponse(submittedRequests, reviewedRequests);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetLaborPayRequestHistoryResponse)) {
            return false;
        }
        GetLaborPayRequestHistoryResponse getLaborPayRequestHistoryResponse = (GetLaborPayRequestHistoryResponse) other;
        return Intrinsics.areEqual(this.submittedRequests, getLaborPayRequestHistoryResponse.submittedRequests) && Intrinsics.areEqual(this.reviewedRequests, getLaborPayRequestHistoryResponse.reviewedRequests);
    }

    public int hashCode() {
        return (this.submittedRequests.hashCode() * 31) + this.reviewedRequests.hashCode();
    }

    public String toString() {
        return "GetLaborPayRequestHistoryResponse(submittedRequests=" + this.submittedRequests + ", reviewedRequests=" + this.reviewedRequests + ")";
    }

    public GetLaborPayRequestHistoryResponse(List<SubmittedLaborPayRequest> submittedRequests, List<ReviewedLaborPayRequest> reviewedRequests) {
        Intrinsics.checkNotNullParameter(submittedRequests, "submittedRequests");
        Intrinsics.checkNotNullParameter(reviewedRequests, "reviewedRequests");
        this.submittedRequests = submittedRequests;
        this.reviewedRequests = reviewedRequests;
    }

    public final List<SubmittedLaborPayRequest> getSubmittedRequests() {
        return this.submittedRequests;
    }

    public final List<ReviewedLaborPayRequest> getReviewedRequests() {
        return this.reviewedRequests;
    }
}
