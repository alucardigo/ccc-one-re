package com.cccis.cccone.rfmobilex.workfilecommon.photoDetail;

import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase$$serializer;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: PhotoDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 U2\u00020\u0001:\u0002TUBÓ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\t\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a0\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dBë\u0001\b\u0010\u0012\u0006\u0010\u001e\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\u0018\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a\u0018\u00010\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u000e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\u001c\u0010!J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010;\u001a\u00020\fHÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00060\tHÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005HÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0015\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a0\u0019HÆ\u0003J\t\u0010F\u001a\u00020\u000eHÆ\u0003Jç\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a0\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u000eHÆ\u0001J\u0014\u0010H\u001a\u00020\u000e2\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010J\u001a\u00020\fHÖ\u0081\u0004J\n\u0010K\u001a\u00020\u0006HÖ\u0081\u0004J%\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u00002\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020RH\u0001¢\u0006\u0002\bSR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010+R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a0\u0019¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u001b\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010+¨\u0006V"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel;", "", "photo", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;", "name", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "", "notes", "repairPhase", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairPhase;", "fuel", "", "isFuelEnabled", "", "licensePlateNumber", "licensePlateStateCode", "licensePlateExpirationDate", "Lkotlinx/datetime/LocalDateTime;", "mileage", "photoTimeStamp", "detectedPanelsDisplay", "photoInformationLine1", "photoInformationLine2", "shareItems", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "isDirty", "<init>", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;IZLcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;IZLcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPhoto", "()Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;", "getName", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "getNotes", "getRepairPhase", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "getFuel", "()I", "()Z", "getLicensePlateNumber", "getLicensePlateStateCode", "getLicensePlateExpirationDate", "getMileage", "getPhotoTimeStamp", "()Ljava/lang/String;", "getDetectedPanelsDisplay", "getPhotoInformationLine1", "getPhotoInformationLine2", "getShareItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$workfileCommon", "$serializer", "Companion", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PhotoDetailModel {
    private final String detectedPanelsDisplay;
    private final int fuel;
    private final boolean isDirty;
    private final boolean isFuelEnabled;
    private final FormFieldProperty<LocalDateTime> licensePlateExpirationDate;
    private final FormFieldProperty<String> licensePlateNumber;
    private final DropDownFieldProperty<String> licensePlateStateCode;
    private final FormFieldProperty<Integer> mileage;
    private final FormFieldProperty<String> name;
    private final FormFieldProperty<String> notes;
    private final WorkfilePhotoModel photo;
    private final String photoInformationLine1;
    private final String photoInformationLine2;
    private final String photoTimeStamp;
    private final DropDownFieldProperty<RepairPhase> repairPhase;
    private final List<PickerItem<Boolean>> shareItems;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoDetailModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoDetailModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoDetailModel._childSerializers$_anonymous_$1();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoDetailModel._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoDetailModel._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoDetailModel._childSerializers$_anonymous_$4();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoDetailModel._childSerializers$_anonymous_$5();
        }
    }), null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoDetailModel._childSerializers$_anonymous_$6();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return DropDownFieldProperty.INSTANCE.serializer(RepairPhase$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return DropDownFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return FormFieldProperty.INSTANCE.serializer(LocalDateTimeSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return FormFieldProperty.INSTANCE.serializer(IntSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return new ArrayListSerializer(PickerItem.INSTANCE.serializer(BooleanSerializer.INSTANCE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoDetailModel copy$default(PhotoDetailModel photoDetailModel, WorkfilePhotoModel workfilePhotoModel, FormFieldProperty formFieldProperty, FormFieldProperty formFieldProperty2, DropDownFieldProperty dropDownFieldProperty, int i, boolean z, FormFieldProperty formFieldProperty3, DropDownFieldProperty dropDownFieldProperty2, FormFieldProperty formFieldProperty4, FormFieldProperty formFieldProperty5, String str, String str2, String str3, String str4, List list, boolean z2, int i2, Object obj) {
        WorkfilePhotoModel workfilePhotoModel2 = (i2 & 1) != 0 ? photoDetailModel.photo : workfilePhotoModel;
        return photoDetailModel.copy(workfilePhotoModel2, (i2 & 2) != 0 ? photoDetailModel.name : formFieldProperty, (i2 & 4) != 0 ? photoDetailModel.notes : formFieldProperty2, (i2 & 8) != 0 ? photoDetailModel.repairPhase : dropDownFieldProperty, (i2 & 16) != 0 ? photoDetailModel.fuel : i, (i2 & 32) != 0 ? photoDetailModel.isFuelEnabled : z, (i2 & 64) != 0 ? photoDetailModel.licensePlateNumber : formFieldProperty3, (i2 & 128) != 0 ? photoDetailModel.licensePlateStateCode : dropDownFieldProperty2, (i2 & 256) != 0 ? photoDetailModel.licensePlateExpirationDate : formFieldProperty4, (i2 & 512) != 0 ? photoDetailModel.mileage : formFieldProperty5, (i2 & 1024) != 0 ? photoDetailModel.photoTimeStamp : str, (i2 & 2048) != 0 ? photoDetailModel.detectedPanelsDisplay : str2, (i2 & 4096) != 0 ? photoDetailModel.photoInformationLine1 : str3, (i2 & 8192) != 0 ? photoDetailModel.photoInformationLine2 : str4, (i2 & 16384) != 0 ? photoDetailModel.shareItems : list, (i2 & 32768) != 0 ? photoDetailModel.isDirty : z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkfilePhotoModel getPhoto() {
        return this.photo;
    }

    public final FormFieldProperty<Integer> component10() {
        return this.mileage;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPhotoTimeStamp() {
        return this.photoTimeStamp;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDetectedPanelsDisplay() {
        return this.detectedPanelsDisplay;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPhotoInformationLine1() {
        return this.photoInformationLine1;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPhotoInformationLine2() {
        return this.photoInformationLine2;
    }

    public final List<PickerItem<Boolean>> component15() {
        return this.shareItems;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsDirty() {
        return this.isDirty;
    }

    public final FormFieldProperty<String> component2() {
        return this.name;
    }

    public final FormFieldProperty<String> component3() {
        return this.notes;
    }

    public final DropDownFieldProperty<RepairPhase> component4() {
        return this.repairPhase;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFuel() {
        return this.fuel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsFuelEnabled() {
        return this.isFuelEnabled;
    }

    public final FormFieldProperty<String> component7() {
        return this.licensePlateNumber;
    }

    public final DropDownFieldProperty<String> component8() {
        return this.licensePlateStateCode;
    }

    public final FormFieldProperty<LocalDateTime> component9() {
        return this.licensePlateExpirationDate;
    }

    public final PhotoDetailModel copy(WorkfilePhotoModel photo, FormFieldProperty<String> name, FormFieldProperty<String> notes, DropDownFieldProperty<RepairPhase> repairPhase, int fuel, boolean isFuelEnabled, FormFieldProperty<String> licensePlateNumber, DropDownFieldProperty<String> licensePlateStateCode, FormFieldProperty<LocalDateTime> licensePlateExpirationDate, FormFieldProperty<Integer> mileage, String photoTimeStamp, String detectedPanelsDisplay, String photoInformationLine1, String photoInformationLine2, List<PickerItem<Boolean>> shareItems, boolean isDirty) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(repairPhase, "repairPhase");
        Intrinsics.checkNotNullParameter(licensePlateNumber, "licensePlateNumber");
        Intrinsics.checkNotNullParameter(licensePlateStateCode, "licensePlateStateCode");
        Intrinsics.checkNotNullParameter(licensePlateExpirationDate, "licensePlateExpirationDate");
        Intrinsics.checkNotNullParameter(mileage, "mileage");
        Intrinsics.checkNotNullParameter(shareItems, "shareItems");
        return new PhotoDetailModel(photo, name, notes, repairPhase, fuel, isFuelEnabled, licensePlateNumber, licensePlateStateCode, licensePlateExpirationDate, mileage, photoTimeStamp, detectedPanelsDisplay, photoInformationLine1, photoInformationLine2, shareItems, isDirty);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoDetailModel)) {
            return false;
        }
        PhotoDetailModel photoDetailModel = (PhotoDetailModel) other;
        return Intrinsics.areEqual(this.photo, photoDetailModel.photo) && Intrinsics.areEqual(this.name, photoDetailModel.name) && Intrinsics.areEqual(this.notes, photoDetailModel.notes) && Intrinsics.areEqual(this.repairPhase, photoDetailModel.repairPhase) && this.fuel == photoDetailModel.fuel && this.isFuelEnabled == photoDetailModel.isFuelEnabled && Intrinsics.areEqual(this.licensePlateNumber, photoDetailModel.licensePlateNumber) && Intrinsics.areEqual(this.licensePlateStateCode, photoDetailModel.licensePlateStateCode) && Intrinsics.areEqual(this.licensePlateExpirationDate, photoDetailModel.licensePlateExpirationDate) && Intrinsics.areEqual(this.mileage, photoDetailModel.mileage) && Intrinsics.areEqual(this.photoTimeStamp, photoDetailModel.photoTimeStamp) && Intrinsics.areEqual(this.detectedPanelsDisplay, photoDetailModel.detectedPanelsDisplay) && Intrinsics.areEqual(this.photoInformationLine1, photoDetailModel.photoInformationLine1) && Intrinsics.areEqual(this.photoInformationLine2, photoDetailModel.photoInformationLine2) && Intrinsics.areEqual(this.shareItems, photoDetailModel.shareItems) && this.isDirty == photoDetailModel.isDirty;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.photo.hashCode() * 31) + this.name.hashCode()) * 31) + this.notes.hashCode()) * 31) + this.repairPhase.hashCode()) * 31) + Integer.hashCode(this.fuel)) * 31) + Boolean.hashCode(this.isFuelEnabled)) * 31) + this.licensePlateNumber.hashCode()) * 31) + this.licensePlateStateCode.hashCode()) * 31) + this.licensePlateExpirationDate.hashCode()) * 31) + this.mileage.hashCode()) * 31;
        String str = this.photoTimeStamp;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.detectedPanelsDisplay;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.photoInformationLine1;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.photoInformationLine2;
        return ((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.shareItems.hashCode()) * 31) + Boolean.hashCode(this.isDirty);
    }

    public String toString() {
        return "PhotoDetailModel(photo=" + this.photo + ", name=" + this.name + ", notes=" + this.notes + ", repairPhase=" + this.repairPhase + ", fuel=" + this.fuel + ", isFuelEnabled=" + this.isFuelEnabled + ", licensePlateNumber=" + this.licensePlateNumber + ", licensePlateStateCode=" + this.licensePlateStateCode + ", licensePlateExpirationDate=" + this.licensePlateExpirationDate + ", mileage=" + this.mileage + ", photoTimeStamp=" + this.photoTimeStamp + ", detectedPanelsDisplay=" + this.detectedPanelsDisplay + ", photoInformationLine1=" + this.photoInformationLine1 + ", photoInformationLine2=" + this.photoInformationLine2 + ", shareItems=" + this.shareItems + ", isDirty=" + this.isDirty + ")";
    }

    /* JADX INFO: compiled from: PhotoDetailModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PhotoDetailModel> serializer() {
            return PhotoDetailModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PhotoDetailModel(int i, WorkfilePhotoModel workfilePhotoModel, FormFieldProperty formFieldProperty, FormFieldProperty formFieldProperty2, DropDownFieldProperty dropDownFieldProperty, int i2, boolean z, FormFieldProperty formFieldProperty3, DropDownFieldProperty dropDownFieldProperty2, FormFieldProperty formFieldProperty4, FormFieldProperty formFieldProperty5, String str, String str2, String str3, String str4, List list, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (17359 != (i & 17359)) {
            PluginExceptionsKt.throwMissingFieldException(i, 17359, PhotoDetailModel$$serializer.INSTANCE.getDescriptor());
        }
        this.photo = workfilePhotoModel;
        this.name = formFieldProperty;
        this.notes = formFieldProperty2;
        this.repairPhase = dropDownFieldProperty;
        if ((i & 16) == 0) {
            this.fuel = -1;
        } else {
            this.fuel = i2;
        }
        if ((i & 32) == 0) {
            this.isFuelEnabled = true;
        } else {
            this.isFuelEnabled = z;
        }
        this.licensePlateNumber = formFieldProperty3;
        this.licensePlateStateCode = dropDownFieldProperty2;
        this.licensePlateExpirationDate = formFieldProperty4;
        this.mileage = formFieldProperty5;
        if ((i & 1024) == 0) {
            this.photoTimeStamp = null;
        } else {
            this.photoTimeStamp = str;
        }
        if ((i & 2048) == 0) {
            this.detectedPanelsDisplay = null;
        } else {
            this.detectedPanelsDisplay = str2;
        }
        if ((i & 4096) == 0) {
            this.photoInformationLine1 = null;
        } else {
            this.photoInformationLine1 = str3;
        }
        if ((i & 8192) == 0) {
            this.photoInformationLine2 = null;
        } else {
            this.photoInformationLine2 = str4;
        }
        this.shareItems = list;
        this.isDirty = (i & 32768) == 0 ? false : z2;
    }

    public PhotoDetailModel(WorkfilePhotoModel photo, FormFieldProperty<String> name, FormFieldProperty<String> notes, DropDownFieldProperty<RepairPhase> repairPhase, int i, boolean z, FormFieldProperty<String> licensePlateNumber, DropDownFieldProperty<String> licensePlateStateCode, FormFieldProperty<LocalDateTime> licensePlateExpirationDate, FormFieldProperty<Integer> mileage, String str, String str2, String str3, String str4, List<PickerItem<Boolean>> shareItems, boolean z2) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(repairPhase, "repairPhase");
        Intrinsics.checkNotNullParameter(licensePlateNumber, "licensePlateNumber");
        Intrinsics.checkNotNullParameter(licensePlateStateCode, "licensePlateStateCode");
        Intrinsics.checkNotNullParameter(licensePlateExpirationDate, "licensePlateExpirationDate");
        Intrinsics.checkNotNullParameter(mileage, "mileage");
        Intrinsics.checkNotNullParameter(shareItems, "shareItems");
        this.photo = photo;
        this.name = name;
        this.notes = notes;
        this.repairPhase = repairPhase;
        this.fuel = i;
        this.isFuelEnabled = z;
        this.licensePlateNumber = licensePlateNumber;
        this.licensePlateStateCode = licensePlateStateCode;
        this.licensePlateExpirationDate = licensePlateExpirationDate;
        this.mileage = mileage;
        this.photoTimeStamp = str;
        this.detectedPanelsDisplay = str2;
        this.photoInformationLine1 = str3;
        this.photoInformationLine2 = str4;
        this.shareItems = shareItems;
        this.isDirty = z2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$workfileCommon(PhotoDetailModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, WorkfilePhotoModel$$serializer.INSTANCE, self.photo);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.name);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.notes);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.repairPhase);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.fuel != -1) {
            output.encodeIntElement(serialDesc, 4, self.fuel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !self.isFuelEnabled) {
            output.encodeBooleanElement(serialDesc, 5, self.isFuelEnabled);
        }
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.licensePlateNumber);
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.licensePlateStateCode);
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.licensePlateExpirationDate);
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.mileage);
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.photoTimeStamp != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.photoTimeStamp);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.detectedPanelsDisplay != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.detectedPanelsDisplay);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.photoInformationLine1 != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.photoInformationLine1);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.photoInformationLine2 != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.photoInformationLine2);
        }
        output.encodeSerializableElement(serialDesc, 14, lazyArr[14].getValue(), self.shareItems);
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.isDirty) {
            output.encodeBooleanElement(serialDesc, 15, self.isDirty);
        }
    }

    public /* synthetic */ PhotoDetailModel(WorkfilePhotoModel workfilePhotoModel, FormFieldProperty formFieldProperty, FormFieldProperty formFieldProperty2, DropDownFieldProperty dropDownFieldProperty, int i, boolean z, FormFieldProperty formFieldProperty3, DropDownFieldProperty dropDownFieldProperty2, FormFieldProperty formFieldProperty4, FormFieldProperty formFieldProperty5, String str, String str2, String str3, String str4, List list, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(workfilePhotoModel, formFieldProperty, formFieldProperty2, dropDownFieldProperty, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? true : z, formFieldProperty3, dropDownFieldProperty2, formFieldProperty4, formFieldProperty5, (i2 & 1024) != 0 ? null : str, (i2 & 2048) != 0 ? null : str2, (i2 & 4096) != 0 ? null : str3, (i2 & 8192) != 0 ? null : str4, list, (i2 & 32768) != 0 ? false : z2);
    }

    public final WorkfilePhotoModel getPhoto() {
        return this.photo;
    }

    public final FormFieldProperty<String> getName() {
        return this.name;
    }

    public final FormFieldProperty<String> getNotes() {
        return this.notes;
    }

    public final DropDownFieldProperty<RepairPhase> getRepairPhase() {
        return this.repairPhase;
    }

    public final int getFuel() {
        return this.fuel;
    }

    public final boolean isFuelEnabled() {
        return this.isFuelEnabled;
    }

    public final FormFieldProperty<String> getLicensePlateNumber() {
        return this.licensePlateNumber;
    }

    public final DropDownFieldProperty<String> getLicensePlateStateCode() {
        return this.licensePlateStateCode;
    }

    public final FormFieldProperty<LocalDateTime> getLicensePlateExpirationDate() {
        return this.licensePlateExpirationDate;
    }

    public final FormFieldProperty<Integer> getMileage() {
        return this.mileage;
    }

    public final String getPhotoTimeStamp() {
        return this.photoTimeStamp;
    }

    public final String getDetectedPanelsDisplay() {
        return this.detectedPanelsDisplay;
    }

    public final String getPhotoInformationLine1() {
        return this.photoInformationLine1;
    }

    public final String getPhotoInformationLine2() {
        return this.photoInformationLine2;
    }

    public final List<PickerItem<Boolean>> getShareItems() {
        return this.shareItems;
    }

    public final boolean isDirty() {
        return this.isDirty;
    }
}
