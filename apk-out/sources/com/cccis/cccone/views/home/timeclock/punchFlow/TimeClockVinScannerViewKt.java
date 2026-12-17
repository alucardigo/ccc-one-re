package com.cccis.cccone.views.home.timeclock.punchFlow;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.window.core.layout.WindowSizeClass;
import com.cccis.cccone.R;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.MaxSelectedRepairOrdersReachedException;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.ScannedROInfo;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.SharedVinCaptureMode;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockVinScannerModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockVinScannerViewModel;
import com.cccis.cccone.views.vinScan.vinCapture.CaptureView;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.framework.barcodeScanner.VinCaptureMode;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity;
import io.ktor.http.LinkHeader;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: TimeClockVinScannerView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0010H\u0002\u001a\r\u0010\u0011\u001a\u00020\u0012*\u00020\u0013H\u0082\u0010\u001a\b\u0010\u0014\u001a\u00020\u000bH\u0007\u001a1\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001aH\u0001¢\u0006\u0002\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\u0010!\u001a3\u0010\"\u001a\u00020\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\b\b\u0002\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\u0010#\u001a3\u0010$\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00102\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00160&2\b\b\u0002\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\u0010'\u001a5\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\b\b\u0002\u0010\u001f\u001a\u00020 H\u0003¢\u0006\u0002\u0010-\u001a\u001f\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u0002002\b\b\u0002\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\u00101\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u00062²\u0006\n\u00103\u001a\u000204X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u00020+X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020+X\u008a\u008e\u0002²\u0006\u0012\u00107\u001a\n\u0012\u0004\u0012\u000209\u0018\u000108X\u008a\u008e\u0002²\u0006\u0012\u0010:\u001a\n\u0012\u0004\u0012\u00020;\u0018\u000108X\u008a\u008e\u0002²\u0006\n\u0010<\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u0010=\u001a\u0004\u0018\u00010>X\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020+X\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u00020\u0006X\u008a\u0084\u0002"}, d2 = {"ERROR_UNABLE_TO_LOCATE", "", "ERROR_MAX_SELECTED", "ERROR_SCAN_FAILED", "CAMERA_PERMISSION_REQUIRED", "GUIDELINE_BARCODE_WIDTH_FRACTION", "", "GUIDELINE_BARCODE_HEIGHT_FRACTION", "GUIDELINE_QR_WIDTH_FRACTION", "GUIDELINE_QR_ASPECT_RATIO", "GUIDELINE_ANIMATION_MILLIS", "", "RESUME_SCANNING_DELAY_MILLIS", "", "toVinCaptureMode", "Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/SharedVinCaptureMode;", "findBaseActivity", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/content/Context;", "vinScanHeaderIconRes", "TimeClockVinScannerView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockVinScannerViewModel;", "onDone", "Lkotlin/Function0;", "onBack", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockVinScannerViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "VinScanGuideline", "mode", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/SharedVinCaptureMode;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "VinScanHeader", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "VinScanModeTabs", "onModeChanged", "Lkotlin/Function1;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/SharedVinCaptureMode;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "VinScanTab", LinkHeader.Parameters.Title, "selected", "", "onClick", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "VinScanRoInfoOverlay", "info", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/ScannedROInfo;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/ScannedROInfo;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockVinScannerModel;", "torchOn", "scanBusy", "matchingWorkfiles", "", "Lcom/cccis/cccone/domainobjects/WorkFile;", "matchingRepairOrders", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "zoomValue", "zoomBounds", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/ZoomBounds;", "hasCameraPermission", "qrProgress"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockVinScannerViewKt {
    private static final String CAMERA_PERMISSION_REQUIRED = "Camera access is required to scan VINs.\nEnable the Camera permission in Settings.";
    private static final String ERROR_MAX_SELECTED = "Maximum repair order selection reached";
    private static final String ERROR_SCAN_FAILED = "Unable to read this barcode. Try scanning it again.";
    private static final String ERROR_UNABLE_TO_LOCATE = "Unable to locate this repair order at this time";
    private static final int GUIDELINE_ANIMATION_MILLIS = 300;
    private static final float GUIDELINE_BARCODE_HEIGHT_FRACTION = 0.9f;
    private static final float GUIDELINE_BARCODE_WIDTH_FRACTION = 0.5f;
    private static final float GUIDELINE_QR_ASPECT_RATIO = 1.0f;
    private static final float GUIDELINE_QR_WIDTH_FRACTION = 0.7f;
    private static final long RESUME_SCANNING_DELAY_MILLIS = 2000;

    /* JADX INFO: compiled from: TimeClockVinScannerView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SharedVinCaptureMode.values().length];
            try {
                iArr[SharedVinCaptureMode.Barcode.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SharedVinCaptureMode.QrCode.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SharedVinCaptureMode.Manual.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Lifecycle.Event.values().length];
            try {
                iArr2[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static final Unit TimeClockVinScannerView$lambda$29(TimeClockVinScannerViewModel timeClockVinScannerViewModel, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        TimeClockVinScannerView(timeClockVinScannerViewModel, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit VinScanGuideline$lambda$2(SharedVinCaptureMode sharedVinCaptureMode, Modifier modifier, int i, int i2, Composer composer, int i3) {
        VinScanGuideline(sharedVinCaptureMode, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit VinScanHeader$lambda$1(Function0 function0, Function0 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        VinScanHeader(function0, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit VinScanModeTabs$lambda$1(SharedVinCaptureMode sharedVinCaptureMode, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        VinScanModeTabs(sharedVinCaptureMode, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit VinScanRoInfoOverlay$lambda$1(ScannedROInfo scannedROInfo, Modifier modifier, int i, int i2, Composer composer, int i3) {
        VinScanRoInfoOverlay(scannedROInfo, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit VinScanTab$lambda$1(String str, boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        VinScanTab(str, z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final VinCaptureMode toVinCaptureMode(SharedVinCaptureMode sharedVinCaptureMode) {
        int i = WhenMappings.$EnumSwitchMapping$0[sharedVinCaptureMode.ordinal()];
        if (i == 1) {
            return VinCaptureMode.BarCode;
        }
        if (i == 2) {
            return VinCaptureMode.QRCode;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return VinCaptureMode.Manual;
    }

    private static final BaseActivity findBaseActivity(Context context) {
        while (!(context instanceof BaseActivity)) {
            if (!(context instanceof ContextWrapper)) {
                throw new IllegalStateException("No BaseActivity found in context chain".toString());
            }
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
        }
        return (BaseActivity) context;
    }

    public static final int vinScanHeaderIconRes() {
        return R.drawable.ic_vinscan;
    }

    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, int] */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v27 java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void TimeClockVinScannerView(com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockVinScannerViewModel r48, final kotlin.jvm.functions.Function0<kotlin.Unit> r49, final kotlin.jvm.functions.Function0<kotlin.Unit> r50, androidx.compose.runtime.Composer r51, final int r52) {
        /*
            Method dump skipped, instruction units count: 3169
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt.TimeClockVinScannerView(com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockVinScannerViewModel, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    private static final boolean TimeClockVinScannerView$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TimeClockVinScannerView$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TimeClockVinScannerView$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TimeClockVinScannerView$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final List<WorkFile> TimeClockVinScannerView$lambda$8(MutableState<List<WorkFile>> mutableState) {
        return mutableState.getValue();
    }

    private static final List<TimeClockRepairOrderModel> TimeClockVinScannerView$lambda$11(MutableState<List<TimeClockRepairOrderModel>> mutableState) {
        return mutableState.getValue();
    }

    private static final float TimeClockVinScannerView$lambda$14(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final ZoomBounds TimeClockVinScannerView$lambda$17(MutableState<ZoomBounds> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TimeClockVinScannerView$lambda$20(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TimeClockVinScannerView$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$22$0(MutableState mutableState, boolean z) {
        TimeClockVinScannerView$lambda$21(mutableState, z);
        return Unit.INSTANCE;
    }

    private static final void TimeClockVinScannerView$showScanError(ApplicationDialog applicationDialog, final TimeClockVinCaptureController timeClockVinCaptureController, String str) {
        applicationDialog.displayAlertBar(str, null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda24
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                timeClockVinCaptureController.resumeScanning();
            }
        });
    }

    private static final void TimeClockVinScannerView$showWorkfilePicker(TimeClockVinCaptureController timeClockVinCaptureController, MutableState<List<WorkFile>> mutableState, List<? extends WorkFile> list) {
        timeClockVinCaptureController.setCaptureEnabled(false);
        mutableState.setValue(list);
    }

    private static final void TimeClockVinScannerView$showRepairOrderPicker(TimeClockVinCaptureController timeClockVinCaptureController, MutableState<Boolean> mutableState, MutableState<List<TimeClockRepairOrderModel>> mutableState2, List<TimeClockRepairOrderModel> list) {
        TimeClockVinScannerView$lambda$6(mutableState, false);
        timeClockVinCaptureController.setCaptureEnabled(false);
        mutableState2.setValue(list);
    }

    private static final void TimeClockVinScannerView$dismissWorkfilePicker(TimeClockVinCaptureController timeClockVinCaptureController, MutableState<List<WorkFile>> mutableState) {
        mutableState.setValue(null);
        timeClockVinCaptureController.setCaptureEnabled(true);
    }

    private static final void TimeClockVinScannerView$dismissRepairOrderPicker(TimeClockVinCaptureController timeClockVinCaptureController, MutableState<List<TimeClockRepairOrderModel>> mutableState) {
        mutableState.setValue(null);
        timeClockVinCaptureController.setCaptureEnabled(true);
    }

    private static final void TimeClockVinScannerView$resumeScanningAfterDelay(TimeClockVinCaptureController timeClockVinCaptureController) {
        Duration.Companion companion = Duration.INSTANCE;
        timeClockVinCaptureController.m11063resumeScanningAfterDelayLRDsOJo(DurationKt.toDuration(2000L, DurationUnit.MILLISECONDS));
    }

    private static final void TimeClockVinScannerView$onWorkfilePickerBack(TimeClockVinCaptureController timeClockVinCaptureController, MutableState<List<WorkFile>> mutableState) {
        TimeClockVinScannerView$dismissWorkfilePicker(timeClockVinCaptureController, mutableState);
        TimeClockVinScannerView$resumeScanningAfterDelay(timeClockVinCaptureController);
    }

    private static final void TimeClockVinScannerView$onRepairOrderPickerBack(TimeClockVinCaptureController timeClockVinCaptureController, MutableState<List<TimeClockRepairOrderModel>> mutableState) {
        TimeClockVinScannerView$dismissRepairOrderPicker(timeClockVinCaptureController, mutableState);
        TimeClockVinScannerView$resumeScanningAfterDelay(timeClockVinCaptureController);
    }

    private static final void TimeClockVinScannerView$onRepairOrderScanned(TimeClockVinScannerViewModel timeClockVinScannerViewModel, MutableState<Boolean> mutableState, TimeClockVinCaptureController timeClockVinCaptureController, ApplicationDialog applicationDialog, Long l) {
        TimeClockVinScannerView$lambda$6(mutableState, false);
        try {
            timeClockVinScannerViewModel.onWorkfileScanned(l);
            TimeClockVinScannerView$resumeScanningAfterDelay(timeClockVinCaptureController);
        } catch (MaxSelectedRepairOrdersReachedException unused) {
            TimeClockVinScannerView$showScanError(applicationDialog, timeClockVinCaptureController, ERROR_MAX_SELECTED);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            TracerKt.getTracerX().traceError(ERROR_UNABLE_TO_LOCATE, KMPErrorFactory.INSTANCE.createError(e2));
            TimeClockVinScannerView$showScanError(applicationDialog, timeClockVinCaptureController, ERROR_UNABLE_TO_LOCATE);
        }
    }

    private static final void TimeClockVinScannerView$onWorkfileSelected(TimeClockVinScannerViewModel timeClockVinScannerViewModel, MutableState<Boolean> mutableState, TimeClockVinCaptureController timeClockVinCaptureController, ApplicationDialog applicationDialog, WorkFile workFile) {
        TimeClockVinScannerView$onRepairOrderScanned(timeClockVinScannerViewModel, mutableState, timeClockVinCaptureController, applicationDialog, workFile.id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$26$0(final TimeClockVinCaptureController timeClockVinCaptureController, final MutableState mutableState, final TimeClockVinScannerViewModel timeClockVinScannerViewModel, final ApplicationDialog applicationDialog, final MutableState mutableState2, final MutableState mutableState3, final MutableFloatState mutableFloatState, final MutableState mutableState4) {
        timeClockVinCaptureController.setOnScanStarted(new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeClockVinScannerViewKt.TimeClockVinScannerView$lambda$26$0$0(mutableState);
            }
        });
        timeClockVinCaptureController.setOnResolveVinLocally(new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeClockVinScannerViewKt.TimeClockVinScannerView$lambda$26$0$1(timeClockVinScannerViewModel, mutableState, timeClockVinCaptureController, applicationDialog, mutableState2, (String) obj));
            }
        });
        timeClockVinCaptureController.setOnZoomBoundsReady(new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockVinScannerViewKt.TimeClockVinScannerView$lambda$26$0$2(mutableState3, mutableFloatState, (ZoomBounds) obj);
            }
        });
        timeClockVinCaptureController.setOnWorkfiles(new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockVinScannerViewKt.TimeClockVinScannerView$lambda$26$0$3(mutableState, applicationDialog, timeClockVinCaptureController, timeClockVinScannerViewModel, mutableState4, (List) obj);
            }
        });
        timeClockVinCaptureController.setOnNoWorkfile(new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeClockVinScannerViewKt.TimeClockVinScannerView$lambda$26$0$4(mutableState, applicationDialog, timeClockVinCaptureController);
            }
        });
        timeClockVinCaptureController.setOnDecodeError(new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockVinScannerViewKt.TimeClockVinScannerView$lambda$26$0$5(mutableState, applicationDialog, timeClockVinCaptureController, (Throwable) obj);
            }
        });
        timeClockVinCaptureController.setOnCameraAccessDenied(new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeClockVinScannerViewKt.TimeClockVinScannerView$lambda$26$0$6(mutableState, applicationDialog, timeClockVinCaptureController);
            }
        });
        timeClockVinCaptureController.setOnVinCaptureFailed(new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockVinScannerViewKt.TimeClockVinScannerView$lambda$26$0$7(mutableState, applicationDialog, timeClockVinCaptureController, (Throwable) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$26$0$0(MutableState mutableState) {
        TimeClockVinScannerView$lambda$6(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TimeClockVinScannerView$lambda$26$0$1(TimeClockVinScannerViewModel timeClockVinScannerViewModel, MutableState mutableState, TimeClockVinCaptureController timeClockVinCaptureController, ApplicationDialog applicationDialog, MutableState mutableState2, String str) {
        VinMatchClassification vinMatchClassificationClassifyVinMatches = TimeClockVinMatcherKt.classifyVinMatches(TimeClockVinMatcherKt.matchCandidatesByVin(str, timeClockVinScannerViewModel.getModel().getValue().getRepairOrders(), new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockVinScannerViewKt.TimeClockVinScannerView$lambda$26$0$1$0((TimeClockRepairOrderModel) obj);
            }
        }));
        if (Intrinsics.areEqual(vinMatchClassificationClassifyVinMatches, VinMatchClassification.None.INSTANCE)) {
            return false;
        }
        if (vinMatchClassificationClassifyVinMatches instanceof VinMatchClassification.Single) {
            TimeClockVinScannerView$onRepairOrderScanned(timeClockVinScannerViewModel, mutableState, timeClockVinCaptureController, applicationDialog, Long.valueOf(((VinMatchClassification.Single) vinMatchClassificationClassifyVinMatches).getId()));
            return true;
        }
        if (!(vinMatchClassificationClassifyVinMatches instanceof VinMatchClassification.Many)) {
            throw new NoWhenBranchMatchedException();
        }
        TimeClockVinScannerView$showRepairOrderPicker(timeClockVinCaptureController, mutableState, mutableState2, ((VinMatchClassification.Many) vinMatchClassificationClassifyVinMatches).getRepairOrders());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TimeClockVinScannerView$lambda$26$0$1$0(TimeClockRepairOrderModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSearchItem().getVehicleVin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$26$0$2(MutableState mutableState, MutableFloatState mutableFloatState, ZoomBounds bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        mutableState.setValue(bounds);
        mutableFloatState.setFloatValue(RangesKt.coerceIn(TimeClockVinScannerView$lambda$14(mutableFloatState), bounds.getMinRatio(), bounds.getMaxRatio()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$26$0$3(MutableState mutableState, ApplicationDialog applicationDialog, TimeClockVinCaptureController timeClockVinCaptureController, TimeClockVinScannerViewModel timeClockVinScannerViewModel, MutableState mutableState2, List workfiles) {
        Intrinsics.checkNotNullParameter(workfiles, "workfiles");
        TimeClockVinScannerView$lambda$6(mutableState, false);
        int size = workfiles.size();
        if (size == 0) {
            TimeClockVinScannerView$showScanError(applicationDialog, timeClockVinCaptureController, ERROR_UNABLE_TO_LOCATE);
        } else if (size == 1) {
            TimeClockVinScannerView$onWorkfileSelected(timeClockVinScannerViewModel, mutableState, timeClockVinCaptureController, applicationDialog, (WorkFile) CollectionsKt.single(workfiles));
        } else {
            TimeClockVinScannerView$showWorkfilePicker(timeClockVinCaptureController, mutableState2, workfiles);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$26$0$4(MutableState mutableState, ApplicationDialog applicationDialog, TimeClockVinCaptureController timeClockVinCaptureController) {
        TimeClockVinScannerView$lambda$6(mutableState, false);
        TimeClockVinScannerView$showScanError(applicationDialog, timeClockVinCaptureController, ERROR_UNABLE_TO_LOCATE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$26$0$5(MutableState mutableState, ApplicationDialog applicationDialog, TimeClockVinCaptureController timeClockVinCaptureController, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TimeClockVinScannerView$lambda$6(mutableState, false);
        TimeClockVinScannerView$showScanError(applicationDialog, timeClockVinCaptureController, ERROR_UNABLE_TO_LOCATE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$26$0$6(MutableState mutableState, ApplicationDialog applicationDialog, TimeClockVinCaptureController timeClockVinCaptureController) {
        TimeClockVinScannerView$lambda$6(mutableState, false);
        TimeClockVinScannerView$showScanError(applicationDialog, timeClockVinCaptureController, CAMERA_PERMISSION_REQUIRED);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$26$0$7(MutableState mutableState, ApplicationDialog applicationDialog, TimeClockVinCaptureController timeClockVinCaptureController, Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        TimeClockVinScannerView$lambda$6(mutableState, false);
        TracerKt.getTracerX().traceError(ERROR_SCAN_FAILED, KMPErrorFactory.INSTANCE.createError(error));
        TimeClockVinScannerView$showScanError(applicationDialog, timeClockVinCaptureController, ERROR_SCAN_FAILED);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult TimeClockVinScannerView$lambda$27$0(final LifecycleOwner lifecycleOwner, final Context context, final TimeClockVinCaptureController timeClockVinCaptureController, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda25
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                TimeClockVinScannerViewKt.TimeClockVinScannerView$lambda$27$0$0(context, timeClockVinCaptureController, mutableState, lifecycleOwner2, event);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$TimeClockVinScannerView$lambda$27$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                lifecycleOwner.getLifecycle().removeObserver(lifecycleEventObserver);
                timeClockVinCaptureController.dispose();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeClockVinScannerView$lambda$27$0$0(Context context, TimeClockVinCaptureController timeClockVinCaptureController, MutableState mutableState, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = WhenMappings.$EnumSwitchMapping$1[event.ordinal()];
        if (i == 1) {
            TimeClockVinScannerView$lambda$21(mutableState, ContextCompat.checkSelfPermission(context, "android.permission.CAMERA") == 0);
            timeClockVinCaptureController.onResume();
        } else {
            if (i != 2) {
                return;
            }
            timeClockVinCaptureController.onPause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$28$0$0$0(TimeClockVinScannerViewModel timeClockVinScannerViewModel, TimeClockVinCaptureController timeClockVinCaptureController, SharedVinCaptureMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        timeClockVinScannerViewModel.onModeChanged(mode);
        timeClockVinCaptureController.setCaptureMode(toVinCaptureMode(mode));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CaptureView TimeClockVinScannerView$lambda$28$0$1$0$0(TimeClockVinCaptureController timeClockVinCaptureController, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        timeClockVinCaptureController.start();
        return timeClockVinCaptureController.getCaptureView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$28$0$1$1$0$0(TimeClockVinCaptureController timeClockVinCaptureController, MutableState mutableState) {
        TimeClockVinScannerView$lambda$3(mutableState, !TimeClockVinScannerView$lambda$2(mutableState));
        timeClockVinCaptureController.setTorch(TimeClockVinScannerView$lambda$2(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$28$0$1$2$0$0(TimeClockVinCaptureController timeClockVinCaptureController, MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(f);
        timeClockVinCaptureController.applyZoomRatio(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$28$1$0$0(TimeClockVinCaptureController timeClockVinCaptureController, MutableState mutableState) {
        TimeClockVinScannerView$onWorkfilePickerBack(timeClockVinCaptureController, mutableState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$28$1$1$0(TimeClockVinCaptureController timeClockVinCaptureController, MutableState mutableState) {
        TimeClockVinScannerView$onWorkfilePickerBack(timeClockVinCaptureController, mutableState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$28$1$2$0(TimeClockVinCaptureController timeClockVinCaptureController, MutableState mutableState, TimeClockVinScannerViewModel timeClockVinScannerViewModel, MutableState mutableState2, ApplicationDialog applicationDialog, WorkFile workfile) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        TimeClockVinScannerView$dismissWorkfilePicker(timeClockVinCaptureController, mutableState);
        TimeClockVinScannerView$onWorkfileSelected(timeClockVinScannerViewModel, mutableState2, timeClockVinCaptureController, applicationDialog, workfile);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$28$2$0$0(TimeClockVinCaptureController timeClockVinCaptureController, MutableState mutableState) {
        TimeClockVinScannerView$onRepairOrderPickerBack(timeClockVinCaptureController, mutableState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$28$2$1$0(TimeClockVinCaptureController timeClockVinCaptureController, MutableState mutableState) {
        TimeClockVinScannerView$onRepairOrderPickerBack(timeClockVinCaptureController, mutableState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockVinScannerView$lambda$28$2$2$0(TimeClockVinCaptureController timeClockVinCaptureController, MutableState mutableState, TimeClockVinScannerViewModel timeClockVinScannerViewModel, MutableState mutableState2, ApplicationDialog applicationDialog, TimeClockRepairOrderModel repairOrder) {
        Intrinsics.checkNotNullParameter(repairOrder, "repairOrder");
        TimeClockVinScannerView$dismissRepairOrderPicker(timeClockVinCaptureController, mutableState);
        TimeClockVinScannerView$onRepairOrderScanned(timeClockVinScannerViewModel, mutableState2, timeClockVinCaptureController, applicationDialog, Long.valueOf(repairOrder.getId()));
        return Unit.INSTANCE;
    }

    public static final void VinScanGuideline(final SharedVinCaptureMode mode, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(mode, "mode");
        Composer composerStartRestartGroup = composer.startRestartGroup(-541689316);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VinScanGuideline)N(mode,modifier)426@18498L223,431@18754L980,431@18726L1008:TimeClockVinScannerView.kt#7hypj7");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(mode.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-541689316, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.VinScanGuideline (TimeClockVinScannerView.kt:424)");
            }
            final long jColor = ColorKt.Color(2579348925L);
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(mode == SharedVinCaptureMode.QrCode ? 1.0f : 0.0f, AnimationSpecKt.tween$default(300, 0, null, 6, null), 0.0f, "vinScanGuidelineShape", null, composerStartRestartGroup, 3120, 20);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -872376048, "CC(remember):TimeClockVinScannerView.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateAnimateFloatAsState);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimeClockVinScannerViewKt.VinScanGuideline$lambda$1$0(stateAnimateFloatAsState, jColor, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifier, (Function1) objRememberedValue, composerStartRestartGroup, (i3 >> 3) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockVinScannerViewKt.VinScanGuideline$lambda$2(mode, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VinScanGuideline$lambda$1$0(State state, long j, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fIntBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() >> 32)) * 0.7f;
        float fLerp = MathHelpersKt.lerp(Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() >> 32)) * 0.5f, fIntBitsToFloat, VinScanGuideline$lambda$0(state));
        float fLerp2 = MathHelpersKt.lerp(Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() & 4294967295L)) * GUIDELINE_BARCODE_HEIGHT_FRACTION, fIntBitsToFloat / 1.0f, VinScanGuideline$lambda$0(state));
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() >> 32)) - fLerp) / 2.0f;
        float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (4294967295L & Canvas.mo7161getSizeNHjbRc())) - fLerp2) / 2.0f;
        float f = fIntBitsToFloat2 + fLerp;
        float f2 = fIntBitsToFloat3 + fLerp2;
        float f3 = Canvas.mo1631toPx0680j_4(Dp.m9424constructorimpl(24.0f));
        float f4 = Canvas.mo1631toPx0680j_4(Dp.m9424constructorimpl(3.0f));
        VinScanGuideline$lambda$1$0$corner(Canvas, j, f3, f4, fIntBitsToFloat2, fIntBitsToFloat3, 1, 1);
        VinScanGuideline$lambda$1$0$corner(Canvas, j, f3, f4, f, fIntBitsToFloat3, -1, 1);
        VinScanGuideline$lambda$1$0$corner(Canvas, j, f3, f4, fIntBitsToFloat2, f2, 1, -1);
        VinScanGuideline$lambda$1$0$corner(Canvas, j, f3, f4, f, f2, -1, -1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:49:0x018b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0197  */
    /* JADX WARN: Code duplicated, block: B:53:0x019b  */
    /* JADX WARN: Code duplicated, block: B:56:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:58:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:61:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public static final void VinScanHeader(final Function0<Unit> onBack, final Function0<Unit> onDone, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> constructor2;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        Composer composerStartRestartGroup = composer.startRestartGroup(-969799110);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VinScanHeader)N(onBack,onDone,modifier)455@19854L1218:TimeClockVinScannerView.kt#7hypj7");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(onBack) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDone) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i4 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-969799110, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.VinScanHeader (TimeClockVinScannerView.kt:454)");
                }
                Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1409226026, "C458@19949L1042,482@21000L66:TimeClockVinScannerView.kt#7hypj7");
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(52.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 913924963, "C461@20043L486,471@20542L234,478@20789L192:TimeClockVinScannerView.kt#7hypj7");
                Modifier modifier4 = companion;
                ButtonKt.TextButton(onBack, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), false, null, null, null, null, null, null, ComposableSingletons$TimeClockVinScannerViewKt.INSTANCE.m11043getLambda$329581197$androidApp(), composerStartRestartGroup, (i3 & 14) | 805306368, TypedValues.PositionType.TYPE_CURVE_FIT);
                TextKt.m4297TextNvy7gAk("Scan ROs", boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryText(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597830, 0, 262056);
                ButtonKt.TextButton(onDone, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), false, null, null, null, null, null, null, ComposableSingletons$TimeClockVinScannerViewKt.INSTANCE.getLambda$2143196394$androidApp(), composerStartRestartGroup, ((i3 >> 3) & 14) | 805306368, TypedValues.PositionType.TYPE_CURVE_FIT);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                DividerKt.m3624HorizontalDivider9IZ8Weo(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f), com.cccis.cccone.app.ui.compose.theme.ColorKt.getDividerGrey(), composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE, 0);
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
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockVinScannerViewKt.VinScanHeader$lambda$1(onBack, onDone, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i4 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-969799110, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.VinScanHeader (TimeClockVinScannerView.kt:454)");
            }
            Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default2);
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
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1409226026, "C458@19949L1042,482@21000L66:TimeClockVinScannerView.kt#7hypj7");
            Modifier modifierM2076height3ABfNKs2 = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(52.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs2);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 913924963, "C461@20043L486,471@20542L234,478@20789L192:TimeClockVinScannerView.kt#7hypj7");
            Modifier modifier5 = companion;
            ButtonKt.TextButton(onBack, boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), false, null, null, null, null, null, null, ComposableSingletons$TimeClockVinScannerViewKt.INSTANCE.m11043getLambda$329581197$androidApp(), composerStartRestartGroup, (i3 & 14) | 805306368, TypedValues.PositionType.TYPE_CURVE_FIT);
            TextKt.m4297TextNvy7gAk("Scan ROs", boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryText(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597830, 0, 262056);
            ButtonKt.TextButton(onDone, boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), false, null, null, null, null, null, null, ComposableSingletons$TimeClockVinScannerViewKt.INSTANCE.getLambda$2143196394$androidApp(), composerStartRestartGroup, ((i3 >> 3) & 14) | 805306368, TypedValues.PositionType.TYPE_CURVE_FIT);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DividerKt.m3624HorizontalDivider9IZ8Weo(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f), com.cccis.cccone.app.ui.compose.theme.ColorKt.getDividerGrey(), composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockVinScannerViewKt.VinScanHeader$lambda$1(onBack, onDone, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:49:0x0148  */
    /* JADX WARN: Code duplicated, block: B:50:0x014a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0157  */
    /* JADX WARN: Code duplicated, block: B:54:0x0159  */
    /* JADX WARN: Code duplicated, block: B:59:0x0168  */
    /* JADX WARN: Code duplicated, block: B:62:0x0193  */
    /* JADX WARN: Code duplicated, block: B:63:0x0195  */
    /* JADX WARN: Code duplicated, block: B:67:0x019f  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void VinScanModeTabs(final SharedVinCaptureMode mode, final Function1<? super SharedVinCaptureMode, Unit> onModeChanged, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        Function0<ComposeUiNode> constructor;
        boolean z2;
        int i4;
        boolean z3;
        Object objRememberedValue;
        boolean z4;
        boolean z5;
        Object objRememberedValue2;
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(onModeChanged, "onModeChanged");
        Composer composerStartRestartGroup = composer.startRestartGroup(-858868124);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VinScanModeTabs)N(mode,onModeChanged,modifier)493@21271L561:TimeClockVinScannerView.kt#7hypj7");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(mode.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onModeChanged) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i5 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-858868124, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.VinScanModeTabs (TimeClockVinScannerView.kt:491)");
                }
                Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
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
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 157749076, "C499@21489L47,496@21363L228,505@21725L46,502@21600L226:TimeClockVinScannerView.kt#7hypj7");
                if (mode == SharedVinCaptureMode.Barcode) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -826191697, "CC(remember):TimeClockVinScannerView.kt#9igjgp");
                i4 = i3 & 112;
                if (i4 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeClockVinScannerViewKt.VinScanModeTabs$lambda$0$0$0(onModeChanged);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                VinScanTab("Barcode", z2, (Function0) objRememberedValue, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 6, 0);
                if (mode == SharedVinCaptureMode.QrCode) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -826184146, "CC(remember):TimeClockVinScannerView.kt#9igjgp");
                z5 = i4 == 32;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z5 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeClockVinScannerViewKt.VinScanModeTabs$lambda$0$1$0(onModeChanged);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                VinScanTab("QR Code", z4, (Function0) objRememberedValue2, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 6, 0);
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
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockVinScannerViewKt.VinScanModeTabs$lambda$1(mode, onModeChanged, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i5 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-858868124, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.VinScanModeTabs (TimeClockVinScannerView.kt:491)");
            }
            Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default2);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 157749076, "C499@21489L47,496@21363L228,505@21725L46,502@21600L226:TimeClockVinScannerView.kt#7hypj7");
            if (mode == SharedVinCaptureMode.Barcode) {
                z2 = true;
            } else {
                z2 = false;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -826191697, "CC(remember):TimeClockVinScannerView.kt#9igjgp");
            i4 = i3 & 112;
            if (i4 == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z3) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockVinScannerViewKt.VinScanModeTabs$lambda$0$0$0(onModeChanged);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockVinScannerViewKt.VinScanModeTabs$lambda$0$0$0(onModeChanged);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            VinScanTab("Barcode", z2, (Function0) objRememberedValue, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 6, 0);
            if (mode == SharedVinCaptureMode.QrCode) {
                z4 = true;
            } else {
                z4 = false;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -826184146, "CC(remember):TimeClockVinScannerView.kt#9igjgp");
            if (i4 == 32) {
            }
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!z5) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockVinScannerViewKt.VinScanModeTabs$lambda$0$1$0(onModeChanged);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockVinScannerViewKt.VinScanModeTabs$lambda$0$1$0(onModeChanged);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            VinScanTab("QR Code", z4, (Function0) objRememberedValue2, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 6, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockVinScannerViewKt.VinScanModeTabs$lambda$1(mode, onModeChanged, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VinScanModeTabs$lambda$0$0$0(Function1 function1) {
        function1.invoke(SharedVinCaptureMode.Barcode);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VinScanModeTabs$lambda$0$1$0(Function1 function1) {
        function1.invoke(SharedVinCaptureMode.QrCode);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:55:0x0148  */
    /* JADX WARN: Code duplicated, block: B:56:0x014d  */
    /* JADX WARN: Code duplicated, block: B:59:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x01da  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    private static final void VinScanTab(final String str, final boolean z, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0<ComposeUiNode> constructor;
        long grey46;
        float f;
        Composer composerStartRestartGroup = composer.startRestartGroup(-282660771);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VinScanTab)N(title,selected,onClick,modifier)513@21963L604:TimeClockVinScannerView.kt#7hypj7");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i4 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-282660771, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.VinScanTab (TimeClockVinScannerView.kt:512)");
                }
                Modifier modifier4 = modifier2;
                Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(ClickableKt.m1490clickableoSLSa3U$default(modifier2, false, null, null, null, function0, 15, null), 0.0f, Dp.m9424constructorimpl(12.0f), 1, null);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1422175484, "C519@22157L174,525@22340L40,526@22389L172:TimeClockVinScannerView.kt#7hypj7");
                if (z) {
                    grey46 = com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue();
                } else {
                    grey46 = com.cccis.cccone.app.ui.compose.theme.ColorKt.getGrey46();
                }
                int i5 = (i3 & 14) | 1597440;
                f = 0.0f;
                TextKt.m4297TextNvy7gAk(str, null, grey46, null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, i5, 0, 262058);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(6.0f)), composerStartRestartGroup, 6);
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(2.0f));
                if (z) {
                    f = 64.0f;
                }
                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2095width3ABfNKs(modifierM2076height3ABfNKs, Dp.m9424constructorimpl(f)), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue(), null, 2, null), composerStartRestartGroup, 0);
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
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockVinScannerViewKt.VinScanTab$lambda$1(str, z, function0, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i4 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-282660771, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.VinScanTab (TimeClockVinScannerView.kt:512)");
            }
            Modifier modifier5 = modifier2;
            Modifier modifierM2046paddingVpY3zN4$default2 = PaddingKt.m2046paddingVpY3zN4$default(ClickableKt.m1490clickableoSLSa3U$default(modifier2, false, null, null, null, function0, 15, null), 0.0f, Dp.m9424constructorimpl(12.0f), 1, null);
            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default2);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1422175484, "C519@22157L174,525@22340L40,526@22389L172:TimeClockVinScannerView.kt#7hypj7");
            if (z) {
                grey46 = com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue();
            } else {
                grey46 = com.cccis.cccone.app.ui.compose.theme.ColorKt.getGrey46();
            }
            int i6 = (i3 & 14) | 1597440;
            f = 0.0f;
            TextKt.m4297TextNvy7gAk(str, null, grey46, null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, i6, 0, 262058);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(6.0f)), composerStartRestartGroup, 6);
            Modifier modifierM2076height3ABfNKs2 = SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(2.0f));
            if (z) {
                f = 64.0f;
            }
            BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2095width3ABfNKs(modifierM2076height3ABfNKs2, Dp.m9424constructorimpl(f)), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue(), null, 2, null), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockVinScannerViewKt.VinScanTab$lambda$1(str, z, function0, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:39:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x019d  */
    /* JADX WARN: Code duplicated, block: B:45:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:46:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x027b  */
    /* JADX WARN: Code duplicated, block: B:50:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:53:0x035a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0366  */
    /* JADX WARN: Code duplicated, block: B:57:0x036a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0423  */
    /* JADX WARN: Code duplicated, block: B:62:0x0429  */
    /* JADX WARN: Code duplicated, block: B:65:0x0434  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void VinScanRoInfoOverlay(final ScannedROInfo info, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        boolean z;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> constructor2;
        Composer composer3;
        Function0<ComposeUiNode> constructor3;
        Intrinsics.checkNotNullParameter(info, "info");
        Composer composerStartRestartGroup = composer.startRestartGroup(340714741);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VinScanRoInfoOverlay)N(info,modifier)538@22713L1151:TimeClockVinScannerView.kt#7hypj7");
        if ((i & 6) == 0) {
            i3 = i | (composerStartRestartGroup.changedInstance(info) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
            } else {
                if (i4 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(340714741, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.VinScanRoInfoOverlay (TimeClockVinScannerView.kt:537)");
                }
                Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(companion, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f))), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(12.0f));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN4);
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
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 958804867, "C545@22979L333,551@23321L537:TimeClockVinScannerView.kt#7hypj7");
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1386644806, "C546@23032L105:TimeClockVinScannerView.kt#7hypj7");
                Modifier modifier3 = companion;
                TextKt.m4297TextNvy7gAk(info.getDetails().getRoNumber(), null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597824, 0, 262058);
                composer3 = composerStartRestartGroup;
                if (!StringsKt.isBlank(info.getDetails().getVehicleDetails())) {
                    composer3.startReplaceGroup(-1386487203);
                    ComposerKt.sourceInformation(composer3, "548@23214L74");
                    TextKt.m4297TextNvy7gAk(info.getDetails().getVehicleDetails(), null, com.cccis.cccone.app.ui.compose.theme.ColorKt.getGrey46(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24960, 0, 262122);
                    composer3 = composer3;
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-1386385337);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(AspectRatioKt.aspectRatio$default(SizeKt.m2090size3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f), 0.0f, 0.0f, 0.0f, 14, null), Dp.m9424constructorimpl(40.0f)), 1.0f, false, 2, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(20.0f))), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue(), null, 2, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM1455backgroundbw27NRU$default);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor3);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1238128456, "C560@23624L224:TimeClockVinScannerView.kt#7hypj7");
                composer2 = composer3;
                TextKt.m4297TextNvy7gAk(info.getCountDisplay(), null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(10), null, FontWeight.INSTANCE.getBold(), null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer2, 1597824, 0, 261034);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockVinScannerViewKt.VinScanRoInfoOverlay$lambda$1(info, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(340714741, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.VinScanRoInfoOverlay (TimeClockVinScannerView.kt:537)");
            }
            Modifier modifierM2045paddingVpY3zN5 = PaddingKt.m2045paddingVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(companion, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f))), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(12.0f));
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN5);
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
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 958804867, "C545@22979L333,551@23321L537:TimeClockVinScannerView.kt#7hypj7");
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default2);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1386644806, "C546@23032L105:TimeClockVinScannerView.kt#7hypj7");
            Modifier modifier4 = companion;
            TextKt.m4297TextNvy7gAk(info.getDetails().getRoNumber(), null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597824, 0, 262058);
            composer3 = composerStartRestartGroup;
            if (!StringsKt.isBlank(info.getDetails().getVehicleDetails())) {
                composer3.startReplaceGroup(-1386487203);
                ComposerKt.sourceInformation(composer3, "548@23214L74");
                TextKt.m4297TextNvy7gAk(info.getDetails().getVehicleDetails(), null, com.cccis.cccone.app.ui.compose.theme.ColorKt.getGrey46(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24960, 0, 262122);
                composer3 = composer3;
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(-1386385337);
                composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(AspectRatioKt.aspectRatio$default(SizeKt.m2090size3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f), 0.0f, 0.0f, 0.0f, 14, null), Dp.m9424constructorimpl(40.0f)), 1.0f, false, 2, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(20.0f))), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue(), null, 2, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer3, modifierM1455backgroundbw27NRU$default2);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor3);
            } else {
                composer3.useNode();
            }
            Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer3);
            Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -1238128456, "C560@23624L224:TimeClockVinScannerView.kt#7hypj7");
            composer2 = composer3;
            TextKt.m4297TextNvy7gAk(info.getCountDisplay(), null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(10), null, FontWeight.INSTANCE.getBold(), null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer2, 1597824, 0, 261034);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinScannerViewKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockVinScannerViewKt.VinScanRoInfoOverlay$lambda$1(info, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TimeClockVinScannerModel TimeClockVinScannerView$lambda$0(State<TimeClockVinScannerModel> state) {
        return state.getValue();
    }

    private static final void VinScanGuideline$lambda$1$0$corner(DrawScope drawScope, long j, float f, float f2, float f3, float f4, int i, int i2) {
        DrawScope.m7147drawLineNGM6Ib0$default(drawScope, j, Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L)), Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(f3 + (i * f))) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L)), f2, StrokeCap.INSTANCE.m6962getRoundKaPHkGw(), null, 0.0f, null, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
        DrawScope.m7147drawLineNGM6Ib0$default(drawScope, j, Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L)), Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4 + (i2 * f))) & 4294967295L)), f2, StrokeCap.INSTANCE.m6962getRoundKaPHkGw(), null, 0.0f, null, 0, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
    }

    private static final float VinScanGuideline$lambda$0(State<Float> state) {
        return state.getValue().floatValue();
    }
}
