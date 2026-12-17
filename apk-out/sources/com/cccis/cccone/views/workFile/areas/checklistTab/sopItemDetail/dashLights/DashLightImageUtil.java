package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.p002domainobjects.DashLight;
import com.cccis.framework.ui.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class DashLightImageUtil {

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights.DashLightImageUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$cccis$cccone$domainobjects$DashLight;

        static {
            int[] iArr = new int[DashLight.values().length];
            $SwitchMap$com$cccis$cccone$domainobjects$DashLight = iArr;
            try {
                iArr[DashLight.DashLightEngine.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$cccis$cccone$domainobjects$DashLight[DashLight.DashLightOther.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$cccis$cccone$domainobjects$DashLight[DashLight.DashLightWarning.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$cccis$cccone$domainobjects$DashLight[DashLight.DashLightABS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$cccis$cccone$domainobjects$DashLight[DashLight.DashLightBrake.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$cccis$cccone$domainobjects$DashLight[DashLight.DashLightTraction.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$cccis$cccone$domainobjects$DashLight[DashLight.DashLightTemperature.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$cccis$cccone$domainobjects$DashLight[DashLight.DashLightTirePressure.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$cccis$cccone$domainobjects$DashLight[DashLight.DashLightOilPressure.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$cccis$cccone$domainobjects$DashLight[DashLight.DashLightAirbag.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$cccis$cccone$domainobjects$DashLight[DashLight.DashLightBattery.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public static Drawable getImageDrawable(Context context, DashLight dashLight) {
        switch (AnonymousClass1.$SwitchMap$com$cccis$cccone$domainobjects$DashLight[dashLight.ordinal()]) {
            case 1:
                return (Drawable) Objects.requireNonNull(ContextCompat.getDrawable(context, R.drawable.ic_engine_light));
            case 2:
            case 3:
                return (Drawable) Objects.requireNonNull(ContextCompat.getDrawable(context, R.drawable.ic_other_light));
            case 4:
                return (Drawable) Objects.requireNonNull(ContextCompat.getDrawable(context, R.drawable.ic_abs_light));
            case 5:
                return (Drawable) Objects.requireNonNull(ContextCompat.getDrawable(context, R.drawable.ic_brake_light));
            case 6:
                return (Drawable) Objects.requireNonNull(ContextCompat.getDrawable(context, R.drawable.ic_traction_light));
            case 7:
                return (Drawable) Objects.requireNonNull(ContextCompat.getDrawable(context, R.drawable.ic_temperature_light));
            case 8:
                return (Drawable) Objects.requireNonNull(ContextCompat.getDrawable(context, R.drawable.ic_tire_light));
            case 9:
                return (Drawable) Objects.requireNonNull(ContextCompat.getDrawable(context, R.drawable.ic_oil_light));
            case 10:
                return (Drawable) Objects.requireNonNull(ContextCompat.getDrawable(context, R.drawable.ic_airbag_light));
            case 11:
                return (Drawable) Objects.requireNonNull(ContextCompat.getDrawable(context, R.drawable.ic_battery_light));
            default:
                throw new IllegalStateException("no drawable for dash-light " + dashLight.name());
        }
    }
}
