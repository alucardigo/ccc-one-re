package com.cccis.cccone.p002domainobjects.payroll.payChange;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewedLaborPayRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J`\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010&J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013¨\u0006,"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/payChange/ReviewedLaborPayRequest;", "", "laborPayRequestId", "", "payRequestType", "", "requestActionType", "modifiedDatetime", "Ljava/util/Date;", "reviewComment", "modifiedByUserId", "", "reviewerFirstName", "reviewerLastName", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getLaborPayRequestId", "()J", "getPayRequestType", "()Ljava/lang/String;", "getRequestActionType", "getModifiedDatetime", "()Ljava/util/Date;", "getReviewComment", "getModifiedByUserId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReviewerFirstName", "getReviewerLastName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/cccis/cccone/domainobjects/payroll/payChange/ReviewedLaborPayRequest;", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReviewedLaborPayRequest {
    private final long laborPayRequestId;
    private final Integer modifiedByUserId;
    private final Date modifiedDatetime;
    private final String payRequestType;
    private final String requestActionType;
    private final String reviewComment;
    private final String reviewerFirstName;
    private final String reviewerLastName;

    public static /* synthetic */ ReviewedLaborPayRequest copy$default(ReviewedLaborPayRequest reviewedLaborPayRequest, long j, String str, String str2, Date date, String str3, Integer num, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            j = reviewedLaborPayRequest.laborPayRequestId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = reviewedLaborPayRequest.payRequestType;
        }
        String str6 = str;
        if ((i & 4) != 0) {
            str2 = reviewedLaborPayRequest.requestActionType;
        }
        String str7 = str2;
        if ((i & 8) != 0) {
            date = reviewedLaborPayRequest.modifiedDatetime;
        }
        return reviewedLaborPayRequest.copy(j2, str6, str7, date, (i & 16) != 0 ? reviewedLaborPayRequest.reviewComment : str3, (i & 32) != 0 ? reviewedLaborPayRequest.modifiedByUserId : num, (i & 64) != 0 ? reviewedLaborPayRequest.reviewerFirstName : str4, (i & 128) != 0 ? reviewedLaborPayRequest.reviewerLastName : str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getLaborPayRequestId() {
        return this.laborPayRequestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayRequestType() {
        return this.payRequestType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRequestActionType() {
        return this.requestActionType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getModifiedDatetime() {
        return this.modifiedDatetime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReviewComment() {
        return this.reviewComment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getModifiedByUserId() {
        return this.modifiedByUserId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReviewerFirstName() {
        return this.reviewerFirstName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReviewerLastName() {
        return this.reviewerLastName;
    }

    public final ReviewedLaborPayRequest copy(long laborPayRequestId, String payRequestType, String requestActionType, Date modifiedDatetime, String reviewComment, Integer modifiedByUserId, String reviewerFirstName, String reviewerLastName) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        Intrinsics.checkNotNullParameter(requestActionType, "requestActionType");
        Intrinsics.checkNotNullParameter(modifiedDatetime, "modifiedDatetime");
        Intrinsics.checkNotNullParameter(reviewComment, "reviewComment");
        Intrinsics.checkNotNullParameter(reviewerFirstName, "reviewerFirstName");
        Intrinsics.checkNotNullParameter(reviewerLastName, "reviewerLastName");
        return new ReviewedLaborPayRequest(laborPayRequestId, payRequestType, requestActionType, modifiedDatetime, reviewComment, modifiedByUserId, reviewerFirstName, reviewerLastName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewedLaborPayRequest)) {
            return false;
        }
        ReviewedLaborPayRequest reviewedLaborPayRequest = (ReviewedLaborPayRequest) other;
        return this.laborPayRequestId == reviewedLaborPayRequest.laborPayRequestId && Intrinsics.areEqual(this.payRequestType, reviewedLaborPayRequest.payRequestType) && Intrinsics.areEqual(this.requestActionType, reviewedLaborPayRequest.requestActionType) && Intrinsics.areEqual(this.modifiedDatetime, reviewedLaborPayRequest.modifiedDatetime) && Intrinsics.areEqual(this.reviewComment, reviewedLaborPayRequest.reviewComment) && Intrinsics.areEqual(this.modifiedByUserId, reviewedLaborPayRequest.modifiedByUserId) && Intrinsics.areEqual(this.reviewerFirstName, reviewedLaborPayRequest.reviewerFirstName) && Intrinsics.areEqual(this.reviewerLastName, reviewedLaborPayRequest.reviewerLastName);
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.laborPayRequestId) * 31) + this.payRequestType.hashCode()) * 31) + this.requestActionType.hashCode()) * 31) + this.modifiedDatetime.hashCode()) * 31) + this.reviewComment.hashCode()) * 31;
        Integer num = this.modifiedByUserId;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.reviewerFirstName.hashCode()) * 31) + this.reviewerLastName.hashCode();
    }

    public String toString() {
        return "ReviewedLaborPayRequest(laborPayRequestId=" + this.laborPayRequestId + ", payRequestType=" + this.payRequestType + ", requestActionType=" + this.requestActionType + ", modifiedDatetime=" + this.modifiedDatetime + ", reviewComment=" + this.reviewComment + ", modifiedByUserId=" + this.modifiedByUserId + ", reviewerFirstName=" + this.reviewerFirstName + ", reviewerLastName=" + this.reviewerLastName + ")";
    }

    public ReviewedLaborPayRequest(long j, String payRequestType, String requestActionType, Date modifiedDatetime, String reviewComment, Integer num, String reviewerFirstName, String reviewerLastName) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        Intrinsics.checkNotNullParameter(requestActionType, "requestActionType");
        Intrinsics.checkNotNullParameter(modifiedDatetime, "modifiedDatetime");
        Intrinsics.checkNotNullParameter(reviewComment, "reviewComment");
        Intrinsics.checkNotNullParameter(reviewerFirstName, "reviewerFirstName");
        Intrinsics.checkNotNullParameter(reviewerLastName, "reviewerLastName");
        this.laborPayRequestId = j;
        this.payRequestType = payRequestType;
        this.requestActionType = requestActionType;
        this.modifiedDatetime = modifiedDatetime;
        this.reviewComment = reviewComment;
        this.modifiedByUserId = num;
        this.reviewerFirstName = reviewerFirstName;
        this.reviewerLastName = reviewerLastName;
    }

    public final long getLaborPayRequestId() {
        return this.laborPayRequestId;
    }

    public final String getPayRequestType() {
        return this.payRequestType;
    }

    public final String getRequestActionType() {
        return this.requestActionType;
    }

    public final Date getModifiedDatetime() {
        return this.modifiedDatetime;
    }

    public final String getReviewComment() {
        return this.reviewComment;
    }

    public final Integer getModifiedByUserId() {
        return this.modifiedByUserId;
    }

    public final String getReviewerFirstName() {
        return this.reviewerFirstName;
    }

    public final String getReviewerLastName() {
        return this.reviewerLastName;
    }
}
