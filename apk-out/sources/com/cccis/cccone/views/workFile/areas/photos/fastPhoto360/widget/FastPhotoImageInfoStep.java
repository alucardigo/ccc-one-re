package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cccis.cccone.databinding.FastPhotoCaptureInfoStepViewBinding;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoImageInfoStep.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoImageInfoStep;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/FastPhotoCaptureInfoStepViewBinding;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;", "getState", "()Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;", "setState", "(Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;)V", "render", "", "fastPhotoItem", "transitioningLeft", "", "(Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;Ljava/lang/Boolean;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoImageInfoStep extends ConstraintLayout {
    public static final int $stable = 8;
    private final FastPhotoCaptureInfoStepViewBinding binding;
    public FastPhotoCaptureItemModel state;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FastPhotoImageInfoStep(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FastPhotoImageInfoStep(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastPhotoImageInfoStep(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        FastPhotoCaptureInfoStepViewBinding fastPhotoCaptureInfoStepViewBindingInflate = FastPhotoCaptureInfoStepViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(fastPhotoCaptureInfoStepViewBindingInflate, "inflate(...)");
        this.binding = fastPhotoCaptureInfoStepViewBindingInflate;
    }

    public /* synthetic */ FastPhotoImageInfoStep(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final FastPhotoCaptureItemModel getState() {
        FastPhotoCaptureItemModel fastPhotoCaptureItemModel = this.state;
        if (fastPhotoCaptureItemModel != null) {
            return fastPhotoCaptureItemModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException(RemoteConfigConstants.ResponseFieldKey.STATE);
        return null;
    }

    public final void setState(FastPhotoCaptureItemModel fastPhotoCaptureItemModel) {
        Intrinsics.checkNotNullParameter(fastPhotoCaptureItemModel, "<set-?>");
        this.state = fastPhotoCaptureItemModel;
    }

    public static /* synthetic */ void render$default(FastPhotoImageInfoStep fastPhotoImageInfoStep, FastPhotoCaptureItemModel fastPhotoCaptureItemModel, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        fastPhotoImageInfoStep.render(fastPhotoCaptureItemModel, bool);
    }

    public final void render(FastPhotoCaptureItemModel fastPhotoItem, Boolean transitioningLeft) {
        Intrinsics.checkNotNullParameter(fastPhotoItem, "fastPhotoItem");
        setState(fastPhotoItem);
        this.binding.title.setText(getState().getLabel());
        this.binding.imageView.setSelected(Intrinsics.areEqual((Object) transitioningLeft, (Object) true));
    }
}
