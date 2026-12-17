package com.cccis.cccone.app.tracing;

import com.cccis.cccone.app.error.CCCErrorReportingTree;
import com.cccis.cccone.app.error.FirebaseErrorReportingTree;
import com.cccis.framework.core.common.logs.ITraceWatcher;
import com.cccis.framework.core.common.objectmodel.Tracer;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TracingModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/tracing/TracingModule;", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface TracingModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: TracingModule.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/app/tracing/TracingModule$Companion;", "", "<init>", "()V", "provideTracer", "Lcom/cccis/framework/core/common/objectmodel/Tracer;", "errorReportingTree", "Lcom/cccis/cccone/app/error/CCCErrorReportingTree;", "firebaseReportingTree", "Lcom/cccis/cccone/app/error/FirebaseErrorReportingTree;", "traceWatcher", "Lcom/cccis/framework/core/common/logs/ITraceWatcher;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @Singleton
        public final Tracer provideTracer(CCCErrorReportingTree errorReportingTree, FirebaseErrorReportingTree firebaseReportingTree, ITraceWatcher traceWatcher) {
            Intrinsics.checkNotNullParameter(errorReportingTree, "errorReportingTree");
            Intrinsics.checkNotNullParameter(firebaseReportingTree, "firebaseReportingTree");
            Intrinsics.checkNotNullParameter(traceWatcher, "traceWatcher");
            TimberTracer timberTracer = new TimberTracer(errorReportingTree, firebaseReportingTree, traceWatcher);
            com.cccis.framework.core.common.api.Tracer.setTracer(timberTracer);
            return timberTracer;
        }
    }
}
