package com.cccis.cccone.app.ui;

import com.cccis.cccone.constants.EventNames;

/* JADX INFO: loaded from: classes6.dex */
public enum NavigationTarget {
    KPIs,
    FAST_ID,
    VIN_SCAN,
    SETTINGS,
    HOME,
    EDIT,
    DIAGNOSTICS,
    CARWISE,
    ACCOUNT,
    PAY,
    INVOICES,
    HELP,
    FEEDBACK,
    LEGAL,
    LOGOUT,
    ERROR_LOG;

    public String toAnalyticsEventName() {
        switch (this) {
            case KPIs:
                return EventNames.EVENT_NAME_MENU_KPIS_SELECTED;
            case FAST_ID:
            case FEEDBACK:
            default:
                return "";
            case VIN_SCAN:
                return EventNames.EVENT_NAME_QUICK_NAV_VIN_SCAN_SELECTED;
            case SETTINGS:
                return EventNames.EVENT_NAME_MENU_SETTINGS_SELECTED;
            case HOME:
                return EventNames.EVENT_NAME_MENU_HOME_SELECTED;
            case EDIT:
                return EventNames.EVENT_NAME_MENU_EDIT_SELECTED;
            case DIAGNOSTICS:
                return EventNames.EVENT_NAME_MENU_DIAGNOSTICS_SELECTED;
            case CARWISE:
                return EventNames.EVENT_NAME_MENU_CARWISE_SELECTED;
            case ACCOUNT:
                return EventNames.EVENT_NAME_MENU_MY_ACCOUNT_SELECTED;
            case PAY:
                return EventNames.EVENT_NAME_MENU_MY_PAY_SELECTED;
            case INVOICES:
                return EventNames.EVENT_NAME_MENU_INVOICES_SELECTED;
            case HELP:
                return EventNames.EVENT_NAME_MENU_HELP_SELECTED;
            case LEGAL:
                return EventNames.EVENT_NAME_MENU_LEGAL_SELECTED;
            case LOGOUT:
                return EventNames.EVENT_NAME_LOGOUT;
        }
    }
}
