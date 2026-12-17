package com.cccis.cccone.views.home.timeclock.punchFlow;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockVinMatcher.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/punchFlow/VinMatchClassification;", "", "<init>", "()V", "None", "Single", "Many", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/VinMatchClassification$Many;", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/VinMatchClassification$None;", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/VinMatchClassification$Single;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class VinMatchClassification {
    public static final int $stable = 0;

    public /* synthetic */ VinMatchClassification(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: TimeClockVinMatcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/punchFlow/VinMatchClassification$None;", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/VinMatchClassification;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class None extends VinMatchClassification {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof None)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1800356933;
        }

        public String toString() {
            return "None";
        }

        private None() {
            super(null);
        }
    }

    private VinMatchClassification() {
    }

    /* JADX INFO: compiled from: TimeClockVinMatcher.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/punchFlow/VinMatchClassification$Single;", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/VinMatchClassification;", "id", "", "<init>", "(J)V", "getId", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Single extends VinMatchClassification {
        public static final int $stable = 0;
        private final long id;

        public static /* synthetic */ Single copy$default(Single single, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = single.id;
            }
            return single.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        public final Single copy(long id) {
            return new Single(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Single) && this.id == ((Single) other).id;
        }

        public int hashCode() {
            return Long.hashCode(this.id);
        }

        public String toString() {
            return "Single(id=" + this.id + ")";
        }

        public Single(long j) {
            super(null);
            this.id = j;
        }

        public final long getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: TimeClockVinMatcher.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/punchFlow/VinMatchClassification$Many;", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/VinMatchClassification;", "repairOrders", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "<init>", "(Ljava/util/List;)V", "getRepairOrders", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Many extends VinMatchClassification {
        public static final int $stable = 8;
        private final List<TimeClockRepairOrderModel> repairOrders;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Many copy$default(Many many, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = many.repairOrders;
            }
            return many.copy(list);
        }

        public final List<TimeClockRepairOrderModel> component1() {
            return this.repairOrders;
        }

        public final Many copy(List<TimeClockRepairOrderModel> repairOrders) {
            Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
            return new Many(repairOrders);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Many) && Intrinsics.areEqual(this.repairOrders, ((Many) other).repairOrders);
        }

        public int hashCode() {
            return this.repairOrders.hashCode();
        }

        public String toString() {
            return "Many(repairOrders=" + this.repairOrders + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Many(List<TimeClockRepairOrderModel> repairOrders) {
            super(null);
            Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
            this.repairOrders = repairOrders;
        }

        public final List<TimeClockRepairOrderModel> getRepairOrders() {
            return this.repairOrders;
        }
    }
}
