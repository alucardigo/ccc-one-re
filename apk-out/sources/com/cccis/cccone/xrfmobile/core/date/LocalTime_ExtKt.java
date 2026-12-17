package com.cccis.cccone.xrfmobile.core.date;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.LocalTimeKt;

/* JADX INFO: compiled from: LocalTime+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toStandardTimeString", "", "Lkotlinx/datetime/LocalTime;", "core"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LocalTime_ExtKt {
    public static final String toStandardTimeString(LocalTime localTime) {
        Intrinsics.checkNotNullParameter(localTime, "<this>");
        return LocalTimeKt.format(localTime, LocalDateTimeUtil.INSTANCE.getStandardTimeFormat());
    }
}
