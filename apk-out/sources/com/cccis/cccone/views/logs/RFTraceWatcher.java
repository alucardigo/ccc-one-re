package com.cccis.cccone.views.logs;

import android.content.Context;
import android.content.Intent;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.constants.SharedStateKeys;
import com.cccis.cccone.rfmobilex.error.ErrorReport;
import com.cccis.cccone.rfmobilex.error.IErrorReportFactory;
import com.cccis.cccone.services.crashlytics.FabricCrashlyticsAdapter;
import com.cccis.cccone.views.error.ErrorReportActivity;
import com.cccis.cccone.views.error.ErrorReportDialogFactory;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.logs.TraceWatcher;
import java.util.Arrays;
import java.util.Date;
import java.util.UnknownFormatConversionException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: RFLogs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J2\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J5\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0016\u0010\u001c\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001e0\u001d\"\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010%\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/cccis/cccone/views/logs/RFTraceWatcher;", "Lcom/cccis/framework/core/common/logs/TraceWatcher;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "crashlyticsAdapter", "Lcom/cccis/cccone/services/crashlytics/FabricCrashlyticsAdapter;", "sharedStateManager", "Lcom/cccis/framework/core/common/app/SharedStateManager;", "errorReportDialogFactory", "Lcom/cccis/cccone/views/error/ErrorReportDialogFactory;", "settingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/services/crashlytics/FabricCrashlyticsAdapter;Lcom/cccis/framework/core/common/app/SharedStateManager;Lcom/cccis/cccone/views/error/ErrorReportDialogFactory;Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;)V", "createTraceLogItem", "Lcom/cccis/cccone/views/logs/RFTraceLogItem;", "date", "Ljava/util/Date;", "message", "", "logLevel", "throwable", "", "category", "e", "", "t", "args", "", "", "(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "onExpectedError", "onUnexpectedError", "", "isErrorReportEnabled", "()Z", "displayCrashReport", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RFTraceWatcher extends TraceWatcher implements KoinComponent {
    public static final int $stable = 8;
    private final FabricCrashlyticsAdapter crashlyticsAdapter;
    private final ErrorReportDialogFactory errorReportDialogFactory;
    private final ApplicationSettingsService settingsService;
    private final SharedStateManager sharedStateManager;

    private final boolean isErrorReportEnabled() {
        return false;
    }

    @Override // com.cccis.framework.core.common.logs.TraceWatcher
    public void onExpectedError(Throwable t, String message) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFTraceWatcher(Context context, FabricCrashlyticsAdapter crashlyticsAdapter, SharedStateManager sharedStateManager, ErrorReportDialogFactory errorReportDialogFactory, ApplicationSettingsService settingsService) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(crashlyticsAdapter, "crashlyticsAdapter");
        Intrinsics.checkNotNullParameter(sharedStateManager, "sharedStateManager");
        Intrinsics.checkNotNullParameter(errorReportDialogFactory, "errorReportDialogFactory");
        Intrinsics.checkNotNullParameter(settingsService, "settingsService");
        this.crashlyticsAdapter = crashlyticsAdapter;
        this.sharedStateManager = sharedStateManager;
        this.errorReportDialogFactory = errorReportDialogFactory;
        this.settingsService = settingsService;
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    @Override // com.cccis.framework.core.common.logs.ITraceWatcher
    public RFTraceLogItem createTraceLogItem(Date date, String message, String logLevel, Throwable throwable) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        return new RFTraceLogItem(date, message, null, logLevel, throwable);
    }

    @Override // com.cccis.framework.core.common.logs.ITraceWatcher
    public RFTraceLogItem createTraceLogItem(Date date, String message, String category, String logLevel, Throwable throwable) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        return new RFTraceLogItem(date, message, category, logLevel, throwable);
    }

    @Override // com.cccis.framework.core.common.logs.TraceWatcher, timber.log.Timber.Tree
    public void e(Throwable t, String message, Object... args) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            super.e(t, message, Arrays.copyOf(args, args.length));
        } catch (UnknownFormatConversionException e) {
            this.crashlyticsAdapter.logError(new Throwable("UnknownFormatConversionException occurred at ErrorWatcher", e));
        } catch (Exception e2) {
            this.crashlyticsAdapter.logError(new Throwable("An unknown exception occurred at ErrorWatcher", e2));
        }
    }

    @Override // com.cccis.framework.core.common.logs.TraceWatcher
    public boolean onUnexpectedError(Throwable t, String message) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!isErrorReportEnabled()) {
            return true;
        }
        displayCrashReport(t, message);
        return true;
    }

    private final void displayCrashReport(Throwable t, String message) {
        Scope rootScope;
        RFTraceWatcher rFTraceWatcher = this;
        if (rFTraceWatcher instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) rFTraceWatcher).getScope();
        } else {
            rootScope = rFTraceWatcher.getKoin().getScopeRegistry().getRootScope();
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1((IErrorReportFactory) rootScope.get(Reflection.getOrCreateKotlinClass(IErrorReportFactory.class), null, null), t, message, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.logs.RFTraceWatcher$displayCrashReport$1, reason: invalid class name */
    /* JADX INFO: compiled from: RFLogs.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.logs.RFTraceWatcher$displayCrashReport$1", f = "RFLogs.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ IErrorReportFactory<Object> $errorReportFactory;
        final /* synthetic */ String $message;
        final /* synthetic */ Throwable $t;
        int label;
        final /* synthetic */ RFTraceWatcher this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(IErrorReportFactory<Object> iErrorReportFactory, Throwable th, String str, RFTraceWatcher rFTraceWatcher, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$errorReportFactory = iErrorReportFactory;
            this.$t = th;
            this.$message = str;
            this.this$0 = rFTraceWatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$errorReportFactory, this.$t, this.$message, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ErrorReport errorReportCreateInstance = this.$errorReportFactory.createInstance(this.$t, this.$message, false);
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.cccis.cccone.app.CCCOneApplication");
            Context foregroundActivity = ((CCCOneApplication) context).getForegroundActivity();
            if (foregroundActivity != null) {
                RFTraceWatcher rFTraceWatcher = this.this$0;
                rFTraceWatcher.sharedStateManager.setItem(SharedStateKeys.LastCrashReportStateKey, errorReportCreateInstance);
                foregroundActivity.startActivity(new Intent(rFTraceWatcher.getContext(), (Class<?>) ErrorReportActivity.class));
            }
            return Unit.INSTANCE;
        }
    }
}
