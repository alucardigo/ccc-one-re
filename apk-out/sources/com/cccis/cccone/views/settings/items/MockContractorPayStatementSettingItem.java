package com.cccis.cccone.views.settings.items;

import android.content.Context;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.views.settings.items.base.BooleanSettingItem;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MockContractorPayStatementSettingItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0014¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/settings/items/MockContractorPayStatementSettingItem;", "Lcom/cccis/cccone/views/settings/items/base/BooleanSettingItem;", "context", "Landroid/content/Context;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "getSettingKey", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MockContractorPayStatementSettingItem extends BooleanSettingItem {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MockContractorPayStatementSettingItem(@ForActivity Context context, UserSettingsService userSettingsService) {
        super(context, userSettingsService, "Use Contractor PayStatements Mock Data", "Disabled will use live contractor Pay Statements.");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
    }

    @Override // com.cccis.cccone.views.settings.items.base.BooleanSettingItem
    protected String getSettingKey() {
        return SettingKeys.User.UseMockContractorPayStatements;
    }
}
