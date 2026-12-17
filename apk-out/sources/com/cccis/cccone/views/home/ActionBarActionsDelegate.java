package com.cccis.cccone.views.home;

import kotlin.Metadata;

/* JADX INFO: compiled from: ActionBarComposeView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/ActionBarActionsDelegate;", "", "viewAnnouncements", "", "showAnnouncementsError", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ActionBarActionsDelegate {
    default void showAnnouncementsError() {
    }

    default void viewAnnouncements() {
    }

    /* JADX INFO: compiled from: ActionBarComposeView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void viewAnnouncements(ActionBarActionsDelegate actionBarActionsDelegate) {
            ActionBarActionsDelegate.super.viewAnnouncements();
        }

        @Deprecated
        public static void showAnnouncementsError(ActionBarActionsDelegate actionBarActionsDelegate) {
            ActionBarActionsDelegate.super.showAnnouncementsError();
        }
    }
}
