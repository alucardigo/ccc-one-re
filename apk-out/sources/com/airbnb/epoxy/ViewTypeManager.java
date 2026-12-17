package com.airbnb.epoxy;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class ViewTypeManager {
    private static final Map<Class, Integer> VIEW_TYPE_MAP = new HashMap();
    EpoxyModel<?> lastModelForViewTypeLookup;

    ViewTypeManager() {
    }

    void resetMapForTesting() {
        VIEW_TYPE_MAP.clear();
    }

    int getViewTypeAndRememberModel(EpoxyModel<?> epoxyModel) {
        this.lastModelForViewTypeLookup = epoxyModel;
        return getViewType(epoxyModel);
    }

    static int getViewType(EpoxyModel<?> epoxyModel) {
        int viewType = epoxyModel.getViewType();
        if (viewType != 0) {
            return viewType;
        }
        Class<?> cls = epoxyModel.getClass();
        Map<Class, Integer> map = VIEW_TYPE_MAP;
        Integer numValueOf = map.get(cls);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf((-map.size()) - 1);
            map.put(cls, numValueOf);
        }
        return numValueOf.intValue();
    }

    EpoxyModel<?> getModelForViewType(BaseEpoxyAdapter baseEpoxyAdapter, int i) {
        EpoxyModel<?> epoxyModel = this.lastModelForViewTypeLookup;
        if (epoxyModel != null && getViewType(epoxyModel) == i) {
            return this.lastModelForViewTypeLookup;
        }
        baseEpoxyAdapter.onExceptionSwallowed(new IllegalStateException("Last model did not match expected view type"));
        for (EpoxyModel<?> epoxyModel2 : baseEpoxyAdapter.getCurrentModels()) {
            if (getViewType(epoxyModel2) == i) {
                return epoxyModel2;
            }
        }
        HiddenEpoxyModel hiddenEpoxyModel = new HiddenEpoxyModel();
        if (i == hiddenEpoxyModel.getViewType()) {
            return hiddenEpoxyModel;
        }
        throw new IllegalStateException("Could not find model for view type: " + i);
    }
}
