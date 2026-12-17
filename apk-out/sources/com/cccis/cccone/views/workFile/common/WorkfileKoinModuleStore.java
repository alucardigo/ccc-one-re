package com.cccis.cccone.views.workFile.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.context.DefaultContextExtKt;
import org.koin.core.module.Module;

/* JADX INFO: compiled from: WorkfileKoinModuleStore.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u000bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/workFile/common/WorkfileKoinModuleStore;", "", "<init>", "()V", "activeWorkfileModule", "Lorg/koin/core/module/Module;", "registerActiveModule", "", "module", "clearActiveModule", "forceUnloadActiveModuleForTesting", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileKoinModuleStore {
    private static Module activeWorkfileModule;
    public static final WorkfileKoinModuleStore INSTANCE = new WorkfileKoinModuleStore();
    public static final int $stable = 8;

    private WorkfileKoinModuleStore() {
    }

    public final synchronized void registerActiveModule(Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        activeWorkfileModule = module;
    }

    public final synchronized void clearActiveModule(Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        if (activeWorkfileModule == module) {
            activeWorkfileModule = null;
        }
    }

    public final synchronized boolean forceUnloadActiveModuleForTesting() {
        Module module = activeWorkfileModule;
        if (module == null) {
            return false;
        }
        DefaultContextExtKt.unloadKoinModules(module);
        activeWorkfileModule = null;
        return true;
    }
}
