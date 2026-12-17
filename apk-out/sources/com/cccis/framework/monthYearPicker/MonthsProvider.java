package com.cccis.framework.monthYearPicker;

import android.content.Context;
import android.content.res.Resources;
import com.github.dewinjm.monthyearpicker.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MonthsProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\r\u0012\t\u0012\u00070\r¢\u0006\u0002\b\u000e0\f¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/cccis/framework/monthYearPicker/MonthsProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "resources", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "months", "", "", "Lkotlin/jvm/internal/EnhancedNullability;", "getMonths", "()[Ljava/lang/String;", "[Ljava/lang/String;", "FrameworkMonthYearPicker"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MonthsProvider {
    private final Context context;
    private final String[] months;
    private final Resources resources;

    public MonthsProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Resources resources = context.getResources();
        this.resources = resources;
        this.months = new String[]{resources.getString(R.string.January), resources.getString(R.string.February), resources.getString(R.string.March), resources.getString(R.string.April), resources.getString(R.string.May), resources.getString(R.string.June), resources.getString(R.string.July), resources.getString(R.string.August), resources.getString(R.string.September), resources.getString(R.string.October), resources.getString(R.string.November), resources.getString(R.string.December)};
    }

    public final Context getContext() {
        return this.context;
    }

    public final String[] getMonths() {
        return this.months;
    }
}
