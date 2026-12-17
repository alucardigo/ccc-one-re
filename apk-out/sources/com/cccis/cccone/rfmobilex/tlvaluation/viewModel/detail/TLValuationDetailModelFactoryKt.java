package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.format.DateTimeFormat;
import kotlinx.datetime.format.DateTimeFormatBuilder;
import kotlinx.datetime.format.UnicodeKt;

/* JADX INFO: compiled from: TLValuationDetailModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\u0007\u001a\u00020\b*\u00060\tj\u0002`\nH\u0002\u001a\u0014\u0010\u000b\u001a\u00020\b*\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0002\" \u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"LossDateFormat", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDateTime;", "getLossDateFormat$annotations", "()V", "getLossDateFormat", "()Lkotlinx/datetime/format/DateTimeFormat;", "getPickerItemDisplayText", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeProfile;", "left", "count", "", "tlvaluation"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationDetailModelFactoryKt {
    private static final DateTimeFormat<LocalDateTime> LossDateFormat = LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModelFactoryKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return TLValuationDetailModelFactoryKt.LossDateFormat$lambda$0((DateTimeFormatBuilder.WithDateTime) obj);
        }
    });

    public static /* synthetic */ void getLossDateFormat$annotations() {
    }

    static final Unit LossDateFormat$lambda$0(DateTimeFormatBuilder.WithDateTime Format) {
        Intrinsics.checkNotNullParameter(Format, "$this$Format");
        UnicodeKt.byUnicodePattern(Format, "uuuu-M-d");
        return Unit.INSTANCE;
    }

    public static final DateTimeFormat<LocalDateTime> getLossDateFormat() {
        return LossDateFormat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getPickerItemDisplayText(TotalLossIdResponse totalLossIdResponse) {
        String officeShortName = totalLossIdResponse.getOfficeShortName();
        if (officeShortName == null || officeShortName.length() == 0) {
            return totalLossIdResponse.getTotalLossId();
        }
        return left(totalLossIdResponse.getOfficeShortName(), 15) + "-" + totalLossIdResponse.getTotalLossId();
    }

    private static final String left(String str, int i) {
        if (i >= str.length()) {
            return str;
        }
        String strSubstring = str.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
