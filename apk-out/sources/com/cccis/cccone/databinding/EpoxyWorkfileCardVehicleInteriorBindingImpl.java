package com.cccis.cccone.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleInteriorListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleInteriorViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.cccone.views.workFile.widget.WorkfileCardView;
import com.cccis.cccone.views.workFile.widget.WorkfileCardViewKt;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.MaterialTextEdit;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxyWorkfileCardVehicleInteriorBindingImpl extends EpoxyWorkfileCardVehicleInteriorBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback7;
    private final View.OnClickListener mCallback8;
    private long mDirtyFlags;
    private final WorkfileCardView mboundView0;
    private final ConstraintLayout mboundView1;
    private final TextView mboundView5;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(10);
        sIncludes = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"workfile_card_thumbnail"}, new int[]{9}, new int[]{R.layout.workfile_card_thumbnail});
        sViewsWithIds = null;
    }

    public EpoxyWorkfileCardVehicleInteriorBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, sIncludes, sViewsWithIds));
    }

    private EpoxyWorkfileCardVehicleInteriorBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (FrameLayout) objArr[4], (TextInputEditText) objArr[3], (TextInputLayout) objArr[2], (FrameLayout) objArr[8], (MaterialTextEdit) objArr[7], (TextInputLayout) objArr[6], (WorkfileCardThumbnailBinding) objArr[9]);
        this.mDirtyFlags = -1L;
        this.interiorColorClickLayout.setTag(null);
        this.interiorColorEditText.setTag(null);
        this.interiorColorTextInputLayout.setTag(null);
        WorkfileCardView workfileCardView = (WorkfileCardView) objArr[0];
        this.mboundView0 = workfileCardView;
        workfileCardView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.mboundView5 = textView;
        textView.setTag(null);
        this.productionDateClickLayout.setTag(null);
        this.productionDateEditText.setTag(null);
        this.productionDateTextInputLayout.setTag(null);
        setContainedBinding(this.thumbnail);
        setRootTag(view);
        this.mCallback8 = new OnClickListener(this, 2);
        this.mCallback7 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 128L;
        }
        this.thumbnail.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return this.thumbnail.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (35 == i) {
            setThumbnailDelegate((ThumbnailDelegate) obj);
            return true;
        }
        if (36 == i) {
            setThumbnailViewModel((ThumbnailViewModel) obj);
            return true;
        }
        if (23 == i) {
            setLoader((ImageLoader) obj);
            return true;
        }
        if (33 == i) {
            setResolver((AttachmentResourceResolver) obj);
            return true;
        }
        if (38 == i) {
            setViewModel((VehicleInteriorViewModel) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((VehicleInteriorListener) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleInteriorBinding
    public void setThumbnailDelegate(ThumbnailDelegate thumbnailDelegate) {
        this.mThumbnailDelegate = thumbnailDelegate;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleInteriorBinding
    public void setThumbnailViewModel(ThumbnailViewModel thumbnailViewModel) {
        updateRegistration(0, thumbnailViewModel);
        this.mThumbnailViewModel = thumbnailViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(36);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleInteriorBinding
    public void setLoader(ImageLoader imageLoader) {
        this.mLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleInteriorBinding
    public void setResolver(AttachmentResourceResolver attachmentResourceResolver) {
        this.mResolver = attachmentResourceResolver;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleInteriorBinding
    public void setViewModel(VehicleInteriorViewModel vehicleInteriorViewModel) {
        updateRegistration(2, vehicleInteriorViewModel);
        this.mViewModel = vehicleInteriorViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxyWorkfileCardVehicleInteriorBinding
    public void setDelegate(VehicleInteriorListener vehicleInteriorListener) {
        this.mDelegate = vehicleInteriorListener;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.thumbnail.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i == 0) {
            return onChangeThumbnailViewModel((ThumbnailViewModel) obj, i2);
        }
        if (i == 1) {
            return onChangeThumbnail((WorkfileCardThumbnailBinding) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return onChangeViewModel((VehicleInteriorViewModel) obj, i2);
    }

    private boolean onChangeThumbnailViewModel(ThumbnailViewModel thumbnailViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        return true;
    }

    private boolean onChangeThumbnail(WorkfileCardThumbnailBinding workfileCardThumbnailBinding, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        return true;
    }

    private boolean onChangeViewModel(VehicleInteriorViewModel vehicleInteriorViewModel, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleDelegate] */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        boolean isProductionDateEditable;
        boolean zIsEmpty;
        boolean z;
        String str;
        Drawable drawable;
        Drawable drawable2;
        String str2;
        String str3;
        boolean zIsEditable;
        String productionDateDisplay;
        String interiorColor;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ThumbnailDelegate thumbnailDelegate = this.mThumbnailDelegate;
        ThumbnailViewModel thumbnailViewModel = this.mThumbnailViewModel;
        ImageLoader imageLoader = this.mLoader;
        AttachmentResourceResolver attachmentResourceResolver = this.mResolver;
        VehicleInteriorViewModel vehicleInteriorViewModel = this.mViewModel;
        VehicleInteriorListener vehicleInteriorListener = this.mDelegate;
        long j3 = 132;
        long j4 = j & 132;
        if (j4 != 0) {
            if (vehicleInteriorViewModel != null) {
                isProductionDateEditable = vehicleInteriorViewModel.getIsProductionDateEditable();
                productionDateDisplay = vehicleInteriorViewModel.getProductionDateDisplay();
                zIsEditable = vehicleInteriorViewModel.isEditable();
                interiorColor = vehicleInteriorViewModel.getInteriorColor();
            } else {
                isProductionDateEditable = false;
                zIsEditable = false;
                productionDateDisplay = null;
                interiorColor = null;
            }
            if (j4 != 0) {
                j |= isProductionDateEditable ? 2048L : RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
            }
            if ((j & 132) != 0) {
                j |= zIsEditable ? 8192L : 4096L;
            }
            drawable = isProductionDateEditable ? AppCompatResources.getDrawable(this.productionDateEditText.getContext(), com.cccis.framework.ui.R.drawable.ic_calendar) : null;
            drawable2 = zIsEditable ? AppCompatResources.getDrawable(this.interiorColorEditText.getContext(), com.cccis.framework.ui.R.drawable.ic_color_picker) : null;
            zIsEmpty = interiorColor != null ? interiorColor.isEmpty() : false;
            if ((j & j3) != 0) {
                j = zIsEmpty ? j | 512 : j | 256;
            }
            str = interiorColor;
            str3 = null;
            str2 = productionDateDisplay;
            z = zIsEditable;
            j2 = 256;
        } else {
            j3 = 132;
            j2 = 256;
            isProductionDateEditable = false;
            zIsEmpty = false;
            z = false;
            str = null;
            drawable = null;
            drawable2 = null;
            str2 = null;
            str3 = null;
        }
        String strSubstring = ((j & j2) == 0 || str == null) ? str3 : str.substring(0, 1);
        long j5 = j & j3;
        if (j5 == 0 || zIsEmpty) {
            strSubstring = str3;
        }
        if (j5 != 0) {
            ViewBindingAdapter.setOnClick(this.interiorColorClickLayout, this.mCallback7, z);
            TextViewBindingAdapter.setDrawableEnd(this.interiorColorEditText, drawable2);
            TextViewBindingAdapter.setText(this.interiorColorEditText, strSubstring);
            JavaBindingAdapters.setEnabledWhen(this.interiorColorEditText, Boolean.valueOf(z));
            JavaBindingAdapters.setEnabledWhen(this.interiorColorTextInputLayout, Boolean.valueOf(z));
            WorkfileCardViewKt.setWorkfileCardTitleAttributes(this.mboundView0, vehicleInteriorViewModel, str3);
            TextViewBindingAdapter.setText(this.mboundView5, str);
            JavaBindingAdapters.setEnabledWhen(this.mboundView5, Boolean.valueOf(z));
            ViewBindingAdapter.setOnClick(this.productionDateClickLayout, this.mCallback8, isProductionDateEditable);
            JavaBindingAdapters.setEnabledWhen(this.productionDateEditText, Boolean.valueOf(isProductionDateEditable));
            TextViewBindingAdapter.setDrawableEnd(this.productionDateEditText, drawable);
            TextViewBindingAdapter.setText(this.productionDateEditText, str2);
            JavaBindingAdapters.setEnabledWhen(this.productionDateTextInputLayout, Boolean.valueOf(isProductionDateEditable));
        }
        if ((j & 144) != 0) {
            this.thumbnail.setLoader(imageLoader);
        }
        if ((j & 160) != 0) {
            this.thumbnail.setResolver(attachmentResourceResolver);
        }
        if ((j & 129) != 0) {
            this.thumbnail.setViewModel(thumbnailViewModel);
        }
        if ((j & 136) != 0) {
            this.thumbnail.setDelegate(thumbnailDelegate);
        }
        executeBindingsOn(this.thumbnail);
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        VehicleInteriorListener vehicleInteriorListener;
        if (i != 1) {
            if (i == 2 && (vehicleInteriorListener = this.mDelegate) != null) {
                vehicleInteriorListener.onProductionDateClicked();
                return;
            }
            return;
        }
        VehicleInteriorViewModel vehicleInteriorViewModel = this.mViewModel;
        VehicleInteriorListener vehicleInteriorListener2 = this.mDelegate;
        if (vehicleInteriorListener2 == null || vehicleInteriorViewModel == null) {
            return;
        }
        vehicleInteriorListener2.onInteriorColorClicked(vehicleInteriorViewModel.getInteriorColor());
    }
}
