package com.cccis.cccone.services.analytics;

import com.google.android.gms.analytics.HitBuilders;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IAnalyticsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0007JA\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/services/analytics/HitBuilderFactory;", "", "<init>", "()V", "createTimingEvent", "", "", "category", "intervalMs", "", "name", "label", "createInstance", "action", "value", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Ljava/util/Map;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HitBuilderFactory {
    public static final int $stable = 0;
    public static final HitBuilderFactory INSTANCE = new HitBuilderFactory();

    private HitBuilderFactory() {
    }

    @JvmStatic
    public static final Map<String, String> createTimingEvent(String category, long intervalMs, String name, String label) {
        Map<String, String> mapBuild = new HitBuilders.TimingBuilder().setCategory(category).setLabel(label).setVariable(name).setValue(intervalMs).build();
        Intrinsics.checkNotNullExpressionValue(mapBuild, "build(...)");
        return mapBuild;
    }

    @JvmStatic
    public static final Map<String, String> createInstance(String category, String action, String label, Long value) {
        if (value != null) {
            Map<String, String> mapBuild = new HitBuilders.EventBuilder().setCategory(category).setAction(action).setLabel(label).setValue(value.longValue()).build();
            Intrinsics.checkNotNull(mapBuild);
            return mapBuild;
        }
        Map<String, String> mapBuild2 = new HitBuilders.EventBuilder().setCategory(category).setAction(action).setLabel(label).build();
        Intrinsics.checkNotNullExpressionValue(mapBuild2, "build(...)");
        return mapBuild2;
    }
}
