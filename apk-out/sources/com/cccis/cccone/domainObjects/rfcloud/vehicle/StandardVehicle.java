package com.cccis.cccone.domainObjects.rfcloud.vehicle;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: StandardVehicle.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 P2\u00020\u0001:\u0002OPB\u008d\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b \u0010!B¡\u0002\b\u0010\u0012\u0006\u0010\"\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010#\u001a\u0004\u0018\u00010$¢\u0006\u0004\b \u0010%J%\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020MH\u0001¢\u0006\u0002\bNR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010'\"\u0004\b-\u0010.R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010'R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010'R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010'R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010'R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010'R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010'R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010'R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010'R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010*\u001a\u0004\b;\u0010)R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010*\u001a\u0004\b<\u0010)R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010*\u001a\u0004\b=\u0010)R\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010'R\u0019\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bA\u0010?R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010'R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010*\u001a\u0004\bC\u0010)R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\n\n\u0002\u0010F\u001a\u0004\bD\u0010E¨\u0006Q"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/StandardVehicle;", "", "standardVehicleId", "", "year", "", "makeName", "makeCode", "modelName", "modelNumber", "modelCode", "bodyStyleName", "bodyStyleCode", "engineName", "engineCode", "typeCode", "regionCode", "motorChapterId", "motorSubId", "description", "partMakeFlags", "partModelFlags", "partEngineFlags", "frameSheetList", "", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/FrameSheet;", "origin", "optionPackageIds", "optionGroupCode", "cccChapterId", "regionValue", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStandardVehicleId", "()Ljava/lang/String;", "getYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMakeName", "getMakeCode", "setMakeCode", "(Ljava/lang/String;)V", "getModelName", "getModelNumber", "getModelCode", "getBodyStyleName", "getBodyStyleCode", "getEngineName", "getEngineCode", "getTypeCode", "getRegionCode", "getMotorChapterId", "getMotorSubId", "getDescription", "getPartMakeFlags", "getPartModelFlags", "getPartEngineFlags", "getFrameSheetList", "()Ljava/util/List;", "getOrigin", "getOptionPackageIds", "getOptionGroupCode", "getCccChapterId", "getRegionValue", "()Ljava/lang/Long;", "Ljava/lang/Long;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final class StandardVehicle {
    private final String bodyStyleCode;
    private final String bodyStyleName;
    private final Integer cccChapterId;
    private final String description;
    private final String engineCode;
    private final String engineName;
    private final List<FrameSheet> frameSheetList;
    private String makeCode;
    private final String makeName;
    private final String modelCode;
    private final String modelName;
    private final String modelNumber;
    private final String motorChapterId;
    private final String motorSubId;
    private final String optionGroupCode;
    private final List<Integer> optionPackageIds;
    private final String origin;
    private final Integer partEngineFlags;
    private final Integer partMakeFlags;
    private final Integer partModelFlags;
    private final String regionCode;
    private final Long regionValue;
    private final String standardVehicleId;
    private final String typeCode;
    private final Integer year;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.vehicle.StandardVehicle$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StandardVehicle._childSerializers$_anonymous_();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.vehicle.StandardVehicle$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StandardVehicle._childSerializers$_anonymous_$0();
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(FrameSheet$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    }

    /* JADX INFO: compiled from: StandardVehicle.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/StandardVehicle$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/StandardVehicle;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<StandardVehicle> serializer() {
            return StandardVehicle$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ StandardVehicle(int i, String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Integer num2, Integer num3, Integer num4, List list, String str16, List list2, String str17, Integer num5, Long l, SerializationConstructorMarker serializationConstructorMarker) {
        if (33554431 != (i & 33554431)) {
            PluginExceptionsKt.throwMissingFieldException(i, 33554431, StandardVehicle$$serializer.INSTANCE.getDescriptor());
        }
        this.standardVehicleId = str;
        this.year = num;
        this.makeName = str2;
        this.makeCode = str3;
        this.modelName = str4;
        this.modelNumber = str5;
        this.modelCode = str6;
        this.bodyStyleName = str7;
        this.bodyStyleCode = str8;
        this.engineName = str9;
        this.engineCode = str10;
        this.typeCode = str11;
        this.regionCode = str12;
        this.motorChapterId = str13;
        this.motorSubId = str14;
        this.description = str15;
        this.partMakeFlags = num2;
        this.partModelFlags = num3;
        this.partEngineFlags = num4;
        this.frameSheetList = list;
        this.origin = str16;
        this.optionPackageIds = list2;
        this.optionGroupCode = str17;
        this.cccChapterId = num5;
        this.regionValue = l;
    }

    public StandardVehicle(String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, Integer num2, Integer num3, Integer num4, List<FrameSheet> list, String str16, List<Integer> list2, String str17, Integer num5, Long l) {
        this.standardVehicleId = str;
        this.year = num;
        this.makeName = str2;
        this.makeCode = str3;
        this.modelName = str4;
        this.modelNumber = str5;
        this.modelCode = str6;
        this.bodyStyleName = str7;
        this.bodyStyleCode = str8;
        this.engineName = str9;
        this.engineCode = str10;
        this.typeCode = str11;
        this.regionCode = str12;
        this.motorChapterId = str13;
        this.motorSubId = str14;
        this.description = str15;
        this.partMakeFlags = num2;
        this.partModelFlags = num3;
        this.partEngineFlags = num4;
        this.frameSheetList = list;
        this.origin = str16;
        this.optionPackageIds = list2;
        this.optionGroupCode = str17;
        this.cccChapterId = num5;
        this.regionValue = l;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(StandardVehicle self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.standardVehicleId);
        output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.year);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.makeName);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.makeCode);
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.modelName);
        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.modelNumber);
        output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.modelCode);
        output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.bodyStyleName);
        output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.bodyStyleCode);
        output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.engineName);
        output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.engineCode);
        output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.typeCode);
        output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.regionCode);
        output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.motorChapterId);
        output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.motorSubId);
        output.encodeNullableSerializableElement(serialDesc, 15, StringSerializer.INSTANCE, self.description);
        output.encodeNullableSerializableElement(serialDesc, 16, IntSerializer.INSTANCE, self.partMakeFlags);
        output.encodeNullableSerializableElement(serialDesc, 17, IntSerializer.INSTANCE, self.partModelFlags);
        output.encodeNullableSerializableElement(serialDesc, 18, IntSerializer.INSTANCE, self.partEngineFlags);
        output.encodeNullableSerializableElement(serialDesc, 19, lazyArr[19].getValue(), self.frameSheetList);
        output.encodeNullableSerializableElement(serialDesc, 20, StringSerializer.INSTANCE, self.origin);
        output.encodeNullableSerializableElement(serialDesc, 21, lazyArr[21].getValue(), self.optionPackageIds);
        output.encodeNullableSerializableElement(serialDesc, 22, StringSerializer.INSTANCE, self.optionGroupCode);
        output.encodeNullableSerializableElement(serialDesc, 23, IntSerializer.INSTANCE, self.cccChapterId);
        output.encodeNullableSerializableElement(serialDesc, 24, LongSerializer.INSTANCE, self.regionValue);
    }

    public final String getStandardVehicleId() {
        return this.standardVehicleId;
    }

    public final Integer getYear() {
        return this.year;
    }

    public final String getMakeName() {
        return this.makeName;
    }

    public final String getMakeCode() {
        return this.makeCode;
    }

    public final void setMakeCode(String str) {
        this.makeCode = str;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getModelNumber() {
        return this.modelNumber;
    }

    public final String getModelCode() {
        return this.modelCode;
    }

    public final String getBodyStyleName() {
        return this.bodyStyleName;
    }

    public final String getBodyStyleCode() {
        return this.bodyStyleCode;
    }

    public final String getEngineName() {
        return this.engineName;
    }

    public final String getEngineCode() {
        return this.engineCode;
    }

    public final String getTypeCode() {
        return this.typeCode;
    }

    public final String getRegionCode() {
        return this.regionCode;
    }

    public final String getMotorChapterId() {
        return this.motorChapterId;
    }

    public final String getMotorSubId() {
        return this.motorSubId;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getPartMakeFlags() {
        return this.partMakeFlags;
    }

    public final Integer getPartModelFlags() {
        return this.partModelFlags;
    }

    public final Integer getPartEngineFlags() {
        return this.partEngineFlags;
    }

    public final List<FrameSheet> getFrameSheetList() {
        return this.frameSheetList;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final List<Integer> getOptionPackageIds() {
        return this.optionPackageIds;
    }

    public final String getOptionGroupCode() {
        return this.optionGroupCode;
    }

    public final Integer getCccChapterId() {
        return this.cccChapterId;
    }

    public final Long getRegionValue() {
        return this.regionValue;
    }
}
