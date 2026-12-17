package com.cccis.cccone.views.workFile.areas.photos.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddFromLibraryButton.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001eJ\u0017\u0010\u001f\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0002\u0010!J\u0017\u0010\"\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0002\u0010!R#\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR#\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/controls/AddFromLibraryButton;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plusButton", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "getPlusButton", "()Landroid/widget/ImageView;", "plusButton$delegate", "Lkotlin/Lazy;", "addFromLibraryText", "Landroid/widget/TextView;", "getAddFromLibraryText", "()Landroid/widget/TextView;", "addFromLibraryText$delegate", "setButtonClickListener", "", "block", "Lkotlin/Function0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "setButtonEnabled", "enabled", "", "setButtonVisibility", "condition", "(Ljava/lang/Boolean;)V", "setButtonClickable", "clickable", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AddFromLibraryButton extends LinearLayout {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: addFromLibraryText$delegate, reason: from kotlin metadata */
    private final Lazy addFromLibraryText;

    /* JADX INFO: renamed from: plusButton$delegate, reason: from kotlin metadata */
    private final Lazy plusButton;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddFromLibraryButton(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddFromLibraryButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddFromLibraryButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.plusButton = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.controls.AddFromLibraryButton$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AddFromLibraryButton.plusButton_delegate$lambda$0(this.f$0);
            }
        });
        this.addFromLibraryText = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.controls.AddFromLibraryButton$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AddFromLibraryButton.addFromLibraryText_delegate$lambda$0(this.f$0);
            }
        });
        LayoutInflater.from(context).inflate(R.layout.add_from_library_button, this);
    }

    public /* synthetic */ AddFromLibraryButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final ImageView getPlusButton() {
        return (ImageView) this.plusButton.getValue();
    }

    static final ImageView plusButton_delegate$lambda$0(AddFromLibraryButton addFromLibraryButton) {
        return (ImageView) addFromLibraryButton.findViewById(R.id.plusButton);
    }

    static final TextView addFromLibraryText_delegate$lambda$0(AddFromLibraryButton addFromLibraryButton) {
        return (TextView) addFromLibraryButton.findViewById(R.id.addFromLibraryText);
    }

    private final TextView getAddFromLibraryText() {
        return (TextView) this.addFromLibraryText.getValue();
    }

    public final void setButtonClickListener(final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        setButtonClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.photos.controls.AddFromLibraryButton$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                block.invoke();
            }
        });
    }

    private final void setButtonClickListener(View.OnClickListener listener) {
        findViewById(R.id.plusButton);
        getPlusButton().setOnClickListener(listener);
        getAddFromLibraryText().setOnClickListener(listener);
    }

    public final void setButtonEnabled(boolean enabled) {
        setButtonVisibility(Boolean.valueOf(enabled));
        setButtonClickable(Boolean.valueOf(enabled));
    }

    private final void setButtonVisibility(Boolean condition) {
        int i = Intrinsics.areEqual((Object) condition, (Object) true) ? 0 : 8;
        getPlusButton().setVisibility(i);
        getAddFromLibraryText().setVisibility(i);
    }

    private final void setButtonClickable(Boolean clickable) {
        boolean zAreEqual = Intrinsics.areEqual((Object) clickable, (Object) true);
        getPlusButton().setClickable(zAreEqual);
        getAddFromLibraryText().setClickable(zAreEqual);
    }
}
