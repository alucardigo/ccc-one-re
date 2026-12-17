package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: IPunchHistoryItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \b2\u00020\u0001:\u0001\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/IPunchHistoryItem;", "", "id", "", "getId", "()Ljava/lang/String;", "name", "getName", "Companion", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/ClockOutPunchHistoryItemModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryItemModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeGapPunchHistoryItemModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public interface IPunchHistoryItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    String getId();

    String getName();

    /* JADX INFO: compiled from: IPunchHistoryItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/IPunchHistoryItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/IPunchHistoryItem;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer<IPunchHistoryItem> serializer() {
            return new SealedClassSerializer("com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.IPunchHistoryItem", Reflection.getOrCreateKotlinClass(IPunchHistoryItem.class), new KClass[]{Reflection.getOrCreateKotlinClass(ClockOutPunchHistoryItemModel.class), Reflection.getOrCreateKotlinClass(PunchHistoryItemModel.class), Reflection.getOrCreateKotlinClass(TimeGapPunchHistoryItemModel.class)}, new KSerializer[]{ClockOutPunchHistoryItemModel$$serializer.INSTANCE, PunchHistoryItemModel$$serializer.INSTANCE, TimeGapPunchHistoryItemModel$$serializer.INSTANCE}, new Annotation[0]);
        }
    }
}
