package com.cccis.cccone.views.myPay.paySheet.timeCard;

import android.icu.text.SimpleDateFormat;
import com.cccis.cccone.p002domainobjects.payroll.timecard.TimeCardSession;
import com.cccis.cccone.p002domainobjects.payroll.timecard.TimecardSessionLine;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.paysheet.PaysheetPunchItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.paysheet.PaysheetTimecardModel;
import io.ktor.http.LinkHeader;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetTimeCardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB?\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\f\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/timeCard/PaysheetTimeCardViewModel;", "", "id", "", LinkHeader.Parameters.Title, "", "displayDate", "totalHours", "hoursRange", "timeCardSessions", "", "Lcom/cccis/cccone/views/myPay/paySheet/timeCard/TimeCardSessionViewModel;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "timeCardSession", "Lcom/cccis/cccone/domainobjects/payroll/timecard/TimeCardSession;", "(Lcom/cccis/cccone/domainobjects/payroll/timecard/TimeCardSession;)V", "timecard", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetTimecardModel;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetTimecardModel;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getDisplayDate", "getTotalHours", "getHoursRange", "getTimeCardSessions", "()Ljava/util/List;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetTimeCardViewModel {
    private final String displayDate;
    private final String hoursRange;
    private final int id;
    private final List<TimeCardSessionViewModel> timeCardSessions;
    private final String title;
    private final String totalHours;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    private PaysheetTimeCardViewModel(int i, String str, String str2, String str3, String str4, List<TimeCardSessionViewModel> list) {
        this.id = i;
        this.title = str;
        this.displayDate = str2;
        this.totalHours = str3;
        this.hoursRange = str4;
        this.timeCardSessions = list;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDisplayDate() {
        return this.displayDate;
    }

    public final String getTotalHours() {
        return this.totalHours;
    }

    public final String getHoursRange() {
        return this.hoursRange;
    }

    public final List<TimeCardSessionViewModel> getTimeCardSessions() {
        return this.timeCardSessions;
    }

    public PaysheetTimeCardViewModel(TimeCardSession timeCardSession) {
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(timeCardSession, "timeCardSession");
        int id = timeCardSession.getId();
        String str = new SimpleDateFormat("EEEE, MM/dd/yy", Locale.getDefault()).format(timeCardSession.getClockInDateTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Companion companion = INSTANCE;
        Double totalHours = timeCardSession.getTotalHours();
        DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
        decimalFormat.setMaximumFractionDigits(2);
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
        Unit unit = Unit.INSTANCE;
        String totalHours2 = companion.formatTotalHours(totalHours, decimalFormat);
        String strBuildHoursRange = companion.buildHoursRange(timeCardSession.getClockInDateTime(), timeCardSession.getClockOutDateTime(), new SimpleDateFormat("h:mm a", Locale.getDefault()));
        List<TimecardSessionLine> lines = timeCardSession.getLines();
        if (lines == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            List<TimecardSessionLine> list = lines;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (TimecardSessionLine timecardSessionLine : list) {
                DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.00");
                decimalFormat2.setMaximumFractionDigits(2);
                decimalFormat2.setMinimumFractionDigits(2);
                decimalFormat2.setRoundingMode(RoundingMode.DOWN);
                arrayList.add(new TimeCardSessionViewModel(timecardSessionLine, decimalFormat2));
            }
            arrayListEmptyList = arrayList;
        }
        this(id, "View Timecard", str, totalHours2, strBuildHoursRange, arrayListEmptyList);
    }

    public PaysheetTimeCardViewModel(PaysheetTimecardModel timecard) {
        Intrinsics.checkNotNullParameter(timecard, "timecard");
        int timecardId = (int) timecard.getTimecardId();
        String title = timecard.getTitle();
        String displayDate = timecard.getDisplayDate();
        Companion companion = INSTANCE;
        Double totalHours = timecard.getTotalHours();
        DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
        decimalFormat.setMaximumFractionDigits(2);
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
        Unit unit = Unit.INSTANCE;
        String totalHours2 = companion.formatTotalHours(totalHours, decimalFormat);
        String hoursRange = timecard.getHoursRange();
        List<PaysheetPunchItem> timecardItems = timecard.getTimecardItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(timecardItems, 10));
        for (PaysheetPunchItem paysheetPunchItem : timecardItems) {
            DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.00");
            decimalFormat2.setMaximumFractionDigits(2);
            decimalFormat2.setMinimumFractionDigits(2);
            decimalFormat2.setRoundingMode(RoundingMode.DOWN);
            arrayList.add(new TimeCardSessionViewModel(paysheetPunchItem, decimalFormat2));
        }
        this(timecardId, title, displayDate, totalHours2, hoursRange, arrayList);
    }

    /* JADX INFO: compiled from: PaysheetTimeCardViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¢\u0006\u0002\u0010\nJ\"\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/timeCard/PaysheetTimeCardViewModel$Companion;", "", "<init>", "()V", "formatTotalHours", "", "totalHours", "", "numberFormat", "Ljava/text/NumberFormat;", "(Ljava/lang/Double;Ljava/text/NumberFormat;)Ljava/lang/String;", "buildHoursRange", "clockInDateTime", "Ljava/util/Date;", "clockOutDateTime", "timeFormat", "Landroid/icu/text/SimpleDateFormat;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String formatTotalHours(Double totalHours, NumberFormat numberFormat) {
            if (totalHours == null) {
                return "0 hours";
            }
            try {
                return numberFormat.format(totalHours.doubleValue()) + " hours";
            } catch (IllegalArgumentException unused) {
                return "0 hours";
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String buildHoursRange(Date clockInDateTime, Date clockOutDateTime, SimpleDateFormat timeFormat) {
            if (clockOutDateTime != null) {
                return timeFormat.format(clockInDateTime) + " - " + timeFormat.format(clockOutDateTime);
            }
            return timeFormat.format(clockInDateTime) + " - --";
        }
    }
}
