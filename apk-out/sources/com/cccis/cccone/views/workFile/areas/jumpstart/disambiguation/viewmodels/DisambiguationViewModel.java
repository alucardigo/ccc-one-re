package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels;

import android.content.res.AssetManager;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationQuestion;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.GraphicData;
import com.cccis.cccone.p002domainobjects.jumpstart.GraphicDataReference;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.SVGRestApi;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupingUpdateListener;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DisambiguationViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u00101\u001a\u0002022\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0000H\u0002J\u0018\u00104\u001a\u0002022\u0006\u00105\u001a\u00020\u00142\u0006\u00106\u001a\u00020\"H\u0002J\u0006\u00107\u001a\u00020\"J\f\u00108\u001a\b\u0012\u0004\u0012\u0002090\u0013J\u000e\u0010:\u001a\u0002022\u0006\u0010;\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001e0\u001d8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001d8F¢\u0006\u0006\u001a\u0004\b$\u0010 R$\u0010&\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020,X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u0006<"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationViewModel;", "Landroidx/lifecycle/ViewModel;", "response", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "svgCache", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;", "groupingUpdateListener", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupingUpdateListener;", "assetManager", "Landroid/content/res/AssetManager;", "svgRestApi", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;", "<init>", "(Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupingUpdateListener;Landroid/content/res/AssetManager;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;)V", "getResponse", "()Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "dependencyQuestions", "", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;", "questions", "getQuestions", "()Ljava/util/List;", "setQuestions", "(Ljava/util/List;)V", "_questionListFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "questionListFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "getQuestionListFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_shouldShowPagerFlow", "", "shouldShowPagerFlow", "getShouldShowPagerFlow", "value", "shouldShowPager", "getShouldShowPager", "()Z", "setShouldShowPager", "(Z)V", "graphicsViewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/DisambiguationGraphicsViewModel;", "getGraphicsViewModel", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/DisambiguationGraphicsViewModel;", "setGraphicsViewModel", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/DisambiguationGraphicsViewModel;)V", "getQuestionsFromResponse", "", "disambiguationViewModel", "onDependencyQuestionActiveChange", "question", "isActive", "validate", "getAnswers", "", "prepareGraphicsViewModel", "model", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DisambiguationViewModel extends ViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<List<DisambiguationQuestionViewModel>> _questionListFlow;
    private MutableStateFlow<Boolean> _shouldShowPagerFlow;
    private final IAnalyticsService analyticsService;
    private final AssetManager assetManager;
    private List<DisambiguationQuestionViewModel> dependencyQuestions;
    public DisambiguationGraphicsViewModel graphicsViewModel;
    private final GraphicsGroupingUpdateListener groupingUpdateListener;
    private List<DisambiguationQuestionViewModel> questions;
    private final DisambiguationResponse response;
    private boolean shouldShowPager;
    private final SVGCache svgCache;
    private final SVGRestApi svgRestApi;

    public DisambiguationViewModel(DisambiguationResponse response, IAnalyticsService analyticsService, SVGCache svgCache, GraphicsGroupingUpdateListener graphicsGroupingUpdateListener, AssetManager assetManager, SVGRestApi svgRestApi) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(svgCache, "svgCache");
        Intrinsics.checkNotNullParameter(svgRestApi, "svgRestApi");
        this.response = response;
        this.analyticsService = analyticsService;
        this.svgCache = svgCache;
        this.groupingUpdateListener = graphicsGroupingUpdateListener;
        this.assetManager = assetManager;
        this.svgRestApi = svgRestApi;
        this.dependencyQuestions = new ArrayList();
        SnapshotStateList snapshotStateListMutableStateListOf = SnapshotStateKt.mutableStateListOf();
        this.questions = snapshotStateListMutableStateListOf;
        this._questionListFlow = StateFlowKt.MutableStateFlow(snapshotStateListMutableStateListOf);
        this._shouldShowPagerFlow = StateFlowKt.MutableStateFlow(false);
        getQuestionsFromResponse(response, this);
    }

    public /* synthetic */ DisambiguationViewModel(DisambiguationResponse disambiguationResponse, IAnalyticsService iAnalyticsService, SVGCache sVGCache, GraphicsGroupingUpdateListener graphicsGroupingUpdateListener, AssetManager assetManager, SVGRestApi sVGRestApi, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(disambiguationResponse, iAnalyticsService, sVGCache, (i & 8) != 0 ? null : graphicsGroupingUpdateListener, (i & 16) != 0 ? null : assetManager, sVGRestApi);
    }

    public final DisambiguationResponse getResponse() {
        return this.response;
    }

    public final List<DisambiguationQuestionViewModel> getQuestions() {
        return this.questions;
    }

    public final void setQuestions(List<DisambiguationQuestionViewModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.questions = list;
    }

    public final StateFlow<List<DisambiguationQuestionViewModel>> getQuestionListFlow() {
        return this._questionListFlow;
    }

    public final StateFlow<Boolean> getShouldShowPagerFlow() {
        return this._shouldShowPagerFlow;
    }

    public final boolean getShouldShowPager() {
        return this.shouldShowPager;
    }

    public final void setShouldShowPager(boolean z) {
        this.shouldShowPager = z;
        this._shouldShowPagerFlow.setValue(Boolean.valueOf(z));
    }

    public final DisambiguationGraphicsViewModel getGraphicsViewModel() {
        DisambiguationGraphicsViewModel disambiguationGraphicsViewModel = this.graphicsViewModel;
        if (disambiguationGraphicsViewModel != null) {
            return disambiguationGraphicsViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("graphicsViewModel");
        return null;
    }

    public final void setGraphicsViewModel(DisambiguationGraphicsViewModel disambiguationGraphicsViewModel) {
        Intrinsics.checkNotNullParameter(disambiguationGraphicsViewModel, "<set-?>");
        this.graphicsViewModel = disambiguationGraphicsViewModel;
    }

    private final void getQuestionsFromResponse(DisambiguationResponse response, DisambiguationViewModel disambiguationViewModel) {
        GraphicData graphicData;
        Object next;
        List<DisambiguationQuestion> questions = response.getQuestions();
        if (questions != null) {
            for (DisambiguationQuestion disambiguationQuestion : questions) {
                ArrayList arrayList = new ArrayList();
                List<GraphicDataReference> graphicReferences = disambiguationQuestion.getGraphicReferences();
                if (graphicReferences != null) {
                    for (GraphicDataReference graphicDataReference : graphicReferences) {
                        List<GraphicData> graphics = response.getGraphics();
                        if (graphics != null) {
                            Iterator<T> it = graphics.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.areEqual(((GraphicData) next).getId(), graphicDataReference.getReferenceId()));
                            graphicData = (GraphicData) next;
                        } else {
                            graphicData = null;
                        }
                        if (graphicData != null) {
                            arrayList.add(graphicData);
                        }
                    }
                }
                DisambiguationQuestionViewModel disambiguationQuestionViewModel = new DisambiguationQuestionViewModel(disambiguationQuestion, this.analyticsService, CollectionsKt.toList(arrayList), disambiguationViewModel);
                if (disambiguationQuestion.getDependencyKey() != null) {
                    this.dependencyQuestions.add(disambiguationQuestionViewModel);
                } else {
                    this.questions.add(disambiguationQuestionViewModel);
                }
            }
        }
        if (!this.dependencyQuestions.isEmpty()) {
            for (DisambiguationQuestionViewModel disambiguationQuestionViewModel2 : this.dependencyQuestions) {
                Iterator<DisambiguationQuestionViewModel> it2 = this.questions.iterator();
                while (it2.hasNext()) {
                    List<DisambiguationAnswerViewModel> answers = it2.next().getAnswers();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : answers) {
                        if (Intrinsics.areEqual(((DisambiguationAnswerViewModel) obj).getAnswerKey(), disambiguationQuestionViewModel2.getDependencyKey())) {
                            arrayList2.add(obj);
                        }
                    }
                    disambiguationQuestionViewModel2.addDependentAnswers(arrayList2);
                }
                for (DisambiguationQuestionViewModel disambiguationQuestionViewModel3 : this.dependencyQuestions) {
                    if (!Intrinsics.areEqual(disambiguationQuestionViewModel2.getId(), disambiguationQuestionViewModel3.getId())) {
                        List<DisambiguationAnswerViewModel> answers2 = disambiguationQuestionViewModel3.getAnswers();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : answers2) {
                            if (Intrinsics.areEqual(((DisambiguationAnswerViewModel) obj2).getAnswerKey(), disambiguationQuestionViewModel2.getDependencyKey())) {
                                arrayList3.add(obj2);
                            }
                        }
                        disambiguationQuestionViewModel2.addDependentAnswers(arrayList3);
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(disambiguationQuestionViewModel2, this, null), 3, null);
            }
        }
        this._questionListFlow.setValue(this.questions);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationViewModel$getQuestionsFromResponse$2, reason: invalid class name */
    /* JADX INFO: compiled from: DisambiguationViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationViewModel$getQuestionsFromResponse$2", f = "DisambiguationViewModel.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DisambiguationQuestionViewModel $followupQ;
        int label;
        final /* synthetic */ DisambiguationViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(DisambiguationQuestionViewModel disambiguationQuestionViewModel, DisambiguationViewModel disambiguationViewModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$followupQ = disambiguationQuestionViewModel;
            this.this$0 = disambiguationViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$followupQ, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowIsActiveFlow = this.$followupQ.isActiveFlow();
                final DisambiguationViewModel disambiguationViewModel = this.this$0;
                final DisambiguationQuestionViewModel disambiguationQuestionViewModel = this.$followupQ;
                this.label = 1;
                if (stateFlowIsActiveFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationViewModel.getQuestionsFromResponse.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        disambiguationViewModel.onDependencyQuestionActiveChange(disambiguationQuestionViewModel, z);
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDependencyQuestionActiveChange(final DisambiguationQuestionViewModel question, boolean isActive) {
        Object next;
        int iNextIndex;
        int iNextIndex2;
        Object next2;
        Iterator<T> it = this.questions.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DisambiguationQuestionViewModel) next).getId(), question.getId()));
        DisambiguationQuestionViewModel disambiguationQuestionViewModel = (DisambiguationQuestionViewModel) next;
        if (isActive && disambiguationQuestionViewModel == null) {
            List<DisambiguationQuestionViewModel> list = this.questions;
            ListIterator<DisambiguationQuestionViewModel> listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                Iterator<T> it2 = listIterator.previous().getAnswers().iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.areEqual(((DisambiguationAnswerViewModel) next2).getAnswerKey(), question.getDependencyKey()));
                if (next2 != null) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            List<DisambiguationQuestionViewModel> list2 = this.questions;
            if (iNextIndex > -1) {
                DisambiguationQuestionViewModel disambiguationQuestionViewModel2 = list2.get(iNextIndex);
                if (disambiguationQuestionViewModel2.getChildQuestions().isEmpty()) {
                    iNextIndex2 = -1;
                    break;
                }
                List<DisambiguationQuestionViewModel> list3 = this.questions;
                ListIterator<DisambiguationQuestionViewModel> listIterator2 = list3.listIterator(list3.size());
                while (true) {
                    if (!listIterator2.hasPrevious()) {
                        iNextIndex2 = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(((DisambiguationQuestionViewModel) CollectionsKt.last((List) disambiguationQuestionViewModel2.getChildQuestions())).getId(), listIterator2.previous().getId())) {
                        iNextIndex2 = listIterator2.nextIndex();
                        break;
                    }
                }
                if (disambiguationQuestionViewModel2.getRelatedUniversalKey() == question.getRelatedUniversalKey() && Intrinsics.areEqual(disambiguationQuestionViewModel2.getLocationId(), question.getLocationId())) {
                    question.setDisplayText("");
                    disambiguationQuestionViewModel2.getChildQuestions().add(question);
                    question.setParentQuestion(disambiguationQuestionViewModel2);
                } else if (iNextIndex2 > -1) {
                    iNextIndex = iNextIndex2;
                }
                this.questions.add(iNextIndex + 1, question);
            } else {
                list2.add(question);
            }
        } else if (!isActive) {
            for (DisambiguationQuestionViewModel disambiguationQuestionViewModel3 : this.questions) {
                if (Intrinsics.areEqual(disambiguationQuestionViewModel3.getId(), question.getId())) {
                    Iterator<T> it3 = disambiguationQuestionViewModel3.getAnswers().iterator();
                    while (it3.hasNext()) {
                        ((DisambiguationAnswerViewModel) it3.next()).deselect();
                    }
                }
            }
            CollectionsKt.removeAll((List) this.questions, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DisambiguationViewModel.onDependencyQuestionActiveChange$lambda$4(question, (DisambiguationQuestionViewModel) obj));
                }
            });
        }
        this._questionListFlow.setValue(this.questions);
    }

    static final boolean onDependencyQuestionActiveChange$lambda$4(DisambiguationQuestionViewModel disambiguationQuestionViewModel, DisambiguationQuestionViewModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getId(), disambiguationQuestionViewModel.getId());
    }

    public final boolean validate() {
        boolean z = false;
        for (DisambiguationQuestionViewModel disambiguationQuestionViewModel : getQuestionListFlow().getValue()) {
            if (disambiguationQuestionViewModel.getSelectedAnswer() == null) {
                disambiguationQuestionViewModel.setHasUnansweredQuestion(true);
                z = true;
            }
        }
        return !z;
    }

    public final List<String> getAnswers() {
        return CollectionsKt.toMutableList((Collection) CollectionExtensionsKt.compactMap(this.questions, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisambiguationViewModel.getAnswers$lambda$0((DisambiguationQuestionViewModel) obj);
            }
        }));
    }

    static final String getAnswers$lambda$0(DisambiguationQuestionViewModel questionVM) {
        Intrinsics.checkNotNullParameter(questionVM, "questionVM");
        DisambiguationAnswerViewModel selectedAnswer = questionVM.getSelectedAnswer();
        if (selectedAnswer != null) {
            return selectedAnswer.getAnswerKey();
        }
        return null;
    }

    public final void prepareGraphicsViewModel(DisambiguationQuestionViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        setGraphicsViewModel(new DisambiguationGraphicsViewModel(model, this.svgCache, this.groupingUpdateListener, this.assetManager, this.svgRestApi));
        GraphicsGroupingUpdateListener graphicsGroupingUpdateListener = this.groupingUpdateListener;
        if (graphicsGroupingUpdateListener != null) {
            graphicsGroupingUpdateListener.initGroupingBottomSheetAdapters();
        }
    }
}
