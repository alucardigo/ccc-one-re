package com.cccis.framework.ui.views.logs;

import android.content.res.Resources;
import com.cccis.framework.ui.drawable.TextDrawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: BadgeDrawable.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/cccis/framework/ui/views/logs/BadgeTextDrawable;", "Lcom/cccis/framework/ui/drawable/TextDrawable;", "res", "Landroid/content/res/Resources;", "text", "", "<init>", "(Landroid/content/res/Resources;Ljava/lang/CharSequence;)V", "getIntrinsicWidth", "", "getIntrinsicHeight", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BadgeTextDrawable extends TextDrawable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgeTextDrawable(Resources res, CharSequence text) {
        super(res, text);
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // com.cccis.framework.ui.drawable.TextDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) (getPaint().measureText(getText(), 0, getText().length()) + 10.0f);
    }

    @Override // com.cccis.framework.ui.drawable.TextDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return getIntrinsicWidth();
    }
}
