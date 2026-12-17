package com.cccis.cccone.p002domainobjects;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.views.custom.PendoAbstractRadioButton;

/* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0012\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "Lcom/cccis/cccone/domainobjects/EstimateDescriptionComponent;", "stringLiteral", "", "<init>", "(Ljava/lang/String;)V", "None", "Blank", "BlankOper", "RI", "Repair", "Replace", "Refinish", "RefinishBlend", "Align", "Sublet", "Section", "HeaderOp", "GrpHeader", "RecondReplace", "RecoreReplace", "Overhaul", "PDR", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class EstimateOperationType extends EstimateDescriptionComponent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EstimateOperationType(String stringLiteral) {
        super(stringLiteral);
        Intrinsics.checkNotNullParameter(stringLiteral, "stringLiteral");
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$None;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class None extends EstimateOperationType {
        public static final None INSTANCE = new None();

        private None() {
            super("NONE,None,");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$Blank;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Blank extends EstimateOperationType {
        public static final Blank INSTANCE = new Blank();

        private Blank() {
            super("BLANK,Blank,");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$BlankOper;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class BlankOper extends EstimateOperationType {
        public static final BlankOper INSTANCE = new BlankOper();

        private BlankOper() {
            super("BLANKOPER,Blank,");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$RI;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RI extends EstimateOperationType {
        public static final RI INSTANCE = new RI();

        private RI() {
            super("RI,R&I,R&I");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$Repair;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Repair extends EstimateOperationType {
        public static final Repair INSTANCE = new Repair();

        private Repair() {
            super("REPAIR,Repair,Rpr");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$Replace;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Replace extends EstimateOperationType {
        public static final Replace INSTANCE = new Replace();

        private Replace() {
            super("REPLACE,Replace,Repl");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$Refinish;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Refinish extends EstimateOperationType {
        public static final Refinish INSTANCE = new Refinish();

        private Refinish() {
            super("REFINISH,Refinish,Refn");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$RefinishBlend;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RefinishBlend extends EstimateOperationType {
        public static final RefinishBlend INSTANCE = new RefinishBlend();

        private RefinishBlend() {
            super("REFINISHBLEND,Blend,Blnd");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$Align;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Align extends EstimateOperationType {
        public static final Align INSTANCE = new Align();

        private Align() {
            super("ALIGN,Align,Algn");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$Sublet;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Sublet extends EstimateOperationType {
        public static final Sublet INSTANCE = new Sublet();

        private Sublet() {
            super("SUBLET,Sublet,Subl");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$Section;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Section extends EstimateOperationType {
        public static final Section INSTANCE = new Section();

        private Section() {
            super("SECTION,Section,Sect");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$HeaderOp;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HeaderOp extends EstimateOperationType {
        public static final HeaderOp INSTANCE = new HeaderOp();

        private HeaderOp() {
            super("HEADEROPER,,");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$GrpHeader;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GrpHeader extends EstimateOperationType {
        public static final GrpHeader INSTANCE = new GrpHeader();

        private GrpHeader() {
            super("GRPHEADER,,");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$RecondReplace;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RecondReplace extends EstimateOperationType {
        public static final RecondReplace INSTANCE = new RecondReplace();

        private RecondReplace() {
            super("RECONDREPLACE,Replace,Repl");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$RecoreReplace;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RecoreReplace extends EstimateOperationType {
        public static final RecoreReplace INSTANCE = new RecoreReplace();

        private RecoreReplace() {
            super("RECOREREPLACE,Replace,Repl");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$Overhaul;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Overhaul extends EstimateOperationType {
        public static final Overhaul INSTANCE = new Overhaul();

        private Overhaul() {
            super("BLANCKOVERHAULOPER,Overhaul,");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$PDR;", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "<init>", "()V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PDR extends EstimateOperationType {
        public static final PDR INSTANCE = new PDR();

        private PDR() {
            super("PDR,PDR,PDR");
        }
    }

    /* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateOperationType$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/domainobjects/EstimateOperationType;", "raw", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EstimateOperationType create(String raw) {
            String lowerCase;
            String str;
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
                case -1880286325:
                    if (lowerCase.equals("refinishblend")) {
                        return RefinishBlend.INSTANCE;
                    }
                    return null;
                case -977439822:
                    if (lowerCase.equals("grpheader")) {
                        return GrpHeader.INSTANCE;
                    }
                    return null;
                case -934535283:
                    if (lowerCase.equals("repair")) {
                        return Repair.INSTANCE;
                    }
                    return null;
                case -891536421:
                    if (lowerCase.equals("sublet")) {
                        return Sublet.INSTANCE;
                    }
                    return null;
                case -788559215:
                    if (lowerCase.equals("blanckoverhauloper")) {
                        return Overhaul.INSTANCE;
                    }
                    return null;
                case -719001466:
                    if (lowerCase.equals("refinish")) {
                        return Refinish.INSTANCE;
                    }
                    return null;
                case 3639:
                    if (!lowerCase.equals("ri")) {
                        return null;
                    }
                    return RI.INSTANCE;
                case 110837:
                    if (!lowerCase.equals("r&i")) {
                        return null;
                    }
                    return RI.INSTANCE;
                case 110846:
                    if (lowerCase.equals("pdr")) {
                        return PDR.INSTANCE;
                    }
                    return null;
                case 3387192:
                    str = PendoAbstractRadioButton.ICON_NONE;
                    lowerCase.equals(str);
                    return null;
                case 54863394:
                    if (lowerCase.equals("recorereplace")) {
                        return RecoreReplace.INSTANCE;
                    }
                    return null;
                case 92903173:
                    if (lowerCase.equals("align")) {
                        return Align.INSTANCE;
                    }
                    return null;
                case 93819220:
                    str = "blank";
                    lowerCase.equals(str);
                    return null;
                case 1094496948:
                    if (lowerCase.equals("replace")) {
                        return Replace.INSTANCE;
                    }
                    return null;
                case 1246903615:
                    if (lowerCase.equals("recondreplace")) {
                        return RecondReplace.INSTANCE;
                    }
                    return null;
                case 1648029090:
                    str = "blankoper";
                    lowerCase.equals(str);
                    return null;
                case 1970241253:
                    if (lowerCase.equals("section")) {
                        return Section.INSTANCE;
                    }
                    return null;
                case 1978333787:
                    if (lowerCase.equals("headeroper")) {
                        return HeaderOp.INSTANCE;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }
}
