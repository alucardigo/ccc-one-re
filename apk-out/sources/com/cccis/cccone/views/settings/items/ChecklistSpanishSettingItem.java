package com.cccis.cccone.views.settings.items;

import android.content.Context;
import android.widget.CompoundButton;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.views.settings.items.base.BooleanSettingItem;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChecklistSpanishSettingItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0010\u001a\u00020\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/settings/items/ChecklistSpanishSettingItem;", "Lcom/cccis/cccone/views/settings/items/base/BooleanSettingItem;", "context", "Landroid/content/Context;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/AppViewModel;)V", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "init", "", "getSettingKey", "", "onCheckedChanged", "compoundButton", "Landroid/widget/CompoundButton;", "isChecked", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChecklistSpanishSettingItem extends BooleanSettingItem {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appViewModel;

    public final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    public final AppViewModel getAppViewModel() {
        return this.appViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ChecklistSpanishSettingItem(@ForActivity Context context, UserSettingsService userSettingsService, IAnalyticsService analyticsService, AppViewModel appViewModel) {
        super(context, userSettingsService, EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_CHECKLIST, "Display in Spanish when available");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.analyticsService = analyticsService;
        this.appViewModel = appViewModel;
    }

    @Override // com.cccis.cccone.views.settings.items.base.BooleanSettingItem
    protected void init() {
        super.init();
        getSwitchView().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.cccis.cccone.views.settings.items.ChecklistSpanishSettingItem$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ChecklistSpanishSettingItem.init$lambda$0(this.f$0, compoundButton, z);
            }
        });
    }

    static final void init$lambda$0(ChecklistSpanishSettingItem checklistSpanishSettingItem, CompoundButton sender, boolean z) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        checklistSpanishSettingItem.onCheckedChanged(sender, z);
    }

    @Override // com.cccis.cccone.views.settings.items.base.BooleanSettingItem
    protected String getSettingKey() {
        return SettingKeys.User.IsChecklistSpanishEnabled;
    }

    @Override // com.cccis.cccone.views.settings.items.base.BooleanSettingItem
    protected void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
        Intrinsics.checkNotNullParameter(compoundButton, "compoundButton");
        if (getSwitchView().isChecked()) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_SETTINGS, EventNames.EVENT_NAME_SPANISH_CHECKLIST_ENABLED, this.appViewModel.getCurrentUserType().description);
        }
        this.applicationSettingsService.setSetting(getSettingKey(), Boolean.valueOf(getSwitchView().isChecked()));
    }
}
