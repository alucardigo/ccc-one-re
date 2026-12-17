package com.cccis.framework.ui.widget.alerts.error;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.cccis.framework.ui.databinding.ErrorAlertViewBinding;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorAlertView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/framework/ui/databinding/ErrorAlertViewBinding;", "titleTextView", "Landroid/widget/TextView;", "getTitleTextView", "()Landroid/widget/TextView;", "subTitleTextView", "getSubTitleTextView", "dropDownImageView", "Landroid/widget/ImageView;", "getDropDownImageView", "()Landroid/widget/ImageView;", ContentType.Image.TYPE, "getImage", "loadingImageContainerView", "Landroid/widget/FrameLayout;", "getLoadingImageContainerView", "()Landroid/widget/FrameLayout;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ErrorAlertView extends CCCFrameLayout {
    private final ErrorAlertViewBinding binding;
    private final ImageView dropDownImageView;
    private final ImageView image;
    private final FrameLayout loadingImageContainerView;
    private final TextView subTitleTextView;
    private final TextView titleTextView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorAlertView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorAlertView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorAlertView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ErrorAlertViewBinding errorAlertViewBindingInflate = ErrorAlertViewBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(errorAlertViewBindingInflate, "inflate(...)");
        this.binding = errorAlertViewBindingInflate;
        TextView alertTitle = errorAlertViewBindingInflate.alertTitle;
        Intrinsics.checkNotNullExpressionValue(alertTitle, "alertTitle");
        this.titleTextView = alertTitle;
        TextView alertSubTitle = errorAlertViewBindingInflate.alertSubTitle;
        Intrinsics.checkNotNullExpressionValue(alertSubTitle, "alertSubTitle");
        this.subTitleTextView = alertSubTitle;
        ImageView dropDownImage = errorAlertViewBindingInflate.dropDownImage;
        Intrinsics.checkNotNullExpressionValue(dropDownImage, "dropDownImage");
        this.dropDownImageView = dropDownImage;
        ImageView imageView = errorAlertViewBindingInflate.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        this.image = imageView;
        FrameLayout loadingImageContainer = errorAlertViewBindingInflate.loadingImageContainer;
        Intrinsics.checkNotNullExpressionValue(loadingImageContainer, "loadingImageContainer");
        this.loadingImageContainerView = loadingImageContainer;
    }

    public /* synthetic */ ErrorAlertView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final TextView getTitleTextView() {
        return this.titleTextView;
    }

    public final TextView getSubTitleTextView() {
        return this.subTitleTextView;
    }

    public final ImageView getDropDownImageView() {
        return this.dropDownImageView;
    }

    public final ImageView getImage() {
        return this.image;
    }

    public final FrameLayout getLoadingImageContainerView() {
        return this.loadingImageContainerView;
    }
}
