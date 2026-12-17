package com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cccis.cccone.databinding.VehicleFuelLevelBarBinding;
import com.cccis.framework.core.android.tools.ViewExtensionsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: FuelLevelBar.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001*B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0017H\u0002J\u000e\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0017J\u0017\u0010#\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010%J\u0010\u0010&\u001a\u00020 2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0010\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020)H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00178B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/VehicleFuelLevelBarBinding;", "fuelControl", "Landroid/widget/SeekBar;", "buttonEmpty", "Landroid/widget/FrameLayout;", "buttonLevel25", "buttonLevel50", "buttonLevel75", "buttonLevelFull", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/OnFuelBarChangeListener;", "<set-?>", "Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", FirebaseAnalytics.Param.LEVEL, "getLevel", "()Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", "setLevel", "(Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;)V", "level$delegate", "Lkotlin/properties/ReadWriteProperty;", "updateViews", "", "fuelLevel", "setFuelLevel", "fuelLevelFromProgress", "progress", "(Ljava/lang/Integer;)Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", "setOnFuelBarChangeListener", "setEnabled", "enabled", "", "FuelLevel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FuelLevelBar extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new MutablePropertyReference1Impl(FuelLevelBar.class, FirebaseAnalytics.Param.LEVEL, "getLevel()Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", 0)};
    public static final int $stable = 8;
    private final VehicleFuelLevelBarBinding binding;
    private final FrameLayout buttonEmpty;
    private final FrameLayout buttonLevel25;
    private final FrameLayout buttonLevel50;
    private final FrameLayout buttonLevel75;
    private final FrameLayout buttonLevelFull;
    private final SeekBar fuelControl;

    /* JADX INFO: renamed from: level$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty level;
    private OnFuelBarChangeListener listener;

    /* JADX INFO: compiled from: FuelLevelBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", "", "<init>", "(Ljava/lang/String;I)V", "UNSET", "EMPTY", "LEVEL_25", "LEVEL_50", "LEVEL_75", "FULL", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum FuelLevel {
        UNSET,
        EMPTY,
        LEVEL_25,
        LEVEL_50,
        LEVEL_75,
        FULL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<FuelLevel> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: FuelLevelBar.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FuelLevel.values().length];
            try {
                iArr[FuelLevel.EMPTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FuelLevel.LEVEL_25.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FuelLevel.LEVEL_50.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FuelLevel.LEVEL_75.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FuelLevel.FULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FuelLevelBar(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FuelLevelBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FuelLevelBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        VehicleFuelLevelBarBinding vehicleFuelLevelBarBindingInflate = VehicleFuelLevelBarBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(vehicleFuelLevelBarBindingInflate, "inflate(...)");
        this.binding = vehicleFuelLevelBarBindingInflate;
        final SeekBar fuelControl = vehicleFuelLevelBarBindingInflate.fuelControl;
        Intrinsics.checkNotNullExpressionValue(fuelControl, "fuelControl");
        this.fuelControl = fuelControl;
        FrameLayout buttonEmpty = vehicleFuelLevelBarBindingInflate.buttonEmpty;
        Intrinsics.checkNotNullExpressionValue(buttonEmpty, "buttonEmpty");
        this.buttonEmpty = buttonEmpty;
        FrameLayout buttonLevel25 = vehicleFuelLevelBarBindingInflate.buttonLevel25;
        Intrinsics.checkNotNullExpressionValue(buttonLevel25, "buttonLevel25");
        this.buttonLevel25 = buttonLevel25;
        FrameLayout buttonLevel50 = vehicleFuelLevelBarBindingInflate.buttonLevel50;
        Intrinsics.checkNotNullExpressionValue(buttonLevel50, "buttonLevel50");
        this.buttonLevel50 = buttonLevel50;
        FrameLayout buttonLevel75 = vehicleFuelLevelBarBindingInflate.buttonLevel75;
        Intrinsics.checkNotNullExpressionValue(buttonLevel75, "buttonLevel75");
        this.buttonLevel75 = buttonLevel75;
        FrameLayout buttonLevelFull = vehicleFuelLevelBarBindingInflate.buttonLevelFull;
        Intrinsics.checkNotNullExpressionValue(buttonLevelFull, "buttonLevelFull");
        this.buttonLevelFull = buttonLevelFull;
        Delegates delegates = Delegates.INSTANCE;
        final FuelLevel fuelLevel = FuelLevel.UNSET;
        this.level = new ObservableProperty<FuelLevel>(fuelLevel) { // from class: com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBar$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, FuelLevelBar.FuelLevel oldValue, FuelLevelBar.FuelLevel newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.updateViews(newValue);
            }
        };
        updateViews(getLevel());
        fuelControl.setMax(100);
        fuelControl.setAlpha(0.0f);
        fuelControl.setBackground(null);
        fuelControl.setPadding(0, 0, 0, 0);
        fuelControl.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBar$1$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                FuelLevelBar fuelLevelBar = this.this$0;
                fuelLevelBar.setLevel(fuelLevelBar.fuelLevelFromProgress(Integer.valueOf(progress)));
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                OnFuelBarChangeListener onFuelBarChangeListener = this.this$0.listener;
                if (onFuelBarChangeListener != null) {
                    onFuelBarChangeListener.onFuelLevelChanged(this.this$0.fuelLevelFromProgress(Integer.valueOf(fuelControl.getProgress())));
                }
            }
        });
    }

    public /* synthetic */ FuelLevelBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final FuelLevel getLevel() {
        return (FuelLevel) this.level.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLevel(FuelLevel fuelLevel) {
        this.level.setValue(this, $$delegatedProperties[0], fuelLevel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateViews(FuelLevel fuelLevel) {
        int i = WhenMappings.$EnumSwitchMapping$0[fuelLevel.ordinal()];
        if (i == 1) {
            ViewExtensionsKt.setViewsSelected(this.buttonEmpty);
            ViewExtensionsKt.setViewsUnselected(this.buttonLevel25, this.buttonLevel50, this.buttonLevel75, this.buttonLevelFull);
            return;
        }
        if (i == 2) {
            ViewExtensionsKt.setViewsSelected(this.buttonEmpty, this.buttonLevel25);
            ViewExtensionsKt.setViewsUnselected(this.buttonLevel50, this.buttonLevel75, this.buttonLevelFull);
            return;
        }
        if (i == 3) {
            ViewExtensionsKt.setViewsSelected(this.buttonEmpty, this.buttonLevel25, this.buttonLevel50);
            ViewExtensionsKt.setViewsUnselected(this.buttonLevel75, this.buttonLevelFull);
        } else {
            if (i == 4) {
                ViewExtensionsKt.setViewsSelected(this.buttonEmpty, this.buttonLevel25, this.buttonLevel50, this.buttonLevel75);
                ViewExtensionsKt.setViewsUnselected(this.buttonLevelFull);
                return;
            }
            FrameLayout frameLayout = this.buttonEmpty;
            if (i == 5) {
                ViewExtensionsKt.setViewsSelected(frameLayout, this.buttonLevel25, this.buttonLevel50, this.buttonLevel75, this.buttonLevelFull);
            } else {
                ViewExtensionsKt.setViewsUnselected(frameLayout, this.buttonLevel25, this.buttonLevel50, this.buttonLevel75, this.buttonLevelFull);
            }
        }
    }

    public final void setFuelLevel(FuelLevel fuelLevel) {
        Intrinsics.checkNotNullParameter(fuelLevel, "fuelLevel");
        if (FuelLevel.UNSET == fuelLevel) {
            ViewExtensionsKt.setViewsUnselected(this.buttonEmpty, this.buttonLevel25, this.buttonLevel50, this.buttonLevel75, this.buttonLevelFull);
        } else {
            setLevel(fuelLevel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FuelLevel fuelLevelFromProgress(Integer progress) {
        IntRange intRange = new IntRange(0, 19);
        if (progress != null && intRange.contains(progress.intValue())) {
            return FuelLevel.EMPTY;
        }
        IntRange intRange2 = new IntRange(20, 39);
        if (progress != null && intRange2.contains(progress.intValue())) {
            return FuelLevel.LEVEL_25;
        }
        IntRange intRange3 = new IntRange(40, 59);
        if (progress != null && intRange3.contains(progress.intValue())) {
            return FuelLevel.LEVEL_50;
        }
        IntRange intRange4 = new IntRange(60, 79);
        if (progress == null || !intRange4.contains(progress.intValue())) {
            return (progress == null || !new IntRange(80, 100).contains(progress.intValue())) ? FuelLevel.UNSET : FuelLevel.FULL;
        }
        return FuelLevel.LEVEL_75;
    }

    public final void setOnFuelBarChangeListener(OnFuelBarChangeListener listener) {
        this.listener = listener;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        ViewExtensionsKt.setViewsEnabled(enabled, this.fuelControl, this.buttonEmpty, this.buttonLevel25, this.buttonLevel50, this.buttonLevel75, this.buttonLevelFull);
    }
}
