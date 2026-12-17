package com.cccis.cccone.views.myPay.paySheet.paysheetView.hourly;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.date.Date_ExtKt;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetItemBase;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetModernTimecardItem;
import com.cccis.cccone.p002domainobjects.payroll.PaysheetTimeCardItem;
import com.cccis.cccone.services.payroll.ICorePayrollManagementService;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetPayableRowViewModel;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.ZoneId;

/* JADX INFO: compiled from: PaysheetHourlyRowViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0089\u0001\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fBI\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020 \u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010!BI\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\"\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010#J\u000e\u00109\u001a\u00020:H\u0086@¢\u0006\u0002\u0010;R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010$R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010-\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u0011\u0010/\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u00102\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0019\u00104\u001a\n 5*\u0004\u0018\u00010(0(¢\u0006\b\n\u0000\u001a\u0004\b6\u0010*R\u0019\u00107\u001a\n 5*\u0004\u0018\u00010(0(¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*¨\u0006<"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/hourly/PaysheetHourlyRowViewModel;", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/paysheetRowBase/PaysheetPayableRowViewModel;", "isPayRequestEnabled", "", "paysheetItem", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetItemBase;", "clockInDateTime", "Ljava/util/Date;", "clockOutDateTime", "hours", "", "overtime1Hours", "overtime2Hours", "isLegacyTimeCard", "timecardId", "", "sourceZoneId", "Lorg/threeten/bp/ZoneId;", "numberFormat", "Ljava/text/NumberFormat;", "currencyFormat", "Ljava/text/DecimalFormat;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "payrollService", "Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(ZLcom/cccis/cccone/domainobjects/payroll/PaysheetItemBase;Ljava/util/Date;Ljava/util/Date;DDDZJLorg/threeten/bp/ZoneId;Ljava/text/NumberFormat;Ljava/text/DecimalFormat;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;Lcom/cccis/cccone/app/AppViewModel;)V", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetTimeCardItem;", "(ZLcom/cccis/cccone/domainobjects/payroll/PaysheetTimeCardItem;Ljava/text/NumberFormat;Ljava/text/DecimalFormat;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;Lcom/cccis/cccone/app/AppViewModel;)V", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetModernTimecardItem;", "(ZLcom/cccis/cccone/domainobjects/payroll/PaysheetModernTimecardItem;Ljava/text/NumberFormat;Ljava/text/DecimalFormat;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/payroll/ICorePayrollManagementService;Lcom/cccis/cccone/app/AppViewModel;)V", "()Z", "timeFormat", "Ljava/text/SimpleDateFormat;", "regularHours", "", "getRegularHours", "()Ljava/lang/String;", "ot1Hours", "getOt1Hours", "ot2Hours", "getOt2Hours", "startDateTime", "getStartDateTime", "()Ljava/util/Date;", "endDateTime", "getEndDateTime", "startTimeString", "kotlin.jvm.PlatformType", "getStartTimeString", "endTimeString", "getEndTimeString", "onViewTimeCard", "Lcom/cccis/cccone/views/myPay/paySheet/timeCard/PaysheetTimeCardViewModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetHourlyRowViewModel extends PaysheetPayableRowViewModel {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final Date endDateTime;
    private final String endTimeString;
    private final boolean isLegacyTimeCard;
    private final String ot1Hours;
    private final String ot2Hours;
    private final ICorePayrollManagementService payrollService;
    private final String regularHours;
    private final Date startDateTime;
    private final String startTimeString;
    private final SimpleDateFormat timeFormat;
    private final long timecardId;

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.paysheetView.hourly.PaysheetHourlyRowViewModel$onViewTimeCard$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaysheetHourlyRowViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.paysheetView.hourly.PaysheetHourlyRowViewModel", f = "PaysheetHourlyRowViewModel.kt", i = {}, l = {135, 142}, m = "onViewTimeCard", n = {}, nl = {140, 143}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaysheetHourlyRowViewModel.this.onViewTimeCard(this);
        }
    }

    private PaysheetHourlyRowViewModel(boolean z, PaysheetItemBase paysheetItemBase, Date date, Date date2, double d, double d2, double d3, boolean z2, long j, ZoneId zoneId, NumberFormat numberFormat, DecimalFormat decimalFormat, ApplicationDialog applicationDialog, IAnalyticsService iAnalyticsService, ICorePayrollManagementService iCorePayrollManagementService, AppViewModel appViewModel) {
        String str;
        String str2;
        super(z, paysheetItemBase, decimalFormat, applicationDialog, iAnalyticsService);
        this.isLegacyTimeCard = z2;
        this.timecardId = j;
        this.payrollService = iCorePayrollManagementService;
        this.appViewModel = appViewModel;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("h:mm a", Locale.getDefault());
        this.timeFormat = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str3 = "--";
        if (d == 0.0d) {
            str = "--";
        } else {
            try {
                str = numberFormat.format(d);
                Intrinsics.checkNotNull(str);
            } catch (ArithmeticException unused) {
                str = "--";
            }
        }
        this.regularHours = str;
        if (d2 == 0.0d) {
            str2 = "--";
        } else {
            try {
                str2 = numberFormat.format(d2);
                Intrinsics.checkNotNull(str2);
            } catch (ArithmeticException unused2) {
                str2 = "--";
            }
        }
        this.ot1Hours = str2;
        if (d3 != 0.0d) {
            try {
                String str4 = numberFormat.format(d3);
                Intrinsics.checkNotNull(str4);
                str3 = str4;
            } catch (ArithmeticException unused3) {
            }
        }
        this.ot2Hours = str3;
        Date dateConvertFromTimeZone = Date_ExtKt.convertFromTimeZone(date, zoneId);
        this.startDateTime = dateConvertFromTimeZone;
        Date dateConvertFromTimeZone2 = Date_ExtKt.convertFromTimeZone(date2, zoneId);
        this.endDateTime = dateConvertFromTimeZone2;
        String str5 = this.timeFormat.format(dateConvertFromTimeZone);
        this.startTimeString = str5;
        String str6 = this.timeFormat.format(dateConvertFromTimeZone2);
        this.endTimeString = str6;
        setTitle(str5 + " - " + str6);
    }

    /* JADX INFO: renamed from: isLegacyTimeCard, reason: from getter */
    public final boolean getIsLegacyTimeCard() {
        return this.isLegacyTimeCard;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PaysheetHourlyRowViewModel(boolean z, PaysheetTimeCardItem paysheetItem, NumberFormat numberFormat, DecimalFormat currencyFormat, ApplicationDialog appDialog, IAnalyticsService analyticsService, ICorePayrollManagementService payrollService, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(paysheetItem, "paysheetItem");
        Intrinsics.checkNotNullParameter(numberFormat, "numberFormat");
        Intrinsics.checkNotNullParameter(currencyFormat, "currencyFormat");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Date clockInDateTime = paysheetItem.getClockInDateTime();
        Date clockOutDateTime = paysheetItem.getClockOutDateTime();
        double hours = paysheetItem.getHours();
        double overtime1Hours = paysheetItem.getOvertime1Hours();
        double overtime2Hours = paysheetItem.getOvertime2Hours();
        long timecardSessionId = paysheetItem.getTimecardSessionId();
        ZoneId zoneIdOf = ZoneId.of("America/Chicago");
        Intrinsics.checkNotNullExpressionValue(zoneIdOf, "of(...)");
        this(z, paysheetItem, clockInDateTime, clockOutDateTime, hours, overtime1Hours, overtime2Hours, true, timecardSessionId, zoneIdOf, numberFormat, currencyFormat, appDialog, analyticsService, payrollService, appViewModel);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PaysheetHourlyRowViewModel(boolean z, PaysheetModernTimecardItem paysheetItem, NumberFormat numberFormat, DecimalFormat currencyFormat, ApplicationDialog appDialog, IAnalyticsService analyticsService, ICorePayrollManagementService payrollService, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(paysheetItem, "paysheetItem");
        Intrinsics.checkNotNullParameter(numberFormat, "numberFormat");
        Intrinsics.checkNotNullParameter(currencyFormat, "currencyFormat");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Date clockInDateTime = paysheetItem.getClockInDateTime();
        Date clockOutDateTime = paysheetItem.getClockOutDateTime();
        double hours = paysheetItem.getHours();
        double overtime1Hours = paysheetItem.getOvertime1Hours();
        double overtime2Hours = paysheetItem.getOvertime2Hours();
        long timecardId = paysheetItem.getTimecardId();
        ZoneId zoneIdOf = ZoneId.of("UTC");
        Intrinsics.checkNotNullExpressionValue(zoneIdOf, "of(...)");
        this(z, paysheetItem, clockInDateTime, clockOutDateTime, hours, overtime1Hours, overtime2Hours, false, timecardId, zoneIdOf, numberFormat, currencyFormat, appDialog, analyticsService, payrollService, appViewModel);
    }

    public final String getRegularHours() {
        return this.regularHours;
    }

    public final String getOt1Hours() {
        return this.ot1Hours;
    }

    public final String getOt2Hours() {
        return this.ot2Hours;
    }

    public final Date getStartDateTime() {
        return this.startDateTime;
    }

    public final Date getEndDateTime() {
        return this.endDateTime;
    }

    public final String getStartTimeString() {
        return this.startTimeString;
    }

    public final String getEndTimeString() {
        return this.endTimeString;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r10 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r10 == r0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onViewTimeCard(kotlin.coroutines.Continuation<? super com.cccis.cccone.views.myPay.paySheet.timeCard.PaysheetTimeCardViewModel> r10) throws java.lang.Exception {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.cccis.cccone.views.myPay.paySheet.paysheetView.hourly.PaysheetHourlyRowViewModel.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r10
            com.cccis.cccone.views.myPay.paySheet.paysheetView.hourly.PaysheetHourlyRowViewModel$onViewTimeCard$1 r0 = (com.cccis.cccone.views.myPay.paySheet.paysheetView.hourly.PaysheetHourlyRowViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            com.cccis.cccone.views.myPay.paySheet.paysheetView.hourly.PaysheetHourlyRowViewModel$onViewTimeCard$1 r0 = new com.cccis.cccone.views.myPay.paySheet.paysheetView.hourly.PaysheetHourlyRowViewModel$onViewTimeCard$1
            r0.<init>(r10)
        L19:
            r6 = r0
            java.lang.Object r10 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6f
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L56
        L3a:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = r9.isLegacyTimeCard
            if (r10 == 0) goto L62
            com.cccis.cccone.services.payroll.ICorePayrollManagementService r1 = r9.payrollService
            com.cccis.cccone.app.AppViewModel r10 = r9.appViewModel
            long r4 = r10.getUserId()
            r10 = r3
            r2 = r4
            long r4 = r9.timecardId
            r6.label = r10
            java.lang.Object r10 = r1.getTimecard(r2, r4, r6)
            if (r10 != r0) goto L56
            goto L6e
        L56:
            com.cccis.cccone.domainobjects.payroll.timecard.GetTimecardSessionByIdResponse r10 = (com.cccis.cccone.p002domainobjects.payroll.timecard.GetTimecardSessionByIdResponse) r10
            com.cccis.cccone.views.myPay.paySheet.timeCard.PaysheetTimeCardViewModel r0 = new com.cccis.cccone.views.myPay.paySheet.timeCard.PaysheetTimeCardViewModel
            com.cccis.cccone.domainobjects.payroll.timecard.TimeCardSession r10 = r10.getTimecardSession()
            r0.<init>(r10)
            goto L78
        L62:
            com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.paysheet.PaysheetTimecardModel$Companion r10 = com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.paysheet.PaysheetTimecardModel.INSTANCE
            long r3 = r9.timecardId
            r6.label = r2
            java.lang.Object r10 = r10.getModel(r3, r6)
            if (r10 != r0) goto L6f
        L6e:
            return r0
        L6f:
            com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.paysheet.PaysheetTimecardModel r10 = (com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.paysheet.PaysheetTimecardModel) r10
            if (r10 == 0) goto L85
            com.cccis.cccone.views.myPay.paySheet.timeCard.PaysheetTimeCardViewModel r0 = new com.cccis.cccone.views.myPay.paySheet.timeCard.PaysheetTimeCardViewModel
            r0.<init>(r10)
        L78:
            com.cccis.framework.core.common.analytics.IAnalyticsService r9 = r9.getAnalyticsService()
            java.lang.String r10 = "mp_ps_timecard"
            r1 = 0
            java.lang.String r2 = "Pay"
            r9.mo11317trackEvent(r2, r10, r1)
            return r0
        L85:
            com.cccis.framework.core.common.exceptions.CCCBusinessLogicException r3 = new com.cccis.framework.core.common.exceptions.CCCBusinessLogicException
            r7 = 6
            r8 = 0
            java.lang.String r4 = "Paysheet: Failed to get timecard"
            r5 = 0
            r6 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.myPay.paySheet.paysheetView.hourly.PaysheetHourlyRowViewModel.onViewTimeCard(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
