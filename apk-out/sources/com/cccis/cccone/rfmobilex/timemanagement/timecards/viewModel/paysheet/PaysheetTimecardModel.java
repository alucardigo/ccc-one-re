package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.paysheet;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: PaysheetTimecardModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JR\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetTimecardModel;", "", "timecardId", "", LinkHeader.Parameters.Title, "", "displayDate", "hoursRange", "totalHours", "", "timecardItems", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetPunchItem;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;)V", "getTimecardId", "()J", "getTitle", "()Ljava/lang/String;", "getDisplayDate", "getHoursRange", "getTotalHours", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTimecardItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetTimecardModel;", "equals", "", "other", "hashCode", "", "toString", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaysheetTimecardModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String displayDate;
    private final String hoursRange;
    private final long timecardId;
    private final List<PaysheetPunchItem> timecardItems;
    private final String title;
    private final Double totalHours;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaysheetTimecardModel copy$default(PaysheetTimecardModel paysheetTimecardModel, long j, String str, String str2, String str3, Double d, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = paysheetTimecardModel.timecardId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = paysheetTimecardModel.title;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = paysheetTimecardModel.displayDate;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = paysheetTimecardModel.hoursRange;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            d = paysheetTimecardModel.totalHours;
        }
        Double d2 = d;
        if ((i & 32) != 0) {
            list = paysheetTimecardModel.timecardItems;
        }
        return paysheetTimecardModel.copy(j2, str4, str5, str6, d2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimecardId() {
        return this.timecardId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayDate() {
        return this.displayDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHoursRange() {
        return this.hoursRange;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getTotalHours() {
        return this.totalHours;
    }

    public final List<PaysheetPunchItem> component6() {
        return this.timecardItems;
    }

    public final PaysheetTimecardModel copy(long timecardId, String title, String displayDate, String hoursRange, Double totalHours, List<PaysheetPunchItem> timecardItems) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(displayDate, "displayDate");
        Intrinsics.checkNotNullParameter(hoursRange, "hoursRange");
        Intrinsics.checkNotNullParameter(timecardItems, "timecardItems");
        return new PaysheetTimecardModel(timecardId, title, displayDate, hoursRange, totalHours, timecardItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaysheetTimecardModel)) {
            return false;
        }
        PaysheetTimecardModel paysheetTimecardModel = (PaysheetTimecardModel) other;
        return this.timecardId == paysheetTimecardModel.timecardId && Intrinsics.areEqual(this.title, paysheetTimecardModel.title) && Intrinsics.areEqual(this.displayDate, paysheetTimecardModel.displayDate) && Intrinsics.areEqual(this.hoursRange, paysheetTimecardModel.hoursRange) && Intrinsics.areEqual((Object) this.totalHours, (Object) paysheetTimecardModel.totalHours) && Intrinsics.areEqual(this.timecardItems, paysheetTimecardModel.timecardItems);
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.timecardId) * 31) + this.title.hashCode()) * 31) + this.displayDate.hashCode()) * 31) + this.hoursRange.hashCode()) * 31;
        Double d = this.totalHours;
        return ((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + this.timecardItems.hashCode();
    }

    public String toString() {
        return "PaysheetTimecardModel(timecardId=" + this.timecardId + ", title=" + this.title + ", displayDate=" + this.displayDate + ", hoursRange=" + this.hoursRange + ", totalHours=" + this.totalHours + ", timecardItems=" + this.timecardItems + ")";
    }

    public PaysheetTimecardModel(long j, String title, String displayDate, String hoursRange, Double d, List<PaysheetPunchItem> timecardItems) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(displayDate, "displayDate");
        Intrinsics.checkNotNullParameter(hoursRange, "hoursRange");
        Intrinsics.checkNotNullParameter(timecardItems, "timecardItems");
        this.timecardId = j;
        this.title = title;
        this.displayDate = displayDate;
        this.hoursRange = hoursRange;
        this.totalHours = d;
        this.timecardItems = timecardItems;
    }

    public final long getTimecardId() {
        return this.timecardId;
    }

    public /* synthetic */ PaysheetTimecardModel(long j, String str, String str2, String str3, Double d, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? "View Timecard" : str, str2, str3, d, list);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDisplayDate() {
        return this.displayDate;
    }

    public final String getHoursRange() {
        return this.hoursRange;
    }

    public final Double getTotalHours() {
        return this.totalHours;
    }

    public final List<PaysheetPunchItem> getTimecardItems() {
        return this.timecardItems;
    }

    /* JADX INFO: compiled from: PaysheetTimecardModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetTimecardModel$Companion;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "getModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/paysheet/PaysheetTimecardModel;", "timecardId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "response", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements KoinComponent {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // org.koin.core.component.KoinComponent
        public /* bridge */ Koin getKoin() {
            return super.getKoin();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object getModel(long j, Continuation<? super PaysheetTimecardModel> continuation) throws Exception {
            PaysheetTimecardModel$Companion$getModel$1 paysheetTimecardModel$Companion$getModel$1;
            Scope rootScope;
            Scope rootScope2;
            if (continuation instanceof PaysheetTimecardModel$Companion$getModel$1) {
                paysheetTimecardModel$Companion$getModel$1 = (PaysheetTimecardModel$Companion$getModel$1) continuation;
                if ((paysheetTimecardModel$Companion$getModel$1.label & Integer.MIN_VALUE) != 0) {
                    paysheetTimecardModel$Companion$getModel$1.label -= Integer.MIN_VALUE;
                } else {
                    paysheetTimecardModel$Companion$getModel$1 = new PaysheetTimecardModel$Companion$getModel$1(this, continuation);
                }
            } else {
                paysheetTimecardModel$Companion$getModel$1 = new PaysheetTimecardModel$Companion$getModel$1(this, continuation);
            }
            Object timeCard = paysheetTimecardModel$Companion$getModel$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = paysheetTimecardModel$Companion$getModel$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(timeCard);
                Companion companion = this;
                boolean z = companion instanceof KoinScopeComponent;
                if (z) {
                    rootScope = ((KoinScopeComponent) companion).getScope();
                } else {
                    rootScope = companion.getKoin().getScopeRegistry().getRootScope();
                }
                ITimeCardService iTimeCardService = (ITimeCardService) rootScope.get(Reflection.getOrCreateKotlinClass(ITimeCardService.class), null, null);
                if (z) {
                    rootScope2 = ((KoinScopeComponent) companion).getScope();
                } else {
                    rootScope2 = companion.getKoin().getScopeRegistry().getRootScope();
                }
                SharedAppViewModel sharedAppViewModel = (SharedAppViewModel) rootScope2.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null);
                int userId = (int) sharedAppViewModel.getUserId();
                paysheetTimecardModel$Companion$getModel$1.L$0 = SpillingKt.nullOutSpilledVariable(iTimeCardService);
                paysheetTimecardModel$Companion$getModel$1.L$1 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel);
                paysheetTimecardModel$Companion$getModel$1.J$0 = j;
                paysheetTimecardModel$Companion$getModel$1.label = 1;
                timeCard = iTimeCardService.getTimeCard(userId, j, paysheetTimecardModel$Companion$getModel$1);
                if (timeCard == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j2 = paysheetTimecardModel$Companion$getModel$1.J$0;
                ResultKt.throwOnFailure(timeCard);
            }
            return create((TimecardResponse) timeCard);
        }

        public final PaysheetTimecardModel create(TimecardResponse response) {
            String str;
            Intrinsics.checkNotNullParameter(response, "response");
            if (response.getClockOutDateTime() != null) {
                str = TimeClockUtil.INSTANCE.formatPunchHistoryTime(response.getClockInDateTime()) + " - " + TimeClockUtil.INSTANCE.formatPunchHistoryTime(response.getClockOutDateTime());
            } else {
                str = TimeClockUtil.INSTANCE.formatPunchHistoryTime(response.getClockInDateTime()) + " - --";
            }
            String str2 = str;
            long timecardId = response.getTimecardId();
            String paysheetTimeCardDisplayDate = TimeClockUtil.INSTANCE.formatPaysheetTimeCardDisplayDate(response.getClockInDateTime());
            Double totalHours = response.getTotalHours();
            List<TimecardPunch> timecardPunches = response.getTimecardPunches();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(timecardPunches, 10));
            Iterator<T> it = timecardPunches.iterator();
            while (it.hasNext()) {
                arrayList.add(PaysheetPunchItem.INSTANCE.create((TimecardPunch) it.next()));
            }
            return new PaysheetTimecardModel(timecardId, null, paysheetTimeCardDisplayDate, str2, totalHours, arrayList, 2, null);
        }
    }
}
