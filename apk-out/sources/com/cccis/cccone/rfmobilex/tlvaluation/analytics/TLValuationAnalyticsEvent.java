package com.cccis.cccone.rfmobilex.tlvaluation.analytics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: TLValuationAnalyticsEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/analytics/TLValuationAnalyticsEvent;", "", "action", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAction", "()Ljava/lang/String;", "LAUNCH", "LAUNCHED", "ERROR_LAUNCH", "ERROR_LAUNCH_LOCK", "INSURANCE", "DETAILS", "NO_DETAIL_IDS", "CONDITIONS", "REFURBS", "SUBMIT", "ERROR_SUBMIT", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum TLValuationAnalyticsEvent {
    LAUNCH("tlv_launch"),
    LAUNCHED("tlv_launched"),
    ERROR_LAUNCH("tlv_error_launch"),
    ERROR_LAUNCH_LOCK("tlv_error_launch_lock"),
    INSURANCE("tlv_insurance"),
    DETAILS("tlv_details"),
    NO_DETAIL_IDS("tlv_details_noIDs"),
    CONDITIONS("tlv_conditions"),
    REFURBS("tlv_refurbs"),
    SUBMIT("tlv_submit"),
    ERROR_SUBMIT("tlv_error_submit");

    public static final String CATEGORY = "Workfile";
    private final String action;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<TLValuationAnalyticsEvent> getEntries() {
        return $ENTRIES;
    }

    TLValuationAnalyticsEvent(String str) {
        this.action = str;
    }

    public final String getAction() {
        return this.action;
    }
}
