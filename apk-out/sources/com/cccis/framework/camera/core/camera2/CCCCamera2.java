package com.cccis.framework.camera.core.camera2;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.AudioManager;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.cccis.framework.camera.core.AutoFitTextureView;
import com.cccis.framework.camera.core.CCCCameraException;
import com.cccis.framework.camera.core.CameraCaptureState;
import com.cccis.framework.camera.core.CameraFocusState;
import com.cccis.framework.camera.core.CaptureDeviceNotReady;
import com.cccis.framework.camera.core.CompareSizesByArea;
import com.cccis.framework.camera.core.FlashMode;
import com.cccis.framework.camera.core.ICamera;
import com.cccis.framework.camera.core.ICameraCallback;
import com.cccis.framework.camera.core.ICameraSettings;
import com.cccis.framework.camera.core.NoImageError;
import com.cccis.framework.camera.core.PhotoCaptureFailed;
import com.cccis.framework.camera.core.TakePhotoResult;
import com.cccis.framework.core.common.api.Tracer;
import io.ktor.http.ContentType;
import java.nio.ByteBuffer;
import java.util.Collections;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.stomp.headers.HeaderNames;

/* JADX INFO: compiled from: CCCCamera2.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016*\u0002eh\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0006³\u0001´\u0001µ\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010S\u001a\u00020RH\u0016J\b\u0010\\\u001a\u00020\u0013H\u0016J\n\u0010]\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010^\u001a\u00020CH\u0016J\u0012\u0010_\u001a\u00020`2\b\u0010a\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010b\u001a\u0004\u0018\u00010cH\u0016J\u0018\u0010j\u001a\u00020`2\u0006\u0010k\u001a\u00020G2\u0006\u0010&\u001a\u00020'H\u0004J%\u0010l\u001a\u00020`2\u0006\u0010k\u001a\u00020G2\u000e\u0010m\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010nH\u0004¢\u0006\u0002\u0010pJ\u001c\u0010q\u001a\u00020C2\u0006\u0010r\u001a\u00020K2\n\u0010s\u001a\u00020t\"\u00020KH\u0002J\u0010\u0010u\u001a\u00020`2\u0006\u0010H\u001a\u00020IH\u0002J\b\u0010v\u001a\u00020`H\u0004J\b\u0010w\u001a\u00020CH\u0004J\b\u0010x\u001a\u00020`H\u0004J\u0010\u0010y\u001a\u00020`2\u0006\u0010z\u001a\u00020CH\u0016J\b\u0010{\u001a\u00020`H\u0016J\u0010\u0010|\u001a\u00020`2\u0006\u0010z\u001a\u00020CH\u0016J\u0019\u0010}\u001a\u00020`2\u0006\u0010~\u001a\u00020\u007f2\t\b\u0002\u0010\u0080\u0001\u001a\u00020CJ\t\u0010\u0081\u0001\u001a\u00020`H\u0004J\t\u0010\u0082\u0001\u001a\u00020`H\u0004J\u0015\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020o0nH\u0002¢\u0006\u0003\u0010\u0084\u0001J\t\u0010\u0085\u0001\u001a\u00020`H\u0004J\u0014\u0010\u0086\u0001\u001a\u00020`2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0011H\u0016J\u001f\u0010\u0088\u0001\u001a\u00020`2\u000e\u0010m\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010nH\u0004¢\u0006\u0003\u0010\u0089\u0001J\u0011\u0010\u008a\u0001\u001a\u00020`2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001b\u0010\u008b\u0001\u001a\u00020`2\u0007\u0010@\u001a\u00030\u008c\u00012\u0007\u0010\u008d\u0001\u001a\u00020cH\u0016J#\u0010\u008e\u0001\u001a\u00020`2\u0007\u0010\u008f\u0001\u001a\u00020c2\u0006\u0010@\u001a\u00020A2\u0007\u0010\u0003\u001a\u00030\u0090\u0001H\u0002J3\u0010\u0091\u0001\u001a\u00020`2\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010C2\u0017\u0010\u0093\u0001\u001a\u0012\u0012\u0004\u0012\u00020`\u0018\u00010\u0094\u0001j\u0005\u0018\u0001`\u0095\u0001H\u0016¢\u0006\u0003\u0010\u0096\u0001J\"\u0010\u0097\u0001\u001a\u00020`2\u0017\u0010\u0093\u0001\u001a\u0012\u0012\u0004\u0012\u00020`\u0018\u00010\u0094\u0001j\u0005\u0018\u0001`\u0095\u0001H\u0016J\"\u0010\u0098\u0001\u001a\u00020`2\u0017\u0010\u0093\u0001\u001a\u0012\u0012\u0004\u0012\u00020`\u0018\u00010\u0094\u0001j\u0005\u0018\u0001`\u0095\u0001H\u0016J\"\u0010\u0099\u0001\u001a\u00020`2\u0017\u0010\u0093\u0001\u001a\u0012\u0012\u0004\u0012\u00020`\u0018\u00010\u0094\u0001j\u0005\u0018\u0001`\u0095\u0001H\u0016J\t\u0010\u009a\u0001\u001a\u00020`H\u0004J\u0012\u0010\u009b\u0001\u001a\u00020`2\u0007\u0010\u009c\u0001\u001a\u00020\nH\u0004J%\u0010\u009d\u0001\u001a\u00020`2\u001a\u0010\u0093\u0001\u001a\u0015\u0012\u0005\u0012\u00030\u009f\u0001\u0012\u0004\u0012\u00020`0\u009e\u0001j\u0003` \u0001H\u0016J\t\u0010¡\u0001\u001a\u00020`H\u0004J\t\u0010¢\u0001\u001a\u00020`H\u0004J\u0007\u0010£\u0001\u001a\u00020`J\u001a\u0010¤\u0001\u001a\u00020`2\u0006\u0010k\u001a\u00020G2\u0007\u0010¥\u0001\u001a\u00020'H\u0004J\u001a\u0010¦\u0001\u001a\u00020`2\u0006\u0010k\u001a\u00020G2\u0007\u0010¥\u0001\u001a\u00020'H\u0004J\u001a\u0010§\u0001\u001a\u00020`2\u0006\u0010@\u001a\u00020A2\u0007\u0010\u008d\u0001\u001a\u00020cH\u0004J\u0019\u0010¨\u0001\u001a\u00020G2\u0006\u0010 \u001a\u00020!2\u0006\u0010,\u001a\u00020-H\u0004J\u0011\u0010©\u0001\u001a\u00020`2\u0006\u0010k\u001a\u00020GH\u0002J\u0012\u0010ª\u0001\u001a\u00020C2\u0007\u0010«\u0001\u001a\u00020KH\u0002J\u0012\u0010¬\u0001\u001a\u00020C2\u0007\u0010«\u0001\u001a\u00020KH\u0002J\u0012\u0010\u00ad\u0001\u001a\u00020C2\u0007\u0010«\u0001\u001a\u00020KH\u0002J\u0012\u0010®\u0001\u001a\u00020C2\u0007\u0010¯\u0001\u001a\u00020KH\u0002J\u0011\u0010z\u001a\u00020C2\u0007\u0010¯\u0001\u001a\u00020KH\u0002J\u001b\u0010°\u0001\u001a\u00020`2\u0007\u0010±\u0001\u001a\u00020K2\u0007\u0010²\u0001\u001a\u00020KH\u0005R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00104\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\u0019\u001a\u0004\b6\u00107R\u001b\u00109\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u0019\u001a\u0004\b;\u0010<R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010M\u001a\u00020N¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u000e\u0010Q\u001a\u00020RX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010U\u001a\u0004\u0018\u00010T2\b\u0010\t\u001a\u0004\u0018\u00010T@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u000e\u0010X\u001a\u00020YX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Z\u001a\u0004\u0018\u00010[X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u00020eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010fR\u0010\u0010g\u001a\u00020hX\u0082\u0004¢\u0006\u0004\n\u0002\u0010i¨\u0006¶\u0001"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/CCCCamera2;", "Lcom/cccis/framework/camera/core/ICamera;", "Lcom/cccis/framework/camera/core/camera2/ICameraAutoFocusListener;", "context", "Landroid/content/Context;", "callback", "Lcom/cccis/framework/camera/core/ICameraCallback;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/camera/core/ICameraCallback;)V", "value", "Lcom/cccis/framework/camera/core/camera2/CameraDeviceState;", "cameraDeviceState", "getCameraDeviceState", "()Lcom/cccis/framework/camera/core/camera2/CameraDeviceState;", "setCameraDeviceState", "(Lcom/cccis/framework/camera/core/camera2/CameraDeviceState;)V", "cropRegion", "Landroid/graphics/Rect;", "flashMode", "Lcom/cccis/framework/camera/core/FlashMode;", "autoFocusManager", "Lcom/cccis/framework/camera/core/camera2/CameraAutoFocusManager;", "getAutoFocusManager", "()Lcom/cccis/framework/camera/core/camera2/CameraAutoFocusManager;", "autoFocusManager$delegate", "Lkotlin/Lazy;", "cameraHandler", "Landroid/os/Handler;", "getCameraHandler", "()Landroid/os/Handler;", "setCameraHandler", "(Landroid/os/Handler;)V", "cameraDevice", "Landroid/hardware/camera2/CameraDevice;", "getCameraDevice", "()Landroid/hardware/camera2/CameraDevice;", "setCameraDevice", "(Landroid/hardware/camera2/CameraDevice;)V", "cameraCaptureSession", "Landroid/hardware/camera2/CameraCaptureSession;", "getCameraCaptureSession", "()Landroid/hardware/camera2/CameraCaptureSession;", "setCameraCaptureSession", "(Landroid/hardware/camera2/CameraCaptureSession;)V", "imageReader", "Landroid/media/ImageReader;", "getImageReader", "()Landroid/media/ImageReader;", "setImageReader", "(Landroid/media/ImageReader;)V", "handlerThread", "Landroid/os/HandlerThread;", "audioManager", "Landroid/media/AudioManager;", "getAudioManager", "()Landroid/media/AudioManager;", "audioManager$delegate", "cameraManager", "Landroid/hardware/camera2/CameraManager;", "getCameraManager", "()Landroid/hardware/camera2/CameraManager;", "cameraManager$delegate", "camId", "", "previewLayer", "Landroid/view/TextureView;", "isPreviewing", "", "cameraCaptureCallback", "Lcom/cccis/framework/camera/core/camera2/CameraCaptureCallback;", "previewRequestBuilder", "Landroid/hardware/camera2/CaptureRequest$Builder;", "captureState", "Lcom/cccis/framework/camera/core/CameraCaptureState;", "sensorOrientation", "", "pendingStillPhotoCapture", "capabilities", "Lcom/cccis/framework/camera/core/camera2/CameraCapabilities;", "getCapabilities", "()Lcom/cccis/framework/camera/core/camera2/CameraCapabilities;", "settings", "Lcom/cccis/framework/camera/core/ICameraSettings;", "getSettings", "Landroid/hardware/camera2/CameraCharacteristics;", "cameraCharacteristics", "getCameraCharacteristics", "()Landroid/hardware/camera2/CameraCharacteristics;", "lastAfStateFrameNumber", "", "previewSurface", "Landroid/view/Surface;", "getFlashMode", "getCropRegion", "isCameraStateReady", "setCropRegion", "", "region", "getPreviewSize", "Landroid/util/Size;", "cameraPreviewStateCallback", "com/cccis/framework/camera/core/camera2/CCCCamera2$cameraPreviewStateCallback$1", "Lcom/cccis/framework/camera/core/camera2/CCCCamera2$cameraPreviewStateCallback$1;", "cameraStateCallback", "com/cccis/framework/camera/core/camera2/CCCCamera2$cameraStateCallback$1", "Lcom/cccis/framework/camera/core/camera2/CCCCamera2$cameraStateCallback$1;", "startCapturingFrames", "builder", "configureAFWithMetering", "meteringRegions", "", "Landroid/hardware/camera2/params/MeteringRectangle;", "(Landroid/hardware/camera2/CaptureRequest$Builder;[Landroid/hardware/camera2/params/MeteringRectangle;)V", "resultStateContains", "resultState", "stateFlags", "", "setCaptureState", "requestStillPictureInternal", "isCameraClosed", "beginRequestStillPicture", "onFocusFailed", "isLensLocked", "onFocusing", "onFocused", "processCaptureResult", "result", "Landroid/hardware/camera2/CaptureResult;", "isCaptureComplete", "onImageCaptureReady", "restartAutoFocus", "getDefaultAfRegions", "()[Landroid/hardware/camera2/params/MeteringRectangle;", "triggerAERequest", "setFocusAtRegion", "focusRegion", "setAFMeteringRegions", "([Landroid/hardware/camera2/params/MeteringRectangle;)V", "setFlashMode", "initializePreviewSurface", "Landroid/view/View;", "previewSize", "setupCameraOutputs", "textureViewSize", "Landroid/app/Activity;", "initializeCameraAsync", "shouldResetZoom", "completion", "Lkotlin/Function0;", "Lcom/cccis/framework/camera/core/camera2/CompletionHandler;", "(Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;)V", "releaseCameraAsync", "startPreviewAsync", "stopPreviewAsync", "closeCamera", "updateDeviceState", "newState", "takePhotoAsync", "Lkotlin/Function1;", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "Lcom/cccis/framework/camera/core/camera2/CameraPhotoCompletionHandler;", "runPrecaptureSequence", "lockFocus", "unlockFocus", "cancelAutoFocus", HeaderNames.SESSION, "setAutoFocus", "createPreviewSession", "createStillPictureRequestBuilder", "configureImageOrientation", "didPrecaptureFinish", "autoExposureState", "precaptureStarted", "autoExposureConverged", "isLensPassiveLocked", "autoFocusState", "openCamera", "width", "height", "OnImageReadyHandler", "OnTakePhotoCaptureCallback", "CameraPreviewSurfaceListener", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CCCCamera2 implements ICamera, ICameraAutoFocusListener {

    /* JADX INFO: renamed from: audioManager$delegate, reason: from kotlin metadata */
    private final Lazy audioManager;

    /* JADX INFO: renamed from: autoFocusManager$delegate, reason: from kotlin metadata */
    private final Lazy autoFocusManager;
    private final ICameraCallback callback;
    private String camId;
    private final CameraCaptureCallback cameraCaptureCallback;
    private CameraCaptureSession cameraCaptureSession;
    private CameraCharacteristics cameraCharacteristics;
    private CameraDevice cameraDevice;
    private CameraDeviceState cameraDeviceState;
    private Handler cameraHandler;

    /* JADX INFO: renamed from: cameraManager$delegate, reason: from kotlin metadata */
    private final Lazy cameraManager;
    private final CCCCamera2$cameraPreviewStateCallback$1 cameraPreviewStateCallback;
    private final CCCCamera2$cameraStateCallback$1 cameraStateCallback;
    private final CameraCapabilities capabilities;
    private CameraCaptureState captureState;
    private final Context context;
    private Rect cropRegion;
    private FlashMode flashMode;
    private HandlerThread handlerThread;
    private ImageReader imageReader;
    private boolean isPreviewing;
    private long lastAfStateFrameNumber;
    private boolean pendingStillPhotoCapture;
    private TextureView previewLayer;
    private CaptureRequest.Builder previewRequestBuilder;
    private Surface previewSurface;
    private int sensorOrientation;
    private ICameraSettings settings;

    /* JADX INFO: compiled from: CCCCamera2.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CameraCaptureState.values().length];
            try {
                iArr[CameraCaptureState.Previewing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraCaptureState.WaitingAFLock.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraCaptureState.WaitingPrecapture.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CameraCaptureState.WaitingNonPrecapture.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CameraCaptureState.ReadyToCapturePhoto.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    protected final void restartAutoFocus() {
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [com.cccis.framework.camera.core.camera2.CCCCamera2$cameraPreviewStateCallback$1] */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.cccis.framework.camera.core.camera2.CCCCamera2$cameraStateCallback$1] */
    public CCCCamera2(Context context, ICameraCallback iCameraCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.callback = iCameraCallback;
        this.cameraDeviceState = new CameraDeviceState(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
        this.flashMode = FlashMode.Off;
        this.autoFocusManager = LazyKt.lazy(new Function0() { // from class: com.cccis.framework.camera.core.camera2.CCCCamera2$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CCCCamera2.autoFocusManager_delegate$lambda$0(this.f$0);
            }
        });
        this.audioManager = LazyKt.lazy(new Function0() { // from class: com.cccis.framework.camera.core.camera2.CCCCamera2$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CCCCamera2.audioManager_delegate$lambda$0(this.f$0);
            }
        });
        this.cameraManager = LazyKt.lazy(new Function0() { // from class: com.cccis.framework.camera.core.camera2.CCCCamera2$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CCCCamera2.cameraManager_delegate$lambda$0(this.f$0);
            }
        });
        this.cameraCaptureCallback = new CameraCaptureCallback(this);
        this.captureState = CameraCaptureState.Previewing;
        this.capabilities = new CameraCapabilities(this);
        this.settings = CameraSettingsKt.getDefaultCamera2Settings();
        this.cameraPreviewStateCallback = new CameraCaptureSession.StateCallback() { // from class: com.cccis.framework.camera.core.camera2.CCCCamera2$cameraPreviewStateCallback$1
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigured(CameraCaptureSession cameraCaptureSession) {
                Intrinsics.checkNotNullParameter(cameraCaptureSession, "cameraCaptureSession");
                if (this.this$0.isCameraClosed()) {
                    return;
                }
                try {
                    this.this$0.setCameraCaptureSession(cameraCaptureSession);
                    CCCCamera2 cCCCamera2 = this.this$0;
                    cCCCamera2.updateDeviceState(CameraDeviceState.copy$default(cCCCamera2.getCameraDeviceState(), null, cameraCaptureSession, null, null, null, this.this$0.cameraCaptureCallback, null, null, false, null, null, null, 3805, null));
                    ICameraCallback iCameraCallback2 = this.this$0.callback;
                    if (iCameraCallback2 != null) {
                        iCameraCallback2.onCameraReadyForPreview();
                    }
                } catch (Exception e) {
                    ICameraCallback iCameraCallback3 = this.this$0.callback;
                    if (iCameraCallback3 != null) {
                        iCameraCallback3.onCameraError(e);
                    }
                    Tracer.traceError(e, "Failed to start capturing frames", new Object[0]);
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                Intrinsics.checkNotNullParameter(cameraCaptureSession, "cameraCaptureSession");
                ICameraCallback iCameraCallback2 = this.this$0.callback;
                if (iCameraCallback2 != null) {
                    iCameraCallback2.onCameraError(new CCCCameraException("Failed to configure camera preview capture session", null, null, 6, null));
                }
                CCCCamera2 cCCCamera2 = this.this$0;
                cCCCamera2.updateDeviceState(CameraDeviceState.copy$default(cCCCamera2.getCameraDeviceState(), null, null, null, null, null, null, null, null, true, null, null, null, 3839, null));
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onReady(CameraCaptureSession session) throws CameraAccessException {
                Intrinsics.checkNotNullParameter(session, "session");
                CCCCamera2 cCCCamera2 = this.this$0;
                cCCCamera2.updateDeviceState(CameraDeviceState.copy$default(cCCCamera2.getCameraDeviceState(), null, null, null, null, null, null, null, null, false, null, null, null, 3839, null));
                if (this.this$0.pendingStillPhotoCapture) {
                    Tracer.traceDebug("CaptureSession Ready....Requesting still photo...", new Object[0]);
                    this.this$0.requestStillPictureInternal();
                    this.this$0.pendingStillPhotoCapture = false;
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onClosed(CameraCaptureSession session) {
                Intrinsics.checkNotNullParameter(session, "session");
                super.onClosed(session);
                CCCCamera2 cCCCamera2 = this.this$0;
                cCCCamera2.updateDeviceState(CameraDeviceState.copy$default(cCCCamera2.getCameraDeviceState(), null, null, null, null, null, null, null, null, true, null, null, null, 3839, null));
            }
        };
        this.cameraStateCallback = new CameraDevice.StateCallback() { // from class: com.cccis.framework.camera.core.camera2.CCCCamera2$cameraStateCallback$1
            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onOpened(CameraDevice camera) {
                int i;
                Intrinsics.checkNotNullParameter(camera, "camera");
                this.this$0.setCameraDevice(camera);
                CCCCamera2 cCCCamera2 = this.this$0;
                cCCCamera2.updateDeviceState(CameraDeviceState.copy$default(cCCCamera2.getCameraDeviceState(), null, null, null, null, null, null, null, null, null, false, null, null, 3583, null));
                try {
                    CCCCamera2 cCCCamera3 = this.this$0;
                    TextureView textureView = cCCCamera3.previewLayer;
                    Intrinsics.checkNotNull(textureView);
                    Size previewSize = this.this$0.getCameraDeviceState().getPreviewSize();
                    Intrinsics.checkNotNull(previewSize);
                    cCCCamera3.createPreviewSession(textureView, previewSize);
                    boolean zIsFlashSupported = this.this$0.settings.isFlashSupported();
                    ICameraCallback iCameraCallback2 = this.this$0.callback;
                    if (iCameraCallback2 != null) {
                        ICameraCallback.onCameraOpened$default(iCameraCallback2, 0, zIsFlashSupported, null, 4, null);
                    }
                    i = 0;
                    try {
                        Tracer.traceDebug("Camera opened", new Object[0]);
                    } catch (Exception e) {
                        e = e;
                        Tracer.traceError(e, "Failed to start Camera previewing", new Object[i]);
                        ICameraCallback iCameraCallback3 = this.this$0.callback;
                        if (iCameraCallback3 != null) {
                            iCameraCallback3.onCameraError(e);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    i = 0;
                }
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onClosed(CameraDevice camera) {
                Intrinsics.checkNotNullParameter(camera, "camera");
                if (Intrinsics.areEqual((Object) this.this$0.getCameraDeviceState().isCameraDeviceClosed(), (Object) true)) {
                    return;
                }
                CCCCamera2 cCCCamera2 = this.this$0;
                cCCCamera2.updateDeviceState(CameraDeviceState.copy$default(cCCCamera2.getCameraDeviceState(), null, null, null, null, null, null, null, null, null, true, null, null, 3583, null));
                Tracer.traceDebug("Camera closed", new Object[0]);
                this.this$0.closeCamera();
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onDisconnected(CameraDevice camera) {
                Intrinsics.checkNotNullParameter(camera, "camera");
                CCCCamera2 cCCCamera2 = this.this$0;
                cCCCamera2.updateDeviceState(CameraDeviceState.copy$default(cCCCamera2.getCameraDeviceState(), null, null, null, null, null, null, null, null, null, true, null, null, 3583, null));
                Tracer.traceDebug("Camera disconnected", new Object[0]);
                this.this$0.closeCamera();
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onError(CameraDevice camera, int error) {
                Intrinsics.checkNotNullParameter(camera, "camera");
                CCCCamera2 cCCCamera2 = this.this$0;
                cCCCamera2.updateDeviceState(CameraDeviceState.copy$default(cCCCamera2.getCameraDeviceState(), null, null, null, null, null, null, null, null, null, true, null, null, 3583, null));
                Tracer.traceDebug("Camera error " + error, new Object[0]);
                this.this$0.closeCamera();
            }
        };
    }

    public /* synthetic */ CCCCamera2(Context context, ICameraCallback iCameraCallback, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : iCameraCallback);
    }

    public final CameraDeviceState getCameraDeviceState() {
        return this.cameraDeviceState;
    }

    protected final void setCameraDeviceState(CameraDeviceState cameraDeviceState) {
        Intrinsics.checkNotNullParameter(cameraDeviceState, "<set-?>");
        this.cameraDeviceState = cameraDeviceState;
    }

    static final CameraAutoFocusManager autoFocusManager_delegate$lambda$0(CCCCamera2 cCCCamera2) {
        return new CameraAutoFocusManager(cCCCamera2);
    }

    public final CameraAutoFocusManager getAutoFocusManager() {
        return (CameraAutoFocusManager) this.autoFocusManager.getValue();
    }

    protected final Handler getCameraHandler() {
        return this.cameraHandler;
    }

    protected final void setCameraHandler(Handler handler) {
        this.cameraHandler = handler;
    }

    protected final CameraDevice getCameraDevice() {
        return this.cameraDevice;
    }

    protected final void setCameraDevice(CameraDevice cameraDevice) {
        this.cameraDevice = cameraDevice;
    }

    protected final CameraCaptureSession getCameraCaptureSession() {
        return this.cameraCaptureSession;
    }

    protected final void setCameraCaptureSession(CameraCaptureSession cameraCaptureSession) {
        this.cameraCaptureSession = cameraCaptureSession;
    }

    protected final ImageReader getImageReader() {
        return this.imageReader;
    }

    protected final void setImageReader(ImageReader imageReader) {
        this.imageReader = imageReader;
    }

    static final AudioManager audioManager_delegate$lambda$0(CCCCamera2 cCCCamera2) {
        Object systemService = cCCCamera2.context.getSystemService(ContentType.Audio.TYPE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) systemService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioManager getAudioManager() {
        return (AudioManager) this.audioManager.getValue();
    }

    static final CameraManager cameraManager_delegate$lambda$0(CCCCamera2 cCCCamera2) {
        Object systemService = cCCCamera2.context.getSystemService("camera");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        return (CameraManager) systemService;
    }

    private final CameraManager getCameraManager() {
        return (CameraManager) this.cameraManager.getValue();
    }

    public final CameraCapabilities getCapabilities() {
        return this.capabilities;
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public ICameraSettings getSettings() {
        return this.settings;
    }

    public final CameraCharacteristics getCameraCharacteristics() {
        return this.cameraCharacteristics;
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public FlashMode getFlashMode() {
        return this.flashMode;
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public Rect getCropRegion() {
        return this.cropRegion;
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public boolean isCameraStateReady() {
        return this.cameraDevice != null && Intrinsics.areEqual((Object) this.cameraDeviceState.isCameraDeviceClosed(), (Object) false);
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void setCropRegion(Rect region) throws CameraAccessException {
        this.cropRegion = region;
        CaptureRequestSettings.Companion companion = CaptureRequestSettings.INSTANCE;
        CaptureRequest.Builder previewRequestBuilder = this.cameraDeviceState.getPreviewRequestBuilder();
        Intrinsics.checkNotNull(previewRequestBuilder);
        companion.setCropRegion(previewRequestBuilder, this.cropRegion);
        startPreviewAsync(new Function0() { // from class: com.cccis.framework.camera.core.camera2.CCCCamera2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CCCCamera2.setCropRegion$lambda$0();
            }
        });
    }

    static final Unit setCropRegion$lambda$0() {
        Tracer.traceDebugC("Camera", "Previewing has been restarted after changing zoom", new Object[0]);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public Size getPreviewSize() {
        return this.cameraDeviceState.getPreviewSize();
    }

    protected final void startCapturingFrames(CaptureRequest.Builder builder, CameraCaptureSession cameraCaptureSession) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(cameraCaptureSession, "cameraCaptureSession");
        if (isCameraClosed()) {
            return;
        }
        CaptureRequestSettings.Companion companion = CaptureRequestSettings.INSTANCE;
        CameraCharacteristics cameraCharacteristics = this.cameraCharacteristics;
        Intrinsics.checkNotNull(cameraCharacteristics);
        companion.set3Auto(builder, cameraCharacteristics, this.flashMode);
        configureAFWithMetering(builder, this.cameraDeviceState.getMeteringRegions());
        if (this.settings.isFlashSupported()) {
            CaptureRequestSettings.INSTANCE.setFlash(builder, this.flashMode, this.capabilities.getHardwareLevel());
        }
        cameraCaptureSession.setRepeatingRequest(builder.build(), this.cameraCaptureCallback, this.cameraHandler);
        setCaptureState(CameraCaptureState.Previewing);
        Tracer.traceDebug("previewing video frames started", new Object[0]);
    }

    protected final void configureAFWithMetering(CaptureRequest.Builder builder, MeteringRectangle[] meteringRegions) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (this.settings.isAutoFocusSupported()) {
            if (meteringRegions != null) {
                builder.set(CaptureRequest.CONTROL_AF_MODE, 1);
            }
            CaptureRequest.Key key = CaptureRequest.CONTROL_AF_REGIONS;
            if (meteringRegions == null) {
                meteringRegions = getDefaultAfRegions();
            }
            builder.set(key, meteringRegions);
        }
    }

    private final void setCaptureState(CameraCaptureState captureState) {
        if (this.captureState != captureState) {
            this.captureState = captureState;
            Tracer.traceDebug("Camera Capture State changed to " + captureState.name(), new Object[0]);
            ICameraCallback iCameraCallback = this.callback;
            if (iCameraCallback != null) {
                iCameraCallback.onCameraCaptureStateChanged(captureState);
            }
        }
    }

    protected final void requestStillPictureInternal() throws CameraAccessException {
        if (isCameraClosed()) {
            return;
        }
        CameraDevice cameraDevice = this.cameraDevice;
        Intrinsics.checkNotNull(cameraDevice);
        ImageReader imageReader = this.imageReader;
        Intrinsics.checkNotNull(imageReader);
        CaptureRequest captureRequestBuild = createStillPictureRequestBuilder(cameraDevice, imageReader).build();
        Intrinsics.checkNotNullExpressionValue(captureRequestBuild, "build(...)");
        CameraCaptureSession cameraCaptureSession = this.cameraCaptureSession;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.capture(captureRequestBuild, this.cameraCaptureCallback, this.cameraHandler);
        }
    }

    protected final boolean isCameraClosed() {
        return this.cameraDevice == null || Intrinsics.areEqual((Object) this.cameraDeviceState.isCameraDeviceClosed(), (Object) true);
    }

    protected final void beginRequestStillPicture() {
        try {
            requestStillPictureInternal();
        } catch (CameraAccessException e) {
            Tracer.traceError(e, "Failed to capture still image", new Object[0]);
            ICameraCallback iCameraCallback = this.callback;
            if (iCameraCallback != null) {
                iCameraCallback.onCameraError(e);
            }
        }
    }

    @Override // com.cccis.framework.camera.core.camera2.ICameraAutoFocusListener
    public void onFocusFailed(boolean isLensLocked) {
        Tracer.traceDebug("AutoFocus Failed!  isLensLocked: " + isLensLocked, new Object[0]);
        updateDeviceState(CameraDeviceState.copy$default(this.cameraDeviceState, null, null, null, null, null, null, CameraFocusState.FocusFailed, null, null, null, null, null, 4031, null));
        ICameraCallback iCameraCallback = this.callback;
        if (iCameraCallback != null) {
            CameraFocusState autoFocusState = this.cameraDeviceState.getAutoFocusState();
            Intrinsics.checkNotNull(autoFocusState);
            iCameraCallback.onFocusStateChanged(autoFocusState);
        }
    }

    @Override // com.cccis.framework.camera.core.camera2.ICameraAutoFocusListener
    public void onFocusing() {
        Tracer.traceDebug("AutoFocus Focusing...", new Object[0]);
        updateDeviceState(CameraDeviceState.copy$default(this.cameraDeviceState, null, null, null, null, null, null, CameraFocusState.Focusing, null, null, null, null, null, 4031, null));
        ICameraCallback iCameraCallback = this.callback;
        if (iCameraCallback != null) {
            CameraFocusState autoFocusState = this.cameraDeviceState.getAutoFocusState();
            Intrinsics.checkNotNull(autoFocusState);
            iCameraCallback.onFocusStateChanged(autoFocusState);
        }
    }

    @Override // com.cccis.framework.camera.core.camera2.ICameraAutoFocusListener
    public void onFocused(boolean isLensLocked) {
        Tracer.traceDebug("AutoFocus Focused.  isLensLocked: " + isLensLocked, new Object[0]);
        updateDeviceState(CameraDeviceState.copy$default(this.cameraDeviceState, null, null, null, null, null, null, CameraFocusState.Focused, null, null, null, null, null, 4031, null));
        ICameraCallback iCameraCallback = this.callback;
        if (iCameraCallback != null) {
            CameraFocusState autoFocusState = this.cameraDeviceState.getAutoFocusState();
            Intrinsics.checkNotNull(autoFocusState);
            iCameraCallback.onFocusStateChanged(autoFocusState);
        }
    }

    public static /* synthetic */ void processCaptureResult$default(CCCCamera2 cCCCamera2, CaptureResult captureResult, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processCaptureResult");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        cCCCamera2.processCaptureResult(captureResult, z);
    }

    public final void processCaptureResult(CaptureResult result, boolean isCaptureComplete) {
        Intrinsics.checkNotNullParameter(result, "result");
        Integer num = (Integer) result.get(CaptureResult.CONTROL_AF_STATE);
        if (result.getFrameNumber() < this.lastAfStateFrameNumber || num == null) {
            return;
        }
        this.lastAfStateFrameNumber = result.getFrameNumber();
        int i = WhenMappings.$EnumSwitchMapping$0[this.captureState.ordinal()];
        if (i == 2) {
            if (isLensLocked(num.intValue()) || isLensPassiveLocked(num.intValue())) {
                Integer num2 = (Integer) result.get(CaptureResult.CONTROL_AE_STATE);
                if (num2 == null || autoExposureConverged(num2.intValue())) {
                    setCaptureState(CameraCaptureState.ReadyToCapturePhoto);
                    onImageCaptureReady();
                    return;
                } else {
                    runPrecaptureSequence();
                    return;
                }
            }
            restartAutoFocus();
            return;
        }
        if (i == 3) {
            Integer num3 = (Integer) result.get(CaptureResult.CONTROL_AE_STATE);
            if (num3 == null || precaptureStarted(num3.intValue())) {
                setCaptureState(CameraCaptureState.WaitingNonPrecapture);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        Integer num4 = (Integer) result.get(CaptureResult.CONTROL_AE_STATE);
        if (num4 == null || didPrecaptureFinish(num4.intValue())) {
            setCaptureState(CameraCaptureState.ReadyToCapturePhoto);
            onImageCaptureReady();
        }
    }

    protected final void onImageCaptureReady() {
        beginRequestStillPicture();
    }

    private final MeteringRectangle[] getDefaultAfRegions() {
        return new MeteringRectangle[]{new MeteringRectangle(0, 0, 0, 0, 0)};
    }

    protected final void triggerAERequest() throws CameraAccessException {
        CameraDevice cameraDevice = this.cameraDevice;
        Intrinsics.checkNotNull(cameraDevice);
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
        Intrinsics.checkNotNullExpressionValue(builderCreateCaptureRequest, "createCaptureRequest(...)");
        TextureView textureView = this.previewLayer;
        Intrinsics.checkNotNull(textureView);
        builderCreateCaptureRequest.addTarget(new Surface(textureView.getSurfaceTexture()));
        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_REGIONS, this.cameraDeviceState.getMeteringRegions());
        builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AF_REGIONS, this.cameraDeviceState.getMeteringRegions());
        builderCreateCaptureRequest.set(CaptureRequest.SCALER_CROP_REGION, this.cropRegion);
        CaptureRequestSettings.INSTANCE.setFlash(builderCreateCaptureRequest, this.flashMode, this.capabilities.getHardwareLevel());
        CameraCaptureSession captureSession = this.cameraDeviceState.getCaptureSession();
        Intrinsics.checkNotNull(captureSession);
        captureSession.capture(builderCreateCaptureRequest.build(), this.cameraCaptureCallback, this.cameraHandler);
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void setFocusAtRegion(Rect focusRegion) {
        if (focusRegion == null) {
            setAFMeteringRegions(null);
            return;
        }
        int i = focusRegion.right - focusRegion.left;
        CameraCapabilities cameraCapabilities = this.capabilities;
        CameraCharacteristics.Key SENSOR_INFO_ACTIVE_ARRAY_SIZE = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        Intrinsics.checkNotNullExpressionValue(SENSOR_INFO_ACTIVE_ARRAY_SIZE, "SENSOR_INFO_ACTIVE_ARRAY_SIZE");
        Object cameraCharacteristic = cameraCapabilities.getCameraCharacteristic(SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        Intrinsics.checkNotNull(cameraCharacteristic);
        Rect rect = (Rect) cameraCharacteristic;
        Size previewSize = this.cameraDeviceState.getPreviewSize();
        Intrinsics.checkNotNull(previewSize);
        int width = previewSize.getWidth();
        Size previewSize2 = this.cameraDeviceState.getPreviewSize();
        Intrinsics.checkNotNull(previewSize2);
        int height = (focusRegion.top / previewSize2.getHeight()) * rect.width();
        int iHeight = (focusRegion.left / width) * rect.height();
        int i2 = i / 2;
        MeteringRectangle meteringRectangle = new MeteringRectangle(Math.max(0, height - i2), Math.max(0, iHeight - i2), i, i, 1);
        Tracer.traceDebugC("Camera", "AutoFocus metering region is " + meteringRectangle, new Object[0]);
        setAFMeteringRegions(new MeteringRectangle[]{meteringRectangle});
    }

    protected final void setAFMeteringRegions(MeteringRectangle[] meteringRegions) {
        if (this.settings.isAFMeteringSupported()) {
            updateDeviceState(CameraDeviceState.copy$default(this.cameraDeviceState, null, null, null, null, null, null, null, meteringRegions == null ? getDefaultAfRegions() : meteringRegions, null, null, null, null, 3967, null));
            CaptureRequest.Builder builder = this.previewRequestBuilder;
            CameraCaptureSession cameraCaptureSession = this.cameraCaptureSession;
            CameraDevice cameraDevice = this.cameraDevice;
            Surface surface = this.previewSurface;
            TextureView textureView = this.previewLayer;
            if (builder == null || cameraCaptureSession == null || cameraDevice == null || surface == null || textureView == null) {
                return;
            }
            try {
                CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
                Intrinsics.checkNotNullExpressionValue(builderCreateCaptureRequest, "createCaptureRequest(...)");
                if (this.settings.isAutoFocusSupported()) {
                    cancelAutoFocus(builder, cameraCaptureSession);
                    builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 1);
                    CaptureRequestSettings.INSTANCE.setAutoFocusTriggerStart(builderCreateCaptureRequest);
                    builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AF_REGIONS, this.cameraDeviceState.getMeteringRegions());
                }
                if (this.cropRegion != null) {
                    CaptureRequestSettings.INSTANCE.setCropRegion(builderCreateCaptureRequest, this.cropRegion);
                }
                builderCreateCaptureRequest.addTarget(surface);
                cameraCaptureSession.capture(builderCreateCaptureRequest.build(), this.cameraCaptureCallback, this.cameraHandler);
                startCapturingFrames(builder, cameraCaptureSession);
            } catch (CameraAccessException e) {
                Tracer.traceError(e, "Failed to resume previewing after changing AF Metering", new Object[0]);
            }
        }
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void setFlashMode(FlashMode flashMode) {
        Intrinsics.checkNotNullParameter(flashMode, "flashMode");
        this.flashMode = flashMode;
        CaptureRequest.Builder builder = this.previewRequestBuilder;
        CameraCaptureSession cameraCaptureSession = this.cameraCaptureSession;
        if (builder == null || cameraCaptureSession == null) {
            return;
        }
        try {
            Tracer.traceDebug("FlashMode changed to " + flashMode.name() + ".  Restarting preview...", new Object[0]);
            startCapturingFrames(builder, cameraCaptureSession);
        } catch (CameraAccessException e) {
            Tracer.traceError(e, "Failed to resume previewing after changing flash mode", new Object[0]);
        }
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void initializePreviewSurface(View previewLayer, Size previewSize) {
        Intrinsics.checkNotNullParameter(previewLayer, "previewLayer");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        TextureView textureView = (TextureView) previewLayer;
        this.previewLayer = textureView;
        if (!textureView.isAvailable()) {
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            textureView.setSurfaceTextureListener(new CameraPreviewSurfaceListener(this, textureView, this, (Activity) context));
            return;
        }
        openCamera(previewSize.getWidth(), previewSize.getHeight());
    }

    private final void setupCameraOutputs(Size textureViewSize, TextureView previewLayer, Activity context) {
        CameraCharacteristics cameraCharacteristics = this.cameraCharacteristics;
        Intrinsics.checkNotNull(cameraCharacteristics);
        Object obj = cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        Intrinsics.checkNotNull(obj);
        Size[] outputSizes = ((StreamConfigurationMap) obj).getOutputSizes(256);
        Intrinsics.checkNotNullExpressionValue(outputSizes, "getOutputSizes(...)");
        Size size = (Size) Collections.max(ArraysKt.asList(outputSizes), new CompareSizesByArea());
        CameraUtil.Companion companion = CameraUtil.INSTANCE;
        CameraCharacteristics cameraCharacteristics2 = this.cameraCharacteristics;
        Intrinsics.checkNotNull(cameraCharacteristics2);
        Size bestPreviewSize = companion.getBestPreviewSize(context, cameraCharacteristics2, size.getWidth(), size.getHeight());
        int i = context.getResources().getConfiguration().orientation;
        if (previewLayer instanceof AutoFitTextureView) {
            if (i == 2) {
                ((AutoFitTextureView) previewLayer).setAspectRatio(bestPreviewSize.getWidth(), bestPreviewSize.getHeight());
            } else {
                ((AutoFitTextureView) previewLayer).setAspectRatio(bestPreviewSize.getHeight(), bestPreviewSize.getWidth());
            }
            ((AutoFitTextureView) previewLayer).configureTransform(context.getWindowManager().getDefaultDisplay().getRotation(), bestPreviewSize, bestPreviewSize.getWidth(), bestPreviewSize.getHeight());
        }
        updateDeviceState(CameraDeviceState.copy$default(this.cameraDeviceState, null, null, null, null, null, null, null, null, null, null, null, bestPreviewSize, 2047, null));
        CameraCharacteristics cameraCharacteristics3 = this.cameraCharacteristics;
        Intrinsics.checkNotNull(cameraCharacteristics3);
        Object obj2 = cameraCharacteristics3.get(CameraCharacteristics.SENSOR_ORIENTATION);
        Intrinsics.checkNotNull(obj2);
        this.sensorOrientation = ((Number) obj2).intValue();
        this.imageReader = ImageReader.newInstance(size.getWidth(), size.getHeight(), 256, 1);
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void initializeCameraAsync(Boolean shouldResetZoom, Function0<Unit> completion) {
        try {
            HandlerThread handlerThread = new HandlerThread("CameraCallbackThread");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            this.cameraHandler = handler;
            updateDeviceState(CameraDeviceState.copy$default(this.cameraDeviceState, handler, null, null, null, null, null, null, null, null, null, null, null, 4094, null));
            this.handlerThread = handlerThread;
            boolean z = true;
            String strFindBestCamera = CameraUtil.INSTANCE.findBestCamera(getCameraManager(), 1);
            this.camId = strFindBestCamera;
            String str = strFindBestCamera;
            if (str != null && str.length() != 0) {
                z = false;
            }
            if (z) {
                throw new IllegalStateException("Unable to initialize camera.  No back facing camera was found.".toString());
            }
            CameraManager cameraManager = getCameraManager();
            String str2 = this.camId;
            Intrinsics.checkNotNull(str2);
            this.cameraCharacteristics = cameraManager.getCameraCharacteristics(str2);
            if (completion != null) {
                completion.invoke();
            }
        } catch (Throwable th) {
            if (completion != null) {
                completion.invoke();
            }
            throw th;
        }
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void releaseCameraAsync(Function0<Unit> completion) {
        HandlerThread handlerThread = this.handlerThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        try {
            HandlerThread handlerThread2 = this.handlerThread;
            if (handlerThread2 != null) {
                handlerThread2.join();
            }
            this.handlerThread = null;
            this.cameraHandler = null;
        } catch (InterruptedException unused) {
        } finally {
            if (completion != null) {
                completion.invoke();
            }
        }
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void startPreviewAsync(Function0<Unit> completion) throws CameraAccessException {
        CaptureRequest.Builder builder = this.previewRequestBuilder;
        if (builder == null) {
            throw new IllegalStateException("Camera preview request builder has not been initialized.".toString());
        }
        CameraCaptureSession cameraCaptureSession = this.cameraCaptureSession;
        if (cameraCaptureSession == null) {
            throw new IllegalStateException("Camera capture session has not been initialized.".toString());
        }
        if (builder == null || cameraCaptureSession == null) {
            return;
        }
        startCapturingFrames(builder, cameraCaptureSession);
        if (completion != null) {
            completion.invoke();
        }
        ICameraCallback iCameraCallback = this.callback;
        if (iCameraCallback != null) {
            iCameraCallback.onCameraPreviewingStateChanged(true);
        }
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void stopPreviewAsync(Function0<Unit> completion) throws CameraAccessException {
        if (isCameraClosed()) {
            return;
        }
        CameraCaptureSession cameraCaptureSession = this.cameraCaptureSession;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.stopRepeating();
        }
        closeCamera();
        this.isPreviewing = false;
        if (completion != null) {
            completion.invoke();
        }
        ICameraCallback iCameraCallback = this.callback;
        if (iCameraCallback != null) {
            iCameraCallback.onCameraPreviewingStateChanged(false);
        }
    }

    protected final void closeCamera() {
        CameraDevice cameraDevice = this.cameraDevice;
        if (cameraDevice != null) {
            cameraDevice.close();
        }
        this.cameraDevice = null;
        CameraCaptureSession cameraCaptureSession = this.cameraCaptureSession;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
        }
        this.cameraCaptureSession = null;
        ImageReader imageReader = this.imageReader;
        if (imageReader != null) {
            imageReader.close();
        }
        this.imageReader = null;
        this.isPreviewing = false;
        updateDeviceState(CameraDeviceState.copy$default(this.cameraDeviceState, null, null, null, null, null, null, null, null, null, null, null, null, 4093, null));
    }

    protected final void updateDeviceState(CameraDeviceState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (Intrinsics.areEqual(this.cameraDeviceState, newState)) {
            return;
        }
        this.cameraDeviceState = newState;
    }

    /* JADX INFO: compiled from: CCCCamera2.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0084\u0004\u0018\u00002\u00020\u0001B7\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\b¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/CCCCamera2$OnImageReadyHandler;", "Landroid/media/ImageReader$OnImageAvailableListener;", "continuation", "Lkotlin/coroutines/Continuation;", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "completion", "Lkotlin/Function1;", "", "Lcom/cccis/framework/camera/core/camera2/CameraPhotoCompletionHandler;", "<init>", "(Lcom/cccis/framework/camera/core/camera2/CCCCamera2;Lkotlin/coroutines/Continuation;Lkotlin/jvm/functions/Function1;)V", "onImageAvailable", "reader", "Landroid/media/ImageReader;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
    protected final class OnImageReadyHandler implements ImageReader.OnImageAvailableListener {
        private final Function1<TakePhotoResult, Unit> completion;
        private final Continuation<TakePhotoResult> continuation;

        /* JADX WARN: Multi-variable type inference failed */
        public OnImageReadyHandler(Continuation<? super TakePhotoResult> continuation, Function1<? super TakePhotoResult, Unit> function1) {
            this.continuation = continuation;
            this.completion = function1;
        }

        public /* synthetic */ OnImageReadyHandler(CCCCamera2 cCCCamera2, Continuation continuation, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : continuation, (i & 2) != 0 ? null : function1);
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader reader) {
            Image.Plane[] planes;
            Tracer.traceDebug("Image available callback", new Object[0]);
            if (CCCCamera2.this.getAudioManager().getRingerMode() == 2) {
                CCCCamera2Kt.shutterSound.play(0);
            }
            Image imageAcquireLatestImage = null;
            if (reader != null) {
                try {
                    imageAcquireLatestImage = reader.acquireLatestImage();
                } finally {
                    if (0 != 0) {
                        imageAcquireLatestImage.close();
                    }
                }
            }
            if (imageAcquireLatestImage != null && (planes = imageAcquireLatestImage.getPlanes()) != null && planes.length != 0) {
                ByteBuffer buffer = imageAcquireLatestImage.getPlanes()[0].getBuffer();
                byte[] bArr = new byte[buffer.remaining()];
                buffer.get(bArr);
                TakePhotoResult takePhotoResult = new TakePhotoResult(bArr, null, null, 4, null);
                Continuation<TakePhotoResult> continuation = this.continuation;
                if (continuation != null) {
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m12054constructorimpl(takePhotoResult));
                }
                Function1<TakePhotoResult, Unit> function1 = this.completion;
                if (function1 != null) {
                    function1.invoke(takePhotoResult);
                }
            } else {
                TakePhotoResult takePhotoResult2 = new TakePhotoResult(null, NoImageError.INSTANCE, null, 4, null);
                Continuation<TakePhotoResult> continuation2 = this.continuation;
                if (continuation2 != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation2.resumeWith(Result.m12054constructorimpl(takePhotoResult2));
                }
                Function1<TakePhotoResult, Unit> function2 = this.completion;
                if (function2 != null) {
                    function2.invoke(takePhotoResult2);
                }
            }
        }
    }

    /* JADX INFO: compiled from: CCCCamera2.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/CCCCamera2$OnTakePhotoCaptureCallback;", "Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;", "camera", "Lcom/cccis/framework/camera/core/camera2/CCCCamera2;", "continuation", "Lkotlin/coroutines/Continuation;", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "<init>", "(Lcom/cccis/framework/camera/core/camera2/CCCCamera2;Lkotlin/coroutines/Continuation;)V", "onCaptureCompleted", "", HeaderNames.SESSION, "Landroid/hardware/camera2/CameraCaptureSession;", "request", "Landroid/hardware/camera2/CaptureRequest;", "result", "Landroid/hardware/camera2/TotalCaptureResult;", "onCaptureFailed", "failure", "Landroid/hardware/camera2/CaptureFailure;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnTakePhotoCaptureCallback extends CameraCaptureSession.CaptureCallback {
        private final CCCCamera2 camera;
        private final Continuation<TakePhotoResult> continuation;

        /* JADX WARN: Multi-variable type inference failed */
        public OnTakePhotoCaptureCallback(CCCCamera2 camera, Continuation<? super TakePhotoResult> continuation) {
            Intrinsics.checkNotNullParameter(camera, "camera");
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            this.camera = camera;
            this.continuation = continuation;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession session, CaptureRequest request, TotalCaptureResult result) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(result, "result");
            Tracer.traceDebug("Taking Photo...onCaptureCompleted.", new Object[0]);
            this.camera.unlockFocus();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession session, CaptureRequest request, CaptureFailure failure) {
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(failure, "failure");
            Continuation<TakePhotoResult> continuation = this.continuation;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m12054constructorimpl(new TakePhotoResult(null, new PhotoCaptureFailed(failure), null, 4, null)));
        }
    }

    @Override // com.cccis.framework.camera.core.ICamera
    public void takePhotoAsync(Function1<? super TakePhotoResult, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        Tracer.traceDebug("Taking photo...", new Object[0]);
        if (this.captureState != CameraCaptureState.Previewing) {
            completion.invoke(new TakePhotoResult(null, CaptureDeviceNotReady.INSTANCE, null, 4, null));
            return;
        }
        if (this.settings.isAutoFocusSupported()) {
            lockFocus();
        } else {
            setCaptureState(CameraCaptureState.ReadyToCapturePhoto);
            beginRequestStillPicture();
        }
        ImageReader imageReader = this.imageReader;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(new OnImageReadyHandler(this, null, completion, 1, null), this.cameraHandler);
        }
    }

    protected final void runPrecaptureSequence() {
        Tracer.traceDebug("Running precapture sequence...", new Object[0]);
        CaptureRequest.Builder builder = this.previewRequestBuilder;
        CameraCaptureSession cameraCaptureSession = this.cameraCaptureSession;
        if (builder == null || cameraCaptureSession == null) {
            return;
        }
        try {
            setCaptureState(CameraCaptureState.WaitingPrecapture);
            CaptureRequestSettings.INSTANCE.setAutoExposurePrecaptureTriggerStart(builder);
            cameraCaptureSession.capture(builder.build(), this.cameraCaptureCallback, this.cameraHandler);
            CaptureRequestSettings.INSTANCE.setAutoExposurePrecaptureTriggerIdle(builder);
        } catch (CameraAccessException e) {
            Tracer.traceError(e, "Failed to run Camera pre-capture sequence", new Object[0]);
        }
    }

    protected final void lockFocus() {
        CaptureRequest.Builder builder = this.previewRequestBuilder;
        CameraCaptureSession cameraCaptureSession = this.cameraCaptureSession;
        if (builder == null || cameraCaptureSession == null) {
            return;
        }
        try {
            setCaptureState(CameraCaptureState.WaitingAFLock);
            setAutoFocus(builder, cameraCaptureSession);
        } catch (CameraAccessException e) {
            Tracer.traceError(e, "Failed trying to lock focus", new Object[0]);
        }
    }

    public final void unlockFocus() {
        Tracer.traceDebug("Unlocking focus...", new Object[0]);
        CaptureRequest.Builder builder = this.previewRequestBuilder;
        CameraCaptureSession cameraCaptureSession = this.cameraCaptureSession;
        if (builder == null || cameraCaptureSession == null) {
            return;
        }
        try {
            cancelAutoFocus(builder, cameraCaptureSession);
            startCapturingFrames(builder, cameraCaptureSession);
        } catch (CameraAccessException e) {
            Tracer.traceError(e, "Failed trying to unlock focus", new Object[0]);
        }
    }

    protected final void cancelAutoFocus(CaptureRequest.Builder builder, CameraCaptureSession session) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(session, "session");
        if (isCameraClosed()) {
            return;
        }
        CaptureRequestSettings.INSTANCE.setAutoFocusTriggerCancel(builder);
        session.capture(builder.build(), this.cameraCaptureCallback, this.cameraHandler);
        CaptureRequestSettings.INSTANCE.setAutoFocusTriggerIdle(builder);
    }

    protected final void setAutoFocus(CaptureRequest.Builder builder, CameraCaptureSession session) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(session, "session");
        if (isCameraClosed()) {
            return;
        }
        CaptureRequestSettings.INSTANCE.setAutoFocusTriggerStart(builder);
        session.capture(builder.build(), this.cameraCaptureCallback, this.cameraHandler);
        CaptureRequestSettings.INSTANCE.setAutoFocusTriggerIdle(builder);
    }

    protected final void createPreviewSession(TextureView previewLayer, Size previewSize) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(previewLayer, "previewLayer");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        SurfaceTexture surfaceTexture = previewLayer.getSurfaceTexture();
        if (surfaceTexture == null) {
            return;
        }
        CameraDevice cameraDevice = this.cameraDevice;
        ImageReader imageReader = this.imageReader;
        if (cameraDevice == null || imageReader == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(previewSize.getWidth(), previewSize.getHeight());
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
        Surface surface = new Surface(surfaceTexture);
        this.previewSurface = surface;
        Intrinsics.checkNotNull(surface);
        builderCreateCaptureRequest.addTarget(surface);
        cameraDevice.createCaptureSession(CollectionsKt.listOf((Object[]) new Surface[]{this.previewSurface, imageReader.getSurface()}), this.cameraPreviewStateCallback, this.cameraHandler);
        this.previewRequestBuilder = builderCreateCaptureRequest;
        updateDeviceState(CameraDeviceState.copy$default(this.cameraDeviceState, null, null, null, builderCreateCaptureRequest, null, null, null, null, null, null, null, null, 4087, null));
    }

    protected final CaptureRequest.Builder createStillPictureRequestBuilder(CameraDevice cameraDevice, ImageReader imageReader) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        Intrinsics.checkNotNullParameter(imageReader, "imageReader");
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(2);
        Intrinsics.checkNotNullExpressionValue(builderCreateCaptureRequest, "createCaptureRequest(...)");
        builderCreateCaptureRequest.addTarget(imageReader.getSurface());
        Surface surface = this.previewSurface;
        Intrinsics.checkNotNull(surface);
        builderCreateCaptureRequest.addTarget(surface);
        builderCreateCaptureRequest.setTag("imageRequest");
        CaptureRequestSettings.INSTANCE.setStillImageDefaults(builderCreateCaptureRequest);
        CaptureRequestSettings.Companion companion = CaptureRequestSettings.INSTANCE;
        CameraCharacteristics cameraCharacteristics = this.cameraCharacteristics;
        Intrinsics.checkNotNull(cameraCharacteristics);
        companion.set3Auto(builderCreateCaptureRequest, cameraCharacteristics, this.flashMode);
        CaptureRequestSettings.INSTANCE.setCropRegion(builderCreateCaptureRequest, this.cropRegion);
        configureImageOrientation(builderCreateCaptureRequest);
        if (this.settings.isFlashSupported()) {
            CaptureRequestSettings.INSTANCE.setFlash(builderCreateCaptureRequest, this.flashMode, this.capabilities.getHardwareLevel());
        }
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
        CaptureRequest.Builder builder = this.previewRequestBuilder;
        builderCreateCaptureRequest.set(key, builder != null ? (Integer) builder.get(CaptureRequest.CONTROL_AF_MODE) : null);
        return builderCreateCaptureRequest;
    }

    private final void configureImageOrientation(CaptureRequest.Builder builder) {
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        builder.set(CaptureRequest.JPEG_ORIENTATION, Integer.valueOf(CameraUtil.INSTANCE.getOrientation(this.sensorOrientation, ((Activity) context).getWindowManager().getDefaultDisplay().getRotation())));
    }

    private final boolean didPrecaptureFinish(int autoExposureState) {
        return !resultStateContains(autoExposureState, 5);
    }

    private final boolean precaptureStarted(int autoExposureState) {
        return resultStateContains(autoExposureState, 5, 4, 2);
    }

    private final boolean autoExposureConverged(int autoExposureState) {
        return resultStateContains(autoExposureState, 2);
    }

    private final boolean isLensPassiveLocked(int autoFocusState) {
        return resultStateContains(autoFocusState, 2, 6);
    }

    private final boolean isLensLocked(int autoFocusState) {
        return resultStateContains(autoFocusState, 5, 4);
    }

    /* JADX INFO: compiled from: CCCCamera2.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/cccis/framework/camera/core/camera2/CCCCamera2$CameraPreviewSurfaceListener;", "Landroid/view/TextureView$SurfaceTextureListener;", "textureView", "Landroid/view/TextureView;", "camera", "Lcom/cccis/framework/camera/core/camera2/CCCCamera2;", "activity", "Landroid/app/Activity;", "<init>", "(Lcom/cccis/framework/camera/core/camera2/CCCCamera2;Landroid/view/TextureView;Lcom/cccis/framework/camera/core/camera2/CCCCamera2;Landroid/app/Activity;)V", "onSurfaceTextureSizeChanged", "", "surface", "Landroid/graphics/SurfaceTexture;", "width", "", "height", "onSurfaceTextureUpdated", "onSurfaceTextureDestroyed", "", "onSurfaceTextureAvailable", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class CameraPreviewSurfaceListener implements TextureView.SurfaceTextureListener {
        private final Activity activity;
        private final CCCCamera2 camera;
        private final TextureView textureView;
        final /* synthetic */ CCCCamera2 this$0;

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
        }

        public CameraPreviewSurfaceListener(CCCCamera2 cCCCamera2, TextureView textureView, CCCCamera2 camera, Activity activity) {
            Intrinsics.checkNotNullParameter(textureView, "textureView");
            Intrinsics.checkNotNullParameter(camera, "camera");
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.this$0 = cCCCamera2;
            this.textureView = textureView;
            this.camera = camera;
            this.activity = activity;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            int rotation = this.activity.getWindowManager().getDefaultDisplay().getRotation();
            TextureView textureView = this.textureView;
            AutoFitTextureView autoFitTextureView = textureView instanceof AutoFitTextureView ? (AutoFitTextureView) textureView : null;
            if (autoFitTextureView != null) {
                Size previewSize = this.camera.getCameraDeviceState().getPreviewSize();
                Intrinsics.checkNotNull(previewSize);
                autoFitTextureView.configureTransform(rotation, previewSize, width, height);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            surface.release();
            this.this$0.previewLayer = null;
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            try {
                if (this.this$0.previewLayer != null) {
                    this.this$0.openCamera(width, height);
                }
            } catch (Exception e) {
                ICameraCallback iCameraCallback = this.this$0.callback;
                if (iCameraCallback != null) {
                    iCameraCallback.onCameraError(new CCCCameraException("Failed to initialize Camera Preview", e, null, 4, null));
                }
            }
        }
    }

    protected final void openCamera(int width, int height) {
        Size size = new Size(width, height);
        TextureView textureView = this.previewLayer;
        Intrinsics.checkNotNull(textureView);
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        setupCameraOutputs(size, textureView, (Activity) context);
        try {
            if (ContextCompat.checkSelfPermission(this.context, "android.permission.CAMERA") == 0) {
                CameraManager cameraManager = getCameraManager();
                String str = this.camId;
                Intrinsics.checkNotNull(str);
                cameraManager.openCamera(str, this.cameraStateCallback, this.cameraHandler);
            }
        } catch (CameraAccessException e) {
            ICameraCallback iCameraCallback = this.callback;
            if (iCameraCallback != null) {
                iCameraCallback.onCameraError(new CCCCameraException("Failed to open camera", e, null, 4, null));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0016 A[RETURN] */
    private final boolean resultStateContains(int resultState, int... stateFlags) {
        Integer numValueOf;
        for (int i : stateFlags) {
            if (resultState == i) {
                numValueOf = Integer.valueOf(i);
                if (numValueOf != null) {
                    return true;
                }
                return false;
            }
        }
        numValueOf = null;
        if (numValueOf != null) {
            return true;
        }
        return false;
    }
}
