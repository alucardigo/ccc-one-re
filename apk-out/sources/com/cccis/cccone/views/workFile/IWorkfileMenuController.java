package com.cccis.cccone.views.workFile;

import com.cccis.cccone.views.workFile.menu.WorkfileMenuGroup;
import com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileMenuViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/IWorkfileMenuController;", "", "loadAndShowMenu", "", "groups", "", "Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuGroup;", "showSubMenu", FirebaseAnalytics.Param.ITEMS, "Lcom/cccis/cccone/views/workFile/viewModels/IWorkfileMenuItem;", "hideMenu", "setHasMenuOptions", "hasMenuOptions", "", "requestHandleActivityResult", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileMenuController {
    void hideMenu();

    void loadAndShowMenu(List<WorkfileMenuGroup> groups);

    void requestHandleActivityResult();

    void setHasMenuOptions(boolean hasMenuOptions);

    void showSubMenu(List<? extends IWorkfileMenuItem> items);
}
