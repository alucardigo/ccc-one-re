package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockHomeCardModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockInitialModels;", "", "timeClockHomeCardModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;", "timeClockHomeCardContentModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "timecard", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;)V", "getTimeClockHomeCardModel", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;", "getTimeClockHomeCardContentModel", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "getTimecard", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockInitialModels {
    private final ITimeClockContentBaseModel timeClockHomeCardContentModel;
    private final TimeClockHomeCardModel timeClockHomeCardModel;
    private final TimecardResponse timecard;

    public TimeClockInitialModels(TimeClockHomeCardModel timeClockHomeCardModel, ITimeClockContentBaseModel timeClockHomeCardContentModel, TimecardResponse timecardResponse) {
        Intrinsics.checkNotNullParameter(timeClockHomeCardModel, "timeClockHomeCardModel");
        Intrinsics.checkNotNullParameter(timeClockHomeCardContentModel, "timeClockHomeCardContentModel");
        this.timeClockHomeCardModel = timeClockHomeCardModel;
        this.timeClockHomeCardContentModel = timeClockHomeCardContentModel;
        this.timecard = timecardResponse;
    }

    public /* synthetic */ TimeClockInitialModels(TimeClockHomeCardModel timeClockHomeCardModel, ITimeClockContentBaseModel iTimeClockContentBaseModel, TimecardResponse timecardResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(timeClockHomeCardModel, iTimeClockContentBaseModel, (i & 4) != 0 ? null : timecardResponse);
    }

    public final TimeClockHomeCardModel getTimeClockHomeCardModel() {
        return this.timeClockHomeCardModel;
    }

    public final ITimeClockContentBaseModel getTimeClockHomeCardContentModel() {
        return this.timeClockHomeCardContentModel;
    }

    public final TimecardResponse getTimecard() {
        return this.timecard;
    }
}
