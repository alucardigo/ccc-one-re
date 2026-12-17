package com.cccis.cccone.p002domainobjects;

import com.cccis.cccone.constants.Strings;
import com.cccis.framework.core.common.objectmodel.Identifiable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public enum PointOfImpact implements Identifiable<Integer> {
    POI0(1),
    POI1(2),
    POI2(3),
    POI3(4),
    POI4(5),
    POI5(6),
    POI6(7),
    POI7(8),
    POI8(9),
    POI9(10),
    POI10(11),
    POI11(12),
    POI12(13),
    POI13(14),
    POI14(15),
    POI15(16),
    POI16(17),
    POI17(18),
    POI18(19),
    POI19(20),
    POI20(21),
    POI21(22),
    POI22(23),
    POI23(24),
    POI24(25),
    POI25(26),
    POI26(27),
    POI27(28),
    POI28(29),
    POI29(30);

    private static List<PointOfImpact> list;
    private final Integer id;

    PointOfImpact(Integer num) {
        this.id = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return this.id;
    }

    public static List<PointOfImpact> getList() {
        if (list == null) {
            list = Arrays.asList(values());
        }
        return list;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (this) {
            case POI0:
                return "None";
            case POI1:
                return "Right Front";
            case POI2:
                return "Right Pillar";
            case POI3:
                return "Right Side";
            case POI4:
                return "Right QP";
            case POI5:
                return "Right Rear";
            case POI6:
                return "Rear";
            case POI7:
                return "Left Rear";
            case POI8:
                return "Left QP";
            case POI9:
                return "Left Side";
            case POI10:
                return "Left Pillar";
            case POI11:
                return "Left Front";
            case POI12:
                return "Front";
            case POI13:
                return "Rollover";
            case POI14:
                return Strings.UNKNOWN_STRING;
            case POI15:
                return "Total Loss";
            case POI16:
                return "Non-Collision";
            case POI17:
                return "Left & Right Side";
            case POI18:
                return "Front & Rear";
            case POI19:
                return "All Over";
            case POI20:
                return "Strip";
            case POI21:
                return "Undercarriage";
            case POI22:
                return "Total Burn";
            case POI23:
                return "Interior Burn";
            case POI24:
                return "Engine Burn";
            case POI25:
                return "Fresh Water";
            case POI26:
                return "Salt Water";
            case POI27:
                return "Hail";
            case POI28:
                return "Glass";
            case POI29:
                return "Vandalism";
            default:
                return "";
        }
    }
}
