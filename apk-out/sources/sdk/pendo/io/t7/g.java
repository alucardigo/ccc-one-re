package sdk.pendo.io.t7;

import android.os.Build;
import external.sdk.pendo.io.gson.Gson;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import sdk.pendo.io.Pendo;
import sdk.pendo.io.l7.x;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0006\"\u001b\u0010\u0005\u001a\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"", "a", "Lkotlin/Lazy;", "b", "()Ljava/lang/String;", "userAgent", "pendoIO_release"}, k = 2, mv = {1, 9, 0})
public final class g {
    private static final Lazy a = LazyKt.lazy(a.a);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "kotlin.jvm.PlatformType", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function0<String> {
        public static final a a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            Gson gson = new Gson();
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.put("manufacturer", Build.MANUFACTURER);
            mapCreateMapBuilder.put("model", Build.MODEL);
            mapCreateMapBuilder.put("os", "Android");
            mapCreateMapBuilder.put("osVersion", String.valueOf(Build.VERSION.SDK_INT));
            mapCreateMapBuilder.put("brand", Build.BRAND);
            mapCreateMapBuilder.put("board", Build.BOARD);
            x xVar = x.a;
            mapCreateMapBuilder.put("sdkVersion", xVar.a());
            mapCreateMapBuilder.put("type", sdk.pendo.io.a6.b.INSTANCE.a().e());
            mapCreateMapBuilder.put(Pendo.PendoOptions.FRAMEWORK, xVar.c().toString());
            if (xVar.d() != null) {
                mapCreateMapBuilder.put(Pendo.PendoOptions.FRAMEWORK_TYPE, String.valueOf(xVar.d()));
            }
            if (xVar.e() != null) {
                mapCreateMapBuilder.put(Pendo.PendoOptions.FRAMEWORK_VERSION, xVar.e());
            }
            if (xVar.g() != null) {
                mapCreateMapBuilder.put(Pendo.PendoOptions.PLUGIN_VERSION, xVar.g());
            }
            return gson.a(MapsKt.build(mapCreateMapBuilder));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b() {
        Object value = a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }
}
