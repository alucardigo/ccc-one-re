package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.framework.core.common.objectmodel.Action;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileMenuItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tR\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/IWorkfileMenuItem;", "", "type", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;", "getType", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;", "iconDrawableRes", "", "getIconDrawableRes", "()I", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "action", "Lcom/cccis/framework/core/common/objectmodel/Action;", "getAction", "()Lcom/cccis/framework/core/common/objectmodel/Action;", "dp", "getDp", "highlight", "", "getHighlight", "()Z", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileMenuItem {
    Action getAction();

    int getDp();

    boolean getHighlight();

    default int getIconDrawableRes() {
        return 0;
    }

    String getTitle();

    WorkfileMenuItemType getType();

    /* JADX INFO: compiled from: WorkfileMenuItem.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static int getIconDrawableRes(IWorkfileMenuItem iWorkfileMenuItem) {
            return IWorkfileMenuItem.super.getIconDrawableRes();
        }
    }
}
