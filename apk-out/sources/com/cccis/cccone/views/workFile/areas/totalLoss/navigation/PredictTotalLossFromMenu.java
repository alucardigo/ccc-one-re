package com.cccis.cccone.views.workFile.areas.totalLoss.navigation;

import com.cccis.framework.core.common.system.Guid;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TotalLossNavPath.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/totalLoss/navigation/PredictTotalLossFromMenu;", "", "guid", "Lcom/cccis/framework/core/common/system/Guid;", "<init>", "(Lcom/cccis/framework/core/common/system/Guid;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PredictTotalLossFromMenu {
    public static final int $stable = 8;
    private final Guid guid;

    /* JADX WARN: Multi-variable type inference failed */
    public PredictTotalLossFromMenu() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public PredictTotalLossFromMenu(Guid guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        this.guid = guid;
    }

    public /* synthetic */ PredictTotalLossFromMenu(Guid guid, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Guid() : guid);
    }
}
