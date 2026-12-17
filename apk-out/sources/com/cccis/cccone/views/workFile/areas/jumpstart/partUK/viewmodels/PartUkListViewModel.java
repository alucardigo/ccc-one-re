package com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels;

import androidx.lifecycle.ViewModel;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.jumpstart.JumpStartBeginResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.UniversalKeyEntry;
import com.cccis.cccone.p002domainobjects.jumpstart.UniversalKeyPrediction;
import com.cccis.cccone.services.jumpstart.JumpStartSettingsService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PartUkListViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'J\u0018\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020+H\u0002J\u0006\u0010,\u001a\u00020-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u0017*\u0004\u0018\u00010\u00160\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006."}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkListViewModel;", "Landroidx/lifecycle/ViewModel;", "response", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;", "settings", "Lcom/cccis/cccone/services/jumpstart/JumpStartSettingsService;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;Lcom/cccis/cccone/services/jumpstart/JumpStartSettingsService;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "getResponse", "()Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;", "getSettings", "()Lcom/cccis/cccone/services/jumpstart/JumpStartSettingsService;", "laborHoursViewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/LaborHoursViewModel;", "getLaborHoursViewModel", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/LaborHoursViewModel;", "groups", "", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkGroupViewModel;", "percentageFormat", "Ljava/text/NumberFormat;", "kotlin.jvm.PlatformType", "_partUkGroupsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "partUkGroupsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getPartUkGroupsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "lastOpenedItem", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkViewModel;", "getLastOpenedItem", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "setLastOpenedItem", "(Lkotlinx/coroutines/flow/MutableStateFlow;)V", "onCardArrowClicked", "", "cardId", "", "getDebugInfo", "type", "pred", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPrediction;", "validate", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartUkListViewModel extends ViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<List<PartUkGroupViewModel>> _partUkGroupsFlow;
    private final IAnalyticsService analyticsService;
    private List<PartUkGroupViewModel> groups;
    private final LaborHoursViewModel laborHoursViewModel;
    private MutableStateFlow<PartUkViewModel> lastOpenedItem;
    private final NumberFormat percentageFormat;
    private final JumpStartBeginResponse response;
    private final JumpStartSettingsService settings;

    /* JADX WARN: Multi-variable type inference failed */
    public PartUkListViewModel(JumpStartBeginResponse response, JumpStartSettingsService settings, IAnalyticsService analyticsService) {
        String groupName;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.response = response;
        this.settings = settings;
        this.analyticsService = analyticsService;
        this.laborHoursViewModel = new LaborHoursViewModel();
        NumberFormat percentInstance = NumberFormat.getPercentInstance(Locale.getDefault());
        percentInstance.setMinimumIntegerDigits(2);
        percentInstance.setMaximumFractionDigits(0);
        percentInstance.setMinimumFractionDigits(0);
        this.percentageFormat = percentInstance;
        this._partUkGroupsFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.lastOpenedItem = StateFlowKt.MutableStateFlow(null);
        this._partUkGroupsFlow.setValue(CollectionsKt.emptyList());
        List<UniversalKeyPrediction> predictions = response.getPredictions();
        List<UniversalKeyEntry> universalKeys = response.getUniversalKeys();
        if (universalKeys != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : universalKeys) {
                Integer numValueOf = Integer.valueOf(((UniversalKeyEntry) obj).getGroupId());
                Object obj2 = linkedHashMap.get(numValueOf);
                if (obj2 == null) {
                    obj2 = (List) new ArrayList();
                    linkedHashMap.put(numValueOf, obj2);
                }
                ((List) obj2).add(obj);
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                Iterable<UniversalKeyEntry> iterable = (Iterable) entry.getValue();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                for (final UniversalKeyEntry universalKeyEntry : iterable) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    List listCompactMap = predictions != null ? CollectionExtensionsKt.compactMap(predictions, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkListViewModel$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return PartUkListViewModel.lambda$0$1$0$0(universalKeyEntry, this, objectRef, objectRef2, booleanRef, (UniversalKeyPrediction) obj3);
                        }
                    }) : null;
                    NumberFormat percentageFormat = this.percentageFormat;
                    Intrinsics.checkNotNullExpressionValue(percentageFormat, "percentageFormat");
                    arrayList2.add(new PartUkViewModel(universalKeyEntry, listCompactMap, percentageFormat, this.settings, (String) objectRef2.element, (String) objectRef.element, this.analyticsService));
                }
                List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkListViewModel$lambda$0$1$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((PartUkViewModel) t).getOrder(), ((PartUkViewModel) t2).getOrder());
                    }
                });
                UniversalKeyEntry universalKeyEntry2 = (UniversalKeyEntry) CollectionsKt.firstOrNull((List) entry.getValue());
                if ((universalKeyEntry2 != null ? universalKeyEntry2.getGroupName() : null) != null) {
                    groupName = ((UniversalKeyEntry) CollectionsKt.first((List) entry.getValue())).getGroupName();
                    Intrinsics.checkNotNull(groupName);
                } else {
                    groupName = Strings.UNKNOWN_STRING;
                }
                String str = groupName;
                UniversalKeyEntry universalKeyEntry3 = (UniversalKeyEntry) CollectionsKt.firstOrNull((List) entry.getValue());
                arrayList.add(new PartUkGroupViewModel(str, ((Number) entry.getKey()).intValue(), (universalKeyEntry3 != null ? Integer.valueOf(universalKeyEntry3.getGroupOrder()) : null) != null ? ((UniversalKeyEntry) CollectionsKt.first((List) entry.getValue())).getGroupOrder() : 0, booleanRef.element, listSortedWith, this.laborHoursViewModel));
            }
            List<PartUkGroupViewModel> listSortedWith2 = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkListViewModel$_init_$lambda$0$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((PartUkGroupViewModel) t).getGroupOrder()), Integer.valueOf(((PartUkGroupViewModel) t2).getGroupOrder()));
                }
            });
            this.groups = listSortedWith2;
            MutableStateFlow<List<PartUkGroupViewModel>> mutableStateFlow = this._partUkGroupsFlow;
            Intrinsics.checkNotNull(listSortedWith2, "null cannot be cast to non-null type kotlin.collections.List<com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkGroupViewModel>");
            mutableStateFlow.setValue(listSortedWith2);
        }
    }

    public final JumpStartBeginResponse getResponse() {
        return this.response;
    }

    public final JumpStartSettingsService getSettings() {
        return this.settings;
    }

    public final LaborHoursViewModel getLaborHoursViewModel() {
        return this.laborHoursViewModel;
    }

    public final StateFlow<List<PartUkGroupViewModel>> getPartUkGroupsFlow() {
        return this._partUkGroupsFlow;
    }

    public final MutableStateFlow<PartUkViewModel> getLastOpenedItem() {
        return this.lastOpenedItem;
    }

    public final void setLastOpenedItem(MutableStateFlow<PartUkViewModel> mutableStateFlow) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "<set-?>");
        this.lastOpenedItem = mutableStateFlow;
    }

    /* JADX WARN: Type inference failed for: r3v18, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v19, types: [T, java.lang.String] */
    static final UniversalKeyPrediction lambda$0$1$0$0(UniversalKeyEntry universalKeyEntry, PartUkListViewModel partUkListViewModel, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.BooleanRef booleanRef, UniversalKeyPrediction prediction) {
        Intrinsics.checkNotNullParameter(prediction, "prediction");
        if (prediction.getUniversalKey() == universalKeyEntry.getUniversalKey() && Intrinsics.areEqual(prediction.getLocationId(), universalKeyEntry.getLocation())) {
            if (partUkListViewModel.settings.getShowDebugInfo()) {
                if (Intrinsics.areEqual(prediction.getOperation(), "Replace")) {
                    objectRef.element = partUkListViewModel.getDebugInfo("Replace", prediction);
                }
                if (Intrinsics.areEqual(prediction.getOperation(), "Repair")) {
                    objectRef2.element = partUkListViewModel.getDebugInfo("Repair", prediction);
                }
            }
            if (prediction.getDamageProbability() != null) {
                Double damageProbability = prediction.getDamageProbability();
                Intrinsics.checkNotNull(damageProbability);
                if (damageProbability.doubleValue() >= 0.8d && partUkListViewModel.settings.getDisplayOperationPredictions() && partUkListViewModel.settings.getPredictionThreshold() > 0.0d) {
                    booleanRef.element = true;
                    return prediction;
                }
            }
        }
        return null;
    }

    public final void onCardArrowClicked(String cardId) {
        Object next;
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        List<PartUkGroupViewModel> list = this.groups;
        Intrinsics.checkNotNull(list);
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((PartUkGroupViewModel) next).getId(), cardId));
        PartUkGroupViewModel partUkGroupViewModel = (PartUkGroupViewModel) next;
        if (partUkGroupViewModel != null) {
            partUkGroupViewModel.onArrowClicked();
        }
        MutableStateFlow<List<PartUkGroupViewModel>> mutableStateFlow = this._partUkGroupsFlow;
        List<PartUkGroupViewModel> list2 = this.groups;
        Intrinsics.checkNotNull(list2);
        mutableStateFlow.setValue(list2);
    }

    private final String getDebugInfo(String type, UniversalKeyPrediction pred) {
        Double operationProbability = pred.getOperationProbability();
        if (operationProbability != null) {
            type = ((Object) type) + " (Op%)=" + operationProbability.doubleValue();
        }
        Double damageProbability = pred.getDamageProbability();
        if (damageProbability != null) {
            type = ((Object) type) + ", (Dmg%)=" + damageProbability.doubleValue();
        }
        Double laborHours = pred.getLaborHours();
        if (laborHours == null) {
            return type;
        }
        return ((Object) type) + ", Hrs=" + laborHours.doubleValue();
    }

    public final boolean validate() {
        Iterator<PartUkGroupViewModel> it = getPartUkGroupsFlow().getValue().iterator();
        while (it.hasNext()) {
            Iterator<PartUkViewModel> it2 = it.next().getPartKeys().iterator();
            while (it2.hasNext()) {
                if (!it2.next().getSelectedOperationFlow().getValue().isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }
}
