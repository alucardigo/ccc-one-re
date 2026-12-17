package com.cccis.framework.core.android.tools;

import android.app.Application;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Resolvers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\n\u001a\u00020\tH\u0016J+\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\n\u001a\u00020\t2\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H\u0016¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0001\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u0016\u001a\u00020\t2\b\b\u0001\u0010\u0017\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/cccis/framework/core/android/tools/AndroidResourceResolver;", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "app", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "getApp", "()Landroid/app/Application;", "getInteger", "", "id", "getColor", "getColorStateList", "Landroid/content/res/ColorStateList;", "getString", "", "formatArgs", "", "", "(I[Ljava/lang/Object;)Ljava/lang/String;", "getDrawable", "Landroid/graphics/drawable/Drawable;", "getDimensionPixelSize", "res", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidResourceResolver implements ResourceResolver {
    private final Application app;

    public AndroidResourceResolver(Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        this.app = app;
    }

    public final Application getApp() {
        return this.app;
    }

    @Override // com.cccis.framework.core.android.tools.ResourceResolver
    public int getInteger(int id) {
        return this.app.getResources().getInteger(id);
    }

    @Override // com.cccis.framework.core.android.tools.ResourceResolver
    public int getColor(int id) {
        return ColorResCache.INSTANCE.getOrResolve(this.app, id);
    }

    @Override // com.cccis.framework.core.android.tools.ResourceResolver
    public ColorStateList getColorStateList(int id) {
        return ColorResCache.INSTANCE.getColorStateList(this.app, id);
    }

    @Override // com.cccis.framework.core.android.tools.ResourceResolver
    public String getString(int id) {
        String string = this.app.getResources().getString(id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.cccis.framework.core.android.tools.ResourceResolver
    public String getString(int id, Object... formatArgs) {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        String string = this.app.getResources().getString(id, Arrays.copyOf(formatArgs, formatArgs.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.cccis.framework.core.android.tools.ResourceResolver
    public Drawable getDrawable(int id) {
        return ContextCompat.getDrawable(this.app, id);
    }

    @Override // com.cccis.framework.core.android.tools.ResourceResolver
    public int getDimensionPixelSize(int res) {
        return this.app.getResources().getDimensionPixelSize(res);
    }
}
