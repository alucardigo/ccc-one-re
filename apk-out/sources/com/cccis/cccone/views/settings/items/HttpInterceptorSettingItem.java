package com.cccis.cccone.views.settings.items;

import android.content.Context;
import android.widget.CompoundButton;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.views.settings.items.base.BooleanSettingItem;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpInterceptorSettingItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nH\u0014R(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/settings/items/HttpInterceptorSettingItem;", "Lcom/cccis/cccone/views/settings/items/base/BooleanSettingItem;", "context", "Landroid/content/Context;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "onChecked", "Lkotlin/Function1;", "", "", "getOnChecked", "()Lkotlin/jvm/functions/Function1;", "setOnChecked", "(Lkotlin/jvm/functions/Function1;)V", "getSettingKey", "", "onCheckedChanged", "compoundButton", "Landroid/widget/CompoundButton;", "isChecked", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HttpInterceptorSettingItem extends BooleanSettingItem {
    public static final int $stable = 8;
    private Function1<? super Boolean, Unit> onChecked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public HttpInterceptorSettingItem(@ForActivity Context context, UserSettingsService userSettingsService) {
        super(context, userSettingsService, "Enable Http Interceptor", "Enable Http proxy interceptor");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
    }

    public final Function1<Boolean, Unit> getOnChecked() {
        return this.onChecked;
    }

    public final void setOnChecked(Function1<? super Boolean, Unit> function1) {
        this.onChecked = function1;
    }

    @Override // com.cccis.cccone.views.settings.items.base.BooleanSettingItem
    protected String getSettingKey() {
        return SettingKeys.User.IsHttpInterceptorEnabled;
    }

    @Override // com.cccis.cccone.views.settings.items.base.BooleanSettingItem
    protected void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
        Intrinsics.checkNotNullParameter(compoundButton, "compoundButton");
        Function1<? super Boolean, Unit> function1 = this.onChecked;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(compoundButton.isChecked()));
        }
        super.onCheckedChanged(compoundButton, isChecked);
    }
}
