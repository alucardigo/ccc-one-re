package com.cccis.cccone.rfmobilex.error;

import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTaskService;
import com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Instant;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.InstantKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: ErrorReportingService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0007J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020!H\u0002J\b\u0010#\u001a\u00020\u001eH\u0002J\b\u0010$\u001a\u00020\u001eH\u0016J\b\u0010%\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006&"}, d2 = {"Lcom/cccis/cccone/rfmobilex/error/ErrorReportingService;", "Lcom/cccis/cccone/rfmobilex/error/IErrorReportingService;", "applicationSettingsService", "Lcom/cccis/cccone/xrfmobile/services/settings/IApplicationSettingsService;", "backgroundTaskService", "Lcom/cccis/cccone/xrfmobile/services/backgroundTask/IBackgroundTaskService;", "errorReportBackgroundTaskFactory", "Lcom/cccis/cccone/rfmobilex/error/IErrorReportBackgroundTaskFactory;", "fileSystemCache", "Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/settings/IApplicationSettingsService;Lcom/cccis/cccone/xrfmobile/services/backgroundTask/IBackgroundTaskService;Lcom/cccis/cccone/rfmobilex/error/IErrorReportBackgroundTaskFactory;Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;)V", "lastCrashReportIdKey", "", "errorReportTransactionLogKey", "maxErrorCountPerHour", "", "errorReportTransactionLog", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lkotlinx/datetime/LocalDateTime;", "getTransactionLog", "lastCrashReportId", "getLastCrashReportId", "()Ljava/lang/String;", "lastCrashReport", "Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", "getLastCrashReport", "()Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", "insertError", "", "errorReport", "isFatalError", "", "canReport", "pruneTransactionLog", "clearLastCrashReport", "initializeTransactionLog", Constants.IPC_BUNDLE_KEY_SEND_ERROR}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrorReportingService implements IErrorReportingService {
    private final IApplicationSettingsService applicationSettingsService;
    private final IBackgroundTaskService backgroundTaskService;
    private final IErrorReportBackgroundTaskFactory errorReportBackgroundTaskFactory;
    private final MutableStateFlow<List<LocalDateTime>> errorReportTransactionLog;
    private final String errorReportTransactionLogKey;
    private final ISecureFileSystemCache fileSystemCache;
    private final String lastCrashReportIdKey;
    private final int maxErrorCountPerHour;

    public ErrorReportingService(IApplicationSettingsService applicationSettingsService, IBackgroundTaskService backgroundTaskService, IErrorReportBackgroundTaskFactory errorReportBackgroundTaskFactory, ISecureFileSystemCache fileSystemCache) {
        Intrinsics.checkNotNullParameter(applicationSettingsService, "applicationSettingsService");
        Intrinsics.checkNotNullParameter(backgroundTaskService, "backgroundTaskService");
        Intrinsics.checkNotNullParameter(errorReportBackgroundTaskFactory, "errorReportBackgroundTaskFactory");
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        this.applicationSettingsService = applicationSettingsService;
        this.backgroundTaskService = backgroundTaskService;
        this.errorReportBackgroundTaskFactory = errorReportBackgroundTaskFactory;
        this.fileSystemCache = fileSystemCache;
        this.lastCrashReportIdKey = "LastCrashReportIdKey";
        this.errorReportTransactionLogKey = "ErrorReportTransactionLogCacheKey";
        this.maxErrorCountPerHour = 10;
        this.errorReportTransactionLog = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        initializeTransactionLog();
    }

    public final List<LocalDateTime> getTransactionLog() {
        return this.errorReportTransactionLog.getValue();
    }

    @Override // com.cccis.cccone.rfmobilex.error.IErrorReportingService
    public String getLastCrashReportId() {
        return (String) this.applicationSettingsService.getSetting(this.lastCrashReportIdKey);
    }

    @Override // com.cccis.cccone.rfmobilex.error.IErrorReportingService
    public ErrorReport getLastCrashReport() {
        if (getLastCrashReportId() == null) {
            return null;
        }
        ISecureFileSystemCache iSecureFileSystemCache = this.fileSystemCache;
        String lastCrashReportId = getLastCrashReportId();
        Intrinsics.checkNotNull(lastCrashReportId);
        return (ErrorReport) iSecureFileSystemCache.get(lastCrashReportId, ErrorReport.INSTANCE.serializer());
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x008b, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008c, code lost:
    
        com.cccis.cccone.xrfmobile.core.tracing.TracerKt.getTracerX().traceWarning("Failed to save error report transaction log.  " + r5.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a5, code lost:
    
        return;
     */
    @Override // com.cccis.cccone.rfmobilex.error.IErrorReportingService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void insertError(com.cccis.cccone.rfmobilex.error.ErrorReport r6, boolean r7) throws java.lang.Exception {
        /*
            r5 = this;
            java.lang.String r0 = "errorReport"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r7 == 0) goto L16
            r7 = 1
            r6.setDisplayRequired(r7)
            com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService r7 = r5.applicationSettingsService
            java.lang.String r0 = r5.lastCrashReportIdKey
            java.lang.String r1 = r6.getId()
            r7.setSetting(r0, r1)
        L16:
            com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache r7 = r5.fileSystemCache
            java.lang.String r0 = r6.getId()
            com.cccis.cccone.rfmobilex.error.ErrorReport$Companion r1 = com.cccis.cccone.rfmobilex.error.ErrorReport.INSTANCE
            kotlinx.serialization.KSerializer r1 = r1.serializer()
            r7.set(r0, r6, r1)
            boolean r7 = r5.canReport()
            r0 = 2
            r1 = 0
            if (r7 != 0) goto L39
            com.cccis.cccone.xrfmobile.core.tracing.Tracer r5 = com.cccis.cccone.xrfmobile.core.tracing.TracerKt.getTracerX()
            com.cccis.cccone.xrfmobile.core.tracing.ITracer r5 = (com.cccis.cccone.xrfmobile.core.tracing.ITracer) r5
            java.lang.String r6 = "Error report cannot be enqueued as we have reached the threshold of 10 error reports per hour."
            com.cccis.cccone.xrfmobile.core.tracing.ITracer.traceDebug$default(r5, r6, r1, r0, r1)
            return
        L39:
            com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTaskService r7 = r5.backgroundTaskService
            com.cccis.cccone.rfmobilex.error.IErrorReportBackgroundTaskFactory r2 = r5.errorReportBackgroundTaskFactory
            com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTask r2 = r2.createInstance(r6)
            r7.submitTask(r2)
            com.cccis.cccone.xrfmobile.core.tracing.Tracer r7 = com.cccis.cccone.xrfmobile.core.tracing.TracerKt.getTracerX()
            com.cccis.cccone.xrfmobile.core.tracing.ITracer r7 = (com.cccis.cccone.xrfmobile.core.tracing.ITracer) r7
            java.lang.String r2 = "Submitted error report for upload."
            com.cccis.cccone.xrfmobile.core.tracing.ITracer.traceDebug$default(r7, r2, r1, r0, r1)
            kotlinx.coroutines.flow.MutableStateFlow<java.util.List<kotlinx.datetime.LocalDateTime>> r7 = r5.errorReportTransactionLog
        L51:
            java.lang.Object r2 = r7.getValue()
            r3 = r2
            java.util.List r3 = (java.util.List) r3
            java.util.Collection r3 = (java.util.Collection) r3
            kotlinx.datetime.LocalDateTime r4 = r6.getCreatedDateTime()
            java.util.List r3 = kotlin.collections.CollectionsKt.plus(r3, r4)
            boolean r2 = r7.compareAndSet(r2, r3)
            if (r2 == 0) goto L51
            com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache r6 = r5.fileSystemCache     // Catch: java.lang.Exception -> L8b
            java.lang.String r7 = r5.errorReportTransactionLogKey     // Catch: java.lang.Exception -> L8b
            kotlinx.coroutines.flow.MutableStateFlow<java.util.List<kotlinx.datetime.LocalDateTime>> r5 = r5.errorReportTransactionLog     // Catch: java.lang.Exception -> L8b
            java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Exception -> L8b
            kotlinx.datetime.LocalDateTime$Companion r2 = kotlinx.datetime.LocalDateTime.INSTANCE     // Catch: java.lang.Exception -> L8b
            kotlinx.serialization.KSerializer r2 = r2.serializer()     // Catch: java.lang.Exception -> L8b
            kotlinx.serialization.KSerializer r2 = kotlinx.serialization.builtins.BuiltinSerializersKt.ListSerializer(r2)     // Catch: java.lang.Exception -> L8b
            r6.set(r7, r5, r2)     // Catch: java.lang.Exception -> L8b
            com.cccis.cccone.xrfmobile.core.tracing.Tracer r5 = com.cccis.cccone.xrfmobile.core.tracing.TracerKt.getTracerX()     // Catch: java.lang.Exception -> L8b
            com.cccis.cccone.xrfmobile.core.tracing.ITracer r5 = (com.cccis.cccone.xrfmobile.core.tracing.ITracer) r5     // Catch: java.lang.Exception -> L8b
            java.lang.String r6 = "Saved error report transaction log."
            com.cccis.cccone.xrfmobile.core.tracing.ITracer.traceDebug$default(r5, r6, r1, r0, r1)     // Catch: java.lang.Exception -> L8b
            return
        L8b:
            r5 = move-exception
            com.cccis.cccone.xrfmobile.core.tracing.Tracer r6 = com.cccis.cccone.xrfmobile.core.tracing.TracerKt.getTracerX()
            java.lang.String r5 = r5.getMessage()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Failed to save error report transaction log.  "
            r7.<init>(r0)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r6.traceWarning(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.error.ErrorReportingService.insertError(com.cccis.cccone.rfmobilex.error.ErrorReport, boolean):void");
    }

    private final boolean canReport() {
        pruneTransactionLog();
        return !BuildConfigKt.getBuildConfig().isProd() || this.errorReportTransactionLog.getValue().size() < this.maxErrorCountPerHour;
    }

    private final void pruneTransactionLog() {
        List<LocalDateTime> value;
        try {
            Instant instant$default = TimeZoneKt__TimeZoneJvmKt.toInstant$default(DateTime_ExtKt.now(LocalDateTime.INSTANCE), TimeZone.INSTANCE.currentSystemDefault(), (OverloadMarker) null, 2, (Object) null);
            TimeZone timeZoneCurrentSystemDefault = TimeZone.INSTANCE.currentSystemDefault();
            List<LocalDateTime> value2 = this.errorReportTransactionLog.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value2) {
                if (InstantKt.periodUntil(TimeZoneKt__TimeZoneJvmKt.toInstant$default((LocalDateTime) obj, timeZoneCurrentSystemDefault, (OverloadMarker) null, 2, (Object) null), instant$default, timeZoneCurrentSystemDefault).getHours() >= 1.0d) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            MutableStateFlow<List<LocalDateTime>> mutableStateFlow = this.errorReportTransactionLog;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, CollectionsKt.minus((Iterable) value, (Iterable) CollectionsKt.toSet(arrayList2))));
        } catch (Exception e) {
            System.out.print((Object) ("Failed to prune transaction log:  " + ExceptionsKt.stackTraceToString(e)));
        }
    }

    @Override // com.cccis.cccone.rfmobilex.error.IErrorReportingService
    public void clearLastCrashReport() {
        String lastCrashReportId = getLastCrashReportId();
        if (lastCrashReportId != null) {
            this.applicationSettingsService.removeSetting(this.lastCrashReportIdKey);
            if (this.fileSystemCache.remove(lastCrashReportId)) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Cleared last crash report from disk.", null, 2, null);
            } else {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "No crash report found on disk to remove.", null, 2, null);
            }
        }
    }

    private final void initializeTransactionLog() {
        List<LocalDateTime> value;
        try {
            List list = (List) this.fileSystemCache.get(this.errorReportTransactionLogKey, BuiltinSerializersKt.ListSerializer(LocalDateTime.INSTANCE.serializer()));
            if (list != null) {
                MutableStateFlow<List<LocalDateTime>> mutableStateFlow = this.errorReportTransactionLog;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, CollectionsKt.plus((Collection) value, (Iterable) list)));
            }
        } catch (Exception e) {
            TracerKt.getTracerX().traceWarning("Failed to initialize Error Report transaction log,  " + e.getMessage());
        }
    }
}
