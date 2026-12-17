package com.cccis.cccone.views.workFile.photoDetail.views;

import android.view.View;
import android.widget.CompoundButton;
import androidx.databinding.BindingAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageToggleView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"toggleState", "", "Lcom/cccis/cccone/views/workFile/photoDetail/views/ImageToggleView;", "isChecked", "", LinkHeader.Parameters.Title, "", "toggleWithText", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/workFile/photoDetail/views/OnCheckedStateChangedListener;", "(Lcom/cccis/cccone/views/workFile/photoDetail/views/ImageToggleView;ZLjava/lang/String;Ljava/lang/Boolean;Lcom/cccis/cccone/views/workFile/photoDetail/views/OnCheckedStateChangedListener;)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ImageToggleViewKt {
    public static /* synthetic */ void toggleState$default(ImageToggleView imageToggleView, boolean z, String str, Boolean bool, OnCheckedStateChangedListener onCheckedStateChangedListener, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            onCheckedStateChangedListener = null;
        }
        toggleState(imageToggleView, z, str, bool, onCheckedStateChangedListener);
    }

    @BindingAdapter(requireAll = false, value = {"isChecked", LinkHeader.Parameters.Title, "toggleWithText", "onCheckedStateChanged"})
    public static final void toggleState(final ImageToggleView imageToggleView, boolean z, String str, Boolean bool, final OnCheckedStateChangedListener onCheckedStateChangedListener) {
        Intrinsics.checkNotNullParameter(imageToggleView, "<this>");
        imageToggleView.getBinding().textView.setText(str);
        imageToggleView.getBinding().toggleButton.setChecked(z);
        imageToggleView.getBinding().toggleButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.cccis.cccone.views.workFile.photoDetail.views.ImageToggleViewKt$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                ImageToggleViewKt.toggleState$lambda$0(onCheckedStateChangedListener, compoundButton, z2);
            }
        });
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                imageToggleView.getBinding().textView.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.photoDetail.views.ImageToggleViewKt$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ImageToggleViewKt.toggleState$lambda$1$0(imageToggleView, view);
                    }
                });
            }
        }
    }

    static final void toggleState$lambda$0(OnCheckedStateChangedListener onCheckedStateChangedListener, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (onCheckedStateChangedListener != null) {
            onCheckedStateChangedListener.onCheckedChanged(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggleState$lambda$1$0(ImageToggleView imageToggleView, View view) {
        imageToggleView.getBinding().toggleButton.toggle();
    }
}
