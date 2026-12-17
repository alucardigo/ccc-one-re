package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.framework.core.android.tools.ResourceResolver;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileCardTitleViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleIdViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "titleStringRes", "", "getTitleStringRes", "()I", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WorkfileCardTitleIdViewModel extends WorkfileCardTitleViewModel {
    ResourceResolver getResources();

    int getTitleStringRes();

    /* JADX INFO: compiled from: WorkfileCardTitleViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isMenuVisible(WorkfileCardTitleIdViewModel workfileCardTitleIdViewModel) {
            return WorkfileCardTitleIdViewModel.super.isMenuVisible();
        }

        @Deprecated
        public static String getTitle(WorkfileCardTitleIdViewModel workfileCardTitleIdViewModel) {
            return WorkfileCardTitleIdViewModel.super.getTitle();
        }
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    default String getTitle() {
        return getResources().getString(getTitleStringRes());
    }
}
