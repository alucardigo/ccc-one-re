package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels;

import com.cccis.cccone.p002domainobjects.jumpstart.AiRecommendation;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationAnswer;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DisambiguationAnswerViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020 J\b\u0010\"\u001a\u00020 H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001e¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationAnswerViewModel;", "", "answer", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationAnswer;", "question", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;", "isSelected", "", "<init>", "(Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationAnswer;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;Z)V", "getAnswer", "()Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationAnswer;", "getQuestion", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;", "setQuestion", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;)V", "answerText", "", "getAnswerText", "()Ljava/lang/String;", "answerKey", "getAnswerKey", "id", "getId", "isAiRecommended", "()Z", "_isSelectedFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isSelectedFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "onSelected", "", "deselect", "select", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DisambiguationAnswerViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<Boolean> _isSelectedFlow;
    private final DisambiguationAnswer answer;
    private final String answerKey;
    private final String answerText;
    private final boolean isAiRecommended;
    private boolean isSelected;
    private DisambiguationQuestionViewModel question;

    public DisambiguationAnswerViewModel(DisambiguationAnswer answer, DisambiguationQuestionViewModel disambiguationQuestionViewModel, boolean z) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        this.answer = answer;
        this.question = disambiguationQuestionViewModel;
        this.isSelected = z;
        String answerText = answer.getAnswerText();
        this.answerText = answerText == null ? "" : answerText;
        String key = answer.getKey();
        this.answerKey = key != null ? key : "";
        AiRecommendation aiRecommendation = answer.getAiRecommendation();
        this.isAiRecommended = aiRecommendation != null ? Intrinsics.areEqual((Object) aiRecommendation.getIsRecommended(), (Object) true) : false;
        this._isSelectedFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.isSelected));
    }

    public /* synthetic */ DisambiguationAnswerViewModel(DisambiguationAnswer disambiguationAnswer, DisambiguationQuestionViewModel disambiguationQuestionViewModel, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(disambiguationAnswer, (i & 2) != 0 ? null : disambiguationQuestionViewModel, (i & 4) != 0 ? false : z);
    }

    public final DisambiguationAnswer getAnswer() {
        return this.answer;
    }

    public final DisambiguationQuestionViewModel getQuestion() {
        return this.question;
    }

    public final void setQuestion(DisambiguationQuestionViewModel disambiguationQuestionViewModel) {
        this.question = disambiguationQuestionViewModel;
    }

    public final String getAnswerText() {
        return this.answerText;
    }

    public final String getAnswerKey() {
        return this.answerKey;
    }

    public final String getId() {
        return this.answerText;
    }

    /* JADX INFO: renamed from: isAiRecommended, reason: from getter */
    public final boolean getIsAiRecommended() {
        return this.isAiRecommended;
    }

    public final StateFlow<Boolean> isSelectedFlow() {
        return this._isSelectedFlow;
    }

    public final void onSelected() {
        List<DisambiguationAnswerViewModel> answers;
        DisambiguationQuestionViewModel disambiguationQuestionViewModel = this.question;
        if (disambiguationQuestionViewModel != null && (answers = disambiguationQuestionViewModel.getAnswers()) != null) {
            Iterator<T> it = answers.iterator();
            while (it.hasNext()) {
                ((DisambiguationAnswerViewModel) it.next()).deselect();
            }
        }
        select();
        DisambiguationQuestionViewModel disambiguationQuestionViewModel2 = this.question;
        if (disambiguationQuestionViewModel2 != null) {
            disambiguationQuestionViewModel2.onAnswerSelected(this);
        }
    }

    public final void deselect() {
        this.isSelected = false;
        this._isSelectedFlow.setValue(false);
    }

    private final void select() {
        this.isSelected = true;
        this._isSelectedFlow.setValue(true);
    }
}
