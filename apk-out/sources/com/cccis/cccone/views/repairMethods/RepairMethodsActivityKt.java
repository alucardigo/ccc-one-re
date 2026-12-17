package com.cccis.cccone.views.repairMethods;

import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairMethodsActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\u001aY\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u000e\"\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"startRepairMethodsActivity", "", "Landroid/content/Context;", "cccRefId", "", "vin", "year", "", "makeCode", "modelName", "engineName", "workfileId", "", "searchTerm", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", RepairMethodsActivityKt.EXTRA_REPAIR_METHODS_PARCEL, "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RepairMethodsActivityKt {
    private static final String EXTRA_REPAIR_METHODS_PARCEL = "EXTRA_REPAIR_METHODS_PARCEL";

    public static final void startRepairMethodsActivity(Context context, String cccRefId, String vin, int i, String makeCode, String str, String str2, Long l, String str3) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(cccRefId, "cccRefId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(makeCode, "makeCode");
        Intent intent = new Intent(context, (Class<?>) RepairMethodsActivity.class);
        intent.putExtra(EXTRA_REPAIR_METHODS_PARCEL, new RepairMethodsArgumentsParcel(cccRefId, vin, i, makeCode, str, str2, l, str3));
        context.startActivity(intent);
    }
}
