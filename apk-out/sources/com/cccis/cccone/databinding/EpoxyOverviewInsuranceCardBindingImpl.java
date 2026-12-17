package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardDelegate;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewInsuranceViewModel;
import com.cccis.cccone.views.workFile.widget.WorkfileCardView;
import com.cccis.cccone.views.workFile.widget.WorkfileCardViewKt;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyOverviewInsuranceCardBindingImpl extends EpoxyOverviewInsuranceCardBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback50;
    private final View.OnClickListener mCallback51;
    private long mDirtyFlags;
    private final WorkfileCardView mboundView0;
    private final TextView mboundView5;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.cardTopSpace, 6);
        sparseIntArray.put(R.id.buildingIconImageView, 7);
    }

    public EpoxyOverviewInsuranceCardBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, sIncludes, sViewsWithIds));
    }

    private EpoxyOverviewInsuranceCardBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[2], (ImageView) objArr[7], (Space) objArr[6], (TextView) objArr[1], (TextView) objArr[4], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.adjusterNameLabel.setTag(null);
        this.claimNumberLabel.setTag(null);
        this.emailLabel.setTag(null);
        WorkfileCardView workfileCardView = (WorkfileCardView) objArr[0];
        this.mboundView0 = workfileCardView;
        workfileCardView.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.mboundView5 = textView;
        textView.setTag(null);
        this.phoneLabel.setTag(null);
        setRootTag(view);
        this.mCallback50 = new OnClickListener(this, 1);
        this.mCallback51 = new OnClickListener(this, 2);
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
            setViewModel((OverviewInsuranceViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((ContactCardDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyOverviewInsuranceCardBinding
    public void setViewModel(OverviewInsuranceViewModel overviewInsuranceViewModel) {
        updateRegistration(0, overviewInsuranceViewModel);
        this.mViewModel = overviewInsuranceViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyOverviewInsuranceCardBinding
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
        return onChangeViewModel((OverviewInsuranceViewModel) obj, i2);
    }

    private boolean onChangeViewModel(OverviewInsuranceViewModel overviewInsuranceViewModel, int i) {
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
        boolean hideClaimNumber;
        String email;
        String claimNumber;
        String phoneNumber;
        String name;
        boolean isInsurancePresent;
        boolean phoneNumberExists;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        OverviewInsuranceViewModel overviewInsuranceViewModel = this.mViewModel;
        ContactCardDelegate contactCardDelegate = this.mDelegate;
        long j2 = 7 & j;
        if (j2 == 0 || (j & 5) == 0 || overviewInsuranceViewModel == null) {
            hideClaimNumber = false;
            email = null;
            claimNumber = null;
            phoneNumber = null;
            name = null;
            isInsurancePresent = false;
            phoneNumberExists = false;
        } else {
            email = overviewInsuranceViewModel.getEmail();
            claimNumber = overviewInsuranceViewModel.getClaimNumber();
            hideClaimNumber = overviewInsuranceViewModel.getHideClaimNumber();
            isInsurancePresent = overviewInsuranceViewModel.getIsInsurancePresent();
            phoneNumber = overviewInsuranceViewModel.getPhoneNumber();
            name = overviewInsuranceViewModel.getName();
            phoneNumberExists = overviewInsuranceViewModel.getPhoneNumberExists();
        }
        if ((5 & j) != 0) {
            TextViewBindingAdapter.setText(this.adjusterNameLabel, name);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.adjusterNameLabel, Boolean.valueOf(isInsurancePresent));
            TextViewBindingAdapter.setText(this.claimNumberLabel, claimNumber);
            JavaBindingAdapters.setVisibilityGoneWhen(this.claimNumberLabel, Boolean.valueOf(hideClaimNumber));
            TextViewBindingAdapter.setText(this.emailLabel, email);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.emailLabel, Boolean.valueOf(isInsurancePresent));
            JavaBindingAdapters.setVisibilityGoneWhen(this.mboundView5, Boolean.valueOf(isInsurancePresent));
            TextViewBindingAdapter.setText(this.phoneLabel, phoneNumber);
            JavaBindingAdapters.setVisibilityVisibleWhen(this.phoneLabel, Boolean.valueOf(phoneNumberExists));
        }
        if ((j & 4) != 0) {
            this.emailLabel.setOnClickListener(this.mCallback51);
            JavaBindingAdapters.hitRectIncrease(this.emailLabel, Float.valueOf(this.emailLabel.getResources().getDimension(R.dimen.textViewExtraTouchArea)));
            this.phoneLabel.setOnClickListener(this.mCallback50);
            JavaBindingAdapters.hitRectIncrease(this.phoneLabel, Float.valueOf(this.phoneLabel.getResources().getDimension(R.dimen.textViewExtraTouchArea)));
        }
        if (j2 != 0) {
            WorkfileCardViewKt.setWorkfileCardTitleAttributes(this.mboundView0, overviewInsuranceViewModel, contactCardDelegate);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        if (i == 1) {
            OverviewInsuranceViewModel overviewInsuranceViewModel = this.mViewModel;
            ContactCardDelegate contactCardDelegate = this.mDelegate;
            if (contactCardDelegate == null || overviewInsuranceViewModel == null) {
                return;
            }
            contactCardDelegate.onPhoneClicked(overviewInsuranceViewModel.getDialablePhoneNumber());
            return;
        }
        if (i != 2) {
            return;
        }
        OverviewInsuranceViewModel overviewInsuranceViewModel2 = this.mViewModel;
        ContactCardDelegate contactCardDelegate2 = this.mDelegate;
        if (contactCardDelegate2 == null || overviewInsuranceViewModel2 == null) {
            return;
        }
        contactCardDelegate2.onEmailClicked(overviewInsuranceViewModel2.getEmail());
    }
}
