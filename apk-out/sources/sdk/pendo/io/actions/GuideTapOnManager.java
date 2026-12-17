package sdk.pendo.io.actions;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import sdk.pendo.io.PendoInternal;
import sdk.pendo.io.R;
import sdk.pendo.io.d6.c;
import sdk.pendo.io.j4.a;
import sdk.pendo.io.k3.j;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.w7.d1;
import sdk.pendo.io.w7.g1;

/* JADX INFO: loaded from: classes10.dex */
public final class GuideTapOnManager {
    private static final int DEFAULT_ALPHA = 204;
    private static final int DEFAULT_TRANSPARENT_COLOR = -872415232;
    private static final String TAG = "GuideTapOnManager";
    private static final String TAP_ON_SPINNER_DESCRIPTION = "TAP_ON_SPINNER";
    private static final int TAP_ON_TIMEOUT = 10000;
    private static WeakReference<LinearLayout> sTapOnLinearLayout;
    private static Handler sTimeoutExpiredHandler;
    private static Runnable sTimeoutExpiredRunnable;
    private static final a<Boolean> IS_TAP_ON_TIME_EXPIRED = a.b(Boolean.FALSE);
    private static AtomicBoolean sIsTapIndicationRunning = new AtomicBoolean(false);

    private GuideTapOnManager() {
    }

    public static j<Boolean> getTapOnTimeExpiredObservable() {
        return IS_TAP_ON_TIME_EXPIRED;
    }

    public static boolean getsIsTapIndicationRunning() {
        return sIsTapIndicationRunning.get();
    }

    public static boolean isTapOnLayoutExist() {
        WeakReference<LinearLayout> weakReference = sTapOnLinearLayout;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    public static boolean isTapOnTimeoutExpired() {
        return isTapOnLayoutExist() && IS_TAP_ON_TIME_EXPIRED.n().booleanValue();
    }

    static /* synthetic */ void lambda$removeAddedTapOnLayouts$0(LinearLayout linearLayout) {
        linearLayout.setVisibility(8);
        ViewParent parent = linearLayout.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(linearLayout);
        }
        WeakReference<LinearLayout> weakReference = sTapOnLinearLayout;
        if (weakReference == null || weakReference.get() != linearLayout) {
            return;
        }
        sTapOnLinearLayout.clear();
    }

    private static void removeAddedTapOnLayouts() {
        WeakReference<LinearLayout> weakReference = sTapOnLinearLayout;
        final LinearLayout linearLayout = weakReference != null ? weakReference.get() : null;
        if (linearLayout == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: sdk.pendo.io.actions.GuideTapOnManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                GuideTapOnManager.lambda$removeAddedTapOnLayouts$0(linearLayout);
            }
        };
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public static void removeSpinnerFromLayout() {
        LinearLayout linearLayout;
        WeakReference<LinearLayout> weakReference = sTapOnLinearLayout;
        if (weakReference == null || (linearLayout = weakReference.get()) == null) {
            return;
        }
        View viewFindViewById = linearLayout.findViewById(R.id.pnd_tapOnDialogProgressBar);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        sIsTapIndicationRunning.set(false);
    }

    public static synchronized void resetTapOn() {
        Handler handler;
        Runnable runnable;
        try {
            if (isTapOnLayoutExist() && (handler = sTimeoutExpiredHandler) != null && (runnable = sTimeoutExpiredRunnable) != null) {
                handler.removeCallbacks(runnable);
            }
            removeAddedTapOnLayouts();
            sIsTapIndicationRunning.set(false);
        } catch (Exception e) {
            PendoLogger.e("GuideTapOnManager resetTapOn caught error: " + e + "with message: " + e.getMessage(), new Object[0]);
        }
    }

    public static void runTapOnIndication() {
        try {
            Activity activityA = c.h().a();
            if (activityA != null) {
                removeAddedTapOnLayouts();
                ColorDrawable colorDrawable = new ColorDrawable(DEFAULT_TRANSPARENT_COLOR);
                colorDrawable.setAlpha(204);
                LinearLayout linearLayout = new LinearLayout(PendoInternal.o());
                sTapOnLinearLayout = new WeakReference<>(linearLayout);
                linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                linearLayout.setId(R.id.pnd_tapOnDialogLayout);
                linearLayout.setBackground(colorDrawable);
                ProgressBar progressBar = new ProgressBar(activityA, null, android.R.attr.progressBarStyle);
                progressBar.setId(R.id.pnd_tapOnDialogProgressBar);
                progressBar.setContentDescription(TAP_ON_SPINNER_DESCRIPTION);
                progressBar.setIndeterminate(true);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(13);
                RelativeLayout relativeLayout = new RelativeLayout(PendoInternal.o());
                relativeLayout.setGravity(17);
                relativeLayout.addView(progressBar);
                linearLayout.addView(relativeLayout, layoutParams);
                if (activityA.getWindow() != null) {
                    g1.a aVarA = d1.a.a(activityA, false);
                    View view = aVarA != null ? aVarA.a.get() : null;
                    if (view instanceof ViewGroup) {
                        ((ViewGroup) view).addView(linearLayout);
                    }
                    setTimeoutForTapOn();
                }
            }
        } catch (Exception e) {
            PendoLogger.e("GuideTapOnManager runTapOnIndication caught error: " + e + "with message: " + e.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setTapOnTimeExpired(boolean z) {
        IS_TAP_ON_TIME_EXPIRED.onNext(Boolean.valueOf(z));
    }

    private static void setTimeoutForTapOn() {
        setTapOnTimeExpired(false);
        sTimeoutExpiredHandler = new Handler();
        Runnable runnable = new Runnable() { // from class: sdk.pendo.io.actions.GuideTapOnManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                GuideTapOnManager.setTapOnTimeExpired(true);
            }
        };
        sTimeoutExpiredRunnable = runnable;
        sTimeoutExpiredHandler.postDelayed(runnable, 10000L);
    }

    public static void setsIsTapIndicationRunning(boolean z) {
        sIsTapIndicationRunning.set(z);
    }
}
