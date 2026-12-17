package com.cccis.cccone.xrfmobile.services.data.base;

import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;

/* JADX INFO: compiled from: DataServiceBase.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/data/base/DataServiceBase;", "Lorg/koin/core/component/KoinComponent;", "Lkotlinx/coroutines/CoroutineScope;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;)V", "getEnvironmentSettingsService", "()Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class DataServiceBase implements KoinComponent, CoroutineScope {
    private final IEnvironmentSettingsService environmentSettingsService;

    public DataServiceBase(IEnvironmentSettingsService environmentSettingsService) {
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        this.environmentSettingsService = environmentSettingsService;
    }

    protected final IEnvironmentSettingsService getEnvironmentSettingsService() {
        return this.environmentSettingsService;
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    }
}
