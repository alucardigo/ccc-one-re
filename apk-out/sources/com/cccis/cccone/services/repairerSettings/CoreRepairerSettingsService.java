package com.cccis.cccone.services.repairerSettings;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.p002domainobjects.jumpstart.GetRepairerSettingResponse;
import com.cccis.cccone.p002domainobjects.repairer.RepairerSetting;
import com.cccis.framework.core.common.caching.FileSystemCache;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ICoreRepairerSettingsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0013J\n\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/services/repairerSettings/CoreRepairerSettingsService;", "Lcom/cccis/cccone/services/repairerSettings/ICoreRepairerSettingsService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "corePayrollMgmtApiProvider", "Lcom/cccis/cccone/app/net/OneCoreApiProvider;", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/FileSystemCache;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/app/net/OneCoreApiProvider;Lcom/cccis/framework/core/common/caching/FileSystemCache;)V", "repairerSettingCacheKey", "", "coreRepairerSettingApi", "Lcom/cccis/cccone/services/repairerSettings/CoreRepairerSettingsAPI;", "getRepairerSetting", "Lcom/cccis/cccone/domainobjects/repairer/RepairerSetting;", "id", "", "userId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedSetting", "setCachedData", "", "repairerSetting", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CoreRepairerSettingsService implements ICoreRepairerSettingsService {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final CoreRepairerSettingsAPI coreRepairerSettingApi;
    private final FileSystemCache<?> fileSystemCache;
    private final String repairerSettingCacheKey;

    public CoreRepairerSettingsService(AppViewModel appViewModel, OneCoreApiProvider corePayrollMgmtApiProvider, FileSystemCache<?> fileSystemCache) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(corePayrollMgmtApiProvider, "corePayrollMgmtApiProvider");
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        this.appViewModel = appViewModel;
        this.fileSystemCache = fileSystemCache;
        this.repairerSettingCacheKey = "repairerSetting_CacheKey";
        this.coreRepairerSettingApi = corePayrollMgmtApiProvider.provideCoreRepairerSettingApi();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.repairerSettings.CoreRepairerSettingsService$getRepairerSetting$2, reason: invalid class name */
    /* JADX INFO: compiled from: ICoreRepairerSettingsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/repairer/RepairerSetting;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.repairerSettings.CoreRepairerSettingsService$getRepairerSetting$2", f = "ICoreRepairerSettingsService.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, nl = {35}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RepairerSetting>, Object> {
        final /* synthetic */ int $id;
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$id = i;
            this.$userId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CoreRepairerSettingsService.this.new AnonymousClass2(this.$id, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RepairerSetting> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws GetRepairerSettingError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = CoreRepairerSettingsAPI.getEmployeePayrollInfo$default(CoreRepairerSettingsService.this.coreRepairerSettingApi, 0, this.$id, this.$userId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                GetRepairerSettingResponse getRepairerSettingResponse = (GetRepairerSettingResponse) obj;
                if (!CoreRepairerSettingsService.this.setCachedData(getRepairerSettingResponse.getRepairerSetting())) {
                    return null;
                }
                CoreRepairerSettingsService.this.appViewModel.setRepairerSetting(getRepairerSettingResponse.getRepairerSetting());
                return getRepairerSettingResponse.getRepairerSetting();
            } catch (Throwable th) {
                RepairerSetting cachedSetting = CoreRepairerSettingsService.this.getCachedSetting();
                if (cachedSetting != null) {
                    CoreRepairerSettingsService.this.appViewModel.setRepairerSetting(cachedSetting);
                    return cachedSetting;
                }
                throw new GetRepairerSettingError(th, "core:getRepairerSetting failed");
            }
        }
    }

    @Override // com.cccis.cccone.services.repairerSettings.ICoreRepairerSettingsService
    public Object getRepairerSetting(int i, int i2, Continuation<? super RepairerSetting> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, i2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RepairerSetting getCachedSetting() {
        Object obj = this.fileSystemCache.get(RepairerSetting.class, this.repairerSettingCacheKey);
        if (obj instanceof RepairerSetting) {
            return (RepairerSetting) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean setCachedData(RepairerSetting repairerSetting) {
        if (repairerSetting == null) {
            return false;
        }
        FileSystemCache<?> fileSystemCache = this.fileSystemCache;
        Intrinsics.checkNotNull(fileSystemCache, "null cannot be cast to non-null type com.cccis.framework.core.common.caching.FileSystemCache<com.cccis.cccone.domainobjects.repairer.RepairerSetting>");
        return fileSystemCache.put(this.repairerSettingCacheKey, repairerSetting);
    }
}
