package sdk.pendo.io.t7;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import sdk.pendo.io.e2.c0;
import sdk.pendo.io.l7.p;
import sdk.pendo.io.n4.o;
import sdk.pendo.io.n4.t;
import sdk.pendo.io.n4.x;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J;\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lsdk/pendo/io/t7/d;", "", "Lsdk/pendo/io/e2/c0;", "body", "", "sdkVersion", "currentTime", "Lsdk/pendo/io/t7/e;", "compression", "", "b", "(Lsdk/pendo/io/e2/c0;Ljava/lang/String;Ljava/lang/String;Lsdk/pendo/io/t7/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsdk/pendo/io/l7/p;", "a", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public interface d {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ Object a(d dVar, c0 c0Var, String str, String str2, e eVar, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRecordingConfigurations");
            }
            if ((i & 4) != 0) {
                str2 = String.valueOf(System.currentTimeMillis());
            }
            String str3 = str2;
            if ((i & 8) != 0) {
                eVar = e.GZIP;
            }
            return dVar.a(c0Var, str, str3, eVar, continuation);
        }

        public static /* synthetic */ Object b(d dVar, c0 c0Var, String str, String str2, e eVar, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendRecordingData");
            }
            if ((i & 4) != 0) {
                str2 = String.valueOf(System.currentTimeMillis());
            }
            String str3 = str2;
            if ((i & 8) != 0) {
                eVar = e.DEFLATE;
            }
            return dVar.b(c0Var, str, str3, eVar, continuation);
        }
    }

    @o("/data/mobile/recordingconf")
    Object a(@sdk.pendo.io.n4.a c0 c0Var, @t("v") String str, @t("ct") String str2, @x e eVar, Continuation<? super p> continuation);

    @o("/data/mobile/rec")
    Object b(@sdk.pendo.io.n4.a c0 c0Var, @t("v") String str, @t("ct") String str2, @x e eVar, Continuation<? super Unit> continuation);
}
