package com.cccis.cccone.app.date;

import com.cccis.framework.core.common.tools.DateExtensionsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZonedDateTime;

/* JADX INFO: compiled from: Date+Ext.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"convertFromTimeZone", "Ljava/util/Date;", "zoneId", "Lorg/threeten/bp/ZoneId;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Date_ExtKt {
    public static final Date convertFromTimeZone(Date date, ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        return new Date(ZonedDateTime.of(DateExtensionsKt.toLocalDateTime(date), zoneId).toInstant().toEpochMilli());
    }
}
