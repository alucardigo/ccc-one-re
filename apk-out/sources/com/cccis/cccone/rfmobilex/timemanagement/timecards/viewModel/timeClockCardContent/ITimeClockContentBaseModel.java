package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: ClockedInContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\b\u0010\b\u001a\u00020\u0000H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "", "id", "", "getId", "()Ljava/lang/String;", "type", "getType", "refresh", "Companion", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ActiveClockedOutContentModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ClockedInContentModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ClockedOutContentModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockErrorContentModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/OnBreakContentModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public interface ITimeClockContentBaseModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    String getId();

    String getType();

    ITimeClockContentBaseModel refresh();

    /* JADX INFO: compiled from: ClockedInContentViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer<ITimeClockContentBaseModel> serializer() {
            return new SealedClassSerializer("com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel", Reflection.getOrCreateKotlinClass(ITimeClockContentBaseModel.class), new KClass[]{Reflection.getOrCreateKotlinClass(ActiveClockedOutContentModel.class), Reflection.getOrCreateKotlinClass(ClockedInContentModel.class), Reflection.getOrCreateKotlinClass(ClockedOutContentModel.class), Reflection.getOrCreateKotlinClass(TimeClockErrorContentModel.class), Reflection.getOrCreateKotlinClass(TimeClockGeofenceErrorContentModel.class), Reflection.getOrCreateKotlinClass(OnBreakContentModel.class)}, new KSerializer[]{ActiveClockedOutContentModel$$serializer.INSTANCE, ClockedInContentModel$$serializer.INSTANCE, ClockedOutContentModel$$serializer.INSTANCE, TimeClockErrorContentModel$$serializer.INSTANCE, TimeClockGeofenceErrorContentModel$$serializer.INSTANCE, OnBreakContentModel$$serializer.INSTANCE}, new Annotation[0]);
        }
    }
}
