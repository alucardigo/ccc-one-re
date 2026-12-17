package com.cccis.cccone.views.vinScan.selectWorkfile;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.SelectWorkfileCellViewBinding;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectWorkfileCellView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rJ\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileCellView;", "Landroid/widget/LinearLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/SelectWorkfileCellViewBinding;", "viewModel", "Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileCellViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileCellViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileCellViewModel;)V", "setDataSource", "", "dataSource", "bindData", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectWorkfileCellView extends LinearLayout {
    public static final int $stable = 8;
    private final SelectWorkfileCellViewBinding binding;
    public SelectWorkfileCellViewModel viewModel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectWorkfileCellView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectWorkfileCellView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectWorkfileCellView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        SelectWorkfileCellViewBinding selectWorkfileCellViewBindingInflate = SelectWorkfileCellViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(selectWorkfileCellViewBindingInflate, "inflate(...)");
        this.binding = selectWorkfileCellViewBindingInflate;
    }

    public /* synthetic */ SelectWorkfileCellView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final SelectWorkfileCellViewModel getViewModel() {
        SelectWorkfileCellViewModel selectWorkfileCellViewModel = this.viewModel;
        if (selectWorkfileCellViewModel != null) {
            return selectWorkfileCellViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(SelectWorkfileCellViewModel selectWorkfileCellViewModel) {
        Intrinsics.checkNotNullParameter(selectWorkfileCellViewModel, "<set-?>");
        this.viewModel = selectWorkfileCellViewModel;
    }

    public final void setDataSource(SelectWorkfileCellViewModel dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        setViewModel(dataSource);
        bindData(getViewModel());
    }

    private final void bindData(SelectWorkfileCellViewModel dataSource) {
        String str;
        String strValueOf;
        this.binding.ownerNameLabel.setText(dataSource.getOwnerName());
        this.binding.insuranceCompanyLabel.setText(dataSource.getInsuranceCompanyOrPayerName());
        this.binding.claimNumberLabel.setText(dataSource.getClaimRoJobNumber());
        this.binding.additionalInfoLabel.setText(dataSource.getEstimateCostOrAssignment());
        TextView textView = this.binding.dateLabel;
        Date createDateTimeOrAssignmentRecievedDate = dataSource.getCreateDateTimeOrAssignmentRecievedDate();
        if (createDateTimeOrAssignmentRecievedDate != null && (strValueOf = String.valueOf(DateTimeUtil.convertToString(createDateTimeOrAssignmentRecievedDate, "MM/dd/yyyy"))) != null) {
            str = strValueOf;
        }
        textView.setText(str);
    }
}
