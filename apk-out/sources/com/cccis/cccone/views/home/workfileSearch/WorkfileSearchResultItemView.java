package com.cccis.cccone.views.home.workfileSearch;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.cccis.cccone.R;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.ui.CloudImageView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileSearchResultItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\fJ\b\u0010&\u001a\u00020'H\u0014J\u0016\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020*2\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010+\u001a\u00020'2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010,\u001a\u00020'2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0006\u0010-\u001a\u00020'R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u0019\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001c\u0010\u0016R\u001b\u0010\u001e\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0012\u001a\u0004\b\u001f\u0010\u0016R\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0012\u001a\u0004\b#\u0010$¨\u0006."}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchResultItemView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "isLast", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V", "(Landroid/content/Context;Z)V", "imageView", "Lcom/cccis/framework/ui/CloudImageView;", "getImageView", "()Lcom/cccis/framework/ui/CloudImageView;", "imageView$delegate", "Lkotlin/Lazy;", "vehicleOwnerTextView", "Landroid/widget/TextView;", "getVehicleOwnerTextView", "()Landroid/widget/TextView;", "vehicleOwnerTextView$delegate", "vehicleDescriptionTextView", "getVehicleDescriptionTextView", "vehicleDescriptionTextView$delegate", "upperDescriptionTextView", "getUpperDescriptionTextView", "upperDescriptionTextView$delegate", "lowerDescriptionTextView", "getLowerDescriptionTextView", "lowerDescriptionTextView$delegate", "divider", "Landroid/view/View;", "getDivider", "()Landroid/view/View;", "divider$delegate", "init", "", "bindData", "viewModel", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "prepareForReuse", "configureDivider", "clearData", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkfileSearchResultItemView extends FrameLayout {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: divider$delegate, reason: from kotlin metadata */
    private final Lazy divider;

    /* JADX INFO: renamed from: imageView$delegate, reason: from kotlin metadata */
    private final Lazy imageView;
    private boolean isLast;

    /* JADX INFO: renamed from: lowerDescriptionTextView$delegate, reason: from kotlin metadata */
    private final Lazy lowerDescriptionTextView;

    /* JADX INFO: renamed from: upperDescriptionTextView$delegate, reason: from kotlin metadata */
    private final Lazy upperDescriptionTextView;

    /* JADX INFO: renamed from: vehicleDescriptionTextView$delegate, reason: from kotlin metadata */
    private final Lazy vehicleDescriptionTextView;

    /* JADX INFO: renamed from: vehicleOwnerTextView$delegate, reason: from kotlin metadata */
    private final Lazy vehicleOwnerTextView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkfileSearchResultItemView(Context ctx) {
        this(ctx, null, 0, false, 14, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkfileSearchResultItemView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, false, 12, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkfileSearchResultItemView(Context ctx, AttributeSet attributeSet, int i) {
        this(ctx, attributeSet, i, false, 8, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileSearchResultItemView(Context ctx, AttributeSet attributeSet, int i, boolean z) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.isLast = z;
        this.imageView = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.home.workfileSearch.WorkfileSearchResultItemView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileSearchResultItemView.imageView_delegate$lambda$0(this.f$0);
            }
        });
        this.vehicleOwnerTextView = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.home.workfileSearch.WorkfileSearchResultItemView$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileSearchResultItemView.vehicleOwnerTextView_delegate$lambda$0(this.f$0);
            }
        });
        this.vehicleDescriptionTextView = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.home.workfileSearch.WorkfileSearchResultItemView$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileSearchResultItemView.vehicleDescriptionTextView_delegate$lambda$0(this.f$0);
            }
        });
        this.upperDescriptionTextView = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.home.workfileSearch.WorkfileSearchResultItemView$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileSearchResultItemView.upperDescriptionTextView_delegate$lambda$0(this.f$0);
            }
        });
        this.lowerDescriptionTextView = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.home.workfileSearch.WorkfileSearchResultItemView$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileSearchResultItemView.lowerDescriptionTextView_delegate$lambda$0(this.f$0);
            }
        });
        this.divider = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.home.workfileSearch.WorkfileSearchResultItemView$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.findViewById(R.id.divider);
            }
        });
        init();
    }

    public /* synthetic */ WorkfileSearchResultItemView(Context context, AttributeSet attributeSet, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? false : z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkfileSearchResultItemView(Context ctx, boolean z) {
        this(ctx, null, 0, z);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    static final CloudImageView imageView_delegate$lambda$0(WorkfileSearchResultItemView workfileSearchResultItemView) {
        return (CloudImageView) workfileSearchResultItemView.findViewById(R.id.cloudImageView);
    }

    public final CloudImageView getImageView() {
        Object value = this.imageView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CloudImageView) value;
    }

    private final TextView getVehicleOwnerTextView() {
        Object value = this.vehicleOwnerTextView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    static final TextView vehicleOwnerTextView_delegate$lambda$0(WorkfileSearchResultItemView workfileSearchResultItemView) {
        return (TextView) workfileSearchResultItemView.findViewById(R.id.vehicleOwnerTextView);
    }

    private final TextView getVehicleDescriptionTextView() {
        Object value = this.vehicleDescriptionTextView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    static final TextView vehicleDescriptionTextView_delegate$lambda$0(WorkfileSearchResultItemView workfileSearchResultItemView) {
        return (TextView) workfileSearchResultItemView.findViewById(R.id.vehicleDescriptionTextView);
    }

    private final TextView getUpperDescriptionTextView() {
        Object value = this.upperDescriptionTextView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    static final TextView upperDescriptionTextView_delegate$lambda$0(WorkfileSearchResultItemView workfileSearchResultItemView) {
        return (TextView) workfileSearchResultItemView.findViewById(R.id.upperDescriptionTextView);
    }

    private final TextView getLowerDescriptionTextView() {
        Object value = this.lowerDescriptionTextView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    static final TextView lowerDescriptionTextView_delegate$lambda$0(WorkfileSearchResultItemView workfileSearchResultItemView) {
        return (TextView) workfileSearchResultItemView.findViewById(R.id.lowerDescriptionTextView);
    }

    private final View getDivider() {
        Object value = this.divider.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    protected void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.workfile_search_result_list_item_view, this);
        configureDivider(this.isLast);
    }

    public final void bindData(WorkFileSearchItemViewModel viewModel, boolean isLast) {
        int orResolve;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        getVehicleOwnerTextView().setText(viewModel.getOwnerName());
        getVehicleDescriptionTextView().setText(viewModel.vehicleDetails);
        getUpperDescriptionTextView().setText(viewModel.truncatedJobNumber);
        getLowerDescriptionTextView().setText(viewModel.estimatorInitials);
        TextView lowerDescriptionTextView = getLowerDescriptionTextView();
        if (viewModel.isEstimator) {
            ColorResCache.Companion companion = ColorResCache.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            orResolve = companion.getOrResolve(context, R.color.primaryBlue);
        } else {
            ColorResCache.Companion companion2 = ColorResCache.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            orResolve = companion2.getOrResolve(context2, R.color.secondaryGrey);
        }
        lowerDescriptionTextView.setBackgroundColor(orResolve);
        configureDivider(isLast);
    }

    public void prepareForReuse(boolean isLast) {
        clearData();
        setTag(null);
        getImageView().setErrorBackgroundColorRes(0);
        getImageView().setErrorIconDrawableRes(0);
        getImageView().resetImage();
        if (getImageView().getIsDownloading()) {
            getImageView().cancelDownload();
        }
        configureDivider(isLast);
    }

    public void configureDivider(boolean isLast) {
        getDivider().setVisibility(isLast ? 8 : 0);
    }

    public final void clearData() {
        getVehicleOwnerTextView().setText("");
        getVehicleDescriptionTextView().setText("");
        getUpperDescriptionTextView().setText("");
        getLowerDescriptionTextView().setText("");
        getLowerDescriptionTextView().setBackgroundColor(0);
    }
}
