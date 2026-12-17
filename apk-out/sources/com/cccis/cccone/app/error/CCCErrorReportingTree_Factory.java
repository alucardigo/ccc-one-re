package com.cccis.cccone.app.error;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class CCCErrorReportingTree_Factory implements Factory<CCCErrorReportingTree> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CCCErrorReportingTree get() {
        return newInstance();
    }

    public static CCCErrorReportingTree_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CCCErrorReportingTree newInstance() {
        return new CCCErrorReportingTree();
    }

    private static final class InstanceHolder {
        static final CCCErrorReportingTree_Factory INSTANCE = new CCCErrorReportingTree_Factory();

        private InstanceHolder() {
        }
    }
}
