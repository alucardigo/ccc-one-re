package com.cccis.cccone.views.workFile.common.photoViewer;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WorkfilePhotoView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewKt$WorkfilePhotoView$1$1", f = "WorkfilePhotoView.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {69, 72}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-WorkfilePhotoViewKt$WorkfilePhotoView$1$1$1", "$this$LaunchedEffect", "bytes", "it", "$i$a$-onSuccess-WorkfilePhotoViewKt$WorkfilePhotoView$1$1$2", "$i$a$-let-WorkfilePhotoViewKt$WorkfilePhotoView$1$1$2$1"}, nl = {68, 78}, s = {"L$0", "L$1", "I$0", "L$0", "L$7", "L$8", "I$0", "I$1"}, v = 2)
final class WorkfilePhotoViewKt$WorkfilePhotoView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $bitmap$delegate;
    final /* synthetic */ Bitmap $cachedBitmap;
    final /* synthetic */ String $guid;
    final /* synthetic */ MutableState<Boolean> $hasFailed$delegate;
    final /* synthetic */ MutableState<Boolean> $isLoading$delegate;
    final /* synthetic */ Function2<String, Bitmap, Unit> $onBitmapLoaded;
    final /* synthetic */ SharedWorkfilePhotoViewerViewModel $photoLoader;
    final /* synthetic */ int $targetHeightPx;
    final /* synthetic */ int $targetWidthPx;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorkfilePhotoViewKt$WorkfilePhotoView$1$1(Bitmap bitmap, String str, MutableState<Bitmap> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, Function2<? super String, ? super Bitmap, Unit> function2, int i, int i2, Continuation<? super WorkfilePhotoViewKt$WorkfilePhotoView$1$1> continuation) {
        super(2, continuation);
        this.$cachedBitmap = bitmap;
        this.$guid = str;
        this.$bitmap$delegate = mutableState;
        this.$hasFailed$delegate = mutableState2;
        this.$isLoading$delegate = mutableState3;
        this.$photoLoader = sharedWorkfilePhotoViewerViewModel;
        this.$onBitmapLoaded = function2;
        this.$targetWidthPx = i;
        this.$targetHeightPx = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WorkfilePhotoViewKt$WorkfilePhotoView$1$1 workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(this.$cachedBitmap, this.$guid, this.$bitmap$delegate, this.$hasFailed$delegate, this.$isLoading$delegate, this.$photoLoader, this.$onBitmapLoaded, this.$targetWidthPx, this.$targetHeightPx, continuation);
        workfilePhotoViewKt$WorkfilePhotoView$1$1.L$0 = obj;
        return workfilePhotoViewKt$WorkfilePhotoView$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfilePhotoViewKt$WorkfilePhotoView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x013a  */
    /* JADX WARN: Code duplicated, block: B:52:0x013c  */
    /* JADX WARN: Code duplicated, block: B:56:0x014d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM12054constructorimpl;
        Object obj2;
        String str;
        Function2<String, Bitmap, Unit> function2;
        MutableState<Bitmap> mutableState;
        MutableState<Boolean> mutableState2;
        MutableState<Boolean> mutableState3;
        MutableState<Bitmap> mutableState4;
        Object objWithContext;
        Function2<String, Bitmap, Unit> function3;
        MutableState<Bitmap> mutableState5;
        MutableState<Boolean> mutableState6;
        MutableState<Boolean> mutableState7;
        MutableState<Boolean> mutableState8;
        boolean z;
        Object objDownloadPhoto;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Bitmap bitmap = null;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objDownloadPhoto = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutableState5 = (MutableState) this.L$9;
                    MutableState<Boolean> mutableState9 = (MutableState) this.L$6;
                    mutableState6 = (MutableState) this.L$5;
                    mutableState4 = (MutableState) this.L$4;
                    function3 = (Function2) this.L$3;
                    str = (String) this.L$2;
                    obj2 = this.L$1;
                    ResultKt.throwOnFailure(obj);
                    mutableState3 = mutableState9;
                    objWithContext = obj;
                }
                mutableState = mutableState5;
                mutableState2 = mutableState6;
                function2 = function3;
                bitmap = (Bitmap) objWithContext;
                mutableState.setValue(bitmap);
                if (str != null && WorkfilePhotoViewKt.WorkfilePhotoView$lambda$7(mutableState4) != null && function2 != null) {
                    Bitmap bitmapWorkfilePhotoView$lambda$7 = WorkfilePhotoViewKt.WorkfilePhotoView$lambda$7(mutableState4);
                    Intrinsics.checkNotNull(bitmapWorkfilePhotoView$lambda$7);
                    function2.invoke(str, bitmapWorkfilePhotoView$lambda$7);
                }
                if (WorkfilePhotoViewKt.WorkfilePhotoView$lambda$7(mutableState4) == null) {
                    z = true;
                } else {
                    z = false;
                }
                WorkfilePhotoViewKt.WorkfilePhotoView$lambda$5(mutableState2, z);
                WorkfilePhotoViewKt.WorkfilePhotoView$lambda$2(mutableState3, false);
                mutableState7 = this.$hasFailed$delegate;
                mutableState8 = this.$isLoading$delegate;
                if (Result.m12057exceptionOrNullimpl(obj2) != null) {
                    WorkfilePhotoViewKt.WorkfilePhotoView$lambda$5(mutableState7, true);
                    WorkfilePhotoViewKt.WorkfilePhotoView$lambda$2(mutableState8, false);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap2 = this.$cachedBitmap;
            MutableState<Bitmap> mutableState10 = this.$bitmap$delegate;
            if (bitmap2 != null) {
                mutableState10.setValue(bitmap2);
                WorkfilePhotoViewKt.WorkfilePhotoView$lambda$5(this.$hasFailed$delegate, false);
                WorkfilePhotoViewKt.WorkfilePhotoView$lambda$2(this.$isLoading$delegate, false);
                return Unit.INSTANCE;
            }
            mutableState10.setValue(null);
            WorkfilePhotoViewKt.WorkfilePhotoView$lambda$5(this.$hasFailed$delegate, false);
            WorkfilePhotoViewKt.WorkfilePhotoView$lambda$2(this.$isLoading$delegate, this.$guid != null);
            String str2 = this.$guid;
            if (str2 == null) {
                WorkfilePhotoViewKt.WorkfilePhotoView$lambda$2(this.$isLoading$delegate, false);
                return Unit.INSTANCE;
            }
            SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel = this.$photoLoader;
            Result.Companion companion = Result.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.I$0 = 0;
            this.label = 1;
            objDownloadPhoto = sharedWorkfilePhotoViewerViewModel.downloadPhoto(str2, this);
            if (objDownloadPhoto == coroutine_suspended) {
            }
            return coroutine_suspended;
            objM12054constructorimpl = Result.m12054constructorimpl((byte[]) objDownloadPhoto);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        obj2 = objM12054constructorimpl;
        str = this.$guid;
        function2 = this.$onBitmapLoaded;
        int i2 = this.$targetWidthPx;
        int i3 = this.$targetHeightPx;
        mutableState = this.$bitmap$delegate;
        mutableState2 = this.$hasFailed$delegate;
        mutableState3 = this.$isLoading$delegate;
        if (Result.m12061isSuccessimpl(obj2)) {
            byte[] bArr = (byte[]) obj2;
            if (bArr != null) {
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                WorkfilePhotoViewKt$WorkfilePhotoView$1$1$2$1$1 workfilePhotoViewKt$WorkfilePhotoView$1$1$2$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1$2$1$1(bArr, i2, i3, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = obj2;
                this.L$2 = str;
                this.L$3 = function2;
                this.L$4 = mutableState;
                this.L$5 = mutableState2;
                this.L$6 = mutableState3;
                this.L$7 = SpillingKt.nullOutSpilledVariable(bArr);
                this.L$8 = SpillingKt.nullOutSpilledVariable(bArr);
                this.L$9 = mutableState;
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 2;
                objWithContext = BuildersKt.withContext(coroutineDispatcher, workfilePhotoViewKt$WorkfilePhotoView$1$1$2$1$1, this);
                if (objWithContext != coroutine_suspended) {
                    function3 = function2;
                    mutableState5 = mutableState;
                    mutableState4 = mutableState5;
                    mutableState6 = mutableState2;
                    mutableState = mutableState5;
                    mutableState2 = mutableState6;
                    function2 = function3;
                    bitmap = (Bitmap) objWithContext;
                }
                return coroutine_suspended;
            }
            mutableState4 = mutableState;
            mutableState.setValue(bitmap);
            if (str != null) {
                Bitmap bitmapWorkfilePhotoView$lambda$8 = WorkfilePhotoViewKt.WorkfilePhotoView$lambda$7(mutableState4);
                Intrinsics.checkNotNull(bitmapWorkfilePhotoView$lambda$8);
                function2.invoke(str, bitmapWorkfilePhotoView$lambda$8);
            }
            if (WorkfilePhotoViewKt.WorkfilePhotoView$lambda$7(mutableState4) == null) {
                z = true;
            } else {
                z = false;
            }
            WorkfilePhotoViewKt.WorkfilePhotoView$lambda$5(mutableState2, z);
            WorkfilePhotoViewKt.WorkfilePhotoView$lambda$2(mutableState3, false);
        }
        mutableState7 = this.$hasFailed$delegate;
        mutableState8 = this.$isLoading$delegate;
        if (Result.m12057exceptionOrNullimpl(obj2) != null) {
            WorkfilePhotoViewKt.WorkfilePhotoView$lambda$5(mutableState7, true);
            WorkfilePhotoViewKt.WorkfilePhotoView$lambda$2(mutableState8, false);
        }
        return Unit.INSTANCE;
    }
}
