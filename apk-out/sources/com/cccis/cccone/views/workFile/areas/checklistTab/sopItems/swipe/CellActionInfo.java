package com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe;

import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class CellActionInfo {
    public final int backgroundColor;
    public final String name;
    public final CellActionSide side;

    public CellActionInfo(CellActionSide cellActionSide, String str, int i) {
        this.name = str;
        this.backgroundColor = i;
        this.side = cellActionSide;
    }

    public String toString() {
        return "{side=" + this.side.name() + ", name=" + this.name + ", color=" + this.backgroundColor + "}";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            CellActionInfo cellActionInfo = (CellActionInfo) obj;
            if (this.backgroundColor == cellActionInfo.backgroundColor && this.name.equals(cellActionInfo.name) && this.side == cellActionInfo.side) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.name, Integer.valueOf(this.backgroundColor), this.side);
    }
}
