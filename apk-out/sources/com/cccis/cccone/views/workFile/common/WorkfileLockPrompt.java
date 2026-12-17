package com.cccis.cccone.views.workFile.common;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.LockInformation;
import com.cccis.cccone.p002domainobjects.PermissionCodes;
import com.cccis.cccone.p002domainobjects.UserLockInformation;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileLockPrompt.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/workFile/common/WorkfileLockPrompt;", "Lcom/cccis/cccone/views/workFile/common/IWorkfileLockPrompt;", "context", "Landroid/content/Context;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/AppViewModel;)V", "show", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockResult;", "lockInfo", "Lcom/cccis/cccone/domainobjects/LockInformation;", "(Lcom/cccis/cccone/domainobjects/LockInformation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileLockPrompt implements IWorkfileLockPrompt {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final AppViewModel appViewModel;
    private final Context context;

    public WorkfileLockPrompt(Context context, ApplicationDialog appDialog, IAnalyticsService analyticsService, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.context = context;
        this.appDialog = appDialog;
        this.analyticsService = analyticsService;
        this.appViewModel = appViewModel;
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileLockPrompt
    public Object show(LockInformation lockInformation, Continuation<? super WorkfileLockResult> continuation) {
        UserLockInformation lockedByUser;
        String displayName;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        String string = (lockInformation == null || (lockedByUser = lockInformation.getLockedByUser()) == null || (displayName = lockedByUser.getDisplayName()) == null) ? null : StringsKt.trim((CharSequence) displayName).toString();
        if (string == null || string.length() <= 0) {
            string = "someone else";
        }
        String str = string;
        if (this.appViewModel.getUser().hasPermission(PermissionCodes.canOverrideWorkfileLock)) {
            String string2 = this.context.getResources().getString(R.string.selecting_override_workfile_message, str);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = string2;
            SpannableString spannableString = new SpannableString(str2);
            spannableString.setSpan(new StyleSpan(1), StringsKt.indexOf$default((CharSequence) str2, str, 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) str2, str, 0, false, 6, (Object) null) + str.length(), 18);
            this.appDialog.displayNegativePositivePickerDialog(R.string.override_workfile, spannableString, R.string.discardButton, R.string.overrideButton, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.common.WorkfileLockPrompt$show$2$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    if (i == -2) {
                        this.this$0.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_LOCKED_DIALOG, "Discard");
                        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(cancellableContinuationImpl2, null), 3, null);
                    } else {
                        if (i != -1) {
                            return;
                        }
                        this.this$0.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_LOCKED_DIALOG, "Override");
                        CancellableContinuation<WorkfileLockResult> cancellableContinuation = cancellableContinuationImpl2;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m12054constructorimpl(new WorkfileLockResult.Override()));
                    }
                }

                /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.WorkfileLockPrompt$show$2$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: WorkfileLockPrompt.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.WorkfileLockPrompt$show$2$1$1", f = "WorkfileLockPrompt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ CancellableContinuation<WorkfileLockResult> $continuation;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(CancellableContinuation<? super WorkfileLockResult> cancellableContinuation, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$continuation = cancellableContinuation;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$continuation, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        CancellableContinuation<WorkfileLockResult> cancellableContinuation = this.$continuation;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m12054constructorimpl(new WorkfileLockResult.Discard()));
                        return Unit.INSTANCE;
                    }
                }
            });
        } else {
            String string3 = this.context.getResources().getString(R.string.workfile_is_checked_out_by, str);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str3 = string3;
            SpannableString spannableString2 = new SpannableString(str3);
            spannableString2.setSpan(new StyleSpan(1), StringsKt.indexOf$default((CharSequence) str3, str, 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) str3, str, 0, false, 6, (Object) null) + str.length(), 18);
            this.appDialog.displayPositiveDialog(R.string.unable_to_override_lock, spannableString2, com.cccis.framework.ui.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.common.WorkfileLockPrompt$show$2$2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    CancellableContinuation<WorkfileLockResult> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m12054constructorimpl(new WorkfileLockResult.Discard()));
                }
            });
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
