package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch;

import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.common.services.ISharedReferenceDataService;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VendorSearchModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\tH\u0080@¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchModelFactory;", "", "referenceDataService", "Lcom/cccis/cccone/xrfmobile/common/services/ISharedReferenceDataService;", "appViewModel", "Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "<init>", "(Lcom/cccis/cccone/xrfmobile/common/services/ISharedReferenceDataService;Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;)V", "createInstance", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchModel;", "createInstance$parts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVendors", "", "Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VendorSearchModelFactory {
    private final SharedAppViewModel appViewModel;
    private final ISharedReferenceDataService referenceDataService;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchModelFactory$getVendors$1, reason: invalid class name */
    /* JADX INFO: compiled from: VendorSearchModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchModelFactory", f = "VendorSearchModelFactory.kt", i = {}, l = {19}, m = "getVendors", n = {}, nl = {23}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendorSearchModelFactory.this.getVendors(this);
        }
    }

    public VendorSearchModelFactory(ISharedReferenceDataService referenceDataService, SharedAppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.referenceDataService = referenceDataService;
        this.appViewModel = appViewModel;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object createInstance$parts(Continuation<? super VendorSearchModel> continuation) throws Exception {
        VendorSearchModelFactory$createInstance$1 vendorSearchModelFactory$createInstance$1;
        List list;
        List list2;
        if (continuation instanceof VendorSearchModelFactory$createInstance$1) {
            vendorSearchModelFactory$createInstance$1 = (VendorSearchModelFactory$createInstance$1) continuation;
            if ((vendorSearchModelFactory$createInstance$1.label & Integer.MIN_VALUE) != 0) {
                vendorSearchModelFactory$createInstance$1.label -= Integer.MIN_VALUE;
            } else {
                vendorSearchModelFactory$createInstance$1 = new VendorSearchModelFactory$createInstance$1(this, continuation);
            }
        } else {
            vendorSearchModelFactory$createInstance$1 = new VendorSearchModelFactory$createInstance$1(this, continuation);
        }
        Object vendors = vendorSearchModelFactory$createInstance$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = vendorSearchModelFactory$createInstance$1.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(vendors);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) vendorSearchModelFactory$createInstance$1.L$1;
                list = (List) vendorSearchModelFactory$createInstance$1.L$0;
                ResultKt.throwOnFailure(vendors);
            }
            return new VendorSearchModel(list, list2, null, (List) vendors);
        }
        ResultKt.throwOnFailure(vendors);
        vendorSearchModelFactory$createInstance$1.label = 1;
        vendors = getVendors(vendorSearchModelFactory$createInstance$1);
        if (vendors != coroutine_suspended) {
        }
        return coroutine_suspended;
        List list3 = (List) vendors;
        List listEmptyList = CollectionsKt.emptyList();
        vendorSearchModelFactory$createInstance$1.L$0 = list3;
        vendorSearchModelFactory$createInstance$1.L$1 = listEmptyList;
        vendorSearchModelFactory$createInstance$1.label = 2;
        Object vendors2 = getVendors(vendorSearchModelFactory$createInstance$1);
        if (vendors2 != coroutine_suspended) {
            list = list3;
            vendors = vendors2;
            list2 = listEmptyList;
            return new VendorSearchModel(list, list2, null, (List) vendors);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getVendors(Continuation<? super List<VendorModel>> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object vendors = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(vendors);
            ISharedReferenceDataService iSharedReferenceDataService = this.referenceDataService;
            Integer selectedRepairFacilityId = this.appViewModel.getSelectedRepairFacilityId();
            Intrinsics.checkNotNull(selectedRepairFacilityId);
            int iIntValue = selectedRepairFacilityId.intValue();
            anonymousClass1.label = 1;
            vendors = iSharedReferenceDataService.getVendors(false, iIntValue, anonymousClass1);
            if (vendors == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(vendors);
        }
        List listSortedWith = CollectionsKt.sortedWith((Iterable) vendors, new Comparator() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchModelFactory$getVendors$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((Vendor) t).getName(), ((Vendor) t2).getName());
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(VendorModel.INSTANCE.fromVendor((Vendor) it.next()));
        }
        return arrayList;
    }
}
