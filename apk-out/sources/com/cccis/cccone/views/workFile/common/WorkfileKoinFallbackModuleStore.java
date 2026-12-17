package com.cccis.cccone.views.workFile.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.context.DefaultContextExtKt;
import org.koin.core.module.Module;

/* JADX INFO: compiled from: WorkfileKoinFallbackModuleStore.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\nR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/workFile/common/WorkfileKoinFallbackModuleStore;", "", "<init>", "()V", "fallbackModule", "Lorg/koin/core/module/Module;", "isActive", "", "()Z", "register", "", "module", "unloadAndClear", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileKoinFallbackModuleStore {
    private static Module fallbackModule;
    public static final WorkfileKoinFallbackModuleStore INSTANCE = new WorkfileKoinFallbackModuleStore();
    public static final int $stable = 8;

    private WorkfileKoinFallbackModuleStore() {
    }

    public final synchronized boolean isActive() {
        return fallbackModule != null;
    }

    public final synchronized void register(Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        if (fallbackModule == null) {
            fallbackModule = module;
        }
    }

    public final synchronized void unloadAndClear() {
        Module module = fallbackModule;
        if (module != null) {
            DefaultContextExtKt.unloadKoinModules(module);
        }
        fallbackModule = null;
    }
}
