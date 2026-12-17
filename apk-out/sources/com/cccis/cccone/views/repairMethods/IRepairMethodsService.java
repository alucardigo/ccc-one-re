package com.cccis.cccone.views.repairMethods;

import com.cccis.cccone.p002domainobjects.ClientUrl;
import com.cccis.cccone.p002domainobjects.ReferenceDataEntry;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RepairMethodsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nH&J\b\u0010\u000b\u001a\u00020\fH&J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H¦@¢\u0006\u0002\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;", "", "isFeatureEnabled", "", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "hasFeatureCode", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "vehicleValidator", "Lkotlin/Function1;", "getScriptFileContents", "", "downloadScriptFileAsync", "", "clientUrlChanged", "clientUrls", "Lcom/cccis/cccone/domainobjects/ReferenceDataEntry;", "Lcom/cccis/cccone/domainobjects/ClientUrl;", "(ZLcom/cccis/cccone/domainobjects/ReferenceDataEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IRepairMethodsService {
    Object downloadScriptFileAsync(boolean z, ReferenceDataEntry<ClientUrl> referenceDataEntry, Continuation<? super Unit> continuation);

    String getScriptFileContents();

    boolean isFeatureEnabled(Vehicle vehicle, boolean hasFeatureCode, IClientFeatureService clientFeatureService, Function1<? super Vehicle, Boolean> vehicleValidator);

    /* JADX INFO: compiled from: RepairMethodsService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean isFeatureEnabled$default(IRepairMethodsService iRepairMethodsService, Vehicle vehicle, boolean z, IClientFeatureService iClientFeatureService, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isFeatureEnabled");
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        return iRepairMethodsService.isFeatureEnabled(vehicle, z, iClientFeatureService, function1);
    }
}
