package com.cccis.cccone.views.workFile.areas.parts;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.cccis.cccone.app.async.IResult;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.Estimate;
import com.cccis.cccone.p002domainobjects.EstimateLineItem;
import com.cccis.cccone.p002domainobjects.ItemAccountType;
import com.cccis.cccone.p002domainobjects.PartLineItem;
import com.cccis.cccone.p002domainobjects.Parts;
import com.cccis.cccone.services.workfile.EstimateError;
import com.cccis.cccone.services.workfile.EstimateResult;
import com.cccis.cccone.services.workfile.IEstimateController;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.services.workfile.PartsError;
import com.cccis.cccone.services.workfile.PartsErrorType;
import com.cccis.cccone.services.workfile.PartsResult;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import com.cccis.framework.core.common.collections.ComparatorUtilKt;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import org.threeten.bp.LocalDate;

/* JADX INFO: compiled from: PartsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 U2\u00020\u00012\u00020\u00022\u00020\u0003:\u0005RSTUVB/\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010)\u001a\u00020*H\u0002J\f\u00102\u001a\b\u0012\u0004\u0012\u00020-0$J\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020-0$2\f\u00108\u001a\b\u0012\u0004\u0012\u00020-09H\u0002J\u0010\u0010:\u001a\u00020*2\u0006\u0010;\u001a\u00020\u0015H\u0016J\u0010\u0010@\u001a\u0004\u0018\u00010AH\u0096@¢\u0006\u0002\u0010BJ\u0010\u0010C\u001a\u0004\u0018\u00010AH\u0082@¢\u0006\u0002\u0010BJ\u001e\u0010D\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010G2\b\u0010H\u001a\u0004\u0018\u00010IH\u0002J\u0016\u0010J\u001a\u00020*2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J\u000e\u0010L\u001a\u00020MH\u0082@¢\u0006\u0002\u0010BJ\b\u0010N\u001a\u00020*H\u0014J\b\u0010P\u001a\u00020\u001bH\u0016J\b\u0010Q\u001a\u00020*H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u001dX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0$0,X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0$0/X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010<\u001a\u00020=¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u000e\u0010O\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/cccone/views/workFile/areas/parts/IPartsViewModel;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "workfileId", "", "userType", "Lcom/cccis/cccone/constants/EventNames$UserType;", "workfileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "estimateController", "Lcom/cccis/cccone/services/workfile/IEstimateController;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "<init>", "(JLcom/cccis/cccone/constants/EventNames$UserType;Lcom/cccis/cccone/services/workfile/IWorkfileService;Lcom/cccis/cccone/services/workfile/IEstimateController;Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "getUserType", "()Lcom/cccis/cccone/constants/EventNames$UserType;", "getEstimateController", "()Lcom/cccis/cccone/services/workfile/IEstimateController;", "selectedFilter", "Lcom/cccis/cccone/views/workFile/areas/parts/PartFilter;", "getSelectedFilter", "()Lcom/cccis/cccone/views/workFile/areas/parts/PartFilter;", "setSelectedFilter", "(Lcom/cccis/cccone/views/workFile/areas/parts/PartFilter;)V", "isNoPartsViewVisible", "", "noPartsErrorMessage", "", "errorText", "getErrorText", "()Ljava/lang/String;", "setErrorText", "(Ljava/lang/String;)V", "filteredViewModels", "", "Lcom/cccis/cccone/views/workFile/areas/parts/PartLineItemViewModel;", "unfilteredViewModels", "statusCounts", "Lcom/cccis/cccone/views/workFile/areas/parts/StatusCounts;", "notifyPartsLoaded", "", "mutablePartItems", "Landroidx/lifecycle/MutableLiveData;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartItemLifecycleModel;", "partItems", "Landroidx/lifecycle/LiveData;", "getPartItems", "()Landroidx/lifecycle/LiveData;", "getPartItemModels", "footerModelFactory", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsFooterViewModel$Factory;", "partItemModelFactory", "Lcom/cccis/cccone/views/workFile/areas/parts/PartLineItemViewModel$Factory;", "addHeaderAndFooter", "newLines", "", "applyFilter", "newFilter", "partsLoadRequestCompleted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getPartsLoadRequestCompleted", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "loadParts", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsOrEstimateError;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadPartsInternal", "updateModel", "Lcom/cccis/cccone/services/workfile/PartsError;", "parts", "Lcom/cccis/cccone/domainobjects/Parts;", "estimate", "Lcom/cccis/cccone/domainobjects/Estimate;", "updateStatusCounts", "models", "getParts", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewModel$PartsAndEstimateResult;", "onCleared", "disposed", "isDisposed", "dispose", "PartsAndEstimateResult", "ModelsAndErrors", "ModelsOrError", "Companion", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartsViewModel extends ViewModel implements IPartsViewModel, IDisposable {
    private boolean disposed;
    private String errorText;
    private final IEstimateController estimateController;
    private List<PartLineItemViewModel> filteredViewModels;
    private final PartsFooterViewModel.Factory footerModelFactory;
    private final MutableLiveData<List<PartItemLifecycleModel>> mutablePartItems;
    private final String noPartsErrorMessage;
    private final PartLineItemViewModel.Factory partItemModelFactory;
    private final LiveData<List<PartItemLifecycleModel>> partItems;
    private final AtomicBoolean partsLoadRequestCompleted;
    private PartFilter selectedFilter;
    private StatusCounts statusCounts;
    private List<PartLineItemViewModel> unfilteredViewModels;
    private final EventNames.UserType userType;
    private final long workfileId;
    private final IWorkfileService workfileService;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Comparator<PartLineItemViewModel> partsComparator = new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.parts.PartsViewModel$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return PartsViewModel.partsComparator$lambda$0((PartLineItemViewModel) obj, (PartLineItemViewModel) obj2);
        }
    };

    /* JADX INFO: compiled from: PartsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PartFilter.values().length];
            try {
                iArr[PartFilter.All.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PartFilter.NotOrdered.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PartFilter.Ordered.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PartFilter.Received.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PartStatus.values().length];
            try {
                iArr2[PartStatus.NotOrdered.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PartStatus.Ordered.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PartStatus.Received.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.parts.PartsViewModel$getParts$1, reason: invalid class name */
    /* JADX INFO: compiled from: PartsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.parts.PartsViewModel", f = "PartsViewModel.kt", i = {1}, l = {178, 183}, m = "getParts", n = {"partsResult"}, nl = {179, ModuleDescriptor.MODULE_VERSION}, s = {"L$0"}, v = 2)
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
            return PartsViewModel.this.getParts(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.parts.PartsViewModel$loadParts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.parts.PartsViewModel", f = "PartsViewModel.kt", i = {}, l = {122}, m = "loadParts", n = {}, nl = {TypedValues.CycleType.TYPE_VISIBILITY}, s = {}, v = 2)
    static final class C11731 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11731(Continuation<? super C11731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PartsViewModel.this.loadParts(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.parts.PartsViewModel$loadPartsInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.parts.PartsViewModel", f = "PartsViewModel.kt", i = {}, l = {126}, m = "loadPartsInternal", n = {}, nl = {128}, s = {}, v = 2)
    static final class C11741 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11741(Continuation<? super C11741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PartsViewModel.this.loadPartsInternal(this);
        }
    }

    public PartsViewModel(long j, EventNames.UserType userType, IWorkfileService workfileService, IEstimateController estimateController, ResourceResolver resolver) {
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(workfileService, "workfileService");
        Intrinsics.checkNotNullParameter(estimateController, "estimateController");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.workfileId = j;
        this.userType = userType;
        this.workfileService = workfileService;
        this.estimateController = estimateController;
        this.selectedFilter = PartFilter.All;
        this.noPartsErrorMessage = "No parts exist";
        this.errorText = "No parts exist";
        this.filteredViewModels = CollectionsKt.emptyList();
        this.unfilteredViewModels = CollectionsKt.emptyList();
        this.statusCounts = new StatusCounts(0, 0, 0, 0);
        MutableLiveData<List<PartItemLifecycleModel>> mutableLiveData = new MutableLiveData<>();
        this.mutablePartItems = mutableLiveData;
        this.partItems = mutableLiveData;
        this.footerModelFactory = new PartsFooterViewModel.Factory(resolver);
        this.partItemModelFactory = new PartLineItemViewModel.Factory(resolver);
        this.partsLoadRequestCompleted = new AtomicBoolean(false);
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartsViewModel
    public /* bridge */ int additionalContentWidth() {
        return super.additionalContentWidth();
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartsViewModel
    public /* bridge */ int contentStartXOffset() {
        return super.contentStartXOffset();
    }

    public final EventNames.UserType getUserType() {
        return this.userType;
    }

    public final IEstimateController getEstimateController() {
        return this.estimateController;
    }

    public final PartFilter getSelectedFilter() {
        return this.selectedFilter;
    }

    public final void setSelectedFilter(PartFilter partFilter) {
        Intrinsics.checkNotNullParameter(partFilter, "<set-?>");
        this.selectedFilter = partFilter;
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartsViewModel
    public boolean isNoPartsViewVisible() {
        return this.partsLoadRequestCompleted.get() && this.unfilteredViewModels.isEmpty();
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartsViewModel
    public String getErrorText() {
        return this.errorText;
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartsViewModel
    public void setErrorText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorText = str;
    }

    private final void notifyPartsLoaded() {
        this.mutablePartItems.postValue(getPartItemModels());
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartsViewModel
    public LiveData<List<PartItemLifecycleModel>> getPartItems() {
        return this.partItems;
    }

    public final List<PartItemLifecycleModel> getPartItemModels() {
        List<PartLineItemViewModel> list = this.selectedFilter == PartFilter.All ? this.unfilteredViewModels : this.filteredViewModels;
        return list.isEmpty() ? list : addHeaderAndFooter(new ArrayList(list));
    }

    private final List<PartItemLifecycleModel> addHeaderAndFooter(List<PartItemLifecycleModel> newLines) {
        newLines.add(0, PartsHeaderViewModel.INSTANCE);
        newLines.add(this.footerModelFactory.create(this.selectedFilter, this.statusCounts));
        return newLines;
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartsViewModel
    public void applyFilter(PartFilter newFilter) {
        PartStatus partStatus;
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(newFilter, "newFilter");
        if (newFilter == this.selectedFilter) {
            return;
        }
        this.selectedFilter = newFilter;
        int i = WhenMappings.$EnumSwitchMapping$0[newFilter.ordinal()];
        if (i == 1) {
            partStatus = null;
        } else if (i == 2) {
            partStatus = PartStatus.NotOrdered;
        } else if (i == 3) {
            partStatus = PartStatus.Ordered;
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            partStatus = PartStatus.Received;
        }
        if (newFilter != PartFilter.All) {
            List<PartLineItemViewModel> list = this.unfilteredViewModels;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((PartLineItemViewModel) obj).partStatus() == partStatus) {
                    arrayList.add(obj);
                }
            }
            arrayListEmptyList = arrayList;
        } else {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        this.filteredViewModels = arrayListEmptyList;
        notifyPartsLoaded();
    }

    public final AtomicBoolean getPartsLoadRequestCompleted() {
        return this.partsLoadRequestCompleted;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartsViewModel
    public Object loadParts(Continuation<? super PartsOrEstimateError> continuation) {
        C11731 c11731;
        if (continuation instanceof C11731) {
            c11731 = (C11731) continuation;
            if ((c11731.label & Integer.MIN_VALUE) != 0) {
                c11731.label -= Integer.MIN_VALUE;
            } else {
                c11731 = new C11731(continuation);
            }
        } else {
            c11731 = new C11731(continuation);
        }
        Object objLoadPartsInternal = c11731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11731.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLoadPartsInternal);
            setErrorText(this.noPartsErrorMessage);
            c11731.label = 1;
            objLoadPartsInternal = loadPartsInternal(c11731);
            if (objLoadPartsInternal == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLoadPartsInternal);
        }
        this.partsLoadRequestCompleted.getAndSet(true);
        return objLoadPartsInternal;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadPartsInternal(Continuation<? super PartsOrEstimateError> continuation) {
        C11741 c11741;
        if (continuation instanceof C11741) {
            c11741 = (C11741) continuation;
            if ((c11741.label & Integer.MIN_VALUE) != 0) {
                c11741.label -= Integer.MIN_VALUE;
            } else {
                c11741 = new C11741(continuation);
            }
        } else {
            c11741 = new C11741(continuation);
        }
        Object parts = c11741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11741.label;
        if (i == 0) {
            ResultKt.throwOnFailure(parts);
            c11741.label = 1;
            parts = getParts(c11741);
            if (parts == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(parts);
        }
        PartsAndEstimateResult partsAndEstimateResult = (PartsAndEstimateResult) parts;
        if (partsAndEstimateResult.getPartsError() != null) {
            return new PartsOrEstimateError(partsAndEstimateResult.getPartsError());
        }
        EstimateError estimateError = partsAndEstimateResult.getEstimateError();
        if (estimateError == null || estimateError.isNoEstimateOrTotalLoss()) {
            estimateError = null;
        }
        if (estimateError != null) {
            return new PartsOrEstimateError(estimateError);
        }
        PartsError partsErrorUpdateModel = updateModel(partsAndEstimateResult.getParts(), partsAndEstimateResult.getEstimate());
        notifyPartsLoaded();
        if (partsErrorUpdateModel == null) {
            return null;
        }
        return new PartsOrEstimateError(partsErrorUpdateModel);
    }

    private final PartsError updateModel(Parts parts, Estimate estimate) {
        ModelsOrError modelsOrErrorCreatePartsModels = INSTANCE.createPartsModels(parts, estimate, this.partItemModelFactory);
        List<PartLineItemViewModel> listComponent1 = modelsOrErrorCreatePartsModels.component1();
        PartsError error = modelsOrErrorCreatePartsModels.getError();
        if (listComponent1 == null) {
            return error;
        }
        updateStatusCounts(listComponent1);
        this.unfilteredViewModels = listComponent1;
        this.mutablePartItems.postValue(getPartItemModels());
        return null;
    }

    private final void updateStatusCounts(List<PartLineItemViewModel> models) {
        Iterator<T> it = models.iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            int i4 = WhenMappings.$EnumSwitchMapping$1[((PartLineItemViewModel) it.next()).getStatus().ordinal()];
            if (i4 == 1) {
                i++;
            } else if (i4 == 2) {
                i2++;
            } else {
                if (i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i3++;
            }
        }
        this.statusCounts = new StatusCounts(i, i2, i3, models.size());
    }

    /* JADX INFO: compiled from: PartsViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewModel$PartsAndEstimateResult;", "", "partsError", "Lcom/cccis/cccone/services/workfile/PartsError;", "estimateError", "Lcom/cccis/cccone/services/workfile/EstimateError;", "parts", "Lcom/cccis/cccone/domainobjects/Parts;", "estimate", "Lcom/cccis/cccone/domainobjects/Estimate;", "<init>", "(Lcom/cccis/cccone/services/workfile/PartsError;Lcom/cccis/cccone/services/workfile/EstimateError;Lcom/cccis/cccone/domainobjects/Parts;Lcom/cccis/cccone/domainobjects/Estimate;)V", "getPartsError", "()Lcom/cccis/cccone/services/workfile/PartsError;", "getEstimateError", "()Lcom/cccis/cccone/services/workfile/EstimateError;", "getParts", "()Lcom/cccis/cccone/domainobjects/Parts;", "getEstimate", "()Lcom/cccis/cccone/domainobjects/Estimate;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PartsAndEstimateResult {
        public static final int $stable = 8;
        private final Estimate estimate;
        private final EstimateError estimateError;
        private final Parts parts;
        private final PartsError partsError;

        public PartsAndEstimateResult() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ PartsAndEstimateResult copy$default(PartsAndEstimateResult partsAndEstimateResult, PartsError partsError, EstimateError estimateError, Parts parts, Estimate estimate, int i, Object obj) {
            if ((i & 1) != 0) {
                partsError = partsAndEstimateResult.partsError;
            }
            if ((i & 2) != 0) {
                estimateError = partsAndEstimateResult.estimateError;
            }
            if ((i & 4) != 0) {
                parts = partsAndEstimateResult.parts;
            }
            if ((i & 8) != 0) {
                estimate = partsAndEstimateResult.estimate;
            }
            return partsAndEstimateResult.copy(partsError, estimateError, parts, estimate);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PartsError getPartsError() {
            return this.partsError;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final EstimateError getEstimateError() {
            return this.estimateError;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Parts getParts() {
            return this.parts;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Estimate getEstimate() {
            return this.estimate;
        }

        public final PartsAndEstimateResult copy(PartsError partsError, EstimateError estimateError, Parts parts, Estimate estimate) {
            return new PartsAndEstimateResult(partsError, estimateError, parts, estimate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartsAndEstimateResult)) {
                return false;
            }
            PartsAndEstimateResult partsAndEstimateResult = (PartsAndEstimateResult) other;
            return Intrinsics.areEqual(this.partsError, partsAndEstimateResult.partsError) && Intrinsics.areEqual(this.estimateError, partsAndEstimateResult.estimateError) && Intrinsics.areEqual(this.parts, partsAndEstimateResult.parts) && Intrinsics.areEqual(this.estimate, partsAndEstimateResult.estimate);
        }

        public int hashCode() {
            PartsError partsError = this.partsError;
            int iHashCode = (partsError == null ? 0 : partsError.hashCode()) * 31;
            EstimateError estimateError = this.estimateError;
            int iHashCode2 = (iHashCode + (estimateError == null ? 0 : estimateError.hashCode())) * 31;
            Parts parts = this.parts;
            int iHashCode3 = (iHashCode2 + (parts == null ? 0 : parts.hashCode())) * 31;
            Estimate estimate = this.estimate;
            return iHashCode3 + (estimate != null ? estimate.hashCode() : 0);
        }

        public String toString() {
            return "PartsAndEstimateResult(partsError=" + this.partsError + ", estimateError=" + this.estimateError + ", parts=" + this.parts + ", estimate=" + this.estimate + ")";
        }

        public PartsAndEstimateResult(PartsError partsError, EstimateError estimateError, Parts parts, Estimate estimate) {
            this.partsError = partsError;
            this.estimateError = estimateError;
            this.parts = parts;
            this.estimate = estimate;
        }

        public /* synthetic */ PartsAndEstimateResult(PartsError partsError, EstimateError estimateError, Parts parts, Estimate estimate, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : partsError, (i & 2) != 0 ? null : estimateError, (i & 4) != 0 ? null : parts, (i & 8) != 0 ? null : estimate);
        }

        public final PartsError getPartsError() {
            return this.partsError;
        }

        public final EstimateError getEstimateError() {
            return this.estimateError;
        }

        public final Parts getParts() {
            return this.parts;
        }

        public final Estimate getEstimate() {
            return this.estimate;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getParts(Continuation<? super PartsAndEstimateResult> continuation) {
        AnonymousClass1 anonymousClass1;
        PartsResult partsResult;
        EstimateResult estimateResult;
        EstimateError error;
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
        Object partsAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(partsAsync);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                partsResult = (PartsResult) anonymousClass1.L$0;
                ResultKt.throwOnFailure(partsAsync);
            }
            estimateResult = (EstimateResult) partsAsync;
            if (estimateResult.getError() != null) {
                error = estimateResult.getError();
                if (!error.isNoEstimateOrTotalLoss()) {
                    return new PartsAndEstimateResult(null, error, null, null, 13, null);
                }
            }
            return new PartsAndEstimateResult(null, null, partsResult.getResult(), estimateResult.getResult(), 3, null);
        }
        ResultKt.throwOnFailure(partsAsync);
        IWorkfileService iWorkfileService = this.workfileService;
        long j = this.workfileId;
        anonymousClass1.label = 1;
        partsAsync = iWorkfileService.getPartsAsync(j, anonymousClass1);
        if (partsAsync != coroutine_suspended) {
        }
        return coroutine_suspended;
        PartsResult partsResult2 = (PartsResult) partsAsync;
        if (partsResult2.getError() != null) {
            return new PartsAndEstimateResult(partsResult2.getError(), null, null, null, 14, null);
        }
        IEstimateController iEstimateController = this.estimateController;
        anonymousClass1.L$0 = partsResult2;
        anonymousClass1.label = 2;
        Object estimate = iEstimateController.getEstimate(anonymousClass1);
        if (estimate != coroutine_suspended) {
            partsAsync = estimate;
            partsResult = partsResult2;
            estimateResult = (EstimateResult) partsAsync;
            if (estimateResult.getError() != null) {
                error = estimateResult.getError();
                if (!error.isNoEstimateOrTotalLoss()) {
                    return new PartsAndEstimateResult(null, error, null, null, 13, null);
                }
            }
            return new PartsAndEstimateResult(null, null, partsResult.getResult(), estimateResult.getResult(), 3, null);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: compiled from: PartsViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewModel$ModelsAndErrors;", "", "models", "", "Lcom/cccis/cccone/views/workFile/areas/parts/PartLineItemViewModel;", "parseErrors", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getModels", "()Ljava/util/List;", "getParseErrors", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ModelsAndErrors {
        public static final int $stable = 8;
        private final List<PartLineItemViewModel> models;
        private final List<String> parseErrors;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ModelsAndErrors copy$default(ModelsAndErrors modelsAndErrors, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = modelsAndErrors.models;
            }
            if ((i & 2) != 0) {
                list2 = modelsAndErrors.parseErrors;
            }
            return modelsAndErrors.copy(list, list2);
        }

        public final List<PartLineItemViewModel> component1() {
            return this.models;
        }

        public final List<String> component2() {
            return this.parseErrors;
        }

        public final ModelsAndErrors copy(List<PartLineItemViewModel> models, List<String> parseErrors) {
            Intrinsics.checkNotNullParameter(models, "models");
            Intrinsics.checkNotNullParameter(parseErrors, "parseErrors");
            return new ModelsAndErrors(models, parseErrors);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModelsAndErrors)) {
                return false;
            }
            ModelsAndErrors modelsAndErrors = (ModelsAndErrors) other;
            return Intrinsics.areEqual(this.models, modelsAndErrors.models) && Intrinsics.areEqual(this.parseErrors, modelsAndErrors.parseErrors);
        }

        public int hashCode() {
            return (this.models.hashCode() * 31) + this.parseErrors.hashCode();
        }

        public String toString() {
            return "ModelsAndErrors(models=" + this.models + ", parseErrors=" + this.parseErrors + ")";
        }

        public ModelsAndErrors(List<PartLineItemViewModel> models, List<String> parseErrors) {
            Intrinsics.checkNotNullParameter(models, "models");
            Intrinsics.checkNotNullParameter(parseErrors, "parseErrors");
            this.models = models;
            this.parseErrors = parseErrors;
        }

        public final List<PartLineItemViewModel> getModels() {
            return this.models;
        }

        public final List<String> getParseErrors() {
            return this.parseErrors;
        }
    }

    /* JADX INFO: compiled from: PartsViewModel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B'\b\u0002\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\nJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewModel$ModelsOrError;", "Lcom/cccis/cccone/app/async/IResult;", "", "Lcom/cccis/cccone/views/workFile/areas/parts/PartLineItemViewModel;", "result", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/services/workfile/PartsError;", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/services/workfile/PartsError;)V", "(Ljava/util/List;)V", "(Lcom/cccis/cccone/services/workfile/PartsError;)V", "getResult", "()Ljava/util/List;", "getError", "()Lcom/cccis/cccone/services/workfile/PartsError;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ModelsOrError implements IResult<List<? extends PartLineItemViewModel>> {
        public static final int $stable = 8;
        private final PartsError error;
        private final List<PartLineItemViewModel> result;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ModelsOrError copy$default(ModelsOrError modelsOrError, List list, PartsError partsError, int i, Object obj) {
            if ((i & 1) != 0) {
                list = modelsOrError.result;
            }
            if ((i & 2) != 0) {
                partsError = modelsOrError.error;
            }
            return modelsOrError.copy(list, partsError);
        }

        public final List<PartLineItemViewModel> component1() {
            return this.result;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PartsError getError() {
            return this.error;
        }

        public final ModelsOrError copy(List<PartLineItemViewModel> result, PartsError error) {
            return new ModelsOrError(result, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModelsOrError)) {
                return false;
            }
            ModelsOrError modelsOrError = (ModelsOrError) other;
            return Intrinsics.areEqual(this.result, modelsOrError.result) && Intrinsics.areEqual(this.error, modelsOrError.error);
        }

        public int hashCode() {
            List<PartLineItemViewModel> list = this.result;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            PartsError partsError = this.error;
            return iHashCode + (partsError != null ? partsError.hashCode() : 0);
        }

        public String toString() {
            return "ModelsOrError(result=" + this.result + ", error=" + this.error + ")";
        }

        private ModelsOrError(List<PartLineItemViewModel> list, PartsError partsError) {
            this.result = list;
            this.error = partsError;
            if ((getResult() == null || getError() == null) && !(getResult() == null && getError() == null)) {
                return;
            }
            throw new IllegalStateException(("ModelsOrError constraint violated. result=" + getResult() + ", error=" + getError()).toString());
        }

        /* synthetic */ ModelsOrError(List list, PartsError partsError, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : partsError);
        }

        @Override // com.cccis.cccone.app.async.IResult
        public List<? extends PartLineItemViewModel> getResult() {
            return this.result;
        }

        @Override // com.cccis.cccone.app.async.IResult
        public PartsError getError() {
            return this.error;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ModelsOrError(List<PartLineItemViewModel> result) {
            this(result, null);
            Intrinsics.checkNotNullParameter(result, "result");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ModelsOrError(PartsError error) {
            this(null, error);
            Intrinsics.checkNotNullParameter(error, "error");
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        dispose();
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed, reason: from getter */
    public boolean getIsDisposed() {
        return this.disposed;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        this.estimateController.dispose();
    }

    /* JADX INFO: compiled from: PartsViewModel.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ.\u0010\u0007\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\u000eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewModel$Companion;", "", "<init>", "()V", "partsComparator", "Ljava/util/Comparator;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartLineItemViewModel;", "createPartsModels", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewModel$ModelsOrError;", "parts", "Lcom/cccis/cccone/domainobjects/Parts;", "estimate", "Lcom/cccis/cccone/domainobjects/Estimate;", "partItemModelFactory", "Lcom/cccis/cccone/views/workFile/areas/parts/PartLineItemViewModel$Factory;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewModel$ModelsAndErrors;", "partLineItems", "", "Lcom/cccis/cccone/domainobjects/PartLineItem;", "estimateLinesItems", "Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ModelsOrError createPartsModels(Parts parts, Estimate estimate, PartLineItemViewModel.Factory partItemModelFactory) {
            Intrinsics.checkNotNullParameter(partItemModelFactory, "partItemModelFactory");
            ModelsAndErrors modelsAndErrorsCreatePartsModels = createPartsModels(parts != null ? parts.getParts() : null, estimate != null ? estimate.getEstimateLineItems() : null, partItemModelFactory);
            if (!modelsAndErrorsCreatePartsModels.getModels().isEmpty()) {
                return new ModelsOrError(modelsAndErrorsCreatePartsModels.getModels());
            }
            return new ModelsOrError(new PartsError(PartsErrorType.NoParts, null, "parse-errors: " + StringExtensionsKt.joinByNewline(modelsAndErrorsCreatePartsModels.getParseErrors()), 2, null));
        }

        public final ModelsAndErrors createPartsModels(List<PartLineItem> partLineItems, List<EstimateLineItem> estimateLinesItems, PartLineItemViewModel.Factory partItemModelFactory) {
            Intrinsics.checkNotNullParameter(partItemModelFactory, "partItemModelFactory");
            if (partLineItems == null) {
                partLineItems = CollectionsKt.emptyList();
            }
            ArrayList<PartLineItem> arrayList = new ArrayList(partLineItems);
            final ArrayList arrayList2 = new ArrayList();
            final ArrayList arrayList3 = new ArrayList();
            if (estimateLinesItems != null) {
                for (final EstimateLineItem estimateLineItem : estimateLinesItems) {
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    final PartLineItemViewModel.Factory factory = partItemModelFactory;
                    CollectionExtensionsKt.removeFirst(arrayList, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.parts.PartsViewModel$Companion$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(PartsViewModel.Companion.createPartsModels$lambda$0$0(estimateLineItem, arrayList2, factory, arrayList3, booleanRef, (PartLineItem) obj));
                        }
                    });
                    if (!booleanRef.element) {
                        Long quantity = estimateLineItem.getQuantity();
                        Double extPrice = estimateLineItem.getExtPrice();
                        if (quantity != null && extPrice != null && quantity.longValue() > 0 && extPrice.doubleValue() > 0.0d) {
                            Boolean notOrderable = estimateLineItem.getNotOrderable();
                            if (!(notOrderable != null ? notOrderable.booleanValue() : false)) {
                                arrayList2.add(factory.create(estimateLineItem));
                            }
                        }
                    }
                    partItemModelFactory = factory;
                }
            }
            PartLineItemViewModel.Factory factory2 = partItemModelFactory;
            for (PartLineItem partLineItem : arrayList) {
                try {
                    int value = ItemAccountType.PartAccount.getValue();
                    Integer accountType = partLineItem.getAccountType();
                    if (accountType != null && value == accountType.intValue()) {
                        arrayList2.add(factory2.create(partLineItem));
                    }
                } catch (Exception e) {
                    arrayList3.add("Could not create PartLineItemVieModel with part and estimate because the part status could not be determined. " + e);
                }
            }
            CollectionsKt.sortWith(arrayList2, PartsViewModel.partsComparator);
            return new ModelsAndErrors(arrayList2, arrayList3);
        }

        private static final void createPartsModels$lambda$0$createAndAppendPartVM(List<PartLineItemViewModel> list, PartLineItemViewModel.Factory factory, List<String> list2, Ref.BooleanRef booleanRef, PartLineItem partLineItem, EstimateLineItem estimateLineItem) {
            try {
                list.add(factory.create(partLineItem, estimateLineItem));
            } catch (Throwable th) {
                list2.add("Could not create PartLineItemViewModel with part and estimate because the part status could not be determined. " + th);
            }
            booleanRef.element = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean createPartsModels$lambda$0$0(EstimateLineItem estimateLineItem, List list, PartLineItemViewModel.Factory factory, List list2, Ref.BooleanRef booleanRef, PartLineItem partItem) {
            String lowerCase;
            String lowerCase2;
            Intrinsics.checkNotNullParameter(partItem, "partItem");
            if (PartsViewModelKt.toAccountType(partItem) != ItemAccountType.PartAccount) {
                return false;
            }
            Integer estimateLineKey = estimateLineItem.getEstimateLineKey();
            Integer estimateLineKey2 = partItem.getEstimateLineKey();
            String partNumber = partItem.getPartNumber();
            String lowerCase3 = null;
            if (partNumber != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                lowerCase = partNumber.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            String partNumber2 = estimateLineItem.getPartNumber();
            if (partNumber2 != null) {
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                lowerCase2 = partNumber2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            } else {
                lowerCase2 = null;
            }
            String altPartNumber = estimateLineItem.getAltPartNumber();
            if (altPartNumber != null) {
                Locale locale3 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                lowerCase3 = altPartNumber.toLowerCase(locale3);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            }
            if (Intrinsics.areEqual(estimateLineKey, estimateLineKey2) && estimateLineKey != null) {
                createPartsModels$lambda$0$createAndAppendPartVM(list, factory, list2, booleanRef, partItem, estimateLineItem);
                return true;
            }
            String str = lowerCase;
            if (str == null || str.length() == 0) {
                return false;
            }
            if (Intrinsics.areEqual(lowerCase, lowerCase3)) {
                createPartsModels$lambda$0$createAndAppendPartVM(list, factory, list2, booleanRef, partItem, estimateLineItem);
                return true;
            }
            if (!Intrinsics.areEqual(lowerCase, lowerCase2)) {
                return false;
            }
            createPartsModels$lambda$0$createAndAppendPartVM(list, factory, list2, booleanRef, partItem, estimateLineItem);
            return true;
        }
    }

    static final int partsComparator$lambda$0(PartLineItemViewModel partLineItemViewModel, PartLineItemViewModel partLineItemViewModel2) {
        String partDescription;
        Integer lineNumber = partLineItemViewModel != null ? partLineItemViewModel.getLineNumber() : null;
        Integer lineNumber2 = partLineItemViewModel2 != null ? partLineItemViewModel2.getLineNumber() : null;
        if (lineNumber != null && lineNumber2 != null) {
            return ComparatorUtilKt.ascendingComparison(lineNumber, lineNumber2);
        }
        if (lineNumber == null && lineNumber2 == null) {
            if ((partLineItemViewModel != null ? partLineItemViewModel.getStatus() : null) == PartStatus.Ordered) {
                LocalDate expectedDeliveryDate = partLineItemViewModel.getExpectedDeliveryDate();
                if (expectedDeliveryDate != null) {
                    return ComparatorUtilKt.descendingComparison(expectedDeliveryDate, partLineItemViewModel2 != null ? partLineItemViewModel2.getExpectedDeliveryDate() : null);
                }
                return 0;
            }
            if (partLineItemViewModel != null && (partDescription = partLineItemViewModel.getPartDescription()) != null) {
                return ComparatorUtilKt.ascendingComparison(partDescription, partLineItemViewModel2 != null ? partLineItemViewModel2.getPartDescription() : null);
            }
        }
        return 0;
    }

    /* JADX INFO: compiled from: PartsViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u0002H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0012H\u0016¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewModel$Factory;", "Lcom/cccis/cccone/views/workFile/areas/parts/IPartsViewModelFactory;", "workfileId", "", "userType", "Lcom/cccis/cccone/constants/EventNames$UserType;", "workfileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "estimateController", "Lcom/cccis/cccone/services/workfile/IEstimateController;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "<init>", "(JLcom/cccis/cccone/constants/EventNames$UserType;Lcom/cccis/cccone/services/workfile/IWorkfileService;Lcom/cccis/cccone/services/workfile/IEstimateController;Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory implements IPartsViewModelFactory {
        public static final int $stable = 8;
        private final IEstimateController estimateController;
        private final ResourceResolver resolver;
        private final EventNames.UserType userType;
        private final long workfileId;
        private final IWorkfileService workfileService;

        public Factory(long j, EventNames.UserType userType, IWorkfileService workfileService, IEstimateController estimateController, ResourceResolver resolver) {
            Intrinsics.checkNotNullParameter(userType, "userType");
            Intrinsics.checkNotNullParameter(workfileService, "workfileService");
            Intrinsics.checkNotNullParameter(estimateController, "estimateController");
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            this.workfileId = j;
            this.userType = userType;
            this.workfileService = workfileService;
            this.estimateController = estimateController;
            this.resolver = resolver;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
            return (T) super.create(cls, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ <T extends ViewModel> T create(KClass<T> kClass, CreationExtras creationExtras) {
            return (T) super.create(kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new PartsViewModel(this.workfileId, this.userType, this.workfileService, this.estimateController, this.resolver);
        }
    }
}
