package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels;

import com.cccis.cccone.p002domainobjects.jumpstart.GraphicData;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisambiguationGraphicsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a¢\u0006\u0002\u0010\u001bJ\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J%\u0010\u001e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0012HÖ\u0081\u0004R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/QuestionGraphicData;", "", "callouts", "", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lcom/cccis/cccone/domainobjects/jumpstart/GraphicData;", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/domainobjects/jumpstart/GraphicData;)V", "getCallouts", "()Ljava/util/List;", "setCallouts", "(Ljava/util/List;)V", "getData", "()Lcom/cccis/cccone/domainobjects/jumpstart/GraphicData;", "setData", "(Lcom/cccis/cccone/domainobjects/jumpstart/GraphicData;)V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "addCallouts", "", FirebaseAnalytics.Param.ITEMS, "", "([Ljava/lang/Number;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuestionGraphicData {
    public static final int $stable = 8;
    private List<Number> callouts;
    private GraphicData data;
    private String id;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuestionGraphicData copy$default(QuestionGraphicData questionGraphicData, List list, GraphicData graphicData, int i, Object obj) {
        if ((i & 1) != 0) {
            list = questionGraphicData.callouts;
        }
        if ((i & 2) != 0) {
            graphicData = questionGraphicData.data;
        }
        return questionGraphicData.copy(list, graphicData);
    }

    public final List<Number> component1() {
        return this.callouts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GraphicData getData() {
        return this.data;
    }

    public final QuestionGraphicData copy(List<Number> callouts, GraphicData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new QuestionGraphicData(callouts, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionGraphicData)) {
            return false;
        }
        QuestionGraphicData questionGraphicData = (QuestionGraphicData) other;
        return Intrinsics.areEqual(this.callouts, questionGraphicData.callouts) && Intrinsics.areEqual(this.data, questionGraphicData.data);
    }

    public int hashCode() {
        List<Number> list = this.callouts;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "QuestionGraphicData(callouts=" + this.callouts + ", data=" + this.data + ")";
    }

    public QuestionGraphicData(List<Number> list, GraphicData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.callouts = list;
        this.data = data;
        this.id = ((int) data.getGroupId()) + ServerSentEventKt.SPACE + ((int) this.data.getGroupOrder()) + ServerSentEventKt.SPACE + ((int) this.data.getSubGroupId()) + ServerSentEventKt.SPACE + ((int) this.data.getSubGroupOrder());
    }

    public final List<Number> getCallouts() {
        return this.callouts;
    }

    public final GraphicData getData() {
        return this.data;
    }

    public final void setCallouts(List<Number> list) {
        this.callouts = list;
    }

    public final void setData(GraphicData graphicData) {
        Intrinsics.checkNotNullParameter(graphicData, "<set-?>");
        this.data = graphicData;
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void addCallouts(Number[] items) {
        List<Number> list;
        Intrinsics.checkNotNullParameter(items, "items");
        for (Number number : items) {
            List<Number> list2 = this.callouts;
            Object obj = null;
            if (list2 != null) {
                for (Object obj2 : list2) {
                    if (((Number) obj2).intValue() == number.intValue()) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (Number) obj;
            }
            if (obj == null && (list = this.callouts) != null) {
                list.add(number);
            }
        }
    }
}
