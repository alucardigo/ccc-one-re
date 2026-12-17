package com.cccis.cccone.p002domainobjects.jumpstart;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisambiguationQuestion.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationQuestion;", "", "type", "", "category", "questionText", "dependencyKey", "relatedUniversalKey", "", "relatedLocationId", "answers", "", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationAnswer;", "graphicReferences", "Lcom/cccis/cccone/domainobjects/jumpstart/GraphicDataReference;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getCategory", "getQuestionText", "getDependencyKey", "getRelatedUniversalKey", "()I", "getRelatedLocationId", "getAnswers", "()Ljava/util/List;", "getGraphicReferences", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DisambiguationQuestion {
    private final List<DisambiguationAnswer> answers;
    private final String category;
    private final String dependencyKey;
    private final List<GraphicDataReference> graphicReferences;
    private final String questionText;
    private final String relatedLocationId;
    private final int relatedUniversalKey;
    private final String type;

    public DisambiguationQuestion(String type, String category, String str, String str2, int i, String str3, List<DisambiguationAnswer> list, List<GraphicDataReference> list2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(category, "category");
        this.type = type;
        this.category = category;
        this.questionText = str;
        this.dependencyKey = str2;
        this.relatedUniversalKey = i;
        this.relatedLocationId = str3;
        this.answers = list;
        this.graphicReferences = list2;
    }

    public /* synthetic */ DisambiguationQuestion(String str, String str2, String str3, String str4, int i, String str5, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, i, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : list, (i2 & 128) != 0 ? null : list2);
    }

    public final String getType() {
        return this.type;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getQuestionText() {
        return this.questionText;
    }

    public final String getDependencyKey() {
        return this.dependencyKey;
    }

    public final int getRelatedUniversalKey() {
        return this.relatedUniversalKey;
    }

    public final String getRelatedLocationId() {
        return this.relatedLocationId;
    }

    public final List<DisambiguationAnswer> getAnswers() {
        return this.answers;
    }

    public final List<GraphicDataReference> getGraphicReferences() {
        return this.graphicReferences;
    }
}
