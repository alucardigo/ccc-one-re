package com.cccis.cccone.views.main;

import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditViewModel;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavSettings;
import com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavSettingsDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainLayoutViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/cccis/cccone/views/main/MainLayoutViewController$saveSettingsDelegate$1", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingsDelegate;", "onItemsUpdated", "", "settings", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettings;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MainLayoutViewController$saveSettingsDelegate$1 implements QuickNavSettingsDelegate {
    final /* synthetic */ MainLayoutViewController this$0;

    MainLayoutViewController$saveSettingsDelegate$1(MainLayoutViewController mainLayoutViewController) {
        this.this$0 = mainLayoutViewController;
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavSettingsDelegate
    public void onItemsUpdated(QuickNavSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        QuickNavEditViewModel.INSTANCE.save(settings, this.this$0.getUserSettingsService());
    }
}
