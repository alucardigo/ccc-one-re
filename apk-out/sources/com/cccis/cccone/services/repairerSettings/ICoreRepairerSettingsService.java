package com.cccis.cccone.services.repairerSettings;

import com.cccis.cccone.p002domainobjects.repairer.RepairerSetting;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ICoreRepairerSettingsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/repairerSettings/ICoreRepairerSettingsService;", "", "getRepairerSetting", "Lcom/cccis/cccone/domainobjects/repairer/RepairerSetting;", "id", "", "userId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICoreRepairerSettingsService {
    Object getRepairerSetting(int i, int i2, Continuation<? super RepairerSetting> continuation);
}
