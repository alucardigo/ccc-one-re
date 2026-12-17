package com.cccis.cccone.p002domainobjects.jumpstart;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DisambiguationAnswer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0011\n\u0002\b\u000f\u0018\u00002\u00020\u0001Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR%\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationAnswer;", "", "answerText", "", "key", "callouts", "", "", "subGroupKeys", "Lcom/cccis/cccone/domainobjects/jumpstart/PartSubGroupKey;", "acknowledgment", "Lcom/cccis/cccone/domainobjects/jumpstart/FacetAcknowledgment;", "aiRecommendation", "Lcom/cccis/cccone/domainobjects/jumpstart/AiRecommendation;", "subGroupCallouts", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainobjects/jumpstart/FacetAcknowledgment;Lcom/cccis/cccone/domainobjects/jumpstart/AiRecommendation;Ljava/util/Map;)V", "getAnswerText", "()Ljava/lang/String;", "getKey", "getCallouts", "()Ljava/util/List;", "getSubGroupKeys", "getAcknowledgment", "()Lcom/cccis/cccone/domainobjects/jumpstart/FacetAcknowledgment;", "getAiRecommendation", "()Lcom/cccis/cccone/domainobjects/jumpstart/AiRecommendation;", "getSubGroupCallouts", "()Ljava/util/Map;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DisambiguationAnswer {
    private final FacetAcknowledgment acknowledgment;
    private final AiRecommendation aiRecommendation;
    private final String answerText;
    private final List<Number> callouts;
    private final String key;
    private final Map<String, Number[]> subGroupCallouts;
    private final List<PartSubGroupKey> subGroupKeys;

    /* JADX WARN: Multi-variable type inference failed */
    public DisambiguationAnswer(String str, String str2, List<? extends Number> list, List<PartSubGroupKey> list2, FacetAcknowledgment facetAcknowledgment, AiRecommendation aiRecommendation, Map<String, Number[]> map) {
        this.answerText = str;
        this.key = str2;
        this.callouts = list;
        this.subGroupKeys = list2;
        this.acknowledgment = facetAcknowledgment;
        this.aiRecommendation = aiRecommendation;
        this.subGroupCallouts = map;
    }

    public /* synthetic */ DisambiguationAnswer(String str, String str2, List list, List list2, FacetAcknowledgment facetAcknowledgment, AiRecommendation aiRecommendation, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? null : facetAcknowledgment, (i & 32) != 0 ? null : aiRecommendation, (i & 64) != 0 ? null : map);
    }

    public final String getAnswerText() {
        return this.answerText;
    }

    public final String getKey() {
        return this.key;
    }

    public final List<Number> getCallouts() {
        return this.callouts;
    }

    public final List<PartSubGroupKey> getSubGroupKeys() {
        return this.subGroupKeys;
    }

    public final FacetAcknowledgment getAcknowledgment() {
        return this.acknowledgment;
    }

    public final AiRecommendation getAiRecommendation() {
        return this.aiRecommendation;
    }

    public final Map<String, Number[]> getSubGroupCallouts() {
        return this.subGroupCallouts;
    }
}
