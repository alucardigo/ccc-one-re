package sdk.pendo.io.utilities;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.os.Build;
import android.util.Base64;
import android.view.Display;
import android.view.WindowManager;
import androidx.core.content.pm.PackageInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.w7.w0;
import sdk.pendo.io.w7.x0;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b5\u0010'J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007J\u0006\u0010\u000b\u001a\u00020\u0006J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0010R\u0018\u0010\"\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b&\u0010'\u001a\u0004\b\u001e\u0010%R\u001a\u0010+\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b*\u0010'\u001a\u0004\b\u0012\u0010)R\u001c\u0010-\u001a\u0004\u0018\u00010\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b,\u0010'\u001a\u0004\b\u0015\u0010%R\u001a\u00100\u001a\u00020\u001a8FX\u0087\u0004¢\u0006\f\u0012\u0004\b/\u0010'\u001a\u0004\b \u0010.R\u001a\u00102\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b1\u0010'\u001a\u0004\b\u0018\u0010)R\u001a\u00104\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b3\u0010'\u001a\u0004\b\u001b\u0010)¨\u00066"}, d2 = {"Lsdk/pendo/io/utilities/AndroidUtils;", "", "", "permission", "", "b", "", "i", "()Ljava/lang/Integer;", "Landroid/app/Activity;", "activity", "a", "string", "Landroid/content/Context;", "context", "Landroid/app/Application;", "Ljava/lang/String;", "OS_VERSION", "c", "Ljava/lang/Object;", "LOCK", "d", "I", "sAppVersionCode", "e", "sAppVersionName", "Landroid/graphics/Point;", "f", "Landroid/graphics/Point;", "mScreenSize", "g", "sDeviceId", "h", "Landroid/content/Context;", "sContext", "Z", "isGeneratedDeviceIdAfterAppInstall", "()Ljava/lang/String;", "getDeviceId$annotations", "()V", "deviceId", "()I", "getAppVersionCode$annotations", "appVersionCode", "getAppVersionName$annotations", "appVersionName", "()Landroid/graphics/Point;", "getScreenSize$annotations", "screenSize", "getApplicationMinSDK$annotations", "applicationMinSDK", "getApplicationTargetSDK$annotations", "applicationTargetSDK", "<init>", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class AndroidUtils {
    public static final AndroidUtils a = new AndroidUtils();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final String OS_VERSION;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Object LOCK;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static int sAppVersionCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static String sAppVersionName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static Point mScreenSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static String sDeviceId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static Context sContext;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static boolean isGeneratedDeviceIdAfterAppInstall;

    static {
        String str = Build.VERSION.RELEASE;
        if (str == null) {
            str = "";
        }
        OS_VERSION = str;
        LOCK = new Object();
        sAppVersionCode = -1;
    }

    private AndroidUtils() {
    }

    public static final int c() {
        int iA;
        int i = sAppVersionCode;
        if (i != -1) {
            return i;
        }
        synchronized (LOCK) {
            iA = sAppVersionCode;
            if (iA == -1) {
                iA = a.a();
                sAppVersionCode = iA;
            }
            Unit unit = Unit.INSTANCE;
        }
        return iA;
    }

    public static final String d() {
        if (sAppVersionName == null) {
            sAppVersionName = a.b();
        }
        return sAppVersionName;
    }

    public static final int e() {
        Context context = sContext;
        if (context != null) {
            return context.getApplicationContext().getApplicationInfo().minSdkVersion;
        }
        return -1;
    }

    public static final int f() {
        Context context = sContext;
        if (context != null) {
            return context.getApplicationContext().getApplicationInfo().targetSdkVersion;
        }
        return -1;
    }

    public static final String g() {
        try {
            if (sDeviceId == null) {
                String strA = w0.a("deviceId", (String) null);
                sDeviceId = strA;
                if (strA == null) {
                    isGeneratedDeviceIdAfterAppInstall = true;
                    String string = UUID.randomUUID().toString();
                    sDeviceId = string;
                    w0.b("deviceId", string);
                }
            }
            return sDeviceId;
        } catch (Exception e) {
            PendoLogger.e(e, "AndroidUtils deviceId " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    public static final Point h() {
        Point point = mScreenSize;
        if (point != null) {
            return point;
        }
        Point point2 = new Point();
        Context context = sContext;
        WindowManager windowManager = (WindowManager) (context != null ? context.getSystemService("window") : null);
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Intrinsics.checkNotNullExpressionValue(defaultDisplay, "getDefaultDisplay(...)");
            defaultDisplay.getSize(point2);
        }
        mScreenSize = point2;
        return point2;
    }

    @JvmStatic
    public static final Integer i() {
        Integer numValueOf = Integer.valueOf(-(TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 60000));
        int iIntValue = numValueOf.intValue();
        if (-840 > iIntValue || iIntValue >= 721) {
            return null;
        }
        return numValueOf;
    }

    public final int a() {
        try {
            Context context = sContext;
            if (context == null) {
                return -1;
            }
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = packageManager != null ? packageManager.getPackageInfo(context.getPackageName(), 0) : null;
            if (packageInfo == null) {
                return -1;
            }
            return (int) PackageInfoCompat.getLongVersionCode(packageInfo);
        } catch (PackageManager.NameNotFoundException e) {
            PendoLogger.i(e, "AndroidUtils deviceId " + e.getMessage(), new Object[0]);
            return -1;
        }
    }

    public final String b() {
        String str;
        try {
            Context context = sContext;
            if (context != null) {
                PackageManager packageManager = context.getPackageManager();
                PackageInfo packageInfo = packageManager != null ? packageManager.getPackageInfo(context.getPackageName(), 0) : null;
                if (packageInfo != null && !x0.a(packageInfo.versionName) && (str = packageInfo.versionName) != null) {
                    int length = str.length() - 1;
                    int i = 0;
                    boolean z = false;
                    while (i <= length) {
                        boolean z2 = Intrinsics.compare((int) str.charAt(!z ? i : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            }
                            length--;
                        } else if (z2) {
                            i++;
                        } else {
                            z = true;
                        }
                    }
                    return str.subSequence(i, length + 1).toString();
                }
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            PendoLogger.i(e, "computeAppVersionName -> Name not found " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    @JvmStatic
    public static final String a(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        Charset charsetForName = Charset.forName(StandardCharsets.UTF_8.name());
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        byte[] bytes = string.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.encodeToString(bytes, 10);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    @JvmStatic
    public static final boolean b(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Context context = sContext;
        return context != null && context.checkCallingOrSelfPermission(permission) == 0;
    }

    @JvmStatic
    public static final Application a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            sContext = context.getApplicationContext();
            if (context.getApplicationContext() instanceof Application) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                return (Application) applicationContext;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @JvmStatic
    public static final String a(Activity activity) {
        if (!(activity instanceof FragmentActivity)) {
            return null;
        }
        for (Fragment fragment : ((FragmentActivity) activity).getSupportFragmentManager().getFragments()) {
            if (fragment != null && fragment.isVisible() && fragment.isMenuVisible()) {
                return fragment.getClass().getSimpleName();
            }
        }
        return null;
    }
}
