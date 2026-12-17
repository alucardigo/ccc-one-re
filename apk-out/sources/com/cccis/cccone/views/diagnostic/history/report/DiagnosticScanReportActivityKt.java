package com.cccis.cccone.views.diagnostic.history.report;

import android.app.Activity;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScanReportActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u001a\n\u0010\u0006\u001a\u00020\u0003*\u00020\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"REQUEST_SCAN_REPORT", "", "startScanReportActivity", "", "Landroid/app/Activity;", DiagnosticScanReportActivity.reportIdKey, "reduceDragSensitivity", "Landroidx/viewpager2/widget/ViewPager2;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticScanReportActivityKt {
    public static final int REQUEST_SCAN_REPORT = 9021;

    public static final void startScanReportActivity(Activity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intent intent = new Intent(activity, (Class<?>) DiagnosticScanReportActivity.class);
        intent.addFlags(67108864);
        intent.putExtra(DiagnosticScanReportActivity.reportIdKey, i);
        activity.startActivityForResult(intent, REQUEST_SCAN_REPORT);
    }

    public static final void reduceDragSensitivity(ViewPager2 viewPager2) throws IllegalAccessException, NoSuchFieldException {
        Intrinsics.checkNotNullParameter(viewPager2, "<this>");
        Field declaredField = ViewPager2.class.getDeclaredField("mRecyclerView");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(viewPager2);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) obj;
        Field declaredField2 = RecyclerView.class.getDeclaredField("mTouchSlop");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(recyclerView);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        declaredField2.set(recyclerView, Integer.valueOf(((Integer) obj2).intValue() * 6));
    }
}
