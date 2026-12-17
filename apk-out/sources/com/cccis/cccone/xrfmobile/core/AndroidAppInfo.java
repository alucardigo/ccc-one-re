package com.cccis.cccone.xrfmobile.core;

import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalDateTimeKt;
import kotlinx.datetime.format.DateTimeFormatBuilder;
import kotlinx.datetime.format.UnicodeKt;

/* JADX INFO: compiled from: ApplicationInfo.android.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u0005H\u0002R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/AndroidAppInfo;", "Lcom/cccis/cccone/xrfmobile/core/IApplicationInfo;", "<init>", "()V", "buildNumber", "", "getBuildNumber", "()Ljava/lang/String;", RemoteConfigConstants.RequestFieldKey.APP_VERSION, "getAppVersion", "getBuildTimeStamp", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidAppInfo implements IApplicationInfo {
    @Override // com.cccis.cccone.xrfmobile.core.IApplicationInfo
    public String getBuildNumber() {
        if (BuildConfigKt.getBuildConfig().isDebug()) {
            String strSubstring = BuildConfigKt.getBuildConfig().getVersionName().substring(0, StringsKt.lastIndexOf$default((CharSequence) BuildConfigKt.getBuildConfig().getVersionName(), "(", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return "v" + strSubstring + " (" + getBuildTimeStamp() + "." + BuildConfigKt.getBuildConfig().getVersionCode() + ")";
        }
        if (BuildConfigKt.getBuildConfig().isRelease()) {
            return "v" + BuildConfigKt.getBuildConfig().getVersionName();
        }
        return "";
    }

    @Override // com.cccis.cccone.xrfmobile.core.IApplicationInfo
    public String getAppVersion() {
        return BuildConfigKt.getBuildConfig().getVersionName();
    }

    private final String getBuildTimeStamp() {
        return LocalDateTimeKt.format(DateTime_ExtKt.now(LocalDateTime.INSTANCE), LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.xrfmobile.core.AndroidAppInfo$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidAppInfo.getBuildTimeStamp$lambda$0((DateTimeFormatBuilder.WithDateTime) obj);
            }
        }));
    }

    static final Unit getBuildTimeStamp$lambda$0(DateTimeFormatBuilder.WithDateTime Format) {
        Intrinsics.checkNotNullParameter(Format, "$this$Format");
        UnicodeKt.byUnicodePattern(Format, "uuuuMMdd");
        return Unit.INSTANCE;
    }
}
