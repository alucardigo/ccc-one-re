package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import kotlin.time.DurationKt;
import kotlinx.datetime.internal.DateCalculationsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
class DefaultSettingsJsonTransform implements SettingsJsonTransform {
    DefaultSettingsJsonTransform() {
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public Settings buildFromJson(CurrentTimeProvider currentTimeProvider, JSONObject jSONObject) {
        return defaultSettings(currentTimeProvider);
    }

    static Settings defaultSettings(CurrentTimeProvider currentTimeProvider) {
        return new Settings(currentTimeProvider.getCurrentTimeMillis() + DurationKt.MILLIS_IN_HOUR, new Settings.SessionData(8, 4), new Settings.FeatureFlagData(true, false, false), 0, DateCalculationsKt.SECONDS_PER_HOUR, 10.0d, 1.2d, 60);
    }
}
