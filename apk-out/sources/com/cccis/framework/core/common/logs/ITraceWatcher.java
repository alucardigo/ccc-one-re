package com.cccis.framework.core.common.logs;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: TraceWatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0012\u001a\u00020\u0013H&J,\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J4\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J-\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0016\u0010\u001d\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u001e\"\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0002\u0010\u001fR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u00020\rX¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/common/logs/ITraceWatcher;", "", FirebaseAnalytics.Param.ITEMS, "Landroidx/databinding/ObservableArrayList;", "Lcom/cccis/framework/core/common/logs/ITraceLogItem;", "getItems", "()Landroidx/databinding/ObservableArrayList;", "errorCount", "Landroidx/lifecycle/MutableLiveData;", "", "getErrorCount", "()Landroidx/lifecycle/MutableLiveData;", "currentCategory", "", "getCurrentCategory", "()Ljava/lang/String;", "setCurrentCategory", "(Ljava/lang/String;)V", "clearAll", "", "createTraceLogItem", "date", "Ljava/util/Date;", "message", "logLevel", "throwable", "", "category", "getFormattedMessage", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITraceWatcher {
    void clearAll();

    ITraceLogItem createTraceLogItem(Date date, String message, String category, String logLevel, Throwable throwable);

    ITraceLogItem createTraceLogItem(Date date, String message, String logLevel, Throwable throwable);

    String getCurrentCategory();

    MutableLiveData<Integer> getErrorCount();

    ObservableArrayList<ITraceLogItem> getItems();

    void setCurrentCategory(String str);

    /* JADX INFO: compiled from: TraceWatcher.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getFormattedMessage(ITraceWatcher iTraceWatcher, String message, Object... args) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(args, "args");
            return ITraceWatcher.super.getFormattedMessage(message, args);
        }
    }

    static /* synthetic */ ITraceLogItem createTraceLogItem$default(ITraceWatcher iTraceWatcher, Date date, String str, String str2, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTraceLogItem");
        }
        if ((i & 8) != 0) {
            th = null;
        }
        return iTraceWatcher.createTraceLogItem(date, str, str2, th);
    }

    static /* synthetic */ ITraceLogItem createTraceLogItem$default(ITraceWatcher iTraceWatcher, Date date, String str, String str2, String str3, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTraceLogItem");
        }
        if ((i & 16) != 0) {
            th = null;
        }
        return iTraceWatcher.createTraceLogItem(date, str, str2, str3, th);
    }

    default String getFormattedMessage(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        if (args.length == 0) {
            return message;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        String str = String.format(message, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
