package com.airbnb.epoxy;

import com.airbnb.epoxy.EpoxyController;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ControllerHelper<T extends EpoxyController> {
    public abstract void resetAutoModels();

    protected void validateModelHashCodesHaveNotChanged(T t) {
        List<EpoxyModel<?>> copyOfModels = t.getAdapter().getCopyOfModels();
        for (int i = 0; i < copyOfModels.size(); i++) {
            copyOfModels.get(i).validateStateHasNotChangedSinceAdded("Model has changed since it was added to the controller.", i);
        }
    }

    protected void setControllerToStageTo(EpoxyModel<?> epoxyModel, T t) {
        epoxyModel.controllerToStageTo = t;
    }
}
