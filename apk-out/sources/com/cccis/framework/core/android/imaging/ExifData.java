package com.cccis.framework.core.android.imaging;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: ExifData.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\bR\u0018\u0000 m2\u00020\u0001:\u0001mB!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bR%\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\"\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010\u0017R\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\u0017R\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017R\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0015\"\u0004\b6\u0010\u0017R\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0015\"\u0004\b9\u0010\u0017R\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0015\"\u0004\b<\u0010\u0017R\u001c\u0010=\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0015\"\u0004\b?\u0010\u0017R\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0015\"\u0004\bB\u0010\u0017R\u001c\u0010C\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0015\"\u0004\bE\u0010\u0017R\u001c\u0010F\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0015\"\u0004\bH\u0010\u0017R\u001c\u0010I\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0015\"\u0004\bK\u0010\u0017R\u001c\u0010L\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0015\"\u0004\bN\u0010\u0017R\u001c\u0010O\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0015\"\u0004\bQ\u0010\u0017R\u001c\u0010R\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0015\"\u0004\bT\u0010\u0017R\u001c\u0010U\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0015\"\u0004\bW\u0010\u0017R\u001c\u0010X\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0015\"\u0004\bZ\u0010\u0017R\u001c\u0010[\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0015\"\u0004\b]\u0010\u0017R\u001c\u0010^\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0015\"\u0004\b`\u0010\u0017R\u001c\u0010a\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0015\"\u0004\bc\u0010\u0017R\u001c\u0010d\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0015\"\u0004\bf\u0010\u0017R\u001c\u0010g\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0015\"\u0004\bi\u0010\u0017R\u001c\u0010j\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0015\"\u0004\bl\u0010\u0017¨\u0006n"}, d2 = {"Lcom/cccis/framework/core/android/imaging/ExifData;", "", "attributes", "", "Ljava/util/HashMap;", "", "Lcom/cccis/framework/core/android/imaging/CCCExifInterface$ExifAttribute;", "<init>", "([Ljava/util/HashMap;)V", "getAttributes", "()[Ljava/util/HashMap;", "[Ljava/util/HashMap;", "createDate", "", "getCreateDate", "()Ljava/lang/Long;", "setCreateDate", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "createDateDigitized", "getCreateDateDigitized", "()Ljava/lang/String;", "setCreateDateDigitized", "(Ljava/lang/String;)V", "createDateOriginal", "getCreateDateOriginal", "setCreateDateOriginal", "width", "", "getWidth", "()Ljava/lang/Integer;", "setWidth", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "height", "getHeight", "setHeight", "bitsPerSample", "getBitsPerSample", "setBitsPerSample", "samplesPerPixel", "getSamplesPerPixel", "setSamplesPerPixel", "xRes", "getXRes", "setXRes", "yRes", "getYRes", "setYRes", "colorSpace", "getColorSpace", "setColorSpace", "isoSpeed", "getIsoSpeed", "setIsoSpeed", "shutterSpeed", "getShutterSpeed", "setShutterSpeed", "exposureTime", "getExposureTime", "setExposureTime", "aperture", "getAperture", "setAperture", "brightness", "getBrightness", "setBrightness", "exposureComp", "getExposureComp", "setExposureComp", "subjectDist", "getSubjectDist", "setSubjectDist", "meteringMode", "getMeteringMode", "setMeteringMode", "lightSource", "getLightSource", "setLightSource", "focalLength", "getFocalLength", "setFocalLength", "expMode", "getExpMode", "setExpMode", "whiteBalance", "getWhiteBalance", "setWhiteBalance", "zoomRatio", "getZoomRatio", "setZoomRatio", "contrast", "getContrast", "setContrast", "saturation", "getSaturation", "setSaturation", "sharpness", "getSharpness", "setSharpness", "orientation", "getOrientation", "setOrientation", "resolutionUnit", "getResolutionUnit", "setResolutionUnit", "compression", "getCompression", "setCompression", "Factory", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExifData {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String aperture;
    private final HashMap<String, CCCExifInterface.ExifAttribute>[] attributes;
    private String bitsPerSample;
    private String brightness;
    private String colorSpace;
    private String compression;
    private String contrast;
    private Long createDate;
    private String createDateDigitized;
    private String createDateOriginal;
    private String expMode;
    private String exposureComp;
    private String exposureTime;
    private String focalLength;
    private Integer height;
    private String isoSpeed;
    private String lightSource;
    private String meteringMode;
    private String orientation;
    private String resolutionUnit;
    private String samplesPerPixel;
    private String saturation;
    private String sharpness;
    private String shutterSpeed;
    private String subjectDist;
    private String whiteBalance;
    private Integer width;
    private String xRes;
    private String yRes;
    private String zoomRatio;

    public ExifData(HashMap<String, CCCExifInterface.ExifAttribute>[] attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.attributes = attributes;
    }

    public final HashMap<String, CCCExifInterface.ExifAttribute>[] getAttributes() {
        return this.attributes;
    }

    public final Long getCreateDate() {
        return this.createDate;
    }

    public final void setCreateDate(Long l) {
        this.createDate = l;
    }

    public final String getCreateDateDigitized() {
        return this.createDateDigitized;
    }

    public final void setCreateDateDigitized(String str) {
        this.createDateDigitized = str;
    }

    public final String getCreateDateOriginal() {
        return this.createDateOriginal;
    }

    public final void setCreateDateOriginal(String str) {
        this.createDateOriginal = str;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final String getBitsPerSample() {
        return this.bitsPerSample;
    }

    public final void setBitsPerSample(String str) {
        this.bitsPerSample = str;
    }

    public final String getSamplesPerPixel() {
        return this.samplesPerPixel;
    }

    public final void setSamplesPerPixel(String str) {
        this.samplesPerPixel = str;
    }

    public final String getXRes() {
        return this.xRes;
    }

    public final void setXRes(String str) {
        this.xRes = str;
    }

    public final String getYRes() {
        return this.yRes;
    }

    public final void setYRes(String str) {
        this.yRes = str;
    }

    public final String getColorSpace() {
        return this.colorSpace;
    }

    public final void setColorSpace(String str) {
        this.colorSpace = str;
    }

    public final String getIsoSpeed() {
        return this.isoSpeed;
    }

    public final void setIsoSpeed(String str) {
        this.isoSpeed = str;
    }

    public final String getShutterSpeed() {
        return this.shutterSpeed;
    }

    public final void setShutterSpeed(String str) {
        this.shutterSpeed = str;
    }

    public final String getExposureTime() {
        return this.exposureTime;
    }

    public final void setExposureTime(String str) {
        this.exposureTime = str;
    }

    public final String getAperture() {
        return this.aperture;
    }

    public final void setAperture(String str) {
        this.aperture = str;
    }

    public final String getBrightness() {
        return this.brightness;
    }

    public final void setBrightness(String str) {
        this.brightness = str;
    }

    public final String getExposureComp() {
        return this.exposureComp;
    }

    public final void setExposureComp(String str) {
        this.exposureComp = str;
    }

    public final String getSubjectDist() {
        return this.subjectDist;
    }

    public final void setSubjectDist(String str) {
        this.subjectDist = str;
    }

    public final String getMeteringMode() {
        return this.meteringMode;
    }

    public final void setMeteringMode(String str) {
        this.meteringMode = str;
    }

    public final String getLightSource() {
        return this.lightSource;
    }

    public final void setLightSource(String str) {
        this.lightSource = str;
    }

    public final String getFocalLength() {
        return this.focalLength;
    }

    public final void setFocalLength(String str) {
        this.focalLength = str;
    }

    public final String getExpMode() {
        return this.expMode;
    }

    public final void setExpMode(String str) {
        this.expMode = str;
    }

    public final String getWhiteBalance() {
        return this.whiteBalance;
    }

    public final void setWhiteBalance(String str) {
        this.whiteBalance = str;
    }

    public final String getZoomRatio() {
        return this.zoomRatio;
    }

    public final void setZoomRatio(String str) {
        this.zoomRatio = str;
    }

    public final String getContrast() {
        return this.contrast;
    }

    public final void setContrast(String str) {
        this.contrast = str;
    }

    public final String getSaturation() {
        return this.saturation;
    }

    public final void setSaturation(String str) {
        this.saturation = str;
    }

    public final String getSharpness() {
        return this.sharpness;
    }

    public final void setSharpness(String str) {
        this.sharpness = str;
    }

    public final String getOrientation() {
        return this.orientation;
    }

    public final void setOrientation(String str) {
        this.orientation = str;
    }

    public final String getResolutionUnit() {
        return this.resolutionUnit;
    }

    public final void setResolutionUnit(String str) {
        this.resolutionUnit = str;
    }

    public final String getCompression() {
        return this.compression;
    }

    public final void setCompression(String str) {
        this.compression = str;
    }

    /* JADX INFO: renamed from: com.cccis.framework.core.android.imaging.ExifData$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExifData.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/framework/core/android/imaging/ExifData$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/framework/core/android/imaging/ExifData;", "context", "Landroid/content/Context;", "bitmapFileUri", "Landroid/net/Uri;", "bitmap", "Landroid/graphics/Bitmap;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v4, types: [T, com.cccis.framework.core.android.imaging.ExifData] */
        public final ExifData createInstance(Context context, Uri bitmapFileUri, Bitmap bitmap) throws Throwable {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bitmapFileUri, "bitmapFileUri");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            CCCExifInterface exifInterface = ExifUtil.getExifInterface(context, bitmapFileUri);
            if (exifInterface != null) {
                exifInterface.setAttribute("Orientation", "1");
                exifInterface.setAttribute("ImageWidth", null);
                exifInterface.setAttribute("ImageLength", null);
                HashMap<String, CCCExifInterface.ExifAttribute>[] allAttributes = exifInterface.getAllAttributes();
                Intrinsics.checkNotNullExpressionValue(allAttributes, "getAllAttributes(...)");
                ?? exifData = new ExifData(allAttributes);
                exifData.setWidth(Integer.valueOf(bitmap.getWidth()));
                exifData.setHeight(Integer.valueOf(bitmap.getHeight()));
                exifData.setMeteringMode(exifInterface.getAttribute("MeteringMode"));
                exifData.setCreateDate(Long.valueOf(exifInterface.getDateTime()));
                exifData.setResolutionUnit(exifInterface.getAttribute("ResolutionUnit"));
                exifData.setCompression(exifInterface.getAttribute("Compression"));
                objectRef.element = exifData;
            }
            return (ExifData) objectRef.element;
        }
    }
}
