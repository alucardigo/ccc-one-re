package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn;

import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TimeClockRepairOrderViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u0003J.\u0010\u001a\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00170\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "attachmentService", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;)V", "getAttachmentService", "()Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "id", "", "getId", "()J", "loadingCallback", "Lkotlin/Function1;", "", "", "toggleSelection", "update", "loadImage", "onSuccess", "onError", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/ImageLoadState$ImageLoadStateErrorReason;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockRepairOrderViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<TimeClockRepairOrderModel> _model;
    private final IAttachmentService attachmentService;
    private Function1<? super byte[], Unit> loadingCallback;
    private final StateFlow<TimeClockRepairOrderModel> model;

    public TimeClockRepairOrderViewModel(TimeClockRepairOrderModel initialState, IAttachmentService attachmentService) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        this.attachmentService = attachmentService;
        MutableStateFlow<TimeClockRepairOrderModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final IAttachmentService getAttachmentService() {
        return this.attachmentService;
    }

    public final StateFlow<TimeClockRepairOrderModel> getModel() {
        return this.model;
    }

    public final long getId() {
        return this._model.getValue().getId();
    }

    public final void toggleSelection() {
        MutableStateFlow<TimeClockRepairOrderModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TimeClockRepairOrderModel.copy$default(mutableStateFlow.getValue(), null, !this._model.getValue().isSelected(), null, null, false, null, null, null, 253, null));
    }

    public final void update(TimeClockRepairOrderModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this._model.setValue(model);
    }

    public final void loadImage(Function1<? super byte[], Unit> onSuccess, Function1<? super ImageLoadState.ImageLoadStateErrorReason, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        String primaryPhotoGuid = this._model.getValue().getPrimaryPhotoGuid();
        if (primaryPhotoGuid == null) {
            onError.invoke(ImageLoadState.ImageLoadStateErrorReason.NullGuid);
            return;
        }
        this.loadingCallback = onSuccess;
        if (Intrinsics.areEqual(this._model.getValue().getImageLoadState(), ImageLoadState.Loading.INSTANCE)) {
            return;
        }
        MutableStateFlow<TimeClockRepairOrderModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TimeClockRepairOrderModel.copy$default(mutableStateFlow.getValue(), null, false, ImageLoadState.Loading.INSTANCE, null, false, null, null, null, 251, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(primaryPhotoGuid, onError, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderViewModel$loadImage$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimeClockRepairOrderViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderViewModel$loadImage$1", f = "TimeClockRepairOrderViewModel.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, nl = {46}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<ImageLoadState.ImageLoadStateErrorReason, Unit> $onError;
        final /* synthetic */ String $primaryPhotoGuid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(String str, Function1<? super ImageLoadState.ImageLoadStateErrorReason, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$primaryPhotoGuid = str;
            this.$onError = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimeClockRepairOrderViewModel.this.new AnonymousClass1(this.$primaryPhotoGuid, this.$onError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = TimeClockRepairOrderViewModel.this.getAttachmentService().downloadImage(this.$primaryPhotoGuid, true, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                byte[] bArr = (byte[]) obj;
                TimeClockRepairOrderViewModel.this._model.setValue(TimeClockRepairOrderModel.copy$default((TimeClockRepairOrderModel) TimeClockRepairOrderViewModel.this._model.getValue(), null, false, ImageLoadState.Success.INSTANCE, null, false, null, null, null, 251, null));
                Function1 function1 = TimeClockRepairOrderViewModel.this.loadingCallback;
                if (function1 != null) {
                    function1.invoke(bArr);
                }
            } catch (Exception unused) {
                ImageLoadState.Error error = new ImageLoadState.Error(ImageLoadState.ImageLoadStateErrorReason.LoadFailed);
                TimeClockRepairOrderViewModel.this._model.setValue(TimeClockRepairOrderModel.copy$default((TimeClockRepairOrderModel) TimeClockRepairOrderViewModel.this._model.getValue(), null, false, error, null, false, null, null, null, 251, null));
                this.$onError.invoke(error.getReason());
            }
            return Unit.INSTANCE;
        }
    }
}
