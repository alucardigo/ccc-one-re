package com.cccis.cccone.views.workFile.areas.workOrders.details;

import android.content.Context;
import android.content.Intent;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailsActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a[\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u0011\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {WorkOrderDetailsActivityKt.EXTRA_DETAILS_ARGS_PARCEL, "", "startWorkOrderDetailsActivity", "", "Landroid/content/Context;", "detailsFinalItems", "Ljava/util/ArrayList;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;", "Lkotlin/collections/ArrayList;", LinkHeader.Parameters.Title, "shouldShowAssignedHours", "", "showLaborAsUnits", "workerType", "", "teamType", "payType", "(Landroid/content/Context;Ljava/util/ArrayList;Ljava/lang/String;ZZILjava/lang/Integer;Ljava/lang/Integer;)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetailsActivityKt {
    private static final String EXTRA_DETAILS_ARGS_PARCEL = "EXTRA_DETAILS_ARGS_PARCEL";

    public static final void startWorkOrderDetailsActivity(Context context, ArrayList<WorkOrderDetailsFinalItemDto> detailsFinalItems, String title, boolean z, boolean z2, int i, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(detailsFinalItems, "detailsFinalItems");
        Intrinsics.checkNotNullParameter(title, "title");
        Intent intent = new Intent(context, (Class<?>) WorkOrderDetailsActivity.class);
        intent.putExtra(EXTRA_DETAILS_ARGS_PARCEL, new WorkOrderDetailsArgumentsParcel(detailsFinalItems, title, z, z2, i, num, num2));
        context.startActivity(intent);
    }
}
