package sdk.pendo.io.actions;

import sdk.pendo.io.models.GuideModel;

/* JADX INFO: loaded from: classes10.dex */
public interface GuideShowDeciderInterface {
    boolean isOngoingMultiStep(int i);

    boolean shouldShowGuide(GuideModel guideModel, int i);
}
