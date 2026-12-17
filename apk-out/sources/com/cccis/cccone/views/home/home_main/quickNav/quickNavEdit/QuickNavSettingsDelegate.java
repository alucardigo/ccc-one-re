package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickNavEditViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingsDelegate;", "", "onItemsUpdated", "", "settings", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettings;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface QuickNavSettingsDelegate {
    default void onItemsUpdated(QuickNavSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
    }

    /* JADX INFO: compiled from: QuickNavEditViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onItemsUpdated(QuickNavSettingsDelegate quickNavSettingsDelegate, QuickNavSettings settings) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            QuickNavSettingsDelegate.super.onItemsUpdated(settings);
        }
    }
}
