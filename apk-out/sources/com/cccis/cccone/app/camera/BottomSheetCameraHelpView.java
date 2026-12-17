package com.cccis.cccone.app.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.CameraDamageHelpBinding;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BottomSheetCameraHelpView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/app/camera/BottomSheetCameraHelpView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", LinkHeader.Parameters.Title, "", "(Landroid/content/Context;Ljava/lang/String;)V", "binding", "Lcom/cccis/cccone/databinding/CameraDamageHelpBinding;", "titleLabel", "Landroid/widget/TextView;", "photo", "Landroid/widget/ImageView;", "locationDescription", "gotItButton", "Landroid/widget/Button;", "delegate", "Lcom/cccis/cccone/app/camera/BottomSheetCameraHelpView$Delegate;", "getDelegate", "()Lcom/cccis/cccone/app/camera/BottomSheetCameraHelpView$Delegate;", "setDelegate", "(Lcom/cccis/cccone/app/camera/BottomSheetCameraHelpView$Delegate;)V", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BottomSheetCameraHelpView extends FrameLayout {
    public static final int $stable = 8;
    private final CameraDamageHelpBinding binding;
    private Delegate delegate;
    private final Button gotItButton;
    private final TextView locationDescription;
    private final ImageView photo;
    private final TextView titleLabel;

    /* JADX INFO: compiled from: BottomSheetCameraHelpView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/camera/BottomSheetCameraHelpView$Delegate;", "", "onGotItButtonClicked", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onGotItButtonClicked();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetCameraHelpView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetCameraHelpView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetCameraHelpView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        CameraDamageHelpBinding cameraDamageHelpBindingInflate = CameraDamageHelpBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(cameraDamageHelpBindingInflate, "inflate(...)");
        this.binding = cameraDamageHelpBindingInflate;
        TextView introDamageTitle = cameraDamageHelpBindingInflate.introDamageTitle;
        Intrinsics.checkNotNullExpressionValue(introDamageTitle, "introDamageTitle");
        this.titleLabel = introDamageTitle;
        ImageView introPhoto = cameraDamageHelpBindingInflate.introPhoto;
        Intrinsics.checkNotNullExpressionValue(introPhoto, "introPhoto");
        this.photo = introPhoto;
        TextView introDamageLocation = cameraDamageHelpBindingInflate.introDamageLocation;
        Intrinsics.checkNotNullExpressionValue(introDamageLocation, "introDamageLocation");
        this.locationDescription = introDamageLocation;
        Button btnGotIt = cameraDamageHelpBindingInflate.btnGotIt;
        Intrinsics.checkNotNullExpressionValue(btnGotIt, "btnGotIt");
        this.gotItButton = btnGotIt;
    }

    public /* synthetic */ BottomSheetCameraHelpView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetCameraHelpView(Context ctx, String title) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(title, "title");
        this.titleLabel.setText(title);
        CharSequence text = this.titleLabel.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (StringsKt.contains(text, (CharSequence) "left", true)) {
            this.photo.setImageResource(R.drawable.intro_damage_left);
            this.locationDescription.setText(R.string.take_photo_from_left);
        } else {
            CharSequence text2 = this.titleLabel.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            if (StringsKt.contains(text2, (CharSequence) "right", true)) {
                this.photo.setImageResource(R.drawable.intro_damage_right);
                this.locationDescription.setText(R.string.take_photo_from_right);
            } else {
                CharSequence text3 = this.titleLabel.getText();
                Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                if (StringsKt.contains(text3, (CharSequence) "center", true)) {
                    this.photo.setImageResource(R.drawable.intro_damage_center);
                    this.locationDescription.setText(R.string.take_photo_from_center);
                }
            }
        }
        this.gotItButton.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.app.camera.BottomSheetCameraHelpView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetCameraHelpView._init_$lambda$0(this.f$0, view);
            }
        });
    }

    static final void _init_$lambda$0(BottomSheetCameraHelpView bottomSheetCameraHelpView, View view) {
        Delegate delegate = bottomSheetCameraHelpView.delegate;
        if (delegate != null) {
            delegate.onGotItButtonClicked();
        }
    }
}
