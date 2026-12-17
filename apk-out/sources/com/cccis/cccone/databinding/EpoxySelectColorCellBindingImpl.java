package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPaletteItem;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPickerDelegate;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class EpoxySelectColorCellBindingImpl extends EpoxySelectColorCellBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds = null;
    private final View.OnClickListener mCallback11;
    private long mDirtyFlags;
    private final LinearLayout mboundView0;
    private final FrameLayout mboundView1;
    private final Button mboundView2;
    private final TextView mboundView3;

    public EpoxySelectColorCellBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, sIncludes, sViewsWithIds));
    }

    private EpoxySelectColorCellBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[1];
        this.mboundView1 = frameLayout;
        frameLayout.setTag(null);
        Button button = (Button) objArr[2];
        this.mboundView2 = button;
        button.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.mboundView3 = textView;
        textView.setTag(null);
        setRootTag(view);
        this.mCallback11 = new OnClickListener(this, 1);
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
            setViewModel((ColorPaletteItem) obj);
            return true;
        }
        if (11 != i) {
            return false;
        }
        setDelegate((ColorPickerDelegate) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.EpoxySelectColorCellBinding
    public void setViewModel(ColorPaletteItem colorPaletteItem) {
        updateRegistration(0, colorPaletteItem);
        this.mViewModel = colorPaletteItem;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.EpoxySelectColorCellBinding
    public void setDelegate(ColorPickerDelegate colorPickerDelegate) {
        this.mDelegate = colorPickerDelegate;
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
        return onChangeViewModel((ColorPaletteItem) obj, i2);
    }

    private boolean onChangeViewModel(ColorPaletteItem colorPaletteItem, int i) {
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
        boolean zIsBordered;
        String name;
        int colorInt;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ColorPaletteItem colorPaletteItem = this.mViewModel;
        ColorPickerDelegate colorPickerDelegate = this.mDelegate;
        long j2 = 5 & j;
        if (j2 == 0 || colorPaletteItem == null) {
            zIsBordered = false;
            name = null;
            colorInt = 0;
        } else {
            zIsBordered = colorPaletteItem.isBordered();
            colorInt = colorPaletteItem.getColorInt();
            name = colorPaletteItem.getName();
        }
        if (j2 != 0) {
            JavaBindingAdapters.frameBorder(this.mboundView1, Boolean.valueOf(zIsBordered));
            ViewBindingAdapter.setBackground(this.mboundView2, Converters.convertColorToDrawable(colorInt));
            TextViewBindingAdapter.setText(this.mboundView3, name);
        }
        if ((j & 4) != 0) {
            FrameLayout frameLayout = this.mboundView1;
            JavaBindingAdapters.frameBorderDp(frameLayout, Float.valueOf(frameLayout.getResources().getDimension(R.dimen.color_item_border)));
            this.mboundView2.setOnClickListener(this.mCallback11);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        ColorPaletteItem colorPaletteItem = this.mViewModel;
        ColorPickerDelegate colorPickerDelegate = this.mDelegate;
        if (colorPickerDelegate == null || colorPaletteItem == null) {
            return;
        }
        colorPickerDelegate.onColorSelected(colorPaletteItem.getName());
    }
}
