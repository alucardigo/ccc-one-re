package com.cccis.cccone.rfmobilex.fusionai.domainObjects;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Front' uses external variables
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
/* JADX INFO: compiled from: PhotoPredictionClassification.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u0000 K2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001KBC\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010J\u001a\u00020\bR\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010G\u001a\u00020H8F¢\u0006\u0006\u001a\u0004\bG\u0010Ij\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bF¨\u0006L"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "task", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;", "taskLabel", "", "predictionLabel", "attachmentClassificationType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "multiPrediction", "", "<init>", "(Ljava/lang/String;IILcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/util/List;)V", "getRawValue", "()Ljava/lang/Integer;", "getTask", "()Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;", "getTaskLabel", "()Ljava/lang/String;", "getPredictionLabel", "getAttachmentClassificationType", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "getMultiPrediction", "()Ljava/util/List;", "Front", "Rear", "LeftRear", "LeftFront", "Left", "RightRear", "RightFront", "Right", "LeftFender", "RightFender", "LeftQuarterPanel", "RightQuarterPanel", "LicensePlate", "Odometer", "Vin", "Document", "Zoom", "VeryZoom", "FullView", "Dashboard", "DoorInterior", "Seat", "Floor", "CenterConsole", "SteeringWheel", "Headliner", "Airbag", "OilChangeSticker", "Headrest", "Roof", "Wheel", "Tire", "TrunkLid", "Undercarriage", "OffVehiclePart", "Engine", "Windshield", "Nameplate", "FuelGauge", "OdometerAndFuelGauge", "OdometerAndVin", "DoorEdge", "DashPlate", "Other", "isVehicleClassification", "", "()Z", "toDisplayText", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final class PhotoPredictionClassification implements RawRepresentable<Integer> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhotoPredictionClassification[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;
    public static final PhotoPredictionClassification Airbag;
    public static final PhotoPredictionClassification CenterConsole;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final PhotoPredictionClassification DashPlate;
    public static final PhotoPredictionClassification Dashboard;
    public static final PhotoPredictionClassification Document;
    public static final PhotoPredictionClassification DoorEdge;
    public static final PhotoPredictionClassification DoorInterior;
    public static final PhotoPredictionClassification Engine;
    public static final PhotoPredictionClassification Floor;
    public static final PhotoPredictionClassification Front;
    public static final PhotoPredictionClassification FuelGauge;
    public static final PhotoPredictionClassification FullView;
    public static final PhotoPredictionClassification Headliner;
    public static final PhotoPredictionClassification Headrest;
    public static final PhotoPredictionClassification Left;
    public static final PhotoPredictionClassification LeftFender;
    public static final PhotoPredictionClassification LeftFront;
    public static final PhotoPredictionClassification LeftQuarterPanel;
    public static final PhotoPredictionClassification LeftRear;
    public static final PhotoPredictionClassification LicensePlate;
    public static final PhotoPredictionClassification Nameplate;
    public static final PhotoPredictionClassification Odometer;
    public static final PhotoPredictionClassification OdometerAndFuelGauge;
    public static final PhotoPredictionClassification OdometerAndVin;
    public static final PhotoPredictionClassification OffVehiclePart;
    public static final PhotoPredictionClassification OilChangeSticker;
    public static final PhotoPredictionClassification Other;
    public static final PhotoPredictionClassification Rear;
    public static final PhotoPredictionClassification Right;
    public static final PhotoPredictionClassification RightFender;
    public static final PhotoPredictionClassification RightFront;
    public static final PhotoPredictionClassification RightQuarterPanel;
    public static final PhotoPredictionClassification RightRear;
    public static final PhotoPredictionClassification Roof;
    public static final PhotoPredictionClassification Seat;
    public static final PhotoPredictionClassification SteeringWheel;
    public static final PhotoPredictionClassification Tire;
    public static final PhotoPredictionClassification TrunkLid;
    public static final PhotoPredictionClassification Undercarriage;
    public static final PhotoPredictionClassification VeryZoom;
    public static final PhotoPredictionClassification Vin;
    public static final PhotoPredictionClassification Wheel;
    public static final PhotoPredictionClassification Windshield;
    public static final PhotoPredictionClassification Zoom;
    private final AttachmentClassificationType attachmentClassificationType;
    private final List<PhotoPredictionClassification> multiPrediction;
    private final String predictionLabel;
    private final int rawValue;
    private final PredictionTask task;
    private final String taskLabel;

    private static final /* synthetic */ PhotoPredictionClassification[] $values() {
        return new PhotoPredictionClassification[]{Front, Rear, LeftRear, LeftFront, Left, RightRear, RightFront, Right, LeftFender, RightFender, LeftQuarterPanel, RightQuarterPanel, LicensePlate, Odometer, Vin, Document, Zoom, VeryZoom, FullView, Dashboard, DoorInterior, Seat, Floor, CenterConsole, SteeringWheel, Headliner, Airbag, OilChangeSticker, Headrest, Roof, Wheel, Tire, TrunkLid, Undercarriage, OffVehiclePart, Engine, Windshield, Nameplate, FuelGauge, OdometerAndFuelGauge, OdometerAndVin, DoorEdge, DashPlate, Other};
    }

    public static EnumEntries<PhotoPredictionClassification> getEntries() {
        return $ENTRIES;
    }

    public static PhotoPredictionClassification valueOf(String str) {
        return (PhotoPredictionClassification) Enum.valueOf(PhotoPredictionClassification.class, str);
    }

    public static PhotoPredictionClassification[] values() {
        return (PhotoPredictionClassification[]) $VALUES.clone();
    }

    private PhotoPredictionClassification(String str, int i, int i2, PredictionTask predictionTask, String str2, String str3, AttachmentClassificationType attachmentClassificationType, List list) {
        super(str, i);
        this.rawValue = i2;
        this.task = predictionTask;
        this.taskLabel = str2;
        this.predictionLabel = str3;
        this.attachmentClassificationType = attachmentClassificationType;
        this.multiPrediction = list;
    }

    /* synthetic */ PhotoPredictionClassification(String str, int i, int i2, PredictionTask predictionTask, String str2, String str3, AttachmentClassificationType attachmentClassificationType, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, predictionTask, str2, str3, attachmentClassificationType, (i3 & 32) != 0 ? null : list);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }

    public final PredictionTask getTask() {
        return this.task;
    }

    public final String getTaskLabel() {
        return this.taskLabel;
    }

    public final String getPredictionLabel() {
        return this.predictionLabel;
    }

    public final AttachmentClassificationType getAttachmentClassificationType() {
        return this.attachmentClassificationType;
    }

    public final List<PhotoPredictionClassification> getMultiPrediction() {
        return this.multiPrediction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i = 1;
        Front = new PhotoPredictionClassification("Front", 0, i, PredictionTask.Location, "front", "Front", AttachmentClassificationType.Front, null, 32, null);
        int i2 = 2;
        Rear = new PhotoPredictionClassification("Rear", i, i2, PredictionTask.Location, "rear", "Rear", AttachmentClassificationType.Rear, null, 32, null);
        int i3 = 3;
        LeftRear = new PhotoPredictionClassification("LeftRear", i2, i3, PredictionTask.Location, "left_rear", "Left Rear", AttachmentClassificationType.LeftRear, null, 32, null);
        int i4 = 4;
        LeftFront = new PhotoPredictionClassification("LeftFront", i3, i4, PredictionTask.Location, "left_front", "Left Front", AttachmentClassificationType.LeftFront, null, 32, null);
        int i5 = 5;
        Left = new PhotoPredictionClassification("Left", i4, i5, PredictionTask.Location, "left", "Left", AttachmentClassificationType.LeftSide, null, 32, null);
        int i6 = 6;
        RightRear = new PhotoPredictionClassification("RightRear", i5, i6, PredictionTask.Location, "right_rear", "Right Rear", AttachmentClassificationType.RightRear, null, 32, null);
        int i7 = 7;
        RightFront = new PhotoPredictionClassification("RightFront", i6, i7, PredictionTask.Location, "right_front", "Right Front", AttachmentClassificationType.RightFront, null, 32, null);
        int i8 = 8;
        Right = new PhotoPredictionClassification("Right", i7, i8, PredictionTask.Location, "right", "Right", AttachmentClassificationType.RightSide, null, 32, null);
        int i9 = 9;
        LeftFender = new PhotoPredictionClassification("LeftFender", i8, i9, PredictionTask.Location, "left_fender", "Left Fender", AttachmentClassificationType.LeftFender, null, 32, null);
        int i10 = 10;
        RightFender = new PhotoPredictionClassification("RightFender", i9, i10, PredictionTask.Location, "right_fender", "Right Fender", AttachmentClassificationType.RightFender, null, 32, null);
        int i11 = 11;
        LeftQuarterPanel = new PhotoPredictionClassification("LeftQuarterPanel", i10, i11, PredictionTask.Location, "left_QP", "Left QP", AttachmentClassificationType.LeftQuarterPanel, null, 32, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        RightQuarterPanel = new PhotoPredictionClassification("RightQuarterPanel", i11, 12, PredictionTask.Location, "right_QP", "Right QP", AttachmentClassificationType.RightQuarterPanel, null, 32, defaultConstructorMarker);
        int i12 = 13;
        LicensePlate = new PhotoPredictionClassification("LicensePlate", 12, i12, PredictionTask.VehicleInfo, "license_plate", "License Plate", AttachmentClassificationType.LicensePlate, null, 32, null);
        int i13 = 14;
        PhotoPredictionClassification photoPredictionClassification = new PhotoPredictionClassification("Odometer", i12, i13, PredictionTask.VehicleInfo, "odometer", "Odometer", AttachmentClassificationType.Odometer, null, 32, null);
        Odometer = photoPredictionClassification;
        int i14 = 15;
        PhotoPredictionClassification photoPredictionClassification2 = new PhotoPredictionClassification("Vin", i13, i14, PredictionTask.VehicleInfo, "vin", "Vin", AttachmentClassificationType.VinNumber, null, 32, null);
        Vin = photoPredictionClassification2;
        int i15 = 16;
        Document = new PhotoPredictionClassification("Document", i14, i15, PredictionTask.VehicleInfo, "document", "Document", AttachmentClassificationType.Undefined, null, 32, null);
        int i16 = 17;
        Zoom = new PhotoPredictionClassification("Zoom", i15, i16, PredictionTask.ZoomLevel, "zoom", "Zoom", AttachmentClassificationType.Undefined, null, 32, null);
        int i17 = 18;
        VeryZoom = new PhotoPredictionClassification("VeryZoom", i16, i17, PredictionTask.ZoomLevel, "very_zoom", "Very Zoom", AttachmentClassificationType.Undefined, null, 32, null);
        int i18 = 19;
        FullView = new PhotoPredictionClassification("FullView", i17, i18, PredictionTask.ZoomLevel, "full_view", "Full View", AttachmentClassificationType.Undefined, null, 32, null);
        int i19 = 20;
        Dashboard = new PhotoPredictionClassification("Dashboard", i18, i19, PredictionTask.InteriorPanel, "dashboard", "Dashboard", AttachmentClassificationType.Undefined, null, 32, null);
        int i20 = 21;
        DoorInterior = new PhotoPredictionClassification("DoorInterior", i19, i20, PredictionTask.InteriorPanel, "door_interior", "Door Interior", AttachmentClassificationType.Undefined, null, 32, null);
        int i21 = 22;
        Seat = new PhotoPredictionClassification("Seat", i20, i21, PredictionTask.InteriorPanel, "seat", "Seat", AttachmentClassificationType.Undefined, null, 32, 0 == true ? 1 : 0);
        int i22 = 23;
        Floor = new PhotoPredictionClassification("Floor", i21, i22, PredictionTask.InteriorPanel, "floor", "Floor", AttachmentClassificationType.Undefined, null, 32, null);
        int i23 = 24;
        CenterConsole = new PhotoPredictionClassification("CenterConsole", i22, i23, PredictionTask.InteriorPanel, "center_console", "Center Console", AttachmentClassificationType.Undefined, null, 32, defaultConstructorMarker);
        int i24 = 25;
        SteeringWheel = new PhotoPredictionClassification("SteeringWheel", i23, i24, PredictionTask.InteriorPanel, "steering_wheel", "Steering Wheel", AttachmentClassificationType.Undefined, null, 32, null);
        int i25 = 26;
        Headliner = new PhotoPredictionClassification("Headliner", i24, i25, PredictionTask.InteriorPanel, "headliner", "Headliner", AttachmentClassificationType.Undefined, null, 32, null);
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        Airbag = new PhotoPredictionClassification("Airbag", i25, 27, PredictionTask.InteriorPanel, "airbag", "Airbag", AttachmentClassificationType.Undefined, null, 32, defaultConstructorMarker2);
        int i26 = 28;
        OilChangeSticker = new PhotoPredictionClassification("OilChangeSticker", 27, i26, PredictionTask.InteriorPanel, "oil_change_sticker", "Oil Change Sticker", AttachmentClassificationType.OilChangeSticker, null, 32, null);
        int i27 = 29;
        Headrest = new PhotoPredictionClassification("Headrest", i26, i27, PredictionTask.InteriorPanel, "headrest", "Headrest", AttachmentClassificationType.HeadRests, null, 32, null);
        int i28 = 30;
        Roof = new PhotoPredictionClassification("Roof", i27, i28, PredictionTask.OtherExteriorPanel, "roof", "Roof", AttachmentClassificationType.Undefined, null, 32, null);
        int i29 = 31;
        Wheel = new PhotoPredictionClassification("Wheel", i28, i29, PredictionTask.OtherExteriorPanel, "wheel", "Wheel", AttachmentClassificationType.Undefined, null, 32, null);
        int i30 = 32;
        Tire = new PhotoPredictionClassification("Tire", i29, i30, PredictionTask.OtherExteriorPanel, "tire", "Tire", AttachmentClassificationType.Undefined, null, 32, null);
        int i31 = 33;
        TrunkLid = new PhotoPredictionClassification("TrunkLid", i30, i31, PredictionTask.OtherExteriorPanel, "trunk_lid", "Trunk Lid", AttachmentClassificationType.Undefined, null, 32, null);
        int i32 = 34;
        Undercarriage = new PhotoPredictionClassification("Undercarriage", i31, i32, PredictionTask.OtherExteriorPanel, "undercarriage", "Undercarriage", AttachmentClassificationType.Undefined, null, 32, null);
        int i33 = 35;
        OffVehiclePart = new PhotoPredictionClassification("OffVehiclePart", i32, i33, PredictionTask.OtherExteriorPanel, "off_vehicle_part", "Off Vehicle Part", AttachmentClassificationType.Undefined, null, 32, null);
        int i34 = 36;
        Engine = new PhotoPredictionClassification("Engine", i33, i34, PredictionTask.OtherExteriorPanel, "engine", "Engine", AttachmentClassificationType.Undefined, null, 32, null);
        int i35 = 37;
        Windshield = new PhotoPredictionClassification("Windshield", i34, i35, PredictionTask.OtherExteriorPanel, "windshield", "Glass", AttachmentClassificationType.Undefined, null, 32, 0 == true ? 1 : 0);
        int i36 = 38;
        Nameplate = new PhotoPredictionClassification("Nameplate", i35, i36, PredictionTask.OtherExteriorPanel, "nameplate", "Nameplate", AttachmentClassificationType.NamePlate, null, 32, null);
        PhotoPredictionClassification photoPredictionClassification3 = new PhotoPredictionClassification("FuelGauge", i36, 39, PredictionTask.VehicleInfo, "fuel_gauge", "Fuel", AttachmentClassificationType.Fuel, null, 32, defaultConstructorMarker2);
        FuelGauge = photoPredictionClassification3;
        OdometerAndFuelGauge = new PhotoPredictionClassification("OdometerAndFuelGauge", 39, 40, PredictionTask.VehicleInfo, "odometer_and_fuel", "Odometer / Fuel", AttachmentClassificationType.Fuel, CollectionsKt.listOf((Object[]) new PhotoPredictionClassification[]{photoPredictionClassification, photoPredictionClassification3}));
        OdometerAndVin = new PhotoPredictionClassification("OdometerAndVin", 40, 41, PredictionTask.VehicleInfo, "odometer_and_vin", "Odometer / Vin", AttachmentClassificationType.Odometer, CollectionsKt.listOf((Object[]) new PhotoPredictionClassification[]{photoPredictionClassification, photoPredictionClassification2}));
        int i37 = 42;
        DoorEdge = new PhotoPredictionClassification("DoorEdge", 41, i37, PredictionTask.InteriorPanel, "door_edge", "Door Edge", AttachmentClassificationType.Undefined, null, 32, null);
        int i38 = 43;
        DashPlate = new PhotoPredictionClassification("DashPlate", i37, i38, PredictionTask.OtherExteriorPanel, "dash_plate", "Dash Plate", AttachmentClassificationType.DashPlate, null, 32, null);
        Other = new PhotoPredictionClassification("Other", i38, 0, PredictionTask.Location, "na", "Other Photo", AttachmentClassificationType.Undefined, null, 32, null);
        PhotoPredictionClassification[] photoPredictionClassificationArr$values = $values();
        $VALUES = photoPredictionClassificationArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(photoPredictionClassificationArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhotoPredictionClassification._init_$_anonymous_();
            }
        });
    }

    public final boolean isVehicleClassification() {
        return !PhotoPredictionClassificationKt.getNonVehiclePredictionClassificationTypes().contains(this);
    }

    public final String toDisplayText() {
        return name() + " (" + this.attachmentClassificationType.getRawValue() + ")";
    }

    /* JADX INFO: compiled from: PhotoPredictionClassification.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification$Companion;", "", "<init>", "()V", "fromPredictionLabel", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "label", "", "fromTaskLabel", "task", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PredictionTask;", "taskLabel", "serializer", "Lkotlinx/serialization/KSerializer;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) PhotoPredictionClassification.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<PhotoPredictionClassification> serializer() {
            return get$cachedSerializer();
        }

        public final PhotoPredictionClassification fromPredictionLabel(String label) {
            PhotoPredictionClassification next;
            Intrinsics.checkNotNullParameter(label, "label");
            Iterator<PhotoPredictionClassification> it = PhotoPredictionClassification.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getPredictionLabel(), label)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public final PhotoPredictionClassification fromTaskLabel(PredictionTask task, String taskLabel) {
            PhotoPredictionClassification next;
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(taskLabel, "taskLabel");
            Iterator<PhotoPredictionClassification> it = PhotoPredictionClassification.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                PhotoPredictionClassification photoPredictionClassification = next;
                if (photoPredictionClassification.getTask() == task && StringsKt.equals(photoPredictionClassification.getTaskLabel(), taskLabel, true)) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification", values());
    }
}
