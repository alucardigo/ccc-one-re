package com.cccis.framework.barcodeScanner.captureHandler;

import android.graphics.Bitmap;
import com.cccis.framework.barcodeScanner.VinValidator;
import com.cccis.framework.barcodeScanner.errors.VinScanValidationError;
import com.cccis.framework.barcodeScanner.errors.VinValidationErrorType;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.device.IDeviceOrientationService;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler;
import com.cccis.framework.core.common.api.Tracer;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.ml.vision.FirebaseVision;
import com.google.firebase.ml.vision.common.FirebaseVisionImage;
import com.google.firebase.ml.vision.common.FirebaseVisionImageMetadata;
import com.google.firebase.ml.vision.text.FirebaseVisionText;
import com.google.firebase.ml.vision.text.FirebaseVisionTextRecognizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OCRHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J(\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0016J\u0010\u0010$\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0002J6\u0010%\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0002J\u0012\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010+\u001a\u00020,H\u0002J\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u000f2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020.H\u0002J\u0012\u00103\u001a\u0004\u0018\u00010)2\u0006\u00104\u001a\u00020.H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/cccis/framework/barcodeScanner/captureHandler/OCRHandler;", "Lcom/cccis/framework/core/android/videoCapture/camera/IVideoCaptureHandler;", "orientationService", "Lcom/cccis/framework/core/android/device/IDeviceOrientationService;", "<init>", "(Lcom/cccis/framework/core/android/device/IDeviceOrientationService;)V", "RESULT_DELAY_SEC", "", "isProcessing", "", "textRecognizer", "Lcom/google/firebase/ml/vision/text/FirebaseVisionTextRecognizer;", "rotationIndex", "", "rotationSetLandscape", "", "rotationSetPortrait", "isRotationEnabled", "()Z", "setRotationEnabled", "(Z)V", "delegate", "Lcom/cccis/framework/barcodeScanner/captureHandler/IVideoCaptureHandlerDelegate;", "getDelegate", "()Lcom/cccis/framework/barcodeScanner/captureHandler/IVideoCaptureHandlerDelegate;", "setDelegate", "(Lcom/cccis/framework/barcodeScanner/captureHandler/IVideoCaptureHandlerDelegate;)V", "reset", "", "end", "onFrameReady", "videoBuffer", "", "width", "height", "frameCount", "getOcrOrientation", "ocrVideoFrameAsync", "orientation", "result", "Lcom/cccis/framework/barcodeScanner/captureHandler/AsyncResult;", "Lcom/cccis/framework/barcodeScanner/captureHandler/VinValidationResult;", "extractVin", "visionText", "Lcom/google/firebase/ml/vision/text/FirebaseVisionText;", "getPotentialVins", "", "minimumVinPattern", "Ljava/util/regex/Pattern;", "checkMinimumVinPattern", "vin", "correctFailedCheckDigitVin", "failedVin", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OCRHandler implements IVideoCaptureHandler {
    private final long RESULT_DELAY_SEC;
    private IVideoCaptureHandlerDelegate delegate;
    private boolean isProcessing;
    private boolean isRotationEnabled;
    private final Pattern minimumVinPattern;
    private final IDeviceOrientationService orientationService;
    private int rotationIndex;
    private final List<Integer> rotationSetLandscape;
    private final List<Integer> rotationSetPortrait;
    private final FirebaseVisionTextRecognizer textRecognizer;

    /* JADX INFO: compiled from: OCRHandler.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VinValidationErrorType.values().length];
            try {
                iArr[VinValidationErrorType.CheckDigitFailed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OCRHandler(IDeviceOrientationService orientationService) {
        Intrinsics.checkNotNullParameter(orientationService, "orientationService");
        this.orientationService = orientationService;
        this.RESULT_DELAY_SEC = 2L;
        FirebaseVisionTextRecognizer onDeviceTextRecognizer = FirebaseVision.getInstance().getOnDeviceTextRecognizer();
        Intrinsics.checkNotNullExpressionValue(onDeviceTextRecognizer, "getOnDeviceTextRecognizer(...)");
        this.textRecognizer = onDeviceTextRecognizer;
        this.rotationSetLandscape = CollectionsKt.listOf((Object[]) new Integer[]{0, 2});
        this.rotationSetPortrait = CollectionsKt.listOf((Object[]) new Integer[]{1, 3});
        Pattern patternCompile = Pattern.compile("^.*(?=.{17,25})(?=.*\\d{3})(?=.*[A-Z]).*$");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        this.minimumVinPattern = patternCompile;
    }

    /* JADX INFO: renamed from: isRotationEnabled, reason: from getter */
    public final boolean getIsRotationEnabled() {
        return this.isRotationEnabled;
    }

    public final void setRotationEnabled(boolean z) {
        this.isRotationEnabled = z;
    }

    public final IVideoCaptureHandlerDelegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(IVideoCaptureHandlerDelegate iVideoCaptureHandlerDelegate) {
        this.delegate = iVideoCaptureHandlerDelegate;
    }

    @Override // com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler
    public void reset() {
        this.isProcessing = false;
        this.rotationIndex = 0;
        this.orientationService.beginListening();
    }

    @Override // com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler
    public void end() {
        this.orientationService.endListening();
    }

    @Override // com.cccis.framework.core.android.videoCapture.camera.IVideoCaptureHandler
    public void onFrameReady(final byte[] videoBuffer, final int width, final int height, int frameCount) {
        Intrinsics.checkNotNullParameter(videoBuffer, "videoBuffer");
        if (this.isProcessing) {
            return;
        }
        this.isProcessing = true;
        ocrVideoFrameAsync(videoBuffer, width, height, getOcrOrientation(frameCount), new AsyncResult<>(new Function1() { // from class: com.cccis.framework.barcodeScanner.captureHandler.OCRHandler$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OCRHandler.onFrameReady$lambda$0(this.f$0, videoBuffer, width, height, (VinValidationResult) obj);
            }
        }, new Function1() { // from class: com.cccis.framework.barcodeScanner.captureHandler.OCRHandler$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OCRHandler.onFrameReady$lambda$1(this.f$0, (Throwable) obj);
            }
        }));
    }

    static final Unit onFrameReady$lambda$0(final OCRHandler oCRHandler, byte[] bArr, int i, int i2, final VinValidationResult it) throws Throwable {
        Intrinsics.checkNotNullParameter(it, "it");
        oCRHandler.isProcessing = false;
        final Bitmap bitmapConvertYUVPixelsToBitmap = ImageUtil.convertYUVPixelsToBitmap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(bitmapConvertYUVPixelsToBitmap, "convertYUVPixelsToBitmap(...)");
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.framework.barcodeScanner.captureHandler.OCRHandler$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                OCRHandler.onFrameReady$lambda$0$0(this.f$0, it, bitmapConvertYUVPixelsToBitmap);
            }
        }, oCRHandler.RESULT_DELAY_SEC);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFrameReady$lambda$0$0(OCRHandler oCRHandler, VinValidationResult vinValidationResult, Bitmap bitmap) {
        IVideoCaptureHandlerDelegate iVideoCaptureHandlerDelegate = oCRHandler.delegate;
        if (iVideoCaptureHandlerDelegate != null) {
            iVideoCaptureHandlerDelegate.onDataCaptured(new OCRResult(vinValidationResult.getVin(), bitmap), DataCaptureSource.OCR, vinValidationResult.getDidCorrectOCR());
        }
    }

    static final Unit onFrameReady$lambda$1(OCRHandler oCRHandler, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        oCRHandler.isProcessing = false;
        return Unit.INSTANCE;
    }

    private final int getOcrOrientation(int frameCount) {
        if (!this.isRotationEnabled) {
            return 0;
        }
        int i = frameCount % 2 != 0 ? 1 : 0;
        this.rotationIndex = i;
        return this.orientationService.getDeviceOrientation().isPortrait() ? this.rotationSetPortrait.get(this.rotationIndex).intValue() : this.rotationSetLandscape.get(i).intValue();
    }

    private final void ocrVideoFrameAsync(byte[] videoBuffer, int width, int height, int orientation, final AsyncResult<VinValidationResult> result) {
        FirebaseVisionImageMetadata firebaseVisionImageMetadataBuild = new FirebaseVisionImageMetadata.Builder().setWidth(width).setHeight(height).setRotation(orientation).setFormat(17).build();
        Intrinsics.checkNotNullExpressionValue(firebaseVisionImageMetadataBuild, "build(...)");
        FirebaseVisionImage firebaseVisionImageFromByteArray = FirebaseVisionImage.fromByteArray(videoBuffer, firebaseVisionImageMetadataBuild);
        Intrinsics.checkNotNullExpressionValue(firebaseVisionImageFromByteArray, "fromByteArray(...)");
        Task<FirebaseVisionText> taskProcessImage = this.textRecognizer.processImage(firebaseVisionImageFromByteArray);
        final Function1 function1 = new Function1() { // from class: com.cccis.framework.barcodeScanner.captureHandler.OCRHandler$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OCRHandler.ocrVideoFrameAsync$lambda$0(this.f$0, result, (FirebaseVisionText) obj);
            }
        };
        taskProcessImage.addOnSuccessListener(new OnSuccessListener() { // from class: com.cccis.framework.barcodeScanner.captureHandler.OCRHandler$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.cccis.framework.barcodeScanner.captureHandler.OCRHandler$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                OCRHandler.ocrVideoFrameAsync$lambda$2(this.f$0, result, exc);
            }
        });
    }

    static final Unit ocrVideoFrameAsync$lambda$0(OCRHandler oCRHandler, AsyncResult asyncResult, FirebaseVisionText firebaseVisionText) {
        oCRHandler.isProcessing = false;
        Intrinsics.checkNotNull(firebaseVisionText);
        VinValidationResult vinValidationResultExtractVin = oCRHandler.extractVin(firebaseVisionText);
        if (vinValidationResultExtractVin != null) {
            asyncResult.getOnSuccess().invoke(vinValidationResultExtractVin);
        } else {
            asyncResult.getOnError().invoke(OCRHandlerKt.getDefaultOCRError());
        }
        return Unit.INSTANCE;
    }

    static final void ocrVideoFrameAsync$lambda$2(OCRHandler oCRHandler, AsyncResult asyncResult, Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        oCRHandler.isProcessing = false;
        asyncResult.getOnError().invoke(it);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v16, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v9, types: [T, java.lang.String] */
    private final VinValidationResult extractVin(FirebaseVisionText visionText) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            for (?? r3 : CollectionsKt.take(getPotentialVins(visionText), 3)) {
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = r3;
                int length = ((String) objectRef2.element).length();
                if (length > 17) {
                    ?? Substring = ((String) objectRef2.element).substring(length - 17, length);
                    Intrinsics.checkNotNullExpressionValue(Substring, "substring(...)");
                    objectRef2.element = Substring;
                }
                objectRef2.element = StringsKt.replace$default(StringsKt.replace$default((String) objectRef2.element, "O", "0", false, 4, (Object) null), "I", "1", false, 4, (Object) null);
                String str = (String) objectRef2.element;
                StringBuilder sb = new StringBuilder();
                int length2 = str.length();
                for (int i = 0; i < length2; i++) {
                    char cCharAt = str.charAt(i);
                    if (StringsKt.contains$default((CharSequence) "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ", cCharAt, false, 2, (Object) null)) {
                        sb.append(cCharAt);
                    }
                }
                objectRef2.element = sb.toString();
                VinValidator.INSTANCE.validate((String) objectRef2.element, (String) objectRef2.element, new Function1() { // from class: com.cccis.framework.barcodeScanner.captureHandler.OCRHandler$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OCRHandler.extractVin$lambda$1(objectRef, objectRef2, (String) obj);
                    }
                }, new Function1() { // from class: com.cccis.framework.barcodeScanner.captureHandler.OCRHandler$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OCRHandler.extractVin$lambda$2(objectRef, this, (Throwable) obj);
                    }
                });
                if (objectRef.element != 0) {
                    break;
                }
            }
        } catch (Exception e) {
            Tracer.traceError(e, "Error while extracting Vin from OCR result", new Object[0]);
        }
        return (VinValidationResult) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.cccis.framework.barcodeScanner.captureHandler.VinValidationResult] */
    static final Unit extractVin$lambda$1(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        objectRef.element = new VinValidationResult((String) objectRef2.element, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.cccis.framework.barcodeScanner.captureHandler.VinValidationResult] */
    static final Unit extractVin$lambda$2(Ref.ObjectRef objectRef, OCRHandler oCRHandler, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VinScanValidationError vinScanValidationError = (VinScanValidationError) it;
        if (WhenMappings.$EnumSwitchMapping$0[vinScanValidationError.getErrorType().ordinal()] == 1) {
            objectRef.element = oCRHandler.correctFailedCheckDigitVin(vinScanValidationError.getVin());
        }
        return Unit.INSTANCE;
    }

    private final List<String> getPotentialVins(FirebaseVisionText visionText) {
        ArrayList arrayList = new ArrayList();
        Iterator<FirebaseVisionText.TextBlock> it = visionText.getTextBlocks().iterator();
        while (it.hasNext()) {
            Iterator<FirebaseVisionText.Line> it2 = it.next().getLines().iterator();
            while (it2.hasNext()) {
                for (FirebaseVisionText.Element element : it2.next().getElements()) {
                    String text = element.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (checkMinimumVinPattern(text)) {
                        arrayList.add(element.getText());
                    }
                }
            }
        }
        return arrayList;
    }

    private final boolean checkMinimumVinPattern(String vin) {
        return this.minimumVinPattern.matcher(vin).matches();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final VinValidationResult correctFailedCheckDigitVin(String failedVin) {
        String strSubstring = failedVin.substring(0, 12);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = failedVin.substring(12);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strReplace$default = StringsKt.replace$default(strSubstring2, "S", "5", false, 4, (Object) null);
        String strReplace$default2 = StringsKt.replace$default(strSubstring, "5", "S", false, 4, (Object) null);
        String strReplace$default3 = StringsKt.replace$default(strSubstring, "S", "5", false, 4, (Object) null);
        String str = strSubstring;
        String str2 = "";
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            String strValueOf = "S";
            if (Intrinsics.areEqual(String.valueOf(cCharAt), "S")) {
                strValueOf = "5";
            } else if (!Intrinsics.areEqual(String.valueOf(cCharAt), "5")) {
                strValueOf = String.valueOf(cCharAt);
            }
            str2 = ((Object) str2) + strValueOf;
        }
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{strSubstring + strReplace$default, strReplace$default2 + strReplace$default, strReplace$default3 + strReplace$default, ((Object) str2) + strReplace$default});
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (final String str3 : listListOf) {
            VinValidator.INSTANCE.validate(str3, str3, new Function1() { // from class: com.cccis.framework.barcodeScanner.captureHandler.OCRHandler$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OCRHandler.correctFailedCheckDigitVin$lambda$1(objectRef, str3, (String) obj);
                }
            }, new Function1() { // from class: com.cccis.framework.barcodeScanner.captureHandler.OCRHandler$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OCRHandler.correctFailedCheckDigitVin$lambda$2((Throwable) obj);
                }
            });
            if (objectRef.element != 0) {
                break;
            }
        }
        return (VinValidationResult) objectRef.element;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.cccis.framework.barcodeScanner.captureHandler.VinValidationResult] */
    static final Unit correctFailedCheckDigitVin$lambda$1(Ref.ObjectRef objectRef, String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        objectRef.element = new VinValidationResult(str, true);
        return Unit.INSTANCE;
    }

    static final Unit correctFailedCheckDigitVin$lambda$2(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
