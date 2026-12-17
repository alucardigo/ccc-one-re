package com.cccis.cccone.views.workFile.areas.vehicle.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cccis.cccone.databinding.VehicleConditionRatingBarBinding;
import com.cccis.framework.core.android.tools.ViewExtensionsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: ConditionRatingBar.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001,B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010#\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u001bJ\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u0007H\u0002J\u0010\u0010'\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010(\u001a\u00020$2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020+H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006-"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/ConditionRatingBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/VehicleConditionRatingBarBinding;", "ratingControl", "Landroid/widget/SeekBar;", "button1", "Landroid/widget/ImageView;", "button2", "button3", "button4", "textPoor", "Landroid/widget/TextView;", "textFair", "textGood", "textExcellent", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/OnConditionRatingBarListener;", "<set-?>", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/ConditionRatingBar$Rating;", "rating", "getRating", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/ConditionRatingBar$Rating;", "setRating", "(Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/ConditionRatingBar$Rating;)V", "rating$delegate", "Lkotlin/properties/ReadWriteProperty;", "setConditionRating", "", "ratingFromProgress", "progress", "updateViews", "setOnConditionRatingBarChangedListener", "setEnabled", "enabled", "", "Rating", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConditionRatingBar extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new MutablePropertyReference1Impl(ConditionRatingBar.class, "rating", "getRating()Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/ConditionRatingBar$Rating;", 0)};
    public static final int $stable = 8;
    private final VehicleConditionRatingBarBinding binding;
    private final ImageView button1;
    private final ImageView button2;
    private final ImageView button3;
    private final ImageView button4;
    private OnConditionRatingBarListener listener;

    /* JADX INFO: renamed from: rating$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty rating;
    private final SeekBar ratingControl;
    private final TextView textExcellent;
    private final TextView textFair;
    private final TextView textGood;
    private final TextView textPoor;

    /* JADX INFO: compiled from: ConditionRatingBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/ConditionRatingBar$Rating;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "POOR", "FAIR", "GOOD", "EXCELLENT", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Rating {
        NONE,
        POOR,
        FAIR,
        GOOD,
        EXCELLENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Rating> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ConditionRatingBar.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Rating.values().length];
            try {
                iArr[Rating.POOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Rating.FAIR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Rating.GOOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Rating.EXCELLENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConditionRatingBar(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConditionRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConditionRatingBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        VehicleConditionRatingBarBinding vehicleConditionRatingBarBindingInflate = VehicleConditionRatingBarBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(vehicleConditionRatingBarBindingInflate, "inflate(...)");
        this.binding = vehicleConditionRatingBarBindingInflate;
        SeekBar ratingControl = vehicleConditionRatingBarBindingInflate.ratingControl;
        Intrinsics.checkNotNullExpressionValue(ratingControl, "ratingControl");
        this.ratingControl = ratingControl;
        ImageView button1 = vehicleConditionRatingBarBindingInflate.button1;
        Intrinsics.checkNotNullExpressionValue(button1, "button1");
        this.button1 = button1;
        ImageView button2 = vehicleConditionRatingBarBindingInflate.button2;
        Intrinsics.checkNotNullExpressionValue(button2, "button2");
        this.button2 = button2;
        ImageView button3 = vehicleConditionRatingBarBindingInflate.button3;
        Intrinsics.checkNotNullExpressionValue(button3, "button3");
        this.button3 = button3;
        ImageView button4 = vehicleConditionRatingBarBindingInflate.button4;
        Intrinsics.checkNotNullExpressionValue(button4, "button4");
        this.button4 = button4;
        TextView textPoor = vehicleConditionRatingBarBindingInflate.textPoor;
        Intrinsics.checkNotNullExpressionValue(textPoor, "textPoor");
        this.textPoor = textPoor;
        TextView textFair = vehicleConditionRatingBarBindingInflate.textFair;
        Intrinsics.checkNotNullExpressionValue(textFair, "textFair");
        this.textFair = textFair;
        TextView textGood = vehicleConditionRatingBarBindingInflate.textGood;
        Intrinsics.checkNotNullExpressionValue(textGood, "textGood");
        this.textGood = textGood;
        TextView textExcellent = vehicleConditionRatingBarBindingInflate.textExcellent;
        Intrinsics.checkNotNullExpressionValue(textExcellent, "textExcellent");
        this.textExcellent = textExcellent;
        Delegates delegates = Delegates.INSTANCE;
        final Rating rating = Rating.NONE;
        this.rating = new ObservableProperty<Rating>(rating) { // from class: com.cccis.cccone.views.workFile.areas.vehicle.controls.ConditionRatingBar$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, ConditionRatingBar.Rating oldValue, ConditionRatingBar.Rating newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.updateViews(newValue);
            }
        };
        updateViews(getRating());
        ratingControl.setMax(100);
        ratingControl.setAlpha(0.0f);
        ratingControl.setBackground(null);
        ratingControl.setPadding(0, 0, 0, 0);
        ratingControl.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.controls.ConditionRatingBar$1$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                ConditionRatingBar conditionRatingBar = this.this$0;
                conditionRatingBar.setRating(conditionRatingBar.ratingFromProgress(progress));
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                OnConditionRatingBarListener onConditionRatingBarListener = this.this$0.listener;
                if (onConditionRatingBarListener != null) {
                    onConditionRatingBarListener.onRatingChanged(this.this$0.getRating());
                }
            }
        });
    }

    public /* synthetic */ ConditionRatingBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rating getRating() {
        return (Rating) this.rating.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRating(Rating rating) {
        this.rating.setValue(this, $$delegatedProperties[0], rating);
    }

    public final void setConditionRating(Rating rating) {
        Intrinsics.checkNotNullParameter(rating, "rating");
        setRating(rating);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rating ratingFromProgress(int progress) {
        if (progress >= 0 && progress < 26) {
            return Rating.POOR;
        }
        if (26 <= progress && progress < 51) {
            return Rating.FAIR;
        }
        if (51 <= progress && progress < 76) {
            return Rating.GOOD;
        }
        return Rating.EXCELLENT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateViews(Rating rating) {
        int i = WhenMappings.$EnumSwitchMapping$0[rating.ordinal()];
        if (i == 1) {
            ViewExtensionsKt.setViewsSelected(this.button1);
            ViewExtensionsKt.setViewsUnselected(this.button2, this.button3, this.button4);
            ViewExtensionsKt.setViewsInvisible(this.textFair, this.textGood, this.textExcellent);
            ViewExtensionsKt.setViewsVisible(this.textPoor);
            return;
        }
        if (i == 2) {
            ViewExtensionsKt.setViewsSelected(this.button1, this.button2);
            ViewExtensionsKt.setViewsUnselected(this.button3, this.button4);
            ViewExtensionsKt.setViewsInvisible(this.textPoor, this.textGood, this.textExcellent);
            ViewExtensionsKt.setViewsVisible(this.textFair);
            return;
        }
        if (i == 3) {
            ViewExtensionsKt.setViewsSelected(this.button1, this.button2, this.button3);
            ViewExtensionsKt.setViewsUnselected(this.button4);
            ViewExtensionsKt.setViewsInvisible(this.textPoor, this.textFair, this.textExcellent);
            ViewExtensionsKt.setViewsVisible(this.textGood);
            return;
        }
        ImageView imageView = this.button1;
        if (i == 4) {
            ViewExtensionsKt.setViewsSelected(imageView, this.button2, this.button3, this.button4);
            ViewExtensionsKt.setViewsInvisible(this.textPoor, this.textFair, this.textGood);
            ViewExtensionsKt.setViewsVisible(this.textExcellent);
        } else {
            ViewExtensionsKt.setViewsUnselected(imageView, this.button2, this.button3, this.button4);
            ViewExtensionsKt.setViewsInvisible(this.textPoor, this.textFair, this.textGood, this.textExcellent);
        }
    }

    public final void setOnConditionRatingBarChangedListener(OnConditionRatingBarListener listener) {
        this.listener = listener;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        ViewExtensionsKt.setViewsEnabled(enabled, this.ratingControl, this.button1, this.button2, this.button3, this.button4);
    }
}
