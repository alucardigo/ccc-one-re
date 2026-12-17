package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import com.cccis.cccone.p002domainobjects.WorkFileSopItemUpdateRequest;
import kotlin.Metadata;

/* JADX INFO: compiled from: SopItemsService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J\u001c\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&J\u001a\u0010\f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u001a\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u001a\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u001a\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemsService;", "", "createSopItemUpdateRequest", "Lcom/cccis/cccone/domainobjects/WorkFileSopItemUpdateRequest;", "model", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemData;", "updateSopItem", "", "handler", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemUpdateHandler;", "request", "updateWithReverseStatus", "passSopItem", "failSopItem", "affirmSopItem", "denySopItem", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ISopItemsService {
    void affirmSopItem(ISopItemData model, SopItemUpdateHandler handler);

    WorkFileSopItemUpdateRequest createSopItemUpdateRequest(ISopItemData model);

    void denySopItem(ISopItemData model, SopItemUpdateHandler handler);

    void failSopItem(ISopItemData model, SopItemUpdateHandler handler);

    void passSopItem(ISopItemData model, SopItemUpdateHandler handler);

    void updateSopItem(ISopItemData model, WorkFileSopItemUpdateRequest request, SopItemUpdateHandler handler);

    void updateSopItem(ISopItemData model, SopItemUpdateHandler handler);

    void updateWithReverseStatus(ISopItemData model, SopItemUpdateHandler handler);

    /* JADX INFO: compiled from: SopItemsService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void updateSopItem$default(ISopItemsService iSopItemsService, ISopItemData iSopItemData, SopItemUpdateHandler sopItemUpdateHandler, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSopItem");
        }
        if ((i & 2) != 0) {
            sopItemUpdateHandler = null;
        }
        iSopItemsService.updateSopItem(iSopItemData, sopItemUpdateHandler);
    }

    static /* synthetic */ void updateSopItem$default(ISopItemsService iSopItemsService, ISopItemData iSopItemData, WorkFileSopItemUpdateRequest workFileSopItemUpdateRequest, SopItemUpdateHandler sopItemUpdateHandler, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSopItem");
        }
        if ((i & 4) != 0) {
            sopItemUpdateHandler = null;
        }
        iSopItemsService.updateSopItem(iSopItemData, workFileSopItemUpdateRequest, sopItemUpdateHandler);
    }

    static /* synthetic */ void updateWithReverseStatus$default(ISopItemsService iSopItemsService, ISopItemData iSopItemData, SopItemUpdateHandler sopItemUpdateHandler, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateWithReverseStatus");
        }
        if ((i & 2) != 0) {
            sopItemUpdateHandler = null;
        }
        iSopItemsService.updateWithReverseStatus(iSopItemData, sopItemUpdateHandler);
    }
}
