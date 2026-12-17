package com.cccis.cccone.rfmobilex.error;

import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.core.ApplicationInfo_androidKt;
import com.cccis.cccone.xrfmobile.core.Platform_androidKt;
import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import com.google.firebase.messaging.Constants;
import io.ktor.sse.ServerSentEventKt;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.json.Json;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.error.NoDefinitionFoundException;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ErrorReportFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J6\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\fH\u0002J$\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\"\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010\u0014\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010\u0015\u001a\u00020\nH\u0002J\b\u0010\u0016\u001a\u00020\nH\u0002¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/rfmobilex/error/ErrorReportFactory;", "Lcom/cccis/cccone/rfmobilex/error/IErrorReportFactory;", "", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", "ex", "message", "", "isFatal", "", "create", "throwable", "userName", "applicationClientInfo", "Lcom/cccis/cccone/rfmobilex/error/ApplicationClientInfo;", "isCrash", "generateCrashLog", "generateClientInfoString", "generateApplicationVersionString", "generateOSString", Constants.IPC_BUNDLE_KEY_SEND_ERROR}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrorReportFactory implements IErrorReportFactory<Throwable>, KoinComponent {
    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    @Override // com.cccis.cccone.rfmobilex.error.IErrorReportFactory
    public ErrorReport createInstance(Throwable ex, String message, boolean isFatal) {
        String userName;
        Scope rootScope;
        Class<SharedAppViewModel> cls;
        Intrinsics.checkNotNullParameter(ex, "ex");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ErrorReportFactory errorReportFactory = this;
            if (errorReportFactory instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) errorReportFactory).getScope();
                cls = SharedAppViewModel.class;
            } else {
                rootScope = errorReportFactory.getKoin().getScopeRegistry().getRootScope();
                cls = SharedAppViewModel.class;
            }
            userName = ((SharedAppViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null)).getUserName();
        } catch (NoDefinitionFoundException unused) {
            userName = "";
        }
        return create(ex, message, userName, null, isFatal);
    }

    static /* synthetic */ ErrorReport create$default(ErrorReportFactory errorReportFactory, Throwable th, String str, String str2, ApplicationClientInfo applicationClientInfo, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return errorReportFactory.create(th, str, str2, applicationClientInfo, z);
    }

    private final ErrorReport create(Throwable throwable, String message, String userName, ApplicationClientInfo applicationClientInfo, boolean isCrash) {
        return new ErrorReport((String) null, Platform_androidKt.getPlatform().getModel(), userName, generateOSString(), generateCrashLog(throwable, message, applicationClientInfo), generateApplicationVersionString(), (LocalDateTime) null, true, true, isCrash, 65, (DefaultConstructorMarker) null);
    }

    private final ErrorReport create(String message, String userName, ApplicationClientInfo applicationClientInfo) {
        return new ErrorReport((String) null, Platform_androidKt.getPlatform().getModel(), userName, generateOSString(), message + "\n\n" + generateClientInfoString(applicationClientInfo), generateApplicationVersionString(), (LocalDateTime) null, true, true, false, 577, (DefaultConstructorMarker) null);
    }

    private final String generateCrashLog(Throwable throwable, String message, ApplicationClientInfo applicationClientInfo) {
        StringBuilder sb = new StringBuilder("Error: ");
        sb.append(message);
        sb.append("\n\nStackTrace: \n");
        sb.append(ExceptionsKt.stackTraceToString(throwable));
        if (applicationClientInfo != null) {
            sb.append("\n\n");
            sb.append(generateClientInfoString(applicationClientInfo));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String generateClientInfoString(ApplicationClientInfo applicationClientInfo) {
        String strEncodeToString;
        if (applicationClientInfo != null) {
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            strEncodeToString = companion.encodeToString(ApplicationClientInfo.INSTANCE.serializer(), applicationClientInfo);
        } else {
            strEncodeToString = "";
        }
        return "ClientInfo: \n" + strEncodeToString;
    }

    private final String generateApplicationVersionString() {
        if (BuildConfigKt.getBuildConfig().isDebug()) {
            return "RFMobile-" + ApplicationInfo_androidKt.getAppInfo().getBuildNumber();
        }
        return "RFMobile-" + ApplicationInfo_androidKt.getAppInfo().getAppVersion();
    }

    private final String generateOSString() {
        return Platform_androidKt.getPlatform().getName() + ServerSentEventKt.SPACE + Platform_androidKt.getPlatform().getOsVersion();
    }
}
