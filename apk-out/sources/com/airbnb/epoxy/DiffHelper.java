package com.airbnb.epoxy;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class DiffHelper {
    private final BaseEpoxyAdapter adapter;
    private final boolean immutableModels;
    private final RecyclerView.AdapterDataObserver observer;
    private ArrayList<ModelState> oldStateList = new ArrayList<>();
    private Map<Long, ModelState> oldStateMap = new HashMap();
    private ArrayList<ModelState> currentStateList = new ArrayList<>();
    private Map<Long, ModelState> currentStateMap = new HashMap();

    DiffHelper(BaseEpoxyAdapter baseEpoxyAdapter, boolean z) {
        RecyclerView.AdapterDataObserver adapterDataObserver = new RecyclerView.AdapterDataObserver() { // from class: com.airbnb.epoxy.DiffHelper.1
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                throw new UnsupportedOperationException("Diffing is enabled. You should use notifyModelsChanged instead of notifyDataSetChanged");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i, int i2) {
                for (int i3 = i; i3 < i + i2; i3++) {
                    ((ModelState) DiffHelper.this.currentStateList.get(i3)).hashCode = DiffHelper.this.adapter.getCurrentModels().get(i3).hashCode();
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int i, int i2) {
                DiffHelper diffHelper;
                if (i2 == 0) {
                    return;
                }
                if (i2 == 1 || i == DiffHelper.this.currentStateList.size()) {
                    for (int i3 = i; i3 < i + i2; i3++) {
                        DiffHelper.this.currentStateList.add(i3, DiffHelper.this.createStateForPosition(i3));
                    }
                } else {
                    ArrayList arrayList = new ArrayList(i2);
                    int i4 = i;
                    while (true) {
                        int i5 = i + i2;
                        diffHelper = DiffHelper.this;
                        if (i4 >= i5) {
                            break;
                        }
                        arrayList.add(diffHelper.createStateForPosition(i4));
                        i4++;
                    }
                    diffHelper.currentStateList.addAll(i, arrayList);
                }
                int size = DiffHelper.this.currentStateList.size();
                for (int i6 = i + i2; i6 < size; i6++) {
                    ((ModelState) DiffHelper.this.currentStateList.get(i6)).position += i2;
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeRemoved(int i, int i2) {
                if (i2 == 0) {
                    return;
                }
                List listSubList = DiffHelper.this.currentStateList.subList(i, i + i2);
                Iterator it = listSubList.iterator();
                while (it.hasNext()) {
                    DiffHelper.this.currentStateMap.remove(Long.valueOf(((ModelState) it.next()).id));
                }
                listSubList.clear();
                int size = DiffHelper.this.currentStateList.size();
                while (i < size) {
                    ((ModelState) DiffHelper.this.currentStateList.get(i)).position -= i2;
                    i++;
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeMoved(int i, int i2, int i3) {
                if (i == i2) {
                    return;
                }
                if (i3 == 1) {
                    ModelState modelState = (ModelState) DiffHelper.this.currentStateList.remove(i);
                    modelState.position = i2;
                    DiffHelper.this.currentStateList.add(i2, modelState);
                    if (i < i2) {
                        while (i < i2) {
                            ((ModelState) DiffHelper.this.currentStateList.get(i)).position--;
                            i++;
                        }
                        return;
                    }
                    for (int i4 = i2 + 1; i4 <= i; i4++) {
                        ((ModelState) DiffHelper.this.currentStateList.get(i4)).position++;
                    }
                    return;
                }
                throw new IllegalArgumentException("Moving more than 1 item at a time is not supported. Number of items moved: " + i3);
            }
        };
        this.observer = adapterDataObserver;
        this.adapter = baseEpoxyAdapter;
        this.immutableModels = z;
        baseEpoxyAdapter.registerAdapterDataObserver(adapterDataObserver);
    }

    void notifyModelChanges() {
        UpdateOpHelper updateOpHelper = new UpdateOpHelper();
        buildDiff(updateOpHelper);
        this.adapter.unregisterAdapterDataObserver(this.observer);
        notifyChanges(updateOpHelper);
        this.adapter.registerAdapterDataObserver(this.observer);
    }

    private void notifyChanges(UpdateOpHelper updateOpHelper) {
        for (UpdateOp updateOp : updateOpHelper.opList) {
            int i = updateOp.type;
            if (i == 0) {
                this.adapter.notifyItemRangeInserted(updateOp.positionStart, updateOp.itemCount);
            } else if (i == 1) {
                this.adapter.notifyItemRangeRemoved(updateOp.positionStart, updateOp.itemCount);
            } else if (i != 2) {
                if (i == 3) {
                    this.adapter.notifyItemMoved(updateOp.positionStart, updateOp.itemCount);
                } else {
                    throw new IllegalArgumentException("Unknown type: " + updateOp.type);
                }
            } else if (this.immutableModels && updateOp.payloads != null) {
                this.adapter.notifyItemRangeChanged(updateOp.positionStart, updateOp.itemCount, new DiffPayload(updateOp.payloads));
            } else {
                this.adapter.notifyItemRangeChanged(updateOp.positionStart, updateOp.itemCount);
            }
        }
    }

    private UpdateOpHelper buildDiff(UpdateOpHelper updateOpHelper) {
        prepareStateForDiff();
        collectRemovals(updateOpHelper);
        if (this.oldStateList.size() - updateOpHelper.getNumRemovals() != this.currentStateList.size()) {
            collectInsertions(updateOpHelper);
        }
        collectMoves(updateOpHelper);
        collectChanges(updateOpHelper);
        resetOldState();
        return updateOpHelper;
    }

    private void resetOldState() {
        this.oldStateList.clear();
        this.oldStateMap.clear();
    }

    private void prepareStateForDiff() {
        this.oldStateList.clear();
        this.oldStateMap.clear();
        ArrayList<ModelState> arrayList = this.oldStateList;
        ArrayList<ModelState> arrayList2 = this.currentStateList;
        this.oldStateList = arrayList2;
        this.currentStateList = arrayList;
        Map<Long, ModelState> map = this.oldStateMap;
        this.oldStateMap = this.currentStateMap;
        this.currentStateMap = map;
        Iterator<ModelState> it = arrayList2.iterator();
        while (it.hasNext()) {
            it.next().pair = null;
        }
        int size = this.adapter.getCurrentModels().size();
        this.currentStateList.ensureCapacity(size);
        for (int i = 0; i < size; i++) {
            this.currentStateList.add(createStateForPosition(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ModelState createStateForPosition(int i) {
        EpoxyModel<?> epoxyModel = this.adapter.getCurrentModels().get(i);
        epoxyModel.addedToAdapter = true;
        ModelState modelStateBuild = ModelState.build(epoxyModel, i, this.immutableModels);
        ModelState modelStatePut = this.currentStateMap.put(Long.valueOf(modelStateBuild.id), modelStateBuild);
        if (modelStatePut == null) {
            return modelStateBuild;
        }
        int i2 = modelStatePut.position;
        throw new IllegalStateException("Two models have the same ID. ID's must be unique! Model at position " + i + ": " + epoxyModel + " Model at position " + i2 + ": " + this.adapter.getCurrentModels().get(i2));
    }

    private void collectRemovals(UpdateOpHelper updateOpHelper) {
        for (ModelState modelState : this.oldStateList) {
            modelState.position -= updateOpHelper.getNumRemovals();
            modelState.pair = this.currentStateMap.get(Long.valueOf(modelState.id));
            if (modelState.pair != null) {
                modelState.pair.pair = modelState;
            } else {
                updateOpHelper.remove(modelState.position);
            }
        }
    }

    private void collectInsertions(UpdateOpHelper updateOpHelper) {
        Iterator<ModelState> it = this.oldStateList.iterator();
        for (ModelState modelState : this.currentStateList) {
            if (modelState.pair != null) {
                ModelState nextItemWithPair = getNextItemWithPair(it);
                if (nextItemWithPair != null) {
                    nextItemWithPair.position += updateOpHelper.getNumInsertions();
                }
            } else {
                updateOpHelper.add(modelState.position);
            }
        }
    }

    private void collectChanges(UpdateOpHelper updateOpHelper) {
        boolean z;
        for (ModelState modelState : this.currentStateList) {
            ModelState modelState2 = modelState.pair;
            if (modelState2 != null) {
                if (this.immutableModels) {
                    if (modelState2.model.isDebugValidationEnabled()) {
                        modelState2.model.validateStateHasNotChangedSinceAdded("Model was changed before it could be diffed.", modelState2.position);
                    }
                    z = !modelState2.model.equals(modelState.model);
                } else {
                    z = modelState2.hashCode != modelState.hashCode;
                }
                if (z) {
                    updateOpHelper.update(modelState.position, modelState2.model);
                }
            }
        }
    }

    private void collectMoves(UpdateOpHelper updateOpHelper) {
        Iterator<ModelState> it = this.oldStateList.iterator();
        while (true) {
            ModelState nextItemWithPair = null;
            for (ModelState modelState : this.currentStateList) {
                if (modelState.pair == null) {
                    if (updateOpHelper.moves.isEmpty()) {
                        continue;
                    } else {
                        modelState.pairWithSelf();
                    }
                }
                if (nextItemWithPair == null && (nextItemWithPair = getNextItemWithPair(it)) == null) {
                    nextItemWithPair = modelState.pair;
                }
                while (true) {
                    if (nextItemWithPair != null) {
                        updateItemPosition(modelState.pair, updateOpHelper.moves);
                        updateItemPosition(nextItemWithPair, updateOpHelper.moves);
                        if (modelState.id != nextItemWithPair.id || modelState.position != nextItemWithPair.position) {
                            int i = modelState.pair.position - modelState.position;
                            int i2 = nextItemWithPair.pair.position - nextItemWithPair.position;
                            if (i != 0 || i2 != 0) {
                                if (i2 > i) {
                                    updateOpHelper.move(nextItemWithPair.position, nextItemWithPair.pair.position);
                                    nextItemWithPair.position = nextItemWithPair.pair.position;
                                    nextItemWithPair.lastMoveOp = updateOpHelper.getNumMoves();
                                    nextItemWithPair = getNextItemWithPair(it);
                                } else {
                                    updateOpHelper.move(modelState.pair.position, modelState.position);
                                    modelState.pair.position = modelState.position;
                                    modelState.pair.lastMoveOp = updateOpHelper.getNumMoves();
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            return;
        }
    }

    private void updateItemPosition(ModelState modelState, List<UpdateOp> list) {
        int size = list.size();
        for (int i = modelState.lastMoveOp; i < size; i++) {
            UpdateOp updateOp = list.get(i);
            int i2 = updateOp.positionStart;
            int i3 = updateOp.itemCount;
            if (modelState.position > i2 && modelState.position <= i3) {
                modelState.position--;
            } else if (modelState.position < i2 && modelState.position >= i3) {
                modelState.position++;
            }
        }
        modelState.lastMoveOp = size;
    }

    private ModelState getNextItemWithPair(Iterator<ModelState> it) {
        ModelState next;
        loop0: while (true) {
            next = null;
            while (next == null && it.hasNext()) {
                next = it.next();
                if (next.pair == null) {
                }
            }
            break loop0;
        }
        return next;
    }
}
