package com.airbnb.epoxy;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.collection.LongSparseArray;
import com.airbnb.viewmodeladapter.R;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
class ViewHolderState extends LongSparseArray<ViewState> implements Parcelable {
    public static final Parcelable.Creator<ViewHolderState> CREATOR = new Parcelable.Creator<ViewHolderState>() { // from class: com.airbnb.epoxy.ViewHolderState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ViewHolderState[] newArray(int i) {
            return new ViewHolderState[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ViewHolderState createFromParcel(Parcel parcel) {
            int i = parcel.readInt();
            ViewHolderState viewHolderState = new ViewHolderState(i);
            for (int i2 = 0; i2 < i; i2++) {
                viewHolderState.put(parcel.readLong(), (ViewState) parcel.readParcelable(ViewState.class.getClassLoader()));
            }
            return viewHolderState;
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    ViewHolderState() {
    }

    private ViewHolderState(int i) {
        super(i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeLong(keyAt(i2));
            parcel.writeParcelable(valueAt(i2), 0);
        }
    }

    public boolean hasStateForHolder(EpoxyViewHolder epoxyViewHolder) {
        return get(epoxyViewHolder.getItemId()) != null;
    }

    public void save(Collection<EpoxyViewHolder> collection) {
        Iterator<EpoxyViewHolder> it = collection.iterator();
        while (it.hasNext()) {
            save(it.next());
        }
    }

    public void save(EpoxyViewHolder epoxyViewHolder) {
        if (epoxyViewHolder.getModel().shouldSaveViewState()) {
            ViewState viewState = get(epoxyViewHolder.getItemId());
            if (viewState == null) {
                viewState = new ViewState();
            }
            viewState.save(epoxyViewHolder.itemView);
            put(epoxyViewHolder.getItemId(), viewState);
        }
    }

    public void restore(EpoxyViewHolder epoxyViewHolder) {
        if (epoxyViewHolder.getModel().shouldSaveViewState()) {
            ViewState viewState = get(epoxyViewHolder.getItemId());
            if (viewState != null) {
                viewState.restore(epoxyViewHolder.itemView);
            } else {
                epoxyViewHolder.restoreInitialViewState();
            }
        }
    }

    public static class ViewState extends SparseArray<Parcelable> implements Parcelable {
        public static final Parcelable.Creator<ViewState> CREATOR = new Parcelable.ClassLoaderCreator<ViewState>() { // from class: com.airbnb.epoxy.ViewHolderState.ViewState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public ViewState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                int i = parcel.readInt();
                int[] iArr = new int[i];
                parcel.readIntArray(iArr);
                return new ViewState(i, iArr, parcel.readParcelableArray(classLoader));
            }

            @Override // android.os.Parcelable.Creator
            public ViewState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.Creator
            public ViewState[] newArray(int i) {
                return new ViewState[i];
            }
        };

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        ViewState() {
        }

        private ViewState(int i, int[] iArr, Parcelable[] parcelableArr) {
            super(i);
            for (int i2 = 0; i2 < i; i2++) {
                put(iArr[i2], parcelableArr[i2]);
            }
        }

        public void save(View view) {
            int id = view.getId();
            setIdIfNoneExists(view);
            view.saveHierarchyState(this);
            view.setId(id);
        }

        public void restore(View view) {
            int id = view.getId();
            setIdIfNoneExists(view);
            view.restoreHierarchyState(this);
            view.setId(id);
        }

        private void setIdIfNoneExists(View view) {
            if (view.getId() == -1) {
                view.setId(R.id.view_model_state_saving_id);
            }
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int size = size();
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = keyAt(i2);
                parcelableArr[i2] = valueAt(i2);
            }
            parcel.writeInt(size);
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }
    }
}
