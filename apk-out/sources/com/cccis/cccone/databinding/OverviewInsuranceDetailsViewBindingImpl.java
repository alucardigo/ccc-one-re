package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewInsuranceDetailsViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public class OverviewInsuranceDetailsViewBindingImpl extends OverviewInsuranceDetailsViewBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(24);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"toolbar"}, new int[]{18}, new int[]{R.layout.toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.claimNumberTextInputLayout, 19);
        sparseIntArray.put(R.id.adjusterTextInputLayout, 20);
        sparseIntArray.put(R.id.phoneNumberTextInputLayout, 21);
        sparseIntArray.put(R.id.phoneTypeTextInputLayout, 22);
        sparseIntArray.put(R.id.adjusterEmailTextInputLayout, 23);
    }

    public OverviewInsuranceDetailsViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 24, sIncludes, sViewsWithIds));
    }

    private OverviewInsuranceDetailsViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TextInputEditText) objArr[6], (TextInputLayout) objArr[5], (TextInputEditText) objArr[4], (TextInputLayout) objArr[3], (TextInputEditText) objArr[14], (TextInputEditText) objArr[17], (TextInputLayout) objArr[23], (TextInputLayout) objArr[20], (TextInputEditText) objArr[8], (TextInputLayout) objArr[7], (TextInputEditText) objArr[13], (TextInputLayout) objArr[19], (TextInputEditText) objArr[2], (TextInputLayout) objArr[1], (RelativeLayout) objArr[0], (TextInputEditText) objArr[15], (TextInputLayout) objArr[21], (TextInputEditText) objArr[16], (TextInputLayout) objArr[22], (TextInputEditText) objArr[10], (TextInputLayout) objArr[9], (ToolbarBinding) objArr[18], (TextInputEditText) objArr[12], (TextInputLayout) objArr[11]);
        this.mDirtyFlags = -1L;
        this.address2EditText.setTag(null);
        this.address2TextInputLayout.setTag(null);
        this.addressEditText.setTag(null);
        this.addressTextInputLayout.setTag(null);
        this.adjusterEditText.setTag(null);
        this.adjusterEmailEditText.setTag(null);
        this.cityEditText.setTag(null);
        this.cityTextInputLayout.setTag(null);
        this.claimNumberEditText.setTag(null);
        this.companyEditText.setTag(null);
        this.companyTextInputLayout.setTag(null);
        this.insuranceDetailsRoot.setTag(null);
        this.phoneNumberEditText.setTag(null);
        this.phoneTypeEditText.setTag(null);
        this.stateEditText.setTag(null);
        this.stateTextInputLayout.setTag(null);
        setContainedBinding(this.toolbarBinding);
        this.zipEditText.setTag(null);
        this.zipTextInputLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 4L;
        }
        this.toolbarBinding.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.toolbarBinding.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (38 != i) {
            return false;
        }
        setViewModel((OverviewInsuranceDetailsViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.OverviewInsuranceDetailsViewBinding
    public void setViewModel(OverviewInsuranceDetailsViewModel overviewInsuranceDetailsViewModel) {
        updateRegistration(1, overviewInsuranceDetailsViewModel);
        this.mViewModel = overviewInsuranceDetailsViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.toolbarBinding.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeToolbarBinding((ToolbarBinding) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return onChangeViewModel((OverviewInsuranceDetailsViewModel) obj, i2);
    }

    private boolean onChangeToolbarBinding(ToolbarBinding toolbarBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeViewModel(OverviewInsuranceDetailsViewModel overviewInsuranceDetailsViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        boolean hideCityStateZip;
        String adjusterEmail;
        String zip;
        String claimNumber;
        String address2;
        String state;
        String adjusterName;
        String companyName;
        String city;
        String adjusterPhoneType;
        String address;
        String companyNameHint;
        String adjusterPhoneNumber;
        boolean hideAddress;
        boolean hideAddress2;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        OverviewInsuranceDetailsViewModel overviewInsuranceDetailsViewModel = this.mViewModel;
        long j2 = j & 6;
        if (j2 == 0 || overviewInsuranceDetailsViewModel == null) {
            hideCityStateZip = false;
            adjusterEmail = null;
            zip = null;
            claimNumber = null;
            address2 = null;
            state = null;
            adjusterName = null;
            companyName = null;
            city = null;
            adjusterPhoneType = null;
            address = null;
            companyNameHint = null;
            adjusterPhoneNumber = null;
            hideAddress = false;
            hideAddress2 = false;
        } else {
            adjusterEmail = overviewInsuranceDetailsViewModel.getAdjusterEmail();
            zip = overviewInsuranceDetailsViewModel.getZip();
            claimNumber = overviewInsuranceDetailsViewModel.getClaimNumber();
            address2 = overviewInsuranceDetailsViewModel.getAddress2();
            hideCityStateZip = overviewInsuranceDetailsViewModel.getHideCityStateZip();
            state = overviewInsuranceDetailsViewModel.getState();
            adjusterName = overviewInsuranceDetailsViewModel.getAdjusterName();
            companyName = overviewInsuranceDetailsViewModel.getCompanyName();
            city = overviewInsuranceDetailsViewModel.getCity();
            adjusterPhoneType = overviewInsuranceDetailsViewModel.getAdjusterPhoneType();
            address = overviewInsuranceDetailsViewModel.getAddress();
            companyNameHint = overviewInsuranceDetailsViewModel.getCompanyNameHint();
            adjusterPhoneNumber = overviewInsuranceDetailsViewModel.getAdjusterPhoneNumber();
            hideAddress2 = overviewInsuranceDetailsViewModel.getHideAddress2();
            hideAddress = overviewInsuranceDetailsViewModel.getHideAddress();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.address2EditText, address2);
            JavaBindingAdapters.setVisibilityGoneWhen(this.address2EditText, Boolean.valueOf(hideAddress2));
            JavaBindingAdapters.setVisibilityGoneWhen(this.address2TextInputLayout, Boolean.valueOf(hideAddress2));
            TextViewBindingAdapter.setText(this.addressEditText, address);
            JavaBindingAdapters.setVisibilityGoneWhen(this.addressEditText, Boolean.valueOf(hideAddress));
            JavaBindingAdapters.setVisibilityGoneWhen(this.addressTextInputLayout, Boolean.valueOf(hideAddress));
            TextViewBindingAdapter.setText(this.adjusterEditText, adjusterName);
            TextViewBindingAdapter.setText(this.adjusterEmailEditText, adjusterEmail);
            TextViewBindingAdapter.setText(this.cityEditText, city);
            JavaBindingAdapters.setVisibilityGoneWhen(this.cityEditText, Boolean.valueOf(hideCityStateZip));
            JavaBindingAdapters.setVisibilityGoneWhen(this.cityTextInputLayout, Boolean.valueOf(hideCityStateZip));
            TextViewBindingAdapter.setText(this.claimNumberEditText, claimNumber);
            TextViewBindingAdapter.setText(this.companyEditText, companyName);
            this.companyTextInputLayout.setHint(companyNameHint);
            TextViewBindingAdapter.setText(this.phoneNumberEditText, adjusterPhoneNumber);
            TextViewBindingAdapter.setText(this.phoneTypeEditText, adjusterPhoneType);
            TextViewBindingAdapter.setText(this.stateEditText, state);
            JavaBindingAdapters.setVisibilityGoneWhen(this.stateEditText, Boolean.valueOf(hideCityStateZip));
            JavaBindingAdapters.setVisibilityGoneWhen(this.stateTextInputLayout, Boolean.valueOf(hideCityStateZip));
            TextViewBindingAdapter.setText(this.zipEditText, zip);
            JavaBindingAdapters.setVisibilityGoneWhen(this.zipEditText, Boolean.valueOf(hideCityStateZip));
            JavaBindingAdapters.setVisibilityGoneWhen(this.zipTextInputLayout, Boolean.valueOf(hideCityStateZip));
        }
        executeBindingsOn(this.toolbarBinding);
    }
}
