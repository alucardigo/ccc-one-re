package com.cccis.cccone.app.tracing;

import com.cccis.cccone.app.error.CCCErrorReportingTree;
import com.cccis.cccone.app.error.FirebaseErrorReportingTree;
import com.cccis.framework.core.common.logs.ITraceWatcher;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class TimberTracer_Factory implements Factory<TimberTracer> {
    private final Provider<CCCErrorReportingTree> errorReportingTreeProvider;
    private final Provider<FirebaseErrorReportingTree> firebaseReportingTreeProvider;
    private final Provider<ITraceWatcher> traceWatcherProvider;

    private TimberTracer_Factory(Provider<CCCErrorReportingTree> provider, Provider<FirebaseErrorReportingTree> provider2, Provider<ITraceWatcher> provider3) {
        this.errorReportingTreeProvider = provider;
        this.firebaseReportingTreeProvider = provider2;
        this.traceWatcherProvider = provider3;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public TimberTracer get() {
        return newInstance(this.errorReportingTreeProvider.get(), this.firebaseReportingTreeProvider.get(), this.traceWatcherProvider.get());
    }

    public static TimberTracer_Factory create(Provider<CCCErrorReportingTree> provider, Provider<FirebaseErrorReportingTree> provider2, Provider<ITraceWatcher> provider3) {
        return new TimberTracer_Factory(provider, provider2, provider3);
    }

    public static TimberTracer newInstance(CCCErrorReportingTree cCCErrorReportingTree, FirebaseErrorReportingTree firebaseErrorReportingTree, ITraceWatcher iTraceWatcher) {
        return new TimberTracer(cCCErrorReportingTree, firebaseErrorReportingTree, iTraceWatcher);
    }
}
