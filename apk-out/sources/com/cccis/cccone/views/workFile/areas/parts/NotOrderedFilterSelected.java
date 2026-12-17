package com.cccis.cccone.views.workFile.areas.parts;

import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartsAnalytics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/NotOrderedFilterSelected;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsEvent;", "userType", "Lcom/cccis/cccone/constants/EventNames$UserType;", "<init>", "(Lcom/cccis/cccone/constants/EventNames$UserType;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NotOrderedFilterSelected extends PartsEvent {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotOrderedFilterSelected(EventNames.UserType userType) {
        super(EventNames.EVENT_NAME_ADD_FILTER_SELECTED_NOT_ORDERED, userType.description, null);
        Intrinsics.checkNotNullParameter(userType, "userType");
    }
}
