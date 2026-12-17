package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardDelegate;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardViewModel;
import com.cccis.cccone.views.workFile.widget.WorkfileCardView;
import com.cccis.cccone.views.workFile.widget.WorkfileCardViewKt;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyOverviewContactCardBindingImpl extends EpoxyOverviewContactCardBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback37;
    private final View.OnClickListener mCallback38;
    private long mDirtyFlags;
    private final WorkfileCardView mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.userIconImageView, 4);
    }

    public EpoxyOverviewContactCardBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, sIncludes, sViewsWithIds));
    }

    private EpoxyOverviewContactCardBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[1], (TextView) objArr[3], (TextView) objArr[2], (ImageView) objArr[4]);
        this.mDirtyFlags = -1L;
        this.displayNameLabel.setTag(null);
        this.emailLabel.setTag(null);
        WorkfileCardView workfileCardView = (WorkfileCardView) objArr[0];
        this.mboundView0 = workfileCardView;
        workfileCardView.setTag(null);
        this.phoneLabel.setTag(null);
        setRootTag(view);
        this.mCallback38 = new OnClickListener(this, 2);
        this.mCallback37 = new OnClickListener(this, 1);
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
            setViewModel((ContactCardViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((ContactCardDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyOverviewContactCardBinding
    public void setViewModel(ContactCardViewModel contactCardViewModel) {
        updateRegistration(0, contactCardViewModel);
        this.mViewModel = contactCardViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyOverviewContactCardBinding
    public void setDelegate(ContactCardDelegate contactCardDelegate) {
        this.mDelegate = contactCardDelegate;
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
        return onChangeViewModel((ContactCardViewModel) obj, i2);
    }

    private boolean onChangeViewModel(ContactCardViewModel contactCardViewModel, int i) {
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
        String email;
        String phoneNumber;
        String name;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ContactCardViewModel contactCardViewModel = this.mViewModel;
        ContactCardDelegate contactCardDelegate = this.mDelegate;
        long j2 = 7 & j;
        if (j2 == 0 || (j & 5) == 0 || contactCardViewModel == null) {
            email = null;
            phoneNumber = null;
            name = null;
        } else {
            email = contactCardViewModel.getEmail();
            phoneNumber = contactCardViewModel.getPhoneNumber();
            name = contactCardViewModel.getName();
        }
        if ((5 & j) != 0) {
            TextViewBindingAdapter.setText(this.displayNameLabel, name);
            TextViewBindingAdapter.setText(this.emailLabel, email);
            TextViewBindingAdapter.setText(this.phoneLabel, phoneNumber);
        }
        if ((j & 4) != 0) {
            this.emailLabel.setOnClickListener(this.mCallback38);
            JavaBindingAdapters.hitRectIncrease(this.emailLabel, Float.valueOf(this.emailLabel.getResources().getDimension(R.dimen.textViewExtraTouchArea)));
            this.phoneLabel.setOnClickListener(this.mCallback37);
            JavaBindingAdapters.hitRectIncrease(this.phoneLabel, Float.valueOf(this.phoneLabel.getResources().getDimension(R.dimen.textViewExtraTouchArea)));
        }
        if (j2 != 0) {
            WorkfileCardViewKt.setWorkfileCardTitleAttributes(this.mboundView0, contactCardViewModel, contactCardDelegate);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        if (i == 1) {
            ContactCardViewModel contactCardViewModel = this.mViewModel;
            ContactCardDelegate contactCardDelegate = this.mDelegate;
            if (contactCardDelegate == null || contactCardViewModel == null) {
                return;
            }
            contactCardDelegate.onPhoneClicked(contactCardViewModel.getDialablePhoneNumber());
            return;
        }
        if (i != 2) {
            return;
        }
        ContactCardViewModel contactCardViewModel2 = this.mViewModel;
        ContactCardDelegate contactCardDelegate2 = this.mDelegate;
        if (contactCardDelegate2 == null || contactCardViewModel2 == null) {
            return;
        }
        contactCardDelegate2.onEmailClicked(contactCardViewModel2.getEmail());
    }
}
