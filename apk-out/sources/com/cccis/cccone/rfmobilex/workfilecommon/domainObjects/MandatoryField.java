package com.cccis.cccone.rfmobilex.workfilecommon.domainObjects;

import com.cccis.cccone.constants.EventNames;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'AdjusterName' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: MandatoryFieldsResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\bI\b\u0086\u0081\u0002\u0018\u0000 K2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001KB'\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJ¨\u0006L"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryField;", "", "category", "", "subCategory", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getSubCategory", "getDisplayName", "AdjusterName", "Appraiser", "FilePriority", "InsuranceAgent", "InsuranceClaimNumber", "InsuranceClaimOfficeCode", "InsuranceCompanyCode", "InsuranceEstimator", "InsuranceLossDate", "InsuranceLossTime", "InsuranceLossType", "InsurancePayer", "InsurancePolicyNumber", "InsurancePolicyNumberExt", "InsurancePrepaidAmount", "InsuredCompanyName", "InsuredFirstName", "InsuredLastName", "TotalLossUserID", "TotalLossZipWhereGaraged", "VehicleBodyStyle", "VehicleEngine", "VehicleExteriorColor", "VehicleHatNumber", "VehicleImpactNote", "VehicleInteriorColor", "VehicleLicenseExpirationDate", "VehicleLicensePlate", "VehicleLicensePlateState", "VehicleMake", "VehicleMileageIn", "VehicleMileageOut", "VehicleModel", "VehicleOptionsTransmission", "VehicleOwnerAddress", "VehicleOwnerAge", "VehicleOwnerCity", "VehicleOwnerCommPreferenceType", "VehicleOwnerCompanyName", "VehicleOwnerEmail", "VehicleOwnerFirstName", "VehicleOwnerGender", "VehicleOwnerLastName", "VehicleOwnerNoteText", "VehicleOwnerPrimaryAddress", "VehicleOwnerPrimaryPhone", "VehicleOwnerPrimaryReferral", "VehicleOwnerSecondaryPhone", "VehicleOwnerSecondaryReferral", "VehicleOwnerState", "VehicleOwnerZip", "VehiclePackage1", "VehiclePackage2", "VehiclePaintCode", "VehiclePrimaryPointOfImpact", "VehiclePriorDamageNote", "VehicleProductionDate", "VehicleSecondaryPointOfImpact", "VehicleTrimCode", "VehicleVehicleCondition", "VehicleVehicleType", "VehicleVin", "VehicleYear", "Companion", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MandatoryField {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MandatoryField[] $VALUES;
    public static final MandatoryField AdjusterName;
    public static final MandatoryField Appraiser;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final MandatoryField FilePriority;
    public static final MandatoryField InsuranceLossDate;
    public static final MandatoryField InsuredLastName;
    public static final MandatoryField TotalLossUserID;
    public static final MandatoryField TotalLossZipWhereGaraged;
    public static final MandatoryField VehicleLicenseExpirationDate;
    public static final MandatoryField VehicleOwnerAge;
    public static final MandatoryField VehicleOwnerPrimaryAddress;
    public static final MandatoryField VehiclePaintCode;
    public static final MandatoryField VehicleYear;
    private final String category;
    private final String displayName;
    private final String subCategory;
    public static final MandatoryField InsuranceAgent = new MandatoryField("InsuranceAgent", 3, "Insurance", null, "Agent", 2, null);
    public static final MandatoryField InsuranceClaimNumber = new MandatoryField("InsuranceClaimNumber", 4, "Insurance", null, "Claim number", 2, null);
    public static final MandatoryField InsuranceClaimOfficeCode = new MandatoryField("InsuranceClaimOfficeCode", 5, "Insurance", null, "Claim office code", 2, null);
    public static final MandatoryField InsuranceCompanyCode = new MandatoryField("InsuranceCompanyCode", 6, "Insurance", null, "Company code", 2, null);
    public static final MandatoryField InsuranceEstimator = new MandatoryField("InsuranceEstimator", 7, "Insurance", null, "Estimator", 2, null);
    public static final MandatoryField InsuranceLossTime = new MandatoryField("InsuranceLossTime", 9, "Insurance", null, "Loss time", 2, null);
    public static final MandatoryField InsuranceLossType = new MandatoryField("InsuranceLossType", 10, "Insurance", null, "Loss type", 2, null);
    public static final MandatoryField InsurancePayer = new MandatoryField("InsurancePayer", 11, "Insurance", null, "Payer", 2, null);
    public static final MandatoryField InsurancePolicyNumber = new MandatoryField("InsurancePolicyNumber", 12, "Insurance", null, "Policy number", 2, null);
    public static final MandatoryField InsurancePolicyNumberExt = new MandatoryField("InsurancePolicyNumberExt", 13, "Insurance", null, "Policy number ext", 2, null);
    public static final MandatoryField InsurancePrepaidAmount = new MandatoryField("InsurancePrepaidAmount", 14, "Insurance", null, "Prepaid amount", 2, 0 == true ? 1 : 0);
    public static final MandatoryField InsuredCompanyName = new MandatoryField("InsuredCompanyName", 15, "Insured", null, "Company name", 2, null);
    public static final MandatoryField InsuredFirstName = new MandatoryField("InsuredFirstName", 16, "Insured", null, "First name", 2, null);
    public static final MandatoryField VehicleBodyStyle = new MandatoryField("VehicleBodyStyle", 20, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Body style", 2, null);
    public static final MandatoryField VehicleEngine = new MandatoryField("VehicleEngine", 21, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Engine", 2, null);
    public static final MandatoryField VehicleExteriorColor = new MandatoryField("VehicleExteriorColor", 22, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Exterior color", 2, null);
    public static final MandatoryField VehicleHatNumber = new MandatoryField("VehicleHatNumber", 23, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Hat number", 2, 0 == true ? 1 : 0);
    public static final MandatoryField VehicleImpactNote = new MandatoryField("VehicleImpactNote", 24, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Impact note", 2, null);
    public static final MandatoryField VehicleInteriorColor = new MandatoryField("VehicleInteriorColor", 25, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Interior color", 2, null);
    public static final MandatoryField VehicleLicensePlate = new MandatoryField("VehicleLicensePlate", 27, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "License plate", 2, null);
    public static final MandatoryField VehicleLicensePlateState = new MandatoryField("VehicleLicensePlateState", 28, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "License plate state", 2, null);
    public static final MandatoryField VehicleMake = new MandatoryField("VehicleMake", 29, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Make", 2, null);
    public static final MandatoryField VehicleMileageIn = new MandatoryField("VehicleMileageIn", 30, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Mileage in", 2, null);
    public static final MandatoryField VehicleMileageOut = new MandatoryField("VehicleMileageOut", 31, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Mileage out", 2, null);
    public static final MandatoryField VehicleModel = new MandatoryField("VehicleModel", 32, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Model", 2, 0 == true ? 1 : 0);
    public static final MandatoryField VehicleOptionsTransmission = new MandatoryField("VehicleOptionsTransmission", 33, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, EventNames.Categories.EVENT_CATEGORY_VEHICLE_OPTIONS, "Transmission");
    public static final MandatoryField VehicleOwnerAddress = new MandatoryField("VehicleOwnerAddress", 34, "VehicleOwner", null, "Address", 2, null);
    public static final MandatoryField VehicleOwnerCity = new MandatoryField("VehicleOwnerCity", 36, "VehicleOwner", null, "City", 2, null);
    public static final MandatoryField VehicleOwnerCommPreferenceType = new MandatoryField("VehicleOwnerCommPreferenceType", 37, "VehicleOwner", null, "Communication preference type", 2, null);
    public static final MandatoryField VehicleOwnerCompanyName = new MandatoryField("VehicleOwnerCompanyName", 38, "VehicleOwner", null, "Company name", 2, null);
    public static final MandatoryField VehicleOwnerEmail = new MandatoryField("VehicleOwnerEmail", 39, "VehicleOwner", null, "Email", 2, null);
    public static final MandatoryField VehicleOwnerFirstName = new MandatoryField("VehicleOwnerFirstName", 40, "VehicleOwner", null, "First name", 2, null);
    public static final MandatoryField VehicleOwnerGender = new MandatoryField("VehicleOwnerGender", 41, "VehicleOwner", null, "Gender", 2, 0 == true ? 1 : 0);
    public static final MandatoryField VehicleOwnerLastName = new MandatoryField("VehicleOwnerLastName", 42, "VehicleOwner", null, "Last name", 2, null);
    public static final MandatoryField VehicleOwnerNoteText = new MandatoryField("VehicleOwnerNoteText", 43, "VehicleOwner", null, "Note text", 2, null);
    public static final MandatoryField VehicleOwnerPrimaryPhone = new MandatoryField("VehicleOwnerPrimaryPhone", 45, "VehicleOwner", null, "Primary phone", 2, null);
    public static final MandatoryField VehicleOwnerPrimaryReferral = new MandatoryField("VehicleOwnerPrimaryReferral", 46, "VehicleOwner", null, "Primary referral", 2, null);
    public static final MandatoryField VehicleOwnerSecondaryPhone = new MandatoryField("VehicleOwnerSecondaryPhone", 47, "VehicleOwner", null, "Secondary phone", 2, null);
    public static final MandatoryField VehicleOwnerSecondaryReferral = new MandatoryField("VehicleOwnerSecondaryReferral", 48, "VehicleOwner", null, "Secondary referral", 2, null);
    public static final MandatoryField VehicleOwnerState = new MandatoryField("VehicleOwnerState", 49, "VehicleOwner", null, "State", 2, null);
    public static final MandatoryField VehicleOwnerZip = new MandatoryField("VehicleOwnerZip", 50, "VehicleOwner", null, "Zip", 2, 0 == true ? 1 : 0);
    public static final MandatoryField VehiclePackage1 = new MandatoryField("VehiclePackage1", 51, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Package1", 2, null);
    public static final MandatoryField VehiclePackage2 = new MandatoryField("VehiclePackage2", 52, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Package2", 2, null);
    public static final MandatoryField VehiclePrimaryPointOfImpact = new MandatoryField("VehiclePrimaryPointOfImpact", 54, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Primary point of impact", 2, null);
    public static final MandatoryField VehiclePriorDamageNote = new MandatoryField("VehiclePriorDamageNote", 55, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Prior damage note", 2, null);
    public static final MandatoryField VehicleProductionDate = new MandatoryField("VehicleProductionDate", 56, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Production date", 2, null);
    public static final MandatoryField VehicleSecondaryPointOfImpact = new MandatoryField("VehicleSecondaryPointOfImpact", 57, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Secondary point of impact", 2, null);
    public static final MandatoryField VehicleTrimCode = new MandatoryField("VehicleTrimCode", 58, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Trim code", 2, null);
    public static final MandatoryField VehicleVehicleCondition = new MandatoryField("VehicleVehicleCondition", 59, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Vehicle condition", 2, 0 == true ? 1 : 0);
    public static final MandatoryField VehicleVehicleType = new MandatoryField("VehicleVehicleType", 60, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Vehicle type", 2, null);
    public static final MandatoryField VehicleVin = new MandatoryField("VehicleVin", 61, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Vin", 2, null);

    private static final /* synthetic */ MandatoryField[] $values() {
        return new MandatoryField[]{AdjusterName, Appraiser, FilePriority, InsuranceAgent, InsuranceClaimNumber, InsuranceClaimOfficeCode, InsuranceCompanyCode, InsuranceEstimator, InsuranceLossDate, InsuranceLossTime, InsuranceLossType, InsurancePayer, InsurancePolicyNumber, InsurancePolicyNumberExt, InsurancePrepaidAmount, InsuredCompanyName, InsuredFirstName, InsuredLastName, TotalLossUserID, TotalLossZipWhereGaraged, VehicleBodyStyle, VehicleEngine, VehicleExteriorColor, VehicleHatNumber, VehicleImpactNote, VehicleInteriorColor, VehicleLicenseExpirationDate, VehicleLicensePlate, VehicleLicensePlateState, VehicleMake, VehicleMileageIn, VehicleMileageOut, VehicleModel, VehicleOptionsTransmission, VehicleOwnerAddress, VehicleOwnerAge, VehicleOwnerCity, VehicleOwnerCommPreferenceType, VehicleOwnerCompanyName, VehicleOwnerEmail, VehicleOwnerFirstName, VehicleOwnerGender, VehicleOwnerLastName, VehicleOwnerNoteText, VehicleOwnerPrimaryAddress, VehicleOwnerPrimaryPhone, VehicleOwnerPrimaryReferral, VehicleOwnerSecondaryPhone, VehicleOwnerSecondaryReferral, VehicleOwnerState, VehicleOwnerZip, VehiclePackage1, VehiclePackage2, VehiclePaintCode, VehiclePrimaryPointOfImpact, VehiclePriorDamageNote, VehicleProductionDate, VehicleSecondaryPointOfImpact, VehicleTrimCode, VehicleVehicleCondition, VehicleVehicleType, VehicleVin, VehicleYear};
    }

    public static EnumEntries<MandatoryField> getEntries() {
        return $ENTRIES;
    }

    public static MandatoryField valueOf(String str) {
        return (MandatoryField) Enum.valueOf(MandatoryField.class, str);
    }

    public static MandatoryField[] values() {
        return (MandatoryField[]) $VALUES.clone();
    }

    private MandatoryField(String str, int i, String str2, String str3, String str4) {
        super(str, i);
        this.category = str2;
        this.subCategory = str3;
        this.displayName = str4;
    }

    /* synthetic */ MandatoryField(String str, int i, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, (i2 & 2) != 0 ? null : str3, str4);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getSubCategory() {
        return this.subCategory;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String str = null;
        AdjusterName = new MandatoryField("AdjusterName", 0, "Adjuster", str, "Name", 2, null);
        String str2 = null;
        Appraiser = new MandatoryField("Appraiser", 1, str, str2, "Appraiser", 2, null);
        FilePriority = new MandatoryField("FilePriority", 2, str2, null, "File priority", 2, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        InsuranceLossDate = new MandatoryField("InsuranceLossDate", 8, "Insurance", null, "Loss date", 2, defaultConstructorMarker);
        InsuredLastName = new MandatoryField("InsuredLastName", 17, "Insured", null, "Last name", 2, defaultConstructorMarker);
        String str3 = null;
        TotalLossUserID = new MandatoryField("TotalLossUserID", 18, null, str3, "Total Loss user id", 2, null);
        TotalLossZipWhereGaraged = new MandatoryField("TotalLossZipWhereGaraged", 19, str3, null, "Total loss zip where garaged", 2, null);
        VehicleLicenseExpirationDate = new MandatoryField("VehicleLicenseExpirationDate", 26, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "License expiration date", 2, defaultConstructorMarker);
        VehicleOwnerAge = new MandatoryField("VehicleOwnerAge", 35, "VehicleOwner", null, "Age", 2, defaultConstructorMarker);
        VehicleOwnerPrimaryAddress = new MandatoryField("VehicleOwnerPrimaryAddress", 44, "VehicleOwner", null, "Primary address", 2, defaultConstructorMarker);
        VehiclePaintCode = new MandatoryField("VehiclePaintCode", 53, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Paint code", 2, defaultConstructorMarker);
        VehicleYear = new MandatoryField("VehicleYear", 62, EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, null, "Year", 2, defaultConstructorMarker);
        MandatoryField[] mandatoryFieldArr$values = $values();
        $VALUES = mandatoryFieldArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mandatoryFieldArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: MandatoryFieldsResponse.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryField$Companion;", "", "<init>", "()V", "fromString", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryField;", "value", "", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MandatoryField fromString(String value) {
            String subCategory;
            Intrinsics.checkNotNullParameter(value, "value");
            List listSplit$default = StringsKt.split$default((CharSequence) value, new char[]{'.'}, false, 0, 6, (Object) null);
            int size = listSplit$default.size();
            MandatoryField mandatoryField = null;
            if (size == 2) {
                String string = (String) listSplit$default.get(0);
                if (string.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    String strValueOf = String.valueOf(string.charAt(0));
                    Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                    String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    sb.append((Object) upperCase);
                    String strSubstring = string.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    string = sb.toString();
                }
                String string2 = (String) listSplit$default.get(1);
                if (string2.length() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    String strValueOf2 = String.valueOf(string2.charAt(0));
                    Intrinsics.checkNotNull(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                    String upperCase2 = strValueOf2.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    sb2.append((Object) upperCase2);
                    String strSubstring2 = string2.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    sb2.append(strSubstring2);
                    string2 = sb2.toString();
                }
                String str = string + string2;
                for (MandatoryField mandatoryField2 : MandatoryField.getEntries()) {
                    MandatoryField mandatoryField3 = mandatoryField2;
                    if (StringsKt.equals(mandatoryField3.getCategory(), (String) listSplit$default.get(0), true) && mandatoryField3.getSubCategory() == null && StringsKt.equals(mandatoryField3.name(), str, true)) {
                        mandatoryField = mandatoryField2;
                        break;
                    }
                }
                return mandatoryField;
            }
            if (size == 3) {
                String string3 = (String) listSplit$default.get(0);
                if (string3.length() > 0) {
                    StringBuilder sb3 = new StringBuilder();
                    String strValueOf3 = String.valueOf(string3.charAt(0));
                    Intrinsics.checkNotNull(strValueOf3, "null cannot be cast to non-null type java.lang.String");
                    String upperCase3 = strValueOf3.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                    sb3.append((Object) upperCase3);
                    String strSubstring3 = string3.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    sb3.append(strSubstring3);
                    string3 = sb3.toString();
                }
                String string4 = (String) listSplit$default.get(1);
                if (string4.length() > 0) {
                    StringBuilder sb4 = new StringBuilder();
                    String strValueOf4 = String.valueOf(string4.charAt(0));
                    Intrinsics.checkNotNull(strValueOf4, "null cannot be cast to non-null type java.lang.String");
                    String upperCase4 = strValueOf4.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                    sb4.append((Object) upperCase4);
                    String strSubstring4 = string4.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                    sb4.append(strSubstring4);
                    string4 = sb4.toString();
                }
                String string5 = (String) listSplit$default.get(2);
                if (string5.length() > 0) {
                    StringBuilder sb5 = new StringBuilder();
                    String strValueOf5 = String.valueOf(string5.charAt(0));
                    Intrinsics.checkNotNull(strValueOf5, "null cannot be cast to non-null type java.lang.String");
                    String upperCase5 = strValueOf5.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase5, "toUpperCase(...)");
                    sb5.append((Object) upperCase5);
                    String strSubstring5 = string5.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                    sb5.append(strSubstring5);
                    string5 = sb5.toString();
                }
                String str2 = string3 + string4 + string5;
                for (MandatoryField mandatoryField4 : MandatoryField.getEntries()) {
                    MandatoryField mandatoryField5 = mandatoryField4;
                    if (StringsKt.equals(mandatoryField5.getCategory(), (String) listSplit$default.get(0), true) && (subCategory = mandatoryField5.getSubCategory()) != null && StringsKt.equals(subCategory, (String) listSplit$default.get(1), true) && StringsKt.equals(mandatoryField5.name(), str2, true)) {
                        mandatoryField = mandatoryField4;
                        break;
                    }
                }
                return mandatoryField;
            }
            for (MandatoryField mandatoryField6 : MandatoryField.getEntries()) {
                if (StringsKt.equals(mandatoryField6.name(), value, true)) {
                    mandatoryField = mandatoryField6;
                    break;
                }
            }
            return mandatoryField;
        }
    }
}
