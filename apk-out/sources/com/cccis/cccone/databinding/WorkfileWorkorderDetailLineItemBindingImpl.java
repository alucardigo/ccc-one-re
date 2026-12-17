package com.cccis.cccone.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.workFile.areas.estimate.EstimateBindingAdaptersKt;
import com.cccis.cccone.views.workFile.areas.workOrders.details.IWorkOrderDeailsCommandHandler;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailItemViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.objectModel.Resource;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileWorkorderDetailLineItemBindingImpl extends WorkfileWorkorderDetailLineItemBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback2;
    private long mDirtyFlags;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.line_number_container, 9);
        sparseIntArray.put(R.id.labor_hrs_container, 10);
    }

    public WorkfileWorkorderDetailLineItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    private WorkfileWorkorderDetailLineItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[3], (TextView) objArr[5], (FrameLayout) objArr[10], (ConstraintLayout) objArr[0], (TextView) objArr[1], (FrameLayout) objArr[9], (TextView) objArr[4], (TextView) objArr[7], (TextView) objArr[6], (View) objArr[8], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.itemDescription.setTag(null);
        this.laborHrs.setTag(null);
        this.layoutRoot.setTag(null);
        this.lineNumber.setTag(null);
        this.note.setTag(null);
        this.partNumber.setTag(null);
        this.qty.setTag(null);
        this.topRowDivider.setTag(null);
        this.type.setTag(null);
        setRootTag(view);
        this.mCallback2 = new OnClickListener(this, 1);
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
            setCommandHandler((IWorkOrderDeailsCommandHandler) obj);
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
        setViewModel((WorkOrderDetailItemViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.WorkfileWorkorderDetailLineItemBinding
    public void setCommandHandler(IWorkOrderDeailsCommandHandler iWorkOrderDeailsCommandHandler) {
        this.mCommandHandler = iWorkOrderDeailsCommandHandler;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(8);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileWorkorderDetailLineItemBinding
    public void setImageLoader(ImageLoader imageLoader) {
        this.mImageLoader = imageLoader;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(20);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileWorkorderDetailLineItemBinding
    public void setNoteHeight(int i) {
        this.mNoteHeight = i;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(28);
        super.requestRebind();
    }

    @Override // com.cccis.cccone.databinding.WorkfileWorkorderDetailLineItemBinding
    public void setViewModel(WorkOrderDetailItemViewModel workOrderDetailItemViewModel) {
        this.mViewModel = workOrderDetailItemViewModel;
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
        long j4;
        boolean z;
        boolean z2;
        int i;
        float dimension;
        String str;
        String str2;
        String str3;
        String string;
        Options clickableBackgroundImageOptions;
        Resource.Platform.Id id;
        String str4;
        String str5;
        String str6;
        boolean zIsLineClickable;
        Resource.Platform.Id clickableBackgroundResource;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        IWorkOrderDeailsCommandHandler iWorkOrderDeailsCommandHandler = this.mCommandHandler;
        ImageLoader imageLoader = this.mImageLoader;
        int i2 = this.mNoteHeight;
        WorkOrderDetailItemViewModel workOrderDetailItemViewModel = this.mViewModel;
        boolean z3 = false;
        if ((j & 26) != 0) {
            if (workOrderDetailItemViewModel != null) {
                clickableBackgroundImageOptions = workOrderDetailItemViewModel.getClickableBackgroundImageOptions();
                zIsLineClickable = workOrderDetailItemViewModel.getIsLineClickable();
                clickableBackgroundResource = workOrderDetailItemViewModel.getClickableBackgroundResource();
            } else {
                zIsLineClickable = false;
                clickableBackgroundImageOptions = null;
                clickableBackgroundResource = null;
            }
            long j5 = j & 24;
            if (j5 != 0) {
                if (workOrderDetailItemViewModel != null) {
                    String assignedHours = workOrderDetailItemViewModel.getAssignedHours();
                    String description = workOrderDetailItemViewModel.getDescription();
                    String note = workOrderDetailItemViewModel.getNote();
                    String quantity = workOrderDetailItemViewModel.getQuantity();
                    String partNumber = workOrderDetailItemViewModel.getPartNumber();
                    String laborTypeDisplayName = workOrderDetailItemViewModel.getLaborTypeDisplayName();
                    boolean isHeader = workOrderDetailItemViewModel.getIsHeader();
                    string = workOrderDetailItemViewModel.getLineNumber();
                    str6 = assignedHours;
                    z3 = isHeader;
                    str11 = laborTypeDisplayName;
                    str10 = partNumber;
                    str9 = quantity;
                    str8 = note;
                    str7 = description;
                } else {
                    string = null;
                    str6 = null;
                    str7 = null;
                    str8 = null;
                    str9 = null;
                    str10 = null;
                    str11 = null;
                }
                if (j5 != 0) {
                    j |= z3 ? 256L : 128L;
                }
                boolean zIsEmpty = TextUtils.isEmpty(str8);
                j2 = 0;
                int colorFromResource = getColorFromResource(this.topRowDivider, z3 ? R.color.divider_dark_grey : R.color.divider_grey);
                boolean zIsEmpty2 = TextUtils.isEmpty(string);
                if ((j & 24) != 0) {
                    j |= zIsEmpty ? RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE : 512L;
                }
                if ((j & 24) != 0) {
                    j |= zIsEmpty2 ? 64L : 32L;
                }
                dimension = this.note.getResources().getDimension(zIsEmpty ? R.dimen.estimate_note_top_margin : R.dimen.zero);
                z2 = z3;
                str5 = str8;
                z3 = zIsEmpty2;
                str3 = str11;
                String str12 = str9;
                i = colorFromResource;
                z = zIsLineClickable;
                id = clickableBackgroundResource;
                j4 = 24;
                str4 = str7;
                j3 = j;
                str = str12;
                str2 = str10;
            } else {
                j2 = 0;
                j3 = j;
                z2 = false;
                i = 0;
                dimension = 0.0f;
                z = zIsLineClickable;
                str = null;
                str2 = null;
                str3 = null;
                string = null;
                str5 = null;
                str6 = null;
                id = clickableBackgroundResource;
                j4 = 24;
                str4 = null;
            }
        } else {
            j2 = 0;
            j3 = j;
            j4 = 24;
            z = false;
            z2 = false;
            i = 0;
            dimension = 0.0f;
            str = null;
            str2 = null;
            str3 = null;
            string = null;
            clickableBackgroundImageOptions = null;
            id = null;
            str4 = null;
            str5 = null;
            str6 = null;
        }
        long j6 = j3 & 20;
        long j7 = j3 & j4;
        if (j7 == j2) {
            string = null;
        } else if (z3) {
            string = this.lineNumber.getResources().getString(R.string.workDetailHeaderEmptyLineNumber);
        }
        if (j7 != j2) {
            TextViewBindingAdapter.setText(this.itemDescription, str4);
            EstimateBindingAdaptersKt.configureEstimateHeader(this.itemDescription, Boolean.valueOf(z2));
            TextViewBindingAdapter.setText(this.laborHrs, str6);
            this.layoutRoot.setFocusable(z);
            ViewBindingAdapter.setOnClick(this.layoutRoot, this.mCallback2, z);
            TextViewBindingAdapter.setText(this.lineNumber, string);
            JavaBindingAdapters.setLayoutMarginTop(this.note, Float.valueOf(dimension));
            TextViewBindingAdapter.setText(this.note, str5);
            TextViewBindingAdapter.setText(this.partNumber, str2);
            TextViewBindingAdapter.setText(this.qty, str);
            ViewBindingAdapter.setBackground(this.topRowDivider, Converters.convertColorToDrawable(i));
            TextViewBindingAdapter.setText(this.type, str3);
        }
        if ((j3 & 26) != j2) {
            JavaBindingAdapters.loadBackgroundWhen(this.layoutRoot, imageLoader, Boolean.valueOf(z), id, clickableBackgroundImageOptions);
        }
        if (j6 != j2) {
            JavaBindingAdapters.setLayoutHeight(this.note, i2);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        IWorkOrderDeailsCommandHandler iWorkOrderDeailsCommandHandler = this.mCommandHandler;
        WorkOrderDetailItemViewModel workOrderDetailItemViewModel = this.mViewModel;
        if (iWorkOrderDeailsCommandHandler != null) {
            iWorkOrderDeailsCommandHandler.loadWorkOrderDetailNotes(workOrderDetailItemViewModel);
        }
    }
}
