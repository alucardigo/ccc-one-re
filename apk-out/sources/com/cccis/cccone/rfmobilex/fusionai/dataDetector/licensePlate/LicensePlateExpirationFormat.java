package com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate;

import kotlin.Metadata;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: LicensePlateExpirationFormat.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/licensePlate/LicensePlateExpirationFormat;", "", "<init>", "()V", "monthLabel", "", "expirationDate", "Lkotlinx/datetime/LocalDateTime;", "yearLabel", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LicensePlateExpirationFormat {
    public static final LicensePlateExpirationFormat INSTANCE = new LicensePlateExpirationFormat();

    private LicensePlateExpirationFormat() {
    }

    public final String monthLabel(LocalDateTime expirationDate) {
        if (expirationDate == null) {
            return null;
        }
        int monthNumber = expirationDate.getMonthNumber();
        switch (monthNumber) {
            case 1:
                return "JAN";
            case 2:
                return "FEB";
            case 3:
                return "MAR";
            case 4:
                return "APR";
            case 5:
                return "MAY";
            case 6:
                return "JUN";
            case 7:
                return "JUL";
            case 8:
                return "AUG";
            case 9:
                return "SEP";
            case 10:
                return "OCT";
            case 11:
                return "NOV";
            case 12:
                return "DEC";
            default:
                return String.valueOf(monthNumber);
        }
    }

    public final String yearLabel(LocalDateTime expirationDate) {
        if (expirationDate != null) {
            return String.valueOf(expirationDate.getYear());
        }
        return null;
    }
}
