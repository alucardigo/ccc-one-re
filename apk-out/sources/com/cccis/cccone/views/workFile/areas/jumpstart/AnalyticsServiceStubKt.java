package com.cccis.cccone.views.workFile.areas.jumpstart;

import android.app.Activity;
import com.cccis.framework.core.android.objectModel.ChangeResult;
import com.cccis.framework.core.common.analytics.AnalyticsEvent;
import com.cccis.framework.core.common.analytics.AnalyticsValueEvent;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnalyticsServiceStub.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"AnalyticsServiceStub", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalyticsServiceStub", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AnalyticsServiceStubKt {
    private static final IAnalyticsService AnalyticsServiceStub = new IAnalyticsService() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.AnalyticsServiceStubKt$AnalyticsServiceStub$1
        @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
        public /* bridge */ /* synthetic */ IPerfTrace newPerfTrace(String str, String str2, String str3) {
            return (IPerfTrace) m11314newPerfTrace(str, str2, str3);
        }

        @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
        /* JADX INFO: renamed from: trackOnResult, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ void mo11320trackOnResult(ChangeResult changeResult, AnalyticsEvent analyticsEvent) {
            trackOnResult((ChangeResult<?>) changeResult, analyticsEvent);
        }

        /* JADX INFO: renamed from: newPerfTrace, reason: collision with other method in class */
        public Void m11314newPerfTrace(String traceName, String category, String label) {
            Intrinsics.checkNotNullParameter(traceName, "traceName");
            Intrinsics.checkNotNullParameter(category, "category");
            throw new NotImplementedError(null, 1, null);
        }

        @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
        /* JADX INFO: renamed from: track, reason: merged with bridge method [inline-methods] */
        public Void mo11315track(AnalyticsEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            throw new NotImplementedError(null, 1, null);
        }

        @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
        /* JADX INFO: renamed from: track, reason: merged with bridge method [inline-methods] */
        public Void mo11316track(AnalyticsValueEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            throw new NotImplementedError(null, 1, null);
        }

        @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
        /* JADX INFO: renamed from: trackEvent, reason: merged with bridge method [inline-methods] */
        public Void mo11317trackEvent(String category, String action, String label) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(action, "action");
            throw new NotImplementedError(null, 1, null);
        }

        @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
        /* JADX INFO: renamed from: trackEvent, reason: merged with bridge method [inline-methods] */
        public Void mo11318trackEvent(String category, String action, String label, Long value) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(action, "action");
            throw new NotImplementedError(null, 1, null);
        }

        @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
        /* JADX INFO: renamed from: trackEvent, reason: merged with bridge method [inline-methods] */
        public Void mo11319trackEvent(String category, String action, String label, String data) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(action, "action");
            throw new NotImplementedError(null, 1, null);
        }

        public Void trackOnResult(ChangeResult<?> result, AnalyticsEvent event) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(event, "event");
            throw new NotImplementedError(null, 1, null);
        }

        @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
        /* JADX INFO: renamed from: trackPerfTrace, reason: merged with bridge method [inline-methods] */
        public Void mo11321trackPerfTrace(IPerfTrace trace) {
            Intrinsics.checkNotNullParameter(trace, "trace");
            throw new NotImplementedError(null, 1, null);
        }

        @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
        /* JADX INFO: renamed from: trackScreen, reason: merged with bridge method [inline-methods] */
        public Void mo11322trackScreen(String screenName, Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            throw new NotImplementedError(null, 1, null);
        }

        @Override // com.cccis.framework.core.common.analytics.IAnalyticsService
        /* JADX INFO: renamed from: trackTiming, reason: merged with bridge method [inline-methods] */
        public Void mo11323trackTiming(String category, long intervalMs, String name, String label) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(name, "name");
            throw new NotImplementedError(null, 1, null);
        }
    };

    public static final IAnalyticsService getAnalyticsServiceStub() {
        return AnalyticsServiceStub;
    }
}
