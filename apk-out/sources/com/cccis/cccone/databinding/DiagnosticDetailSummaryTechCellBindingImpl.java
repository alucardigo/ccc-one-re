package com.cccis.cccone.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.generated.callback.OnClickListener;
import com.cccis.cccone.views.diagnostic.history.report.summary.techInfo.DiagnosticsReportSummaryTechViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class DiagnosticDetailSummaryTechCellBindingImpl extends DiagnosticDetailSummaryTechCellBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback15;
    private long mDirtyFlags;
    private View.OnLayoutChangeListener mOldViewModelOnLayoutChangeAndroidViewViewOnLayoutChangeListener;
    private OnLayoutChangeListenerImpl mViewModelOnLayoutChangeAndroidViewViewOnLayoutChangeListener;
    private final CardView mboundView0;
    private final TextView mboundView2;
    private final TextView mboundView4;
    private final TextView mboundView6;
    private final TextView mboundView8;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.techTitleGuideline, 11);
        sparseIntArray.put(R.id.techCardDivider, 12);
    }

    public DiagnosticDetailSummaryTechCellBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, sIncludes, sViewsWithIds));
    }

    private DiagnosticDetailSummaryTechCellBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[10], (LinearLayout) objArr[7], (LinearLayout) objArr[9], (View) objArr[12], (LinearLayout) objArr[5], (LinearLayout) objArr[3], (LinearLayout) objArr[1], (Guideline) objArr[11]);
        this.mDirtyFlags = -1L;
        this.codeExpandArrow.setTag(null);
        this.contactNumberView.setTag(null);
        this.expandFooter.setTag(null);
        CardView cardView = (CardView) objArr[0];
        this.mboundView0 = cardView;
        cardView.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.mboundView2 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[4];
        this.mboundView4 = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[6];
        this.mboundView6 = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[8];
        this.mboundView8 = textView4;
        textView4.setTag(null);
        this.techLicenseView.setTag(null);
        this.techNameView.setTag(null);
        this.techNotesView.setTag(null);
        setRootTag(view);
        this.mCallback15 = new OnClickListener(this, 1);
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
        if (38 != i) {
            return false;
        }
        setViewModel((DiagnosticsReportSummaryTechViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.DiagnosticDetailSummaryTechCellBinding
    public void setViewModel(DiagnosticsReportSummaryTechViewModel diagnosticsReportSummaryTechViewModel) {
        updateRegistration(0, diagnosticsReportSummaryTechViewModel);
        this.mViewModel = diagnosticsReportSummaryTechViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return onChangeViewModel((DiagnosticsReportSummaryTechViewModel) obj, i2);
    }

    private boolean onChangeViewModel(DiagnosticsReportSummaryTechViewModel diagnosticsReportSummaryTechViewModel, int i) {
        if (i == 0) {
            synchronized (this) {
                this.mDirtyFlags |= 1;
            }
            return true;
        }
        if (i == 17) {
            synchronized (this) {
                this.mDirtyFlags |= 2;
            }
            return true;
        }
        if (i == 16) {
            synchronized (this) {
                this.mDirtyFlags |= 4;
            }
            return true;
        }
        if (i != 15) {
            return false;
        }
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        long j3;
        long j4;
        OnLayoutChangeListenerImpl value;
        String str;
        String notes;
        String str2;
        String str3;
        int i;
        boolean z;
        boolean contactPhoneNumberIsVisible;
        boolean z2;
        boolean notesIsVisible;
        boolean techNameIsVisible;
        boolean techLicenseIsVisible;
        String techLicense;
        String techName;
        String contactPhoneNumber;
        int i2;
        boolean zIsExpanded;
        synchronized (this) {
            j = this.mDirtyFlags;
            j2 = 0;
            this.mDirtyFlags = 0L;
        }
        DiagnosticsReportSummaryTechViewModel diagnosticsReportSummaryTechViewModel = this.mViewModel;
        int i3 = 0;
        if ((31 & j) != 0) {
            if ((j & 17) == 0 || diagnosticsReportSummaryTechViewModel == null) {
                value = null;
                techLicense = null;
                notes = null;
                techName = null;
                contactPhoneNumber = null;
            } else {
                notes = diagnosticsReportSummaryTechViewModel.getNotes();
                techName = diagnosticsReportSummaryTechViewModel.getTechName();
                OnLayoutChangeListenerImpl onLayoutChangeListenerImpl = this.mViewModelOnLayoutChangeAndroidViewViewOnLayoutChangeListener;
                if (onLayoutChangeListenerImpl == null) {
                    onLayoutChangeListenerImpl = new OnLayoutChangeListenerImpl();
                    this.mViewModelOnLayoutChangeAndroidViewViewOnLayoutChangeListener = onLayoutChangeListenerImpl;
                }
                value = onLayoutChangeListenerImpl.setValue(diagnosticsReportSummaryTechViewModel);
                techLicense = diagnosticsReportSummaryTechViewModel.getTechLicense();
                contactPhoneNumber = diagnosticsReportSummaryTechViewModel.getContactPhoneNumber();
            }
            long j5 = j & 21;
            if (j5 != j2) {
                zIsExpanded = diagnosticsReportSummaryTechViewModel != null ? diagnosticsReportSummaryTechViewModel.getIsExpanded() : false;
                if (j5 != j2) {
                    j |= zIsExpanded ? 320L : 160L;
                }
                i2 = zIsExpanded ? 90 : -90;
            } else {
                i2 = 0;
                zIsExpanded = false;
            }
            boolean zIsExpandable = ((j & 25) == j2 || diagnosticsReportSummaryTechViewModel == null) ? false : diagnosticsReportSummaryTechViewModel.getIsExpandable();
            if ((j & 19) == j2) {
                contactPhoneNumberIsVisible = false;
                notesIsVisible = false;
                techNameIsVisible = false;
                techLicenseIsVisible = false;
            } else {
                DiagnosticsReportSummaryTechViewModel.FieldVisibilityState fields = diagnosticsReportSummaryTechViewModel != null ? diagnosticsReportSummaryTechViewModel.getFields() : null;
                if (fields != null) {
                    notesIsVisible = fields.getNotesIsVisible();
                    techNameIsVisible = fields.getTechNameIsVisible();
                    techLicenseIsVisible = fields.getTechLicenseIsVisible();
                    contactPhoneNumberIsVisible = fields.getContactPhoneNumberIsVisible();
                } else {
                    contactPhoneNumberIsVisible = false;
                    notesIsVisible = false;
                    techNameIsVisible = false;
                    techLicenseIsVisible = false;
                }
            }
            str2 = techLicense;
            str = techName;
            str3 = contactPhoneNumber;
            z2 = zIsExpandable;
            i = i2;
            j3 = 19;
            z = zIsExpanded;
            j4 = 25;
        } else {
            j2 = 0;
            j3 = 19;
            j4 = 25;
            value = null;
            str = null;
            notes = null;
            str2 = null;
            str3 = null;
            i = 0;
            z = false;
            contactPhoneNumberIsVisible = false;
            z2 = false;
            notesIsVisible = false;
            techNameIsVisible = false;
            techLicenseIsVisible = false;
        }
        int maxCollapsedNoteLines = ((j & 128) == j2 || diagnosticsReportSummaryTechViewModel == null) ? 0 : diagnosticsReportSummaryTechViewModel.getMaxCollapsedNoteLines();
        long j6 = 21 & j;
        if (j6 != j2) {
            if (z) {
                maxCollapsedNoteLines = Integer.MAX_VALUE;
            }
            i3 = maxCollapsedNoteLines;
        }
        int i4 = i3;
        if (j6 != j2) {
            if (getBuildSdkInt() >= 11) {
                this.codeExpandArrow.setRotation(i);
            }
            this.mboundView2.setMaxLines(i4);
        }
        if ((j & j3) != j2) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.contactNumberView, Boolean.valueOf(contactPhoneNumberIsVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.techLicenseView, Boolean.valueOf(techLicenseIsVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.techNameView, Boolean.valueOf(techNameIsVisible));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.techNotesView, Boolean.valueOf(notesIsVisible));
        }
        if ((j & j4) != j2) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.expandFooter, Boolean.valueOf(z2));
        }
        if ((16 & j) != j2) {
            this.expandFooter.setOnClickListener(this.mCallback15);
        }
        long j7 = j & 17;
        if (j7 != j2) {
            ViewBindingAdapter.setOnLayoutChangeListener(this.mboundView2, this.mOldViewModelOnLayoutChangeAndroidViewViewOnLayoutChangeListener, value);
            TextViewBindingAdapter.setText(this.mboundView2, notes);
            TextViewBindingAdapter.setText(this.mboundView4, str);
            TextViewBindingAdapter.setText(this.mboundView6, str2);
            TextViewBindingAdapter.setText(this.mboundView8, str3);
        }
        if (j7 != j2) {
            this.mOldViewModelOnLayoutChangeAndroidViewViewOnLayoutChangeListener = value;
        }
    }

    public static class OnLayoutChangeListenerImpl implements View.OnLayoutChangeListener {
        private DiagnosticsReportSummaryTechViewModel value;

        public OnLayoutChangeListenerImpl setValue(DiagnosticsReportSummaryTechViewModel diagnosticsReportSummaryTechViewModel) {
            this.value = diagnosticsReportSummaryTechViewModel;
            if (diagnosticsReportSummaryTechViewModel == null) {
                return null;
            }
            return this;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.value.onLayoutChange(view, i, i2, i3, i4, i5, i6, i7, i8);
        }
    }

    @Override // com.cccis.cccone.generated.callback.OnClickListener.Listener
    public final void _internalCallbackOnClick(int i, View view) {
        DiagnosticsReportSummaryTechViewModel diagnosticsReportSummaryTechViewModel = this.mViewModel;
        if (diagnosticsReportSummaryTechViewModel != null) {
            diagnosticsReportSummaryTechViewModel.onExpanderPressed();
        }
    }
}
