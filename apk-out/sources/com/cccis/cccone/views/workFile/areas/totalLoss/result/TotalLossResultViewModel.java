package com.cccis.cccone.views.workFile.areas.totalLoss.result;

import com.cccis.framework.core.common.objectmodel.Identifiable;
import com.cccis.framework.core.common.system.Guid;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TotalLossResultViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\b\u0010\r\u001a\u00020\u0002H\u0016J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0002HÂ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0002HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\fR\u000e\u0010\u0007\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/totalLoss/result/TotalLossResultViewModel;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "result", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/result/TotalLossPrediction;", "isJumpstartAvailable", "", "guid", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/totalLoss/result/TotalLossPrediction;ZLjava/lang/String;)V", "getResult", "()Lcom/cccis/cccone/views/workFile/areas/totalLoss/result/TotalLossPrediction;", "()Z", "getId", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TotalLossResultViewModel implements Identifiable<String> {
    public static final int $stable = 0;
    private final String guid;
    private final boolean isJumpstartAvailable;
    private final TotalLossPrediction result;

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getGuid() {
        return this.guid;
    }

    public static /* synthetic */ TotalLossResultViewModel copy$default(TotalLossResultViewModel totalLossResultViewModel, TotalLossPrediction totalLossPrediction, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            totalLossPrediction = totalLossResultViewModel.result;
        }
        if ((i & 2) != 0) {
            z = totalLossResultViewModel.isJumpstartAvailable;
        }
        if ((i & 4) != 0) {
            str = totalLossResultViewModel.guid;
        }
        return totalLossResultViewModel.copy(totalLossPrediction, z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TotalLossPrediction getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsJumpstartAvailable() {
        return this.isJumpstartAvailable;
    }

    public final TotalLossResultViewModel copy(TotalLossPrediction result, boolean isJumpstartAvailable, String guid) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(guid, "guid");
        return new TotalLossResultViewModel(result, isJumpstartAvailable, guid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TotalLossResultViewModel)) {
            return false;
        }
        TotalLossResultViewModel totalLossResultViewModel = (TotalLossResultViewModel) other;
        return this.result == totalLossResultViewModel.result && this.isJumpstartAvailable == totalLossResultViewModel.isJumpstartAvailable && Intrinsics.areEqual(this.guid, totalLossResultViewModel.guid);
    }

    public int hashCode() {
        return (((this.result.hashCode() * 31) + Boolean.hashCode(this.isJumpstartAvailable)) * 31) + this.guid.hashCode();
    }

    public String toString() {
        return "TotalLossResultViewModel(result=" + this.result + ", isJumpstartAvailable=" + this.isJumpstartAvailable + ", guid=" + this.guid + ")";
    }

    public TotalLossResultViewModel(TotalLossPrediction result, boolean z, String guid) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(guid, "guid");
        this.result = result;
        this.isJumpstartAvailable = z;
        this.guid = guid;
    }

    public final TotalLossPrediction getResult() {
        return this.result;
    }

    public final boolean isJumpstartAvailable() {
        return this.isJumpstartAvailable;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TotalLossResultViewModel(TotalLossPrediction totalLossPrediction, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            str = Guid.newGuid();
            Intrinsics.checkNotNullExpressionValue(str, "newGuid(...)");
        }
        this(totalLossPrediction, z, str);
    }

    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public String getId() {
        return this.guid;
    }
}
