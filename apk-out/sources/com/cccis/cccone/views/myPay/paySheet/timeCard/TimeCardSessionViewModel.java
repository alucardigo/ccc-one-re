package com.cccis.cccone.views.myPay.paySheet.timeCard;

import android.icu.text.SimpleDateFormat;
import com.cccis.cccone.p002domainobjects.payroll.LaborAccount;
import com.cccis.cccone.p002domainobjects.payroll.timecard.TimecardSessionLine;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.paysheet.PaysheetPunchItem;
import java.text.NumberFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetTimeCardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\n\u0010\u0010B\u0019\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\n\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/timeCard/TimeCardSessionViewModel;", "", "id", "", "laborType", "", "allocatedTo", "totalHours", "clockInDateTimeString", "clockOutDateTimeString", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "sessionLine", "Lcom/cccis/cccone/domainobjects/payroll/timecard/TimecardSessionLine;", "numberFormat", "Ljava/text/NumberFormat;", "(Lcom/cccis/cccone/domainobjects/payroll/timecard/TimecardSessionLine;Ljava/text/NumberFormat;)V", "punchItem", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetPunchItem;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetPunchItem;Ljava/text/NumberFormat;)V", "getId", "()I", "getLaborType", "()Ljava/lang/String;", "getAllocatedTo", "getTotalHours", "getClockInDateTimeString", "getClockOutDateTimeString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeCardSessionViewModel {
    public static final int $stable = 0;
    private final String allocatedTo;
    private final String clockInDateTimeString;
    private final String clockOutDateTimeString;
    private final int id;
    private final String laborType;
    private final String totalHours;

    public TimeCardSessionViewModel(int i, String laborType, String allocatedTo, String totalHours, String clockInDateTimeString, String clockOutDateTimeString) {
        Intrinsics.checkNotNullParameter(laborType, "laborType");
        Intrinsics.checkNotNullParameter(allocatedTo, "allocatedTo");
        Intrinsics.checkNotNullParameter(totalHours, "totalHours");
        Intrinsics.checkNotNullParameter(clockInDateTimeString, "clockInDateTimeString");
        Intrinsics.checkNotNullParameter(clockOutDateTimeString, "clockOutDateTimeString");
        this.id = i;
        this.laborType = laborType;
        this.allocatedTo = allocatedTo;
        this.totalHours = totalHours;
        this.clockInDateTimeString = clockInDateTimeString;
        this.clockOutDateTimeString = clockOutDateTimeString;
    }

    public final int getId() {
        return this.id;
    }

    public final String getLaborType() {
        return this.laborType;
    }

    public final String getAllocatedTo() {
        return this.allocatedTo;
    }

    public final String getTotalHours() {
        return this.totalHours;
    }

    public final String getClockInDateTimeString() {
        return this.clockInDateTimeString;
    }

    public final String getClockOutDateTimeString() {
        return this.clockOutDateTimeString;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TimeCardSessionViewModel(TimecardSessionLine sessionLine, NumberFormat numberFormat) {
        String allocatedTo;
        String str;
        String str2;
        String str3;
        String name;
        Intrinsics.checkNotNullParameter(sessionLine, "sessionLine");
        Intrinsics.checkNotNullParameter(numberFormat, "numberFormat");
        int id = sessionLine.getId();
        LaborAccount laborAccount = sessionLine.getLaborAccount();
        String str4 = (laborAccount == null || (name = laborAccount.getName()) == null) ? "--" : name;
        if (sessionLine.isShopTime()) {
            allocatedTo = "Shop";
        } else if (sessionLine.getTeamId() != null) {
            allocatedTo = "Team";
        } else {
            allocatedTo = sessionLine.getAllocatedTo();
            if (allocatedTo == null) {
                allocatedTo = "";
            }
        }
        String str5 = allocatedTo;
        if (sessionLine.getFinalHours() != null) {
            try {
                str = numberFormat.format(sessionLine.getFinalHours());
            } catch (IllegalArgumentException unused) {
                str = "0";
            }
            str2 = str;
        } else {
            str2 = "--";
        }
        Intrinsics.checkNotNull(str2);
        String str6 = new SimpleDateFormat("MM/dd/yy h:mm a", Locale.getDefault()).format(sessionLine.getStartDateTime());
        Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
        Date endDateTime = sessionLine.getEndDateTime();
        this(id, str4, str5, str2, str6, (endDateTime == null || (str3 = new SimpleDateFormat("MM/dd/yy h:mm a", Locale.getDefault()).format(endDateTime)) == null) ? "--" : str3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TimeCardSessionViewModel(PaysheetPunchItem punchItem, NumberFormat numberFormat) {
        String str;
        Intrinsics.checkNotNullParameter(punchItem, "punchItem");
        Intrinsics.checkNotNullParameter(numberFormat, "numberFormat");
        int punchId = (int) punchItem.getPunchId();
        String laborType = punchItem.getLaborType();
        String allocatedTo = punchItem.getAllocatedTo();
        if (punchItem.getTotalHours() != null) {
            try {
                str = numberFormat.format(punchItem.getTotalHours());
            } catch (IllegalArgumentException unused) {
                str = "0";
            }
        } else {
            str = "--";
        }
        String str2 = str;
        Intrinsics.checkNotNull(str2);
        this(punchId, laborType, allocatedTo, str2, punchItem.getClockInDateTime(), punchItem.getClockOutDateTime());
    }
}
