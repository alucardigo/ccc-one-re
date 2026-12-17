package com.cccis.cccone.services.settings;

import com.cccis.core.android.configuration.Setting;
import com.cccis.framework.core.android.configuration.ApplicationSettingsServiceImpl;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.ISecureFileSystemCache;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFApplicationSettingsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\u0018\u0010\n\u001a\u0012\u0012\u0002\b\u0003\u0018\u00010\u000bj\b\u0012\u0002\b\u0003\u0018\u0001`\fH\u0002J\u001a\u0010\r\u001a\u00020\u00072\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000fH\u0002¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/services/settings/RFApplicationSettingsService;", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsServiceImpl;", "fsCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "<init>", "(Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;)V", "initialize", "", "tryMigrateSettings", "trySetDefaultsForDebugBuilds", "readSettingsIntoMemory", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "persistSettings", "list", "", "Lcom/cccis/framework/core/android/configuration/Setting;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RFApplicationSettingsService extends ApplicationSettingsServiceImpl {
    public static final int $stable = 8;

    private final void trySetDefaultsForDebugBuilds() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public RFApplicationSettingsService(SecureFileSystemCache<?> fsCache) {
        super(fsCache);
        Intrinsics.checkNotNullParameter(fsCache, "fsCache");
    }

    @Override // com.cccis.framework.core.android.configuration.ApplicationSettingsServiceImpl, com.cccis.framework.core.android.configuration.ApplicationSettingsService
    public void initialize() {
        tryMigrateSettings();
        super.initialize();
        trySetDefaultsForDebugBuilds();
    }

    private final void tryMigrateSettings() {
        Object syncLock = ApplicationSettingsServiceImpl.syncLock;
        Intrinsics.checkNotNullExpressionValue(syncLock, "syncLock");
        synchronized (syncLock) {
            ArrayList<?> settingsIntoMemory = readSettingsIntoMemory();
            ArrayList arrayList = new ArrayList();
            if (settingsIntoMemory != null) {
                for (Object obj : settingsIntoMemory) {
                    Setting setting = obj instanceof Setting ? (Setting) obj : null;
                    if (setting != null) {
                        arrayList.add(setting);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(RFApplicationSettingsServiceKt.toNewTemplate((Setting) it.next()));
                }
                ArrayList arrayList4 = arrayList3;
                persistSettings(arrayList4);
                Tracer.traceInfo("migrated " + arrayList4.size() + " settings to new class template", new Object[0]);
            } else {
                Tracer.traceVerbose("no settings to migrate", new Object[0]);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ArrayList<?> readSettingsIntoMemory() {
        return (ArrayList) this.fileSystemCache.get(Object[].class, getPersistenceKey());
    }

    private final void persistSettings(List<? extends com.cccis.framework.core.android.configuration.Setting<?>> list) {
        ISecureFileSystemCache iSecureFileSystemCache = this.fileSystemCache;
        Intrinsics.checkNotNull(iSecureFileSystemCache, "null cannot be cast to non-null type com.cccis.framework.core.common.caching.SecureFileSystemCache<kotlin.collections.List<*>>");
        ((SecureFileSystemCache) iSecureFileSystemCache).put(getPersistenceKey(), list);
    }
}
