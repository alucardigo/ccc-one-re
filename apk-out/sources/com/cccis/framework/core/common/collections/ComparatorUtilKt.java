package com.cccis.framework.core.common.collections;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.LocalDate;
import org.threeten.bp.OffsetDateTime;
import org.threeten.bp.chrono.ChronoLocalDate;

/* JADX INFO: compiled from: ComparatorUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a'\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0004\u001a\u0004\u0018\u0001H\u0002H\u0002¢\u0006\u0002\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\b\u001a\u0016\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\t\u001a\u0016\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\n\u001a\u0016\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\n\u001a\u0016\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\f\u001a\u0016\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\f\u001a\u0016\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\r¨\u0006\u000e"}, d2 = {"optionalsComparison", "", "T", "lhs", "rhs", "(Ljava/lang/Object;Ljava/lang/Object;)I", "ascendingComparison", "other", "(Ljava/lang/Integer;Ljava/lang/Integer;)I", "Lorg/threeten/bp/OffsetDateTime;", "Lorg/threeten/bp/LocalDate;", "descendingComparison", "Ljava/util/Date;", "", "FrameworkCore"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ComparatorUtilKt {
    private static final <T> int optionalsComparison(T t, T t2) {
        if (t == null || t2 != null) {
            return (t2 == null || t != null) ? 0 : 1;
        }
        return -1;
    }

    public static final int ascendingComparison(Integer num, Integer num2) {
        if (num != null && num2 != null) {
            return Intrinsics.compare(num.intValue(), num2.intValue());
        }
        return optionalsComparison(num, num2);
    }

    public static final int ascendingComparison(OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2) {
        if (offsetDateTime != null && offsetDateTime2 != null) {
            return offsetDateTime.compareTo(offsetDateTime2);
        }
        return optionalsComparison(offsetDateTime, offsetDateTime2);
    }

    public static final int ascendingComparison(LocalDate localDate, LocalDate localDate2) {
        if (localDate != null && localDate2 != null) {
            return localDate.compareTo((ChronoLocalDate) localDate2);
        }
        return optionalsComparison(localDate, localDate2);
    }

    public static final int descendingComparison(LocalDate localDate, LocalDate localDate2) {
        if (localDate != null && localDate2 != null) {
            return localDate2.compareTo((ChronoLocalDate) localDate);
        }
        return optionalsComparison(localDate, localDate2);
    }

    public static final int descendingComparison(Date date, Date date2) {
        if (date != null && date2 != null) {
            return date2.compareTo(date);
        }
        return optionalsComparison(date, date2);
    }

    public static final int ascendingComparison(Date date, Date date2) {
        if (date != null && date2 != null) {
            return date.compareTo(date2);
        }
        return optionalsComparison(date, date2);
    }

    public static final int ascendingComparison(String str, String str2) {
        if (str != null && str2 != null) {
            return str.compareTo(str2);
        }
        return optionalsComparison(str, str2);
    }
}
