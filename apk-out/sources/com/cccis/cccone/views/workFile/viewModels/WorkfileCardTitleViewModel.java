package com.cccis.cccone.views.workFile.viewModels;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileCardTitleViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "isMenuVisible", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WorkfileCardTitleViewModel {
    String getTitle();

    default boolean isMenuVisible() {
        return false;
    }

    /* JADX INFO: compiled from: WorkfileCardTitleViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isMenuVisible(WorkfileCardTitleViewModel workfileCardTitleViewModel) {
            return WorkfileCardTitleViewModel.super.isMenuVisible();
        }
    }
}
