package com.cccis.cccone.xrfmobile.services.vendor;

import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.random.Random;

/* JADX INFO: compiled from: MockVendorsService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/vendor/MockVendorsService;", "Lcom/cccis/cccone/xrfmobile/services/vendor/IVendorService;", "<init>", "()V", "getVendorsByRepairOrder", "", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "repairOrderId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createMockVendor", "generateRandomVendorName", "", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MockVendorsService implements IVendorService {
    @Override // com.cccis.cccone.xrfmobile.services.vendor.IVendorService
    public Object getVendorsByRepairOrder(long j, Continuation<? super List<Vendor>> continuation) {
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < 3; i++) {
            arrayList.add(createMockVendor());
        }
        return arrayList;
    }

    private final Vendor createMockVendor() {
        return new Vendor(1L, generateRandomVendorName(), "http://vendor1.com", "contact@vendor1.com", "ACC123", 30, 5, 10.0d, 2.0d, "Thank you for your business", 5.0d, 15.0d, InvoicePaymentType.CreditCard, true, true, false, false, false, false, false, true, false, false, null, null, true, "notify@vendor1.com", null, null, "Preferred vendor", Random.INSTANCE.nextBoolean(), "Main Location", 1, 1, 1, false);
    }

    private final String generateRandomVendorName() {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"Quick", "Bright", "Shiny", "Fast", "Reliable", "Trusty", "Prime", "Elite", "Top", "Super"});
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"Car Parts", "Auto Parts", "Vehicle Parts", "Motor Parts", "Engine Parts", "Spare Parts", "Replacement Parts", "Performance Parts", "OEM Parts", "Aftermarket Parts"});
        return CollectionsKt.random(listListOf, Random.INSTANCE) + ServerSentEventKt.SPACE + CollectionsKt.random(listListOf2, Random.INSTANCE);
    }
}
