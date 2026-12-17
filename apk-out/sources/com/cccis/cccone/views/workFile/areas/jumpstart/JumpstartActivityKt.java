package com.cccis.cccone.views.workFile.areas.jumpstart;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import retrofit2.HttpException;

/* JADX INFO: compiled from: JumpstartActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0007\u001a\u00020\b*\u00060\tj\u0002`\n\u001a\r\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"JUMPSTART_IS_ESTIMATE_READY_EXTRA_KEY", "", "JUMPSTART_IS_UNSUPPORTED_EXTRA_KEY", "JUMPSTART_VALIDATION_ERROR_MESSAGE_EXTRA_KEY", "JUMPSTART_VALIDATION_ERROR_TITLE_EXTRA_KEY", "JUMPSTART_REQUEST_CODE", "", "isBadRequest", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Preview_JumpstartActivity", "", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class JumpstartActivityKt {
    public static final String JUMPSTART_IS_ESTIMATE_READY_EXTRA_KEY = "JUMPSTART_IS_ESTIMATE_READY";
    public static final String JUMPSTART_IS_UNSUPPORTED_EXTRA_KEY = "JUMPSTART_IS_UNSUPPORTED";
    public static final int JUMPSTART_REQUEST_CODE = 9001;
    public static final String JUMPSTART_VALIDATION_ERROR_MESSAGE_EXTRA_KEY = "JUMPSTART_VALIDATION_ERROR_MESSAGE";
    public static final String JUMPSTART_VALIDATION_ERROR_TITLE_EXTRA_KEY = "JUMPSTART_VALIDATION_ERROR_TITLE";

    static final Unit Preview_JumpstartActivity$lambda$0(int i, Composer composer, int i2) {
        Preview_JumpstartActivity(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final boolean isBadRequest(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        Throwable thUnwrapExceptionToTypes = ExceptionUtilKt.INSTANCE.unwrapExceptionToTypes(exc, Reflection.getOrCreateKotlinClass(HttpException.class));
        if (ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(thUnwrapExceptionToTypes, Reflection.getOrCreateKotlinClass(HttpException.class))) {
            Intrinsics.checkNotNull(thUnwrapExceptionToTypes, "null cannot be cast to non-null type retrofit2.HttpException");
            if (((HttpException) thUnwrapExceptionToTypes).code() == 400) {
                return true;
            }
        }
        return false;
    }

    public static final void Preview_JumpstartActivity(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1017761743);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_JumpstartActivity)759@36586L128:JumpstartActivity.kt#42i2qw");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1017761743, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.Preview_JumpstartActivity (JumpstartActivity.kt:758)");
            }
            ThemeKt.CCCOneTheme(false, ComposableSingletons$JumpstartActivityKt.INSTANCE.getLambda$1915446987$androidApp(), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivityKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JumpstartActivityKt.Preview_JumpstartActivity$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
