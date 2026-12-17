package com.cccis.cccone.app.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.cccis.framework.ui.AdjustableTabLayout;
import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdjustableTabLayoutContainer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/app/ui/AdjustableTabLayoutContainer;", "Lcom/cccis/cccone/app/ui/TabLayoutContainer;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isReconfigureToFixedNeeded", "", "getAdjustableTabLayout", "Lcom/cccis/framework/ui/AdjustableTabLayout;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AdjustableTabLayoutContainer extends TabLayoutContainer {
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdjustableTabLayoutContainer(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdjustableTabLayoutContainer(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustableTabLayoutContainer(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public /* synthetic */ AdjustableTabLayoutContainer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final boolean isReconfigureToFixedNeeded() {
        return getAdjustableTabLayout().isReconfigureNeeded();
    }

    public final AdjustableTabLayout getAdjustableTabLayout() {
        TabLayout tabLayout = getTabLayout();
        Intrinsics.checkNotNull(tabLayout, "null cannot be cast to non-null type com.cccis.framework.ui.AdjustableTabLayout");
        return (AdjustableTabLayout) tabLayout;
    }
}
