package com.cccis.cccone.app.error;

import com.cccis.cccone.rfmobilex.error.IErrorReportFactory;
import com.cccis.cccone.rfmobilex.error.IErrorReportingService;
import com.cccis.core.android.tasks.BackgroundTaskRetryExceededException;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCUnhandledException;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import java.util.Arrays;
import java.util.UnknownFormatConversionException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;
import timber.log.Timber;

/* JADX INFO: compiled from: CCCErrorReportingTree.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0016¢\u0006\u0002\u0010\fJ1\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0016¢\u0006\u0002\u0010\u000fJ)\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0016¢\u0006\u0002\u0010\fJ1\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0016¢\u0006\u0002\u0010\u000fJ)\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0016¢\u0006\u0002\u0010\fJ1\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0016¢\u0006\u0002\u0010\u000fJ)\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0016¢\u0006\u0002\u0010\fJ1\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0016¢\u0006\u0002\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0016¢\u0006\u0002\u0010\fJ5\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0016\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\n\"\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\u000fJ,\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/app/error/CCCErrorReportingTree;", "Ltimber/log/Timber$Tree;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "v", "", "message", "", "args", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "t", "", "(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "d", "i", "w", "e", "log", "priority", "", "tag", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCErrorReportingTree extends Timber.Tree implements KoinComponent {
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
    public void i(String message, Object... args) {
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
    public CCCErrorReportingTree() {
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    @Override // timber.log.Timber.Tree
    public void e(String message, Object... args) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        e(new Throwable(message), message, Arrays.copyOf(args, args.length));
    }

    @Override // timber.log.Timber.Tree
    public void e(Throwable t, String message, Object... args) {
        Scope rootScope;
        Class<IErrorReportingService> cls;
        Scope rootScope2;
        Class<IErrorReportFactory> cls2;
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            if (!(args.length == 0)) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                message = String.format(message, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(message, "format(...)");
            }
            if (ExceptionUtilKt.isNetworkError(t) && !(t instanceof BackgroundTaskRetryExceededException)) {
                Tracer.traceWarning("An error occurred but will not be reported to server. Error=%s", t.getLocalizedMessage());
                return;
            }
            boolean z = t instanceof CCCUnhandledException;
            CCCErrorReportingTree cCCErrorReportingTree = this;
            if (cCCErrorReportingTree instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) cCCErrorReportingTree).getScope();
                cls = IErrorReportingService.class;
            } else {
                rootScope = cCCErrorReportingTree.getKoin().getScopeRegistry().getRootScope();
                cls = IErrorReportingService.class;
            }
            IErrorReportingService iErrorReportingService = (IErrorReportingService) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null);
            CCCErrorReportingTree cCCErrorReportingTree2 = this;
            if (cCCErrorReportingTree2 instanceof KoinScopeComponent) {
                rootScope2 = ((KoinScopeComponent) cCCErrorReportingTree2).getScope();
                cls2 = IErrorReportFactory.class;
            } else {
                rootScope2 = cCCErrorReportingTree2.getKoin().getScopeRegistry().getRootScope();
                cls2 = IErrorReportFactory.class;
            }
            IErrorReportFactory iErrorReportFactory = (IErrorReportFactory) rootScope2.get(Reflection.getOrCreateKotlinClass(cls2), null, null);
            if (message == null) {
                message = "";
            }
            iErrorReportingService.insertError(iErrorReportFactory.createInstance(t, message, z), z);
        } catch (UnknownFormatConversionException e) {
            Tracer.traceWarning("UnknownFormatConversionException occurred at CCC error reporting. Error=%s", e.getLocalizedMessage());
        } catch (Exception e2) {
            Tracer.traceWarning("An unknown exception occurred at CCC error reporting. Error=%s", e2.getLocalizedMessage());
        }
    }
}
