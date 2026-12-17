package com.cccis.cccone.views.workFile.areas.checklistTab;

import android.content.Intent;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChecklistMenuActionsHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/IChecklistMenuResultHandler;", "", "handleSopItemDetailUpdates", "", "resultCode", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "resetActivityStartedGuard", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IChecklistMenuResultHandler {
    void handleSopItemDetailUpdates(int resultCode, Intent data);

    void resetActivityStartedGuard();
}
