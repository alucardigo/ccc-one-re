package com.airbnb.epoxy;

/* JADX INFO: loaded from: classes5.dex */
class ControllerModelList extends ModelList {
    private static final ModelList.ModelListObserver OBSERVER = new ModelList.ModelListObserver() { // from class: com.airbnb.epoxy.ControllerModelList.1
        @Override // com.airbnb.epoxy.ModelList.ModelListObserver
        public void onItemRangeInserted(int i, int i2) {
            throw new IllegalStateException("Models cannot be changed once they are added to the controller");
        }

        @Override // com.airbnb.epoxy.ModelList.ModelListObserver
        public void onItemRangeRemoved(int i, int i2) {
            throw new IllegalStateException("Models cannot be changed once they are added to the controller");
        }
    };

    ControllerModelList(int i) {
        super(i);
        pauseNotifications();
    }

    void freeze() {
        setObserver(OBSERVER);
        resumeNotifications();
    }
}
