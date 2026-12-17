package com.cccis.cccone.views.workFile.common.photoViewer;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.CheckKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.cccis.cccone.app.camera.fusionai.FusionAICameraViewKt;
import com.cccis.cccone.app.ui.compose.ComposeRememberingKt;
import com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerIndicatorPlacement;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.DeleteAttachmentResult;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel;
import com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt;
import com.cccis.cccone.xrfmobile.core.networking.INetworkConnectivityService;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.framework.core.android.net.HttpStatusCodes;
import com.cccis.framework.core.android.tools.KeyboardUtil;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0081\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b2\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000bH\u0007¢\u0006\u0002\u0010\u0011\u001a@\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010\u001c\u001aK\u0010\u001d\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001e0!0 2\u0018\u0010\"\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001e0!\u0012\u0004\u0012\u00020\u00010\u000b2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010#\u001a+\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010)¨\u0006*²\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002²\u0006\u0010\u0010-\u001a\b\u0012\u0004\u0012\u00020.0 X\u008a\u0084\u0002²\u0006\f\u0010/\u001a\u0004\u0018\u00010.X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\f\u00101\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002"}, d2 = {"WorkfileFusionAIPhotoViewer", "", "isCameraSoundOn", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "onDismissed", "Lkotlin/Function0;", "onCameraVisibilityChanged", "Lkotlin/Function1;", "onPhotoRetaken", "Lkotlin/Function2;", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "onPhotoDeleted", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/DeleteAttachmentResult;", "(ZLcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerViewModel;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "onRetakePhoto", "imageBytes", "", "photoModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;", "loadingView", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "shouldRetry", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerViewModel;[BLcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;Lcom/cccis/framework/ui/android/ApplicationDialog;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ShareOptionsPopup", "T", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "onOptionSelected", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ShareOptionsPopupRow", LinkHeader.Parameters.Title, "", "isChecked", "onClick", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;", "photoDetails", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailViewModel;", "currentPhotoDetailViewModel", "showSharePopup", "pendingRetakeOriginalAttachment"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileFusionAIPhotoViewerKt {

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$onRetakePhoto$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt", f = "WorkfileFusionAIPhotoViewer.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {406, 410, 418}, m = "onRetakePhoto", n = {"viewModel", "imageBytes", "photoModel", "loadingView", "appDialog", "shouldRetry", "viewModel", "imageBytes", "photoModel", "loadingView", "appDialog", "ex", "mappedError", "shouldRetry", "viewModel", "imageBytes", "photoModel", "loadingView", "appDialog", "ex", "mappedError", "shouldRetry"}, nl = {HttpStatusCodes.ProxyAuthenticationRequired, 417, 427}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileFusionAIPhotoViewerKt.onRetakePhoto(null, null, null, null, null, false, this);
        }
    }

    static final Unit ShareOptionsPopup$lambda$2(List list, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ShareOptionsPopup(list, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ShareOptionsPopupRow$lambda$1(String str, boolean z, Function0 function0, int i, Composer composer, int i2) {
        ShareOptionsPopupRow(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WorkfileFusionAIPhotoViewer$lambda$20(boolean z, SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, Modifier modifier, Function0 function0, Function1 function1, Function2 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        WorkfileFusionAIPhotoViewer(z, sharedWorkfilePhotoViewerViewModel, modifier, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$0$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0214  */
    /* JADX WARN: Code duplicated, block: B:105:0x0241  */
    /* JADX WARN: Code duplicated, block: B:106:0x0251  */
    /* JADX WARN: Code duplicated, block: B:109:0x026a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0275  */
    /* JADX WARN: Code duplicated, block: B:113:0x0298  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:121:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:126:0x0310  */
    /* JADX WARN: Code duplicated, block: B:130:0x0320  */
    /* JADX WARN: Code duplicated, block: B:134:0x0377  */
    /* JADX WARN: Code duplicated, block: B:152:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:154:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:156:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:159:0x03db  */
    /* JADX WARN: Code duplicated, block: B:160:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:163:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:165:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:168:0x0418  */
    /* JADX WARN: Code duplicated, block: B:170:0x0420  */
    /* JADX WARN: Code duplicated, block: B:173:0x0454  */
    /* JADX WARN: Code duplicated, block: B:174:0x0456  */
    /* JADX WARN: Code duplicated, block: B:177:0x045e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0466  */
    /* JADX WARN: Code duplicated, block: B:182:0x0495  */
    /* JADX WARN: Code duplicated, block: B:183:0x0497  */
    /* JADX WARN: Code duplicated, block: B:186:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:190:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:193:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:197:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:200:0x055a  */
    /* JADX WARN: Code duplicated, block: B:203:0x0566  */
    /* JADX WARN: Code duplicated, block: B:204:0x056a  */
    /* JADX WARN: Code duplicated, block: B:207:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:208:0x066d  */
    /* JADX WARN: Code duplicated, block: B:211:0x06be  */
    /* JADX WARN: Code duplicated, block: B:214:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:218:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:221:0x0704  */
    /* JADX WARN: Code duplicated, block: B:223:0x070c  */
    /* JADX WARN: Code duplicated, block: B:226:0x0729  */
    /* JADX WARN: Code duplicated, block: B:228:0x0731  */
    /* JADX WARN: Code duplicated, block: B:232:0x0767  */
    /* JADX WARN: Code duplicated, block: B:242:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:245:0x0814  */
    /* JADX WARN: Code duplicated, block: B:247:0x081f  */
    /* JADX WARN: Code duplicated, block: B:250:0x082e  */
    /* JADX WARN: Code duplicated, block: B:258:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:81:0x0106  */
    /* JADX WARN: Code duplicated, block: B:83:0x0109  */
    /* JADX WARN: Code duplicated, block: B:84:0x010c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0110  */
    /* JADX WARN: Code duplicated, block: B:89:0x0117  */
    /* JADX WARN: Code duplicated, block: B:92:0x016e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0176  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c8  */
    /* JADX WARN: Instruction removed from duplicated block: B:130:0x0320, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:208:0x066d, please report this as an issue */
    public static final void WorkfileFusionAIPhotoViewer(final boolean z, final SharedWorkfilePhotoViewerViewModel viewModel, Modifier modifier, final Function0<Unit> onDismissed, Function1<? super Boolean, Unit> function1, Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function2, Function1<? super DeleteAttachmentResult, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Function1<? super Boolean, Unit> function4;
        int i5;
        int i6;
        Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function5;
        int i7;
        int i8;
        Function1<? super DeleteAttachmentResult, Unit> function6;
        int i9;
        boolean z2;
        Composer composer2;
        final Modifier modifier3;
        final Function1<? super DeleteAttachmentResult, Unit> function7;
        final Function1<? super Boolean, Unit> function8;
        final Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function9;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        Function1<? super Boolean, Unit> function10;
        Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function11;
        final Context context;
        final ApplicationDialog applicationDialog;
        Scope scopeCurrentKoinScope;
        boolean zChanged;
        Object objRememberedValue;
        final INetworkConnectivityService iNetworkConnectivityService;
        final FocusManager focusManager;
        Object objRememberedValue2;
        final CoroutineScope coroutineScope;
        final Function1<? super DeleteAttachmentResult, Unit> function12;
        final State stateCollectAsState;
        final State stateCollectAsState2;
        State stateCollectAsState3;
        boolean zChangedInstance;
        Object objRememberedValue3;
        final LoadingViewController loadingViewController;
        final ScrollState scrollStateRememberScrollState;
        Object objRememberedValue4;
        MutableState mutableState;
        Object objRememberedValue5;
        final MutableState mutableState2;
        float fM9424constructorimpl;
        Object objRememberedValue6;
        final SnapshotStateMap snapshotStateMap;
        Object objConsume;
        boolean z3;
        final boolean z4;
        ArrayList arrayList;
        Iterator it;
        int i10;
        MutableState mutableState3;
        final float f;
        State state;
        final ArrayList arrayList2;
        PhotoDetailModel currentPhotoDetail;
        Pair pair;
        String str;
        String str2;
        int i11;
        boolean z5;
        boolean z6;
        Object objRememberedValue7;
        boolean zChangedInstance2;
        WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue;
        boolean z7;
        boolean z8;
        WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue;
        boolean z9;
        boolean zChanged2;
        WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue;
        Object obj;
        boolean zChangedInstance3;
        WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue;
        MutableState mutableState4;
        int i12;
        Function0<ComposeUiNode> constructor;
        BoxScopeInstance boxScopeInstance;
        BoxScopeInstance boxScopeInstance2;
        MutableState mutableState5;
        Composer composer3;
        Function1<? super DeleteAttachmentResult, Unit> function13;
        final State state2;
        State state3;
        String str3;
        boolean zChanged3;
        WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue;
        final MutableState mutableState6;
        final SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel;
        Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function14;
        boolean zChangedInstance4;
        Object objRememberedValue8;
        boolean zChangedInstance5;
        Object objRememberedValue9;
        WorkfilePhotoModel photo;
        AttachmentHeader attachment;
        String guid;
        Object next;
        PhotoDetailViewModel photoDetailViewModel;
        AttachmentHeader attachment2;
        String str4;
        String guid2;
        Object objRememberedValue10;
        int i13;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onDismissed, "onDismissed");
        Composer composerStartRestartGroup = composer.startRestartGroup(1675278060);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkfileFusionAIPhotoViewer)N(isCameraSoundOn,viewModel,modifier,onDismissed,onCameraVisibilityChanged,onPhotoRetaken,onPhotoDeleted)90@4629L2,94@4807L7,95@4850L7,96@4895L41,97@4978L7,98@5011L24,99@5069L16,100@5133L16,101@5227L16,102@5285L71,102@5266L90,103@5379L21,104@5427L34,105@5505L52,107@5617L65,108@5714L7,109@5757L3,122@6349L61,122@6337L73,127@6454L435,127@6416L473,140@6936L120,140@6895L161,148@7095L59,148@7062L92,156@7297L226,152@7160L12122:WorkfileFusionAIPhotoViewer.kt#1zedq3");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        int i14 = i2 & 4;
        if (i14 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(onDismissed)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i3 |= i13;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function1;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    function5 = function2;
                } else {
                    function5 = function2;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    function6 = function3;
                } else {
                    function6 = function3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function7 = function6;
                    function8 = function4;
                    function9 = function5;
                } else {
                    if (i14 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670513010, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$0$0(((Boolean) obj2).booleanValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        function10 = (Function1) objRememberedValue10;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function10 = function4;
                    }
                    if (i6 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i8 != 0) {
                        function6 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1675278060, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewer (WorkfileFusionAIPhotoViewer.kt:93)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume2;
                    ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localAppDialog);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    applicationDialog = (ApplicationDialog) objConsume3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1168520582, "CC(koinInject)N(qualifier,scope)88@2750L18,90@2787L73:Inject.kt#8jjlyv");
                    scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1961811197, "CC(remember):Inject.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(INetworkConnectivityService.class), null, null, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    iNetworkConnectivityService = (INetworkConnectivityService) objRememberedValue;
                    ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume4 = composerStartRestartGroup.consume(localFocusManager);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    focusManager = (FocusManager) objConsume4;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function12 = function6;
                    stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getPhotoDetails(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState3 = SnapshotStateKt.collectAsState(viewModel.getCurrentPhotoDetailViewModel(), null, composerStartRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670491949, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(context);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$4$0(context);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    loadingViewController = (LoadingViewController) ComposeRememberingKt.rememberDisposable((Function0) objRememberedValue3, composerStartRestartGroup, 0);
                    scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670487442, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState = (MutableState) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670484928, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                        objRememberedValue5 = mutableStateMutableStateOf$default;
                    }
                    mutableState2 = (MutableState) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    fM9424constructorimpl = Dp.m9424constructorimpl(46.0f);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670481331, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt.mutableStateMapOf();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    snapshotStateMap = (SnapshotStateMap) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    objConsume = composerStartRestartGroup.consume(localDensity);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composerStartRestartGroup, 6).getBottom((Density) objConsume) > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    List<PhotoDetailViewModel> listWorkfileFusionAIPhotoViewer$lambda$2 = WorkfileFusionAIPhotoViewer$lambda$2(stateCollectAsState2);
                    z4 = z3;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listWorkfileFusionAIPhotoViewer$lambda$2, 10));
                    it = listWorkfileFusionAIPhotoViewer$lambda$2.iterator();
                    i10 = 0;
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        int i15 = i10 + 1;
                        if (i10 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        Iterator it2 = it;
                        photoDetailViewModel = (PhotoDetailViewModel) next2;
                        attachment2 = photoDetailViewModel.getModel().getValue().getPhoto().getAttachment();
                        if (attachment2 != null || (guid2 = attachment2.getGuid()) == null) {
                            str4 = "photo-detail:" + i10 + ServerSentEventKt.COLON + photoDetailViewModel.getModel().getValue().getPhoto().getClassification().getRawValue();
                        } else {
                            str4 = guid2;
                        }
                        arrayList.add(TuplesKt.to(str4, photoDetailViewModel));
                        stateCollectAsState3 = stateCollectAsState3;
                        i10 = i15;
                        it = it2;
                        fM9424constructorimpl = fM9424constructorimpl;
                        mutableState = mutableState;
                    }
                    mutableState3 = mutableState;
                    f = fM9424constructorimpl;
                    state = stateCollectAsState3;
                    arrayList2 = arrayList;
                    currentPhotoDetail = WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getCurrentPhotoDetail();
                    if (currentPhotoDetail != null || (photo = currentPhotoDetail.getPhoto()) == null || (attachment = photo.getAttachment()) == null || (guid = attachment.getGuid()) == null) {
                        pair = (Pair) CollectionsKt.getOrNull(arrayList2, 0);
                        if (pair != null) {
                            str2 = (String) pair.getFirst();
                            str = str2;
                        } else {
                            str = null;
                        }
                    } else {
                        Iterator it3 = arrayList2.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                        } while (!Intrinsics.areEqual((String) ((Pair) next).component1(), guid));
                        Pair pair2 = (Pair) next;
                        str2 = pair2 != null ? (String) pair2.getFirst() : null;
                        if (str2 == null) {
                            pair = (Pair) CollectionsKt.getOrNull(arrayList2, 0);
                            if (pair != null) {
                                str2 = (String) pair.getFirst();
                                str = str2;
                            } else {
                                str = null;
                            }
                        } else {
                            str = str2;
                        }
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670457911, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                    boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(viewModel);
                    i11 = i3 & 7168;
                    if (i11 == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = zChangedInstance6 | z5;
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (!z6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$14$0(viewModel, onDismissed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue7, composerStartRestartGroup, 0, 1);
                    StateFlow<Boolean> stateFlowIsActivated = viewModel.isActivated();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670454177, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(applicationDialog);
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2 || workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1(viewModel, applicationDialog, null);
                        composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(stateFlowIsActivated, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue, composerStartRestartGroup, 0);
                    Boolean boolValueOf = Boolean.valueOf(WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getDismissPhotoViewer());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670439068, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                    boolean zChanged4 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(viewModel);
                    if (i11 == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | zChanged4;
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z8 || workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1(viewModel, onDismissed, stateCollectAsState, null);
                        composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue, composerStartRestartGroup, 0);
                    Boolean boolValueOf2 = Boolean.valueOf(WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getShowCamera());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670434041, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                    if ((57344 & i3) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    zChanged2 = z9 | composerStartRestartGroup.changed(stateCollectAsState);
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        obj = null;
                        workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1(function10, stateCollectAsState, null);
                        composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue);
                    } else {
                        obj = null;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue, composerStartRestartGroup, 0);
                    Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(companion, 0.0f, 1, obj), ColorKt.getPrimaryBg(), null, 2, null);
                    Boolean boolValueOf3 = Boolean.valueOf(WorkfileFusionAIPhotoViewer$lambda$6(mutableState3));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670427410, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(focusManager);
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance3 || workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        mutableState4 = mutableState3;
                        workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1(focusManager, mutableState4);
                        composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue);
                    } else {
                        mutableState4 = mutableState3;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM1455backgroundbw27NRU$default, boolValueOf3, (PointerInputEventHandler) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    i12 = i3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPointerInput);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier4 = companion;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1892785178, "C:WorkfileFusionAIPhotoViewer.kt#1zedq3");
                    if (!WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getShowCamera()) {
                        composerStartRestartGroup.startReplaceGroup(1892718620);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "169@7707L742,188@8479L4069,255@12563L3418,166@7577L8404");
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        long primaryBg = ColorKt.getPrimaryBg();
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1461531887, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$0(viewModel, onDismissed, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        boxScopeInstance2 = boxScopeInstance;
                        final MutableState mutableState7 = mutableState4;
                        function13 = function12;
                        ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1086417618, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$1(z4, iNetworkConnectivityService, applicationDialog, stateCollectAsState, coroutineScope, viewModel, loadingViewController, function12, mutableState7, snapshotStateMap, mutableState2, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        mutableState5 = mutableState7;
                        final String str5 = str;
                        state2 = state;
                        state3 = stateCollectAsState;
                        ScaffoldKt.m3990ScaffoldTvnljyQ(modifierFillMaxSize$default, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, null, null, 0, primaryBg, 0L, null, ComposableLambdaKt.rememberComposableLambda(-287179492, true, new Function3() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$2(z4, f, scrollStateRememberScrollState, arrayList2, str5, viewModel, stateCollectAsState2, focusManager, context, snapshotStateMap, state2, (PaddingValues) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 806879670, 440);
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                        function14 = function11;
                        str3 = "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp";
                    } else {
                        boxScopeInstance2 = boxScopeInstance;
                        mutableState5 = mutableState4;
                        composer3 = composerStartRestartGroup;
                        function13 = function12;
                        state2 = state;
                        state3 = stateCollectAsState;
                        composer3.startReplaceGroup(1900901969);
                        ComposerKt.sourceInformation(composer3, "326@16222L1894,363@18154L178,368@18364L128,322@16011L2495");
                        FusionAICameraViewModel cameraViewModel = viewModel.getCameraViewModel();
                        Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        str3 = "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp";
                        ComposerKt.sourceInformationMarkerStart(composer3, -1324147752, str3);
                        zChanged3 = composer3.changed(state3) | composer3.changedInstance(loadingViewController) | composer3.changedInstance(viewModel) | composer3.changedInstance(applicationDialog) | ((i12 & 458752) == 131072);
                        workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue = composer3.rememberedValue();
                        if (!zChanged3 || workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            mutableState6 = mutableState2;
                            Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function15 = function11;
                            WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1 = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1(viewModel, loadingViewController, applicationDialog, state3, mutableState6, function15, null);
                            sharedWorkfilePhotoViewerViewModel = viewModel;
                            function14 = function15;
                            workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue = workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1;
                            composer3.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue);
                        } else {
                            sharedWorkfilePhotoViewerViewModel = viewModel;
                            mutableState6 = mutableState2;
                            function14 = function11;
                        }
                        Function4 function16 = (Function4) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1324087644, str3);
                        zChangedInstance4 = composer3.changedInstance(sharedWorkfilePhotoViewerViewModel);
                        objRememberedValue8 = composer3.rememberedValue();
                        if (!zChangedInstance4 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda20
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$4$0(sharedWorkfilePhotoViewerViewModel, mutableState6, (String) obj2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue8);
                        }
                        Function1 function17 = (Function1) objRememberedValue8;
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1324080974, str3);
                        zChangedInstance5 = composer3.changedInstance(sharedWorkfilePhotoViewerViewModel);
                        objRememberedValue9 = composer3.rememberedValue();
                        if (!zChangedInstance5 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda21
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$5$0(sharedWorkfilePhotoViewerViewModel, mutableState6);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue9);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        FusionAICameraViewKt.FusionAICameraView(cameraViewModel, modifierFillMaxSize$default2, function16, null, null, function17, 0, z, (Function0) objRememberedValue9, null, composer3, ((i12 << 21) & 29360128) | 48, 600);
                        composer3.endReplaceGroup();
                    }
                    if (WorkfileFusionAIPhotoViewer$lambda$1(state3).getShowCamera() && WorkfileFusionAIPhotoViewer$lambda$6(mutableState5) && WorkfileFusionAIPhotoViewer$lambda$3(state2) != null) {
                        composer3.startReplaceGroup(1903432747);
                        ComposerKt.sourceInformation(composer3, "381@18916L335,376@18620L645");
                        Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), Dp.m9424constructorimpl(30.0f), 0.0f, 0.0f, Dp.m9424constructorimpl(f + Dp.m9424constructorimpl(8.0f)), 6, null);
                        PhotoDetailViewModel photoDetailViewModelWorkfileFusionAIPhotoViewer$lambda$3 = WorkfileFusionAIPhotoViewer$lambda$3(state2);
                        Intrinsics.checkNotNull(photoDetailViewModelWorkfileFusionAIPhotoViewer$lambda$3);
                        List<PickerItem<Boolean>> shareItems = photoDetailViewModelWorkfileFusionAIPhotoViewer$lambda$3.getModel().getValue().getShareItems();
                        ComposerKt.sourceInformationMarkerStart(composer3, -1324063103, str3);
                        boolean zChanged5 = composer3.changed(state2);
                        Object objRememberedValue11 = composer3.rememberedValue();
                        if (zChanged5 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            final MutableState mutableState8 = mutableState5;
                            objRememberedValue11 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda22
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$6$0(state2, mutableState8, (PickerItem) obj2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue11);
                        }
                        Function1 function18 = (Function1) objRememberedValue11;
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Composer composer4 = composer3;
                        ShareOptionsPopup(shareItems, function18, modifierM2048paddingqDBjuR0$default, composer4, 0, 0);
                        composer2 = composer4;
                        composer2.endReplaceGroup();
                    } else {
                        composer2 = composer3;
                        composer2.startReplaceGroup(1904062512);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function14;
                    modifier3 = modifier4;
                    function8 = function10;
                    function7 = function13;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$20(z, viewModel, modifier3, onDismissed, function8, function9, function7, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function4 = function1;
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function5 = function2;
            } else {
                function5 = function2;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                function6 = function3;
            } else {
                function6 = function3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 599187) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function7 = function6;
                function8 = function4;
                function9 = function5;
            } else {
                if (i14 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670513010, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$0$0(((Boolean) obj2).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    function10 = (Function1) objRememberedValue10;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function10 = function4;
                }
                if (i6 != 0) {
                    function11 = null;
                } else {
                    function11 = function5;
                }
                if (i8 != 0) {
                    function6 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1675278060, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewer (WorkfileFusionAIPhotoViewer.kt:93)");
                }
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume5;
                ProvidableCompositionLocal<ApplicationDialog> localAppDialog2 = LocalAppDialogCompositionKt.getLocalAppDialog();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localAppDialog2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationDialog = (ApplicationDialog) objConsume6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1168520582, "CC(koinInject)N(qualifier,scope)88@2750L18,90@2787L73:Inject.kt#8jjlyv");
                scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1961811197, "CC(remember):Inject.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(INetworkConnectivityService.class), null, null, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(INetworkConnectivityService.class), null, null, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                iNetworkConnectivityService = (INetworkConnectivityService) objRememberedValue;
                ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume7 = composerStartRestartGroup.consume(localFocusManager2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume7;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                coroutineScope = (CoroutineScope) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function12 = function6;
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getPhotoDetails(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(viewModel.getCurrentPhotoDetailViewModel(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670491949, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(context);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$4$0(context);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$4$0(context);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                loadingViewController = (LoadingViewController) ComposeRememberingKt.rememberDisposable((Function0) objRememberedValue3, composerStartRestartGroup, 0);
                scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670487442, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670484928, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                    objRememberedValue5 = mutableStateMutableStateOf$default2;
                }
                mutableState2 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                fM9424constructorimpl = Dp.m9424constructorimpl(46.0f);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670481331, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt.mutableStateMapOf();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                snapshotStateMap = (SnapshotStateMap) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                objConsume = composerStartRestartGroup.consume(localDensity2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composerStartRestartGroup, 6).getBottom((Density) objConsume) > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                List<PhotoDetailViewModel> listWorkfileFusionAIPhotoViewer$lambda$3 = WorkfileFusionAIPhotoViewer$lambda$2(stateCollectAsState2);
                z4 = z3;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listWorkfileFusionAIPhotoViewer$lambda$3, 10));
                it = listWorkfileFusionAIPhotoViewer$lambda$3.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    Object next3 = it.next();
                    int i16 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Iterator it4 = it;
                    photoDetailViewModel = (PhotoDetailViewModel) next3;
                    attachment2 = photoDetailViewModel.getModel().getValue().getPhoto().getAttachment();
                    if (attachment2 != null) {
                        str4 = "photo-detail:" + i10 + ServerSentEventKt.COLON + photoDetailViewModel.getModel().getValue().getPhoto().getClassification().getRawValue();
                    } else {
                        str4 = "photo-detail:" + i10 + ServerSentEventKt.COLON + photoDetailViewModel.getModel().getValue().getPhoto().getClassification().getRawValue();
                    }
                    arrayList.add(TuplesKt.to(str4, photoDetailViewModel));
                    stateCollectAsState3 = stateCollectAsState3;
                    i10 = i16;
                    it = it4;
                    fM9424constructorimpl = fM9424constructorimpl;
                    mutableState = mutableState;
                }
                mutableState3 = mutableState;
                f = fM9424constructorimpl;
                state = stateCollectAsState3;
                arrayList2 = arrayList;
                currentPhotoDetail = WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getCurrentPhotoDetail();
                if (currentPhotoDetail != null) {
                    pair = (Pair) CollectionsKt.getOrNull(arrayList2, 0);
                    if (pair != null) {
                        str2 = (String) pair.getFirst();
                        str = str2;
                    } else {
                        str = null;
                    }
                } else {
                    pair = (Pair) CollectionsKt.getOrNull(arrayList2, 0);
                    if (pair != null) {
                        str2 = (String) pair.getFirst();
                        str = str2;
                    } else {
                        str = null;
                    }
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670457911, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(viewModel);
                i11 = i3 & 7168;
                if (i11 == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zChangedInstance7 | z5;
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (!z6) {
                    objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$14$0(viewModel, onDismissed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$14$0(viewModel, onDismissed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue7, composerStartRestartGroup, 0, 1);
                StateFlow<Boolean> stateFlowIsActivated2 = viewModel.isActivated();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670454177, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(applicationDialog);
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1(viewModel, applicationDialog, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue);
                } else {
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1(viewModel, applicationDialog, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(stateFlowIsActivated2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue, composerStartRestartGroup, 0);
                Boolean boolValueOf4 = Boolean.valueOf(WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getDismissPhotoViewer());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670439068, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                boolean zChanged6 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(viewModel);
                if (i11 == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | zChanged6;
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z8) {
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1(viewModel, onDismissed, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue);
                } else {
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1(viewModel, onDismissed, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue, composerStartRestartGroup, 0);
                Boolean boolValueOf5 = Boolean.valueOf(WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getShowCamera());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670434041, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                if ((57344 & i3) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zChanged2 = z9 | composerStartRestartGroup.changed(stateCollectAsState);
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    obj = null;
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1(function10, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue);
                } else {
                    obj = null;
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1(function10, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue, composerStartRestartGroup, 0);
                Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(companion, 0.0f, 1, obj), ColorKt.getPrimaryBg(), null, 2, null);
                Boolean boolValueOf6 = Boolean.valueOf(WorkfileFusionAIPhotoViewer$lambda$6(mutableState3));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670427410, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                zChangedInstance3 = composerStartRestartGroup.changedInstance(focusManager);
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    mutableState4 = mutableState3;
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1(focusManager, mutableState4);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue);
                } else {
                    mutableState4 = mutableState3;
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1(focusManager, mutableState4);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierM1455backgroundbw27NRU$default2, boolValueOf6, (PointerInputEventHandler) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                i12 = i3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPointerInput2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier5 = companion;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1892785178, "C:WorkfileFusionAIPhotoViewer.kt#1zedq3");
                if (!WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getShowCamera()) {
                    composerStartRestartGroup.startReplaceGroup(1892718620);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "169@7707L742,188@8479L4069,255@12563L3418,166@7577L8404");
                    Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    long primaryBg2 = ColorKt.getPrimaryBg();
                    ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1461531887, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$0(viewModel, onDismissed, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    boxScopeInstance2 = boxScopeInstance;
                    final MutableState mutableState9 = mutableState4;
                    function13 = function12;
                    ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(1086417618, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$1(z4, iNetworkConnectivityService, applicationDialog, stateCollectAsState, coroutineScope, viewModel, loadingViewController, function12, mutableState9, snapshotStateMap, mutableState2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    mutableState5 = mutableState9;
                    final String str6 = str;
                    state2 = state;
                    state3 = stateCollectAsState;
                    ScaffoldKt.m3990ScaffoldTvnljyQ(modifierFillMaxSize$default3, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda4, null, null, 0, primaryBg2, 0L, null, ComposableLambdaKt.rememberComposableLambda(-287179492, true, new Function3() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$2(z4, f, scrollStateRememberScrollState, arrayList2, str6, viewModel, stateCollectAsState2, focusManager, context, snapshotStateMap, state2, (PaddingValues) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 806879670, 440);
                    composer3 = composerStartRestartGroup;
                    composer3.endReplaceGroup();
                    function14 = function11;
                    str3 = "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp";
                } else {
                    boxScopeInstance2 = boxScopeInstance;
                    mutableState5 = mutableState4;
                    composer3 = composerStartRestartGroup;
                    function13 = function12;
                    state2 = state;
                    state3 = stateCollectAsState;
                    composer3.startReplaceGroup(1900901969);
                    ComposerKt.sourceInformation(composer3, "326@16222L1894,363@18154L178,368@18364L128,322@16011L2495");
                    FusionAICameraViewModel cameraViewModel2 = viewModel.getCameraViewModel();
                    Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    str3 = "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composer3, -1324147752, str3);
                    zChanged3 = composer3.changed(state3) | composer3.changedInstance(loadingViewController) | composer3.changedInstance(viewModel) | composer3.changedInstance(applicationDialog) | ((i12 & 458752) == 131072);
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue = composer3.rememberedValue();
                    if (zChanged3) {
                        mutableState6 = mutableState2;
                        Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function19 = function11;
                        WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$2 = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1(viewModel, loadingViewController, applicationDialog, state3, mutableState6, function19, null);
                        sharedWorkfilePhotoViewerViewModel = viewModel;
                        function14 = function19;
                        workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue = workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$2;
                        composer3.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue);
                    } else {
                        mutableState6 = mutableState2;
                        Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function110 = function11;
                        WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$3 = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1(viewModel, loadingViewController, applicationDialog, state3, mutableState6, function110, null);
                        sharedWorkfilePhotoViewerViewModel = viewModel;
                        function14 = function110;
                        workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue = workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$3;
                        composer3.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue);
                    }
                    Function4 function111 = (Function4) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1324087644, str3);
                    zChangedInstance4 = composer3.changedInstance(sharedWorkfilePhotoViewerViewModel);
                    objRememberedValue8 = composer3.rememberedValue();
                    if (!zChangedInstance4) {
                        objRememberedValue8 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$4$0(sharedWorkfilePhotoViewerViewModel, mutableState6, (String) obj2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue8);
                    } else {
                        objRememberedValue8 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$4$0(sharedWorkfilePhotoViewerViewModel, mutableState6, (String) obj2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue8);
                    }
                    Function1 function112 = (Function1) objRememberedValue8;
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1324080974, str3);
                    zChangedInstance5 = composer3.changedInstance(sharedWorkfilePhotoViewerViewModel);
                    objRememberedValue9 = composer3.rememberedValue();
                    if (!zChangedInstance5) {
                        objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$5$0(sharedWorkfilePhotoViewerViewModel, mutableState6);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue9);
                    } else {
                        objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$5$0(sharedWorkfilePhotoViewerViewModel, mutableState6);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    FusionAICameraViewKt.FusionAICameraView(cameraViewModel2, modifierFillMaxSize$default4, function111, null, null, function112, 0, z, (Function0) objRememberedValue9, null, composer3, ((i12 << 21) & 29360128) | 48, 600);
                    composer3.endReplaceGroup();
                }
                if (WorkfileFusionAIPhotoViewer$lambda$1(state3).getShowCamera()) {
                    composer2 = composer3;
                    composer2.startReplaceGroup(1904062512);
                    composer2.endReplaceGroup();
                } else {
                    composer2 = composer3;
                    composer2.startReplaceGroup(1904062512);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function14;
                modifier3 = modifier5;
                function8 = function10;
                function7 = function13;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$20(z, viewModel, modifier3, onDismissed, function8, function9, function7, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(onDismissed)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i3 |= i13;
        }
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                function4 = function1;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function5 = function2;
            } else {
                function5 = function2;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                function6 = function3;
            } else {
                function6 = function3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 599187) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function7 = function6;
                function8 = function4;
                function9 = function5;
            } else {
                if (i14 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670513010, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$0$0(((Boolean) obj2).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    function10 = (Function1) objRememberedValue10;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function10 = function4;
                }
                if (i6 != 0) {
                    function11 = null;
                } else {
                    function11 = function5;
                }
                if (i8 != 0) {
                    function6 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1675278060, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewer (WorkfileFusionAIPhotoViewer.kt:93)");
                }
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume8 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume8;
                ProvidableCompositionLocal<ApplicationDialog> localAppDialog3 = LocalAppDialogCompositionKt.getLocalAppDialog();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume9 = composerStartRestartGroup.consume(localAppDialog3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationDialog = (ApplicationDialog) objConsume9;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1168520582, "CC(koinInject)N(qualifier,scope)88@2750L18,90@2787L73:Inject.kt#8jjlyv");
                scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1961811197, "CC(remember):Inject.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(INetworkConnectivityService.class), null, null, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(INetworkConnectivityService.class), null, null, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                iNetworkConnectivityService = (INetworkConnectivityService) objRememberedValue;
                ProvidableCompositionLocal<FocusManager> localFocusManager3 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume10 = composerStartRestartGroup.consume(localFocusManager3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume10;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                coroutineScope = (CoroutineScope) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function12 = function6;
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getPhotoDetails(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(viewModel.getCurrentPhotoDetailViewModel(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670491949, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(context);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$4$0(context);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$4$0(context);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                loadingViewController = (LoadingViewController) ComposeRememberingKt.rememberDisposable((Function0) objRememberedValue3, composerStartRestartGroup, 0);
                scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670487442, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670484928, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                    objRememberedValue5 = mutableStateMutableStateOf$default3;
                }
                mutableState2 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                fM9424constructorimpl = Dp.m9424constructorimpl(46.0f);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670481331, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt.mutableStateMapOf();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                snapshotStateMap = (SnapshotStateMap) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                objConsume = composerStartRestartGroup.consume(localDensity3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composerStartRestartGroup, 6).getBottom((Density) objConsume) > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                List<PhotoDetailViewModel> listWorkfileFusionAIPhotoViewer$lambda$4 = WorkfileFusionAIPhotoViewer$lambda$2(stateCollectAsState2);
                z4 = z3;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listWorkfileFusionAIPhotoViewer$lambda$4, 10));
                it = listWorkfileFusionAIPhotoViewer$lambda$4.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    Object next4 = it.next();
                    int i17 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Iterator it5 = it;
                    photoDetailViewModel = (PhotoDetailViewModel) next4;
                    attachment2 = photoDetailViewModel.getModel().getValue().getPhoto().getAttachment();
                    if (attachment2 != null) {
                        str4 = "photo-detail:" + i10 + ServerSentEventKt.COLON + photoDetailViewModel.getModel().getValue().getPhoto().getClassification().getRawValue();
                    } else {
                        str4 = "photo-detail:" + i10 + ServerSentEventKt.COLON + photoDetailViewModel.getModel().getValue().getPhoto().getClassification().getRawValue();
                    }
                    arrayList.add(TuplesKt.to(str4, photoDetailViewModel));
                    stateCollectAsState3 = stateCollectAsState3;
                    i10 = i17;
                    it = it5;
                    fM9424constructorimpl = fM9424constructorimpl;
                    mutableState = mutableState;
                }
                mutableState3 = mutableState;
                f = fM9424constructorimpl;
                state = stateCollectAsState3;
                arrayList2 = arrayList;
                currentPhotoDetail = WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getCurrentPhotoDetail();
                if (currentPhotoDetail != null) {
                    pair = (Pair) CollectionsKt.getOrNull(arrayList2, 0);
                    if (pair != null) {
                        str2 = (String) pair.getFirst();
                        str = str2;
                    } else {
                        str = null;
                    }
                } else {
                    pair = (Pair) CollectionsKt.getOrNull(arrayList2, 0);
                    if (pair != null) {
                        str2 = (String) pair.getFirst();
                        str = str2;
                    } else {
                        str = null;
                    }
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670457911, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(viewModel);
                i11 = i3 & 7168;
                if (i11 == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zChangedInstance8 | z5;
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (!z6) {
                    objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$14$0(viewModel, onDismissed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$14$0(viewModel, onDismissed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue7, composerStartRestartGroup, 0, 1);
                StateFlow<Boolean> stateFlowIsActivated3 = viewModel.isActivated();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670454177, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(applicationDialog);
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1(viewModel, applicationDialog, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue);
                } else {
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1(viewModel, applicationDialog, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(stateFlowIsActivated3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue, composerStartRestartGroup, 0);
                Boolean boolValueOf7 = Boolean.valueOf(WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getDismissPhotoViewer());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670439068, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                boolean zChanged7 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(viewModel);
                if (i11 == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | zChanged7;
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z8) {
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1(viewModel, onDismissed, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue);
                } else {
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1(viewModel, onDismissed, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf7, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue, composerStartRestartGroup, 0);
                Boolean boolValueOf8 = Boolean.valueOf(WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getShowCamera());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670434041, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                if ((57344 & i3) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zChanged2 = z9 | composerStartRestartGroup.changed(stateCollectAsState);
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    obj = null;
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1(function10, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue);
                } else {
                    obj = null;
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1(function10, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf8, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue, composerStartRestartGroup, 0);
                Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(companion, 0.0f, 1, obj), ColorKt.getPrimaryBg(), null, 2, null);
                Boolean boolValueOf9 = Boolean.valueOf(WorkfileFusionAIPhotoViewer$lambda$6(mutableState3));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670427410, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                zChangedInstance3 = composerStartRestartGroup.changedInstance(focusManager);
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    mutableState4 = mutableState3;
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1(focusManager, mutableState4);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue);
                } else {
                    mutableState4 = mutableState3;
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1(focusManager, mutableState4);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierPointerInput3 = SuspendingPointerInputFilterKt.pointerInput(modifierM1455backgroundbw27NRU$default3, boolValueOf9, (PointerInputEventHandler) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                i12 = i3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPointerInput3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier6 = companion;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1892785178, "C:WorkfileFusionAIPhotoViewer.kt#1zedq3");
                if (!WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getShowCamera()) {
                    composerStartRestartGroup.startReplaceGroup(1892718620);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "169@7707L742,188@8479L4069,255@12563L3418,166@7577L8404");
                    Modifier modifierFillMaxSize$default5 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    long primaryBg3 = ColorKt.getPrimaryBg();
                    ComposableLambda composableLambdaRememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(-1461531887, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$0(viewModel, onDismissed, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    boxScopeInstance2 = boxScopeInstance;
                    final MutableState mutableState10 = mutableState4;
                    function13 = function12;
                    ComposableLambda composableLambdaRememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(1086417618, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$1(z4, iNetworkConnectivityService, applicationDialog, stateCollectAsState, coroutineScope, viewModel, loadingViewController, function12, mutableState10, snapshotStateMap, mutableState2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    mutableState5 = mutableState10;
                    final String str7 = str;
                    state2 = state;
                    state3 = stateCollectAsState;
                    ScaffoldKt.m3990ScaffoldTvnljyQ(modifierFillMaxSize$default5, composableLambdaRememberComposableLambda5, composableLambdaRememberComposableLambda6, null, null, 0, primaryBg3, 0L, null, ComposableLambdaKt.rememberComposableLambda(-287179492, true, new Function3() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$2(z4, f, scrollStateRememberScrollState, arrayList2, str7, viewModel, stateCollectAsState2, focusManager, context, snapshotStateMap, state2, (PaddingValues) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 806879670, 440);
                    composer3 = composerStartRestartGroup;
                    composer3.endReplaceGroup();
                    function14 = function11;
                    str3 = "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp";
                } else {
                    boxScopeInstance2 = boxScopeInstance;
                    mutableState5 = mutableState4;
                    composer3 = composerStartRestartGroup;
                    function13 = function12;
                    state2 = state;
                    state3 = stateCollectAsState;
                    composer3.startReplaceGroup(1900901969);
                    ComposerKt.sourceInformation(composer3, "326@16222L1894,363@18154L178,368@18364L128,322@16011L2495");
                    FusionAICameraViewModel cameraViewModel3 = viewModel.getCameraViewModel();
                    Modifier modifierFillMaxSize$default6 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    str3 = "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composer3, -1324147752, str3);
                    zChanged3 = composer3.changed(state3) | composer3.changedInstance(loadingViewController) | composer3.changedInstance(viewModel) | composer3.changedInstance(applicationDialog) | ((i12 & 458752) == 131072);
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue = composer3.rememberedValue();
                    if (zChanged3) {
                        mutableState6 = mutableState2;
                        Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function113 = function11;
                        WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$4 = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1(viewModel, loadingViewController, applicationDialog, state3, mutableState6, function113, null);
                        sharedWorkfilePhotoViewerViewModel = viewModel;
                        function14 = function113;
                        workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue = workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$4;
                        composer3.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue);
                    } else {
                        mutableState6 = mutableState2;
                        Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function114 = function11;
                        WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$5 = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1(viewModel, loadingViewController, applicationDialog, state3, mutableState6, function114, null);
                        sharedWorkfilePhotoViewerViewModel = viewModel;
                        function14 = function114;
                        workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue = workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$5;
                        composer3.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue);
                    }
                    Function4 function115 = (Function4) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1324087644, str3);
                    zChangedInstance4 = composer3.changedInstance(sharedWorkfilePhotoViewerViewModel);
                    objRememberedValue8 = composer3.rememberedValue();
                    if (!zChangedInstance4) {
                        objRememberedValue8 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$4$0(sharedWorkfilePhotoViewerViewModel, mutableState6, (String) obj2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue8);
                    } else {
                        objRememberedValue8 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$4$0(sharedWorkfilePhotoViewerViewModel, mutableState6, (String) obj2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue8);
                    }
                    Function1 function116 = (Function1) objRememberedValue8;
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1324080974, str3);
                    zChangedInstance5 = composer3.changedInstance(sharedWorkfilePhotoViewerViewModel);
                    objRememberedValue9 = composer3.rememberedValue();
                    if (!zChangedInstance5) {
                        objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$5$0(sharedWorkfilePhotoViewerViewModel, mutableState6);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue9);
                    } else {
                        objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$5$0(sharedWorkfilePhotoViewerViewModel, mutableState6);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    FusionAICameraViewKt.FusionAICameraView(cameraViewModel3, modifierFillMaxSize$default6, function115, null, null, function116, 0, z, (Function0) objRememberedValue9, null, composer3, ((i12 << 21) & 29360128) | 48, 600);
                    composer3.endReplaceGroup();
                }
                if (WorkfileFusionAIPhotoViewer$lambda$1(state3).getShowCamera()) {
                    composer2 = composer3;
                    composer2.startReplaceGroup(1904062512);
                    composer2.endReplaceGroup();
                } else {
                    composer2 = composer3;
                    composer2.startReplaceGroup(1904062512);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function14;
                modifier3 = modifier6;
                function8 = function10;
                function7 = function13;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$20(z, viewModel, modifier3, onDismissed, function8, function9, function7, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function4 = function1;
        i6 = i2 & 32;
        if (i6 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function5 = function2;
        } else {
            function5 = function2;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
        }
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
            function6 = function3;
        } else {
            function6 = function3;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
        }
        if ((i3 & 599187) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            function7 = function6;
            function8 = function4;
            function9 = function5;
        } else {
            if (i14 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670513010, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$0$0(((Boolean) obj2).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                function10 = (Function1) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            } else {
                function10 = function4;
            }
            if (i6 != 0) {
                function11 = null;
            } else {
                function11 = function5;
            }
            if (i8 != 0) {
                function6 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1675278060, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewer (WorkfileFusionAIPhotoViewer.kt:93)");
            }
            ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume11 = composerStartRestartGroup.consume(localContext4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume11;
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog4 = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume12 = composerStartRestartGroup.consume(localAppDialog4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            applicationDialog = (ApplicationDialog) objConsume12;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1168520582, "CC(koinInject)N(qualifier,scope)88@2750L18,90@2787L73:Inject.kt#8jjlyv");
            scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1961811197, "CC(remember):Inject.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(INetworkConnectivityService.class), null, null, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(INetworkConnectivityService.class), null, null, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            iNetworkConnectivityService = (INetworkConnectivityService) objRememberedValue;
            ProvidableCompositionLocal<FocusManager> localFocusManager4 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume13 = composerStartRestartGroup.consume(localFocusManager4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            focusManager = (FocusManager) objConsume13;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            coroutineScope = (CoroutineScope) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function12 = function6;
            stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getPhotoDetails(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState3 = SnapshotStateKt.collectAsState(viewModel.getCurrentPhotoDetailViewModel(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670491949, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(context);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$4$0(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$4$0(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            loadingViewController = (LoadingViewController) ComposeRememberingKt.rememberDisposable((Function0) objRememberedValue3, composerStartRestartGroup, 0);
            scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670487442, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670484928, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                objRememberedValue5 = mutableStateMutableStateOf$default4;
            }
            mutableState2 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            fM9424constructorimpl = Dp.m9424constructorimpl(46.0f);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670481331, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt.mutableStateMapOf();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            snapshotStateMap = (SnapshotStateMap) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<Density> localDensity4 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            objConsume = composerStartRestartGroup.consume(localDensity4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composerStartRestartGroup, 6).getBottom((Density) objConsume) > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            List<PhotoDetailViewModel> listWorkfileFusionAIPhotoViewer$lambda$5 = WorkfileFusionAIPhotoViewer$lambda$2(stateCollectAsState2);
            z4 = z3;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listWorkfileFusionAIPhotoViewer$lambda$5, 10));
            it = listWorkfileFusionAIPhotoViewer$lambda$5.iterator();
            i10 = 0;
            while (it.hasNext()) {
                Object next5 = it.next();
                int i18 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterator it6 = it;
                photoDetailViewModel = (PhotoDetailViewModel) next5;
                attachment2 = photoDetailViewModel.getModel().getValue().getPhoto().getAttachment();
                if (attachment2 != null) {
                    str4 = "photo-detail:" + i10 + ServerSentEventKt.COLON + photoDetailViewModel.getModel().getValue().getPhoto().getClassification().getRawValue();
                } else {
                    str4 = "photo-detail:" + i10 + ServerSentEventKt.COLON + photoDetailViewModel.getModel().getValue().getPhoto().getClassification().getRawValue();
                }
                arrayList.add(TuplesKt.to(str4, photoDetailViewModel));
                stateCollectAsState3 = stateCollectAsState3;
                i10 = i18;
                it = it6;
                fM9424constructorimpl = fM9424constructorimpl;
                mutableState = mutableState;
            }
            mutableState3 = mutableState;
            f = fM9424constructorimpl;
            state = stateCollectAsState3;
            arrayList2 = arrayList;
            currentPhotoDetail = WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getCurrentPhotoDetail();
            if (currentPhotoDetail != null) {
                pair = (Pair) CollectionsKt.getOrNull(arrayList2, 0);
                if (pair != null) {
                    str2 = (String) pair.getFirst();
                    str = str2;
                } else {
                    str = null;
                }
            } else {
                pair = (Pair) CollectionsKt.getOrNull(arrayList2, 0);
                if (pair != null) {
                    str2 = (String) pair.getFirst();
                    str = str2;
                } else {
                    str = null;
                }
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670457911, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(viewModel);
            i11 = i3 & 7168;
            if (i11 == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = zChangedInstance9 | z5;
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (!z6) {
                objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$14$0(viewModel, onDismissed);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$14$0(viewModel, onDismissed);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue7, composerStartRestartGroup, 0, 1);
            StateFlow<Boolean> stateFlowIsActivated4 = viewModel.isActivated();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670454177, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(applicationDialog);
            workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance2) {
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1(viewModel, applicationDialog, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue);
            } else {
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1(viewModel, applicationDialog, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(stateFlowIsActivated4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1RememberedValue, composerStartRestartGroup, 0);
            Boolean boolValueOf10 = Boolean.valueOf(WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getDismissPhotoViewer());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670439068, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            boolean zChanged8 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(viewModel);
            if (i11 == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z7 | zChanged8;
            workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z8) {
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1(viewModel, onDismissed, stateCollectAsState, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue);
            } else {
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1(viewModel, onDismissed, stateCollectAsState, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(boolValueOf10, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$4$1RememberedValue, composerStartRestartGroup, 0);
            Boolean boolValueOf11 = Boolean.valueOf(WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getShowCamera());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670434041, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            if ((57344 & i3) == 16384) {
                z9 = true;
            } else {
                z9 = false;
            }
            zChanged2 = z9 | composerStartRestartGroup.changed(stateCollectAsState);
            workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                obj = null;
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1(function10, stateCollectAsState, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue);
            } else {
                obj = null;
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1(function10, stateCollectAsState, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(boolValueOf11, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$5$1RememberedValue, composerStartRestartGroup, 0);
            Modifier modifierM1455backgroundbw27NRU$default4 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(companion, 0.0f, 1, obj), ColorKt.getPrimaryBg(), null, 2, null);
            Boolean boolValueOf12 = Boolean.valueOf(WorkfileFusionAIPhotoViewer$lambda$6(mutableState3));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -670427410, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            zChangedInstance3 = composerStartRestartGroup.changedInstance(focusManager);
            workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3) {
                mutableState4 = mutableState3;
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1(focusManager, mutableState4);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue);
            } else {
                mutableState4 = mutableState3;
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1(focusManager, mutableState4);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierPointerInput4 = SuspendingPointerInputFilterKt.pointerInput(modifierM1455backgroundbw27NRU$default4, boolValueOf12, (PointerInputEventHandler) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$6$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            i12 = i3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPointerInput4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier7 = companion;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1892785178, "C:WorkfileFusionAIPhotoViewer.kt#1zedq3");
            if (!WorkfileFusionAIPhotoViewer$lambda$1(stateCollectAsState).getShowCamera()) {
                composerStartRestartGroup.startReplaceGroup(1892718620);
                ComposerKt.sourceInformation(composerStartRestartGroup, "169@7707L742,188@8479L4069,255@12563L3418,166@7577L8404");
                Modifier modifierFillMaxSize$default7 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                long primaryBg4 = ColorKt.getPrimaryBg();
                ComposableLambda composableLambdaRememberComposableLambda7 = ComposableLambdaKt.rememberComposableLambda(-1461531887, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$0(viewModel, onDismissed, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                boxScopeInstance2 = boxScopeInstance;
                final MutableState mutableState11 = mutableState4;
                function13 = function12;
                ComposableLambda composableLambdaRememberComposableLambda8 = ComposableLambdaKt.rememberComposableLambda(1086417618, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$1(z4, iNetworkConnectivityService, applicationDialog, stateCollectAsState, coroutineScope, viewModel, loadingViewController, function12, mutableState11, snapshotStateMap, mutableState2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                mutableState5 = mutableState11;
                final String str8 = str;
                state2 = state;
                state3 = stateCollectAsState;
                ScaffoldKt.m3990ScaffoldTvnljyQ(modifierFillMaxSize$default7, composableLambdaRememberComposableLambda7, composableLambdaRememberComposableLambda8, null, null, 0, primaryBg4, 0L, null, ComposableLambdaKt.rememberComposableLambda(-287179492, true, new Function3() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$2(z4, f, scrollStateRememberScrollState, arrayList2, str8, viewModel, stateCollectAsState2, focusManager, context, snapshotStateMap, state2, (PaddingValues) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 806879670, 440);
                composer3 = composerStartRestartGroup;
                composer3.endReplaceGroup();
                function14 = function11;
                str3 = "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp";
            } else {
                boxScopeInstance2 = boxScopeInstance;
                mutableState5 = mutableState4;
                composer3 = composerStartRestartGroup;
                function13 = function12;
                state2 = state;
                state3 = stateCollectAsState;
                composer3.startReplaceGroup(1900901969);
                ComposerKt.sourceInformation(composer3, "326@16222L1894,363@18154L178,368@18364L128,322@16011L2495");
                FusionAICameraViewModel cameraViewModel4 = viewModel.getCameraViewModel();
                Modifier modifierFillMaxSize$default8 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                str3 = "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer3, -1324147752, str3);
                zChanged3 = composer3.changed(state3) | composer3.changedInstance(loadingViewController) | composer3.changedInstance(viewModel) | composer3.changedInstance(applicationDialog) | ((i12 & 458752) == 131072);
                workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue = composer3.rememberedValue();
                if (zChanged3) {
                    mutableState6 = mutableState2;
                    Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function117 = function11;
                    WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$6 = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1(viewModel, loadingViewController, applicationDialog, state3, mutableState6, function117, null);
                    sharedWorkfilePhotoViewerViewModel = viewModel;
                    function14 = function117;
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue = workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$6;
                    composer3.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue);
                } else {
                    mutableState6 = mutableState2;
                    Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function118 = function11;
                    WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$7 = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1(viewModel, loadingViewController, applicationDialog, state3, mutableState6, function118, null);
                    sharedWorkfilePhotoViewerViewModel = viewModel;
                    function14 = function118;
                    workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue = workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$7;
                    composer3.updateRememberedValue(workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue);
                }
                Function4 function119 = (Function4) workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1RememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerStart(composer3, -1324087644, str3);
                zChangedInstance4 = composer3.changedInstance(sharedWorkfilePhotoViewerViewModel);
                objRememberedValue8 = composer3.rememberedValue();
                if (!zChangedInstance4) {
                    objRememberedValue8 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$4$0(sharedWorkfilePhotoViewerViewModel, mutableState6, (String) obj2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$4$0(sharedWorkfilePhotoViewerViewModel, mutableState6, (String) obj2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue8);
                }
                Function1 function1110 = (Function1) objRememberedValue8;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerStart(composer3, -1324080974, str3);
                zChangedInstance5 = composer3.changedInstance(sharedWorkfilePhotoViewerViewModel);
                objRememberedValue9 = composer3.rememberedValue();
                if (!zChangedInstance5) {
                    objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$5$0(sharedWorkfilePhotoViewerViewModel, mutableState6);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$5$0(sharedWorkfilePhotoViewerViewModel, mutableState6);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                FusionAICameraViewKt.FusionAICameraView(cameraViewModel4, modifierFillMaxSize$default8, function119, null, null, function1110, 0, z, (Function0) objRememberedValue9, null, composer3, ((i12 << 21) & 29360128) | 48, 600);
                composer3.endReplaceGroup();
            }
            if (WorkfileFusionAIPhotoViewer$lambda$1(state3).getShowCamera()) {
                composer2 = composer3;
                composer2.startReplaceGroup(1904062512);
                composer2.endReplaceGroup();
            } else {
                composer2 = composer3;
                composer2.startReplaceGroup(1904062512);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function9 = function14;
            modifier3 = modifier7;
            function8 = function10;
            function7 = function13;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$20(z, viewModel, modifier3, onDismissed, function8, function9, function7, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoadingViewController WorkfileFusionAIPhotoViewer$lambda$4$0(Context context) {
        LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return companion.create((Activity) context, "Please wait...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WorkfileFusionAIPhotoViewer$lambda$6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkfileFusionAIPhotoViewer$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AttachmentHeader WorkfileFusionAIPhotoViewer$lambda$9(MutableState<AttachmentHeader> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$14$0(SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, Function0 function0) {
        sharedWorkfilePhotoViewerViewModel.onDismissed();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$0(final SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C170@7729L702:WorkfileFusionAIPhotoViewer.kt#1zedq3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1461531887, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewer.<anonymous>.<anonymous> (WorkfileFusionAIPhotoViewer.kt:170)");
            }
            Modifier modifierStatusBarsPadding = WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null));
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierStatusBarsPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -465321673, "C182@8288L121,176@7972L437:WorkfileFusionAIPhotoViewer.kt#1zedq3");
            ComposerKt.sourceInformationMarkerStart(composer, 677736080, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(sharedWorkfilePhotoViewerViewModel) | composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$0$0$0$0(sharedWorkfilePhotoViewerViewModel, function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc("Photo Details", false, false, true, true, false, 0.0f, null, (Function0) objRememberedValue, composer, 224646, 194);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$0$0$0$0(SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, Function0 function0) {
        sharedWorkfilePhotoViewerViewModel.onDismissed();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$1(boolean z, final INetworkConnectivityService iNetworkConnectivityService, final ApplicationDialog applicationDialog, final State state, final CoroutineScope coroutineScope, final SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, final LoadingViewController loadingViewController, final Function1 function1, final MutableState mutableState, final SnapshotStateMap snapshotStateMap, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C192@8723L88,195@8855L1510,220@10409L2099,189@8501L4029:WorkfileFusionAIPhotoViewer.kt#1zedq3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1086417618, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewer.<anonymous>.<anonymous> (WorkfileFusionAIPhotoViewer.kt:189)");
            }
            SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModelWorkfileFusionAIPhotoViewer$lambda$1 = WorkfileFusionAIPhotoViewer$lambda$1(state);
            Modifier modifierImePadding = z ? WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE) : WindowInsetsPadding_androidKt.navigationBarsPadding(Modifier.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composer, 370285866, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$1$0$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 370291512, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(iNetworkConnectivityService) | composer.changedInstance(applicationDialog) | composer.changed(state) | composer.changedInstance(coroutineScope) | composer.changedInstance(sharedWorkfilePhotoViewerViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Function0 function2 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$1$1$0(iNetworkConnectivityService, applicationDialog, coroutineScope, state, sharedWorkfilePhotoViewerViewModel, snapshotStateMap, mutableState2);
                    }
                };
                composer.updateRememberedValue(function2);
                objRememberedValue2 = function2;
            }
            Function0 function3 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 370341829, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            boolean zChanged = composer.changed(state) | composer.changedInstance(applicationDialog) | composer.changedInstance(coroutineScope) | composer.changedInstance(loadingViewController) | composer.changedInstance(sharedWorkfilePhotoViewerViewModel) | composer.changed(function1);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Function0 function4 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$1$2$0(applicationDialog, state, coroutineScope, loadingViewController, sharedWorkfilePhotoViewerViewModel, function1, snapshotStateMap);
                    }
                };
                composer.updateRememberedValue(function4);
                objRememberedValue3 = function4;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            WorkfilePhotoViewerToolbarKt.WorkfilePhotoViewerToolbar(sharedWorkfilePhotoViewerModelWorkfileFusionAIPhotoViewer$lambda$1, modifierImePadding, function0, function3, (Function0) objRememberedValue3, composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$1$0$0(MutableState mutableState) {
        WorkfileFusionAIPhotoViewer$lambda$7(mutableState, !WorkfileFusionAIPhotoViewer$lambda$6(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$1$1$0(INetworkConnectivityService iNetworkConnectivityService, ApplicationDialog applicationDialog, CoroutineScope coroutineScope, State state, SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, SnapshotStateMap snapshotStateMap, MutableState mutableState) {
        WorkfilePhotoModel photo;
        if (iNetworkConnectivityService.getIsOffline()) {
            applicationDialog.displayAlertBar("Unable to retake while offline. Please connect to the internet and try again.", "Unable to connect to the Internet");
            return Unit.INSTANCE;
        }
        PhotoDetailModel currentPhotoDetail = WorkfileFusionAIPhotoViewer$lambda$1(state).getCurrentPhotoDetail();
        if (currentPhotoDetail != null && (photo = currentPhotoDetail.getPhoto()) != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$2$1$1(photo, sharedWorkfilePhotoViewerViewModel, applicationDialog, snapshotStateMap, mutableState, null), 3, null);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$1$2$0(final ApplicationDialog applicationDialog, State state, final CoroutineScope coroutineScope, final LoadingViewController loadingViewController, final SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, final Function1 function1, final SnapshotStateMap snapshotStateMap) {
        final WorkfilePhotoModel photo;
        PhotoDetailModel currentPhotoDetail = WorkfileFusionAIPhotoViewer$lambda$1(state).getCurrentPhotoDetail();
        if (currentPhotoDetail == null || (photo = currentPhotoDetail.getPhoto()) == null) {
            return Unit.INSTANCE;
        }
        applicationDialog.displayNegativePositivePickerDialog(R.string.delete_photo, (CharSequence) null, R.string.cancel_all_caps, R.string.delete_all_caps, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$1$2$0$0(coroutineScope, loadingViewController, photo, sharedWorkfilePhotoViewerViewModel, function1, applicationDialog, snapshotStateMap, dialogInterface, i);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkfileFusionAIPhotoViewer$lambda$19$1$2$0$0(CoroutineScope coroutineScope, LoadingViewController loadingViewController, WorkfilePhotoModel workfilePhotoModel, SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, Function1 function1, ApplicationDialog applicationDialog, SnapshotStateMap snapshotStateMap, DialogInterface dialogInterface, int i) {
        if (i != -1) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$2$3$1$1$1(loadingViewController, workfilePhotoModel, sharedWorkfilePhotoViewerViewModel, function1, applicationDialog, snapshotStateMap, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$2(boolean z, float f, ScrollState scrollState, final List list, String str, final SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, State state, final FocusManager focusManager, final Context context, final SnapshotStateMap snapshotStateMap, State state2, PaddingValues padding, Composer composer, int i) {
        int i2;
        float bottom;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer2, "CN(padding)256@12592L3375:WorkfileFusionAIPhotoViewer.kt#1zedq3");
        if ((i & 6) == 0) {
            i2 = i | (composer2.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-287179492, i2, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewer.<anonymous>.<anonymous> (WorkfileFusionAIPhotoViewer.kt:256)");
            }
            Modifier modifierImePadding = WindowInsetsPadding_androidKt.imePadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null));
            float top = padding.getTop();
            if (!z) {
                bottom = padding.getBottom();
            } else {
                bottom = Dp.m9424constructorimpl(f + Dp.m9424constructorimpl(8.0f));
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(PaddingKt.m2048paddingqDBjuR0$default(modifierImePadding, 0.0f, top, 0.0f, bottom, 5, null), scrollState, true, null, false, 12, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -119798178, "C:WorkfileFusionAIPhotoViewer.kt#1zedq3");
            if (!WorkfileFusionAIPhotoViewer$lambda$2(state).isEmpty()) {
                composer2.startReplaceGroup(-119753136);
                ComposerKt.sourceInformation(composer2, "274@13467L12,275@13530L282,295@14760L875,271@13287L2348");
                Modifier modifierAspectRatio$default = AspectRatioKt.aspectRatio$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                boolean z2 = WorkfileFusionAIPhotoViewer$lambda$2(state).size() > 1;
                CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement = CCCHorizontalPagerIndicatorPlacement.OverlayBottomCenter;
                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(12.0f), 7, null);
                float fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                float fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                PaddingValues paddingValuesM2039PaddingValuesYgX7TsA$default = PaddingKt.m2039PaddingValuesYgX7TsA$default(Dp.m9424constructorimpl(12.0f), 0.0f, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, -1666427566, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                Object objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$2$0$0$0((Pair) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, -1666425280, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(list) | composer2.changedInstance(sharedWorkfilePhotoViewerViewModel);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$2$0$1$0(list, sharedWorkfilePhotoViewerViewModel, (String) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ContinousHorizontalPagerKt.m10680ContinousHorizontalPagerx8gokBg(list, str, function1, (Function1) objRememberedValue2, modifierAspectRatio$default, true, z2, cCCHorizontalPagerIndicatorPlacement, modifierM2048paddingqDBjuR0$default, fM9424constructorimpl, fM9424constructorimpl2, jM6624getWhite0d7_KjU, 1.0f, 0.4f, 0, paddingValuesM2039PaddingValuesYgX7TsA$default, ComposableLambdaKt.rememberComposableLambda(-1798446114, true, new Function3() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$2$0$2(sharedWorkfilePhotoViewerViewModel, focusManager, context, snapshotStateMap, (Pair) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer, 918774144, 1772982, 16384);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-117474884);
                composer2.endReplaceGroup();
            }
            PhotoDetailViewModel photoDetailViewModelWorkfileFusionAIPhotoViewer$lambda$3 = WorkfileFusionAIPhotoViewer$lambda$3(state2);
            if (photoDetailViewModelWorkfileFusionAIPhotoViewer$lambda$3 != null) {
                composer2.startReplaceGroup(-117416821);
                ComposerKt.sourceInformation(composer2, "*314@15757L170");
                WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView(photoDetailViewModelWorkfileFusionAIPhotoViewer$lambda$3, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer2, 48, 0);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-117416822);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WorkfileFusionAIPhotoViewer$lambda$19$2$0$0$0(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) it.getFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$2$0$1$0(List list, SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, String selectedKey) {
        String guid;
        Object next;
        PhotoDetailViewModel photoDetailViewModel;
        StateFlow<PhotoDetailModel> model;
        PhotoDetailModel value;
        WorkfilePhotoModel photo;
        AttachmentHeader attachment;
        Intrinsics.checkNotNullParameter(selectedKey, "selectedKey");
        Iterator it = list.iterator();
        do {
            guid = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Pair) next).getFirst(), selectedKey));
        Pair pair = (Pair) next;
        if (pair != null && (photoDetailViewModel = (PhotoDetailViewModel) pair.getSecond()) != null && (model = photoDetailViewModel.getModel()) != null && (value = model.getValue()) != null && (photo = value.getPhoto()) != null && (attachment = photo.getAttachment()) != null) {
            guid = attachment.getGuid();
        }
        sharedWorkfilePhotoViewerViewModel.onPhotoSelected(guid);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$2$0$2(SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, final FocusManager focusManager, final Context context, final SnapshotStateMap snapshotStateMap, Pair pagerItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(pagerItem, "pagerItem");
        ComposerKt.sourceInformation(composer, "CN(pagerItem)301@15159L119,304@15328L184,297@14898L711:WorkfileFusionAIPhotoViewer.kt#1zedq3");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1798446114, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkfileFusionAIPhotoViewer.kt:296)");
        }
        AttachmentHeader attachment = ((PhotoDetailViewModel) pagerItem.getSecond()).getModel().getValue().getPhoto().getAttachment();
        String guid = attachment != null ? attachment.getGuid() : null;
        Bitmap bitmap = guid != null ? (Bitmap) snapshotStateMap.get(guid) : null;
        ComposerKt.sourceInformationMarkerStart(composer, -1729849675, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$2$0$2$1$0(snapshotStateMap, (String) obj, (Bitmap) obj2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function2 function2 = (Function2) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1729844202, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(focusManager) | composer.changedInstance(context);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer$lambda$19$2$0$2$2$0(focusManager, context);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        WorkfilePhotoViewKt.WorkfilePhotoView(guid, sharedWorkfilePhotoViewerViewModel, bitmap, function2, (Function0) objRememberedValue2, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 199680, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$2$0$2$1$0(SnapshotStateMap snapshotStateMap, String guid, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        snapshotStateMap.put(guid, bitmap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$2$0$2$2$0(FocusManager focusManager, Context context) {
        focusManager.clearFocus(true);
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        KeyboardUtil.hide((Activity) context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$4$0(SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(null);
        sharedWorkfilePhotoViewerViewModel.onPhotoSelected(it);
        sharedWorkfilePhotoViewerViewModel.onCameraDismissed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$5$0(SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, MutableState mutableState) {
        mutableState.setValue(null);
        sharedWorkfilePhotoViewerViewModel.onCameraDismissed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAIPhotoViewer$lambda$19$6$0(State state, MutableState mutableState, PickerItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        PhotoDetailViewModel photoDetailViewModelWorkfileFusionAIPhotoViewer$lambda$3 = WorkfileFusionAIPhotoViewer$lambda$3(state);
        Intrinsics.checkNotNull(photoDetailViewModelWorkfileFusionAIPhotoViewer$lambda$3);
        photoDetailViewModelWorkfileFusionAIPhotoViewer$lambda$3.onShareWithChanged(PickerItem.copy$default(item, null, null, Boolean.valueOf(!item.isSelected()), !item.isSelected(), 3, null));
        WorkfileFusionAIPhotoViewer$lambda$7(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b2, code lost:
    
        if (r9 == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x013e, code lost:
    
        if (onRetakePhoto(r4, r2, r14, r12, r13, false, r15) == r1) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object onRetakePhoto(com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel r9, byte[] r10, com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel r11, com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r12, com.cccis.framework.ui.android.ApplicationDialog r13, boolean r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt.onRetakePhoto(com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel, byte[], com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel, com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController, com.cccis.framework.ui.android.ApplicationDialog, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object onRetakePhoto$default(SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, byte[] bArr, WorkfilePhotoModel workfilePhotoModel, LoadingViewController loadingViewController, ApplicationDialog applicationDialog, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 32) != 0) {
            z = true;
        }
        return onRetakePhoto(sharedWorkfilePhotoViewerViewModel, bArr, workfilePhotoModel, loadingViewController, applicationDialog, z, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$onRetakePhoto$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$onRetakePhoto$2", f = "WorkfileFusionAIPhotoViewer.kt", i = {}, l = {411, 412}, m = "invokeSuspend", n = {}, nl = {412, TypedValues.CycleType.TYPE_PATH_ROTATE}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ApplicationDialog $appDialog;
        final /* synthetic */ LoadingViewController $loadingView;
        final /* synthetic */ Throwable $mappedError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LoadingViewController loadingViewController, ApplicationDialog applicationDialog, Throwable th, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$loadingView = loadingViewController;
            this.$appDialog = applicationDialog;
            this.$mappedError = th;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$loadingView, this.$appDialog, this.$mappedError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r10.$appDialog, r10.$mappedError, "Failed to retake photo", null, r10, 4, null) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r11)
                goto L44
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1a:
                kotlin.ResultKt.throwOnFailure(r11)
                goto L2f
            L1e:
                kotlin.ResultKt.throwOnFailure(r11)
                com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r11 = r10.$loadingView
                r1 = r10
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r10.label = r3
                java.lang.Object r11 = r11.hideAsync(r1)
                if (r11 != r0) goto L2f
                goto L43
            L2f:
                com.cccis.framework.ui.android.ApplicationDialog r3 = r10.$appDialog
                java.lang.Throwable r4 = r10.$mappedError
                r7 = r10
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r10.label = r2
                java.lang.String r5 = "Failed to retake photo"
                r6 = 0
                r8 = 4
                r9 = 0
                java.lang.Object r10 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r3, r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    /* JADX WARN: Code duplicated, block: B:45:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x0125  */
    /* JADX WARN: Code duplicated, block: B:49:0x0129  */
    /* JADX WARN: Code duplicated, block: B:53:0x018e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0196  */
    /* JADX WARN: Code duplicated, block: B:58:0x019d  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:62:0x0208  */
    /* JADX WARN: Code duplicated, block: B:63:0x020a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0220  */
    /* JADX WARN: Code duplicated, block: B:72:0x0252  */
    /* JADX WARN: Code duplicated, block: B:74:0x0257  */
    /* JADX WARN: Code duplicated, block: B:77:0x0261  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    private static final <T> void ShareOptionsPopup(final List<PickerItem<T>> list, final Function1<? super PickerItem<T>, Unit> function1, Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        String str;
        WorkfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1 workfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1RememberedValue;
        Function0<ComposeUiNode> constructor;
        int i3;
        PickerItem pickerItem;
        PickerItem pickerItem2;
        String str2;
        boolean z2;
        final PickerItem pickerItem3;
        boolean zChangedInstance;
        Object objRememberedValue;
        Composer composerStartRestartGroup = composer.startRestartGroup(773385957);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ShareOptionsPopup)N(items,onOptionSelected,modifier)443@20656L61,440@20561L819:WorkfileFusionAIPhotoViewer.kt#1zedq3");
        int i4 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i5 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(773385957, i4, -1, "com.cccis.cccone.views.workFile.common.photoViewer.ShareOptionsPopup (WorkfileFusionAIPhotoViewer.kt:439)");
                }
                Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(modifier4, Dp.m9424constructorimpl(300.0f));
                Unit unit = Unit.INSTANCE;
                str = "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 194570306, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
                workfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (workfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    workfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1RememberedValue = WorkfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1.INSTANCE;
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(BackgroundKt.m1454backgroundbw27NRU(SuspendingPointerInputFilterKt.pointerInput(modifierM2095width3ABfNKs, unit, (PointerInputEventHandler) workfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1RememberedValue), ColorKt.getOptionPopupBackground(), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(12.0f))), Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(16.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2047paddingqDBjuR0);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1151904127, "C:WorkfileFusionAIPhotoViewer.kt#1zedq3");
                composerStartRestartGroup.startReplaceGroup(-314252676);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*459@21288L62,456@21157L207");
                i3 = 0;
                for (T t : list) {
                    int i6 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    pickerItem = (PickerItem) t;
                    if (i3 > 0) {
                        composerStartRestartGroup.startReplaceGroup(899769842);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "451@20970L40,452@21027L45,453@21089L40");
                        SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composerStartRestartGroup, 6);
                        str2 = str;
                        pickerItem2 = pickerItem;
                        DividerKt.m3624HorizontalDivider9IZ8Weo(null, 0.0f, ColorKt.getOptionPopupDivider(), composerStartRestartGroup, 384, 3);
                        SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        pickerItem2 = pickerItem;
                        str2 = str;
                        composerStartRestartGroup.startReplaceGroup(899953393);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    String display = pickerItem2.getDisplay();
                    boolean zIsSelected = pickerItem2.isSelected();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1633532529, str2);
                    if ((i4 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    pickerItem3 = pickerItem2;
                    zChangedInstance = z2 | composerStartRestartGroup.changedInstance(pickerItem3);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkfileFusionAIPhotoViewerKt.ShareOptionsPopup$lambda$1$0$0$0(function1, pickerItem3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ShareOptionsPopupRow(display, zIsSelected, (Function0) objRememberedValue, composerStartRestartGroup, 0);
                    str = str2;
                    i3 = i6;
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkfileFusionAIPhotoViewerKt.ShareOptionsPopup$lambda$2(list, function1, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        modifier2 = modifier;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i5 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(773385957, i4, -1, "com.cccis.cccone.views.workFile.common.photoViewer.ShareOptionsPopup (WorkfileFusionAIPhotoViewer.kt:439)");
            }
            Modifier modifierM2095width3ABfNKs2 = SizeKt.m2095width3ABfNKs(modifier4, Dp.m9424constructorimpl(300.0f));
            Unit unit2 = Unit.INSTANCE;
            str = "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 194570306, "CC(remember):WorkfileFusionAIPhotoViewer.kt#9igjgp");
            workfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (workfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                workfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1RememberedValue = WorkfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1.INSTANCE;
                composerStartRestartGroup.updateRememberedValue(workfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM2047paddingqDBjuR1 = PaddingKt.m2047paddingqDBjuR0(BackgroundKt.m1454backgroundbw27NRU(SuspendingPointerInputFilterKt.pointerInput(modifierM2095width3ABfNKs2, unit2, (PointerInputEventHandler) workfileFusionAIPhotoViewerKt$ShareOptionsPopup$1$1RememberedValue), ColorKt.getOptionPopupBackground(), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(12.0f))), Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(16.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2047paddingqDBjuR1);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1151904127, "C:WorkfileFusionAIPhotoViewer.kt#1zedq3");
            composerStartRestartGroup.startReplaceGroup(-314252676);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*459@21288L62,456@21157L207");
            i3 = 0;
            while (r0.hasNext()) {
                int i7 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                pickerItem = (PickerItem) t;
                if (i3 > 0) {
                    composerStartRestartGroup.startReplaceGroup(899769842);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "451@20970L40,452@21027L45,453@21089L40");
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composerStartRestartGroup, 6);
                    str2 = str;
                    pickerItem2 = pickerItem;
                    DividerKt.m3624HorizontalDivider9IZ8Weo(null, 0.0f, ColorKt.getOptionPopupDivider(), composerStartRestartGroup, 384, 3);
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    pickerItem2 = pickerItem;
                    str2 = str;
                    composerStartRestartGroup.startReplaceGroup(899953393);
                    composerStartRestartGroup.endReplaceGroup();
                }
                String display2 = pickerItem2.getDisplay();
                boolean zIsSelected2 = pickerItem2.isSelected();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1633532529, str2);
                if ((i4 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pickerItem3 = pickerItem2;
                zChangedInstance = z2 | composerStartRestartGroup.changedInstance(pickerItem3);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerKt.ShareOptionsPopup$lambda$1$0$0$0(function1, pickerItem3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerKt.ShareOptionsPopup$lambda$1$0$0$0(function1, pickerItem3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ShareOptionsPopupRow(display2, zIsSelected2, (Function0) objRememberedValue, composerStartRestartGroup, 0);
                str = str2;
                i3 = i7;
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileFusionAIPhotoViewerKt.ShareOptionsPopup$lambda$2(list, function1, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareOptionsPopup$lambda$1$0$0$0(Function1 function1, PickerItem pickerItem) {
        function1.invoke(pickerItem);
        return Unit.INSTANCE;
    }

    private static final void ShareOptionsPopupRow(final String str, final boolean z, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composer3;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-598587812);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ShareOptionsPopupRow)N(title,isChecked,onClick)473@21506L672:WorkfileFusionAIPhotoViewer.kt#1zedq3");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i4 = i2;
        if (!composerStartRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-598587812, i4, -1, "com.cccis.cccone.views.workFile.common.photoViewer.ShareOptionsPopupRow (WorkfileFusionAIPhotoViewer.kt:472)");
            }
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(24.0f)), false, null, null, null, function0, 15, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1490clickableoSLSa3U$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 581342228, "C491@22019L39,493@22068L104:WorkfileFusionAIPhotoViewer.kt#1zedq3");
            if (z) {
                composerStartRestartGroup.startReplaceGroup(581362594);
                ComposerKt.sourceInformation(composerStartRestartGroup, "481@21738L192");
                i3 = i4;
                IconKt.m3745Iconww6aTOc(CheckKt.getCheck(Icons.Outlined.INSTANCE), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), ColorKt.getGreen(), composerStartRestartGroup, 3504, 0);
                composer3 = composerStartRestartGroup;
                composer3.endReplaceGroup();
            } else {
                composer3 = composerStartRestartGroup;
                i3 = i4;
                composer3.startReplaceGroup(581564931);
                ComposerKt.sourceInformation(composer3, "488@21960L39");
                SpacerKt.Spacer(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composer3, 6);
                composer3.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composer3, 6);
            Composer composer4 = composer3;
            TextKt.m4297TextNvy7gAk(str, null, ColorKt.getSecondaryBg(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer4, (i3 & 14) | 24960, 0, 262122);
            composer2 = composer4;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileFusionAIPhotoViewerKt.ShareOptionsPopupRow$lambda$1(str, z, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedWorkfilePhotoViewerModel WorkfileFusionAIPhotoViewer$lambda$1(State<SharedWorkfilePhotoViewerModel> state) {
        return state.getValue();
    }

    private static final List<PhotoDetailViewModel> WorkfileFusionAIPhotoViewer$lambda$2(State<? extends List<? extends PhotoDetailViewModel>> state) {
        return (List) state.getValue();
    }

    private static final PhotoDetailViewModel WorkfileFusionAIPhotoViewer$lambda$3(State<? extends PhotoDetailViewModel> state) {
        return state.getValue();
    }
}
