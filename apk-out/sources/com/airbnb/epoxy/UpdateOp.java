package com.airbnb.epoxy;

import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes5.dex */
class UpdateOp {
    static final int ADD = 0;
    static final int MOVE = 3;
    static final int REMOVE = 1;
    static final int UPDATE = 2;
    int itemCount;
    ArrayList<EpoxyModel<?>> payloads;
    int positionStart;
    int type;

    private UpdateOp() {
    }

    static UpdateOp instance(int i, int i2, int i3, EpoxyModel<?> epoxyModel) {
        UpdateOp updateOp = new UpdateOp();
        updateOp.type = i;
        updateOp.positionStart = i2;
        updateOp.itemCount = i3;
        updateOp.addPayload(epoxyModel);
        return updateOp;
    }

    int positionEnd() {
        return this.positionStart + this.itemCount;
    }

    boolean isAfter(int i) {
        return i < this.positionStart;
    }

    boolean isBefore(int i) {
        return i >= positionEnd();
    }

    boolean contains(int i) {
        return i >= this.positionStart && i < positionEnd();
    }

    void addPayload(EpoxyModel<?> epoxyModel) {
        if (epoxyModel == null) {
            return;
        }
        ArrayList<EpoxyModel<?>> arrayList = this.payloads;
        if (arrayList == null) {
            this.payloads = new ArrayList<>(1);
        } else if (arrayList.size() == 1) {
            this.payloads.ensureCapacity(10);
        }
        this.payloads.add(epoxyModel);
    }

    public String toString() {
        return "UpdateOp{type=" + this.type + ", positionStart=" + this.positionStart + ", itemCount=" + this.itemCount + AbstractJsonLexerKt.END_OBJ;
    }
}
