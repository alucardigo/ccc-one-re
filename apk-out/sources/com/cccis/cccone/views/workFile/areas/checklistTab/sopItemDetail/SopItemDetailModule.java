package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail;

import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemsService;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: SopItemDetailModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/SopItemDetailModule;", "", "provideSopItemDetailService", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemsService;", "impl", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemsService;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface SopItemDetailModule {
    @ViewScope
    @Binds
    ISopItemsService provideSopItemDetailService(SopItemsService impl);
}
