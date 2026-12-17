package sdk.pendo.io.x6;

import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.Pendo;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.sdk.flutter.FlutterScreenManager;
import sdk.pendo.io.sdk.flutter.IFlutterBridge;
import sdk.pendo.io.sdk.react.IReactNativeBridge;
import sdk.pendo.io.sdk.react.PlatformStateManager;
import sdk.pendo.io.sdk.react.ReactNativeScreenManager;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lsdk/pendo/io/x6/k;", "", "Lsdk/pendo/io/sdk/react/PlatformStateManager;", "platformStateManager", "Lsdk/pendo/io/Pendo$PendoOptions;", "pendoOptions", "Lsdk/pendo/io/x6/d;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class k {
    public static final k a = new k();

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Pendo.PendoOptions.Framework.values().length];
            try {
                iArr[Pendo.PendoOptions.Framework.NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Pendo.PendoOptions.Framework.KMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Pendo.PendoOptions.Framework.FLUTTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Pendo.PendoOptions.Framework.XAMARIN_FORMS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Pendo.PendoOptions.Framework.MAUI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Pendo.PendoOptions.Framework.REACT_NATIVE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    private k() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.DefaultConstructorMarker, sdk.pendo.io.w7.n] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r5v0, types: [sdk.pendo.io.sdk.flutter.IFlutterBridge] */
    public final d a(PlatformStateManager platformStateManager, Pendo.PendoOptions pendoOptions) {
        Intrinsics.checkNotNullParameter(platformStateManager, "platformStateManager");
        Intrinsics.checkNotNullParameter(pendoOptions, "pendoOptions");
        PendoLogger.i("ScreenManagerFactory getScreenManagerByFramework -> framework: " + platformStateManager.getFramework(), new Object[0]);
        if (platformStateManager.isTrackEventSolutionOnly()) {
            return new m();
        }
        int i = 2;
        ?? r1 = 0;
        IReactNativeBridge iReactNativeBridge = null;
        if (platformStateManager.isJetpackComposeApp()) {
            return new sdk.pendo.io.v6.e(pendoOptions, r1, i, r1);
        }
        switch (a.a[platformStateManager.getFramework().ordinal()]) {
            case 1:
            case 2:
                return new e(pendoOptions, r1, i, r1);
            case 3:
                Map<String, Object> additionalOptions = pendoOptions.getAdditionalOptions();
                if (additionalOptions != null) {
                    Object obj = additionalOptions.get(Pendo.PendoOptions.FLUTTER_BRIDGE);
                    r1 = (IFlutterBridge) (obj instanceof IFlutterBridge ? obj : null);
                }
                return new FlutterScreenManager(pendoOptions, r1, null, 4, null);
            case 4:
            case 5:
                return new sdk.pendo.io.y6.a(pendoOptions, r1, i, r1);
            case 6:
                Map<String, Object> additionalOptions2 = pendoOptions.getAdditionalOptions();
                if (additionalOptions2 != null) {
                    Object obj2 = additionalOptions2.get(Pendo.PendoOptions.REACT_NATIVE_BRIDGE);
                    iReactNativeBridge = (IReactNativeBridge) (obj2 instanceof IReactNativeBridge ? obj2 : null);
                }
                return new ReactNativeScreenManager(pendoOptions, iReactNativeBridge, null, 4, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
