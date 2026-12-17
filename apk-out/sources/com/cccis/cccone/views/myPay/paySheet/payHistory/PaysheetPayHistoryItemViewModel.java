package com.cccis.cccone.views.myPay.paySheet.payHistory;

import com.cccis.cccone.p002domainobjects.payroll.PayHistoryByROResult;
import com.cccis.cccone.p002domainobjects.payroll.payChange.ReviewedLaborPayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.ReviewedOtherPayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.SubmittedLaborPayRequest;
import com.cccis.cccone.p002domainobjects.payroll.payChange.SubmittedOtherPayRequest;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PaychangeRequestType;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import io.ktor.sse.ServerSentEventKt;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetPayHistoryViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0006\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u000b¢\u0006\u0004\b\u0002\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\r¢\u0006\u0004\b\u0002\u0010\u000eJ\u0010\u00105\u001a\u00020\u00102\u0006\u0010\"\u001a\u000206H\u0002R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001a\u0010%\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018R\u001a\u0010(\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u001a\u0010+\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018R\"\u0010/\u001a\u0004\u0018\u00010\u00102\b\u0010.\u001a\u0004\u0018\u00010\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0016R\"\u00101\u001a\u0004\u0018\u00010\u00102\b\u0010.\u001a\u0004\u0018\u00010\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0016R\"\u00103\u001a\u0004\u0018\u00010\u00102\b\u0010.\u001a\u0004\u0018\u00010\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0016¨\u00067"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/payHistory/PaysheetPayHistoryItemViewModel;", "", "<init>", "()V", "model", "Lcom/cccis/cccone/domainobjects/payroll/PayHistoryByROResult;", "(Lcom/cccis/cccone/domainobjects/payroll/PayHistoryByROResult;)V", "Lcom/cccis/cccone/domainobjects/payroll/payChange/SubmittedLaborPayRequest;", "(Lcom/cccis/cccone/domainobjects/payroll/payChange/SubmittedLaborPayRequest;)V", "Lcom/cccis/cccone/domainobjects/payroll/payChange/ReviewedLaborPayRequest;", "(Lcom/cccis/cccone/domainobjects/payroll/payChange/ReviewedLaborPayRequest;)V", "Lcom/cccis/cccone/domainobjects/payroll/payChange/SubmittedOtherPayRequest;", "(Lcom/cccis/cccone/domainobjects/payroll/payChange/SubmittedOtherPayRequest;)V", "Lcom/cccis/cccone/domainobjects/payroll/payChange/ReviewedOtherPayRequest;", "(Lcom/cccis/cccone/domainobjects/payroll/payChange/ReviewedOtherPayRequest;)V", "dateFormat", "", "currencyFormat", "Ljava/text/DecimalFormat;", "hoursFormat", "payDateRange", "getPayDateRange", "()Ljava/lang/String;", "setPayDateRange", "(Ljava/lang/String;)V", "modifiedDateDisplay", "getModifiedDateDisplay", "setModifiedDateDisplay", "modifiedDate", "Ljava/util/Date;", "getModifiedDate", "()Ljava/util/Date;", "setModifiedDate", "(Ljava/util/Date;)V", "hours", "getHours", "setHours", "amount", "getAmount", "setAmount", "actionType", "getActionType", "setActionType", "line1", "getLine1", "setLine1", "value", "requestType", "getRequestType", "reviewerName", "getReviewerName", "comments", "getComments", "formatHours", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetPayHistoryItemViewModel {
    public static final int $stable = 8;
    public String actionType;
    public String amount;
    private String comments;
    private final DecimalFormat currencyFormat;
    private final String dateFormat;
    public String hours;
    private final DecimalFormat hoursFormat;
    public String line1;
    public Date modifiedDate;
    public String modifiedDateDisplay;
    public String payDateRange;
    private String requestType;
    private String reviewerName;

    public PaysheetPayHistoryItemViewModel() {
        this.dateFormat = "MM/dd";
        DecimalFormat decimalFormat = new DecimalFormat("$#,##0.00");
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        this.currencyFormat = decimalFormat;
        DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.00");
        decimalFormat2.setMaximumFractionDigits(2);
        decimalFormat2.setMinimumFractionDigits(2);
        decimalFormat2.setRoundingMode(RoundingMode.DOWN);
        this.hoursFormat = decimalFormat2;
    }

    public final String getPayDateRange() {
        String str = this.payDateRange;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payDateRange");
        return null;
    }

    public final void setPayDateRange(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payDateRange = str;
    }

    public final String getModifiedDateDisplay() {
        String str = this.modifiedDateDisplay;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("modifiedDateDisplay");
        return null;
    }

    public final void setModifiedDateDisplay(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modifiedDateDisplay = str;
    }

    public final Date getModifiedDate() {
        Date date = this.modifiedDate;
        if (date != null) {
            return date;
        }
        Intrinsics.throwUninitializedPropertyAccessException("modifiedDate");
        return null;
    }

    public final void setModifiedDate(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.modifiedDate = date;
    }

    public final String getHours() {
        String str = this.hours;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hours");
        return null;
    }

    public final void setHours(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hours = str;
    }

    public final String getAmount() {
        String str = this.amount;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("amount");
        return null;
    }

    public final void setAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final String getActionType() {
        String str = this.actionType;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("actionType");
        return null;
    }

    public final void setActionType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionType = str;
    }

    public final String getLine1() {
        String str = this.line1;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("line1");
        return null;
    }

    public final void setLine1(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.line1 = str;
    }

    public final String getRequestType() {
        return this.requestType;
    }

    public final String getReviewerName() {
        return this.reviewerName;
    }

    public final String getComments() {
        return this.comments;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaysheetPayHistoryItemViewModel(PayHistoryByROResult model) {
        String str;
        this();
        Intrinsics.checkNotNullParameter(model, "model");
        String strConvertToString = DateTimeUtil.convertToString(model.getPayPeriodStartDate(), this.dateFormat);
        Intrinsics.checkNotNull(strConvertToString);
        String strConvertToString2 = DateTimeUtil.convertToString(model.getPayPeriodEndDate(), this.dateFormat);
        Intrinsics.checkNotNull(strConvertToString2);
        setActionType("Pay Period");
        setPayDateRange(strConvertToString + " - " + strConvertToString2);
        setHours(formatHours(model.getPayHours()));
        try {
            str = this.currencyFormat.format(model.getPayAmount());
            Intrinsics.checkNotNull(str);
        } catch (ArithmeticException unused) {
            str = "";
        }
        setAmount(str);
        setModifiedDateDisplay(strConvertToString);
        setModifiedDate(model.getPayPeriodStartDate());
        setLine1(getPayDateRange());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaysheetPayHistoryItemViewModel(SubmittedLaborPayRequest model) {
        String str;
        String displayName;
        this();
        Intrinsics.checkNotNullParameter(model, "model");
        setActionType(PayRequestActionTypeKt.toPayRequestActionType(model.getRequestActionType()).getDisplayName());
        PaychangeRequestType paychangeRequestTypeCreate = PaychangeRequestType.INSTANCE.create(model.getPayRequestType());
        this.requestType = (paychangeRequestTypeCreate == null || (displayName = paychangeRequestTypeCreate.getDisplayName()) == null) ? "" : displayName;
        String strConvertToString = DateTimeUtil.convertToString(model.getModifiedDatetime(), this.dateFormat);
        Intrinsics.checkNotNull(strConvertToString);
        setModifiedDateDisplay(strConvertToString);
        setModifiedDate(model.getModifiedDatetime());
        if (model.getAmount() != null) {
            try {
                str = this.currencyFormat.format(model.getAmount());
                Intrinsics.checkNotNull(str);
            } catch (ArithmeticException unused) {
                str = "";
            }
        } else {
            str = "";
        }
        setAmount(str);
        setHours(formatHours(model.getHours()));
        String str2 = this.requestType;
        Intrinsics.checkNotNull(str2);
        setLine1(str2);
        setPayDateRange("");
        this.reviewerName = null;
        this.comments = model.getComment();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaysheetPayHistoryItemViewModel(ReviewedLaborPayRequest model) {
        String displayName;
        this();
        Intrinsics.checkNotNullParameter(model, "model");
        setActionType(PayRequestActionTypeKt.toPayRequestActionType(model.getRequestActionType()).getDisplayName());
        PaychangeRequestType paychangeRequestTypeCreate = PaychangeRequestType.INSTANCE.create(model.getPayRequestType());
        this.requestType = (paychangeRequestTypeCreate == null || (displayName = paychangeRequestTypeCreate.getDisplayName()) == null) ? "" : displayName;
        this.reviewerName = model.getReviewerFirstName() + ServerSentEventKt.SPACE + model.getReviewerLastName();
        this.comments = model.getReviewComment();
        String strConvertToString = DateTimeUtil.convertToString(model.getModifiedDatetime(), this.dateFormat);
        Intrinsics.checkNotNull(strConvertToString);
        setModifiedDateDisplay(strConvertToString);
        setModifiedDate(model.getModifiedDatetime());
        String str = this.reviewerName;
        setLine1(str == null ? "" : str);
        setPayDateRange("");
        setAmount("");
        setHours("");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaysheetPayHistoryItemViewModel(SubmittedOtherPayRequest model) {
        String str;
        String hours;
        String displayName;
        this();
        Intrinsics.checkNotNullParameter(model, "model");
        setActionType(PayRequestActionTypeKt.toPayRequestActionType(model.getRequestActionType()).getDisplayName());
        PaychangeRequestType paychangeRequestTypeCreate = PaychangeRequestType.INSTANCE.create(model.getPayRequestType());
        this.requestType = (paychangeRequestTypeCreate == null || (displayName = paychangeRequestTypeCreate.getDisplayName()) == null) ? "" : displayName;
        String strConvertToString = DateTimeUtil.convertToString(model.getModifiedDateTime(), this.dateFormat);
        Intrinsics.checkNotNull(strConvertToString);
        setModifiedDateDisplay(strConvertToString);
        setModifiedDate(model.getModifiedDateTime());
        if (model.getAmount() != null) {
            try {
                str = this.currencyFormat.format(model.getAmount());
                Intrinsics.checkNotNull(str);
            } catch (ArithmeticException unused) {
                str = "";
            }
        } else {
            str = "";
        }
        setAmount(str);
        Double hours2 = model.getHours();
        setHours((hours2 == null || (hours = formatHours(hours2.doubleValue())) == null) ? "" : hours);
        String str2 = this.requestType;
        Intrinsics.checkNotNull(str2);
        setLine1(str2);
        this.comments = model.getComment();
        setPayDateRange("");
        this.reviewerName = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaysheetPayHistoryItemViewModel(ReviewedOtherPayRequest model) {
        String displayName;
        this();
        Intrinsics.checkNotNullParameter(model, "model");
        setActionType(PayRequestActionTypeKt.toPayRequestActionType(model.getRequestActionType()).getDisplayName());
        PaychangeRequestType paychangeRequestTypeCreate = PaychangeRequestType.INSTANCE.create(model.getPayRequestType());
        this.requestType = (paychangeRequestTypeCreate == null || (displayName = paychangeRequestTypeCreate.getDisplayName()) == null) ? "" : displayName;
        this.reviewerName = model.getReviewerFirstName() + ServerSentEventKt.SPACE + model.getReviewerLastName();
        this.comments = model.getReviewComment();
        String strConvertToString = DateTimeUtil.convertToString(model.getModifiedDateTime(), this.dateFormat);
        Intrinsics.checkNotNull(strConvertToString);
        setModifiedDateDisplay(strConvertToString);
        setModifiedDate(model.getModifiedDateTime());
        String str = this.reviewerName;
        setLine1(str == null ? "" : str);
        setPayDateRange("");
        setAmount("");
        setHours("");
    }

    private final String formatHours(double hours) {
        return this.hoursFormat.format(hours) + " hours";
    }
}
