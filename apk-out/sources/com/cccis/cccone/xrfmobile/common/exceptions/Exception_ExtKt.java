package com.cccis.cccone.xrfmobile.common.exceptions;

import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Exception+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0016\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b\u001a'\u0010\t\u001a\u0004\u0018\u0001H\n\"\b\b\u0000\u0010\n*\u00020\u0002*\u00020\u00022\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0002\u0010\u000b\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\f"}, d2 = {"stackTraceString", "", "", "getStackTraceString", "(Ljava/lang/Throwable;)Ljava/lang/String;", "containsExceptionOfType", "", "type", "Lkotlin/reflect/KClass;", "getFirstExceptionOfType", "T", "(Ljava/lang/Throwable;Lkotlin/reflect/KClass;)Ljava/lang/Throwable;", "common"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Exception_ExtKt {
    public static final String getStackTraceString(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return ExceptionsKt.stackTraceToString(th);
    }

    public static final boolean containsExceptionOfType(Throwable th, KClass<?> type) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        return getFirstExceptionOfType(th, type) != null;
    }

    public static final <T extends Throwable> T getFirstExceptionOfType(Throwable th, KClass<?> type) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        while (th != null) {
            if (type.isInstance(th)) {
                return (T) th;
            }
            th = (T) th.getCause();
        }
        return null;
    }
}
