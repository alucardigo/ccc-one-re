package com.cccis.cccone.views.workFile.photoCapture;

import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoCaptureAnalytics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00132\u00020\u0001:\u0006\u000e\u000f\u0010\u0011\u0012\u0013B\u001f\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\t¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0001\u0005\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel;", "", "type", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "isPrimary", "", "<init>", "(Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;Ljava/lang/Boolean;)V", "analyticsCaptureMethod", "", "getAnalyticsCaptureMethod$annotations", "()V", "getAnalyticsCaptureMethod", "()Ljava/lang/String;", "Camera", "Library", "VinScan", "Placeholder", "PlaceholderLabelMethod", "Companion", "Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel$Camera;", "Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel$Library;", "Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel$Placeholder;", "Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel$PlaceholderLabelMethod;", "Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel$VinScan;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CaptureMethodLabel {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String analyticsCaptureMethod;

    public /* synthetic */ CaptureMethodLabel(AttachmentClassificationType attachmentClassificationType, Boolean bool, DefaultConstructorMarker defaultConstructorMarker) {
        this(attachmentClassificationType, bool);
    }

    public static /* synthetic */ void getAnalyticsCaptureMethod$annotations() {
    }

    private CaptureMethodLabel(AttachmentClassificationType attachmentClassificationType, Boolean bool) {
        String analyticsLabel;
        if (this instanceof Library) {
            analyticsLabel = "library";
        } else if (this instanceof VinScan) {
            analyticsLabel = "vin_scan";
        } else if (this instanceof Camera) {
            analyticsLabel = "camera";
        } else if (this instanceof Placeholder) {
            analyticsLabel = "placeholder";
        } else {
            if (!(this instanceof PlaceholderLabelMethod)) {
                throw new NoWhenBranchMatchedException();
            }
            analyticsLabel = new PlaceholderLabel(attachmentClassificationType, bool).getAnalyticsLabel();
        }
        this.analyticsCaptureMethod = analyticsLabel;
    }

    public /* synthetic */ CaptureMethodLabel(AttachmentClassificationType attachmentClassificationType, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AttachmentClassificationType.Undefined : attachmentClassificationType, (i & 2) != 0 ? null : bool, null);
    }

    /* JADX INFO: compiled from: PhotoCaptureAnalytics.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel$Camera;", "Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Camera extends CaptureMethodLabel {
        public static final int $stable = 0;
        public static final Camera INSTANCE = new Camera();

        /* JADX WARN: Multi-variable type inference failed */
        private Camera() {
            super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: PhotoCaptureAnalytics.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel$Library;", "Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Library extends CaptureMethodLabel {
        public static final int $stable = 0;
        public static final Library INSTANCE = new Library();

        /* JADX WARN: Multi-variable type inference failed */
        private Library() {
            super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: PhotoCaptureAnalytics.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel$VinScan;", "Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class VinScan extends CaptureMethodLabel {
        public static final int $stable = 0;
        public static final VinScan INSTANCE = new VinScan();

        /* JADX WARN: Multi-variable type inference failed */
        private VinScan() {
            super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: PhotoCaptureAnalytics.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel$Placeholder;", "Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Placeholder extends CaptureMethodLabel {
        public static final int $stable = 0;
        public static final Placeholder INSTANCE = new Placeholder();

        /* JADX WARN: Multi-variable type inference failed */
        private Placeholder() {
            super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: PhotoCaptureAnalytics.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel$PlaceholderLabelMethod;", "Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel;", "type", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "isPrimary", "", "<init>", "(Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;Ljava/lang/Boolean;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PlaceholderLabelMethod extends CaptureMethodLabel {
        public static final int $stable = 0;

        /* JADX WARN: Multi-variable type inference failed */
        public PlaceholderLabelMethod() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PlaceholderLabelMethod(AttachmentClassificationType type, Boolean bool) {
            super(type, bool, null);
            Intrinsics.checkNotNullParameter(type, "type");
        }

        public /* synthetic */ PlaceholderLabelMethod(AttachmentClassificationType attachmentClassificationType, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? AttachmentClassificationType.Undefined : attachmentClassificationType, (i & 2) != 0 ? null : bool);
        }
    }

    public final String getAnalyticsCaptureMethod() {
        return this.analyticsCaptureMethod;
    }

    /* JADX INFO: compiled from: PhotoCaptureAnalytics.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/workFile/photoCapture/CaptureMethodLabel;", "origin", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContextOrigin;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: PhotoCaptureAnalytics.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WorkfilePhotoCaptureContextOrigin.values().length];
                try {
                    iArr[WorkfilePhotoCaptureContextOrigin.FastPhoto360.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WorkfilePhotoCaptureContextOrigin.PhotosTabPlaceHolder.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WorkfilePhotoCaptureContextOrigin.PhotoCard.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ CaptureMethodLabel create$default(Companion companion, WorkfilePhotoCaptureContextOrigin workfilePhotoCaptureContextOrigin, int i, Object obj) {
            if ((i & 1) != 0) {
                workfilePhotoCaptureContextOrigin = null;
            }
            return companion.create(workfilePhotoCaptureContextOrigin);
        }

        public final CaptureMethodLabel create(WorkfilePhotoCaptureContextOrigin origin) {
            int i = origin == null ? -1 : WhenMappings.$EnumSwitchMapping$0[origin.ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                return Placeholder.INSTANCE;
            }
            return Camera.INSTANCE;
        }
    }
}
