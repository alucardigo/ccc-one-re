package com.cccis.cccone.xrfmobile.core.date;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: LocalDateTimeUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toLocalDateTime", "Lkotlinx/datetime/LocalDateTime;", "Lkotlinx/datetime/LocalDate;", "core"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LocalDateTimeUtilKt {
    public static final LocalDateTime toLocalDateTime(LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return new LocalDateTime(localDate.getYear(), localDate.m13650getMonth(), localDate.getDay(), 0, 0, 0, 0, 96, (DefaultConstructorMarker) null);
    }
}
