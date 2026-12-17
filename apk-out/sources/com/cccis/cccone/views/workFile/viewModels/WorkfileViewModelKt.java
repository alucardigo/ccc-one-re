package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.workfile.assignmentFeature.AssignmentFeature;
import com.cccis.cccone.services.estimating.EaaSError;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import retrofit2.HttpException;

/* JADX INFO: compiled from: WorkfileViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0006\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003¨\u0006\u0007"}, d2 = {"isHttpError", "", "", "(Ljava/lang/Throwable;)Z", "isEaaSError", "isTotalLossFeatureEnabled", "Lcom/cccis/cccone/domainobjects/WorkFile;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileViewModelKt {
    public static final boolean isHttpError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return ExceptionUtilKt.INSTANCE.unwrapExceptionToTypes(th, Reflection.getOrCreateKotlinClass(HttpException.class)) instanceof HttpException;
    }

    public static final boolean isEaaSError(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        return ExceptionUtilKt.INSTANCE.unwrapExceptionToTypes(th, Reflection.getOrCreateKotlinClass(EaaSError.class)) instanceof EaaSError;
    }

    public static final boolean isTotalLossFeatureEnabled(WorkFile workFile) {
        List<String> enabledModels;
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        AssignmentFeature assignmentFeature = workFile.features;
        if (assignmentFeature == null || (enabledModels = assignmentFeature.getEnabledModels()) == null) {
            return false;
        }
        return CollectionUtil.contains(enabledModels, new Predicate() { // from class: com.cccis.cccone.views.workFile.viewModels.WorkfileViewModelKt$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return WorkfileViewModelKt.isTotalLossFeatureEnabled$lambda$0$0$0((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isTotalLossFeatureEnabled$lambda$0$0$0(String str) {
        return StringsKt.equals(AssignmentFeatureCode.PredictTotalLoss.getValue(), str, true);
    }
}
