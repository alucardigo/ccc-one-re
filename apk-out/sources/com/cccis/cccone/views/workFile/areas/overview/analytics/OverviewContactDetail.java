package com.cccis.cccone.views.workFile.areas.overview.analytics;

import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/analytics/OverviewContactDetail;", "Lcom/cccis/cccone/views/workFile/areas/overview/analytics/OverviewEvent;", "contactLabel", "", "<init>", "(Ljava/lang/String;)V", "getContactLabel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OverviewContactDetail extends OverviewEvent {
    public static final int $stable = 8;
    private final String contactLabel;

    public static /* synthetic */ OverviewContactDetail copy$default(OverviewContactDetail overviewContactDetail, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = overviewContactDetail.contactLabel;
        }
        return overviewContactDetail.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContactLabel() {
        return this.contactLabel;
    }

    public final OverviewContactDetail copy(String contactLabel) {
        Intrinsics.checkNotNullParameter(contactLabel, "contactLabel");
        return new OverviewContactDetail(contactLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OverviewContactDetail) && Intrinsics.areEqual(this.contactLabel, ((OverviewContactDetail) other).contactLabel);
    }

    public int hashCode() {
        return this.contactLabel.hashCode();
    }

    public String toString() {
        return "OverviewContactDetail(contactLabel=" + this.contactLabel + ")";
    }

    public final String getContactLabel() {
        return this.contactLabel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverviewContactDetail(String contactLabel) {
        super(EventNames.EVENT_NAME_CONTACT_VIEWED, contactLabel, null);
        Intrinsics.checkNotNullParameter(contactLabel, "contactLabel");
        this.contactLabel = contactLabel;
    }
}
