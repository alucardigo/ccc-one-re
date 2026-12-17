package com.airbnb.epoxy;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class EpoxyAdapter extends BaseEpoxyAdapter {
    private DiffHelper diffHelper;
    private final HiddenEpoxyModel hiddenModel = new HiddenEpoxyModel();
    protected final List<EpoxyModel<?>> models = new ModelList();

    @Override // com.airbnb.epoxy.BaseEpoxyAdapter
    List<EpoxyModel<?>> getCurrentModels() {
        return this.models;
    }

    protected void enableDiffing() {
        if (this.diffHelper != null) {
            throw new IllegalStateException("Diffing was already enabled");
        }
        if (!this.models.isEmpty()) {
            throw new IllegalStateException("You must enable diffing before modifying models");
        }
        if (!hasStableIds()) {
            throw new IllegalStateException("You must have stable ids to use diffing");
        }
        this.diffHelper = new DiffHelper(this, false);
    }

    @Override // com.airbnb.epoxy.BaseEpoxyAdapter
    EpoxyModel<?> getModelForPosition(int i) {
        EpoxyModel<?> epoxyModel = this.models.get(i);
        return epoxyModel.isShown() ? epoxyModel : this.hiddenModel;
    }

    protected void notifyModelsChanged() {
        DiffHelper diffHelper = this.diffHelper;
        if (diffHelper == null) {
            throw new IllegalStateException("You must enable diffing before notifying models changed");
        }
        diffHelper.notifyModelChanges();
    }

    protected void notifyModelChanged(EpoxyModel<?> epoxyModel) {
        notifyModelChanged(epoxyModel, null);
    }

    protected void notifyModelChanged(EpoxyModel<?> epoxyModel, Object obj) {
        int modelPosition = getModelPosition(epoxyModel);
        if (modelPosition != -1) {
            notifyItemChanged(modelPosition, obj);
        }
    }

    protected void addModel(EpoxyModel<?> epoxyModel) {
        int size = this.models.size();
        pauseModelListNotifications();
        this.models.add(epoxyModel);
        resumeModelListNotifications();
        notifyItemRangeInserted(size, 1);
    }

    protected void addModels(EpoxyModel<?>... epoxyModelArr) {
        int size = this.models.size();
        int length = epoxyModelArr.length;
        ((ModelList) this.models).ensureCapacity(size + length);
        pauseModelListNotifications();
        Collections.addAll(this.models, epoxyModelArr);
        resumeModelListNotifications();
        notifyItemRangeInserted(size, length);
    }

    protected void addModels(Collection<? extends EpoxyModel<?>> collection) {
        int size = this.models.size();
        pauseModelListNotifications();
        this.models.addAll(collection);
        resumeModelListNotifications();
        notifyItemRangeInserted(size, collection.size());
    }

    protected void insertModelBefore(EpoxyModel<?> epoxyModel, EpoxyModel<?> epoxyModel2) {
        int modelPosition = getModelPosition(epoxyModel2);
        if (modelPosition == -1) {
            throw new IllegalStateException("Model is not added: " + epoxyModel2);
        }
        pauseModelListNotifications();
        this.models.add(modelPosition, epoxyModel);
        resumeModelListNotifications();
        notifyItemInserted(modelPosition);
    }

    protected void insertModelAfter(EpoxyModel<?> epoxyModel, EpoxyModel<?> epoxyModel2) {
        int modelPosition = getModelPosition(epoxyModel2);
        if (modelPosition == -1) {
            throw new IllegalStateException("Model is not added: " + epoxyModel2);
        }
        int i = modelPosition + 1;
        pauseModelListNotifications();
        this.models.add(i, epoxyModel);
        resumeModelListNotifications();
        notifyItemInserted(i);
    }

    protected void removeModel(EpoxyModel<?> epoxyModel) {
        int modelPosition = getModelPosition(epoxyModel);
        if (modelPosition != -1) {
            pauseModelListNotifications();
            this.models.remove(modelPosition);
            resumeModelListNotifications();
            notifyItemRemoved(modelPosition);
        }
    }

    protected void removeAllModels() {
        int size = this.models.size();
        pauseModelListNotifications();
        this.models.clear();
        resumeModelListNotifications();
        notifyItemRangeRemoved(0, size);
    }

    protected void removeAllAfterModel(EpoxyModel<?> epoxyModel) {
        List<EpoxyModel<?>> allModelsAfter = getAllModelsAfter(epoxyModel);
        int size = allModelsAfter.size();
        int size2 = this.models.size();
        pauseModelListNotifications();
        allModelsAfter.clear();
        resumeModelListNotifications();
        notifyItemRangeRemoved(size2 - size, size);
    }

    protected void showModel(EpoxyModel<?> epoxyModel, boolean z) {
        if (epoxyModel.isShown() == z) {
            return;
        }
        epoxyModel.show(z);
        notifyModelChanged(epoxyModel);
    }

    protected void showModel(EpoxyModel<?> epoxyModel) {
        showModel(epoxyModel, true);
    }

    protected void showModels(EpoxyModel<?>... epoxyModelArr) {
        showModels(Arrays.asList(epoxyModelArr));
    }

    protected void showModels(boolean z, EpoxyModel<?>... epoxyModelArr) {
        showModels(Arrays.asList(epoxyModelArr), z);
    }

    protected void showModels(Iterable<EpoxyModel<?>> iterable) {
        showModels(iterable, true);
    }

    protected void showModels(Iterable<EpoxyModel<?>> iterable, boolean z) {
        Iterator<EpoxyModel<?>> it = iterable.iterator();
        while (it.hasNext()) {
            showModel(it.next(), z);
        }
    }

    protected void hideModel(EpoxyModel<?> epoxyModel) {
        showModel(epoxyModel, false);
    }

    protected void hideModels(Iterable<EpoxyModel<?>> iterable) {
        showModels(iterable, false);
    }

    protected void hideModels(EpoxyModel<?>... epoxyModelArr) {
        hideModels(Arrays.asList(epoxyModelArr));
    }

    protected void hideAllAfterModel(EpoxyModel<?> epoxyModel) {
        hideModels(getAllModelsAfter(epoxyModel));
    }

    protected List<EpoxyModel<?>> getAllModelsAfter(EpoxyModel<?> epoxyModel) {
        int modelPosition = getModelPosition(epoxyModel);
        if (modelPosition == -1) {
            throw new IllegalStateException("Model is not added: " + epoxyModel);
        }
        List<EpoxyModel<?>> list = this.models;
        return list.subList(modelPosition + 1, list.size());
    }

    private void pauseModelListNotifications() {
        ((ModelList) this.models).pauseNotifications();
    }

    private void resumeModelListNotifications() {
        ((ModelList) this.models).resumeNotifications();
    }
}
