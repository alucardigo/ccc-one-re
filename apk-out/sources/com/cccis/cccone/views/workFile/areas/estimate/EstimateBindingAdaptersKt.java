package com.cccis.cccone.views.workFile.areas.estimate;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.BindingAdapter;
import com.cccis.cccone.R;
import com.cccis.framework.ui.databinding.BindingAdaptersKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EstimateBindingAdapters.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002\u001a%\u0010\u0010\u001a\u00020\r*\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0015\u001a\u001b\u0010\u0016\u001a\u00020\r*\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0017\"\u001e\u0010\u0000\u001a\u00020\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005\"\u001e\u0010\u0006\u001a\u00020\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0003\"\u0004\b\b\u0010\u0005\"\u001e\u0010\t\u001a\u00020\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0003\"\u0004\b\u000b\u0010\u0005¨\u0006\u0018"}, d2 = {"colorWhite", "", "getColorWhite", "()I", "setColorWhite", "(I)V", "colorBlack", "getColorBlack", "setColorBlack", "colorMidGrey", "getColorMidGrey", "setColorMidGrey", "initializeColors", "", "ctx", "Landroid/content/Context;", "configureSupplementNumber", "Landroid/widget/TextView;", "isLatestSupplement", "", "isVisibleWhen_orInvisible", "(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "configureEstimateHeader", "(Landroid/widget/TextView;Ljava/lang/Boolean;)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EstimateBindingAdaptersKt {
    private static int colorBlack = -1;
    private static int colorMidGrey = -1;
    private static int colorWhite = -1;

    public static final int getColorWhite() {
        return colorWhite;
    }

    public static final void setColorWhite(int i) {
        colorWhite = i;
    }

    public static final int getColorBlack() {
        return colorBlack;
    }

    public static final void setColorBlack(int i) {
        colorBlack = i;
    }

    public static final int getColorMidGrey() {
        return colorMidGrey;
    }

    public static final void setColorMidGrey(int i) {
        colorMidGrey = i;
    }

    private static final void initializeColors(Context context) {
        if (colorWhite == -1) {
            colorWhite = ContextCompat.getColor(context, R.color.white);
            colorMidGrey = ContextCompat.getColor(context, R.color.midGrey);
            colorBlack = ContextCompat.getColor(context, android.R.color.black);
        }
    }

    @BindingAdapter({"isLatestSupplement", "isVisibleWhen_orInvisible"})
    public static final void configureSupplementNumber(TextView textView, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        boolean zAreEqual = Intrinsics.areEqual((Object) bool2, (Object) true);
        boolean zAreEqual2 = Intrinsics.areEqual((Object) bool, (Object) true);
        BindingAdaptersKt.setVisibleWhenOrInvisible(textView, Boolean.valueOf(zAreEqual));
        if (zAreEqual && zAreEqual2) {
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            initializeColors(context);
            textView.setBackgroundColor(colorMidGrey);
            textView.setTextColor(colorWhite);
            return;
        }
        textView.setBackgroundResource(com.cccis.framework.ui.R.drawable.supplement_number_background);
        textView.setTextColor(colorMidGrey);
    }

    @BindingAdapter({"configureEstimateHeader"})
    public static final void configureEstimateHeader(TextView textView, Boolean bool) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        initializeColors(context);
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            textView.setTextColor(colorMidGrey);
            textView.setTypeface(null, 1);
        } else {
            textView.setTextColor(colorBlack);
            textView.setTypeface(null, 0);
        }
    }
}
