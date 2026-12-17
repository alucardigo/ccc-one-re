package com.cccis.cccone.services.jumpstart;

import com.cccis.cccone.constants.SettingKeys;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartServiceFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/services/jumpstart/JumpStartServiceFactory;", "", "settingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "mockJumpStartService", "Lcom/cccis/cccone/services/jumpstart/MockJumpStartService;", "jumpStartService", "Lcom/cccis/cccone/services/jumpstart/JumpStartService;", "<init>", "(Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;Lcom/cccis/cccone/services/jumpstart/MockJumpStartService;Lcom/cccis/cccone/services/jumpstart/JumpStartService;)V", "createInstance", "Lcom/cccis/cccone/services/jumpstart/IJumpStartService;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JumpStartServiceFactory {
    public static final int $stable = 8;
    private final JumpStartService jumpStartService;
    private final MockJumpStartService mockJumpStartService;
    private final ApplicationSettingsService settingsService;

    @Inject
    public JumpStartServiceFactory(ApplicationSettingsService settingsService, MockJumpStartService mockJumpStartService, JumpStartService jumpStartService) {
        Intrinsics.checkNotNullParameter(settingsService, "settingsService");
        Intrinsics.checkNotNullParameter(mockJumpStartService, "mockJumpStartService");
        Intrinsics.checkNotNullParameter(jumpStartService, "jumpStartService");
        this.settingsService = settingsService;
        this.mockJumpStartService = mockJumpStartService;
        this.jumpStartService = jumpStartService;
    }

    public final IJumpStartService createInstance() {
        if (((Boolean) this.settingsService.getSetting(SettingKeys.User.IsJumpStartMockDataEnabled, false)).booleanValue()) {
            return this.mockJumpStartService;
        }
        return this.jumpStartService;
    }
}
