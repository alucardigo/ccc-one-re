package com.cccis.cccone.rfmobilex.fusionai.domainObjects;

import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: OmniTagFramePrediction.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b.\b\u0087\u0081\u0002\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00010B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/¨\u00061"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/VehiclePanel;", "", "rawLabel", "", "description", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getRawLabel", "()Ljava/lang/String;", "getDescription", "RightRearWindow", "Hood", "LeftFrontWindow", "RightRearDoor", "LeftFrontDoor", "LeftTaillight", "RightQuarter", "RightAperturePanel", "FrontWindshield", "RearWindshield", "TrunkLid", "FrontBumper", "LeftFender", "RightFender", "LeftWingMirror", "RightWingMirror", "RightRockerPanel", "Roof", "RightFrontWindow", "LeftRearDoor", "LeftHeadlight", "RightFrontDoor", "RearBumper", "RightOtherWindow", "RightHeadlight", "LeftRearWheel", "LeftQuarter", "LeftOtherWindow", "RightTaillight", "LowerGrille", "RightRearWheel", "CamperShell", "LeftRearWindow", "LeftFrontWheel", "LeftAperturePanel", "Grille", "RightFrontWheel", "LeftRockerPanel", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum VehiclePanel {
    RightRearWindow("right_rear_window", "Right Rear Window"),
    Hood("hood", "Hood"),
    LeftFrontWindow("left_front_window", "Left Front Window"),
    RightRearDoor("right_rear_door", "Right Rear Door"),
    LeftFrontDoor("left_front_door", "Left Front Door"),
    LeftTaillight("left_taillight", "Left Taillight"),
    RightQuarter("right_quarter", "Right Quarter"),
    RightAperturePanel("right_aperture_panel", "Right Aperture Panel"),
    FrontWindshield("front_windshield", "Front Windshield"),
    RearWindshield("rear_windshield", "Rear Windshield"),
    TrunkLid("trunk_lid", "Trunk Lid"),
    FrontBumper("front_bumper", "Front Bumper"),
    LeftFender("left_fender", "Left Fender"),
    RightFender("right_fender", "Right Fender"),
    LeftWingMirror("left_wing_mirror", "Left Wing Mirror"),
    RightWingMirror("right_wing_mirror", "Right Wing Mirror"),
    RightRockerPanel("right_rocker_panel", "Right Rocker Panel"),
    Roof("roof", "Roof"),
    RightFrontWindow("right_front_window", "Right Front Window"),
    LeftRearDoor("left_rear_door", "Left Rear Door"),
    LeftHeadlight("left_headlight", "Left Headlight"),
    RightFrontDoor("right_front_door", "Right Front Door"),
    RearBumper("rear_bumper", "Rear Bumper"),
    RightOtherWindow("right_other_window", "Right Other Window"),
    RightHeadlight("right_headlight", "Right Headlight"),
    LeftRearWheel("left_rear_wheel", "Left Rear Wheel"),
    LeftQuarter("left_quarter", "Left Quarter"),
    LeftOtherWindow("left_other_window", "Left Other Window"),
    RightTaillight("right_taillight", "Right Taillight"),
    LowerGrille("lower_grille", "Lower Grille"),
    RightRearWheel("right_rear_wheel", "Right Rear Wheel"),
    CamperShell("camper_shell", "Camper Shell"),
    LeftRearWindow("left_rear_window", "Left Rear Window"),
    LeftFrontWheel("left_front_wheel", "Left Front Wheel"),
    LeftAperturePanel("left_aperture_panel", "Left Aperture Panel"),
    Grille("grille", "Grille"),
    RightFrontWheel("right_front_wheel", "Right Front Wheel"),
    LeftRockerPanel("left_rocker_panel", "Left Rocker Panel");

    private final String description;
    private final String rawLabel;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.VehiclePanel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VehiclePanel._init_$_anonymous_();
        }
    });

    public static EnumEntries<VehiclePanel> getEntries() {
        return $ENTRIES;
    }

    VehiclePanel(String str, String str2) {
        this.rawLabel = str;
        this.description = str2;
    }

    public final String getRawLabel() {
        return this.rawLabel;
    }

    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: compiled from: OmniTagFramePrediction.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/VehiclePanel$Companion;", "", "<init>", "()V", "fromRawLabel", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/VehiclePanel;", "label", "", "serializer", "Lkotlinx/serialization/KSerializer;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) VehiclePanel.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<VehiclePanel> serializer() {
            return get$cachedSerializer();
        }

        public final VehiclePanel fromRawLabel(String label) {
            VehiclePanel next;
            Intrinsics.checkNotNullParameter(label, "label");
            Iterator<VehiclePanel> it = VehiclePanel.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getRawLabel(), label)) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.cccis.cccone.rfmobilex.fusionai.domainObjects.VehiclePanel", values());
    }
}
