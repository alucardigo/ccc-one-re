package com.airbnb.epoxy;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class UpdateOpHelper {
    private UpdateOp lastOp;
    private int numInsertionBatches;
    private int numInsertions;
    private int numRemovalBatches;
    private int numRemovals;
    final List<UpdateOp> opList = new ArrayList();
    final List<UpdateOp> moves = new ArrayList();

    UpdateOpHelper() {
    }

    void reset() {
        this.opList.clear();
        this.moves.clear();
        this.lastOp = null;
        this.numInsertions = 0;
        this.numInsertionBatches = 0;
        this.numRemovals = 0;
        this.numRemovalBatches = 0;
    }

    void add(int i) {
        add(i, 1);
    }

    void add(int i, int i2) {
        this.numInsertions += i2;
        if (isLastOp(0) && (this.lastOp.contains(i) || this.lastOp.positionEnd() == i)) {
            addItemsToLastOperation(i2, null);
        } else {
            this.numInsertionBatches++;
            addNewOperation(0, i, i2);
        }
    }

    void update(int i) {
        update(i, null);
    }

    void update(int i, EpoxyModel<?> epoxyModel) {
        if (isLastOp(2)) {
            if (this.lastOp.positionStart == i + 1) {
                addItemsToLastOperation(1, epoxyModel);
                this.lastOp.positionStart = i;
                return;
            } else if (this.lastOp.positionEnd() == i) {
                addItemsToLastOperation(1, epoxyModel);
                return;
            } else if (this.lastOp.contains(i)) {
                addItemsToLastOperation(0, epoxyModel);
                return;
            } else {
                addNewOperation(2, i, 1, epoxyModel);
                return;
            }
        }
        addNewOperation(2, i, 1, epoxyModel);
    }

    void remove(int i) {
        remove(i, 1);
    }

    void remove(int i, int i2) {
        this.numRemovals += i2;
        if (isLastOp(1)) {
            if (this.lastOp.positionStart != i) {
                if (this.lastOp.isAfter(i) && i + i2 >= this.lastOp.positionStart) {
                    this.lastOp.positionStart = i;
                }
            }
            addItemsToLastOperation(i2, null);
            return;
        }
        this.numRemovalBatches++;
        addNewOperation(1, i, i2);
    }

    private boolean isLastOp(int i) {
        UpdateOp updateOp = this.lastOp;
        return updateOp != null && updateOp.type == i;
    }

    private void addNewOperation(int i, int i2, int i3) {
        addNewOperation(i, i2, i3, null);
    }

    private void addNewOperation(int i, int i2, int i3, EpoxyModel<?> epoxyModel) {
        UpdateOp updateOpInstance = UpdateOp.instance(i, i2, i3, epoxyModel);
        this.lastOp = updateOpInstance;
        this.opList.add(updateOpInstance);
    }

    private void addItemsToLastOperation(int i, EpoxyModel<?> epoxyModel) {
        this.lastOp.itemCount += i;
        this.lastOp.addPayload(epoxyModel);
    }

    void move(int i, int i2) {
        this.lastOp = null;
        UpdateOp updateOpInstance = UpdateOp.instance(3, i, i2, null);
        this.opList.add(updateOpInstance);
        this.moves.add(updateOpInstance);
    }

    int getNumRemovals() {
        return this.numRemovals;
    }

    boolean hasRemovals() {
        return this.numRemovals > 0;
    }

    int getNumInsertions() {
        return this.numInsertions;
    }

    boolean hasInsertions() {
        return this.numInsertions > 0;
    }

    int getNumMoves() {
        return this.moves.size();
    }

    int getNumInsertionBatches() {
        return this.numInsertionBatches;
    }

    int getNumRemovalBatches() {
        return this.numRemovalBatches;
    }
}
