package com.cccis.cccone.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.dataBinding.TextViewsBindingAdaptersKt;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewContactDetailsViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes6.dex */
public class OverviewContactDetailsViewBindingImpl extends OverviewContactDetailsViewBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(20);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"toolbar"}, new int[]{16}, new int[]{R.layout.toolbar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.phoneNumberTextInputLayout, 17);
        sparseIntArray.put(R.id.phoneTypeTextInputLayout, 18);
        sparseIntArray.put(R.id.emailTextInputLayout, 19);
    }

    public OverviewContactDetailsViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 20, sIncludes, sViewsWithIds));
    }

    private OverviewContactDetailsViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TextInputEditText) objArr[8], (TextInputLayout) objArr[7], (RelativeLayout) objArr[0], (TextInputEditText) objArr[15], (TextInputLayout) objArr[14], (TextInputEditText) objArr[11], (TextInputLayout) objArr[19], (TextInputEditText) objArr[4], (TextInputLayout) objArr[3], (Button) objArr[2], (Button) objArr[1], (TextInputEditText) objArr[6], (TextInputLayout) objArr[5], (TextInputEditText) objArr[9], (TextInputLayout) objArr[17], (TextInputEditText) objArr[10], (TextInputLayout) objArr[18], (TextInputEditText) objArr[13], (TextInputLayout) objArr[12], (ToolbarBinding) objArr[16]);
        this.mDirtyFlags = -1L;
        this.companyNameEditText.setTag(null);
        this.companyNameTextInputLayout.setTag(null);
        this.contactDetailsRoot.setTag(null);
        this.deductibleEditText.setTag(null);
        this.deductibleTextInputLayout.setTag(null);
        this.emailEditText.setTag(null);
        this.firstNameEditText.setTag(null);
        this.firstNameTextInputLayout.setTag(null);
        this.isClaimantButton.setTag(null);
        this.isInsuredButton.setTag(null);
        this.lastNameEditText.setTag(null);
        this.lastNameTextInputLayout.setTag(null);
        this.phoneNumberEditText.setTag(null);
        this.phoneTypeEditText.setTag(null);
        this.preferredCommunicationEditText.setTag(null);
        this.preferredCommunicationTextInputLayout.setTag(null);
        setContainedBinding(this.toolbarBinding);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 8L;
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
        if (33 == i) {
            setResolver((ResourceResolver) obj);
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((OverviewContactDetailsViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.OverviewContactDetailsViewBinding
    public void setResolver(ResourceResolver resourceResolver) {
        this.mResolver = resourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.OverviewContactDetailsViewBinding
    public void setViewModel(OverviewContactDetailsViewModel overviewContactDetailsViewModel) {
        updateRegistration(1, overviewContactDetailsViewModel);
        this.mViewModel = overviewContactDetailsViewModel;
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
        return onChangeViewModel((OverviewContactDetailsViewModel) obj, i2);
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

    private boolean onChangeViewModel(OverviewContactDetailsViewModel overviewContactDetailsViewModel, int i) {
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
        long j2;
        String str;
        Drawable drawable;
        Drawable drawable2;
        String str2;
        String str3;
        String str4;
        String str5;
        String preferredComType;
        int i;
        int i2;
        boolean z;
        boolean z2;
        boolean hidePreferredComType;
        boolean zIsClaimant;
        boolean hideCompanyName;
        boolean zIsInsured;
        boolean hideDeductible;
        boolean hideFirstName;
        String str6;
        int insuredTextColor;
        int claimantBackground;
        int claimantTextColor;
        int insuredBackground;
        Drawable drawable3;
        Drawable drawable4;
        int color;
        int color2;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ResourceResolver resourceResolver = this.mResolver;
        OverviewContactDetailsViewModel overviewContactDetailsViewModel = this.mViewModel;
        long j3 = 14 & j;
        String str7 = null;
        if (j3 != 0) {
            if (overviewContactDetailsViewModel != null) {
                insuredTextColor = overviewContactDetailsViewModel.getInsuredTextColor();
                claimantBackground = overviewContactDetailsViewModel.getClaimantBackground();
                claimantTextColor = overviewContactDetailsViewModel.getClaimantTextColor();
                insuredBackground = overviewContactDetailsViewModel.getInsuredBackground();
            } else {
                insuredTextColor = 0;
                claimantBackground = 0;
                claimantTextColor = 0;
                insuredBackground = 0;
            }
            if (resourceResolver != null) {
                color = resourceResolver.getColor(insuredTextColor);
                drawable4 = resourceResolver.getDrawable(claimantBackground);
                color2 = resourceResolver.getColor(claimantTextColor);
                drawable3 = resourceResolver.getDrawable(insuredBackground);
            } else {
                drawable3 = null;
                drawable4 = null;
                color = 0;
                color2 = 0;
            }
            if ((j & 10) == 0 || overviewContactDetailsViewModel == null) {
                j2 = 0;
                str2 = null;
                preferredComType = null;
                z = false;
                z2 = false;
                hidePreferredComType = false;
                zIsClaimant = false;
                hideCompanyName = false;
                zIsInsured = false;
                hideDeductible = false;
                hideFirstName = false;
                i2 = color;
                drawable = drawable4;
                i = color2;
                drawable2 = drawable3;
                str = null;
                str6 = null;
                str3 = null;
                str4 = null;
                str5 = null;
            } else {
                String deductible = overviewContactDetailsViewModel.getDeductible();
                boolean hideVehicleOwnerType = overviewContactDetailsViewModel.getHideVehicleOwnerType();
                preferredComType = overviewContactDetailsViewModel.getPreferredComType();
                String lastName = overviewContactDetailsViewModel.getLastName();
                boolean hideLastName = overviewContactDetailsViewModel.getHideLastName();
                String firstName = overviewContactDetailsViewModel.getFirstName();
                String phoneNumber = overviewContactDetailsViewModel.getPhoneNumber();
                String phoneType = overviewContactDetailsViewModel.getPhoneType();
                zIsClaimant = overviewContactDetailsViewModel.isClaimant();
                hideCompanyName = overviewContactDetailsViewModel.getHideCompanyName();
                String companyName = overviewContactDetailsViewModel.getCompanyName();
                String email = overviewContactDetailsViewModel.getEmail();
                zIsInsured = overviewContactDetailsViewModel.isInsured();
                hideDeductible = overviewContactDetailsViewModel.getHideDeductible();
                hideFirstName = overviewContactDetailsViewModel.getHideFirstName();
                z = hideVehicleOwnerType;
                str6 = firstName;
                drawable2 = drawable3;
                str = deductible;
                drawable = drawable4;
                str4 = phoneNumber;
                str7 = companyName;
                z2 = hideLastName;
                hidePreferredComType = overviewContactDetailsViewModel.getHidePreferredComType();
                str2 = email;
                i2 = color;
                i = color2;
                str3 = lastName;
                str5 = phoneType;
                j2 = 0;
            }
        } else {
            j2 = 0;
            str = null;
            drawable = null;
            drawable2 = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            preferredComType = null;
            i = 0;
            i2 = 0;
            z = false;
            z2 = false;
            hidePreferredComType = false;
            zIsClaimant = false;
            hideCompanyName = false;
            zIsInsured = false;
            hideDeductible = false;
            hideFirstName = false;
            str6 = null;
        }
        if ((j & 10) != j2) {
            TextViewBindingAdapter.setText(this.companyNameEditText, str7);
            JavaBindingAdapters.setVisibilityGoneWhen(this.companyNameEditText, Boolean.valueOf(hideCompanyName));
            JavaBindingAdapters.setVisibilityGoneWhen(this.companyNameTextInputLayout, Boolean.valueOf(hideCompanyName));
            TextViewBindingAdapter.setText(this.deductibleEditText, str);
            JavaBindingAdapters.setVisibilityGoneWhen(this.deductibleEditText, Boolean.valueOf(hideDeductible));
            JavaBindingAdapters.setVisibilityGoneWhen(this.deductibleTextInputLayout, Boolean.valueOf(hideDeductible));
            TextViewBindingAdapter.setText(this.emailEditText, str2);
            TextViewBindingAdapter.setText(this.firstNameEditText, str6);
            JavaBindingAdapters.setVisibilityGoneWhen(this.firstNameEditText, Boolean.valueOf(hideFirstName));
            JavaBindingAdapters.setVisibilityGoneWhen(this.firstNameTextInputLayout, Boolean.valueOf(hideFirstName));
            JavaBindingAdapters.setVisibilityGoneWhen(this.isClaimantButton, Boolean.valueOf(z));
            TextViewsBindingAdaptersKt.boldWhen(this.isClaimantButton, Boolean.valueOf(zIsClaimant));
            JavaBindingAdapters.setVisibilityGoneWhen(this.isInsuredButton, Boolean.valueOf(z));
            TextViewsBindingAdaptersKt.boldWhen(this.isInsuredButton, Boolean.valueOf(zIsInsured));
            TextViewBindingAdapter.setText(this.lastNameEditText, str3);
            JavaBindingAdapters.setVisibilityGoneWhen(this.lastNameEditText, Boolean.valueOf(z2));
            JavaBindingAdapters.setVisibilityGoneWhen(this.lastNameTextInputLayout, Boolean.valueOf(z2));
            TextViewBindingAdapter.setText(this.phoneNumberEditText, str4);
            TextViewBindingAdapter.setText(this.phoneTypeEditText, str5);
            TextViewBindingAdapter.setText(this.preferredCommunicationEditText, preferredComType);
            JavaBindingAdapters.setVisibilityGoneWhen(this.preferredCommunicationEditText, Boolean.valueOf(hidePreferredComType));
            JavaBindingAdapters.setVisibilityGoneWhen(this.preferredCommunicationTextInputLayout, Boolean.valueOf(hidePreferredComType));
        }
        if (j3 != 0) {
            ViewBindingAdapter.setBackground(this.isClaimantButton, drawable);
            this.isClaimantButton.setTextColor(i);
            ViewBindingAdapter.setBackground(this.isInsuredButton, drawable2);
            this.isInsuredButton.setTextColor(i2);
        }
        executeBindingsOn(this.toolbarBinding);
    }
}
