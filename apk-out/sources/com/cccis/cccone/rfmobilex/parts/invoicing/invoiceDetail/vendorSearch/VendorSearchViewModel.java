package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch;

import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.vendor.IVendorService;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VendorSearchViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u001c\u001a\u00020\u001dH\u0094@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u000bJ\u0016\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020\u001dJ\u000e\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR6\u0010\u0010\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchModel;", "vendorService", "Lcom/cccis/cccone/xrfmobile/services/vendor/IVendorService;", "vendorSearchModelFactory", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchModelFactory;", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchModel;Lcom/cccis/cccone/xrfmobile/services/vendor/IVendorService;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchModelFactory;)V", "emptySearchResultsTitle", "", "getEmptySearchResultsTitle", "()Ljava/lang/String;", "emptySearchResultsSubTitle", "getEmptySearchResultsSubTitle", "vendorsByROCache", "Ljava/util/HashMap;", "", "", "Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;", "Lkotlin/collections/HashMap;", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FirebaseAnalytics.Event.SEARCH, "criteria", "searchRepairOrderVendors", "repairOrderId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "onVendorSelected", "vendor", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VendorSearchViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<VendorSearchModel> _model;
    private final String emptySearchResultsSubTitle;
    private final String emptySearchResultsTitle;
    private final StateFlow<VendorSearchModel> model;
    private final VendorSearchModelFactory vendorSearchModelFactory;
    private final IVendorService vendorService;
    private final HashMap<Long, List<VendorModel>> vendorsByROCache;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: VendorSearchViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewModel", f = "VendorSearchViewModel.kt", i = {}, l = {26}, m = "onActivated", n = {}, nl = {27}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendorSearchViewModel.this.onActivated(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewModel$searchRepairOrderVendors$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorSearchViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewModel", f = "VendorSearchViewModel.kt", i = {0, 0}, l = {46}, m = "searchRepairOrderVendors", n = {"cachedVendors", "repairOrderId"}, nl = {47}, s = {"L$0", "J$0"}, v = 2)
    static final class C08801 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08801(Continuation<? super C08801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendorSearchViewModel.this.searchRepairOrderVendors(0L, this);
        }
    }

    public VendorSearchViewModel(VendorSearchModel vendorSearchModel, IVendorService vendorService, VendorSearchModelFactory vendorSearchModelFactory) {
        Intrinsics.checkNotNullParameter(vendorService, "vendorService");
        Intrinsics.checkNotNullParameter(vendorSearchModelFactory, "vendorSearchModelFactory");
        this.vendorService = vendorService;
        this.vendorSearchModelFactory = vendorSearchModelFactory;
        this.emptySearchResultsTitle = "No results found";
        this.emptySearchResultsSubTitle = "Try searching by different criteria";
        this.vendorsByROCache = new HashMap<>();
        if (vendorSearchModel == null) {
            vendorSearchModel = new VendorSearchModel((List) null, (List) null, (VendorModel) null, (List) null, 15, (DefaultConstructorMarker) null);
        }
        MutableStateFlow<VendorSearchModel> MutableStateFlow = StateFlowKt.MutableStateFlow(vendorSearchModel);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ VendorSearchViewModel(VendorSearchModel vendorSearchModel, IVendorService iVendorService, VendorSearchModelFactory vendorSearchModelFactory, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : vendorSearchModel, iVendorService, vendorSearchModelFactory);
    }

    public final String getEmptySearchResultsTitle() {
        return this.emptySearchResultsTitle;
    }

    public final String getEmptySearchResultsSubTitle() {
        return this.emptySearchResultsSubTitle;
    }

    public final StateFlow<VendorSearchModel> getModel() {
        return this.model;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected Object onActivated(Continuation<? super Unit> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        MutableStateFlow mutableStateFlow;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<VendorSearchModel> mutableStateFlow2 = this._model;
            VendorSearchModelFactory vendorSearchModelFactory = this.vendorSearchModelFactory;
            anonymousClass1.L$0 = mutableStateFlow2;
            anonymousClass1.label = 1;
            Object objCreateInstance$parts = vendorSearchModelFactory.createInstance$parts(anonymousClass1);
            if (objCreateInstance$parts == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objCreateInstance$parts;
            mutableStateFlow = mutableStateFlow2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableStateFlow = (MutableStateFlow) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableStateFlow.setValue(obj);
        return Unit.INSTANCE;
    }

    public final void search(String criteria) {
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        List<VendorModel> vendors = this._model.getValue().getVendors();
        ArrayList arrayList = new ArrayList();
        for (Object obj : vendors) {
            String lowerCase = ((VendorModel) obj).getName().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = criteria.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        this._model.setValue(VendorSearchModel.copy$default(this.model.getValue(), null, null, null, arrayList, 7, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object searchRepairOrderVendors(long j, Continuation<? super Unit> continuation) throws Exception {
        C08801 c08801;
        if (continuation instanceof C08801) {
            c08801 = (C08801) continuation;
            if ((c08801.label & Integer.MIN_VALUE) != 0) {
                c08801.label -= Integer.MIN_VALUE;
            } else {
                c08801 = new C08801(continuation);
            }
        } else {
            c08801 = new C08801(continuation);
        }
        Object vendorsByRepairOrder = c08801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08801.label;
        if (i == 0) {
            ResultKt.throwOnFailure(vendorsByRepairOrder);
            List<VendorModel> list = this.vendorsByROCache.get(Boxing.boxLong(j));
            if (list != null) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Vendors found in cache for RO: " + j, null, 2, null);
                this._model.setValue(VendorSearchModel.copy$default(this.model.getValue(), null, list, null, null, 13, null));
                return Unit.INSTANCE;
            }
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Vendors NOT found in cache for RO: " + j + ".  Getting vendors...", null, 2, null);
            IVendorService iVendorService = this.vendorService;
            c08801.L$0 = SpillingKt.nullOutSpilledVariable(list);
            c08801.J$0 = j;
            c08801.label = 1;
            vendorsByRepairOrder = iVendorService.getVendorsByRepairOrder(j, c08801);
            if (vendorsByRepairOrder == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c08801.J$0;
            ResultKt.throwOnFailure(vendorsByRepairOrder);
        }
        List listSortedWith = CollectionsKt.sortedWith((Iterable) vendorsByRepairOrder, new Comparator() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewModel$searchRepairOrderVendors$$inlined$sortedBy$1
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
        ArrayList arrayList2 = arrayList;
        this.vendorsByROCache.put(Boxing.boxLong(j), arrayList2);
        this._model.setValue(VendorSearchModel.copy$default(this.model.getValue(), null, arrayList2, null, null, 13, null));
        return Unit.INSTANCE;
    }

    public final void clear() {
        this._model.setValue(VendorSearchModel.copy$default(this.model.getValue(), null, null, null, CollectionsKt.emptyList(), 7, null));
    }

    public final void onVendorSelected(VendorModel vendor) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        this._model.setValue(VendorSearchModel.copy$default(this.model.getValue(), null, null, vendor, null, 11, null));
    }
}
