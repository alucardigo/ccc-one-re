package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels;

import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import io.ktor.sse.ServerSentEventKt;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GraphicsGroupSelectionModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"toSubgroupModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartSubgroupModel;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/QuestionGraphicData;", "isSelected", "", "tag", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class GraphicsGroupSelectionModelKt {
    public static final JumpstartSubgroupModel toSubgroupModel(QuestionGraphicData questionGraphicData, boolean z, int i) {
        Intrinsics.checkNotNullParameter(questionGraphicData, "<this>");
        ArrayList arrayList = new ArrayList();
        List<Number> callouts = questionGraphicData.getCallouts();
        if (callouts != null && !callouts.isEmpty()) {
            arrayList = CollectionExtensionsKt.compactMap(callouts, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.GraphicsGroupSelectionModelKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GraphicsGroupSelectionModelKt.toSubgroupModel$lambda$0$0((Number) obj);
                }
            });
        }
        List list = arrayList;
        String str = ((int) questionGraphicData.getData().getGroupId()) + ServerSentEventKt.SPACE + ((int) questionGraphicData.getData().getGroupOrder());
        String str2 = ((int) questionGraphicData.getData().getSubGroupId()) + ServerSentEventKt.SPACE + ((int) questionGraphicData.getData().getSubGroupOrder());
        String subGroupDescription = questionGraphicData.getData().getSubGroupDescription();
        String str3 = subGroupDescription == null ? "" : subGroupDescription;
        short subGroupOrder = questionGraphicData.getData().getSubGroupOrder();
        String groupDescription = questionGraphicData.getData().getGroupDescription();
        String str4 = groupDescription == null ? "" : groupDescription;
        short groupOrder = questionGraphicData.getData().getGroupOrder();
        String artId = questionGraphicData.getData().getArtId();
        String str5 = artId != null ? artId : "";
        String artId2 = questionGraphicData.getData().getArtId();
        String artImageUrl = questionGraphicData.getData().getArtImageUrl();
        return new JumpstartSubgroupModel(str2, str3, i, subGroupOrder, str, str4, groupOrder, new SVGModel(str5, i, list, false, (artImageUrl == null || artImageUrl.length() == 0) ? null : new URL(questionGraphicData.getData().getArtImageUrl()), artId2), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toSubgroupModel$lambda$0$0(Number it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "Layer_" + it.intValue();
    }
}
