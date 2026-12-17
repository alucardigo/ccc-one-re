package com.cccis.cccone.views.vinScan;

import android.graphics.Bitmap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.ClientDeploymentFeatureCodes;
import com.cccis.cccone.p002domainobjects.CustomerVisitStageType;
import com.cccis.cccone.p002domainobjects.GMQRCodeVehicleInfo;
import com.cccis.cccone.p002domainobjects.OpportunityCreateRequest;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.rfmobilex.error.IErrorReportFactory;
import com.cccis.cccone.rfmobilex.error.IErrorReportingService;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.services.workfile.WorkfileMetaData;
import com.cccis.cccone.views.vinScan.qrCodeTextParser.IVehicleQRCodeTextParser;
import com.cccis.cccone.views.vinScan.qrCodeTextParser.VehicleQRCodeTextParserFactory;
import com.cccis.cccone.views.workFile.areas.vehicle.EditColorViewControllerKt;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessorKt;
import com.cccis.framework.barcodeScanner.BarcodeFormat_AnalyticsKt;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.barcodeScanner.VinCaptureMode;
import com.cccis.framework.barcodeScanner.captureHandler.DataCaptureSource;
import com.cccis.framework.core.android.device.DeviceOrientation;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.objectmodel.Size;
import com.cccis.framework.core.common.system.Guid;
import com.cccis.framework.core.common.tools.SamplingHelper;
import com.google.zxing.BarcodeFormat;
import external.sdk.pendo.io.mozilla.javascript.Context;
import external.sdk.pendo.io.mozilla.javascript.Token;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: VinScanProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001RB[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010>\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010?J\u0010\u0010@\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010?J \u0010A\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u000109H\u0086@¢\u0006\u0002\u0010BJ\u001a\u0010C\u001a\u00020D2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010E\u001a\u00020#H\u0002J\u001e\u0010F\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020#H\u0082@¢\u0006\u0002\u0010IJ\u0016\u0010J\u001a\u00020D2\u0006\u0010K\u001a\u00020DH\u0082@¢\u0006\u0002\u0010LJ\u000e\u0010M\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010?J\b\u0010P\u001a\u00020QH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u00108\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u000e\u0010N\u001a\u00020OX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanProcessor;", "Lorg/koin/core/component/KoinComponent;", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workFileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimatingSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "<init>", "(Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/services/workfile/IWorkfileService;Lcom/cccis/cccone/services/attachment/AttachmentService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;Lcom/cccis/cccone/app/net/EstimatingApiProvider;Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;)V", "getVinCaptureInfo", "()Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "getWorkfile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "setWorkfile", "(Lcom/cccis/cccone/domainobjects/WorkFile;)V", "vinImage", "Landroid/graphics/Bitmap;", "getVinImage", "()Landroid/graphics/Bitmap;", "vin", "", "getVin", "()Ljava/lang/String;", "setVin", "(Ljava/lang/String;)V", "captureMode", "Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "getCaptureMode", "()Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "contact", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "getContact", "()Lcom/cccis/cccone/domainobjects/WorkfileContact;", "setContact", "(Lcom/cccis/cccone/domainobjects/WorkfileContact;)V", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "getVehicle", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "setVehicle", "(Lcom/cccis/cccone/domainobjects/Vehicle;)V", "standardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "getStandardVehicle", "()Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "setStandardVehicle", "(Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;)V", "addVinImageAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processAsync", "convertAssignmentToEaaSOpportunity", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createWorkfileAttachmentHeader", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "imageGuid", "preProcessVinImageAsync", ContentType.Image.TYPE, "guid", "(Landroid/graphics/Bitmap;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeVinImageAsync", "attachment", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadOpportunityAsync", "sampling", "Lcom/cccis/framework/core/common/tools/SamplingHelper;", "opportunityRequest", "Lcom/cccis/cccone/domainobjects/OpportunityCreateRequest;", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinScanProcessor implements KoinComponent {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appViewModel;
    private final AttachmentService attachmentService;
    private final VinCaptureMode captureMode;
    private final IClientFeatureService clientFeatureService;
    private WorkfileContact contact;
    private final EstimatingApiProvider estimatingApiProvider;
    private final EstimatingSessionManager estimatingSessionManager;
    private final SamplingHelper sampling;
    private StandardVehicle standardVehicle;
    private Vehicle vehicle;
    private String vin;
    private final VinCaptureInfo vinCaptureInfo;
    private final Bitmap vinImage;
    private final IWorkfileService workFileService;
    private WorkFile workfile;
    private final WorkfileLockPromptProvider workfileLockPromptProvider;

    /* JADX INFO: compiled from: VinScanProcessor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DeviceOrientation.values().length];
            try {
                iArr[DeviceOrientation.Portrait.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceOrientation.LandscapeRight.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceOrientation.LandscapeLeft.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeviceOrientation.FaceUp.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DeviceOrientation.FaceDown.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DeviceOrientation.Unknown.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DeviceOrientation.PortraitUpsideDown.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VinCaptureMode.values().length];
            try {
                iArr2[VinCaptureMode.Manual.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.VinScanProcessor$convertAssignmentToEaaSOpportunity$1, reason: invalid class name */
    /* JADX INFO: compiled from: VinScanProcessor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.VinScanProcessor", f = "VinScanProcessor.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5}, l = {256, 263, 267, 276, EditColorViewControllerKt.EDIT_INTERIOR_COLOR_REQUEST_CODE, TypedValues.AttributesType.TYPE_EASING}, m = "convertAssignmentToEaaSOpportunity", n = {"workfile", "standardVehicle", "downloadWorkfileErrorMessage", "estimatingService", "workfile", "standardVehicle", "downloadWorkfileErrorMessage", "estimatingService", "it", "$i$a$-let-VinScanProcessor$convertAssignmentToEaaSOpportunity$2", "workfile", "standardVehicle", "downloadWorkfileErrorMessage", "estimatingService", "workfile", "standardVehicle", "downloadWorkfileErrorMessage", "estimatingService", "newWorkfileId", "workfile", "standardVehicle", "downloadWorkfileErrorMessage", "estimatingService", "newWorkfileId", "workfile", "standardVehicle", "downloadWorkfileErrorMessage", "estimatingService", "ex"}, nl = {262, 264, 269, 277, 288, 319}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VinScanProcessor.this.convertAssignmentToEaaSOpportunity(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.VinScanProcessor$preProcessVinImageAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VinScanProcessor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.VinScanProcessor", f = "VinScanProcessor.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {360, 369}, m = "preProcessVinImageAsync", n = {ContentType.Image.TYPE, "guid", "desiredSize", "fullSizeBitmap", "angle", ContentType.Image.TYPE, "guid", "desiredSize", "fullSizeBitmap", "thumbnailBitmap", "angle"}, nl = {365, 370}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"}, v = 2)
    static final class C11151 extends ContinuationImpl {
        float F$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C11151(Continuation<? super C11151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VinScanProcessor.this.preProcessVinImageAsync(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.VinScanProcessor$processAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VinScanProcessor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.VinScanProcessor", f = "VinScanProcessor.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 10}, l = {154, 157, Token.TAGGED_TEMPLATE_LITERAL, 178, 200, 210, 213, 220, 221, 227, 242}, m = "processAsync", n = {"myWorkfile", "isEaaSAssignmentCheckinEnabled", "myWorkfile", "isEaaSAssignmentCheckinEnabled", "myWorkfile", "updatedWorkfile", "newOpportunityWorkfile", ContentType.Image.TYPE, "imageGuid", "attachment", "isEaaSAssignmentCheckinEnabled", "myWorkfile", "updatedWorkfile", "newOpportunityWorkfile", ContentType.Image.TYPE, "imageGuid", "attachment", "bitmap", "isEaaSAssignmentCheckinEnabled", "myWorkfile", "myWorkfile", "imageGuid", "attachment", "myWorkfile", "imageGuid", "attachment", "bitmap", "myWorkfile", "imageGuid", "attachment", "bitmap", "workfile", "newOpportunityWorkfile", "myWorkfile", "imageGuid", "attachment", "bitmap", "workfile", "newOpportunityWorkfile", "myWorkfile", "imageGuid", "attachment", "bitmap", "workfile", "newOpportunityWorkfile", "ex", "myWorkfile"}, nl = {157, 154, 176, Context.VERSION_1_8, 201, 212, 214, 221, 222, 228, -1}, s = {"L$0", "Z$0", "L$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0"}, v = 2)
    static final class C11161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C11161(Continuation<? super C11161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VinScanProcessor.this.processAsync(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.VinScanProcessor$uploadOpportunityAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VinScanProcessor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.VinScanProcessor", f = "VinScanProcessor.kt", i = {0}, l = {394}, m = "uploadOpportunityAsync", n = {"request"}, nl = {393}, s = {"L$0"}, v = 2)
    static final class C11181 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11181(Continuation<? super C11181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VinScanProcessor.this.uploadOpportunityAsync(this);
        }
    }

    public VinScanProcessor(VinCaptureInfo vinCaptureInfo, WorkFile workFile, IWorkfileService workFileService, AttachmentService attachmentService, AppViewModel appViewModel, IAnalyticsService analyticsService, IClientFeatureService clientFeatureService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider) {
        Intrinsics.checkNotNullParameter(vinCaptureInfo, "vinCaptureInfo");
        Intrinsics.checkNotNullParameter(workFileService, "workFileService");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
        Intrinsics.checkNotNullParameter(estimatingSessionManager, "estimatingSessionManager");
        Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
        this.vinCaptureInfo = vinCaptureInfo;
        this.workfile = workFile;
        this.workFileService = workFileService;
        this.attachmentService = attachmentService;
        this.appViewModel = appViewModel;
        this.analyticsService = analyticsService;
        this.clientFeatureService = clientFeatureService;
        this.estimatingApiProvider = estimatingApiProvider;
        this.estimatingSessionManager = estimatingSessionManager;
        this.workfileLockPromptProvider = workfileLockPromptProvider;
        this.vinImage = vinCaptureInfo.getVinImage();
        this.vin = vinCaptureInfo.getVin();
        this.captureMode = vinCaptureInfo.getCaptureMode();
        this.sampling = new SamplingHelper(10);
    }

    public /* synthetic */ VinScanProcessor(VinCaptureInfo vinCaptureInfo, WorkFile workFile, IWorkfileService iWorkfileService, AttachmentService attachmentService, AppViewModel appViewModel, IAnalyticsService iAnalyticsService, IClientFeatureService iClientFeatureService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(vinCaptureInfo, (i & 2) != 0 ? null : workFile, iWorkfileService, attachmentService, appViewModel, iAnalyticsService, iClientFeatureService, estimatingApiProvider, estimatingSessionManager, workfileLockPromptProvider);
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    public final VinCaptureInfo getVinCaptureInfo() {
        return this.vinCaptureInfo;
    }

    public final WorkFile getWorkfile() {
        return this.workfile;
    }

    public final void setWorkfile(WorkFile workFile) {
        this.workfile = workFile;
    }

    public final Bitmap getVinImage() {
        return this.vinImage;
    }

    public final String getVin() {
        return this.vin;
    }

    public final void setVin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vin = str;
    }

    public final VinCaptureMode getCaptureMode() {
        return this.captureMode;
    }

    public final WorkfileContact getContact() {
        return this.contact;
    }

    public final void setContact(WorkfileContact workfileContact) {
        this.contact = workfileContact;
    }

    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    public final void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public final StandardVehicle getStandardVehicle() {
        return this.standardVehicle;
    }

    public final void setStandardVehicle(StandardVehicle standardVehicle) {
        this.standardVehicle = standardVehicle;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.VinScanProcessor$addVinImageAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: VinScanProcessor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/WorkFile;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.VinScanProcessor$addVinImageAsync$2", f = "VinScanProcessor.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {126, 130}, m = "invokeSuspend", n = {"wf", "imageGuid", "attachment", "wf", "imageGuid", "attachment", "bitmap"}, nl = {127, 131}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkFile>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VinScanProcessor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkFile> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:45:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            WorkFile workfile;
            Object objPreProcessVinImageAsync;
            String str;
            WorkFileAttachment workFileAttachment;
            Bitmap bitmap;
            String str2;
            Bitmap bitmap2;
            WorkFile workFile;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (VinScanProcessor.this.getWorkfile() == null) {
                        throw new CCCException("Workfile cannot be null when adding a vin image", null, 2, null);
                    }
                    workfile = VinScanProcessor.this.getWorkfile();
                    Intrinsics.checkNotNull(workfile);
                    if (VinScanProcessor.this.getVinImage() != null) {
                        Iterator<WorkFileAttachment> it = workfile.attachments.iterator();
                        while (it.hasNext()) {
                            if (it.next().classification == AttachmentClassificationType.VinNumber) {
                            }
                        }
                        String strNewGuid = Guid.newGuid();
                        Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                        WorkFileAttachment workFileAttachmentCreateWorkfileAttachmentHeader = VinScanProcessor.this.createWorkfileAttachmentHeader(workfile, strNewGuid);
                        VinScanProcessor vinScanProcessor = VinScanProcessor.this;
                        this.L$0 = workfile;
                        this.L$1 = strNewGuid;
                        this.L$2 = workFileAttachmentCreateWorkfileAttachmentHeader;
                        this.label = 1;
                        objPreProcessVinImageAsync = vinScanProcessor.preProcessVinImageAsync(vinScanProcessor.getVinImage(), strNewGuid, this);
                        if (objPreProcessVinImageAsync != coroutine_suspended) {
                            str = strNewGuid;
                            workFileAttachment = workFileAttachmentCreateWorkfileAttachmentHeader;
                        }
                        return coroutine_suspended;
                    }
                    return workfile;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bitmap2 = (Bitmap) this.L$3;
                    workFileAttachment = (WorkFileAttachment) this.L$2;
                    str2 = (String) this.L$1;
                    workFile = (WorkFile) this.L$0;
                    try {
                        try {
                            ResultKt.throwOnFailure(obj);
                            workFile.addAttachment((WorkFileAttachment) obj);
                            if (!bitmap2.isRecycled()) {
                                bitmap2.recycle();
                                Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str2);
                            }
                            return workFile;
                        } catch (Exception unused) {
                            workFile.addAttachment(workFileAttachment);
                            if (!bitmap2.isRecycled()) {
                                bitmap2.recycle();
                                Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str2);
                            }
                            return workFile;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (!bitmap2.isRecycled()) {
                            bitmap2.recycle();
                            Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str2);
                        }
                        throw th;
                    }
                }
                workFileAttachment = (WorkFileAttachment) this.L$2;
                str = (String) this.L$1;
                WorkFile workFile2 = (WorkFile) this.L$0;
                ResultKt.throwOnFailure(obj);
                objPreProcessVinImageAsync = obj;
                workfile = workFile2;
                this.L$0 = workfile;
                this.L$1 = str;
                this.L$2 = workFileAttachment;
                this.L$3 = bitmap;
                this.label = 2;
                Object objStoreVinImageAsync = VinScanProcessor.this.storeVinImageAsync(workFileAttachment, this);
                if (objStoreVinImageAsync != coroutine_suspended) {
                    WorkFile workFile3 = workfile;
                    obj = objStoreVinImageAsync;
                    workFile = workFile3;
                    str2 = str;
                    bitmap2 = bitmap;
                    workFile.addAttachment((WorkFileAttachment) obj);
                    if (!bitmap2.isRecycled()) {
                        bitmap2.recycle();
                        Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str2);
                    }
                    return workFile;
                }
                return coroutine_suspended;
            } catch (Exception unused2) {
                workFile = workfile;
                str2 = str;
                bitmap2 = bitmap;
                workFile.addAttachment(workFileAttachment);
                if (!bitmap2.isRecycled()) {
                    bitmap2.recycle();
                    Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str2);
                }
                return workFile;
            } catch (Throwable th2) {
                th = th2;
                str2 = str;
                bitmap2 = bitmap;
                if (!bitmap2.isRecycled()) {
                    bitmap2.recycle();
                    Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str2);
                }
                throw th;
            }
            bitmap = (Bitmap) objPreProcessVinImageAsync;
            workFileAttachment.isImageBufferDirty = true;
        }
    }

    public final Object addVinImageAsync(Continuation<? super WorkFile> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0284  */
    /* JADX WARN: Code duplicated, block: B:103:0x028d  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:111:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:125:0x0333  */
    /* JADX WARN: Code duplicated, block: B:128:0x033c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0351  */
    /* JADX WARN: Code duplicated, block: B:136:0x035c  */
    /* JADX WARN: Code duplicated, block: B:65:0x019d  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x0205  */
    /* JADX WARN: Code duplicated, block: B:76:0x0207  */
    /* JADX WARN: Code duplicated, block: B:79:0x0216 A[Catch: Exception -> 0x0222, TRY_LEAVE, TryCatch #9 {Exception -> 0x0222, blocks: (B:39:0x010f, B:77:0x020b, B:79:0x0216, B:73:0x01da), top: B:145:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:84:0x0226  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.cccis.cccone.views.vinScan.VinScanProcessor] */
    /* JADX WARN: Type inference failed for: r12v10, types: [com.cccis.cccone.domainobjects.WorkFile] */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r1v16, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.cccis.cccone.domainobjects.WorkFileAttachment] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12, types: [com.cccis.cccone.domainobjects.WorkFile, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.cccis.cccone.domainobjects.WorkFile, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    public final Object processAsync(Continuation<? super WorkFile> continuation) throws Exception {
        C11161 c11161;
        ?? r1;
        String str;
        WorkFile workFile;
        WorkFileAttachment workFileAttachmentCreateWorkfileAttachmentHeader;
        String str2;
        boolean zIsClientFeatureEnabled;
        WorkFile workFile2;
        WorkFile workFile3;
        WorkFile workFile4;
        Bitmap bitmap;
        String strNewGuid;
        WorkFileAttachment workFileAttachmentCreateWorkfileAttachmentHeader2;
        Object objPreProcessVinImageAsync;
        Bitmap bitmap2;
        boolean z;
        WorkFileAttachment workFileAttachment;
        String str3;
        ?? r9;
        ?? r4;
        Bitmap bitmap3;
        Object objStoreVinImageAsync;
        Bitmap bitmap4;
        String str4;
        ?? r12;
        Bitmap bitmap5;
        Object objUploadOpportunityAsync;
        Bitmap bitmap6;
        WorkFile workFile5;
        WorkFileAttachment workFileAttachment2;
        WorkFile workFile6;
        WorkFile workFile7;
        String str5;
        WorkFile workFile8;
        Exception e;
        WorkFile workFile9;
        Object objStoreVinImageAsync2;
        WorkFile workFile10;
        WorkFile workFile11;
        IWorkfileService iWorkfileService;
        Bitmap bitmap7;
        WorkFile workFile12;
        String str6;
        IWorkfileService iWorkfileService2;
        ?? r2;
        WorkFile workFile13;
        if (continuation instanceof C11161) {
            c11161 = (C11161) continuation;
            if ((c11161.label & Integer.MIN_VALUE) != 0) {
                c11161.label -= Integer.MIN_VALUE;
            } else {
                c11161 = new C11161(continuation);
            }
        } else {
            c11161 = new C11161(continuation);
        }
        Object objUpdateWorkFileAsync = c11161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r3 = c11161.label;
        ?? r5 = 0;
        try {
            try {
                switch (r3) {
                    case 0:
                        ResultKt.throwOnFailure(objUpdateWorkFileAsync);
                        workFile = this.workfile;
                        if (workFile != null && workFile.stage == CustomerVisitStageType.CUSTOMER_VISIT_STAGE_ASSIGNMENT) {
                            zIsClientFeatureEnabled = this.clientFeatureService.isClientFeatureEnabled(ClientDeploymentFeatureCodes.EnableEaaSAssignmentCheckin);
                            if (zIsClientFeatureEnabled) {
                                StandardVehicle standardVehicle = this.standardVehicle;
                                c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile);
                                c11161.Z$0 = zIsClientFeatureEnabled;
                                c11161.label = 1;
                                objUpdateWorkFileAsync = convertAssignmentToEaaSOpportunity(workFile, standardVehicle, c11161);
                                if (objUpdateWorkFileAsync != coroutine_suspended) {
                                    workFile2 = workFile;
                                    workFile3 = (WorkFile) objUpdateWorkFileAsync;
                                    workFile4 = workFile2;
                                    r5 = workFile3;
                                    if (r5 != 0) {
                                        throw new IllegalStateException("Required value was null.".toString());
                                    }
                                    bitmap = this.vinImage;
                                    if (bitmap == null) {
                                        return r5;
                                    }
                                    strNewGuid = Guid.newGuid();
                                    Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                                    workFileAttachmentCreateWorkfileAttachmentHeader2 = createWorkfileAttachmentHeader(r5, strNewGuid);
                                    try {
                                        c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile4);
                                        c11161.L$1 = SpillingKt.nullOutSpilledVariable(r5);
                                        c11161.L$2 = r5;
                                        c11161.L$3 = SpillingKt.nullOutSpilledVariable(bitmap);
                                        c11161.L$4 = strNewGuid;
                                        c11161.L$5 = workFileAttachmentCreateWorkfileAttachmentHeader2;
                                        c11161.Z$0 = zIsClientFeatureEnabled;
                                        c11161.label = 3;
                                        objPreProcessVinImageAsync = preProcessVinImageAsync(bitmap, strNewGuid, c11161);
                                        if (objPreProcessVinImageAsync != coroutine_suspended) {
                                            bitmap2 = bitmap;
                                            objUpdateWorkFileAsync = objPreProcessVinImageAsync;
                                            z = zIsClientFeatureEnabled;
                                            workFileAttachment = workFileAttachmentCreateWorkfileAttachmentHeader2;
                                            str3 = strNewGuid;
                                            r9 = r5;
                                            r4 = r5;
                                            bitmap3 = (Bitmap) objUpdateWorkFileAsync;
                                            workFileAttachment.isImageBufferDirty = true;
                                            c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile4);
                                            c11161.L$1 = SpillingKt.nullOutSpilledVariable(r9);
                                            c11161.L$2 = r4;
                                            c11161.L$3 = SpillingKt.nullOutSpilledVariable(bitmap2);
                                            c11161.L$4 = str3;
                                            c11161.L$5 = workFileAttachment;
                                            c11161.L$6 = bitmap3;
                                            c11161.L$7 = r4;
                                            c11161.Z$0 = z;
                                            c11161.label = 4;
                                            objStoreVinImageAsync = storeVinImageAsync(workFileAttachment, c11161);
                                            if (objStoreVinImageAsync == coroutine_suspended) {
                                                bitmap4 = bitmap3;
                                                str4 = str3;
                                                objUpdateWorkFileAsync = objStoreVinImageAsync;
                                                r12 = r4;
                                                r3 = workFileAttachment;
                                                r5 = r4;
                                                r12.addAttachment((WorkFileAttachment) objUpdateWorkFileAsync);
                                                if (!bitmap4.isRecycled()) {
                                                    bitmap4.recycle();
                                                    Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str4);
                                                    break;
                                                }
                                                return r5;
                                            }
                                        }
                                    } catch (Exception unused) {
                                        r3 = workFileAttachmentCreateWorkfileAttachmentHeader2;
                                        r5.addAttachment(r3);
                                        return r5;
                                    }
                                }
                            } else {
                                IWorkfileService iWorkfileService3 = this.workFileService;
                                c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile);
                                c11161.Z$0 = zIsClientFeatureEnabled;
                                c11161.label = 2;
                                objUpdateWorkFileAsync = iWorkfileService3.updateWorkFileAsync(workFile, c11161);
                                if (objUpdateWorkFileAsync != coroutine_suspended) {
                                    workFile2 = workFile;
                                    workFile3 = (WorkFile) objUpdateWorkFileAsync;
                                    workFile4 = workFile2;
                                    r5 = workFile3;
                                    if (r5 != 0) {
                                        throw new IllegalStateException("Required value was null.".toString());
                                    }
                                    bitmap = this.vinImage;
                                    if (bitmap == null) {
                                        return r5;
                                    }
                                    strNewGuid = Guid.newGuid();
                                    Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                                    workFileAttachmentCreateWorkfileAttachmentHeader2 = createWorkfileAttachmentHeader(r5, strNewGuid);
                                    c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile4);
                                    c11161.L$1 = SpillingKt.nullOutSpilledVariable(r5);
                                    c11161.L$2 = r5;
                                    c11161.L$3 = SpillingKt.nullOutSpilledVariable(bitmap);
                                    c11161.L$4 = strNewGuid;
                                    c11161.L$5 = workFileAttachmentCreateWorkfileAttachmentHeader2;
                                    c11161.Z$0 = zIsClientFeatureEnabled;
                                    c11161.label = 3;
                                    objPreProcessVinImageAsync = preProcessVinImageAsync(bitmap, strNewGuid, c11161);
                                    if (objPreProcessVinImageAsync != coroutine_suspended) {
                                        bitmap2 = bitmap;
                                        objUpdateWorkFileAsync = objPreProcessVinImageAsync;
                                        z = zIsClientFeatureEnabled;
                                        workFileAttachment = workFileAttachmentCreateWorkfileAttachmentHeader2;
                                        str3 = strNewGuid;
                                        r9 = r5;
                                        r4 = r5;
                                        bitmap3 = (Bitmap) objUpdateWorkFileAsync;
                                        workFileAttachment.isImageBufferDirty = true;
                                        c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile4);
                                        c11161.L$1 = SpillingKt.nullOutSpilledVariable(r9);
                                        c11161.L$2 = r4;
                                        c11161.L$3 = SpillingKt.nullOutSpilledVariable(bitmap2);
                                        c11161.L$4 = str3;
                                        c11161.L$5 = workFileAttachment;
                                        c11161.L$6 = bitmap3;
                                        c11161.L$7 = r4;
                                        c11161.Z$0 = z;
                                        c11161.label = 4;
                                        objStoreVinImageAsync = storeVinImageAsync(workFileAttachment, c11161);
                                        if (objStoreVinImageAsync == coroutine_suspended) {
                                            bitmap4 = bitmap3;
                                            str4 = str3;
                                            objUpdateWorkFileAsync = objStoreVinImageAsync;
                                            r12 = r4;
                                            r3 = workFileAttachment;
                                            r5 = r4;
                                            r12.addAttachment((WorkFileAttachment) objUpdateWorkFileAsync);
                                            if (!bitmap4.isRecycled()) {
                                                bitmap4.recycle();
                                                Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str4);
                                                break;
                                            }
                                            return r5;
                                        }
                                    }
                                }
                            }
                        } else if (workFile != null) {
                            IWorkfileService iWorkfileService4 = this.workFileService;
                            c11161.L$0 = workFile;
                            c11161.label = 5;
                            if (iWorkfileService4.saveWorkfileToMruAsync(workFile, c11161) != coroutine_suspended) {
                                return workFile;
                            }
                        } else if (this.vinImage != null) {
                            String strNewGuid2 = Guid.newGuid();
                            Intrinsics.checkNotNullExpressionValue(strNewGuid2, "newGuid(...)");
                            workFileAttachmentCreateWorkfileAttachmentHeader = createWorkfileAttachmentHeader(null, strNewGuid2);
                            Bitmap bitmap8 = this.vinImage;
                            c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile);
                            c11161.L$1 = strNewGuid2;
                            c11161.L$2 = workFileAttachmentCreateWorkfileAttachmentHeader;
                            c11161.label = 6;
                            Object objPreProcessVinImageAsync2 = preProcessVinImageAsync(bitmap8, strNewGuid2, c11161);
                            if (objPreProcessVinImageAsync2 != coroutine_suspended) {
                                str2 = strNewGuid2;
                                objUpdateWorkFileAsync = objPreProcessVinImageAsync2;
                                bitmap5 = (Bitmap) objUpdateWorkFileAsync;
                                c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile);
                                c11161.L$1 = str2;
                                c11161.L$2 = workFileAttachmentCreateWorkfileAttachmentHeader;
                                c11161.L$3 = bitmap5;
                                c11161.label = 7;
                                objUploadOpportunityAsync = uploadOpportunityAsync(c11161);
                                if (objUploadOpportunityAsync != coroutine_suspended) {
                                    WorkFileAttachment workFileAttachment3 = workFileAttachmentCreateWorkfileAttachmentHeader;
                                    bitmap6 = bitmap5;
                                    objUpdateWorkFileAsync = objUploadOpportunityAsync;
                                    workFile5 = workFile;
                                    workFileAttachment2 = workFileAttachment3;
                                    workFile6 = (WorkFile) objUpdateWorkFileAsync;
                                    if (workFile6 == null) {
                                        throw new IllegalStateException("Required value was null.".toString());
                                    }
                                    workFileAttachment2.workFileID = workFile6.id;
                                    workFileAttachment2.isImageBufferDirty = true;
                                    try {
                                        c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile5);
                                        c11161.L$1 = str2;
                                        c11161.L$2 = workFileAttachment2;
                                        c11161.L$3 = bitmap6;
                                        c11161.L$4 = SpillingKt.nullOutSpilledVariable(workFile6);
                                        c11161.L$5 = workFile6;
                                        c11161.L$6 = workFile6;
                                        c11161.label = 8;
                                        objStoreVinImageAsync2 = storeVinImageAsync(workFileAttachment2, c11161);
                                        if (objStoreVinImageAsync2 != coroutine_suspended) {
                                            workFile10 = workFile6;
                                            workFile7 = workFile5;
                                            objUpdateWorkFileAsync = objStoreVinImageAsync2;
                                            str5 = str2;
                                            workFile11 = workFile10;
                                            workFile8 = workFile11;
                                            try {
                                                workFile11.addAttachment((WorkFileAttachment) objUpdateWorkFileAsync);
                                                iWorkfileService = this.workFileService;
                                                c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile7);
                                                c11161.L$1 = str5;
                                                c11161.L$2 = workFileAttachment2;
                                                c11161.L$3 = bitmap6;
                                                c11161.L$4 = SpillingKt.nullOutSpilledVariable(workFile10);
                                                c11161.L$5 = workFile8;
                                                c11161.L$6 = null;
                                                c11161.label = 9;
                                                if (iWorkfileService.saveWorkfileToMruAsync(workFile8, c11161) != coroutine_suspended) {
                                                    bitmap7 = bitmap6;
                                                    workFile12 = workFile8;
                                                    str6 = str5;
                                                    if (!bitmap7.isRecycled()) {
                                                        bitmap7.recycle();
                                                        Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str6);
                                                    }
                                                    return workFile12;
                                                }
                                            } catch (Exception e2) {
                                                e = e2;
                                                workFile9 = workFile10;
                                                workFile8.addAttachment(workFileAttachment2);
                                                iWorkfileService2 = this.workFileService;
                                                c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile7);
                                                c11161.L$1 = str5;
                                                c11161.L$2 = SpillingKt.nullOutSpilledVariable(workFileAttachment2);
                                                c11161.L$3 = bitmap6;
                                                c11161.L$4 = SpillingKt.nullOutSpilledVariable(workFile9);
                                                c11161.L$5 = workFile8;
                                                c11161.L$6 = SpillingKt.nullOutSpilledVariable(e);
                                                c11161.label = 10;
                                                if (iWorkfileService2.saveWorkfileToMruAsync(workFile8, c11161) != coroutine_suspended) {
                                                    r2 = bitmap6;
                                                    workFile13 = workFile8;
                                                    str = str5;
                                                    if (!r2.isRecycled()) {
                                                        r2.recycle();
                                                        Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str);
                                                    }
                                                    return workFile13;
                                                }
                                            }
                                        }
                                    } catch (Exception e3) {
                                        workFile7 = workFile5;
                                        str5 = str2;
                                        workFile8 = workFile6;
                                        e = e3;
                                        workFile9 = workFile8;
                                        workFile8.addAttachment(workFileAttachment2);
                                        iWorkfileService2 = this.workFileService;
                                        c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile7);
                                        c11161.L$1 = str5;
                                        c11161.L$2 = SpillingKt.nullOutSpilledVariable(workFileAttachment2);
                                        c11161.L$3 = bitmap6;
                                        c11161.L$4 = SpillingKt.nullOutSpilledVariable(workFile9);
                                        c11161.L$5 = workFile8;
                                        c11161.L$6 = SpillingKt.nullOutSpilledVariable(e);
                                        c11161.label = 10;
                                        if (iWorkfileService2.saveWorkfileToMruAsync(workFile8, c11161) != coroutine_suspended) {
                                            r2 = bitmap6;
                                            workFile13 = workFile8;
                                            str = str5;
                                            if (!r2.isRecycled()) {
                                                r2.recycle();
                                                Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str);
                                            }
                                            return workFile13;
                                        }
                                        return coroutine_suspended;
                                    } catch (Throwable th) {
                                        th = th;
                                        r1 = bitmap6;
                                        str = str2;
                                        if (!r1.isRecycled()) {
                                            r1.recycle();
                                            Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str);
                                        }
                                        throw th;
                                    }
                                }
                            }
                        } else {
                            c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile);
                            c11161.label = 11;
                            Object objUploadOpportunityAsync2 = uploadOpportunityAsync(c11161);
                            if (objUploadOpportunityAsync2 != coroutine_suspended) {
                                return objUploadOpportunityAsync2;
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        zIsClientFeatureEnabled = c11161.Z$0;
                        workFile2 = (WorkFile) c11161.L$0;
                        ResultKt.throwOnFailure(objUpdateWorkFileAsync);
                        workFile3 = (WorkFile) objUpdateWorkFileAsync;
                        workFile4 = workFile2;
                        r5 = workFile3;
                        if (r5 != 0) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        bitmap = this.vinImage;
                        if (bitmap == null) {
                            return r5;
                        }
                        strNewGuid = Guid.newGuid();
                        Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                        workFileAttachmentCreateWorkfileAttachmentHeader2 = createWorkfileAttachmentHeader(r5, strNewGuid);
                        c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile4);
                        c11161.L$1 = SpillingKt.nullOutSpilledVariable(r5);
                        c11161.L$2 = r5;
                        c11161.L$3 = SpillingKt.nullOutSpilledVariable(bitmap);
                        c11161.L$4 = strNewGuid;
                        c11161.L$5 = workFileAttachmentCreateWorkfileAttachmentHeader2;
                        c11161.Z$0 = zIsClientFeatureEnabled;
                        c11161.label = 3;
                        objPreProcessVinImageAsync = preProcessVinImageAsync(bitmap, strNewGuid, c11161);
                        if (objPreProcessVinImageAsync != coroutine_suspended) {
                            bitmap2 = bitmap;
                            objUpdateWorkFileAsync = objPreProcessVinImageAsync;
                            z = zIsClientFeatureEnabled;
                            workFileAttachment = workFileAttachmentCreateWorkfileAttachmentHeader2;
                            str3 = strNewGuid;
                            r9 = r5;
                            r4 = r5;
                            bitmap3 = (Bitmap) objUpdateWorkFileAsync;
                            workFileAttachment.isImageBufferDirty = true;
                            c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile4);
                            c11161.L$1 = SpillingKt.nullOutSpilledVariable(r9);
                            c11161.L$2 = r4;
                            c11161.L$3 = SpillingKt.nullOutSpilledVariable(bitmap2);
                            c11161.L$4 = str3;
                            c11161.L$5 = workFileAttachment;
                            c11161.L$6 = bitmap3;
                            c11161.L$7 = r4;
                            c11161.Z$0 = z;
                            c11161.label = 4;
                            objStoreVinImageAsync = storeVinImageAsync(workFileAttachment, c11161);
                            if (objStoreVinImageAsync == coroutine_suspended) {
                                bitmap4 = bitmap3;
                                str4 = str3;
                                objUpdateWorkFileAsync = objStoreVinImageAsync;
                                r12 = r4;
                                r3 = workFileAttachment;
                                r5 = r4;
                                r12.addAttachment((WorkFileAttachment) objUpdateWorkFileAsync);
                                if (!bitmap4.isRecycled()) {
                                    bitmap4.recycle();
                                    Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str4);
                                    break;
                                }
                                return r5;
                            }
                        }
                        return coroutine_suspended;
                    case 2:
                        zIsClientFeatureEnabled = c11161.Z$0;
                        workFile2 = (WorkFile) c11161.L$0;
                        ResultKt.throwOnFailure(objUpdateWorkFileAsync);
                        workFile3 = (WorkFile) objUpdateWorkFileAsync;
                        workFile4 = workFile2;
                        r5 = workFile3;
                        if (r5 != 0) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        bitmap = this.vinImage;
                        if (bitmap == null) {
                            return r5;
                        }
                        strNewGuid = Guid.newGuid();
                        Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                        workFileAttachmentCreateWorkfileAttachmentHeader2 = createWorkfileAttachmentHeader(r5, strNewGuid);
                        c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile4);
                        c11161.L$1 = SpillingKt.nullOutSpilledVariable(r5);
                        c11161.L$2 = r5;
                        c11161.L$3 = SpillingKt.nullOutSpilledVariable(bitmap);
                        c11161.L$4 = strNewGuid;
                        c11161.L$5 = workFileAttachmentCreateWorkfileAttachmentHeader2;
                        c11161.Z$0 = zIsClientFeatureEnabled;
                        c11161.label = 3;
                        objPreProcessVinImageAsync = preProcessVinImageAsync(bitmap, strNewGuid, c11161);
                        if (objPreProcessVinImageAsync != coroutine_suspended) {
                            bitmap2 = bitmap;
                            objUpdateWorkFileAsync = objPreProcessVinImageAsync;
                            z = zIsClientFeatureEnabled;
                            workFileAttachment = workFileAttachmentCreateWorkfileAttachmentHeader2;
                            str3 = strNewGuid;
                            r9 = r5;
                            r4 = r5;
                            bitmap3 = (Bitmap) objUpdateWorkFileAsync;
                            workFileAttachment.isImageBufferDirty = true;
                            c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile4);
                            c11161.L$1 = SpillingKt.nullOutSpilledVariable(r9);
                            c11161.L$2 = r4;
                            c11161.L$3 = SpillingKt.nullOutSpilledVariable(bitmap2);
                            c11161.L$4 = str3;
                            c11161.L$5 = workFileAttachment;
                            c11161.L$6 = bitmap3;
                            c11161.L$7 = r4;
                            c11161.Z$0 = z;
                            c11161.label = 4;
                            objStoreVinImageAsync = storeVinImageAsync(workFileAttachment, c11161);
                            if (objStoreVinImageAsync == coroutine_suspended) {
                                bitmap4 = bitmap3;
                                str4 = str3;
                                objUpdateWorkFileAsync = objStoreVinImageAsync;
                                r12 = r4;
                                r3 = workFileAttachment;
                                r5 = r4;
                                r12.addAttachment((WorkFileAttachment) objUpdateWorkFileAsync);
                                if (!bitmap4.isRecycled()) {
                                    bitmap4.recycle();
                                    Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str4);
                                    break;
                                }
                                return r5;
                            }
                        }
                        return coroutine_suspended;
                    case 3:
                        boolean z2 = c11161.Z$0;
                        WorkFileAttachment workFileAttachment4 = (WorkFileAttachment) c11161.L$5;
                        String str7 = (String) c11161.L$4;
                        Bitmap bitmap9 = (Bitmap) c11161.L$3;
                        WorkFile workFile14 = (WorkFile) c11161.L$2;
                        WorkFile workFile15 = (WorkFile) c11161.L$1;
                        workFile4 = (WorkFile) c11161.L$0;
                        try {
                            ResultKt.throwOnFailure(objUpdateWorkFileAsync);
                            z = z2;
                            workFileAttachment = workFileAttachment4;
                            str3 = str7;
                            r4 = workFile14;
                            bitmap2 = bitmap9;
                            r9 = workFile15;
                            bitmap3 = (Bitmap) objUpdateWorkFileAsync;
                            workFileAttachment.isImageBufferDirty = true;
                            c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile4);
                            c11161.L$1 = SpillingKt.nullOutSpilledVariable(r9);
                            c11161.L$2 = r4;
                            c11161.L$3 = SpillingKt.nullOutSpilledVariable(bitmap2);
                            c11161.L$4 = str3;
                            c11161.L$5 = workFileAttachment;
                            c11161.L$6 = bitmap3;
                            c11161.L$7 = r4;
                            c11161.Z$0 = z;
                            c11161.label = 4;
                            objStoreVinImageAsync = storeVinImageAsync(workFileAttachment, c11161);
                            if (objStoreVinImageAsync == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            bitmap4 = bitmap3;
                            str4 = str3;
                            objUpdateWorkFileAsync = objStoreVinImageAsync;
                            r12 = r4;
                            r3 = workFileAttachment;
                            r5 = r4;
                            r12.addAttachment((WorkFileAttachment) objUpdateWorkFileAsync);
                            if (!bitmap4.isRecycled()) {
                                bitmap4.recycle();
                                Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str4);
                                break;
                            }
                            return r5;
                        } catch (Exception unused2) {
                            r3 = workFileAttachment4;
                            r5 = workFile14;
                            r5.addAttachment(r3);
                            return r5;
                        }
                    case 4:
                        boolean z3 = c11161.Z$0;
                        WorkFile workFile16 = (WorkFile) c11161.L$7;
                        bitmap4 = (Bitmap) c11161.L$6;
                        WorkFileAttachment workFileAttachment5 = (WorkFileAttachment) c11161.L$5;
                        str4 = (String) c11161.L$4;
                        WorkFile workFile17 = (WorkFile) c11161.L$2;
                        ResultKt.throwOnFailure(objUpdateWorkFileAsync);
                        r3 = workFileAttachment5;
                        r5 = workFile17;
                        r12 = workFile16;
                        r12.addAttachment((WorkFileAttachment) objUpdateWorkFileAsync);
                        if (!bitmap4.isRecycled()) {
                            bitmap4.recycle();
                            Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str4);
                            break;
                        }
                        return r5;
                    case 5:
                        WorkFile workFile18 = (WorkFile) c11161.L$0;
                        ResultKt.throwOnFailure(objUpdateWorkFileAsync);
                        return workFile18;
                    case 6:
                        workFileAttachmentCreateWorkfileAttachmentHeader = (WorkFileAttachment) c11161.L$2;
                        str2 = (String) c11161.L$1;
                        workFile = (WorkFile) c11161.L$0;
                        ResultKt.throwOnFailure(objUpdateWorkFileAsync);
                        bitmap5 = (Bitmap) objUpdateWorkFileAsync;
                        c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile);
                        c11161.L$1 = str2;
                        c11161.L$2 = workFileAttachmentCreateWorkfileAttachmentHeader;
                        c11161.L$3 = bitmap5;
                        c11161.label = 7;
                        objUploadOpportunityAsync = uploadOpportunityAsync(c11161);
                        if (objUploadOpportunityAsync != coroutine_suspended) {
                            WorkFileAttachment workFileAttachment6 = workFileAttachmentCreateWorkfileAttachmentHeader;
                            bitmap6 = bitmap5;
                            objUpdateWorkFileAsync = objUploadOpportunityAsync;
                            workFile5 = workFile;
                            workFileAttachment2 = workFileAttachment6;
                            workFile6 = (WorkFile) objUpdateWorkFileAsync;
                            if (workFile6 == null) {
                                throw new IllegalStateException("Required value was null.".toString());
                            }
                            workFileAttachment2.workFileID = workFile6.id;
                            workFileAttachment2.isImageBufferDirty = true;
                            c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile5);
                            c11161.L$1 = str2;
                            c11161.L$2 = workFileAttachment2;
                            c11161.L$3 = bitmap6;
                            c11161.L$4 = SpillingKt.nullOutSpilledVariable(workFile6);
                            c11161.L$5 = workFile6;
                            c11161.L$6 = workFile6;
                            c11161.label = 8;
                            objStoreVinImageAsync2 = storeVinImageAsync(workFileAttachment2, c11161);
                            if (objStoreVinImageAsync2 != coroutine_suspended) {
                                workFile10 = workFile6;
                                workFile7 = workFile5;
                                objUpdateWorkFileAsync = objStoreVinImageAsync2;
                                str5 = str2;
                                workFile11 = workFile10;
                                workFile8 = workFile11;
                                workFile11.addAttachment((WorkFileAttachment) objUpdateWorkFileAsync);
                                iWorkfileService = this.workFileService;
                                c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile7);
                                c11161.L$1 = str5;
                                c11161.L$2 = workFileAttachment2;
                                c11161.L$3 = bitmap6;
                                c11161.L$4 = SpillingKt.nullOutSpilledVariable(workFile10);
                                c11161.L$5 = workFile8;
                                c11161.L$6 = null;
                                c11161.label = 9;
                                if (iWorkfileService.saveWorkfileToMruAsync(workFile8, c11161) != coroutine_suspended) {
                                    bitmap7 = bitmap6;
                                    workFile12 = workFile8;
                                    str6 = str5;
                                    if (!bitmap7.isRecycled()) {
                                        bitmap7.recycle();
                                        Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str6);
                                    }
                                    return workFile12;
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 7:
                        bitmap6 = (Bitmap) c11161.L$3;
                        WorkFileAttachment workFileAttachment7 = (WorkFileAttachment) c11161.L$2;
                        String str8 = (String) c11161.L$1;
                        workFile5 = (WorkFile) c11161.L$0;
                        ResultKt.throwOnFailure(objUpdateWorkFileAsync);
                        workFileAttachment2 = workFileAttachment7;
                        str2 = str8;
                        workFile6 = (WorkFile) objUpdateWorkFileAsync;
                        if (workFile6 == null) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        workFileAttachment2.workFileID = workFile6.id;
                        workFileAttachment2.isImageBufferDirty = true;
                        c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile5);
                        c11161.L$1 = str2;
                        c11161.L$2 = workFileAttachment2;
                        c11161.L$3 = bitmap6;
                        c11161.L$4 = SpillingKt.nullOutSpilledVariable(workFile6);
                        c11161.L$5 = workFile6;
                        c11161.L$6 = workFile6;
                        c11161.label = 8;
                        objStoreVinImageAsync2 = storeVinImageAsync(workFileAttachment2, c11161);
                        if (objStoreVinImageAsync2 != coroutine_suspended) {
                            workFile10 = workFile6;
                            workFile7 = workFile5;
                            objUpdateWorkFileAsync = objStoreVinImageAsync2;
                            str5 = str2;
                            workFile11 = workFile10;
                            workFile8 = workFile11;
                            workFile11.addAttachment((WorkFileAttachment) objUpdateWorkFileAsync);
                            iWorkfileService = this.workFileService;
                            c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile7);
                            c11161.L$1 = str5;
                            c11161.L$2 = workFileAttachment2;
                            c11161.L$3 = bitmap6;
                            c11161.L$4 = SpillingKt.nullOutSpilledVariable(workFile10);
                            c11161.L$5 = workFile8;
                            c11161.L$6 = null;
                            c11161.label = 9;
                            if (iWorkfileService.saveWorkfileToMruAsync(workFile8, c11161) != coroutine_suspended) {
                                bitmap7 = bitmap6;
                                workFile12 = workFile8;
                                str6 = str5;
                                if (!bitmap7.isRecycled()) {
                                    bitmap7.recycle();
                                    Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str6);
                                }
                                return workFile12;
                            }
                        }
                        return coroutine_suspended;
                    case 8:
                        WorkFile workFile19 = (WorkFile) c11161.L$6;
                        WorkFile workFile20 = (WorkFile) c11161.L$5;
                        WorkFile workFile21 = (WorkFile) c11161.L$4;
                        Bitmap bitmap10 = (Bitmap) c11161.L$3;
                        workFileAttachment2 = (WorkFileAttachment) c11161.L$2;
                        str5 = (String) c11161.L$1;
                        workFile7 = (WorkFile) c11161.L$0;
                        try {
                            ResultKt.throwOnFailure(objUpdateWorkFileAsync);
                            workFile11 = workFile19;
                            bitmap6 = bitmap10;
                            workFile10 = workFile21;
                            workFile8 = workFile20;
                            workFile11.addAttachment((WorkFileAttachment) objUpdateWorkFileAsync);
                            iWorkfileService = this.workFileService;
                            c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile7);
                            c11161.L$1 = str5;
                            c11161.L$2 = workFileAttachment2;
                            c11161.L$3 = bitmap6;
                            c11161.L$4 = SpillingKt.nullOutSpilledVariable(workFile10);
                            c11161.L$5 = workFile8;
                            c11161.L$6 = null;
                            c11161.label = 9;
                            if (iWorkfileService.saveWorkfileToMruAsync(workFile8, c11161) != coroutine_suspended) {
                                bitmap7 = bitmap6;
                                workFile12 = workFile8;
                                str6 = str5;
                                if (!bitmap7.isRecycled()) {
                                    bitmap7.recycle();
                                    Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str6);
                                }
                                return workFile12;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            workFile8 = workFile20;
                            workFile9 = workFile21;
                            bitmap6 = bitmap10;
                            workFile8.addAttachment(workFileAttachment2);
                            iWorkfileService2 = this.workFileService;
                            c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile7);
                            c11161.L$1 = str5;
                            c11161.L$2 = SpillingKt.nullOutSpilledVariable(workFileAttachment2);
                            c11161.L$3 = bitmap6;
                            c11161.L$4 = SpillingKt.nullOutSpilledVariable(workFile9);
                            c11161.L$5 = workFile8;
                            c11161.L$6 = SpillingKt.nullOutSpilledVariable(e);
                            c11161.label = 10;
                            if (iWorkfileService2.saveWorkfileToMruAsync(workFile8, c11161) != coroutine_suspended) {
                                r2 = bitmap6;
                                workFile13 = workFile8;
                                str = str5;
                                if (!r2.isRecycled()) {
                                    r2.recycle();
                                    Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str);
                                }
                                return workFile13;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th2) {
                            th = th2;
                            r1 = bitmap10;
                            str = str5;
                            if (!r1.isRecycled()) {
                                r1.recycle();
                                Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str);
                            }
                            throw th;
                        }
                        return coroutine_suspended;
                    case 9:
                        workFile12 = (WorkFile) c11161.L$5;
                        workFile9 = (WorkFile) c11161.L$4;
                        bitmap7 = (Bitmap) c11161.L$3;
                        WorkFileAttachment workFileAttachment8 = (WorkFileAttachment) c11161.L$2;
                        str6 = (String) c11161.L$1;
                        WorkFile workFile22 = (WorkFile) c11161.L$0;
                        try {
                            ResultKt.throwOnFailure(objUpdateWorkFileAsync);
                            if (!bitmap7.isRecycled()) {
                                bitmap7.recycle();
                                Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str6);
                            }
                            return workFile12;
                        } catch (Exception e5) {
                            e = e5;
                            str5 = str6;
                            workFile7 = workFile22;
                            workFileAttachment2 = workFileAttachment8;
                            workFile8 = workFile12;
                            bitmap6 = bitmap7;
                            workFile8.addAttachment(workFileAttachment2);
                            iWorkfileService2 = this.workFileService;
                            c11161.L$0 = SpillingKt.nullOutSpilledVariable(workFile7);
                            c11161.L$1 = str5;
                            c11161.L$2 = SpillingKt.nullOutSpilledVariable(workFileAttachment2);
                            c11161.L$3 = bitmap6;
                            c11161.L$4 = SpillingKt.nullOutSpilledVariable(workFile9);
                            c11161.L$5 = workFile8;
                            c11161.L$6 = SpillingKt.nullOutSpilledVariable(e);
                            c11161.label = 10;
                            if (iWorkfileService2.saveWorkfileToMruAsync(workFile8, c11161) != coroutine_suspended) {
                                r2 = bitmap6;
                                workFile13 = workFile8;
                                str = str5;
                                if (!r2.isRecycled()) {
                                    r2.recycle();
                                    Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str);
                                }
                                return workFile13;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th3) {
                            th = th3;
                            r1 = bitmap7;
                            str = str6;
                            if (!r1.isRecycled()) {
                                r1.recycle();
                                Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str);
                            }
                            throw th;
                        }
                    case 10:
                        workFile13 = (WorkFile) c11161.L$5;
                        r1 = (Bitmap) c11161.L$3;
                        str = (String) c11161.L$1;
                        try {
                            ResultKt.throwOnFailure(objUpdateWorkFileAsync);
                            r2 = r1;
                            if (!r2.isRecycled()) {
                                r2.recycle();
                                Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str);
                            }
                            return workFile13;
                        } catch (Throwable th4) {
                            th = th4;
                            if (!r1.isRecycled()) {
                                r1.recycle();
                                Tracer.traceDebug("recycled full size bitmap for attachment (%s)", str);
                            }
                            throw th;
                        }
                    case 11:
                        ResultKt.throwOnFailure(objUpdateWorkFileAsync);
                        return objUpdateWorkFileAsync;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th5) {
                th = th5;
                r1 = r3;
            }
        } catch (Exception unused3) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0255  */
    /* JADX WARN: Code duplicated, block: B:106:0x025f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x012e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0130  */
    /* JADX WARN: Code duplicated, block: B:49:0x013b A[Catch: Exception -> 0x0137, PHI: r4 r9 r12 r13
  0x013b: PHI (r4v15 com.cccis.cccone.domainobjects.vehicle.StandardVehicle) = 
  (r4v9 com.cccis.cccone.domainobjects.vehicle.StandardVehicle)
  (r4v17 com.cccis.cccone.domainobjects.vehicle.StandardVehicle)
 binds: [B:41:0x0110, B:46:0x0133] A[DONT_GENERATE, DONT_INLINE]
  0x013b: PHI (r9v9 java.lang.String) = (r9v5 java.lang.String), (r9v11 java.lang.String) binds: [B:41:0x0110, B:46:0x0133] A[DONT_GENERATE, DONT_INLINE]
  0x013b: PHI (r12v6 ??) = (r12v3 ??), (r12v7 ??) binds: [B:41:0x0110, B:46:0x0133] A[DONT_GENERATE, DONT_INLINE]
  0x013b: PHI (r13v6 com.cccis.cccone.domainobjects.WorkFile) = (r13v3 com.cccis.cccone.domainobjects.WorkFile), (r13v7 com.cccis.cccone.domainobjects.WorkFile) binds: [B:41:0x0110, B:46:0x0133] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {Exception -> 0x0137, blocks: (B:49:0x013b, B:42:0x0112), top: B:115:0x0112 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0154  */
    /* JADX WARN: Code duplicated, block: B:55:0x015b A[Catch: Exception -> 0x01eb, TRY_LEAVE, TryCatch #3 {Exception -> 0x01eb, blocks: (B:63:0x018c, B:53:0x0156, B:55:0x015b, B:79:0x01e3, B:80:0x01ea), top: B:114:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0180  */
    /* JADX WARN: Code duplicated, block: B:64:0x0195 A[PHI: r4 r9 r10 r11 r13
  0x0195: PHI (r4v28 com.cccis.cccone.domainobjects.vehicle.StandardVehicle) = 
  (r4v23 com.cccis.cccone.domainobjects.vehicle.StandardVehicle)
  (r4v30 com.cccis.cccone.domainobjects.vehicle.StandardVehicle)
 binds: [B:56:0x0161, B:63:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x0195: PHI (r9v18 ??) = (r9v33 ??), (r9v34 ??) binds: [B:56:0x0161, B:63:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x0195: PHI (r10v14 java.lang.String) = (r10v10 java.lang.String), (r10v16 java.lang.String) binds: [B:56:0x0161, B:63:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x0195: PHI (r11v12 java.lang.Long) = (r11v8 java.lang.Long), (r11v13 java.lang.Long) binds: [B:56:0x0161, B:63:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x0195: PHI (r13v11 com.cccis.cccone.domainobjects.WorkFile) = (r13v8 com.cccis.cccone.domainobjects.WorkFile), (r13v12 com.cccis.cccone.domainobjects.WorkFile) binds: [B:56:0x0161, B:63:0x018c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01cd A[Catch: Exception -> 0x0067, TryCatch #6 {Exception -> 0x0067, blocks: (B:14:0x0062, B:69:0x01c8, B:72:0x01cd, B:73:0x01d4), top: B:118:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01e3 A[Catch: Exception -> 0x01eb, TRY_ENTER, TryCatch #3 {Exception -> 0x01eb, blocks: (B:63:0x018c, B:53:0x0156, B:55:0x015b, B:79:0x01e3, B:80:0x01ea), top: B:114:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:91:0x0202  */
    /* JADX WARN: Code duplicated, block: B:93:0x020d  */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0244, code lost:
    
        if (r0 == r3) goto L97;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00da: MOVE (r4 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:33:0x00d8 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00db: MOVE (r13 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:33:0x00d8 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00d9: MOVE (r5 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:33:0x00d8 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2, types: [com.cccis.cccone.services.estimating.EstimatingService, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.cccis.cccone.services.estimating.EstimatingService, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [com.cccis.cccone.services.estimating.EstimatingService, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v44, types: [com.cccis.cccone.services.estimating.EstimatingService] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v14, types: [com.cccis.cccone.services.estimating.EstimatingService, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v25, types: [com.cccis.cccone.services.estimating.EstimatingService] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object convertAssignmentToEaaSOpportunity(com.cccis.cccone.p002domainobjects.WorkFile r21, com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle r22, kotlin.coroutines.Continuation<? super com.cccis.cccone.p002domainobjects.WorkFile> r23) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.VinScanProcessor.convertAssignmentToEaaSOpportunity(com.cccis.cccone.domainobjects.WorkFile, com.cccis.cccone.domainobjects.vehicle.StandardVehicle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final WorkfileMetaData convertAssignmentToEaaSOpportunity$lambda$1(VinScanProcessor vinScanProcessor, WorkFile workFile) {
        Intrinsics.checkNotNull(workFile);
        return new WorkfileMetaData(workFile, vinScanProcessor.appViewModel.isUserTechnician());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WorkFileAttachment createWorkfileAttachmentHeader(WorkFile workfile, String imageGuid) {
        Long l;
        WorkFileAttachment workFileAttachment = new WorkFileAttachment(Long.valueOf((workfile == null || (l = workfile.id) == null) ? 0L : l.longValue()));
        workFileAttachment.classification = AttachmentClassificationType.VinNumber;
        workFileAttachment.label = "VIN Number";
        workFileAttachment.tagType = WorkFileAttachment.DEFAULT_TAG_TYPE;
        workFileAttachment.setIsVisibleCustomer(false);
        workFileAttachment.ensureSharingDefaults();
        workFileAttachment.workFileID = workfile != null ? workfile.id : null;
        workFileAttachment.guid = imageGuid;
        return workFileAttachment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object preProcessVinImageAsync(Bitmap bitmap, String str, Continuation<? super Bitmap> continuation) {
        C11151 c11151;
        float f;
        float f2;
        Size size;
        String str2;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4;
        if (continuation instanceof C11151) {
            c11151 = (C11151) continuation;
            if ((c11151.label & Integer.MIN_VALUE) != 0) {
                c11151.label -= Integer.MIN_VALUE;
            } else {
                c11151 = new C11151(continuation);
            }
        } else {
            c11151 = new C11151(continuation);
        }
        C11151 c11152 = c11151;
        Object obj = c11152.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11152.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Size size2 = new Size(2048, AttachmentProcessorKt.MAX_2K_PHOTO_HEIGHT);
            Bitmap bitmapResizeImage = ImageUtil.resizeImage(bitmap, size2);
            Intrinsics.checkNotNullExpressionValue(bitmapResizeImage, "resizeImage(...)");
            switch (WhenMappings.$EnumSwitchMapping$0[this.vinCaptureInfo.getDeviceOrientation().ordinal()]) {
                case 1:
                    f = 90.0f;
                    f2 = f;
                    break;
                case 2:
                    f = 180.0f;
                    f2 = f;
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                default:
                    f2 = 0.0f;
                    break;
                case 7:
                    f = -90.0f;
                    f2 = f;
                    break;
            }
            if (f2 != 0.0f) {
                bitmapResizeImage = ImageUtil.createRotatedBitmap(bitmapResizeImage, f2, false);
                Intrinsics.checkNotNullExpressionValue(bitmapResizeImage, "createRotatedBitmap(...)");
            }
            AttachmentService attachmentService = this.attachmentService;
            c11152.L$0 = SpillingKt.nullOutSpilledVariable(bitmap);
            c11152.L$1 = str;
            c11152.L$2 = SpillingKt.nullOutSpilledVariable(size2);
            c11152.L$3 = bitmapResizeImage;
            c11152.F$0 = f2;
            c11152.label = 1;
            Bitmap bitmap5 = bitmapResizeImage;
            if (attachmentService.cacheBitmapAsync(bitmap5, str, false, true, c11152) != coroutine_suspended) {
                size = size2;
                str2 = str;
                bitmap2 = bitmap;
                bitmap3 = bitmap5;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            float f3 = c11152.F$0;
            Bitmap bitmap6 = (Bitmap) c11152.L$3;
            size = (Size) c11152.L$2;
            String str3 = (String) c11152.L$1;
            bitmap2 = (Bitmap) c11152.L$0;
            ResultKt.throwOnFailure(obj);
            f2 = f3;
            bitmap3 = bitmap6;
            str2 = str3;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            float f4 = c11152.F$0;
            bitmap4 = (Bitmap) c11152.L$4;
            bitmap3 = (Bitmap) c11152.L$3;
            ResultKt.throwOnFailure(obj);
        }
        Tracer.traceDebugC("VinScanProcessor", "VinScan thumbnail bitmap size = " + bitmap4.getByteCount(), new Object[0]);
        return bitmap3;
        Tracer.traceDebugC("VinScanProcessor", "VinScan full bitmap size = " + bitmap3.getByteCount(), new Object[0]);
        Bitmap bitmapResizeImage2 = ImageUtil.resizeImage(bitmap3, new Size(150, 150));
        Intrinsics.checkNotNullExpressionValue(bitmapResizeImage2, "resizeImage(...)");
        AttachmentService attachmentService2 = this.attachmentService;
        c11152.L$0 = SpillingKt.nullOutSpilledVariable(bitmap2);
        c11152.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        c11152.L$2 = SpillingKt.nullOutSpilledVariable(size);
        c11152.L$3 = bitmap3;
        c11152.L$4 = bitmapResizeImage2;
        c11152.F$0 = f2;
        c11152.label = 2;
        if (attachmentService2.cacheBitmapAsync(bitmapResizeImage2, str2, true, true, c11152) != coroutine_suspended) {
            bitmap4 = bitmapResizeImage2;
            Tracer.traceDebugC("VinScanProcessor", "VinScan thumbnail bitmap size = " + bitmap4.getByteCount(), new Object[0]);
            return bitmap3;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.VinScanProcessor$storeVinImageAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VinScanProcessor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.VinScanProcessor$storeVinImageAsync$2", f = "VinScanProcessor.kt", i = {1}, l = {380, 384}, m = "invokeSuspend", n = {"ex"}, nl = {381, 386}, s = {"L$0"}, v = 2)
    static final class C11172 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkFileAttachment>, Object> {
        final /* synthetic */ WorkFileAttachment $attachment;
        Object L$0;
        int label;
        final /* synthetic */ VinScanProcessor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11172(WorkFileAttachment workFileAttachment, VinScanProcessor vinScanProcessor, Continuation<? super C11172> continuation) {
            super(2, continuation);
            this.$attachment = workFileAttachment;
            this.this$0 = vinScanProcessor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11172(this.$attachment, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkFileAttachment> continuation) {
            return ((C11172) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            Exception exc;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Tracer.traceDebug("Storing Vin Image for workfile " + this.$attachment.workFileID + ServerSentEventKt.SPACE + this.$attachment.guid, new Object[0]);
                    this.label = 1;
                    if (this.this$0.attachmentService.addAttachmentAsync(this.$attachment, null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        exc = (Exception) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        throw new CCCException("Failed to upload VinImage for workfileId: " + this.$attachment.workFileID, exc);
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return this.$attachment;
            } catch (Exception e) {
                Tracer.traceError(e, "Vin image upload failed, sending to backgroundTaskService to retry...", new Object[0]);
                this.L$0 = e;
                this.label = 2;
                if (this.this$0.attachmentService.queueAttachmentAsync(this.$attachment, this) != coroutine_suspended) {
                    exc = e;
                }
                return coroutine_suspended;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object storeVinImageAsync(WorkFileAttachment workFileAttachment, Continuation<? super WorkFileAttachment> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11172(workFileAttachment, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object uploadOpportunityAsync(Continuation<? super WorkFile> continuation) {
        C11181 c11181;
        if (continuation instanceof C11181) {
            c11181 = (C11181) continuation;
            if ((c11181.label & Integer.MIN_VALUE) != 0) {
                c11181.label -= Integer.MIN_VALUE;
            } else {
                c11181 = new C11181(continuation);
            }
        } else {
            c11181 = new C11181(continuation);
        }
        Object objCreateOpportunityAsync = c11181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11181.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCreateOpportunityAsync);
            OpportunityCreateRequest opportunityCreateRequestOpportunityRequest = opportunityRequest();
            IWorkfileService iWorkfileService = this.workFileService;
            VinCaptureMode captureMode = this.vinCaptureInfo.getCaptureMode();
            c11181.L$0 = SpillingKt.nullOutSpilledVariable(opportunityCreateRequestOpportunityRequest);
            c11181.label = 1;
            objCreateOpportunityAsync = iWorkfileService.createOpportunityAsync(opportunityCreateRequestOpportunityRequest, captureMode, c11181);
            if (objCreateOpportunityAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCreateOpportunityAsync);
        }
        WorkFile workFile = (WorkFile) objCreateOpportunityAsync;
        this.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_CREATED, uploadOpportunityAsync$getEventLabel(this));
        return workFile;
    }

    private static final String uploadOpportunityAsync$getEventLabel(VinScanProcessor vinScanProcessor) {
        if (WhenMappings.$EnumSwitchMapping$1[vinScanProcessor.captureMode.ordinal()] == 1) {
            return vinScanProcessor.captureMode.analyticsLabel();
        }
        if (vinScanProcessor.vinCaptureInfo.getCaptureSource() == DataCaptureSource.BarcodeReader) {
            BarcodeFormat barcodeFormat = vinScanProcessor.vinCaptureInfo.getBarcodeFormat();
            if (barcodeFormat != null) {
                return BarcodeFormat_AnalyticsKt.toAnalyticsLabel(barcodeFormat);
            }
            return null;
        }
        DataCaptureSource captureSource = vinScanProcessor.vinCaptureInfo.getCaptureSource();
        if (captureSource != null) {
            return captureSource.toString();
        }
        return null;
    }

    private final OpportunityCreateRequest opportunityRequest() {
        GMQRCodeVehicleInfo gMQRCodeVehicleInfoTryParse;
        Scope rootScope;
        Scope rootScope2;
        String str;
        WorkfileContact workfileContact = this.contact;
        if (workfileContact == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        Vehicle vehicle = this.vehicle;
        if (vehicle == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        RepairFacility selectedRepairFacility = this.appViewModel.getSelectedRepairFacility();
        if (selectedRepairFacility == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        OpportunityCreateRequest opportunityCreateRequest = new OpportunityCreateRequest();
        opportunityCreateRequest.repairFacilityID = selectedRepairFacility.id;
        opportunityCreateRequest.isVehicleOwnerInsured = true;
        opportunityCreateRequest.vehicleOwnerContact = workfileContact;
        opportunityCreateRequest.vehicle = vehicle;
        String defaultLicenseStateCode = this.appViewModel.getDefaultLicenseStateCode();
        Intrinsics.checkNotNullExpressionValue(defaultLicenseStateCode, "getDefaultLicenseStateCode(...)");
        if (defaultLicenseStateCode.length() > 0 && ((str = opportunityCreateRequest.vehicle.licensePlateStateCode) == null || str.length() == 0)) {
            opportunityCreateRequest.vehicle.licensePlateStateCode = this.appViewModel.getDefaultLicenseStateCode();
        }
        String barcodeData = this.vinCaptureInfo.getBarcodeData();
        if (barcodeData != null && barcodeData.length() > 20) {
            VehicleQRCodeTextParserFactory vehicleQRCodeTextParserFactory = VehicleQRCodeTextParserFactory.INSTANCE;
            String makeCode = vehicle.makeCode;
            Intrinsics.checkNotNullExpressionValue(makeCode, "makeCode");
            IVehicleQRCodeTextParser parser = vehicleQRCodeTextParserFactory.getParser(makeCode);
            if (parser != null && (gMQRCodeVehicleInfoTryParse = parser.tryParse(barcodeData)) != null) {
                if (this.sampling.trySample()) {
                    VinScanProcessor vinScanProcessor = this;
                    boolean z = vinScanProcessor instanceof KoinScopeComponent;
                    if (z) {
                        rootScope = ((KoinScopeComponent) vinScanProcessor).getScope();
                    } else {
                        rootScope = vinScanProcessor.getKoin().getScopeRegistry().getRootScope();
                    }
                    IErrorReportingService iErrorReportingService = (IErrorReportingService) rootScope.get(Reflection.getOrCreateKotlinClass(IErrorReportingService.class), null, null);
                    if (z) {
                        rootScope2 = ((KoinScopeComponent) vinScanProcessor).getScope();
                    } else {
                        rootScope2 = vinScanProcessor.getKoin().getScopeRegistry().getRootScope();
                    }
                    iErrorReportingService.insertError(((IErrorReportFactory) rootScope2.get(Reflection.getOrCreateKotlinClass(IErrorReportFactory.class), null, null)).createInstance(new CCCException("Vehicle QRCode Text Parse", null, 2, null), "GMQRCodeTrace\n\n" + gMQRCodeVehicleInfoTryParse, false), false);
                }
                Vehicle vehicle2 = gMQRCodeVehicleInfoTryParse.toVehicle();
                opportunityCreateRequest.vehicle.paintCode = vehicle2.paintCode;
                opportunityCreateRequest.vehicle.productionDate = vehicle2.productionDate;
            }
        }
        return opportunityCreateRequest;
    }

    /* JADX INFO: compiled from: VinScanProcessor.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;", "", "workFileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimatingSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "<init>", "(Lcom/cccis/cccone/services/workfile/IWorkfileService;Lcom/cccis/cccone/services/attachment/AttachmentService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;Lcom/cccis/cccone/app/net/EstimatingApiProvider;Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;)V", "createInstance", "Lcom/cccis/cccone/views/vinScan/VinScanProcessor;", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;
        private final IAnalyticsService analyticsService;
        private final AppViewModel appViewModel;
        private final AttachmentService attachmentService;
        private final IClientFeatureService clientFeatureService;
        private final EstimatingApiProvider estimatingApiProvider;
        private final EstimatingSessionManager estimatingSessionManager;
        private final IWorkfileService workFileService;
        private final WorkfileLockPromptProvider workfileLockPromptProvider;

        public Factory(IWorkfileService workFileService, AttachmentService attachmentService, AppViewModel appViewModel, IAnalyticsService analyticsService, IClientFeatureService clientFeatureService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider) {
            Intrinsics.checkNotNullParameter(workFileService, "workFileService");
            Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
            Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
            Intrinsics.checkNotNullParameter(estimatingSessionManager, "estimatingSessionManager");
            Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
            this.workFileService = workFileService;
            this.attachmentService = attachmentService;
            this.appViewModel = appViewModel;
            this.analyticsService = analyticsService;
            this.clientFeatureService = clientFeatureService;
            this.estimatingApiProvider = estimatingApiProvider;
            this.estimatingSessionManager = estimatingSessionManager;
            this.workfileLockPromptProvider = workfileLockPromptProvider;
        }

        public static /* synthetic */ VinScanProcessor createInstance$default(Factory factory, VinCaptureInfo vinCaptureInfo, WorkFile workFile, int i, Object obj) {
            if ((i & 2) != 0) {
                workFile = null;
            }
            return factory.createInstance(vinCaptureInfo, workFile);
        }

        public final VinScanProcessor createInstance(VinCaptureInfo vinCaptureInfo, WorkFile workfile) {
            Intrinsics.checkNotNullParameter(vinCaptureInfo, "vinCaptureInfo");
            return new VinScanProcessor(vinCaptureInfo, workfile, this.workFileService, this.attachmentService, this.appViewModel, this.analyticsService, this.clientFeatureService, this.estimatingApiProvider, this.estimatingSessionManager, this.workfileLockPromptProvider);
        }
    }
}
