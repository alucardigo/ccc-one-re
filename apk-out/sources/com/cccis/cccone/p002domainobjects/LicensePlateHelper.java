package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.tools.DateExtensionsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.LocalDate;

/* JADX INFO: compiled from: LicensePlateHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/domainobjects/LicensePlateHelper;", "", "<init>", "()V", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LicensePlateHelper {
    private static final LocalDate MaxLicenseExpirationDate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String LicenseDateFormat = "M/d/yyyy";
    private static final String MinLicenseExpirationDateString = "1/1/1951";
    private static final LocalDate MinLicenseExpirationDate = DateExtensionsKt.parseDateUnsafe("1/1/1951", "M/d/yyyy");

    public static final String getLicenseDateFormat() {
        return INSTANCE.getLicenseDateFormat();
    }

    public static final LocalDate getMaxLicenseExpirationDate() {
        return INSTANCE.getMaxLicenseExpirationDate();
    }

    public static final LocalDate getMinLicenseExpirationDate() {
        return INSTANCE.getMinLicenseExpirationDate();
    }

    public static final String getMinLicenseExpirationDateString() {
        return INSTANCE.getMinLicenseExpirationDateString();
    }

    /* JADX INFO: compiled from: LicensePlateHelper.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/domainobjects/LicensePlateHelper$Companion;", "", "<init>", "()V", "LicenseDateFormat", "", "getLicenseDateFormat$annotations", "getLicenseDateFormat", "()Ljava/lang/String;", "MinLicenseExpirationDateString", "getMinLicenseExpirationDateString$annotations", "getMinLicenseExpirationDateString", "MinLicenseExpirationDate", "Lorg/threeten/bp/LocalDate;", "getMinLicenseExpirationDate$annotations", "getMinLicenseExpirationDate", "()Lorg/threeten/bp/LocalDate;", "MaxLicenseExpirationDate", "getMaxLicenseExpirationDate$annotations", "getMaxLicenseExpirationDate", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getLicenseDateFormat$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMaxLicenseExpirationDate$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMinLicenseExpirationDate$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMinLicenseExpirationDateString$annotations() {
        }

        private Companion() {
        }

        public final String getLicenseDateFormat() {
            return LicensePlateHelper.LicenseDateFormat;
        }

        public final String getMinLicenseExpirationDateString() {
            return LicensePlateHelper.MinLicenseExpirationDateString;
        }

        public final LocalDate getMinLicenseExpirationDate() {
            return LicensePlateHelper.MinLicenseExpirationDate;
        }

        public final LocalDate getMaxLicenseExpirationDate() {
            return LicensePlateHelper.MaxLicenseExpirationDate;
        }
    }

    static {
        LocalDate localDatePlusYears = DateExtensionsKt.toLocalDate(new Date()).plusYears(10L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusYears, "plusYears(...)");
        MaxLicenseExpirationDate = localDatePlusYears;
    }
}
