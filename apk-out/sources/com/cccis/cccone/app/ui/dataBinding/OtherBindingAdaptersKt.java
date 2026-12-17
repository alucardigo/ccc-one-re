package com.cccis.cccone.app.ui.dataBinding;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.databinding.BindingAdapter;
import com.cccis.framework.core.android.tools.ColorResCache;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OtherBindingAdapters.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001a\u001d\u0010\u000b\u001a\u00020\u0001*\u00020\f2\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"setProgressTintRes", "", "Landroid/widget/ProgressBar;", "progressTintRes", "", "(Landroid/widget/ProgressBar;Ljava/lang/Integer;)V", "setSelectedWhen", "Landroid/widget/Button;", "condition", "", "(Landroid/widget/Button;Ljava/lang/Boolean;)V", "bindBackgroundResource", "Landroid/view/ViewGroup;", "res", "(Landroid/view/ViewGroup;Ljava/lang/Integer;)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class OtherBindingAdaptersKt {
    @BindingAdapter({"progressTintRes"})
    public static final void setProgressTintRes(ProgressBar progressBar, Integer num) {
        Intrinsics.checkNotNullParameter(progressBar, "<this>");
        if (num != null) {
            int iIntValue = num.intValue();
            ColorResCache.Companion companion = ColorResCache.INSTANCE;
            Context context = progressBar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            progressBar.setProgressTintList(ColorStateList.valueOf(companion.getOrResolve(context, iIntValue)));
        }
    }

    @BindingAdapter({"isSelectedWhen"})
    public static final void setSelectedWhen(Button button, Boolean bool) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        button.setSelected(Intrinsics.areEqual((Object) bool, (Object) true));
    }

    @BindingAdapter({"backgroundResource"})
    public static final void bindBackgroundResource(ViewGroup viewGroup, Integer num) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (num != null) {
            viewGroup.setBackgroundResource(num.intValue());
        }
    }
}
