package com.cccis.cccone.views.home.workfileSearch.domainObjects;

import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchType;

/* JADX INFO: loaded from: classes6.dex */
public enum OpenWorkfileSource {
    MyWorkfiles,
    VehiclesInToday,
    VehiclesOutToday,
    VehicleOnSite,
    AllWorkfiles,
    WorkfileSearch,
    RecentWorkfiles,
    WorkfileCreated,
    Appointment,
    MyTasks;

    @Override // java.lang.Enum
    public String toString() {
        switch (this) {
            case MyWorkfiles:
                return "My Workfiles";
            case VehiclesInToday:
                return "Vehicles In Today";
            case VehiclesOutToday:
                return "Vehicles Out Today";
            case VehicleOnSite:
                return "Vehicle On Site";
            case AllWorkfiles:
                return "All Workfiles";
            case WorkfileSearch:
                return "Workfile Search";
            case RecentWorkfiles:
                return "Recent Workfiles";
            case WorkfileCreated:
                return "Workfile Created";
            case Appointment:
                return "Appointment";
            case MyTasks:
                return "My Tasks";
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workfileSearch.domainObjects.OpenWorkfileSource$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$cccis$cccone$views$home$home_main$quickSearch$QuickSearchType;

        static {
            int[] iArr = new int[QuickSearchType.values().length];
            $SwitchMap$com$cccis$cccone$views$home$home_main$quickSearch$QuickSearchType = iArr;
            try {
                iArr[QuickSearchType.ALL_WORKFILES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$cccis$cccone$views$home$home_main$quickSearch$QuickSearchType[QuickSearchType.MY_WORKFILES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$cccis$cccone$views$home$home_main$quickSearch$QuickSearchType[QuickSearchType.ARRIVED_TODAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$cccis$cccone$views$home$home_main$quickSearch$QuickSearchType[QuickSearchType.SCHEDULED_OUT_TODAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$cccis$cccone$views$home$home_main$quickSearch$QuickSearchType[QuickSearchType.ON_SITE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static OpenWorkfileSource fromQuickSearchType(QuickSearchType quickSearchType) {
        int i = AnonymousClass1.$SwitchMap$com$cccis$cccone$views$home$home_main$quickSearch$QuickSearchType[quickSearchType.ordinal()];
        if (i == 1) {
            return AllWorkfiles;
        }
        if (i == 2) {
            return MyWorkfiles;
        }
        if (i == 3) {
            return VehiclesInToday;
        }
        if (i == 4) {
            return VehiclesOutToday;
        }
        if (i != 5) {
            return null;
        }
        return VehicleOnSite;
    }
}
