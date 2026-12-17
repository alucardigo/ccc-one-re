package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: TimeClockErrorContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\tH\u0094@¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockErrorContentViewModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentViewModelBase;", "contentModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockErrorContentModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockErrorContentModel;)V", "getContentModel", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockErrorContentModel;", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockErrorContentViewModel extends TimeClockContentViewModelBase {
    private final TimeClockErrorContentModel contentModel;

    /* JADX WARN: Multi-variable type inference failed */
    public TimeClockErrorContentViewModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ TimeClockErrorContentViewModel(TimeClockErrorContentModel timeClockErrorContentModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TimeClockErrorContentModel(Uuid.INSTANCE.random().toString(), null, null, null, null, null, 62, null) : timeClockErrorContentModel);
    }

    public final TimeClockErrorContentModel getContentModel() {
        return this.contentModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeClockErrorContentViewModel(TimeClockErrorContentModel contentModel) {
        super(contentModel, new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockErrorContentViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockErrorContentViewModel._init_$lambda$0((ITimeClockContentBaseModel) obj);
            }
        });
        Intrinsics.checkNotNullParameter(contentModel, "contentModel");
        this.contentModel = contentModel;
    }

    static final Unit _init_$lambda$0(ITimeClockContentBaseModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase, com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected Object onActivated(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
