package com.cccis.cccone.app.ui;

import android.content.DialogInterface;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.ViewController;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* JADX INFO: compiled from: ApplicationDialog+Async.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0002\u0010\b\u001a&\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0002\u0010\n\u001a\u001e\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0086@¢\u0006\u0002\u0010\u000e\u001a:\u0010\u000f\u001a\u00020\u0010*\u00020\u00022\b\b\u0001\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0012\u001a\u00020\u00102\b\b\u0001\u0010\u0013\u001a\u00020\u00102\b\b\u0001\u0010\u0014\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"displayErrorAsync", "", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "ex", "", "message", "", LinkHeader.Parameters.Title, "(Lcom/cccis/framework/ui/android/ApplicationDialog;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "displayAlertBarAsync", "(Lcom/cccis/framework/ui/android/ApplicationDialog;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "displayViewControllerAsync", "viewController", "Lcom/cccis/framework/ui/android/ViewController;", "(Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/ui/android/ViewController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "displayNegativePositivePickerDialogAsync", "", "titleRes", "messageRes", "negativeRes", "positiveRes", "(Lcom/cccis/framework/ui/android/ApplicationDialog;IIIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ApplicationDialog_AsyncKt {
    public static final Object displayErrorAsync(ApplicationDialog applicationDialog, Throwable th, String str, String str2, Continuation<? super Unit> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        applicationDialog.displayError(th, str, str2, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt$displayErrorAsync$2$1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                Continuation<Unit> continuation2 = safeContinuation2;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m12054constructorimpl(Unit.INSTANCE));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? orThrow : Unit.INSTANCE;
    }

    public static /* synthetic */ Object displayErrorAsync$default(ApplicationDialog applicationDialog, Throwable th, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return displayErrorAsync(applicationDialog, th, str, str2, continuation);
    }

    public static final Object displayAlertBarAsync(ApplicationDialog applicationDialog, String str, String str2, Continuation<? super Unit> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        applicationDialog.displayAlertBar(str, str2, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt$displayAlertBarAsync$2$1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                Continuation<Unit> continuation2 = safeContinuation2;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m12054constructorimpl(Unit.INSTANCE));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? orThrow : Unit.INSTANCE;
    }

    public static /* synthetic */ Object displayAlertBarAsync$default(ApplicationDialog applicationDialog, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return displayAlertBarAsync(applicationDialog, str, str2, continuation);
    }

    public static final Object displayViewControllerAsync(ApplicationDialog applicationDialog, ViewController<?> viewController, Continuation<? super Unit> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        applicationDialog.displayAlertViewController(viewController, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt$displayViewControllerAsync$2$1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                Continuation<Unit> continuation2 = safeContinuation2;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m12054constructorimpl(Unit.INSTANCE));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? orThrow : Unit.INSTANCE;
    }

    public static final Object displayNegativePositivePickerDialogAsync(ApplicationDialog applicationDialog, int i, int i2, int i3, int i4, Continuation<? super Integer> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        applicationDialog.displayNegativePositivePickerDialog(i, i2, i3, i4, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt$displayNegativePositivePickerDialogAsync$2$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i5) {
                Continuation<Integer> continuation2 = safeContinuation2;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m12054constructorimpl(Integer.valueOf(i5)));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
