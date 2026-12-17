package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewQuickChatViewModel;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.QuickChatDelegate;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyOverviewQuickchatCardBindingImpl extends EpoxyOverviewQuickchatCardBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback18;
    private long mDirtyFlags;
    private final CardView mboundView0;
    private final ConstraintLayout mboundView1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.icon_quick_chat, 3);
        sparseIntArray.put(R.id.chat, 4);
    }

    public EpoxyOverviewQuickchatCardBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, sIncludes, sViewsWithIds));
    }

    private EpoxyOverviewQuickchatCardBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[4], (ImageView) objArr[3], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        CardView cardView = (CardView) objArr[0];
        this.mboundView0 = cardView;
        cardView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        this.titleQuickChat.setTag(null);
        setRootTag(view);
        this.mCallback18 = new OnClickListener(this, 1);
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
        if (38 == i) {
            setViewModel((OverviewQuickChatViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((QuickChatDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyOverviewQuickchatCardBinding
    public void setViewModel(OverviewQuickChatViewModel overviewQuickChatViewModel) {
        updateRegistration(0, overviewQuickChatViewModel);
        this.mViewModel = overviewQuickChatViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyOverviewQuickchatCardBinding
    public void setDelegate(QuickChatDelegate quickChatDelegate) {
        this.mDelegate = quickChatDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeViewModel((OverviewQuickChatViewModel) obj, i2);
    }

    private boolean onChangeViewModel(OverviewQuickChatViewModel overviewQuickChatViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        OverviewQuickChatViewModel overviewQuickChatViewModel = this.mViewModel;
        QuickChatDelegate quickChatDelegate = this.mDelegate;
        long j2 = 5 & j;
        String title = (j2 == 0 || overviewQuickChatViewModel == null) ? null : overviewQuickChatViewModel.getTitle();
        if ((j & 4) != 0) {
            this.mboundView1.setOnClickListener(this.mCallback18);
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.titleQuickChat, title);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        QuickChatDelegate quickChatDelegate = this.mDelegate;
        if (quickChatDelegate != null) {
            quickChatDelegate.onQuickChatClicked();
        }
    }
}
