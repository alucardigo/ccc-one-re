package com.cccis.framework.core.android.tools;

import android.content.Context;
import android.text.format.DateFormat;
import com.cccis.framework.core.android.base.ForApplication;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeFormatProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/cccis/framework/core/android/tools/TimeFormatProvider;", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getCtx", "()Landroid/content/Context;", "is24HourFormat", "", "getFormatString", "", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeFormatProvider implements ITimeFormatProvider {
    private final Context ctx;

    @Inject
    public TimeFormatProvider(@ForApplication Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
    }

    public final Context getCtx() {
        return this.ctx;
    }

    @Override // com.cccis.framework.core.android.tools.ITimeFormatProvider
    public boolean is24HourFormat() {
        return DateFormat.is24HourFormat(this.ctx);
    }

    @Override // com.cccis.framework.core.android.tools.ITimeFormatProvider
    public String getFormatString() {
        return is24HourFormat() ? "HH:mm" : "h:mm a";
    }
}
