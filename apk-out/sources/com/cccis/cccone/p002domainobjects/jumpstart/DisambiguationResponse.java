package com.cccis.cccone.p002domainobjects.jumpstart;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DisambiguationResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\f\u001a\u00020\rR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "", "questions", "", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationQuestion;", "graphics", "Lcom/cccis/cccone/domainobjects/jumpstart/GraphicData;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getQuestions", "()Ljava/util/List;", "getGraphics", "toDto", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponseDto;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DisambiguationResponse {
    private final List<GraphicData> graphics;
    private final List<DisambiguationQuestion> questions;

    /* JADX WARN: Multi-variable type inference failed */
    public DisambiguationResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public DisambiguationResponse(List<DisambiguationQuestion> list, List<GraphicData> list2) {
        this.questions = list;
        this.graphics = list2;
    }

    public /* synthetic */ DisambiguationResponse(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2);
    }

    public final List<DisambiguationQuestion> getQuestions() {
        return this.questions;
    }

    public final List<GraphicData> getGraphics() {
        return this.graphics;
    }

    public final DisambiguationResponseDto toDto() {
        return new DisambiguationResponseDto(this);
    }
}
