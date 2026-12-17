package com.cccis.cccone.views.diagnostic.history.scan;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.DiagnosticReportItemViewBinding;
import com.cccis.cccone.views.diagnostic.history.DiagnosticView;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.ui.CloudImageView;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: DiagnosticScanItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ&\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScanItemView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DiagnosticReportItemViewBinding;", ContentType.Image.TYPE, "Lcom/cccis/framework/ui/CloudImageView;", "vehicleOwner", "Landroid/widget/TextView;", "reportIdentifier", "vehicleDescription", "scanInfo", "estimatorInitials", "divider", "Landroid/view/View;", "content", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getContent", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "bind", "", "scan", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "shouldHideDivider", "", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "delegate", "Lcom/cccis/cccone/views/diagnostic/history/DiagnosticView$Delegate;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticScanItemView extends CCCFrameLayout {
    public static final int $stable = 8;
    private final DiagnosticReportItemViewBinding binding;
    private final ConstraintLayout content;
    private final View divider;
    private final TextView estimatorInitials;
    private final CloudImageView image;
    private final TextView reportIdentifier;
    private final TextView scanInfo;
    private final TextView vehicleDescription;
    private final TextView vehicleOwner;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticScanItemView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticScanItemView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticScanItemView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DiagnosticReportItemViewBinding diagnosticReportItemViewBindingInflate = DiagnosticReportItemViewBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(diagnosticReportItemViewBindingInflate, "inflate(...)");
        this.binding = diagnosticReportItemViewBindingInflate;
        CloudImageView cloudImageView = diagnosticReportItemViewBindingInflate.cloudImageView;
        Intrinsics.checkNotNullExpressionValue(cloudImageView, "cloudImageView");
        this.image = cloudImageView;
        TextView vehicleOwnerTextView = diagnosticReportItemViewBindingInflate.vehicleOwnerTextView;
        Intrinsics.checkNotNullExpressionValue(vehicleOwnerTextView, "vehicleOwnerTextView");
        this.vehicleOwner = vehicleOwnerTextView;
        TextView reportIdentifierTextView = diagnosticReportItemViewBindingInflate.reportIdentifierTextView;
        Intrinsics.checkNotNullExpressionValue(reportIdentifierTextView, "reportIdentifierTextView");
        this.reportIdentifier = reportIdentifierTextView;
        TextView vehicleDescriptionTextView = diagnosticReportItemViewBindingInflate.vehicleDescriptionTextView;
        Intrinsics.checkNotNullExpressionValue(vehicleDescriptionTextView, "vehicleDescriptionTextView");
        this.vehicleDescription = vehicleDescriptionTextView;
        TextView scanInfoTextView = diagnosticReportItemViewBindingInflate.scanInfoTextView;
        Intrinsics.checkNotNullExpressionValue(scanInfoTextView, "scanInfoTextView");
        this.scanInfo = scanInfoTextView;
        TextView estimatorInitialsTextView = diagnosticReportItemViewBindingInflate.estimatorInitialsTextView;
        Intrinsics.checkNotNullExpressionValue(estimatorInitialsTextView, "estimatorInitialsTextView");
        this.estimatorInitials = estimatorInitialsTextView;
        View itemDivider = diagnosticReportItemViewBindingInflate.itemDivider;
        Intrinsics.checkNotNullExpressionValue(itemDivider, "itemDivider");
        this.divider = itemDivider;
        ConstraintLayout diagnosticReportItemContent = diagnosticReportItemViewBindingInflate.diagnosticReportItemContent;
        Intrinsics.checkNotNullExpressionValue(diagnosticReportItemContent, "diagnosticReportItemContent");
        this.content = diagnosticReportItemContent;
    }

    public /* synthetic */ DiagnosticScanItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ConstraintLayout getContent() {
        return this.content;
    }

    public final void bind(final DiagnosticScan scan, boolean shouldHideDivider, BitmapProviderFactory bitmapProviderFactory, final DiagnosticView.Delegate delegate) {
        Intrinsics.checkNotNullParameter(scan, "scan");
        Intrinsics.checkNotNullParameter(bitmapProviderFactory, "bitmapProviderFactory");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.image.resetImage();
        String primaryPhotoGuid = scan.getPrimaryPhotoGuid();
        if (primaryPhotoGuid != null) {
            this.image.setImageProvider(bitmapProviderFactory.create(primaryPhotoGuid, true));
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new DiagnosticScanItemView$bind$1$1(this, null), 3, null);
        }
        this.vehicleDescription.setText(scan.getVehicleDescription());
        this.vehicleOwner.setText(scan.getOwnerName());
        this.reportIdentifier.setText(scan.getRepairOrderNumber());
        this.scanInfo.setText(scan.getScanTypeDate());
        this.content.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.diagnostic.history.scan.DiagnosticScanItemView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                delegate.onDiagnosticScanSelected(scan);
            }
        });
        ViewGroup.LayoutParams layoutParams = this.reportIdentifier.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            String repairOrderNumber = scan.getRepairOrderNumber();
            if ((repairOrderNumber != null ? repairOrderNumber.length() : 0) < 8) {
                layoutParams2.width = -2;
            } else {
                layoutParams2.width = 0;
            }
        }
        if (scan.getEstimatorInitials() != null) {
            this.estimatorInitials.setText(StringsKt.replace$default(scan.getEstimatorInitials(), ServerSentEventKt.SPACE, "", false, 4, (Object) null));
            this.estimatorInitials.setBackgroundColor(ContextCompat.getColor(getContext(), scan.isEstimator() ? R.color.primaryBlue : R.color.secondaryGrey));
            this.estimatorInitials.setVisibility(0);
        }
        this.divider.setVisibility(shouldHideDivider ? 4 : 0);
    }
}
