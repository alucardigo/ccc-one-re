package com.cccis.cccone.app.ui;

import android.text.Layout;
import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001a\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006\u001a\u0011\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u0002¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"textString", "", "Landroid/widget/TextView;", "textFieldFocusReleaseListener", "Landroid/view/View$OnFocusChangeListener;", "block", "Lkotlin/Function1;", "", "isEllipsized", "", "(Landroid/widget/TextView;)Ljava/lang/Boolean;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ViewExtensionsKt {
    public static final String textString(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        return textView.getText().toString();
    }

    public static final View.OnFocusChangeListener textFieldFocusReleaseListener(final Function1<? super TextView, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new View.OnFocusChangeListener() { // from class: com.cccis.cccone.app.ui.ViewExtensionsKt$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                ViewExtensionsKt.textFieldFocusReleaseListener$lambda$0(block, view, z);
            }
        };
    }

    static final void textFieldFocusReleaseListener$lambda$0(Function1 function1, View view, boolean z) {
        if (z) {
            return;
        }
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        function1.invoke((TextView) view);
    }

    public static final Boolean isEllipsized(TextView textView) {
        int lineCount;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Layout layout = textView.getLayout();
        if (layout == null || (lineCount = layout.getLineCount()) <= 0) {
            return null;
        }
        return Boolean.valueOf(layout.getEllipsisCount(lineCount - 1) > 0);
    }
}
