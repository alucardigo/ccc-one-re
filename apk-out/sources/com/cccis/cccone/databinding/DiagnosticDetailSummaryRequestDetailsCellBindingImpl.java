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
import com.cccis.cccone.views.diagnostic.history.report.summary.requestDetails.DiagnosticsReportSummaryRequestDetailsViewModel;
import com.cccis.framework.ui.databinding.JavaBindingAdapters;

/* JADX INFO: loaded from: classes6.dex */
public class DiagnosticDetailSummaryRequestDetailsCellBindingImpl extends DiagnosticDetailSummaryRequestDetailsCellBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private final View.OnClickListener mCallback53;
    private long mDirtyFlags;
    private View.OnLayoutChangeListener mOldViewModelOnLayoutChangeAndroidViewViewOnLayoutChangeListener;
    private OnLayoutChangeListenerImpl mViewModelOnLayoutChangeAndroidViewViewOnLayoutChangeListener;
    private final CardView mboundView0;
    private final TextView mboundView2;
    private final TextView mboundView4;
    private final TextView mboundView6;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.requestTitleGuideline, 9);
        sparseIntArray.put(R.id.requestCardDivider, 10);
    }

    public DiagnosticDetailSummaryRequestDetailsCellBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    private DiagnosticDetailSummaryRequestDetailsCellBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[8], (LinearLayout) objArr[7], (View) objArr[10], (Guideline) objArr[9], (LinearLayout) objArr[3], (LinearLayout) objArr[5], (LinearLayout) objArr[1]);
        this.mDirtyFlags = -1L;
        this.codeExpandArrow.setTag(null);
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
        this.requestedByView.setTag(null);
        this.requestorCommentsView.setTag(null);
        this.transactionRefView.setTag(null);
        setRootTag(view);
        this.mCallback53 = new OnClickListener(this, 1);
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
        setViewModel((DiagnosticsReportSummaryRequestDetailsViewModel) obj);
        return true;
    }

    @Override // com.cccis.cccone.databinding.DiagnosticDetailSummaryRequestDetailsCellBinding
    public void setViewModel(DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel) {
        updateRegistration(0, diagnosticsReportSummaryRequestDetailsViewModel);
        this.mViewModel = diagnosticsReportSummaryRequestDetailsViewModel;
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
        return onChangeViewModel((DiagnosticsReportSummaryRequestDetailsViewModel) obj, i2);
    }

    private boolean onChangeViewModel(DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel, int i) {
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

    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        long j2;
        long j3;
        String requestedBy;
        OnLayoutChangeListenerImpl onLayoutChangeListenerImpl;
        String str;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean zIsExpanded;
        boolean z7;
        boolean requesterCommentsIsVisible;
        boolean requestedIsVisible;
        boolean providerTransactionReferenceIsVisible;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel = this.mViewModel;
        String str2 = null;
        int i2 = 0;
        if ((31 & j) != 0) {
            long j4 = j & 21;
            if (j4 != 0) {
                zIsExpanded = diagnosticsReportSummaryRequestDetailsViewModel != null ? diagnosticsReportSummaryRequestDetailsViewModel.getIsExpanded() : false;
                if (j4 != 0) {
                    j |= zIsExpanded ? 320L : 160L;
                }
                i = zIsExpanded ? 90 : -90;
                z7 = !zIsExpanded;
            } else {
                i = 0;
                zIsExpanded = false;
                z7 = false;
            }
            boolean zIsExpandable = ((j & 25) == 0 || diagnosticsReportSummaryRequestDetailsViewModel == null) ? false : diagnosticsReportSummaryRequestDetailsViewModel.getIsExpandable();
            if ((j & 19) == 0) {
                requesterCommentsIsVisible = false;
                requestedIsVisible = false;
                providerTransactionReferenceIsVisible = false;
            } else {
                DiagnosticsReportSummaryRequestDetailsViewModel.FieldVisibilityState fields = diagnosticsReportSummaryRequestDetailsViewModel != null ? diagnosticsReportSummaryRequestDetailsViewModel.getFields() : null;
                if (fields != null) {
                    requestedIsVisible = fields.getRequestedIsVisible();
                    providerTransactionReferenceIsVisible = fields.getProviderTransactionReferenceIsVisible();
                    requesterCommentsIsVisible = fields.getRequesterCommentsIsVisible();
                } else {
                    requesterCommentsIsVisible = false;
                    requestedIsVisible = false;
                    providerTransactionReferenceIsVisible = false;
                }
            }
            if ((j & 17) == 0 || diagnosticsReportSummaryRequestDetailsViewModel == null) {
                z4 = requesterCommentsIsVisible;
                z5 = requestedIsVisible;
                z6 = providerTransactionReferenceIsVisible;
                z2 = z7;
                z3 = zIsExpandable;
                j3 = 17;
                str = null;
                z = zIsExpanded;
                j2 = 0;
                requestedBy = null;
                onLayoutChangeListenerImpl = null;
            } else {
                OnLayoutChangeListenerImpl onLayoutChangeListenerImpl2 = this.mViewModelOnLayoutChangeAndroidViewViewOnLayoutChangeListener;
                if (onLayoutChangeListenerImpl2 == null) {
                    onLayoutChangeListenerImpl2 = new OnLayoutChangeListenerImpl();
                    this.mViewModelOnLayoutChangeAndroidViewViewOnLayoutChangeListener = onLayoutChangeListenerImpl2;
                }
                OnLayoutChangeListenerImpl value = onLayoutChangeListenerImpl2.setValue(diagnosticsReportSummaryRequestDetailsViewModel);
                String providerTransactionReference = diagnosticsReportSummaryRequestDetailsViewModel.getProviderTransactionReference();
                String requesterComments = diagnosticsReportSummaryRequestDetailsViewModel.getRequesterComments();
                onLayoutChangeListenerImpl = value;
                str2 = providerTransactionReference;
                requestedBy = diagnosticsReportSummaryRequestDetailsViewModel.getRequestedBy();
                z4 = requesterCommentsIsVisible;
                z6 = providerTransactionReferenceIsVisible;
                z = zIsExpanded;
                str = requesterComments;
                z5 = requestedIsVisible;
                z2 = z7;
                z3 = zIsExpandable;
                j2 = 0;
                j3 = 17;
            }
        } else {
            j2 = 0;
            j3 = 17;
            requestedBy = null;
            onLayoutChangeListenerImpl = null;
            str = null;
            i = 0;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        int maxCollapsedCommentLines = ((j & 128) == j2 || diagnosticsReportSummaryRequestDetailsViewModel == null) ? 0 : diagnosticsReportSummaryRequestDetailsViewModel.getMaxCollapsedCommentLines();
        long j5 = 21 & j;
        if (j5 != j2) {
            if (z) {
                maxCollapsedCommentLines = Integer.MAX_VALUE;
            }
            i2 = maxCollapsedCommentLines;
        }
        int i3 = i2;
        if (j5 != j2) {
            if (getBuildSdkInt() >= 11) {
                this.codeExpandArrow.setRotation(i);
            }
            this.mboundView6.setSingleLine(z2);
            this.mboundView6.setMaxLines(i3);
        }
        if ((j & 25) != j2) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.expandFooter, Boolean.valueOf(z3));
        }
        if ((16 & j) != j2) {
            this.expandFooter.setOnClickListener(this.mCallback53);
        }
        long j6 = j & j3;
        if (j6 != j2) {
            TextViewBindingAdapter.setText(this.mboundView2, str2);
            TextViewBindingAdapter.setText(this.mboundView4, requestedBy);
            ViewBindingAdapter.setOnLayoutChangeListener(this.mboundView6, this.mOldViewModelOnLayoutChangeAndroidViewViewOnLayoutChangeListener, onLayoutChangeListenerImpl);
            TextViewBindingAdapter.setText(this.mboundView6, str);
        }
        if ((j & 19) != j2) {
            JavaBindingAdapters.setVisibilityVisibleWhen(this.requestedByView, Boolean.valueOf(z5));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.requestorCommentsView, Boolean.valueOf(z4));
            JavaBindingAdapters.setVisibilityVisibleWhen(this.transactionRefView, Boolean.valueOf(z6));
        }
        if (j6 != j2) {
            this.mOldViewModelOnLayoutChangeAndroidViewViewOnLayoutChangeListener = onLayoutChangeListenerImpl;
        }
    }

    public static class OnLayoutChangeListenerImpl implements View.OnLayoutChangeListener {
        private DiagnosticsReportSummaryRequestDetailsViewModel value;

        public OnLayoutChangeListenerImpl setValue(DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel) {
            this.value = diagnosticsReportSummaryRequestDetailsViewModel;
            if (diagnosticsReportSummaryRequestDetailsViewModel == null) {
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
        DiagnosticsReportSummaryRequestDetailsViewModel diagnosticsReportSummaryRequestDetailsViewModel = this.mViewModel;
        if (diagnosticsReportSummaryRequestDetailsViewModel != null) {
            diagnosticsReportSummaryRequestDetailsViewModel.onExpanderPressed();
        }
    }
}
