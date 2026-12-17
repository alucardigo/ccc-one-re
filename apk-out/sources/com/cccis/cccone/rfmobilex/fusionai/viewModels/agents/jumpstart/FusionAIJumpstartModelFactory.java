package com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.jumpstart;

import com.cccis.cccone.rfmobilex.fusionai.domainObjects.FusionAIArtifact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FusionAIJumpstartModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartModelFactory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/jumpstart/FusionAIJumpstartModel;", "savedState", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAIJumpstartModelFactory {
    public static /* synthetic */ FusionAIJumpstartModel createInstance$default(FusionAIJumpstartModelFactory fusionAIJumpstartModelFactory, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return fusionAIJumpstartModelFactory.createInstance(str);
    }

    public final FusionAIJumpstartModel createInstance(String savedState) {
        if (savedState != null) {
            return FusionAIJumpstartModel.INSTANCE.fromJson(savedState);
        }
        EnumEntries<FusionAIJumpstartWorkflowStepId> entries = FusionAIJumpstartWorkflowStepId.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        Iterator<FusionAIJumpstartWorkflowStepId> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(FusionAIJumpstartWorkflowStepId.toWorkflowStep$default(it.next(), null, 1, null));
        }
        return new FusionAIJumpstartModel(false, (String) null, (List) null, (List) null, (List) arrayList, (List) null, (FusionAIWorkfileInfo) null, (FusionAIArtifact) null, (FusionAIClassifiedPhotoArtifact) null, 495, (DefaultConstructorMarker) null);
    }
}
