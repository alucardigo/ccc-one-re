package com.cccis.cccone.views.common.roSearch;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.contract.ActivityResultContract;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: RoSearchActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016J\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/common/roSearch/RoSearchActivityContract;", "Landroidx/activity/result/contract/ActivityResultContract;", "", "Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "input", "parseResult", "resultCode", "", "intent", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RoSearchActivityContract extends ActivityResultContract<String, RepairOrderDetails> {
    public static final int $stable = 8;

    @Override // androidx.activity.result.contract.ActivityResultContract
    public Intent createIntent(Context context, String input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentPutExtra = new Intent(context, (Class<?>) RoSearchActivity.class).putExtra(RoSearchActivity.RO_NUMBER_EXTRA_KEY, input);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.activity.result.contract.ActivityResultContract
    public RepairOrderDetails parseResult(int resultCode, Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra(RoSearchActivity.WF_RO_DETAILS_JSON_KEY) : null;
        if (stringExtra != null) {
            return (RepairOrderDetails) Json.INSTANCE.decodeFromString(RepairOrderDetails.INSTANCE.serializer(), stringExtra);
        }
        return null;
    }
}
