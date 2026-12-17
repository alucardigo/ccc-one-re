package com.cccis.cccone.views.workFile.areas.tlValuation.common;

import android.content.Context;
import android.content.DialogInterface;
import com.cccis.cccone.R;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ITLValuationPrompting.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b\u001a\"\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005\u001a*\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b¨\u0006\f"}, d2 = {"displayValidationErrorOnExitPrompt", "", "context", "Landroid/content/Context;", LinkHeader.Parameters.Title, "", "message", "onExit", "Lkotlin/Function0;", "displayValidationErrorPrompt", "displaySaveErrorPrompt", "onRetry", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ITLValuationPromptingKt {
    static final void displayValidationErrorPrompt$lambda$0(DialogInterface dialogInterface, int i) {
    }

    public static /* synthetic */ void displayValidationErrorOnExitPrompt$default(Context context, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "Unable to save changes";
        }
        displayValidationErrorOnExitPrompt(context, str, str2, function0);
    }

    public static final void displayValidationErrorOnExitPrompt(Context context, String str, String message, final Function0<Unit> onExit) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onExit, "onExit");
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.common.ITLValuationPromptingKt$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ITLValuationPromptingKt.displayValidationErrorOnExitPrompt$lambda$0(onExit, dialogInterface, i);
            }
        };
        new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog).setCancelable(false).setTitle((CharSequence) str).setMessage((CharSequence) (message + "  Would you like to exit?")).setNegativeButton((CharSequence) "OK", onClickListener).setPositiveButton((CharSequence) "EXIT", onClickListener).show();
    }

    static final void displayValidationErrorOnExitPrompt$lambda$0(Function0 function0, DialogInterface dialogInterface, int i) {
        if (i != -1) {
            return;
        }
        function0.invoke();
    }

    public static /* synthetic */ void displayValidationErrorPrompt$default(Context context, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "Validation Error";
        }
        displayValidationErrorPrompt(context, str, str2);
    }

    public static final void displayValidationErrorPrompt(Context context, String str, String message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog).setCancelable(false).setTitle((CharSequence) str).setMessage((CharSequence) message).setPositiveButton((CharSequence) "OK", new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.common.ITLValuationPromptingKt$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ITLValuationPromptingKt.displayValidationErrorPrompt$lambda$0(dialogInterface, i);
            }
        }).show();
    }

    public static final void displaySaveErrorPrompt(Context context, final Function0<Unit> onRetry, final Function0<Unit> onExit) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        Intrinsics.checkNotNullParameter(onExit, "onExit");
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.common.ITLValuationPromptingKt$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ITLValuationPromptingKt.displaySaveErrorPrompt$lambda$0(onRetry, onExit, dialogInterface, i);
            }
        };
        new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog).setCancelable(false).setTitle((CharSequence) "Unable to save changes").setMessage((CharSequence) "An error occurred while attempting to save.  Would you like to retry or exit?").setNegativeButton((CharSequence) "RETRY", onClickListener).setPositiveButton((CharSequence) "EXIT", onClickListener).show();
    }

    static final void displaySaveErrorPrompt$lambda$0(Function0 function0, Function0 function1, DialogInterface dialogInterface, int i) {
        if (i == -2) {
            function0.invoke();
        } else {
            if (i != -1) {
                return;
            }
            function1.invoke();
        }
    }
}
