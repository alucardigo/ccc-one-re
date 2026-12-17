package com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase;

import android.content.DialogInterface;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import com.cccis.cccone.app.error.Exception_ExtKt;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PaysheetRowActionsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$PaysheetRowActionsView$onNextAction$1", f = "PaysheetRowActionsView.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, nl = {103}, s = {}, v = 2)
final class PaysheetRowActionsViewKt$PaysheetRowActionsView$onNextAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $action;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ String $errorEventAction;
    final /* synthetic */ String $errorEventLabel;
    final /* synthetic */ String $errorMessage;
    final /* synthetic */ Ref.BooleanRef $isLaunching;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ PaysheetRowViewModelBase $model;
    final /* synthetic */ boolean $shouldRetry;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PaysheetRowActionsViewKt$PaysheetRowActionsView$onNextAction$1(Function1<? super Continuation<? super Unit>, ? extends Object> function1, LoadingViewController loadingViewController, PaysheetRowViewModelBase paysheetRowViewModelBase, String str, String str2, String str3, Ref.BooleanRef booleanRef, boolean z, CoroutineScope coroutineScope, Continuation<? super PaysheetRowActionsViewKt$PaysheetRowActionsView$onNextAction$1> continuation) {
        super(2, continuation);
        this.$action = function1;
        this.$loadingView = loadingViewController;
        this.$model = paysheetRowViewModelBase;
        this.$errorEventAction = str;
        this.$errorEventLabel = str2;
        this.$errorMessage = str3;
        this.$isLaunching = booleanRef;
        this.$shouldRetry = z;
        this.$coroutineScope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaysheetRowActionsViewKt$PaysheetRowActionsView$onNextAction$1(this.$action, this.$loadingView, this.$model, this.$errorEventAction, this.$errorEventLabel, this.$errorMessage, this.$isLaunching, this.$shouldRetry, this.$coroutineScope, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaysheetRowActionsViewKt$PaysheetRowActionsView$onNextAction$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.$action;
                this.label = 1;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            LoadingViewController.hide$default(this.$loadingView, false, null, 3, null);
            this.$model.trackLoadingErrorEvent(this.$errorEventAction, this.$errorEventLabel);
            boolean zIsTimeout = Exception_ExtKt.isTimeout(e);
            PaysheetRowViewModelBase paysheetRowViewModelBase = this.$model;
            if (zIsTimeout) {
                ApplicationDialog appDialog = paysheetRowViewModelBase.getAppDialog();
                String string = ErrorAlertType.InternetConnection.toString();
                final boolean z = this.$shouldRetry;
                final String str = this.$errorMessage;
                final String str2 = this.$errorEventAction;
                final Function1<Continuation<? super Unit>, Object> function2 = this.$action;
                final LoadingViewController loadingViewController = this.$loadingView;
                final Ref.BooleanRef booleanRef = this.$isLaunching;
                final CoroutineScope coroutineScope = this.$coroutineScope;
                final PaysheetRowViewModelBase paysheetRowViewModelBase2 = this.$model;
                appDialog.displayAlertBar("The request timed out", string, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$PaysheetRowActionsView$onNextAction$1$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        PaysheetRowActionsViewKt$PaysheetRowActionsView$onNextAction$1.invokeSuspend$lambda$0(z, str, str2, function2, loadingViewController, booleanRef, coroutineScope, paysheetRowViewModelBase2, dialogInterface);
                    }
                });
            } else {
                final String str3 = this.$errorMessage;
                final boolean z2 = this.$shouldRetry;
                final String str4 = this.$errorEventAction;
                final Function1<Continuation<? super Unit>, Object> function3 = this.$action;
                final LoadingViewController loadingViewController2 = this.$loadingView;
                final Ref.BooleanRef booleanRef2 = this.$isLaunching;
                final CoroutineScope coroutineScope2 = this.$coroutineScope;
                final PaysheetRowViewModelBase paysheetRowViewModelBase3 = this.$model;
                paysheetRowViewModelBase.getAppDialog().displayError(e, str3, null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase.PaysheetRowActionsViewKt$PaysheetRowActionsView$onNextAction$1$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        PaysheetRowActionsViewKt$PaysheetRowActionsView$onNextAction$1.invokeSuspend$lambda$1(e, z2, str3, str4, function3, loadingViewController2, booleanRef2, coroutineScope2, paysheetRowViewModelBase3, dialogInterface);
                    }
                });
            }
        } finally {
            LoadingViewController.hide$default(this.$loadingView, false, null, 3, null);
            this.$isLaunching.element = false;
        }
        return Unit.INSTANCE;
    }

    static final void invokeSuspend$lambda$0(boolean z, String str, String str2, Function1 function1, LoadingViewController loadingViewController, Ref.BooleanRef booleanRef, CoroutineScope coroutineScope, PaysheetRowViewModelBase paysheetRowViewModelBase, DialogInterface dialogInterface) {
        if (z) {
            PaysheetRowActionsViewKt.PaysheetRowActionsView$onNextAction$default(loadingViewController, booleanRef, coroutineScope, paysheetRowViewModelBase, str, str2, null, false, false, function1, PaddleTextPredictor.INPUT_WIDTH, null);
        }
    }

    static final void invokeSuspend$lambda$1(Exception exc, boolean z, String str, String str2, Function1 function1, LoadingViewController loadingViewController, Ref.BooleanRef booleanRef, CoroutineScope coroutineScope, PaysheetRowViewModelBase paysheetRowViewModelBase, DialogInterface dialogInterface) {
        if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc) && z) {
            PaysheetRowActionsViewKt.PaysheetRowActionsView$onNextAction$default(loadingViewController, booleanRef, coroutineScope, paysheetRowViewModelBase, str, str2, null, false, false, function1, PaddleTextPredictor.INPUT_WIDTH, null);
        }
    }
}
