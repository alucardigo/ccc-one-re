package com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WorkfileVehicleOptionsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsTabType;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "All", "Selected", "Standard", "Available", "Installed", "Packages", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VehicleOptionsTabType {
    All(0),
    Selected(1),
    Standard(2),
    Available(3),
    Installed(4),
    Packages(5);

    private final int id;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<VehicleOptionsTabType> getEntries() {
        return $ENTRIES;
    }

    VehicleOptionsTabType(int i) {
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }

    /* JADX INFO: compiled from: WorkfileVehicleOptionsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsTabType$Companion;", "", "<init>", "()V", "toType", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsTabType;", "id", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VehicleOptionsTabType toType(int id) {
            if (id == 0) {
                return VehicleOptionsTabType.All;
            }
            if (id == 1) {
                return VehicleOptionsTabType.Selected;
            }
            if (id == 2) {
                return VehicleOptionsTabType.Standard;
            }
            if (id == 3) {
                return VehicleOptionsTabType.Available;
            }
            if (id == 4) {
                return VehicleOptionsTabType.Installed;
            }
            return VehicleOptionsTabType.Packages;
        }
    }
}
