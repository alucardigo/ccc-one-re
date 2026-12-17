package com.cccis.cccone.views.diagnostic.history.scan;

import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticSearchResult;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.ScanPhaseKt;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.ScanTypeKt;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import io.ktor.sse.ServerSentEventKt;
import j$.time.OffsetDateTime;
import j$.util.DesugarDate;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.ConvertersKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;

/* JADX INFO: compiled from: DiagnosticScan.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScanFactory;", "", "timeFormatProvider", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "<init>", "(Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "create", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "scan", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSearchResult;", "workerId", "", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSearchResult;Ljava/lang/Integer;)Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticScanFactory {
    public static final int $stable = 8;
    private final ITimeFormatProvider timeFormatProvider;

    public DiagnosticScanFactory(ITimeFormatProvider timeFormatProvider) {
        Intrinsics.checkNotNullParameter(timeFormatProvider, "timeFormatProvider");
        this.timeFormatProvider = timeFormatProvider;
    }

    public final DiagnosticScan create(DiagnosticSearchResult scan, Integer workerId) {
        String str;
        Date date;
        Intrinsics.checkNotNullParameter(scan, "scan");
        StringBuilder sb = new StringBuilder("");
        if (scan.getVehicleYear() != null) {
            sb.append(scan.getVehicleYear() + ServerSentEventKt.SPACE);
        }
        if (scan.getVehicleMake() != null) {
            sb.append(scan.getVehicleMake() + ServerSentEventKt.SPACE);
        }
        if (scan.getVehicleModel() != null) {
            sb.append(String.valueOf(scan.getVehicleModel()));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = StringsKt.trim((CharSequence) string).toString();
        if (StringsKt.isBlank(string2)) {
            string2 = scan.getVehicleVin();
        }
        String str2 = string2;
        String phaseName = ScanPhaseKt.getPhaseName(scan.getScanPhase());
        String typeName = ScanTypeKt.getTypeName(scan.getScanType());
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = typeName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str3 = phaseName + ServerSentEventKt.SPACE + lowerCase;
        LocalDateTime createdDateTime = scan.getCreatedDateTime();
        j$.time.LocalDateTime javaLocalDateTime = createdDateTime != null ? ConvertersKt.toJavaLocalDateTime(createdDateTime) : null;
        String strConvertToFriendlyDateTimeString = javaLocalDateTime != null ? DateTimeUtil.convertToFriendlyDateTimeString(DesugarDate.from(javaLocalDateTime.toInstant(OffsetDateTime.now().getOffset())), "M/d/yy", this.timeFormatProvider.getFormatString()) : null;
        if (strConvertToFriendlyDateTimeString != null) {
            str = str3 + ": " + strConvertToFriendlyDateTimeString;
        } else {
            str = str3;
        }
        Integer serviceWriterWorkerId = scan.getServiceWriterWorkerId();
        boolean z = false;
        if (serviceWriterWorkerId != null) {
            int iIntValue = serviceWriterWorkerId.intValue();
            if (workerId != null && workerId.intValue() == iIntValue) {
                z = true;
            }
        }
        boolean z2 = z;
        String ownerCompanyName = scan.getOwnerCompanyName();
        String ownerLastName = (ownerCompanyName == null || ownerCompanyName.length() == 0) ? scan.getOwnerLastName() : scan.getOwnerCompanyName();
        if (scan.getCreatedDateTime() != null) {
            LocalDateTime createdDateTime2 = scan.getCreatedDateTime();
            Intrinsics.checkNotNull(createdDateTime2);
            date = new Date(TimeZoneKt__TimeZoneJvmKt.toInstant$default(createdDateTime2, TimeZone.INSTANCE.currentSystemDefault(), (OverloadMarker) null, 2, (Object) null).getEpochSeconds());
        } else {
            date = null;
        }
        Integer id = scan.getId();
        String repairOrderNumber = scan.getRepairOrderNumber();
        String serviceWriterDisplayName = scan.getServiceWriterDisplayName();
        return new DiagnosticScan(id, ownerLastName, repairOrderNumber, str2, strConvertToFriendlyDateTimeString, serviceWriterDisplayName != null ? DiagnosticScanKt.getServiceWriterInitials(serviceWriterDisplayName) : null, scan.getPrimaryPhotoGuid(), date, str, lowerCase, phaseName, str3, scan.getVehicleVin(), scan.getVehicleYear(), scan.getVehicleMake(), scan.getVehicleModel(), z2);
    }
}
