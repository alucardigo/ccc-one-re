package com.cccis.cccone.views.home.home_main.quickSearch;

/* JADX INFO: loaded from: classes6.dex */
public enum QuickSearchType {
    ALL_WORKFILES,
    MY_WORKFILES,
    ARRIVED_TODAY,
    SCHEDULED_OUT_TODAY,
    ON_SITE;

    public enum SubType {
        SAVED_SEARCHES,
        QUICK_SEARCH_GENERIC
    }

    @Override // java.lang.Enum
    public String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "All Workfiles";
        }
        if (iOrdinal == 1) {
            return "My Workfiles";
        }
        if (iOrdinal == 2) {
            return "Vehicles In Today";
        }
        if (iOrdinal == 3) {
            return "Vehicles Out Today";
        }
        if (iOrdinal == 4) {
            return "Vehicles On Site";
        }
        return "";
    }

    public static QuickSearchType fromString(String str) {
        if (str == null) {
            return null;
        }
        str.hashCode();
        switch (str) {
            case "Vehicles On Site":
                return ON_SITE;
            case "All Workfiles":
                return ALL_WORKFILES;
            case "My Workfiles":
                return MY_WORKFILES;
            case "Vehicles Out Today":
                return SCHEDULED_OUT_TODAY;
            case "Vehicles In Today":
                return ARRIVED_TODAY;
            default:
                return null;
        }
    }
}
