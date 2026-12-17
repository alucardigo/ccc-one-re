package com.cccis.framework.ui.views.logs;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.core.content.res.ResourcesCompat;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.drawable.TextDrawable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BadgeDrawable.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/framework/ui/views/logs/BadgeDrawable;", "Landroid/graphics/drawable/LayerDrawable;", "res", "Landroid/content/res/Resources;", "text", "", "textDrawable", "Lcom/cccis/framework/ui/drawable/TextDrawable;", "<init>", "(Landroid/content/res/Resources;Ljava/lang/String;Lcom/cccis/framework/ui/drawable/TextDrawable;)V", "setText", "", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BadgeDrawable extends LayerDrawable {
    private final TextDrawable textDrawable;

    public /* synthetic */ BadgeDrawable(Resources resources, String str, BadgeTextDrawable badgeTextDrawable, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(resources, str, (i & 4) != 0 ? new BadgeTextDrawable(resources, str) : badgeTextDrawable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgeDrawable(Resources res, String text, TextDrawable textDrawable) {
        super(new Drawable[]{ResourcesCompat.getDrawable(res, R.drawable.badge_background, null), textDrawable});
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textDrawable, "textDrawable");
        this.textDrawable = textDrawable;
        textDrawable.setTextSize(10.0f);
        textDrawable.setTextColor(-1);
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.textDrawable.setText(text);
    }
}
