package com.cccis.cccone.app.error;

import com.cccis.cccone.app.net.CCCHttpException;
import com.cccis.cccone.services.crashlytics.FabricCrashlyticsAdapter;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.exceptions.AttachmentDownloadException;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCUnhandledException;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import java.util.Arrays;
import java.util.UnknownFormatConversionException;
import javax.inject.Inject;
import javax.net.ssl.SSLException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.stomp.ConnectionException;
import org.hildan.krossbow.websocket.WebSocketException;
import timber.log.Timber;

/* JADX INFO: compiled from: FirebaseErrorReportingTree.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0\r\"\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u000fJ5\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0\r\"\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u0012J-\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0\r\"\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u000fJ5\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0\r\"\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u0012J-\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0\r\"\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u000fJ5\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0\r\"\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u0012J-\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0\r\"\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u000fJ5\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0\r\"\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u0012J-\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0\r\"\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u000fJ7\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000e0\r\"\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u0012J,\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/app/error/FirebaseErrorReportingTree;", "Ltimber/log/Timber$Tree;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "crashlyticsAdapter", "Lcom/cccis/cccone/services/crashlytics/FabricCrashlyticsAdapter;", "<init>", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/crashlytics/FabricCrashlyticsAdapter;)V", "v", "", "message", "", "args", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "t", "", "(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "d", "i", "w", "e", "log", "priority", "", "tag", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FirebaseErrorReportingTree extends Timber.Tree {
    private final IAnalyticsService analyticsService;
    private final FabricCrashlyticsAdapter crashlyticsAdapter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // timber.log.Timber.Tree
    public void d(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // timber.log.Timber.Tree
    public void d(Throwable t, String message, Object... args) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // timber.log.Timber.Tree
    public void i(Throwable t, String message, Object... args) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // timber.log.Timber.Tree
    protected void log(int priority, String tag, String message, Throwable t) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // timber.log.Timber.Tree
    public void v(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // timber.log.Timber.Tree
    public void v(Throwable t, String message, Object... args) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // timber.log.Timber.Tree
    public void w(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // timber.log.Timber.Tree
    public void w(Throwable t, String message, Object... args) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Inject
    public FirebaseErrorReportingTree(IAnalyticsService analyticsService, FabricCrashlyticsAdapter crashlyticsAdapter) {
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(crashlyticsAdapter, "crashlyticsAdapter");
        this.analyticsService = analyticsService;
        this.crashlyticsAdapter = crashlyticsAdapter;
    }

    @Override // timber.log.Timber.Tree
    public void i(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        this.crashlyticsAdapter.logMessage(FirebaseErrorReportingTreeKt.getFormattedMessage(message, Arrays.copyOf(args, args.length)));
    }

    @Override // timber.log.Timber.Tree
    public void e(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        e(new Throwable(message), message, args);
    }

    @Override // timber.log.Timber.Tree
    public void e(Throwable t, String message, Object... args) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(args, "args");
        if (message == null) {
            message = "";
        }
        try {
            String str = FirebaseErrorReportingTreeKt.formattedMessage(t, message, Arrays.copyOf(args, args.length));
            if (INSTANCE.shouldSendErrorAsEvent(t)) {
                EventData eventData = FirebaseErrorReportingTreeKt.toEventData(t, str);
                this.analyticsService.mo11317trackEvent(eventData.getCategory(), eventData.getEventName(), eventData.getLabel());
            } else {
                if (t instanceof CCCUnhandledException) {
                    return;
                }
                this.crashlyticsAdapter.logError(new Throwable(str, t));
            }
        } catch (UnknownFormatConversionException e) {
            this.crashlyticsAdapter.logError(new Throwable("UnknownFormatConversionException occurred at Firebase error reporting", e));
        } catch (Exception e2) {
            this.crashlyticsAdapter.logError(new Throwable("An unknown exception occurred at Firebase error reporting", e2));
        }
    }

    /* JADX INFO: compiled from: FirebaseErrorReportingTree.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/app/error/FirebaseErrorReportingTree$Companion;", "", "<init>", "()V", "shouldSendErrorAsEvent", "", "t", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean shouldSendErrorAsEvent(Throwable t) {
            Intrinsics.checkNotNullParameter(t, "t");
            if ((t instanceof AttachmentDownloadException) || (t instanceof CCCBusinessLogicException) || (t instanceof WebSocketException) || (t instanceof ConnectionException) || (t instanceof SSLException) || ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(t) || ExceptionUtilExtensions.INSTANCE.isNetworkError(t) || ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(t) || Exception_ExtKt.isExpectedError(t) || Exception_ExtKt.isKmpExpectedNetworkError(t)) {
                return true;
            }
            Throwable thUnwrapExceptionToTypes = ExceptionUtilKt.unwrapExceptionToTypes(t, (Class<?>) CCCBusinessLogicException.class);
            if ((thUnwrapExceptionToTypes instanceof CCCBusinessLogicException ? (CCCBusinessLogicException) thUnwrapExceptionToTypes : null) != null) {
                return true;
            }
            Throwable thUnwrapExceptionToTypes2 = ExceptionUtilKt.unwrapExceptionToTypes(t, (Class<?>) CCCHttpException.class);
            return (thUnwrapExceptionToTypes2 instanceof CCCHttpException ? (CCCHttpException) thUnwrapExceptionToTypes2 : null) != null;
        }
    }
}
