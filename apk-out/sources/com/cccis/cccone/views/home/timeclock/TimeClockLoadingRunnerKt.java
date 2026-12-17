package com.cccis.cccone.views.home.timeclock;

import com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
import com.cccis.framework.ui.android.ApplicationDialog;
import io.ktor.http.LinkHeader;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.NonCancellable;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: TimeClockLoadingRunner.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001ar\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000bH\u0086@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"runWithLoading", "T", "loadingVC", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", LinkHeader.Parameters.Title, "", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "defaultTitle", "rethrow", "Lkotlin/Function1;", "", "", "block", "Lkotlin/coroutines/Continuation;", "", "(Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;Lcom/cccis/framework/ui/android/ApplicationDialog;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockLoadingRunnerKt {

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.TimeClockLoadingRunnerKt$runWithLoading$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimeClockLoadingRunner.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.TimeClockLoadingRunnerKt", f = "TimeClockLoadingRunner.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4}, l = {37, 44, 44, 44, 52}, m = "runWithLoading", n = {"loadingVC", "appDialog", LinkHeader.Parameters.Title, AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "defaultTitle", "rethrow", "block", "loadingVC", "appDialog", LinkHeader.Parameters.Title, AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "defaultTitle", "rethrow", "block", "loadingVC", "appDialog", LinkHeader.Parameters.Title, AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "defaultTitle", "rethrow", "block", "loadingVC", "appDialog", LinkHeader.Parameters.Title, AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "defaultTitle", "rethrow", "block", "loadingVC", "appDialog", LinkHeader.Parameters.Title, AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "defaultTitle", "rethrow", "block", "failure"}, nl = {44, 48, 48, 48, 55}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, v = 2)
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TimeClockLoadingRunnerKt.runWithLoading(null, null, null, null, null, null, null, this);
        }
    }

    static final boolean runWithLoading$lambda$0(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0184  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x024a A[Catch: all -> 0x0257, TRY_ENTER, TryCatch #12 {all -> 0x0257, blocks: (B:75:0x01af, B:87:0x024a, B:94:0x0256), top: B:102:0x002b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x026a: INVOKE (r8 I:java.lang.Object) = (r11 I:java.lang.Object) STATIC call: kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(java.lang.Object):java.lang.Object A[MD:(java.lang.Object):java.lang.Object (m)], block:B:96:0x0258 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0276: INVOKE (r4 I:java.lang.Object) = (r12 I:java.lang.Object) STATIC call: kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(java.lang.Object):java.lang.Object A[MD:(java.lang.Object):java.lang.Object (m)], block:B:96:0x0258 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x027c: IPUT (r13 I:java.lang.Object), (r2 I:com.cccis.cccone.views.home.timeclock.TimeClockLoadingRunnerKt$runWithLoading$1) com.cccis.cccone.views.home.timeclock.TimeClockLoadingRunnerKt.runWithLoading.1.L$4 java.lang.Object, block:B:96:0x0258 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x027e: INVOKE (r4 I:java.lang.Object) = (r14 I:java.lang.Object) STATIC call: kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(java.lang.Object):java.lang.Object A[MD:(java.lang.Object):java.lang.Object (m)], block:B:96:0x0258 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.lang.Object] */
    public static final <T> Object runWithLoading(LoadingViewController loadingViewController, ApplicationDialog applicationDialog, String str, String str2, String str3, Function1<? super Throwable, Boolean> function1, Function1<? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        Object objNullOutSpilledVariable;
        Object objNullOutSpilledVariable2;
        Object obj;
        Object objNullOutSpilledVariable3;
        ActivityViewController activityViewController;
        String str4;
        String str5;
        ApplicationDialog applicationDialog2;
        String str6;
        String str7;
        Function1<? super Throwable, Boolean> function3;
        Function1<? super Continuation<? super T>, ? extends Object> function4;
        Object obj2;
        String str8;
        String str9;
        Function1<? super Throwable, Boolean> function5;
        LoadingViewController loadingViewController2;
        Function1<? super Continuation<? super T>, ? extends Object> function6;
        String str10;
        NonCancellable nonCancellable;
        TimeClockLoadingRunnerKt$runWithLoading$failure$1 timeClockLoadingRunnerKt$runWithLoading$failure$1;
        String str11;
        Function1<? super Continuation<? super T>, ? extends Object> function7;
        String str12;
        String str13;
        Function1<? super Throwable, Boolean> function8;
        LoadingViewController loadingViewController3;
        Throwable th2;
        NonCancellable nonCancellable2;
        TimeClockLoadingRunnerKt$runWithLoading$failure$1 timeClockLoadingRunnerKt$runWithLoading$failure$2;
        Object obj3;
        String str14;
        LoadingViewController loadingViewController4;
        Throwable thCreateError;
        LoadingViewController loadingViewController5 = loadingViewController;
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
        Object obj4 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r4 = anonymousClass1.label;
        try {
            if (r4 == 0) {
                ResultKt.throwOnFailure(obj4);
                str5 = str;
                try {
                    loadingViewController5.setTitle(str5);
                    loadingViewController5.show();
                    anonymousClass1.L$0 = loadingViewController5;
                    applicationDialog2 = applicationDialog;
                    try {
                        anonymousClass1.L$1 = applicationDialog2;
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                        str6 = str2;
                        try {
                            anonymousClass1.L$3 = str6;
                            str7 = str3;
                            try {
                                anonymousClass1.L$4 = str7;
                                function3 = function1;
                                try {
                                    anonymousClass1.L$5 = function3;
                                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function2);
                                    anonymousClass1.label = 1;
                                    function4 = function2;
                                    try {
                                        Object objInvoke = function4.invoke(anonymousClass1);
                                        if (objInvoke != coroutine_suspended) {
                                            obj2 = objInvoke;
                                            str8 = str6;
                                            str9 = str5;
                                            function5 = function3;
                                            loadingViewController2 = loadingViewController5;
                                            function6 = function4;
                                            str10 = str7;
                                            nonCancellable2 = NonCancellable.INSTANCE;
                                            timeClockLoadingRunnerKt$runWithLoading$failure$2 = new TimeClockLoadingRunnerKt$runWithLoading$failure$1(loadingViewController2, null);
                                            anonymousClass1.L$0 = loadingViewController2;
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(applicationDialog2);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str9);
                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str8);
                                            anonymousClass1.L$4 = str10;
                                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                                            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function6);
                                            anonymousClass1.L$7 = obj2;
                                            anonymousClass1.label = 2;
                                            if (BuildersKt.withContext(nonCancellable2, timeClockLoadingRunnerKt$runWithLoading$failure$2, anonymousClass1) != coroutine_suspended) {
                                                obj3 = obj2;
                                                str14 = str10;
                                                loadingViewController4 = loadingViewController2;
                                                loadingViewController4.setTitle(str14);
                                                return obj3;
                                            }
                                        }
                                    } catch (CancellationException e) {
                                        throw e;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        if (!function3.invoke(th).booleanValue()) {
                                            throw th;
                                        }
                                        nonCancellable = NonCancellable.INSTANCE;
                                        timeClockLoadingRunnerKt$runWithLoading$failure$1 = new TimeClockLoadingRunnerKt$runWithLoading$failure$1(loadingViewController5, null);
                                        anonymousClass1.L$0 = loadingViewController5;
                                        anonymousClass1.L$1 = applicationDialog2;
                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                        anonymousClass1.L$3 = str6;
                                        anonymousClass1.L$4 = str7;
                                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function3);
                                        anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function4);
                                        anonymousClass1.L$7 = th;
                                        anonymousClass1.label = 3;
                                        if (BuildersKt.withContext(nonCancellable, timeClockLoadingRunnerKt$runWithLoading$failure$1, anonymousClass1) != coroutine_suspended) {
                                            Function1<? super Continuation<? super T>, ? extends Object> function9 = function4;
                                            str11 = str5;
                                            function7 = function9;
                                            str12 = str6;
                                            str13 = str7;
                                            function8 = function3;
                                            loadingViewController3 = loadingViewController5;
                                            th2 = th;
                                            loadingViewController3.setTitle(str13);
                                            if (th2 != null) {
                                                thCreateError = KMPErrorFactory.INSTANCE.createError(th2);
                                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController3);
                                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(applicationDialog2);
                                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str12);
                                                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str13);
                                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function8);
                                                anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function7);
                                                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(th2);
                                                anonymousClass1.label = 5;
                                                if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog2, thCreateError, str12, null, anonymousClass1, 4, null) == coroutine_suspended) {
                                                }
                                            }
                                            return null;
                                        }
                                    }
                                } catch (CancellationException e2) {
                                    e = e2;
                                    throw e;
                                } catch (Throwable th4) {
                                    th = th4;
                                    function4 = function2;
                                    if (!function3.invoke(th).booleanValue()) {
                                        throw th;
                                    }
                                    nonCancellable = NonCancellable.INSTANCE;
                                    timeClockLoadingRunnerKt$runWithLoading$failure$1 = new TimeClockLoadingRunnerKt$runWithLoading$failure$1(loadingViewController5, null);
                                    anonymousClass1.L$0 = loadingViewController5;
                                    anonymousClass1.L$1 = applicationDialog2;
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                    anonymousClass1.L$3 = str6;
                                    anonymousClass1.L$4 = str7;
                                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function3);
                                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function4);
                                    anonymousClass1.L$7 = th;
                                    anonymousClass1.label = 3;
                                    if (BuildersKt.withContext(nonCancellable, timeClockLoadingRunnerKt$runWithLoading$failure$1, anonymousClass1) != coroutine_suspended) {
                                        Function1<? super Continuation<? super T>, ? extends Object> function10 = function4;
                                        str11 = str5;
                                        function7 = function10;
                                        str12 = str6;
                                        str13 = str7;
                                        function8 = function3;
                                        loadingViewController3 = loadingViewController5;
                                        th2 = th;
                                        loadingViewController3.setTitle(str13);
                                        if (th2 != null) {
                                            thCreateError = KMPErrorFactory.INSTANCE.createError(th2);
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController3);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(applicationDialog2);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str12);
                                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str13);
                                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function8);
                                            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function7);
                                            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(th2);
                                            anonymousClass1.label = 5;
                                            if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog2, thCreateError, str12, null, anonymousClass1, 4, null) == coroutine_suspended) {
                                            }
                                        }
                                        return null;
                                    }
                                    return coroutine_suspended;
                                }
                            } catch (CancellationException e3) {
                                e = e3;
                                throw e;
                            } catch (Throwable th5) {
                                th = th5;
                                function3 = function1;
                                function4 = function2;
                                if (!function3.invoke(th).booleanValue()) {
                                    throw th;
                                }
                                nonCancellable = NonCancellable.INSTANCE;
                                timeClockLoadingRunnerKt$runWithLoading$failure$1 = new TimeClockLoadingRunnerKt$runWithLoading$failure$1(loadingViewController5, null);
                                anonymousClass1.L$0 = loadingViewController5;
                                anonymousClass1.L$1 = applicationDialog2;
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                                anonymousClass1.L$3 = str6;
                                anonymousClass1.L$4 = str7;
                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function3);
                                anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function4);
                                anonymousClass1.L$7 = th;
                                anonymousClass1.label = 3;
                                if (BuildersKt.withContext(nonCancellable, timeClockLoadingRunnerKt$runWithLoading$failure$1, anonymousClass1) != coroutine_suspended) {
                                    Function1<? super Continuation<? super T>, ? extends Object> function11 = function4;
                                    str11 = str5;
                                    function7 = function11;
                                    str12 = str6;
                                    str13 = str7;
                                    function8 = function3;
                                    loadingViewController3 = loadingViewController5;
                                    th2 = th;
                                    loadingViewController3.setTitle(str13);
                                    if (th2 != null) {
                                        thCreateError = KMPErrorFactory.INSTANCE.createError(th2);
                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController3);
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(applicationDialog2);
                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str12);
                                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str13);
                                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function8);
                                        anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function7);
                                        anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(th2);
                                        anonymousClass1.label = 5;
                                        if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog2, thCreateError, str12, null, anonymousClass1, 4, null) == coroutine_suspended) {
                                        }
                                    }
                                    return null;
                                }
                                return coroutine_suspended;
                            }
                        } catch (CancellationException e4) {
                            e = e4;
                            throw e;
                        } catch (Throwable th6) {
                            th = th6;
                            str7 = str3;
                            function3 = function1;
                            function4 = function2;
                            if (!function3.invoke(th).booleanValue()) {
                                throw th;
                            }
                            nonCancellable = NonCancellable.INSTANCE;
                            timeClockLoadingRunnerKt$runWithLoading$failure$1 = new TimeClockLoadingRunnerKt$runWithLoading$failure$1(loadingViewController5, null);
                            anonymousClass1.L$0 = loadingViewController5;
                            anonymousClass1.L$1 = applicationDialog2;
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                            anonymousClass1.L$3 = str6;
                            anonymousClass1.L$4 = str7;
                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function3);
                            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function4);
                            anonymousClass1.L$7 = th;
                            anonymousClass1.label = 3;
                            if (BuildersKt.withContext(nonCancellable, timeClockLoadingRunnerKt$runWithLoading$failure$1, anonymousClass1) != coroutine_suspended) {
                                Function1<? super Continuation<? super T>, ? extends Object> function12 = function4;
                                str11 = str5;
                                function7 = function12;
                                str12 = str6;
                                str13 = str7;
                                function8 = function3;
                                loadingViewController3 = loadingViewController5;
                                th2 = th;
                                loadingViewController3.setTitle(str13);
                                if (th2 != null) {
                                    thCreateError = KMPErrorFactory.INSTANCE.createError(th2);
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController3);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(applicationDialog2);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str12);
                                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str13);
                                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function8);
                                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function7);
                                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(th2);
                                    anonymousClass1.label = 5;
                                    if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog2, thCreateError, str12, null, anonymousClass1, 4, null) == coroutine_suspended) {
                                    }
                                }
                                return null;
                            }
                            return coroutine_suspended;
                        }
                    } catch (CancellationException e5) {
                        e = e5;
                        throw e;
                    } catch (Throwable th7) {
                        th = th7;
                        str6 = str2;
                        str7 = str3;
                        function3 = function1;
                        function4 = function2;
                        if (!function3.invoke(th).booleanValue()) {
                            throw th;
                        }
                        nonCancellable = NonCancellable.INSTANCE;
                        timeClockLoadingRunnerKt$runWithLoading$failure$1 = new TimeClockLoadingRunnerKt$runWithLoading$failure$1(loadingViewController5, null);
                        anonymousClass1.L$0 = loadingViewController5;
                        anonymousClass1.L$1 = applicationDialog2;
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                        anonymousClass1.L$3 = str6;
                        anonymousClass1.L$4 = str7;
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function3);
                        anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function4);
                        anonymousClass1.L$7 = th;
                        anonymousClass1.label = 3;
                        if (BuildersKt.withContext(nonCancellable, timeClockLoadingRunnerKt$runWithLoading$failure$1, anonymousClass1) != coroutine_suspended) {
                            Function1<? super Continuation<? super T>, ? extends Object> function13 = function4;
                            str11 = str5;
                            function7 = function13;
                            str12 = str6;
                            str13 = str7;
                            function8 = function3;
                            loadingViewController3 = loadingViewController5;
                            th2 = th;
                            loadingViewController3.setTitle(str13);
                            if (th2 != null) {
                                thCreateError = KMPErrorFactory.INSTANCE.createError(th2);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController3);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(applicationDialog2);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str12);
                                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str13);
                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function8);
                                anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function7);
                                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(th2);
                                anonymousClass1.label = 5;
                                if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog2, thCreateError, str12, null, anonymousClass1, 4, null) == coroutine_suspended) {
                                }
                            }
                            return null;
                        }
                        return coroutine_suspended;
                    }
                } catch (CancellationException e6) {
                    e = e6;
                } catch (Throwable th8) {
                    th = th8;
                    applicationDialog2 = applicationDialog;
                }
                return coroutine_suspended;
            }
            if (r4 == 1) {
                function6 = (Function1) anonymousClass1.L$6;
                function5 = (Function1) anonymousClass1.L$5;
                str10 = (String) anonymousClass1.L$4;
                String str15 = (String) anonymousClass1.L$3;
                str9 = (String) anonymousClass1.L$2;
                ApplicationDialog applicationDialog3 = (ApplicationDialog) anonymousClass1.L$1;
                loadingViewController2 = (LoadingViewController) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj4);
                    obj2 = obj4;
                    str8 = str15;
                    applicationDialog2 = applicationDialog3;
                    nonCancellable2 = NonCancellable.INSTANCE;
                    timeClockLoadingRunnerKt$runWithLoading$failure$2 = new TimeClockLoadingRunnerKt$runWithLoading$failure$1(loadingViewController2, null);
                    anonymousClass1.L$0 = loadingViewController2;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(applicationDialog2);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str9);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str8);
                    anonymousClass1.L$4 = str10;
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function6);
                    anonymousClass1.L$7 = obj2;
                    anonymousClass1.label = 2;
                    if (BuildersKt.withContext(nonCancellable2, timeClockLoadingRunnerKt$runWithLoading$failure$2, anonymousClass1) != coroutine_suspended) {
                        obj3 = obj2;
                        str14 = str10;
                        loadingViewController4 = loadingViewController2;
                    }
                } catch (CancellationException e7) {
                    throw e7;
                } catch (Throwable th9) {
                    th = th9;
                    function4 = function6;
                    loadingViewController5 = loadingViewController2;
                    function3 = function5;
                    str5 = str9;
                    str6 = str15;
                    applicationDialog2 = applicationDialog3;
                    str7 = str10;
                    if (!function3.invoke(th).booleanValue()) {
                        throw th;
                    }
                    nonCancellable = NonCancellable.INSTANCE;
                    timeClockLoadingRunnerKt$runWithLoading$failure$1 = new TimeClockLoadingRunnerKt$runWithLoading$failure$1(loadingViewController5, null);
                    anonymousClass1.L$0 = loadingViewController5;
                    anonymousClass1.L$1 = applicationDialog2;
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                    anonymousClass1.L$3 = str6;
                    anonymousClass1.L$4 = str7;
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function3);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function4);
                    anonymousClass1.L$7 = th;
                    anonymousClass1.label = 3;
                    if (BuildersKt.withContext(nonCancellable, timeClockLoadingRunnerKt$runWithLoading$failure$1, anonymousClass1) != coroutine_suspended) {
                        Function1<? super Continuation<? super T>, ? extends Object> function14 = function4;
                        str11 = str5;
                        function7 = function14;
                        str12 = str6;
                        str13 = str7;
                        function8 = function3;
                        loadingViewController3 = loadingViewController5;
                        th2 = th;
                        loadingViewController3.setTitle(str13);
                        if (th2 != null) {
                            thCreateError = KMPErrorFactory.INSTANCE.createError(th2);
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController3);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(applicationDialog2);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str12);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str13);
                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function8);
                            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function7);
                            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(th2);
                            anonymousClass1.label = 5;
                            if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog2, thCreateError, str12, null, anonymousClass1, 4, null) == coroutine_suspended) {
                            }
                        }
                        return null;
                    }
                }
                return coroutine_suspended;
            }
            if (r4 != 2) {
                if (r4 == 3) {
                    th2 = (Throwable) anonymousClass1.L$7;
                    function7 = (Function1) anonymousClass1.L$6;
                    function8 = (Function1) anonymousClass1.L$5;
                    str13 = (String) anonymousClass1.L$4;
                    str12 = (String) anonymousClass1.L$3;
                    str11 = (String) anonymousClass1.L$2;
                    applicationDialog2 = (ApplicationDialog) anonymousClass1.L$1;
                    loadingViewController3 = (LoadingViewController) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj4);
                    loadingViewController3.setTitle(str13);
                    if (th2 != null) {
                        thCreateError = KMPErrorFactory.INSTANCE.createError(th2);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController3);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(applicationDialog2);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str12);
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str13);
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function8);
                        anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(function7);
                        anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(th2);
                        anonymousClass1.label = 5;
                        if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog2, thCreateError, str12, null, anonymousClass1, 4, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (r4 == 4) {
                        th = (Throwable) anonymousClass1.L$7;
                        String str16 = (String) anonymousClass1.L$4;
                        ActivityViewController activityViewController2 = (LoadingViewController) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj4);
                        activityViewController = activityViewController2;
                        str4 = str16;
                        activityViewController.setTitle(str4);
                        throw th;
                    }
                    if (r4 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj4);
                }
                return null;
            }
            obj3 = anonymousClass1.L$7;
            str14 = (String) anonymousClass1.L$4;
            loadingViewController4 = (LoadingViewController) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj4);
            loadingViewController4.setTitle(str14);
            return obj3;
        } catch (Throwable th10) {
            th = th10;
            NonCancellable nonCancellable3 = NonCancellable.INSTANCE;
            TimeClockLoadingRunnerKt$runWithLoading$failure$1 timeClockLoadingRunnerKt$runWithLoading$failure$3 = new TimeClockLoadingRunnerKt$runWithLoading$failure$1(loadingViewController5, null);
            anonymousClass1.L$0 = loadingViewController5;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(objNullOutSpilledVariable);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(r4);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(objNullOutSpilledVariable2);
            anonymousClass1.L$4 = obj;
            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(objNullOutSpilledVariable3);
            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(1);
            anonymousClass1.L$7 = th;
            anonymousClass1.label = 4;
            if (BuildersKt.withContext(nonCancellable3, timeClockLoadingRunnerKt$runWithLoading$failure$3, anonymousClass1) != coroutine_suspended) {
                activityViewController = loadingViewController5;
                str4 = obj;
            }
            return coroutine_suspended;
        }
    }

    public static /* synthetic */ Object runWithLoading$default(LoadingViewController loadingViewController, ApplicationDialog applicationDialog, String str, String str2, String str3, Function1 function1, Function1 function2, Continuation continuation, int i, Object obj) {
        if ((i & 32) != 0) {
            function1 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockLoadingRunnerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(TimeClockLoadingRunnerKt.runWithLoading$lambda$0((Throwable) obj2));
                }
            };
        }
        return runWithLoading(loadingViewController, applicationDialog, str, str2, str3, function1, function2, continuation);
    }
}
