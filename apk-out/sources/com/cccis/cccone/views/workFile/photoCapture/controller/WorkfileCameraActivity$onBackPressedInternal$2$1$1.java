package com.cccis.cccone.views.workFile.photoCapture.controller;

import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.framework.core.android.objectModel.IDisposable;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: WorkfileCameraActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity$onBackPressedInternal$2$1$1", f = "WorkfileCameraActivity.kt", i = {0, 0, 0, 0, 0, 0}, l = {124}, m = "invokeSuspend", n = {"$this$applyUsing$iv", "disposable$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$applyUsing", "$i$f$usingThis", "$i$a$-applyUsing-WorkfileCameraActivity$onBackPressedInternal$2$1$1$1"}, nl = {125}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2"}, v = 2)
final class WorkfileCameraActivity$onBackPressedInternal$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Deferred<?>> $pendingSaveItems;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WorkfileCameraActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileCameraActivity$onBackPressedInternal$2$1$1(WorkfileCameraActivity workfileCameraActivity, List<Deferred<?>> list, Continuation<? super WorkfileCameraActivity$onBackPressedInternal$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = workfileCameraActivity;
        this.$pendingSaveItems = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileCameraActivity$onBackPressedInternal$2$1$1(this.this$0, this.$pendingSaveItems, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileCameraActivity$onBackPressedInternal$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LoadingViewController loadingViewController;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        try {
            if (r1 == 0) {
                ResultKt.throwOnFailure(obj);
                LoadingViewController loadingViewControllerCreate = LoadingViewController.INSTANCE.create(this.this$0, "Saving photos, please wait...");
                List<Deferred<?>> list = this.$pendingSaveItems;
                LoadingViewController loadingViewController2 = loadingViewControllerCreate;
                loadingViewController2.show();
                this.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewControllerCreate);
                this.L$1 = loadingViewControllerCreate;
                this.L$2 = loadingViewController2;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.label = 1;
                if (AwaitKt.awaitAll(list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                loadingViewController = loadingViewController2;
                r1 = loadingViewControllerCreate;
            } else {
                if (r1 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                loadingViewController = (LoadingViewController) this.L$2;
                IDisposable iDisposable = (IDisposable) this.L$1;
                ResultKt.throwOnFailure(obj);
                r1 = iDisposable;
            }
            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
            Unit unit = Unit.INSTANCE;
            r1.dispose();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            r1.dispose();
            throw th;
        }
    }
}
