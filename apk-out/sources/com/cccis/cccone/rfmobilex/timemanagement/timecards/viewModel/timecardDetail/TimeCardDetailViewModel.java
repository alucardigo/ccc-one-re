package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.PastTimeCardWithinWindowException;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModelFactory;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockInitialModels;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.uuid.Uuid;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TimeCardDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\rJ\u0016\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\r¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailModel;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "id", "", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "onTimeClockContentViewModelUpdated", "", "addPunchItem", "punchItem", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "onClockOut", "dateTimeString", "onTimeCardDateChanged", "date", "Lkotlinx/datetime/LocalDateTime;", "(Lkotlinx/datetime/LocalDateTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeCardDetailViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<TimeCardDetailModel> _model;
    private final String id;
    private final StateFlow<TimeCardDetailModel> model;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailViewModel$onTimeCardDateChanged$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimeCardDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailViewModel", f = "TimeCardDetailViewModel.kt", i = {0, 0, 0}, l = {90}, m = "onTimeCardDateChanged", n = {"date", "updatedCalendarItems", "selectedItem"}, nl = {92}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TimeCardDetailViewModel.this.onTimeCardDateChanged(null, this);
        }
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public TimeCardDetailViewModel(TimeCardDetailModel initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        MutableStateFlow<TimeCardDetailModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        this.id = Uuid.INSTANCE.random().toString();
    }

    public final StateFlow<TimeCardDetailModel> getModel() {
        return this.model;
    }

    public final String getId() {
        return this.id;
    }

    public final void onTimeClockContentViewModelUpdated() {
        Scope rootScope;
        TimeCardDetailViewModel timeCardDetailViewModel = this;
        if (timeCardDetailViewModel instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) timeCardDetailViewModel).getScope();
        } else {
            rootScope = timeCardDetailViewModel.getKoin().getScopeRegistry().getRootScope();
        }
        this._model.setValue(TimeCardDetailUtil.INSTANCE.buildDetailModel(((TimeClockHomeCardViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(TimeClockHomeCardViewModel.class), null, null)).getModel().getValue()));
    }

    public final void addPunchItem(PunchTypeItem punchItem) {
        Object next;
        Intrinsics.checkNotNullParameter(punchItem, "punchItem");
        Iterator<T> it = this.model.getValue().getPunchItems().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((PunchTypeItem) next).getPunchId(), punchItem.getPunchId()));
        if (next != null) {
            return;
        }
        TimeCardDetailModel timeCardDetailModelCopy$default = TimeCardDetailModel.copy$default(this.model.getValue(), null, CollectionsKt.plus((Collection<? extends PunchTypeItem>) this.model.getValue().getPunchItems(), punchItem), null, null, null, null, null, null, null, TypedValues.PositionType.TYPE_TRANSITION_EASING, null);
        this._model.setValue(TimeCardDetailModel.copy$default(timeCardDetailModelCopy$default, null, null, null, null, null, null, TimeCardDetailUtil.INSTANCE.buildPunchHistoryItems(timeCardDetailModelCopy$default.getPunchItems(), timeCardDetailModelCopy$default.getClockOutDateTime(), timeCardDetailModelCopy$default.getTimecardAlerts()), null, null, 447, null));
    }

    public final void onClockOut(String dateTimeString) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(dateTimeString, "dateTimeString");
        List<PunchTypeItem> punchItems = this.model.getValue().getPunchItems();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(punchItems, 10));
        for (Iterator it = punchItems.iterator(); it.hasNext(); it = it) {
            PunchTypeItem punchTypeItemCopy$default = (PunchTypeItem) it.next();
            if (punchTypeItemCopy$default.isActive()) {
                arrayList = arrayList2;
                punchTypeItemCopy$default = PunchTypeItem.copy$default(punchTypeItemCopy$default, null, null, null, null, null, null, null, null, null, false, false, false, false, null, null, null, dateTimeString, null, 194559, null);
            } else {
                arrayList = arrayList2;
            }
            arrayList.add(punchTypeItemCopy$default);
            arrayList2 = arrayList;
        }
        TimeCardDetailModel timeCardDetailModelCopy$default = TimeCardDetailModel.copy$default(this.model.getValue(), null, arrayList2, null, dateTimeString, null, null, null, null, null, TypedValues.PositionType.TYPE_TRANSITION_EASING, null);
        this._model.setValue(TimeCardDetailModel.copy$default(timeCardDetailModelCopy$default, null, null, null, null, null, null, TimeCardDetailUtil.INSTANCE.buildPunchHistoryItems(timeCardDetailModelCopy$default.getPunchItems(), timeCardDetailModelCopy$default.getClockOutDateTime(), timeCardDetailModelCopy$default.getTimecardAlerts()), null, null, 447, null));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x012b A[Catch: all -> 0x019e, PastTimeCardWithinWindowException -> 0x01a4, TryCatch #5 {PastTimeCardWithinWindowException -> 0x01a4, all -> 0x019e, blocks: (B:44:0x0123, B:46:0x012b, B:49:0x0173, B:48:0x013f), top: B:64:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x013f A[Catch: all -> 0x019e, PastTimeCardWithinWindowException -> 0x01a4, TryCatch #5 {PastTimeCardWithinWindowException -> 0x01a4, all -> 0x019e, blocks: (B:44:0x0123, B:46:0x012b, B:49:0x0173, B:48:0x013f), top: B:64:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object onTimeCardDateChanged(LocalDateTime localDateTime, Continuation<? super Unit> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        Object obj;
        Object next;
        LocalDateTime localDateTime2;
        ArrayList arrayListBuildCalendarItems;
        Throwable th;
        TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem;
        List<TimeCardDetailCalendarDateItem> list;
        TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem2;
        List<TimeCardDetailCalendarDateItem> list2;
        TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem3;
        TimeClockInitialModels timeClockInitialModels;
        TimecardResponse timecard;
        TimeCardDetailModel timeCardDetailModel;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object timeCardModelsForHistoricalDate = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem4 = (TimeCardDetailCalendarDateItem) anonymousClass1.L$2;
            List<TimeCardDetailCalendarDateItem> list3 = (List) anonymousClass1.L$1;
            try {
                ResultKt.throwOnFailure(timeCardModelsForHistoricalDate);
                timeCardDetailCalendarDateItem3 = timeCardDetailCalendarDateItem4;
                arrayListBuildCalendarItems = list3;
                try {
                    timeClockInitialModels = (TimeClockInitialModels) timeCardModelsForHistoricalDate;
                    timecard = timeClockInitialModels.getTimecard();
                    if (timecard == null) {
                        timeCardDetailModel = new TimeCardDetailModel((Long) null, CollectionsKt.emptyList(), (String) null, (String) null, arrayListBuildCalendarItems, timeCardDetailCalendarDateItem3, (List) null, (List) null, (Throwable) null, 448, (DefaultConstructorMarker) null);
                    } else {
                        timeCardDetailModel = new TimeCardDetailModel(Boxing.boxLong(timecard.getTimecardId()), timeClockInitialModels.getTimeClockHomeCardModel().getPunchItems(), timeClockInitialModels.getTimeClockHomeCardModel().getClockInDateTime(), timeClockInitialModels.getTimeClockHomeCardModel().getClockOutDateTime(), arrayListBuildCalendarItems, timeCardDetailCalendarDateItem3, (List) null, timecard.getAlerts(), (Throwable) null, PaddleTextPredictor.INPUT_WIDTH, (DefaultConstructorMarker) null);
                    }
                    TimeCardDetailModel timeCardDetailModel2 = timeCardDetailModel;
                    this._model.setValue(TimeCardDetailModel.copy$default(timeCardDetailModel2, null, null, null, null, null, null, TimeCardDetailUtil.INSTANCE.buildPunchHistoryItems(timeCardDetailModel2.getPunchItems(), timeCardDetailModel2.getClockOutDateTime(), timeCardDetailModel2.getTimecardAlerts()), null, null, 447, null));
                } catch (PastTimeCardWithinWindowException unused) {
                    list2 = arrayListBuildCalendarItems;
                    timeCardDetailCalendarDateItem2 = timeCardDetailCalendarDateItem3;
                    this._model.setValue(TimeCardDetailModel.copy$default(new TimeCardDetailModel((Long) null, CollectionsKt.emptyList(), (String) null, (String) null, list2, timeCardDetailCalendarDateItem2, (List) null, (List) null, (Throwable) null, 192, (DefaultConstructorMarker) null), null, null, null, null, null, null, CollectionsKt.emptyList(), null, null, 447, null));
                } catch (Throwable th2) {
                    th = th2;
                    list = arrayListBuildCalendarItems;
                    timeCardDetailCalendarDateItem = timeCardDetailCalendarDateItem3;
                    TimeCardDetailModel timeCardDetailModel3 = new TimeCardDetailModel((Long) null, CollectionsKt.emptyList(), (String) null, (String) null, list, timeCardDetailCalendarDateItem, (List) null, (List) null, th, 192, (DefaultConstructorMarker) null);
                    this._model.setValue(TimeCardDetailModel.copy$default(timeCardDetailModel3, null, null, null, null, null, null, TimeCardDetailUtil.INSTANCE.buildPunchHistoryItems(timeCardDetailModel3.getPunchItems(), timeCardDetailModel3.getClockOutDateTime(), CollectionsKt.emptyList()), null, null, 447, null));
                    throw th;
                }
            } catch (PastTimeCardWithinWindowException unused2) {
                timeCardDetailCalendarDateItem2 = timeCardDetailCalendarDateItem4;
                list2 = list3;
                this._model.setValue(TimeCardDetailModel.copy$default(new TimeCardDetailModel((Long) null, CollectionsKt.emptyList(), (String) null, (String) null, list2, timeCardDetailCalendarDateItem2, (List) null, (List) null, (Throwable) null, 192, (DefaultConstructorMarker) null), null, null, null, null, null, null, CollectionsKt.emptyList(), null, null, 447, null));
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                timeCardDetailCalendarDateItem = timeCardDetailCalendarDateItem4;
                list = list3;
                TimeCardDetailModel timeCardDetailModel4 = new TimeCardDetailModel((Long) null, CollectionsKt.emptyList(), (String) null, (String) null, list, timeCardDetailCalendarDateItem, (List) null, (List) null, th, 192, (DefaultConstructorMarker) null);
                this._model.setValue(TimeCardDetailModel.copy$default(timeCardDetailModel4, null, null, null, null, null, null, TimeCardDetailUtil.INSTANCE.buildPunchHistoryItems(timeCardDetailModel4.getPunchItems(), timeCardDetailModel4.getClockOutDateTime(), CollectionsKt.emptyList()), null, null, 447, null));
                throw th;
            }
        } else {
            ResultKt.throwOnFailure(timeCardModelsForHistoricalDate);
            Iterator<T> it = this.model.getValue().getCalendarDateItems().iterator();
            do {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((TimeCardDetailCalendarDateItem) next).getDate().getDate(), localDateTime.getDate()));
            if (next == null) {
                localDateTime2 = localDateTime;
                arrayListBuildCalendarItems = TimeCardDetailUtil.INSTANCE.buildCalendarItems(localDateTime2);
            } else {
                localDateTime2 = localDateTime;
                List<TimeCardDetailCalendarDateItem> calendarDateItems = this._model.getValue().getCalendarDateItems();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(calendarDateItems, 10));
                for (TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem5 : calendarDateItems) {
                    arrayList.add(TimeCardDetailCalendarDateItem.copy$default(timeCardDetailCalendarDateItem5, null, null, null, null, Intrinsics.areEqual(timeCardDetailCalendarDateItem5.getDate().getDate(), localDateTime2.getDate()), 15, null));
                }
                arrayListBuildCalendarItems = arrayList;
            }
            for (Object obj2 : arrayListBuildCalendarItems) {
                if (((TimeCardDetailCalendarDateItem) obj2).isSelected()) {
                    obj = obj2;
                    break;
                }
            }
            TimeCardDetailCalendarDateItem timeCardDetailCalendarDateItem6 = (TimeCardDetailCalendarDateItem) obj;
            try {
                TimeClockHomeCardModelFactory timeClockHomeCardModelFactory = new TimeClockHomeCardModelFactory();
                String string = LocalDateTime_ExtKt.toUtc(localDateTime2).toString();
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(localDateTime2);
                anonymousClass1.L$1 = arrayListBuildCalendarItems;
                anonymousClass1.L$2 = timeCardDetailCalendarDateItem6;
                anonymousClass1.label = 1;
                timeCardModelsForHistoricalDate = timeClockHomeCardModelFactory.getTimeCardModelsForHistoricalDate(string, anonymousClass1);
                if (timeCardModelsForHistoricalDate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                timeCardDetailCalendarDateItem3 = timeCardDetailCalendarDateItem6;
                timeClockInitialModels = (TimeClockInitialModels) timeCardModelsForHistoricalDate;
                timecard = timeClockInitialModels.getTimecard();
                if (timecard == null) {
                    timeCardDetailModel = new TimeCardDetailModel((Long) null, CollectionsKt.emptyList(), (String) null, (String) null, arrayListBuildCalendarItems, timeCardDetailCalendarDateItem3, (List) null, (List) null, (Throwable) null, 448, (DefaultConstructorMarker) null);
                } else {
                    timeCardDetailModel = new TimeCardDetailModel(Boxing.boxLong(timecard.getTimecardId()), timeClockInitialModels.getTimeClockHomeCardModel().getPunchItems(), timeClockInitialModels.getTimeClockHomeCardModel().getClockInDateTime(), timeClockInitialModels.getTimeClockHomeCardModel().getClockOutDateTime(), arrayListBuildCalendarItems, timeCardDetailCalendarDateItem3, (List) null, timecard.getAlerts(), (Throwable) null, PaddleTextPredictor.INPUT_WIDTH, (DefaultConstructorMarker) null);
                }
                TimeCardDetailModel timeCardDetailModel5 = timeCardDetailModel;
                this._model.setValue(TimeCardDetailModel.copy$default(timeCardDetailModel5, null, null, null, null, null, null, TimeCardDetailUtil.INSTANCE.buildPunchHistoryItems(timeCardDetailModel5.getPunchItems(), timeCardDetailModel5.getClockOutDateTime(), timeCardDetailModel5.getTimecardAlerts()), null, null, 447, null));
            } catch (PastTimeCardWithinWindowException unused3) {
                timeCardDetailCalendarDateItem2 = timeCardDetailCalendarDateItem6;
                list2 = arrayListBuildCalendarItems;
                this._model.setValue(TimeCardDetailModel.copy$default(new TimeCardDetailModel((Long) null, CollectionsKt.emptyList(), (String) null, (String) null, list2, timeCardDetailCalendarDateItem2, (List) null, (List) null, (Throwable) null, 192, (DefaultConstructorMarker) null), null, null, null, null, null, null, CollectionsKt.emptyList(), null, null, 447, null));
                return Unit.INSTANCE;
            } catch (Throwable th4) {
                th = th4;
                timeCardDetailCalendarDateItem = timeCardDetailCalendarDateItem6;
                list = arrayListBuildCalendarItems;
                TimeCardDetailModel timeCardDetailModel6 = new TimeCardDetailModel((Long) null, CollectionsKt.emptyList(), (String) null, (String) null, list, timeCardDetailCalendarDateItem, (List) null, (List) null, th, 192, (DefaultConstructorMarker) null);
                this._model.setValue(TimeCardDetailModel.copy$default(timeCardDetailModel6, null, null, null, null, null, null, TimeCardDetailUtil.INSTANCE.buildPunchHistoryItems(timeCardDetailModel6.getPunchItems(), timeCardDetailModel6.getClockOutDateTime(), CollectionsKt.emptyList()), null, null, 447, null));
                throw th;
            }
        }
        return Unit.INSTANCE;
    }
}
