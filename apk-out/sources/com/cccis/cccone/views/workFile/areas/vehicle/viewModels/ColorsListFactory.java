package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.cccone.R;
import com.cccis.framework.core.android.tools.ResourceResolver;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorPaletteItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u001b\u0010\u0016\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\rR\u001b\u0010\u0019\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001a\u0010\rR\u001b\u0010\u001c\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001d\u0010\rR\u001b\u0010\u001f\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u000f\u001a\u0004\b \u0010\rR\u001b\u0010\"\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u000f\u001a\u0004\b#\u0010\rR\u001b\u0010%\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u000f\u001a\u0004\b&\u0010\rR\u001b\u0010(\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u000f\u001a\u0004\b)\u0010\rR\u001b\u0010+\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u000f\u001a\u0004\b,\u0010\rR\u001b\u0010.\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u000f\u001a\u0004\b/\u0010\rR\u001b\u00101\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u000f\u001a\u0004\b2\u0010\rR\u001b\u00104\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u000f\u001a\u0004\b5\u0010\r¨\u00067"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorsListFactory;", "", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "<init>", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "getResolver", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "colorFactory", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPickerListFactory;", "white", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPaletteItem;", "getWhite", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPaletteItem;", "white$delegate", "Lkotlin/Lazy;", "silver", "getSilver", "silver$delegate", "grey", "getGrey", "grey$delegate", "black", "getBlack", "black$delegate", "red", "getRed", "red$delegate", "blue", "getBlue", "blue$delegate", "green", "getGreen", "green$delegate", "tan", "getTan", "tan$delegate", "burgundy", "getBurgundy", "burgundy$delegate", "orange", "getOrange", "orange$delegate", "gold", "getGold", "gold$delegate", "brown", "getBrown", "brown$delegate", "charcoal", "getCharcoal", "charcoal$delegate", "beige", "getBeige", "beige$delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ColorsListFactory {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: beige$delegate, reason: from kotlin metadata */
    private final Lazy beige;

    /* JADX INFO: renamed from: black$delegate, reason: from kotlin metadata */
    private final Lazy black;

    /* JADX INFO: renamed from: blue$delegate, reason: from kotlin metadata */
    private final Lazy blue;

    /* JADX INFO: renamed from: brown$delegate, reason: from kotlin metadata */
    private final Lazy brown;

    /* JADX INFO: renamed from: burgundy$delegate, reason: from kotlin metadata */
    private final Lazy burgundy;

    /* JADX INFO: renamed from: charcoal$delegate, reason: from kotlin metadata */
    private final Lazy charcoal;
    private final ColorPickerListFactory colorFactory;

    /* JADX INFO: renamed from: gold$delegate, reason: from kotlin metadata */
    private final Lazy gold;

    /* JADX INFO: renamed from: green$delegate, reason: from kotlin metadata */
    private final Lazy green;

    /* JADX INFO: renamed from: grey$delegate, reason: from kotlin metadata */
    private final Lazy grey;

    /* JADX INFO: renamed from: orange$delegate, reason: from kotlin metadata */
    private final Lazy orange;

    /* JADX INFO: renamed from: red$delegate, reason: from kotlin metadata */
    private final Lazy red;
    private final ResourceResolver resolver;

    /* JADX INFO: renamed from: silver$delegate, reason: from kotlin metadata */
    private final Lazy silver;

    /* JADX INFO: renamed from: tan$delegate, reason: from kotlin metadata */
    private final Lazy tan;

    /* JADX INFO: renamed from: white$delegate, reason: from kotlin metadata */
    private final Lazy white;

    @Inject
    public ColorsListFactory(ResourceResolver resolver) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.resolver = resolver;
        this.colorFactory = new ColorPickerListFactory(resolver);
        this.white = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.colorFactory.create(R.string.white, R.color.white, true);
            }
        });
        this.silver = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.silver, R.color.silver, false, 4, null);
            }
        });
        this.grey = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.grey, R.color.grey, false, 4, null);
            }
        });
        this.black = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.black, R.color.black, false, 4, null);
            }
        });
        this.red = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.red, R.color.red, false, 4, null);
            }
        });
        this.blue = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.blue, R.color.blue, false, 4, null);
            }
        });
        this.green = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.green, R.color.green, false, 4, null);
            }
        });
        this.tan = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.tan, R.color.tan, false, 4, null);
            }
        });
        this.burgundy = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.burgundy, R.color.burgundy, false, 4, null);
            }
        });
        this.orange = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.orange, R.color.orange, false, 4, null);
            }
        });
        this.gold = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.gold, R.color.gold, false, 4, null);
            }
        });
        this.brown = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.brown, R.color.brown, false, 4, null);
            }
        });
        this.charcoal = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.charcoal, R.color.charcoal, false, 4, null);
            }
        });
        this.beige = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorPickerListFactory.create$default(this.f$0.colorFactory, R.string.beige, R.color.beige, false, 4, null);
            }
        });
    }

    public final ResourceResolver getResolver() {
        return this.resolver;
    }

    public final ColorPaletteItem getWhite() {
        return (ColorPaletteItem) this.white.getValue();
    }

    public final ColorPaletteItem getSilver() {
        return (ColorPaletteItem) this.silver.getValue();
    }

    public final ColorPaletteItem getGrey() {
        return (ColorPaletteItem) this.grey.getValue();
    }

    public final ColorPaletteItem getBlack() {
        return (ColorPaletteItem) this.black.getValue();
    }

    public final ColorPaletteItem getRed() {
        return (ColorPaletteItem) this.red.getValue();
    }

    public final ColorPaletteItem getBlue() {
        return (ColorPaletteItem) this.blue.getValue();
    }

    public final ColorPaletteItem getGreen() {
        return (ColorPaletteItem) this.green.getValue();
    }

    public final ColorPaletteItem getTan() {
        return (ColorPaletteItem) this.tan.getValue();
    }

    public final ColorPaletteItem getBurgundy() {
        return (ColorPaletteItem) this.burgundy.getValue();
    }

    public final ColorPaletteItem getOrange() {
        return (ColorPaletteItem) this.orange.getValue();
    }

    public final ColorPaletteItem getGold() {
        return (ColorPaletteItem) this.gold.getValue();
    }

    public final ColorPaletteItem getBrown() {
        return (ColorPaletteItem) this.brown.getValue();
    }

    public final ColorPaletteItem getCharcoal() {
        return (ColorPaletteItem) this.charcoal.getValue();
    }

    public final ColorPaletteItem getBeige() {
        return (ColorPaletteItem) this.beige.getValue();
    }
}
