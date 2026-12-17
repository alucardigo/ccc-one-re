package com.cccis.cccone.services.referenceData;

import com.cccis.cccone.events.UserAuthenticatedEvent;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.p002domainobjects.ClientFeature;
import com.cccis.cccone.p002domainobjects.ClientUrl;
import com.cccis.cccone.p002domainobjects.NoteType;
import com.cccis.cccone.p002domainobjects.ReferenceData;
import com.cccis.cccone.p002domainobjects.ReferenceDataEntry;
import com.cccis.cccone.p002domainobjects.ReferenceDataRequest;
import com.cccis.cccone.p002domainobjects.ReferenceDataRequestItem;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import com.cccis.cccone.p002domainobjects.RepairFacilityReferenceData;
import com.cccis.cccone.p002domainobjects.WorkerHeader;
import com.cccis.cccone.p002domainobjects.WorkerTaskType;
import com.cccis.cccone.p002domainobjects.referenceData.VendorReferenceData;
import com.cccis.cccone.p002domainobjects.repairMethods.RepairMethodsMakeData;
import com.cccis.cccone.p002domainobjects.repairer.RFAppPartAccount;
import com.cccis.cccone.p002domainobjects.requiredField.InputFieldCategory;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ReferenceDataServiceImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u001e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0019J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u001b\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0018\u0010!\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0018\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\rH\u0002J\u0012\u0010'\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010(\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006*"}, d2 = {"Lcom/cccis/cccone/services/referenceData/ReferenceDataServiceImpl;", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "referenceDataRestApi", "Lcom/cccis/cccone/services/referenceData/ReferenceDataRestApi;", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "eventBus", "Lcom/squareup/otto/Bus;", "<init>", "(Lcom/cccis/cccone/services/referenceData/ReferenceDataRestApi;Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;Lcom/squareup/otto/Bus;)V", "value", "Lcom/cccis/cccone/domainobjects/ReferenceData;", "cachedReferenceData", "getCachedReferenceData", "()Lcom/cccis/cccone/domainobjects/ReferenceData;", "onUserAuthenticated", "", "event", "Lcom/cccis/cccone/events/UserAuthenticatedEvent;", "getAllReferenceDataAsync", "repairerId", "", "repairFacilityID", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItemList", "", "T", "referenceDataType", "Lcom/cccis/cccone/domainobjects/ReferenceDataType;", "activeOnly", "", "getReferenceDataRequest", "Lcom/cccis/cccone/domainobjects/ReferenceDataRequest;", "onGetAllReferenceDataCompleted", "referenceData", "mergeData", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "loadFromCache", "cacheReferenceData", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReferenceDataServiceImpl implements ReferenceDataService {
    private static final String REFERENCE_DATE_KEY = "ReferenceData";
    private final AuthenticationResponseProvider authenticationResponseProvider;
    private ReferenceData cachedReferenceData;
    private final Bus eventBus;
    private final SecureFileSystemCache<?> fileSystemCache;
    private final ReferenceDataRestApi referenceDataRestApi;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ReferenceDataServiceImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReferenceDataType.values().length];
            try {
                iArr[ReferenceDataType.REFERENCE_DATA_TYPE_NOTE_TYPES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReferenceDataType.REFERENCE_DATA_TYPE_TASK_ASSIGNABLE_EMPLOYEES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReferenceDataType.REFERENCE_DATA_TYPE_CLIENT_URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReferenceDataType.REFERENCE_DATA_TYPE_REPAIR_FACILITIES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ReferenceDataType.REFERENCE_DATA_TYPE_CLIENT_FEATURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ReferenceDataType.REFERENCE_DATA_TYPE_WORKER_TASK_TYPES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ReferenceDataType.REFERENCE_DATA_TYPE_REPAIR_METHODS_MAKE_DATA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ReferenceDataType.REFERENCE_DATA_TYPE_INPUT_FIELD_CATEGORY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ReferenceDataType.REFERENCE_DATA_TYPE_VENDORS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ReferenceDataType.REFERENCE_DATA_TYPE_PART_ACCOUNTS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public ReferenceDataServiceImpl(ReferenceDataRestApi referenceDataRestApi, AuthenticationResponseProvider authenticationResponseProvider, SecureFileSystemCache<?> fileSystemCache, Bus eventBus) {
        Intrinsics.checkNotNullParameter(referenceDataRestApi, "referenceDataRestApi");
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "authenticationResponseProvider");
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        this.referenceDataRestApi = referenceDataRestApi;
        this.authenticationResponseProvider = authenticationResponseProvider;
        this.fileSystemCache = fileSystemCache;
        this.eventBus = eventBus;
        eventBus.register(this);
        if (authenticationResponseProvider.getAuthenticationResponse() != null) {
            AuthenticationResponse authenticationResponse = authenticationResponseProvider.getAuthenticationResponse();
            Intrinsics.checkNotNull(authenticationResponse);
            this.cachedReferenceData = loadFromCache(authenticationResponse.repairer.id);
        }
    }

    @Override // com.cccis.cccone.services.referenceData.ReferenceDataService
    public ReferenceData getCachedReferenceData() {
        return this.cachedReferenceData;
    }

    @Subscribe
    public final void onUserAuthenticated(UserAuthenticatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.cachedReferenceData = loadFromCache(event.getAuthenticationResponse().repairer.id);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl$getAllReferenceDataAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: ReferenceDataServiceImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/ReferenceData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl$getAllReferenceDataAsync$2", f = "ReferenceDataServiceImpl.kt", i = {0, 0}, l = {59}, m = "invokeSuspend", n = {"request", "userID"}, nl = {60}, s = {"L$0", "J$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ReferenceData>, Object> {
        final /* synthetic */ int $repairFacilityID;
        final /* synthetic */ int $repairerId;
        long J$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$repairerId = i;
            this.$repairFacilityID = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReferenceDataServiceImpl.this.new AnonymousClass2(this.$repairerId, this.$repairFacilityID, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ReferenceData> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReferenceDataRequest referenceDataRequest = ReferenceDataServiceImpl.this.getReferenceDataRequest(this.$repairerId, this.$repairFacilityID);
                long j = ReferenceDataServiceImpl.this.authenticationResponseProvider.requireAuthenticationResponse().userID;
                Tracer.traceDebug("getting ReferenceData for repairer: %d, repairFacilityID: %d, userID: %d", Boxing.boxInt(this.$repairerId), Boxing.boxInt(this.$repairFacilityID), Boxing.boxLong(j));
                this.L$0 = SpillingKt.nullOutSpilledVariable(referenceDataRequest);
                this.J$0 = j;
                this.label = 1;
                obj = ReferenceDataServiceImpl.this.referenceDataRestApi.getReferenceDataAsync(referenceDataRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ApiResult apiResult = (ApiResult) obj;
            if (apiResult.response == 0) {
                throw new CCCException("ReferenceData is null", null, 2, null);
            }
            ReferenceDataServiceImpl referenceDataServiceImpl = ReferenceDataServiceImpl.this;
            TResponse tresponse = apiResult.response;
            Intrinsics.checkNotNull(tresponse);
            referenceDataServiceImpl.onGetAllReferenceDataCompleted((ReferenceData) tresponse, this.$repairerId);
            TResponse tresponse2 = apiResult.response;
            Intrinsics.checkNotNull(tresponse2);
            return tresponse2;
        }
    }

    @Override // com.cccis.cccone.services.referenceData.ReferenceDataService
    public Object getAllReferenceDataAsync(int i, int i2, Continuation<? super ReferenceData> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, i2, null), continuation);
    }

    @Override // com.cccis.cccone.services.referenceData.ReferenceDataService
    /* JADX INFO: renamed from: getItemList */
    public <T> List<T> mo10966getItemList(ReferenceDataType referenceDataType, final boolean activeOnly) {
        ArrayList<WorkerHeader> arrayList;
        Intrinsics.checkNotNullParameter(referenceDataType, "referenceDataType");
        ArrayList arrayList2 = new ArrayList();
        if (getCachedReferenceData() != null) {
            switch (WhenMappings.$EnumSwitchMapping$0[referenceDataType.ordinal()]) {
                case 1:
                    ReferenceData cachedReferenceData = getCachedReferenceData();
                    Intrinsics.checkNotNull(cachedReferenceData);
                    Collection collectionWhere = CollectionUtil.where(cachedReferenceData.noteTypes.items, new Predicate() { // from class: com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl$$ExternalSyntheticLambda2
                        @Override // com.cccis.framework.core.common.collections.Predicate
                        public final boolean filter(Object obj) {
                            return ReferenceDataServiceImpl.getItemList$lambda$0(activeOnly, (NoteType) obj);
                        }
                    });
                    Intrinsics.checkNotNull(collectionWhere, "null cannot be cast to non-null type kotlin.collections.List<T of com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl.getItemList>");
                    arrayList = (List) collectionWhere;
                    break;
                case 2:
                    ReferenceData cachedReferenceData2 = getCachedReferenceData();
                    Intrinsics.checkNotNull(cachedReferenceData2);
                    ArrayList<WorkerHeader> arrayList3 = cachedReferenceData2.workerHeaders.items;
                    Intrinsics.checkNotNull(arrayList3, "null cannot be cast to non-null type kotlin.collections.List<T of com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl.getItemList>");
                    arrayList = arrayList3;
                    break;
                case 3:
                    ReferenceData cachedReferenceData3 = getCachedReferenceData();
                    Intrinsics.checkNotNull(cachedReferenceData3);
                    ArrayList<ClientUrl> arrayList4 = cachedReferenceData3.clientUrls.items;
                    Intrinsics.checkNotNull(arrayList4, "null cannot be cast to non-null type kotlin.collections.List<T of com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl.getItemList>");
                    arrayList = arrayList4;
                    break;
                case 4:
                    ReferenceData cachedReferenceData4 = getCachedReferenceData();
                    Intrinsics.checkNotNull(cachedReferenceData4);
                    if (cachedReferenceData4.repairFacilities != null) {
                        ReferenceData cachedReferenceData5 = getCachedReferenceData();
                        Intrinsics.checkNotNull(cachedReferenceData5);
                        ArrayList<RepairFacilityReferenceData> arrayList5 = cachedReferenceData5.repairFacilities.items;
                        Intrinsics.checkNotNull(arrayList5, "null cannot be cast to non-null type kotlin.collections.List<T of com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl.getItemList>");
                        arrayList = arrayList5;
                    } else {
                        arrayList = null;
                    }
                    break;
                case 5:
                    ReferenceData cachedReferenceData6 = getCachedReferenceData();
                    Intrinsics.checkNotNull(cachedReferenceData6);
                    ArrayList<ClientFeature> arrayList6 = cachedReferenceData6.clientFeatures.items;
                    Intrinsics.checkNotNull(arrayList6, "null cannot be cast to non-null type kotlin.collections.List<T of com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl.getItemList>");
                    arrayList = arrayList6;
                    break;
                case 6:
                    ReferenceData cachedReferenceData7 = getCachedReferenceData();
                    Intrinsics.checkNotNull(cachedReferenceData7);
                    ArrayList<WorkerTaskType> arrayList7 = cachedReferenceData7.workerTaskTypes.items;
                    Intrinsics.checkNotNull(arrayList7, "null cannot be cast to non-null type kotlin.collections.List<T of com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl.getItemList>");
                    arrayList = arrayList7;
                    break;
                case 7:
                    ReferenceData cachedReferenceData8 = getCachedReferenceData();
                    Intrinsics.checkNotNull(cachedReferenceData8);
                    ArrayList<RepairMethodsMakeData> arrayList8 = cachedReferenceData8.makeData.items;
                    Intrinsics.checkNotNull(arrayList8, "null cannot be cast to non-null type kotlin.collections.List<T of com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl.getItemList>");
                    arrayList = arrayList8;
                    break;
                case 8:
                    ReferenceData cachedReferenceData9 = getCachedReferenceData();
                    Intrinsics.checkNotNull(cachedReferenceData9);
                    ArrayList<InputFieldCategory> arrayList9 = cachedReferenceData9.inputFieldCategories.items;
                    Intrinsics.checkNotNull(arrayList9, "null cannot be cast to non-null type kotlin.collections.List<T of com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl.getItemList>");
                    arrayList = arrayList9;
                    break;
                case 9:
                    ReferenceData cachedReferenceData10 = getCachedReferenceData();
                    Intrinsics.checkNotNull(cachedReferenceData10);
                    ArrayList<VendorReferenceData> arrayList10 = cachedReferenceData10.vendors.items;
                    Intrinsics.checkNotNull(arrayList10, "null cannot be cast to non-null type kotlin.collections.List<T of com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl.getItemList>");
                    arrayList = arrayList10;
                    break;
                case 10:
                    ReferenceData cachedReferenceData11 = getCachedReferenceData();
                    Intrinsics.checkNotNull(cachedReferenceData11);
                    ArrayList<RFAppPartAccount> arrayList11 = cachedReferenceData11.partAccounts.items;
                    Intrinsics.checkNotNull(arrayList11, "null cannot be cast to non-null type kotlin.collections.List<T of com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl.getItemList>");
                    arrayList = arrayList11;
                    break;
            }
            if (arrayList != null) {
                return arrayList;
            }
        }
        return arrayList2;
    }

    static final boolean getItemList$lambda$0(boolean z, NoteType noteType) {
        Intrinsics.checkNotNullParameter(noteType, "<destruct>");
        boolean isActive = noteType.getIsActive();
        String noteCategoryDescription = noteType.getNoteCategoryDescription();
        if (noteType.getIsNoteCategoryBrowseable()) {
            return (!z || isActive) && !StringsKt.equals(noteCategoryDescription, "ESTIMATE REVIEW", true);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReferenceDataRequest getReferenceDataRequest(int repairerId, int repairFacilityID) {
        ReferenceDataEntry<VendorReferenceData> referenceDataEntry;
        ReferenceDataEntry<WorkerTaskType> referenceDataEntry2;
        ReferenceDataEntry<ClientUrl> referenceDataEntry3;
        ReferenceDataEntry<WorkerHeader> referenceDataEntry4;
        ReferenceDataEntry<NoteType> referenceDataEntry5;
        long j = this.authenticationResponseProvider.requireAuthenticationResponse().userID;
        Tracer.traceDebug("getting ReferenceData for repairer: %d, repairFacilityID: %d, userID: %d", Integer.valueOf(repairerId), Integer.valueOf(repairFacilityID), Long.valueOf(j));
        ReferenceDataRequest referenceDataRequest = new ReferenceDataRequest();
        ArrayList<ReferenceDataRequestItem> items = referenceDataRequest.items;
        Intrinsics.checkNotNullExpressionValue(items, "items");
        ReferenceDataType referenceDataType = ReferenceDataType.REFERENCE_DATA_TYPE_NOTE_TYPES;
        ReferenceData cachedReferenceData = getCachedReferenceData();
        items.add(new ReferenceDataRequestItem(referenceDataType, (cachedReferenceData == null || (referenceDataEntry5 = cachedReferenceData.noteTypes) == null) ? null : referenceDataEntry5.modifiedDateTime));
        ReferenceDataType referenceDataType2 = ReferenceDataType.REFERENCE_DATA_TYPE_TASK_ASSIGNABLE_EMPLOYEES;
        ReferenceData cachedReferenceData2 = getCachedReferenceData();
        items.add(new ReferenceDataRequestItem(referenceDataType2, (cachedReferenceData2 == null || (referenceDataEntry4 = cachedReferenceData2.workerHeaders) == null) ? null : referenceDataEntry4.modifiedDateTime, Integer.valueOf(repairFacilityID)));
        ReferenceDataType referenceDataType3 = ReferenceDataType.REFERENCE_DATA_TYPE_CLIENT_URL;
        ReferenceData cachedReferenceData3 = getCachedReferenceData();
        items.add(new ReferenceDataRequestItem(referenceDataType3, (cachedReferenceData3 == null || (referenceDataEntry3 = cachedReferenceData3.clientUrls) == null) ? null : referenceDataEntry3.modifiedDateTime, Integer.valueOf(repairFacilityID), Long.valueOf(j)));
        items.add(new ReferenceDataRequestItem(ReferenceDataType.REFERENCE_DATA_TYPE_REPAIR_FACILITIES, null, Integer.valueOf(repairFacilityID), Long.valueOf(j)));
        items.add(new ReferenceDataRequestItem(ReferenceDataType.REFERENCE_DATA_TYPE_CLIENT_FEATURE, null, Integer.valueOf(repairFacilityID), Long.valueOf(j)));
        ReferenceDataType referenceDataType4 = ReferenceDataType.REFERENCE_DATA_TYPE_WORKER_TASK_TYPES;
        ReferenceData cachedReferenceData4 = getCachedReferenceData();
        items.add(new ReferenceDataRequestItem(referenceDataType4, (cachedReferenceData4 == null || (referenceDataEntry2 = cachedReferenceData4.workerTaskTypes) == null) ? null : referenceDataEntry2.modifiedDateTime, Integer.valueOf(repairFacilityID), Long.valueOf(j)));
        items.add(new ReferenceDataRequestItem(ReferenceDataType.REFERENCE_DATA_TYPE_REPAIR_METHODS_MAKE_DATA, null, null));
        items.add(new ReferenceDataRequestItem(ReferenceDataType.REFERENCE_DATA_TYPE_INPUT_FIELD_CATEGORY, null));
        ReferenceDataType referenceDataType5 = ReferenceDataType.REFERENCE_DATA_TYPE_VENDORS;
        ReferenceData cachedReferenceData5 = getCachedReferenceData();
        items.add(new ReferenceDataRequestItem(referenceDataType5, (cachedReferenceData5 == null || (referenceDataEntry = cachedReferenceData5.vendors) == null) ? null : referenceDataEntry.modifiedDateTime, Integer.valueOf(repairFacilityID)));
        items.add(new ReferenceDataRequestItem(ReferenceDataType.REFERENCE_DATA_TYPE_PART_ACCOUNTS, null, null));
        return referenceDataRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onGetAllReferenceDataCompleted(ReferenceData referenceData, int repairerId) {
        mergeData(referenceData);
        cacheReferenceData(repairerId);
        Tracer.traceDebug("updated ReferenceData (merged, cached) posting event ReferenceDataLoadedEvent", new Object[0]);
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.eventBus.post(new ReferenceDataLoadedEvent());
            }
        });
    }

    private final void mergeData(ReferenceData data) {
        try {
            if (getCachedReferenceData() == null) {
                this.cachedReferenceData = data;
                return;
            }
            ReferenceData cachedReferenceData = getCachedReferenceData();
            Intrinsics.checkNotNull(cachedReferenceData);
            Companion companion = INSTANCE;
            cachedReferenceData.noteTypes = companion.mergeReferenceDataEntry(data.noteTypes, cachedReferenceData.noteTypes);
            cachedReferenceData.workerHeaders = companion.mergeReferenceDataEntry(data.workerHeaders, cachedReferenceData.workerHeaders);
            cachedReferenceData.clientUrls = companion.mergeReferenceDataEntry(data.clientUrls, cachedReferenceData.clientUrls);
            cachedReferenceData.repairFacilities = companion.mergeReferenceDataEntry(data.repairFacilities, cachedReferenceData.repairFacilities);
            cachedReferenceData.clientFeatures = companion.mergeReferenceDataEntry(data.clientFeatures, cachedReferenceData.clientFeatures);
            cachedReferenceData.workerTaskTypes = companion.mergeReferenceDataEntry(data.workerTaskTypes, cachedReferenceData.workerTaskTypes);
            cachedReferenceData.makeData = companion.mergeReferenceDataEntry(data.makeData, cachedReferenceData.makeData);
            cachedReferenceData.inputFieldCategories = companion.mergeReferenceDataEntry(data.inputFieldCategories, cachedReferenceData.inputFieldCategories);
            cachedReferenceData.vendors = companion.mergeReferenceDataEntry(data.vendors, cachedReferenceData.vendors);
            cachedReferenceData.partAccounts = companion.mergeReferenceDataEntry(data.partAccounts, cachedReferenceData.partAccounts);
            if (data.repairFacilities != null) {
                data.repairFacilities.items.forEach(new Consumer() { // from class: com.cccis.cccone.services.referenceData.ReferenceDataServiceImpl$$ExternalSyntheticLambda1
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ReferenceDataServiceImpl.mergeData$lambda$1((RepairFacilityReferenceData) obj);
                    }
                });
            }
        } catch (Throwable th) {
            Tracer.traceError(th, "Failed to merge reference data", new Object[0]);
        }
    }

    static final void mergeData$lambda$1(RepairFacilityReferenceData repairFacility) {
        Intrinsics.checkNotNullParameter(repairFacility, "repairFacility");
        if (repairFacility.repairFacilityID == 0) {
            Tracer.traceError(new CCCException("Invalid repair facility Id", null, 2, null), "Repair Facility ID is 0 for " + repairFacility.name, new Object[0]);
        }
    }

    private final ReferenceData loadFromCache(int repairerId) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%s.%d", Arrays.copyOf(new Object[]{REFERENCE_DATE_KEY, Integer.valueOf(repairerId)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return (ReferenceData) this.fileSystemCache.get(ReferenceData.class, str);
    }

    private final void cacheReferenceData(int repairerId) {
        if (getCachedReferenceData() == null) {
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%s.%d", Arrays.copyOf(new Object[]{REFERENCE_DATE_KEY, Integer.valueOf(repairerId)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SecureFileSystemCache<?> secureFileSystemCache = this.fileSystemCache;
        Intrinsics.checkNotNull(secureFileSystemCache, "null cannot be cast to non-null type com.cccis.framework.core.common.caching.SecureFileSystemCache<com.cccis.cccone.domainobjects.ReferenceData>");
        ReferenceData cachedReferenceData = getCachedReferenceData();
        Intrinsics.checkNotNull(cachedReferenceData);
        secureFileSystemCache.put(str, cachedReferenceData);
    }

    /* JADX INFO: compiled from: ReferenceDataServiceImpl.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0006\u001a\n\u0012\u0004\u0012\u0002H\b\u0018\u00010\u0007\"\u0004\b\u0000\u0010\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u0002H\b\u0018\u00010\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u0002H\b\u0018\u00010\u0007H\u0002J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/services/referenceData/ReferenceDataServiceImpl$Companion;", "", "<init>", "()V", "REFERENCE_DATE_KEY", "", "mergeReferenceDataEntry", "Lcom/cccis/cccone/domainobjects/ReferenceDataEntry;", "T", "source", "destination", "getModifiedDate", "Ljava/util/Date;", "entry", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <T> ReferenceDataEntry<T> mergeReferenceDataEntry(ReferenceDataEntry<T> source, ReferenceDataEntry<T> destination) {
            ArrayList<T> arrayList;
            ArrayList<T> arrayList2;
            if (source == null) {
                return destination;
            }
            if (destination == null) {
                destination = new ReferenceDataEntry<>();
                destination.type = source.type;
            }
            if (destination != null && (arrayList2 = destination.items) != null) {
                arrayList2.clear();
            }
            if (destination != null && (arrayList = destination.items) != null) {
                arrayList.addAll(source.items);
            }
            if (destination != null) {
                destination.modifiedDateTime = source.modifiedDateTime;
            }
            return destination;
        }

        private final Date getModifiedDate(ReferenceDataEntry<?> entry) {
            if (entry != null) {
                return entry.modifiedDateTime;
            }
            return null;
        }
    }
}
