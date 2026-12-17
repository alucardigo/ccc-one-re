package com.airbnb.epoxy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class EpoxyModel<T> {
    private static long idCounter = -1;
    boolean addedToAdapter;
    EpoxyController controllerToStageTo;
    private boolean currentlyInInterceptors;
    private EpoxyController firstControllerAddedTo;
    private boolean hasDefaultId;
    private int hashCodeWhenAdded;
    private long id;
    private int layout;
    private boolean shown;
    private SpanSizeOverrideCallback spanSizeOverride;

    public interface AddPredicate {
        boolean addIf();
    }

    public interface SpanSizeOverrideCallback {
        int getSpanSize(int i, int i2, int i3);
    }

    public void bind(T t) {
    }

    protected abstract int getDefaultLayout();

    public int getSpanSize(int i, int i2, int i3) {
        return 1;
    }

    public boolean onFailedToRecycleView(T t) {
        return false;
    }

    public void onViewAttachedToWindow(T t) {
    }

    public void onViewDetachedFromWindow(T t) {
    }

    public void onVisibilityChanged(float f, float f2, int i, int i2, T t) {
    }

    public void onVisibilityStateChanged(int i, T t) {
    }

    public void preBind(T t, EpoxyModel<?> epoxyModel) {
    }

    public boolean shouldSaveViewState() {
        return false;
    }

    public void unbind(T t) {
    }

    protected EpoxyModel(long j) {
        this.shown = true;
        id(j);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EpoxyModel() {
        long j = idCounter;
        idCounter = j - 1;
        this(j);
        this.hasDefaultId = true;
    }

    boolean hasDefaultId() {
        return this.hasDefaultId;
    }

    protected int getViewType() {
        return getLayout();
    }

    public View buildView(ViewGroup viewGroup) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(getLayout(), viewGroup, false);
    }

    public void bind(T t, List<Object> list) {
        bind(t);
    }

    public void bind(T t, EpoxyModel<?> epoxyModel) {
        bind(t);
    }

    public long id() {
        return this.id;
    }

    public EpoxyModel<T> id(long j) {
        if ((this.addedToAdapter || this.firstControllerAddedTo != null) && j != this.id) {
            throw new IllegalEpoxyUsage("Cannot change a model's id after it has been added to the adapter.");
        }
        this.hasDefaultId = false;
        this.id = j;
        return this;
    }

    public EpoxyModel<T> id(Number... numberArr) {
        long j = 0;
        if (numberArr != null) {
            int length = numberArr.length;
            long jHashLong64Bit = 0;
            for (int i = 0; i < length; i++) {
                Number number = numberArr[i];
                jHashLong64Bit = (jHashLong64Bit * 31) + IdUtils.hashLong64Bit(number == null ? 0L : number.hashCode());
            }
            j = jHashLong64Bit;
        }
        return id(j);
    }

    public EpoxyModel<T> id(long j, long j2) {
        return id((IdUtils.hashLong64Bit(j) * 31) + IdUtils.hashLong64Bit(j2));
    }

    public EpoxyModel<T> id(CharSequence charSequence) {
        id(IdUtils.hashString64Bit(charSequence));
        return this;
    }

    public EpoxyModel<T> id(CharSequence charSequence, CharSequence... charSequenceArr) {
        long jHashString64Bit = IdUtils.hashString64Bit(charSequence);
        if (charSequenceArr != null) {
            for (CharSequence charSequence2 : charSequenceArr) {
                jHashString64Bit = (jHashString64Bit * 31) + IdUtils.hashString64Bit(charSequence2);
            }
        }
        return id(jHashString64Bit);
    }

    public EpoxyModel<T> id(CharSequence charSequence, long j) {
        id((IdUtils.hashString64Bit(charSequence) * 31) + IdUtils.hashLong64Bit(j));
        return this;
    }

    public EpoxyModel<T> layout(int i) {
        onMutation();
        this.layout = i;
        return this;
    }

    public final int getLayout() {
        int i = this.layout;
        return i == 0 ? getDefaultLayout() : i;
    }

    public EpoxyModel<T> reset() {
        onMutation();
        this.layout = 0;
        this.shown = true;
        return this;
    }

    public void addTo(EpoxyController epoxyController) {
        epoxyController.addInternal(this);
    }

    public void addIf(boolean z, EpoxyController epoxyController) {
        if (z) {
            addTo(epoxyController);
            return;
        }
        EpoxyController epoxyController2 = this.controllerToStageTo;
        if (epoxyController2 != null) {
            epoxyController2.clearModelFromStaging(this);
            this.controllerToStageTo = null;
        }
    }

    public void addIf(AddPredicate addPredicate, EpoxyController epoxyController) {
        addIf(addPredicate.addIf(), epoxyController);
    }

    protected final void addWithDebugValidation(EpoxyController epoxyController) {
        if (epoxyController == null) {
            throw new IllegalArgumentException("Controller cannot be null");
        }
        if (epoxyController.isModelAddedMultipleTimes(this)) {
            throw new IllegalEpoxyUsage("This model was already added to the controller at position " + epoxyController.getFirstIndexOfModelInBuildingList(this));
        }
        if (this.firstControllerAddedTo == null) {
            this.firstControllerAddedTo = epoxyController;
            this.hashCodeWhenAdded = hashCode();
            epoxyController.addAfterInterceptorCallback(new EpoxyController.ModelInterceptorCallback() { // from class: com.airbnb.epoxy.EpoxyModel.1
                @Override // com.airbnb.epoxy.EpoxyController.ModelInterceptorCallback
                public void onInterceptorsStarted(EpoxyController epoxyController2) {
                    EpoxyModel.this.currentlyInInterceptors = true;
                }

                @Override // com.airbnb.epoxy.EpoxyController.ModelInterceptorCallback
                public void onInterceptorsFinished(EpoxyController epoxyController2) {
                    EpoxyModel epoxyModel = EpoxyModel.this;
                    epoxyModel.hashCodeWhenAdded = epoxyModel.hashCode();
                    EpoxyModel.this.currentlyInInterceptors = false;
                }
            });
        }
    }

    boolean isDebugValidationEnabled() {
        return this.firstControllerAddedTo != null;
    }

    protected final void onMutation() {
        if (isDebugValidationEnabled() && !this.currentlyInInterceptors) {
            throw new ImmutableModelException(this, getPosition(this.firstControllerAddedTo, this));
        }
        EpoxyController epoxyController = this.controllerToStageTo;
        if (epoxyController != null) {
            epoxyController.setStagedModel(this);
        }
    }

    private static int getPosition(EpoxyController epoxyController, EpoxyModel<?> epoxyModel) {
        if (epoxyController.isBuildingModels()) {
            return epoxyController.getFirstIndexOfModelInBuildingList(epoxyModel);
        }
        return epoxyController.getAdapter().getModelPosition(epoxyModel);
    }

    protected final void validateStateHasNotChangedSinceAdded(String str, int i) {
        if (isDebugValidationEnabled() && !this.currentlyInInterceptors && this.hashCodeWhenAdded != hashCode()) {
            throw new ImmutableModelException(this, str, i);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EpoxyModel)) {
            return false;
        }
        EpoxyModel epoxyModel = (EpoxyModel) obj;
        return this.id == epoxyModel.id && getViewType() == epoxyModel.getViewType() && this.shown == epoxyModel.shown;
    }

    public int hashCode() {
        long j = this.id;
        return (((((int) (j ^ (j >>> 32))) * 31) + getViewType()) * 31) + (this.shown ? 1 : 0);
    }

    public EpoxyModel<T> spanSizeOverride(SpanSizeOverrideCallback spanSizeOverrideCallback) {
        this.spanSizeOverride = spanSizeOverrideCallback;
        return this;
    }

    public final int spanSize(int i, int i2, int i3) {
        SpanSizeOverrideCallback spanSizeOverrideCallback = this.spanSizeOverride;
        if (spanSizeOverrideCallback != null) {
            return spanSizeOverrideCallback.getSpanSize(i, i2, i3);
        }
        return getSpanSize(i, i2, i3);
    }

    public EpoxyModel<T> show() {
        return show(true);
    }

    public EpoxyModel<T> show(boolean z) {
        onMutation();
        this.shown = z;
        return this;
    }

    public EpoxyModel<T> hide() {
        return show(false);
    }

    public boolean isShown() {
        return this.shown;
    }

    public String toString() {
        return getClass().getSimpleName() + "{id=" + this.id + ", viewType=" + getViewType() + ", shown=" + this.shown + ", addedToAdapter=" + this.addedToAdapter + AbstractJsonLexerKt.END_OBJ;
    }
}
