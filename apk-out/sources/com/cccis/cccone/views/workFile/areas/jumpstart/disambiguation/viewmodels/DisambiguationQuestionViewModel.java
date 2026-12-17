package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationAnswer;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationQuestion;
import com.cccis.cccone.p002domainobjects.jumpstart.GraphicData;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.system.Guid;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import sdk.pendo.io.views.custom.PendoAbstractRadioButton;

/* JADX INFO: compiled from: DisambiguationQuestionViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020%J\u0014\u0010P\u001a\u00020N2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0007J\u0018\u0010Q\u001a\u00020N2\u0006\u0010R\u001a\u00020%2\u0006\u0010S\u001a\u00020(H\u0002J\u0006\u0010T\u001a\u00020NR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u001c\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u000eR\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001e\u0010,\u001a\u00020(2\u0006\u0010+\u001a\u00020(@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b-\u0010.R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020(00X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020(028F¢\u0006\u0006\u001a\u0004\b1\u00103R\u0016\u00104\u001a\n\u0012\u0004\u0012\u00020%\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00106\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R \u0010;\u001a\b\u0012\u0004\u0012\u00020\u000005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u000e\"\u0004\b=\u0010>R(\u0010?\u001a\u0004\u0018\u00010%2\b\u0010+\u001a\u0004\u0018\u00010%@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0014\u0010D\u001a\b\u0012\u0004\u0012\u00020(00X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020(028F¢\u0006\u0006\u001a\u0004\bF\u00103R$\u0010G\u001a\u00020(2\u0006\u0010+\u001a\u00020(@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010*\"\u0004\bI\u0010.R\u001a\u0010J\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010*\"\u0004\bL\u0010.¨\u0006U"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;", "Landroidx/lifecycle/ViewModel;", "question", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationQuestion;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "questionGraphics", "", "Lcom/cccis/cccone/domainobjects/jumpstart/GraphicData;", "disambiguationViewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationViewModel;", "<init>", "(Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationQuestion;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Ljava/util/List;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationViewModel;)V", "getQuestionGraphics", "()Ljava/util/List;", "getDisambiguationViewModel", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationViewModel;", "id", "", "getId", "()Ljava/lang/String;", "questionText", "displayText", "getDisplayText", "setDisplayText", "(Ljava/lang/String;)V", "dependencyKey", "getDependencyKey", "type", "getType", "locationId", "getLocationId", "relatedUniversalKey", "", "getRelatedUniversalKey", "()I", "answers", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationAnswerViewModel;", "getAnswers", "hasRecommendations", "", "getHasRecommendations", "()Z", "value", "isActive", "setActive", "(Z)V", "_isActiveFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isActiveFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "dependentAnswers", "", "parentQuestion", "getParentQuestion", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;", "setParentQuestion", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;)V", "childQuestions", "getChildQuestions", "setChildQuestions", "(Ljava/util/List;)V", "selectedAnswer", "getSelectedAnswer", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationAnswerViewModel;", "setSelectedAnswer", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationAnswerViewModel;)V", "_hasUnansweredQuestionFlow", "hasUnansweredQuestionFlow", "getHasUnansweredQuestionFlow", "hasUnansweredQuestion", "getHasUnansweredQuestion", "setHasUnansweredQuestion", "shouldDisplayGraphicsIcon", "getShouldDisplayGraphicsIcon", "setShouldDisplayGraphicsIcon", "onAnswerSelected", "", "newAnswer", "addDependentAnswers", "onDependentAnswerSelectionChange", "answer", "selected", "trackQuestionGraphicAnalytics", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DisambiguationQuestionViewModel extends ViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<Boolean> _hasUnansweredQuestionFlow;
    private MutableStateFlow<Boolean> _isActiveFlow;
    private final IAnalyticsService analyticsService;
    private final List<DisambiguationAnswerViewModel> answers;
    private List<DisambiguationQuestionViewModel> childQuestions;
    private final String dependencyKey;
    private List<DisambiguationAnswerViewModel> dependentAnswers;
    private final DisambiguationViewModel disambiguationViewModel;
    private String displayText;
    private final boolean hasRecommendations;
    private boolean hasUnansweredQuestion;
    private final String id;
    private boolean isActive;
    private final String locationId;
    private DisambiguationQuestionViewModel parentQuestion;
    private final List<GraphicData> questionGraphics;
    private final String questionText;
    private final int relatedUniversalKey;
    private DisambiguationAnswerViewModel selectedAnswer;
    private boolean shouldDisplayGraphicsIcon;
    private final String type;

    public DisambiguationQuestionViewModel(DisambiguationQuestion question, IAnalyticsService analyticsService, List<GraphicData> list, DisambiguationViewModel disambiguationViewModel) {
        ArrayList arrayListEmptyList;
        boolean z;
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.analyticsService = analyticsService;
        this.questionGraphics = list;
        this.disambiguationViewModel = disambiguationViewModel;
        String strNewGuid = Guid.newGuid();
        Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
        this.id = strNewGuid;
        String questionText = question.getQuestionText();
        String string = StringsKt.trim((CharSequence) (questionText == null ? "" : questionText)).toString();
        this.questionText = string;
        this.displayText = string;
        this.dependencyKey = question.getDependencyKey();
        this.type = question.getType();
        this.locationId = question.getRelatedLocationId();
        this.relatedUniversalKey = question.getRelatedUniversalKey();
        List<DisambiguationAnswer> answers = question.getAnswers();
        if (answers == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (DisambiguationAnswer disambiguationAnswer : answers) {
                DisambiguationAnswerViewModel disambiguationAnswerViewModel = disambiguationAnswer.getKey() != null ? new DisambiguationAnswerViewModel(disambiguationAnswer, null, false, 6, null) : null;
                if (disambiguationAnswerViewModel != null) {
                    arrayList.add(disambiguationAnswerViewModel);
                }
            }
            arrayListEmptyList = arrayList;
        }
        this.answers = arrayListEmptyList;
        List<DisambiguationAnswerViewModel> list2 = arrayListEmptyList;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((DisambiguationAnswerViewModel) it.next()).getAnswer().getAiRecommendation() != null) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        this.hasRecommendations = z;
        boolean z2 = this.dependencyKey == null;
        this.isActive = z2;
        this._isActiveFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(z2));
        this.childQuestions = new ArrayList();
        this._hasUnansweredQuestionFlow = StateFlowKt.MutableStateFlow(false);
        List<GraphicData> list3 = this.questionGraphics;
        this.shouldDisplayGraphicsIcon = (list3 == null || list3.isEmpty() || this.parentQuestion != null) ? false : true;
        Iterator<T> it2 = this.answers.iterator();
        while (it2.hasNext()) {
            ((DisambiguationAnswerViewModel) it2.next()).setQuestion(this);
        }
    }

    public /* synthetic */ DisambiguationQuestionViewModel(DisambiguationQuestion disambiguationQuestion, IAnalyticsService iAnalyticsService, List list, DisambiguationViewModel disambiguationViewModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(disambiguationQuestion, iAnalyticsService, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : disambiguationViewModel);
    }

    public final List<GraphicData> getQuestionGraphics() {
        return this.questionGraphics;
    }

    public final DisambiguationViewModel getDisambiguationViewModel() {
        return this.disambiguationViewModel;
    }

    public final String getId() {
        return this.id;
    }

    public final String getDisplayText() {
        return this.displayText;
    }

    public final void setDisplayText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayText = str;
    }

    public final String getDependencyKey() {
        return this.dependencyKey;
    }

    public final String getType() {
        return this.type;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final int getRelatedUniversalKey() {
        return this.relatedUniversalKey;
    }

    public final List<DisambiguationAnswerViewModel> getAnswers() {
        return this.answers;
    }

    public final boolean getHasRecommendations() {
        return this.hasRecommendations;
    }

    private final void setActive(boolean z) {
        this.isActive = z;
        this._isActiveFlow.setValue(Boolean.valueOf(z));
    }

    public final StateFlow<Boolean> isActiveFlow() {
        return this._isActiveFlow;
    }

    public final DisambiguationQuestionViewModel getParentQuestion() {
        return this.parentQuestion;
    }

    public final void setParentQuestion(DisambiguationQuestionViewModel disambiguationQuestionViewModel) {
        this.parentQuestion = disambiguationQuestionViewModel;
    }

    public final List<DisambiguationQuestionViewModel> getChildQuestions() {
        return this.childQuestions;
    }

    public final void setChildQuestions(List<DisambiguationQuestionViewModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.childQuestions = list;
    }

    public final DisambiguationAnswerViewModel getSelectedAnswer() {
        return this.selectedAnswer;
    }

    public final void setSelectedAnswer(DisambiguationAnswerViewModel disambiguationAnswerViewModel) {
        if (disambiguationAnswerViewModel != null && this.hasUnansweredQuestion) {
            setHasUnansweredQuestion(false);
        }
        this.selectedAnswer = disambiguationAnswerViewModel;
    }

    public final StateFlow<Boolean> getHasUnansweredQuestionFlow() {
        return this._hasUnansweredQuestionFlow;
    }

    public final boolean getHasUnansweredQuestion() {
        return this.hasUnansweredQuestion;
    }

    public final void setHasUnansweredQuestion(boolean z) {
        this.hasUnansweredQuestion = z;
        this._hasUnansweredQuestionFlow.setValue(Boolean.valueOf(z));
    }

    public final boolean getShouldDisplayGraphicsIcon() {
        return this.shouldDisplayGraphicsIcon;
    }

    public final void setShouldDisplayGraphicsIcon(boolean z) {
        this.shouldDisplayGraphicsIcon = z;
    }

    public final void onAnswerSelected(DisambiguationAnswerViewModel newAnswer) {
        String str;
        Intrinsics.checkNotNullParameter(newAnswer, "newAnswer");
        setSelectedAnswer(newAnswer);
        if (this.hasRecommendations) {
            str = newAnswer.getIsAiRecommended() ? "recommended" : "not recommended";
        } else {
            str = PendoAbstractRadioButton.ICON_NONE;
        }
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_QUESTION_ANSWERED, str);
    }

    public final void addDependentAnswers(List<DisambiguationAnswerViewModel> answers) {
        Intrinsics.checkNotNullParameter(answers, "answers");
        if (this.dependentAnswers == null) {
            this.dependentAnswers = new ArrayList();
        }
        List<DisambiguationAnswerViewModel> list = this.dependentAnswers;
        Intrinsics.checkNotNull(list);
        list.addAll(answers);
        Iterator<DisambiguationAnswerViewModel> it = answers.iterator();
        while (it.hasNext()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(it.next(), this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationQuestionViewModel$addDependentAnswers$1, reason: invalid class name */
    /* JADX INFO: compiled from: DisambiguationQuestionViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationQuestionViewModel$addDependentAnswers$1", f = "DisambiguationQuestionViewModel.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DisambiguationAnswerViewModel $answer;
        int label;
        final /* synthetic */ DisambiguationQuestionViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DisambiguationAnswerViewModel disambiguationAnswerViewModel, DisambiguationQuestionViewModel disambiguationQuestionViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$answer = disambiguationAnswerViewModel;
            this.this$0 = disambiguationQuestionViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$answer, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowIsSelectedFlow = this.$answer.isSelectedFlow();
                final DisambiguationQuestionViewModel disambiguationQuestionViewModel = this.this$0;
                final DisambiguationAnswerViewModel disambiguationAnswerViewModel = this.$answer;
                this.label = 1;
                if (stateFlowIsSelectedFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationQuestionViewModel.addDependentAnswers.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        disambiguationQuestionViewModel.onDependentAnswerSelectionChange(disambiguationAnswerViewModel, z);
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
    public final void onDependentAnswerSelectionChange(DisambiguationAnswerViewModel answer, boolean selected) {
        List<DisambiguationQuestionViewModel> list;
        if (selected) {
            setActive(true);
            return;
        }
        List<DisambiguationAnswerViewModel> list2 = this.dependentAnswers;
        Intrinsics.checkNotNull(list2);
        for (DisambiguationAnswerViewModel disambiguationAnswerViewModel : list2) {
            if (disambiguationAnswerViewModel.isSelectedFlow().getValue().booleanValue() && !Intrinsics.areEqual(disambiguationAnswerViewModel.getId(), answer.getId())) {
                return;
            }
        }
        setActive(false);
        setSelectedAnswer(null);
        DisambiguationQuestionViewModel disambiguationQuestionViewModel = this.parentQuestion;
        if (disambiguationQuestionViewModel == null || (list = disambiguationQuestionViewModel.childQuestions) == null) {
            return;
        }
        list.clear();
    }

    public final void trackQuestionGraphicAnalytics() {
        List<GraphicData> list = this.questionGraphics;
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_QUESTION_GRAPHIC, String.valueOf(list != null ? list.size() : 0));
    }
}
