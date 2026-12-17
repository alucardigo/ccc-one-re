package com.cccis.framework.core.common.domainObjects;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class USState {
    public String abbrev;
    public String name;

    public static Map<String, String> getStateCodeToNameMap(List<USState> list) {
        HashMap map = new HashMap(list.size());
        for (USState uSState : list) {
            map.put(uSState.abbrev, uSState.name);
        }
        return map;
    }

    public String toString() {
        return "USState{name='" + this.name + "', abbrev='" + this.abbrev + "'}";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            USState uSState = (USState) obj;
            if (this.name.equals(uSState.name) && this.abbrev.equals(uSState.abbrev)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.name, this.abbrev);
    }
}
