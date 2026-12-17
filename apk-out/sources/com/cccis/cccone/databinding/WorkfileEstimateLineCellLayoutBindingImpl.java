package com.cccis.cccone.databinding;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.dataBinding.TextViewsBindingAdaptersKt;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.estimate.EstimateBindingAdaptersKt;
import com.cccis.cccone.views.workFile.areas.estimate.IEstimateCommandHandler;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateLineViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.objectModel.Resource;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileEstimateLineCellLayoutBindingImpl extends WorkfileEstimateLineCellLayoutBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback13;
    private long mDirtyFlags;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.screenRightEdgeGuideLine, 10);
        sparseIntArray.put(R.id.supplement_number_container, 11);
        sparseIntArray.put(R.id.line_number_container, 12);
        sparseIntArray.put(R.id.labor_hrs_container, 13);
    }

    public WorkfileEstimateLineCellLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 14, sIncludes, sViewsWithIds));
    }

    private WorkfileEstimateLineCellLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[8], (TextView) objArr[3], (TextView) objArr[5], (FrameLayout) objArr[13], (ConstraintLayout) objArr[0], (TextView) objArr[2], (FrameLayout) objArr[12], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[7], (Guideline) objArr[10], (TextView) objArr[1], (FrameLayout) objArr[11], (View) objArr[9]);
        this.mDirtyFlags = -1L;
        this.extraPrice.setTag(null);
        this.itemDescription.setTag(null);
        this.laborHrs.setTag(null);
        this.layoutRoot.setTag(null);
        this.lineNumber.setTag(null);
        this.note.setTag(null);
        this.paintHrs.setTag(null);
        this.quantity.setTag(null);
        this.supplementNumber.setTag(null);
        this.topRowDivider.setTag(null);
        setRootTag(view);
        this.mCallback13 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 16L;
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
        if (8 == i) {
            setCommandHandler((IEstimateCommandHandler) obj);
            return true;
        }
        if (20 == i) {
            setImageLoader((ImageLoader) obj);
            return true;
        }
        if (28 == i) {
            setNoteHeight(((Integer) obj).intValue());
            return true;
        }
        if (38 != i) {
            return false;
        }
        setViewModel((EstimateLineViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfileEstimateLineCellLayoutBinding
    public void setCommandHandler(IEstimateCommandHandler iEstimateCommandHandler) {
        this.mCommandHandler = iEstimateCommandHandler;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(8);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileEstimateLineCellLayoutBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(20);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileEstimateLineCellLayoutBinding
    public void setNoteHeight(int i) {
        this.mNoteHeight = i;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(28);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileEstimateLineCellLayoutBinding
    public void setViewModel(EstimateLineViewModel estimateLineViewModel) {
        this.mViewModel = estimateLineViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean isSupplement;
        boolean z3;
        int i;
        boolean z4;
        boolean isQuantityUnderlined;
        boolean isLatestSupplement;
        String str;
        String str2;
        String str3;
        String str4;
        Resource.Platform.Id id;
        String str5;
        String str6;
        String str7;
        String str8;
        float f;
        boolean isDescriptionUnderlined;
        boolean isLaborUnderlined;
        Options options;
        boolean zIsLineClickable;
        Options clickableBackgroundImageOptions;
        Resource.Platform.Id clickableBackgroundResource;
        boolean z5;
        boolean isExtPriceUnderlined;
        String str9;
        String lineNumber;
        String paintHours;
        String extraPrice;
        String laborHours;
        String supplementNumber;
        String note;
        String quantity;
        Resources resources;
        int i2;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        IEstimateCommandHandler iEstimateCommandHandler = this.mCommandHandler;
        ImageLoader imageLoader = this.mImageLoader;
        int i3 = this.mNoteHeight;
        EstimateLineViewModel estimateLineViewModel = this.mViewModel;
        long j4 = 26;
        boolean z6 = false;
        if ((j & 26) != 0) {
            if (estimateLineViewModel != null) {
                clickableBackgroundImageOptions = estimateLineViewModel.getClickableBackgroundImageOptions();
                zIsLineClickable = estimateLineViewModel.getIsLineClickable();
                clickableBackgroundResource = estimateLineViewModel.getClickableBackgroundResource();
            } else {
                zIsLineClickable = false;
                clickableBackgroundImageOptions = null;
                clickableBackgroundResource = null;
            }
            long j5 = j & 24;
            if (j5 != 0) {
                if (estimateLineViewModel != null) {
                    boolean isPaintUnderlined = estimateLineViewModel.getIsPaintUnderlined();
                    String description = estimateLineViewModel.getDescription();
                    isLaborUnderlined = estimateLineViewModel.getIsLaborUnderlined();
                    boolean isHeader = estimateLineViewModel.getIsHeader();
                    isExtPriceUnderlined = estimateLineViewModel.getIsExtPriceUnderlined();
                    isSupplement = estimateLineViewModel.getIsSupplement();
                    lineNumber = estimateLineViewModel.getLineNumber();
                    paintHours = estimateLineViewModel.getPaintHours();
                    extraPrice = estimateLineViewModel.getExtraPrice();
                    laborHours = estimateLineViewModel.getLaborHours();
                    supplementNumber = estimateLineViewModel.getSupplementNumber();
                    isQuantityUnderlined = estimateLineViewModel.getIsQuantityUnderlined();
                    isLatestSupplement = estimateLineViewModel.getIsLatestSupplement();
                    note = estimateLineViewModel.getNote();
                    quantity = estimateLineViewModel.getQuantity();
                    isDescriptionUnderlined = estimateLineViewModel.getIsDescriptionUnderlined();
                    z5 = isPaintUnderlined;
                    z6 = isHeader;
                    str9 = description;
                } else {
                    z5 = false;
                    isLaborUnderlined = false;
                    isExtPriceUnderlined = false;
                    isSupplement = false;
                    isQuantityUnderlined = false;
                    isLatestSupplement = false;
                    str9 = null;
                    lineNumber = null;
                    paintHours = null;
                    extraPrice = null;
                    laborHours = null;
                    supplementNumber = null;
                    note = null;
                    quantity = null;
                    isDescriptionUnderlined = false;
                }
                if (j5 != 0) {
                    j |= z6 ? 64L : 32L;
                }
                j2 = 0;
                int colorFromResource = getColorFromResource(this.topRowDivider, z6 ? R.color.divider_dark_grey : R.color.divider_grey);
                boolean zIsEmpty = TextUtils.isEmpty(note);
                if ((j & 24) != 0) {
                    j |= zIsEmpty ? 256L : 128L;
                }
                if (zIsEmpty) {
                    resources = this.note.getResources();
                    i2 = R.dimen.estimate_note_top_margin;
                } else {
                    resources = this.note.getResources();
                    i2 = R.dimen.zero;
                }
                float dimension = resources.getDimension(i2);
                id = clickableBackgroundResource;
                str5 = extraPrice;
                z4 = isExtPriceUnderlined;
                z2 = z6;
                options = clickableBackgroundImageOptions;
                str6 = str9;
                j3 = j;
                str2 = paintHours;
                str = note;
                i = colorFromResource;
                str3 = quantity;
                String str10 = laborHours;
                f = dimension;
                z = zIsLineClickable;
                str8 = lineNumber;
                str7 = str10;
                z3 = z5;
                str4 = supplementNumber;
            } else {
                j2 = 0;
                j4 = 26;
                j3 = j;
                z2 = false;
                isSupplement = false;
                z3 = false;
                i = 0;
                z4 = false;
                isQuantityUnderlined = false;
                isLatestSupplement = false;
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                str5 = null;
                f = 0.0f;
                z = zIsLineClickable;
                id = clickableBackgroundResource;
                options = clickableBackgroundImageOptions;
                isDescriptionUnderlined = false;
                isLaborUnderlined = false;
                str6 = null;
                str7 = null;
                str8 = null;
            }
        } else {
            j2 = 0;
            j4 = 26;
            j3 = j;
            z = false;
            z2 = false;
            isSupplement = false;
            z3 = false;
            i = 0;
            z4 = false;
            isQuantityUnderlined = false;
            isLatestSupplement = false;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            id = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            f = 0.0f;
            isDescriptionUnderlined = false;
            isLaborUnderlined = false;
            options = null;
        }
        long j6 = j3 & 20;
        if ((j3 & 24) != j2) {
            TextViewBindingAdapter.setText(this.extraPrice, str5);
            TextViewsBindingAdaptersKt.underlineWhen(this.extraPrice, Boolean.valueOf(z4));
            TextViewBindingAdapter.setText(this.itemDescription, str6);
            EstimateBindingAdaptersKt.configureEstimateHeader(this.itemDescription, Boolean.valueOf(z2));
            TextViewsBindingAdaptersKt.underlineWhen(this.itemDescription, Boolean.valueOf(isDescriptionUnderlined));
            TextViewBindingAdapter.setText(this.laborHrs, str7);
            TextViewsBindingAdaptersKt.underlineWhen(this.laborHrs, Boolean.valueOf(isLaborUnderlined));
            this.layoutRoot.setFocusable(z);
            ViewBindingAdapter.setOnClick(this.layoutRoot, this.mCallback13, z);
            TextViewBindingAdapter.setText(this.lineNumber, str8);
            JavaBindingAdapters.setLayoutMarginTop(this.note, Float.valueOf(f));
            TextViewBindingAdapter.setText(this.note, str);
            TextViewBindingAdapter.setText(this.paintHrs, str2);
            TextViewsBindingAdaptersKt.underlineWhen(this.paintHrs, Boolean.valueOf(z3));
            TextViewBindingAdapter.setText(this.quantity, str3);
            TextViewsBindingAdaptersKt.underlineWhen(this.quantity, Boolean.valueOf(isQuantityUnderlined));
            TextViewBindingAdapter.setText(this.supplementNumber, str4);
            EstimateBindingAdaptersKt.configureSupplementNumber(this.supplementNumber, Boolean.valueOf(isLatestSupplement), Boolean.valueOf(isSupplement));
            ViewBindingAdapter.setBackground(this.topRowDivider, Converters.convertColorToDrawable(i));
        }
        if ((j3 & j4) != j2) {
            JavaBindingAdapters.loadBackgroundWhen(this.layoutRoot, imageLoader, Boolean.valueOf(z), id, options);
        }
        if (j6 != j2) {
            JavaBindingAdapters.setLayoutHeight(this.note, i3);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        IEstimateCommandHandler iEstimateCommandHandler = this.mCommandHandler;
        EstimateLineViewModel estimateLineViewModel = this.mViewModel;
        if (iEstimateCommandHandler != null) {
            iEstimateCommandHandler.onLineItemSelected(estimateLineViewModel);
        }
    }
}
