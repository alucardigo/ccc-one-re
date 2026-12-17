package com.cccis.cccone.services.jumpstart;

import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.p002domainobjects.jumpstart.JumpStartSettings;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.squareup.otto.Bus;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartSettingsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u001a\u0010\u001d\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u0012H\u0002J\u001c\u0010 \u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u000eH\u0002R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u0019\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010¨\u0006!"}, d2 = {"Lcom/cccis/cccone/services/jumpstart/JumpStartSettingsService;", "", "settings", "", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartSettings;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "<init>", "(Ljava/util/List;Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "getSettings", "()Ljava/util/List;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "displayOperationPredictions", "", "getDisplayOperationPredictions", "()Z", "predictionThreshold", "", "getPredictionThreshold", "()D", "displayRepairHourPredictions", "getDisplayRepairHourPredictions", "autoApplyRepairHourPredictions", "getAutoApplyRepairHourPredictions", "showDebugInfo", "getShowDebugInfo", "getDebugDisplayText", "", "toDouble", "value", Bus.DEFAULT_IDENTIFIER, "toBool", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JumpStartSettingsService {
    public static final int $stable = 8;
    private final boolean autoApplyRepairHourPredictions;
    private final boolean displayOperationPredictions;
    private final boolean displayRepairHourPredictions;
    private final List<JumpStartSettings> settings;
    private final UserSettingsService userSettingsService;

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    public JumpStartSettingsService(List<JumpStartSettings> list, UserSettingsService userSettingsService) {
        String value;
        String value2;
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        this.settings = list;
        this.userSettingsService = userSettingsService;
        String value3 = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it.next();
            } while (!Intrinsics.areEqual(((JumpStartSettings) next3).getKey(), "DisplayOperationPredictions"));
            JumpStartSettings jumpStartSettings = (JumpStartSettings) next3;
            if (jumpStartSettings != null) {
                value = jumpStartSettings.getValue();
            } else {
                value = null;
            }
        } else {
            value = null;
        }
        this.displayOperationPredictions = toBool(value, true);
        List<JumpStartSettings> list2 = this.settings;
        if (list2 != null) {
            Iterator<T> it2 = list2.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((JumpStartSettings) next2).getKey(), "DisplayRepairHourPredictions"));
            JumpStartSettings jumpStartSettings2 = (JumpStartSettings) next2;
            if (jumpStartSettings2 != null) {
                value2 = jumpStartSettings2.getValue();
            } else {
                value2 = null;
            }
        } else {
            value2 = null;
        }
        this.displayRepairHourPredictions = toBool(value2, false);
        List<JumpStartSettings> list3 = this.settings;
        if (list3 != null) {
            Iterator<T> it3 = list3.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!Intrinsics.areEqual(((JumpStartSettings) next).getKey(), "AutoApplyRepairHourPredictions"));
            JumpStartSettings jumpStartSettings3 = (JumpStartSettings) next;
            if (jumpStartSettings3 != null) {
                value3 = jumpStartSettings3.getValue();
            }
        }
        this.autoApplyRepairHourPredictions = toBool(value3, false);
    }

    public /* synthetic */ JumpStartSettingsService(List list, UserSettingsService userSettingsService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, userSettingsService);
    }

    public final List<JumpStartSettings> getSettings() {
        return this.settings;
    }

    public final UserSettingsService getUserSettingsService() {
        return this.userSettingsService;
    }

    public final boolean getDisplayOperationPredictions() {
        return this.displayOperationPredictions;
    }

    public final double getPredictionThreshold() {
        Object next;
        List<JumpStartSettings> list = this.settings;
        String value = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((JumpStartSettings) next).getKey(), "PredictionThreshold"));
            JumpStartSettings jumpStartSettings = (JumpStartSettings) next;
            if (jumpStartSettings != null) {
                value = jumpStartSettings.getValue();
            }
        }
        double d = toDouble(value, 0.0d);
        return d >= 1.0d ? d / 100.0d : d;
    }

    public final boolean getDisplayRepairHourPredictions() {
        return this.displayRepairHourPredictions;
    }

    public final boolean getAutoApplyRepairHourPredictions() {
        return this.autoApplyRepairHourPredictions;
    }

    public final boolean getShowDebugInfo() {
        Object setting = this.userSettingsService.getSetting(SettingKeys.User.IsJumpStartDebugDataEnabled, false);
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        return ((Boolean) setting).booleanValue();
    }

    public final String getDebugDisplayText() {
        return "DisplayOperationPredictions:\n" + this.displayOperationPredictions + "\n\nDisplayRepairHourPredictions:\n" + this.displayRepairHourPredictions + "\n\nAutoApplyRepairHourPredictions:\n" + this.autoApplyRepairHourPredictions + "\n\nPredictionThreshold:\n" + getPredictionThreshold();
    }

    private final double toDouble(String value, double d) {
        return value == null ? d : Double.parseDouble(value);
    }

    static /* synthetic */ boolean toBool$default(JumpStartSettingsService jumpStartSettingsService, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return jumpStartSettingsService.toBool(str, z);
    }

    private final boolean toBool(String value, boolean z) {
        return value == null ? z : Boolean.parseBoolean(value);
    }
}
