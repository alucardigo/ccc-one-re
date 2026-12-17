package com.cccis.cccone.p002domainobjects;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.views.custom.PendoAbstractRadioButton;

/* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0016\u0018\u0000 \u00112\u00020\u0001:\f\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType;", "Lcom/cccis/cccone/domainobjects/EstimateDescriptionComponent;", "stringLiteral", "", "<init>", "(Ljava/lang/String;)V", "None", "Blank", "OEM", "AM", "Recycled", "Tire", "Reconditioned", "Recored", "Glass", "SubletPart", "OptionalOEM", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class EstimatePartType extends EstimateDescriptionComponent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EstimatePartType(String stringLiteral) {
        super(stringLiteral);
        Intrinsics.checkNotNullParameter(stringLiteral, "stringLiteral");
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType$None;", "Lcom/cccis/cccone/domainobjects/EstimatePartType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class None extends EstimatePartType {
        public static final None INSTANCE = new None();

        private None() {
            super("NONE,None,");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType$Blank;", "Lcom/cccis/cccone/domainobjects/EstimatePartType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Blank extends EstimatePartType {
        public static final Blank INSTANCE = new Blank();

        private Blank() {
            super("BLANK,Blank,");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType$OEM;", "Lcom/cccis/cccone/domainobjects/EstimatePartType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OEM extends EstimatePartType {
        public static final OEM INSTANCE = new OEM();

        private OEM() {
            super("OEM,OEM,OEM");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType$AM;", "Lcom/cccis/cccone/domainobjects/EstimatePartType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AM extends EstimatePartType {
        public static final AM INSTANCE = new AM();

        private AM() {
            super("AM,Aftermarket,A/M");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType$Recycled;", "Lcom/cccis/cccone/domainobjects/EstimatePartType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Recycled extends EstimatePartType {
        public static final Recycled INSTANCE = new Recycled();

        private Recycled() {
            super("RECYCLED,Recycled,Recy");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType$Tire;", "Lcom/cccis/cccone/domainobjects/EstimatePartType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Tire extends EstimatePartType {
        public static final Tire INSTANCE = new Tire();

        private Tire() {
            super("TIRE,Tire,Tire");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType$Reconditioned;", "Lcom/cccis/cccone/domainobjects/EstimatePartType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Reconditioned extends EstimatePartType {
        public static final Reconditioned INSTANCE = new Reconditioned();

        private Reconditioned() {
            super("RECONDITIONED,Reconditioned,Recond");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType$Recored;", "Lcom/cccis/cccone/domainobjects/EstimatePartType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Recored extends EstimatePartType {
        public static final Recored INSTANCE = new Recored();

        private Recored() {
            super("RECORED,Recored,Recore");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType$Glass;", "Lcom/cccis/cccone/domainobjects/EstimatePartType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Glass extends EstimatePartType {
        public static final Glass INSTANCE = new Glass();

        private Glass() {
            super("GLASS,Glass,Glass");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType$SubletPart;", "Lcom/cccis/cccone/domainobjects/EstimatePartType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SubletPart extends EstimatePartType {
        public static final SubletPart INSTANCE = new SubletPart();

        private SubletPart() {
            super("SUBLETPART,Sublet,Sublet");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType$OptionalOEM;", "Lcom/cccis/cccone/domainobjects/EstimatePartType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OptionalOEM extends EstimatePartType {
        public static final OptionalOEM INSTANCE = new OptionalOEM();

        private OptionalOEM() {
            super("OPTOEM,Opt OEM,Opt OEM");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimatePartType$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/domainobjects/EstimatePartType;", "raw", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EstimatePartType create(String raw) {
            String lowerCase;
            if (raw != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                lowerCase = raw.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase == null) {
                return null;
            }
            switch (lowerCase.hashCode()) {
                case -2022587673:
                    if (lowerCase.equals("reconditioned")) {
                        return Reconditioned.INSTANCE;
                    }
                    return null;
                case -1010131516:
                    if (lowerCase.equals("optoem")) {
                        return OptionalOEM.INSTANCE;
                    }
                    return null;
                case -790437839:
                    if (lowerCase.equals("recycled")) {
                        return Recycled.INSTANCE;
                    }
                    return null;
                case 3116:
                    if (lowerCase.equals("am")) {
                        return AM.INSTANCE;
                    }
                    return null;
                case 109911:
                    lowerCase.equals("oem");
                    return null;
                case 3387192:
                    if (lowerCase.equals(PendoAbstractRadioButton.ICON_NONE)) {
                        return None.INSTANCE;
                    }
                    return null;
                case 3560296:
                    if (lowerCase.equals("tire")) {
                        return Tire.INSTANCE;
                    }
                    return null;
                case 93819220:
                    if (lowerCase.equals("blank")) {
                        return Blank.INSTANCE;
                    }
                    return null;
                case 98436988:
                    if (lowerCase.equals("glass")) {
                        return Glass.INSTANCE;
                    }
                    return null;
                case 1082596946:
                    if (lowerCase.equals("recored")) {
                        return Recored.INSTANCE;
                    }
                    return null;
                case 1216952910:
                    if (lowerCase.equals("subletpart")) {
                        return SubletPart.INSTANCE;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }
}
