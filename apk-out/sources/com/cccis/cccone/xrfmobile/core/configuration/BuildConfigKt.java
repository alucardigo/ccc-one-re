package com.cccis.cccone.xrfmobile.core.configuration;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0000\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"BuildConfig", "Lcom/cccis/cccone/xrfmobile/core/configuration/BuildConfigInfo;", "getBuildConfig", "()Lcom/cccis/cccone/xrfmobile/core/configuration/BuildConfigInfo;", "setBuildConfig", "(Lcom/cccis/cccone/xrfmobile/core/configuration/BuildConfigInfo;)V", "core"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BuildConfigKt {
    private static BuildConfigInfo BuildConfig = new BuildConfigInfo(false, false, false, false, null, 0, null, 127, null);

    public static final BuildConfigInfo getBuildConfig() {
        return BuildConfig;
    }

    public static final void setBuildConfig(BuildConfigInfo buildConfigInfo) {
        Intrinsics.checkNotNullParameter(buildConfigInfo, "<set-?>");
        BuildConfig = buildConfigInfo;
    }
}
