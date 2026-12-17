package com.cccis.cccone.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.dataBinding.TextViewsBindingAdaptersKt;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.tasksTab.TaskActionsDelegate;
import com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.TaskViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileCardTaskBindingImpl extends EpoxyWorkfileCardTaskBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback5;
    private final View.OnClickListener mCallback6;
    private long mDirtyFlags;
    private final CardView mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.cardTopDivider, 9);
    }

    public EpoxyWorkfileCardTaskBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileCardTaskBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[3], (View) objArr[5], (View) objArr[9], (TextView) objArr[4], (Button) objArr[8], (TextView) objArr[7], (ImageView) objArr[6], (TextView) objArr[2], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.assignedToLabel.setTag(null);
        this.cardBottomDivider.setTag(null);
        this.commentsLabel.setTag(null);
        this.completeBtn.setTag(null);
        this.completeBtnText.setTag(null);
        this.completeIcon.setTag(null);
        this.dueDate.setTag(null);
        CardView cardView = (CardView) objArr[0];
        this.mboundView0 = cardView;
        cardView.setTag(null);
        this.taskTypeName.setTag(null);
        setRootTag(view);
        this.mCallback5 = new OnClickListener(this, 1);
        this.mCallback6 = new OnClickListener(this, 2);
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
        if (34 == i) {
            setTask((TaskViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((TaskActionsDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardTaskBinding
    public void setTask(TaskViewModel taskViewModel) {
        this.mTask = taskViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(34);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardTaskBinding
    public void setDelegate(TaskActionsDelegate taskActionsDelegate) {
        this.mDelegate = taskActionsDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        boolean z;
        int dueDateColor;
        boolean z2;
        String str;
        String str2;
        String str3;
        int assignedToColor;
        String str4;
        String taskType;
        String assignedTo;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        TaskViewModel taskViewModel = this.mTask;
        TaskActionsDelegate taskActionsDelegate = this.mDelegate;
        long j2 = 5 & j;
        int i = 0;
        String comments = null;
        if (j2 != 0) {
            if (taskViewModel != null) {
                comments = taskViewModel.getComments();
                String dueDate = taskViewModel.getDueDate();
                boolean isCompletable = taskViewModel.getIsCompletable();
                dueDateColor = taskViewModel.getDueDateColor();
                taskType = taskViewModel.getTaskType();
                assignedTo = taskViewModel.getAssignedTo();
                assignedToColor = taskViewModel.getAssignedToColor();
                str4 = dueDate;
                i = isCompletable;
            } else {
                assignedToColor = 0;
                dueDateColor = 0;
                str4 = null;
                taskType = null;
                assignedTo = null;
            }
            z2 = !TextUtils.isEmpty(comments);
            int i2 = i;
            i = assignedToColor;
            z = i2;
            String str5 = str4;
            str = comments;
            comments = assignedTo;
            str3 = taskType;
            str2 = str5;
        } else {
            z = 0;
            dueDateColor = 0;
            z2 = false;
            str = null;
            str2 = null;
            str3 = null;
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.assignedToLabel, comments);
            TextViewsBindingAdaptersKt.setTextColorRes(this.assignedToLabel, Integer.valueOf(i));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.cardBottomDivider, Boolean.valueOf(z));
            TextViewBindingAdapter.setText(this.commentsLabel, str);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.commentsLabel, Boolean.valueOf(z2));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.completeBtn, Boolean.valueOf(z));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.completeBtnText, Boolean.valueOf(z));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.completeIcon, Boolean.valueOf(z));
            TextViewBindingAdapter.setText(this.dueDate, str2);
            TextViewsBindingAdaptersKt.setTextColorRes(this.dueDate, Integer.valueOf(dueDateColor));
            TextViewBindingAdapter.setText(this.taskTypeName, str3);
        }
        if ((j & 4) != 0) {
            this.completeBtn.setOnClickListener(this.mCallback6);
            this.mboundView0.setOnClickListener(this.mCallback5);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        if (i == 1) {
            TaskViewModel taskViewModel = this.mTask;
            TaskActionsDelegate taskActionsDelegate = this.mDelegate;
            if (taskActionsDelegate != null) {
                taskActionsDelegate.editTask(taskViewModel);
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        TaskViewModel taskViewModel2 = this.mTask;
        TaskActionsDelegate taskActionsDelegate2 = this.mDelegate;
        if (taskActionsDelegate2 != null) {
            taskActionsDelegate2.completeTask(taskViewModel2);
        }
    }
}
