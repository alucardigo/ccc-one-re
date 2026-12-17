package com.cccis.cccone.views.home.appointments.item;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.ImageViewCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.AppointmentsItemViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppointmentItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/home/appointments/item/AppointmentItemView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/AppointmentsItemViewBinding;", "defaultHeight", "", "startTime", "Landroid/widget/TextView;", "description", "nameLabel", "vehicleLabel", "insuranceLabel", "progressView", "Landroid/view/View;", "ivCalendar", "Landroid/widget/ImageView;", "bindData", "", "vm", "Lcom/cccis/cccone/views/home/appointments/item/AppointmentItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppointmentItemView extends FrameLayout {
    public static final int $stable = 8;
    private final AppointmentsItemViewBinding binding;
    private final float defaultHeight;
    private final TextView description;
    private final TextView insuranceLabel;
    private final ImageView ivCalendar;
    private final TextView nameLabel;
    private final View progressView;
    private final TextView startTime;
    private final TextView vehicleLabel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppointmentItemView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppointmentItemView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppointmentItemView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        AppointmentsItemViewBinding appointmentsItemViewBindingInflate = AppointmentsItemViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(appointmentsItemViewBindingInflate, "inflate(...)");
        this.binding = appointmentsItemViewBindingInflate;
        this.defaultHeight = ctx.getResources().getDimension(R.dimen.appointment_item_height);
        TextView startTime = appointmentsItemViewBindingInflate.startTime;
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        this.startTime = startTime;
        TextView description = appointmentsItemViewBindingInflate.description;
        Intrinsics.checkNotNullExpressionValue(description, "description");
        this.description = description;
        TextView nameLabel = appointmentsItemViewBindingInflate.nameLabel;
        Intrinsics.checkNotNullExpressionValue(nameLabel, "nameLabel");
        this.nameLabel = nameLabel;
        TextView vehicleLabel = appointmentsItemViewBindingInflate.vehicleLabel;
        Intrinsics.checkNotNullExpressionValue(vehicleLabel, "vehicleLabel");
        this.vehicleLabel = vehicleLabel;
        TextView insuranceLabel = appointmentsItemViewBindingInflate.insuranceLabel;
        Intrinsics.checkNotNullExpressionValue(insuranceLabel, "insuranceLabel");
        this.insuranceLabel = insuranceLabel;
        View progressView = appointmentsItemViewBindingInflate.progressView;
        Intrinsics.checkNotNullExpressionValue(progressView, "progressView");
        this.progressView = progressView;
        ImageView ivCalendar = appointmentsItemViewBindingInflate.ivCalendar;
        Intrinsics.checkNotNullExpressionValue(ivCalendar, "ivCalendar");
        this.ivCalendar = ivCalendar;
    }

    public /* synthetic */ AppointmentItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void bindData(AppointmentItemViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.startTime.setText(vm.startTimeString());
        this.description.setText(vm.getDescription());
        this.nameLabel.setText(vm.getName());
        String insuranceCompanyName = vm.getInsuranceCompanyName();
        if (insuranceCompanyName == null || insuranceCompanyName.length() == 0) {
            this.insuranceLabel.setText(vm.getVehicleInfo());
            this.vehicleLabel.setVisibility(4);
        } else {
            this.insuranceLabel.setText(vm.getInsuranceCompanyName());
            this.vehicleLabel.setText(vm.getVehicleInfo());
        }
        this.progressView.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.secondaryGreen));
        ImageViewCompat.setImageTintList(this.ivCalendar, ColorStateList.valueOf(ContextCompat.getColor(getContext(), R.color.secondaryGreen)));
        double dProgress = vm.progress();
        if (dProgress > 0.0d) {
            this.progressView.getLayoutParams().height = (int) ((1.0d - dProgress) * ((double) this.defaultHeight));
            this.progressView.setVisibility(0);
        }
    }
}
