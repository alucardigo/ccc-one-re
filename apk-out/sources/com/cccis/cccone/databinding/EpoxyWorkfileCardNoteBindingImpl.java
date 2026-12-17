package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.NoteType;
import com.cccis.cccone.views.workFile.areas.notes.ExpandableNoteArrowView;
import com.cccis.cccone.views.workFile.areas.notes.NoteActionDelegate;
import com.cccis.cccone.views.workFile.areas.notes.NoteViewModel;
import com.cccis.cccone.views.workFile.areas.notes.WorkfileNotesTabViewControllerKt;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileCardNoteBindingImpl extends EpoxyWorkfileCardNoteBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.noteCardContent, 9);
        sparseIntArray.put(R.id.cardTopDivider, 10);
    }

    public EpoxyWorkfileCardNoteBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileCardNoteBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[10], (TextView) objArr[3], (TextView) objArr[4], (ImageView) objArr[1], (ConstraintLayout) objArr[9], (CardView) objArr[0], (TextView) objArr[7], (ExpandableNoteArrowView) objArr[8], (TextView) objArr[6], (Space) objArr[2], (TextView) objArr[5]);
        this.mDirtyFlags = -1L;
        this.categoryLabel.setTag(null);
        this.createDate.setTag(null);
        this.ivCritical.setTag(null);
        this.noteCardView.setTag(null);
        this.noteText.setTag(null);
        this.seeMoreView.setTag(null);
        this.senderNameLabel.setTag(null);
        this.spaceTaskType.setTag(null);
        this.typeLabel.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (27 == i) {
            setNote((NoteViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((NoteActionDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardNoteBinding
    public void setNote(NoteViewModel noteViewModel) {
        this.mNote = noteViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(27);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardNoteBinding
    public void setDelegate(NoteActionDelegate noteActionDelegate) {
        this.mDelegate = noteActionDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        float dimension;
        String str;
        String str2;
        String senderDisplayName;
        boolean z;
        String str3;
        NoteType noteType;
        String text;
        String friendlyCreatedDateTime;
        synchronized (this) {
            j = this.mDirtyFlags;
            j2 = 0;
            this.mDirtyFlags = 0L;
        }
        NoteViewModel noteViewModel = this.mNote;
        NoteActionDelegate noteActionDelegate = this.mDelegate;
        String noteCategoryDescription = null;
        boolean zIsCritical = false;
        if ((j & 7) != 0) {
            long j3 = j & 5;
            if (j3 != 0) {
                if (noteViewModel != null) {
                    zIsCritical = noteViewModel.isCritical();
                    noteType = noteViewModel.getNoteType();
                    senderDisplayName = noteViewModel.getSenderDisplayName();
                    text = noteViewModel.getText();
                    friendlyCreatedDateTime = noteViewModel.getFriendlyCreatedDateTime();
                } else {
                    noteType = null;
                    senderDisplayName = null;
                    text = null;
                    friendlyCreatedDateTime = null;
                }
                if (j3 != 0) {
                    j |= zIsCritical ? 16L : 8L;
                }
                dimension = zIsCritical ? this.spaceTaskType.getResources().getDimension(R.dimen.space_critical) : this.spaceTaskType.getResources().getDimension(R.dimen.space_not_critical);
                if (noteType != null) {
                    noteCategoryDescription = noteType.getNoteCategoryDescription();
                    String name = noteType.getName();
                    z = zIsCritical;
                    str2 = text;
                    str3 = name;
                    str = friendlyCreatedDateTime;
                } else {
                    z = zIsCritical;
                    str2 = text;
                    str = friendlyCreatedDateTime;
                    str3 = null;
                }
            } else {
                j2 = 0;
                dimension = 0.0f;
                str = null;
                str2 = null;
                senderDisplayName = null;
                z = false;
                str3 = null;
            }
        } else {
            j2 = 0;
            dimension = 0.0f;
            str = null;
            str2 = null;
            senderDisplayName = null;
            z = false;
            str3 = null;
        }
        if ((5 & j) != j2) {
            TextViewBindingAdapter.setText(this.categoryLabel, noteCategoryDescription);
            TextViewBindingAdapter.setText(this.createDate, str);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.ivCritical, Boolean.valueOf(z));
            TextViewBindingAdapter.setText(this.noteText, str2);
            TextViewBindingAdapter.setText(this.senderNameLabel, senderDisplayName);
            JavaBindingAdapters.setLayoutWidth(this.spaceTaskType, Float.valueOf(dimension));
            TextViewBindingAdapter.setText(this.typeLabel, str3);
        }
        if ((j & 7) != j2) {
            WorkfileNotesTabViewControllerKt.bindData(this.seeMoreView, noteViewModel, noteActionDelegate, this.noteText);
        }
    }
}
