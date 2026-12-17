package com.cccis.cccone.services.attachment;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.webkit.internal.AssetHelper;
import com.cccis.cccone.app.tasks.BackgroundTaskServiceConnection;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.p002domainobjects.AttachmentBatchAddHeadersResponse;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.AttachmentDeleteRequest;
import com.cccis.cccone.p002domainobjects.AttachmentHeader;
import com.cccis.cccone.p002domainobjects.AttachmentRequests;
import com.cccis.cccone.p002domainobjects.AttachmentUploadRequest;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.services.attachment.tasks.AttachmentImportBackgroundTask;
import com.cccis.cccone.services.attachment.tasks.AttachmentImportBackgroundTaskProcessor;
import com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTask;
import com.cccis.cccone.services.attachment.tasks.AttachmentUpsertBackgroundTask;
import com.cccis.core.android.tasks.BackgroundTaskPriority;
import com.cccis.core.android.tasks.IBackgroundTaskService;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.android.imaging.ExifData;
import com.cccis.framework.core.android.imaging.ExifData_UtilKt;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.BitmapCache;
import com.cccis.framework.core.common.caching.SecureBitmapCache;
import com.cccis.framework.core.common.constants.Ints;
import com.cccis.framework.core.common.exceptions.AttachmentNotFoundException;
import com.cccis.framework.core.common.exceptions.CCCAttachmentUploadException;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.cccis.framework.core.common.objectmodel.Function;
import com.cccis.framework.core.common.objectmodel.Size;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import external.sdk.pendo.io.mozilla.javascript.Token;
import io.ktor.http.ContentType;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.json.JSONArray;

/* JADX INFO: compiled from: AttachmentServiceImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 f2\u00020\u0001:\u0001fBC\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001cH\u0016J \u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0096@¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020(2\u0006\u0010$\u001a\u00020%H\u0096@¢\u0006\u0002\u0010)J\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010-\u001a\u00020.H\u0096@¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020(2\u0006\u00101\u001a\u00020%H\u0096@¢\u0006\u0002\u0010)J\u0016\u00102\u001a\u0002032\u0006\u0010-\u001a\u000204H\u0096@¢\u0006\u0002\u00105J \u00106\u001a\u00020(2\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u000108H\u0096@¢\u0006\u0002\u0010:J&\u0010;\u001a\u00020(2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u0002082\u0006\u0010?\u001a\u00020%H\u0096@¢\u0006\u0002\u0010@J\b\u0010A\u001a\u00020(H\u0016J(\u0010B\u001a\u00020\u001e2\u0006\u0010C\u001a\u00020D2\u0006\u00107\u001a\u0002082\u0006\u0010E\u001a\u0002082\u0006\u0010F\u001a\u000203H\u0002J&\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0H2\u0006\u0010F\u001a\u0002032\u0006\u00107\u001a\u000208H\u0082@¢\u0006\u0002\u0010IJ\u001e\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0H2\u0006\u00107\u001a\u000208H\u0096@¢\u0006\u0002\u0010KJ\u0018\u0010L\u001a\u0004\u0018\u00010M2\u0006\u00107\u001a\u000208H\u0096@¢\u0006\u0002\u0010KJ\u0018\u0010N\u001a\u0002032\u0006\u00107\u001a\u0002082\u0006\u0010F\u001a\u000203H\u0016J\u001e\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0H2\u0006\u00107\u001a\u000208H\u0096@¢\u0006\u0002\u0010KJ6\u0010P\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00107\u001a\u0002082\u0006\u0010F\u001a\u0002032\u0006\u0010Q\u001a\u0002032\u0006\u0010R\u001a\u000203H\u0096@¢\u0006\u0002\u0010SJ.\u0010P\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00107\u001a\u0002082\u0006\u0010F\u001a\u0002032\u0006\u0010R\u001a\u000203H\u0096@¢\u0006\u0002\u0010TJ$\u0010U\u001a\u0004\u0018\u00010\u001e2\u0006\u00107\u001a\u0002082\u0006\u0010F\u001a\u0002032\b\u0010V\u001a\u0004\u0018\u00010WH\u0016J2\u0010U\u001a\u0004\u0018\u00010\u001e2\u0006\u00107\u001a\u0002082\u0006\u0010F\u001a\u0002032\f\u0010X\u001a\b\u0012\u0004\u0012\u0002080Y2\b\u0010V\u001a\u0004\u0018\u00010WH\u0016J:\u0010Z\u001a\u0004\u0018\u00010[2\u0006\u0010\\\u001a\u00020M2\u0006\u00107\u001a\u0002082\u0006\u0010F\u001a\u0002032\u0006\u0010R\u001a\u0002032\b\u0010]\u001a\u0004\u0018\u00010^H\u0096@¢\u0006\u0002\u0010_J.\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020M2\u0006\u00107\u001a\u0002082\u0006\u0010F\u001a\u0002032\u0006\u0010R\u001a\u000203H\u0096@¢\u0006\u0002\u0010`J\u001a\u0010a\u001a\u0004\u0018\u00010M2\u0006\u00107\u001a\u0002082\u0006\u0010F\u001a\u000203H\u0016J\u0018\u0010b\u001a\u0002082\u0006\u00107\u001a\u0002082\u0006\u0010F\u001a\u000203H\u0002J\u0010\u0010c\u001a\u00020d2\u0006\u00101\u001a\u00020eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018¨\u0006g"}, d2 = {"Lcom/cccis/cccone/services/attachment/AttachmentServiceImpl;", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "attachmentRestApi", "Lcom/cccis/cccone/services/attachment/AttachmentRestApi;", "attachmentUploadRestApi", "Lcom/cccis/cccone/services/attachment/AttachmentUploadRestApi;", "backgroundTaskServiceConnection", "Lcom/cccis/cccone/app/tasks/BackgroundTaskServiceConnection;", "bitmapCache", "Lcom/cccis/framework/core/common/caching/BitmapCache;", "secureBitmapCache", "Lcom/cccis/framework/core/common/caching/SecureBitmapCache;", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "context", "Landroid/content/Context;", "<init>", "(Lcom/cccis/cccone/services/attachment/AttachmentRestApi;Lcom/cccis/cccone/services/attachment/AttachmentUploadRestApi;Lcom/cccis/cccone/app/tasks/BackgroundTaskServiceConnection;Lcom/cccis/framework/core/common/caching/BitmapCache;Lcom/cccis/framework/core/common/caching/SecureBitmapCache;Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;Landroid/content/Context;)V", "defaultScope", "Lkotlinx/coroutines/CoroutineScope;", "uiScope", "disconnectedBackgroundTaskService", "Lcom/cccis/core/android/tasks/IBackgroundTaskService;", "getDisconnectedBackgroundTaskService", "()Lcom/cccis/core/android/tasks/IBackgroundTaskService;", "backgroundTaskService", "getBackgroundTaskService", "getCachedCompressedBitmapSize", "", "bitmap", "Landroid/graphics/Bitmap;", "compressFormat", "Landroid/graphics/Bitmap$CompressFormat;", "quality", "addAttachmentAsync", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workFileAttachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queueAttachmentAsync", "", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importPhotosAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/AttachmentBatchAddHeadersResponse;", "request", "Lcom/cccis/cccone/domainobjects/AttachmentRequests;", "(Lcom/cccis/cccone/domainobjects/AttachmentRequests;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importPhotoAsync", "attachment", "uploadAttachmentAsync", "", "Lcom/cccis/cccone/domainobjects/AttachmentUploadRequest;", "(Lcom/cccis/cccone/domainobjects/AttachmentUploadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePhotoAsync", "guid", "", "primaryAttachmentId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retakePhotoAsync", "workFileID", "", "attachmentID", "existingAttachment", "(JLjava/lang/String;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearInMemoryBitmapCache", "onBitmapDownloaded", "response", "Lokhttp3/ResponseBody;", "cacheKey", "isThumbnail", "executeImageDownloadAsync", "Lkotlinx/coroutines/Deferred;", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadThumbnailBitmapAsync", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadPDFDocument", "", "removeCachedBitmap", "downloadBitmapAsync", "cacheBitmapAsync", "useDiskCache", "isPrivate", "(Landroid/graphics/Bitmap;Ljava/lang/String;ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Landroid/graphics/Bitmap;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedBitmap", "targetSize", "Lcom/cccis/framework/core/common/objectmodel/Size;", "cacheKeyBuilder", "Lcom/cccis/framework/core/common/objectmodel/Function;", "cacheJpegImageBufferAsync", "Ljava/io/File;", "imageBuffer", "exifData", "Lcom/cccis/framework/core/android/imaging/ExifData;", "([BLjava/lang/String;ZZLcom/cccis/framework/core/android/imaging/ExifData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "([BLjava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedJpegImageBuffer", "getCacheKey", "getAttachmentUploadPriority", "Lcom/cccis/core/android/tasks/BackgroundTaskPriority;", "Lcom/cccis/cccone/domainobjects/AttachmentHeader;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttachmentServiceImpl implements AttachmentService {
    private static final String IMPORT_EMPTY_PHOTO_SET_ERROR_MESSAGE = "Attempt to import an empty set of Attachment Headers.  Check client error logs for more details.";
    private final AttachmentRestApi attachmentRestApi;
    private final AttachmentUploadRestApi attachmentUploadRestApi;
    private final AuthenticationResponseProvider authenticationResponseProvider;
    private IBackgroundTaskService backgroundTaskService;
    private final BackgroundTaskServiceConnection backgroundTaskServiceConnection;
    private final BitmapCache bitmapCache;
    private final Context context;
    private final CoroutineScope defaultScope;
    private final SecureBitmapCache secureBitmapCache;
    private final CoroutineScope uiScope;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AttachmentServiceImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AttachmentClassificationType.values().length];
            try {
                iArr[AttachmentClassificationType.Front.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AttachmentClassificationType.LeftFender.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AttachmentClassificationType.RightFender.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AttachmentClassificationType.LeftSide.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AttachmentClassificationType.RightSide.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AttachmentClassificationType.LeftQuarterPanel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AttachmentClassificationType.RightQuarterPanel.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AttachmentClassificationType.Rear.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AttachmentClassificationType.VinNumber.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AttachmentClassificationType.Odometer.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AttachmentClassificationType.RightFront.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AttachmentClassificationType.RightRear.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[AttachmentClassificationType.LeftFront.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[AttachmentClassificationType.LeftRear.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[AttachmentClassificationType.DamageLeft.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[AttachmentClassificationType.DamageRight.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[AttachmentClassificationType.DamageCenter.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.attachment.AttachmentServiceImpl$addAttachmentAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: AttachmentServiceImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.attachment.AttachmentServiceImpl", f = "AttachmentServiceImpl.kt", i = {0, 0}, l = {84}, m = "addAttachmentAsync", n = {"workFileAttachment", "bitmap"}, nl = {Token.DEBUGGER}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AttachmentServiceImpl.this.addAttachmentAsync(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.attachment.AttachmentServiceImpl$retakePhotoAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachmentServiceImpl.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.attachment.AttachmentServiceImpl", f = "AttachmentServiceImpl.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {247, 260}, m = "retakePhotoAsync", n = {"attachmentID", "existingAttachment", "oldGuid", "workFileID", "attachmentID", "existingAttachment", "oldGuid", "workfileAttachment", "workFileID"}, nl = {255, 261}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0"}, v = 2)
    static final class C09671 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C09671(Continuation<? super C09671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AttachmentServiceImpl.this.retakePhotoAsync(0L, null, null, this);
        }
    }

    @Inject
    public AttachmentServiceImpl(AttachmentRestApi attachmentRestApi, AttachmentUploadRestApi attachmentUploadRestApi, BackgroundTaskServiceConnection backgroundTaskServiceConnection, BitmapCache bitmapCache, SecureBitmapCache secureBitmapCache, AuthenticationResponseProvider authenticationResponseProvider, @ForApplication Context context) {
        Intrinsics.checkNotNullParameter(attachmentRestApi, "attachmentRestApi");
        Intrinsics.checkNotNullParameter(attachmentUploadRestApi, "attachmentUploadRestApi");
        Intrinsics.checkNotNullParameter(backgroundTaskServiceConnection, "backgroundTaskServiceConnection");
        Intrinsics.checkNotNullParameter(bitmapCache, "bitmapCache");
        Intrinsics.checkNotNullParameter(secureBitmapCache, "secureBitmapCache");
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "authenticationResponseProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        this.attachmentRestApi = attachmentRestApi;
        this.attachmentUploadRestApi = attachmentUploadRestApi;
        this.backgroundTaskServiceConnection = backgroundTaskServiceConnection;
        this.bitmapCache = bitmapCache;
        this.secureBitmapCache = secureBitmapCache;
        this.authenticationResponseProvider = authenticationResponseProvider;
        this.context = context;
        this.defaultScope = CoroutineApplicationScope.INSTANCE.getDefaultThreadScope();
        this.uiScope = CoroutineApplicationScope.INSTANCE.getUiThreadScope();
    }

    private final IBackgroundTaskService getDisconnectedBackgroundTaskService() {
        IBackgroundTaskService disconnectedService = this.backgroundTaskServiceConnection.getDisconnectedService();
        Intrinsics.checkNotNullExpressionValue(disconnectedService, "getDisconnectedService(...)");
        return disconnectedService;
    }

    private final IBackgroundTaskService getBackgroundTaskService() {
        if (this.backgroundTaskService == null) {
            this.backgroundTaskService = this.backgroundTaskServiceConnection.getService();
        }
        return this.backgroundTaskService;
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public int getCachedCompressedBitmapSize(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int quality) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(compressFormat, "compressFormat");
        byte[] bArrCompressToByteArray = ImageUtil.compressToByteArray(bitmap, compressFormat, quality);
        Intrinsics.checkNotNullExpressionValue(bArrCompressToByteArray, "compressToByteArray(...)");
        return bArrCompressToByteArray.length;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.attachment.AttachmentServiceImpl$addAttachmentAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: AttachmentServiceImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/WorkFile;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.attachment.AttachmentServiceImpl$addAttachmentAsync$2", f = "AttachmentServiceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {132}, m = "invokeSuspend", n = {"$this$withContext", "bitmapTemp", "MIME_TYPE", "FILE_NAME", "validatedBitmap", "bitmapThumbnail", ContentType.Image.TYPE, "imageThumbnail"}, nl = {144}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkFile>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ WorkFileAttachment $workFileAttachment;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        final /* synthetic */ AttachmentServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Bitmap bitmap, WorkFileAttachment workFileAttachment, AttachmentServiceImpl attachmentServiceImpl, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.$workFileAttachment = workFileAttachment;
            this.this$0 = attachmentServiceImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$bitmap, this.$workFileAttachment, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkFile> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCAttachmentUploadException {
            RequestBody requestBodyCreate;
            Object objInsertAttachmentAsync;
            MultipartBody.Part part;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap cachedBitmap = this.$bitmap;
                if (cachedBitmap == null && this.$workFileAttachment.isImageBufferDirty) {
                    AttachmentServiceImpl attachmentServiceImpl = this.this$0;
                    String guid = this.$workFileAttachment.guid;
                    Intrinsics.checkNotNullExpressionValue(guid, "guid");
                    cachedBitmap = attachmentServiceImpl.getCachedBitmap(guid, false, null);
                }
                Object objRequireNotNull = ContractUtils.requireNotNull(cachedBitmap, "cachedBitmap is null");
                Intrinsics.checkNotNullExpressionValue(objRequireNotNull, "requireNotNull(...)");
                Bitmap bitmap = (Bitmap) objRequireNotNull;
                AttachmentServiceImpl attachmentServiceImpl2 = this.this$0;
                String guid2 = this.$workFileAttachment.guid;
                Intrinsics.checkNotNullExpressionValue(guid2, "guid");
                Object objRequireNotNull2 = ContractUtils.requireNotNull(attachmentServiceImpl2.getCachedBitmap(guid2, true, null), "null cached bitmap for guid: " + this.$workFileAttachment.guid);
                Intrinsics.checkNotNullExpressionValue(objRequireNotNull2, "requireNotNull(...)");
                Bitmap bitmap2 = (Bitmap) objRequireNotNull2;
                Tracer.traceDebugC("Add_Attachment", "Original full bitmap size = " + bitmap.getByteCount(), new Object[0]);
                Tracer.traceDebugC("Add_Attachment", "Original thumbnail bitmap size = " + bitmap2.getByteCount(), new Object[0]);
                if (!this.$workFileAttachment.isImageBufferDirty) {
                    throw new IllegalStateException("can't add attachment because image buffer is not dirty".toString());
                }
                MultipartBody.Part.Companion companion = MultipartBody.Part.INSTANCE;
                RequestBody.Companion companion2 = RequestBody.INSTANCE;
                MediaType mediaType = MediaType.INSTANCE.parse(AttachmentImportBackgroundTaskProcessor.MIME_TYPE);
                byte[] bArrCompressToByteArray = ImageUtil.compressToByteArray(bitmap, Bitmap.CompressFormat.JPEG, 100, 60, Ints.MAX_PHOTO_ATTACHMENT_SIZE);
                Intrinsics.checkNotNullExpressionValue(bArrCompressToByteArray, "compressToByteArray(...)");
                MultipartBody.Part partCreateFormData = companion.createFormData(ContentType.Image.TYPE, "image1.jpg", RequestBody.Companion.create$default(companion2, mediaType, bArrCompressToByteArray, 0, 0, 12, (Object) null));
                MultipartBody.Part.Companion companion3 = MultipartBody.Part.INSTANCE;
                RequestBody.Companion companion4 = RequestBody.INSTANCE;
                MediaType mediaType2 = MediaType.INSTANCE.parse(AttachmentImportBackgroundTaskProcessor.MIME_TYPE);
                byte[] bArrCompressToByteArray2 = ImageUtil.compressToByteArray(bitmap2, Bitmap.CompressFormat.JPEG, 100, 60, 15360);
                Intrinsics.checkNotNullExpressionValue(bArrCompressToByteArray2, "compressToByteArray(...)");
                MultipartBody.Part partCreateFormData2 = companion3.createFormData("thumbnailImage", "image1.jpg", RequestBody.Companion.create$default(companion4, mediaType2, bArrCompressToByteArray2, 0, 0, 12, (Object) null));
                AttachmentUploadRestApi attachmentUploadRestApi = this.this$0.attachmentUploadRestApi;
                RequestBody.Companion companion5 = RequestBody.INSTANCE;
                String guid3 = this.$workFileAttachment.guid;
                Intrinsics.checkNotNullExpressionValue(guid3, "guid");
                RequestBody requestBodyCreate2 = companion5.create(guid3, MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE));
                RequestBody requestBodyCreate3 = RequestBody.INSTANCE.create(String.valueOf(this.$workFileAttachment.workFileID), MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE));
                RequestBody requestBodyCreate4 = RequestBody.INSTANCE.create(String.valueOf(this.$workFileAttachment.requireClassification().getValue().intValue()), MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE));
                RequestBody.Companion companion6 = RequestBody.INSTANCE;
                String strRequireLabel = this.$workFileAttachment.requireLabel();
                Intrinsics.checkNotNullExpressionValue(strRequireLabel, "requireLabel(...)");
                RequestBody requestBodyCreate5 = companion6.create(strRequireLabel, MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE));
                RequestBody requestBodyCreate6 = RequestBody.INSTANCE.create("3", MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE));
                RequestBody requestBodyCreate7 = RequestBody.INSTANCE.create(String.valueOf(this.$workFileAttachment.tagType.getValue().intValue()), MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE));
                List<String> list = this.$workFileAttachment.parts;
                if (list != null) {
                    RequestBody.Companion companion7 = RequestBody.INSTANCE;
                    String string = new JSONArray((Collection) list).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    requestBodyCreate = companion7.create(string, MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE));
                } else {
                    requestBodyCreate = null;
                }
                this.L$0 = coroutineScope;
                this.L$1 = SpillingKt.nullOutSpilledVariable(cachedBitmap);
                this.L$2 = SpillingKt.nullOutSpilledVariable(AttachmentImportBackgroundTaskProcessor.MIME_TYPE);
                this.L$3 = SpillingKt.nullOutSpilledVariable("image1.jpg");
                this.L$4 = SpillingKt.nullOutSpilledVariable(bitmap);
                this.L$5 = SpillingKt.nullOutSpilledVariable(bitmap2);
                this.L$6 = partCreateFormData;
                this.L$7 = SpillingKt.nullOutSpilledVariable(partCreateFormData2);
                this.label = 1;
                objInsertAttachmentAsync = attachmentUploadRestApi.insertAttachmentAsync(partCreateFormData, partCreateFormData2, requestBodyCreate2, requestBodyCreate3, requestBodyCreate4, requestBodyCreate5, requestBodyCreate6, requestBodyCreate7, requestBodyCreate, this);
                if (objInsertAttachmentAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
                part = partCreateFormData;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                part = (MultipartBody.Part) this.L$6;
                ResultKt.throwOnFailure(obj);
                objInsertAttachmentAsync = obj;
            }
            ApiResult apiResult = (ApiResult) objInsertAttachmentAsync;
            if (!apiResult.hasError()) {
                Tracer.traceDebug("successfully executed %s for attachmentId '%s' label='%s', guid='%s', workfileId=%d", coroutineScope.getClass().getSimpleName(), this.$workFileAttachment.guid, this.$workFileAttachment.label, this.$workFileAttachment.guid, this.$workFileAttachment.workFileID);
                return ContractUtils.requireNotNull(apiResult.response, "workfile response is null");
            }
            String guid4 = this.$workFileAttachment.guid;
            Intrinsics.checkNotNullExpressionValue(guid4, "guid");
            Long workFileID = this.$workFileAttachment.workFileID;
            Intrinsics.checkNotNullExpressionValue(workFileID, "workFileID");
            throw new CCCAttachmentUploadException("An error occurred while uploading attachment", guid4, workFileID.longValue(), part.body().contentLength(), new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object addAttachmentAsync(WorkFileAttachment workFileAttachment, Bitmap bitmap, Continuation<? super WorkFile> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(bitmap, workFileAttachment, this, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(workFileAttachment);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap);
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(io2, anonymousClass2, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object queueAttachmentAsync(WorkFileAttachment workFileAttachment, Continuation<? super Unit> continuation) {
        IBackgroundTaskService backgroundTaskService = getBackgroundTaskService();
        if (backgroundTaskService != null) {
            backgroundTaskService.submitTask(new AttachmentUploadBackgroundTask(workFileAttachment));
        } else {
            getDisconnectedBackgroundTaskService().submitTask(new AttachmentUploadBackgroundTask(workFileAttachment, getAttachmentUploadPriority(workFileAttachment)));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.attachment.AttachmentServiceImpl$importPhotosAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachmentServiceImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/AttachmentBatchAddHeadersResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.attachment.AttachmentServiceImpl$importPhotosAsync$2", f = "AttachmentServiceImpl.kt", i = {1, 1}, l = {external.sdk.pendo.io.mozilla.javascript.Context.VERSION_1_8, 182}, m = "invokeSuspend", n = {"apiResult", "workFileAttachment"}, nl = {181, ModuleDescriptor.MODULE_VERSION}, s = {"L$0", "L$2"}, v = 2)
    static final class C09662 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ApiResult<AttachmentBatchAddHeadersResponse>>, Object> {
        final /* synthetic */ AttachmentRequests $request;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ AttachmentServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09662(AttachmentRequests attachmentRequests, AttachmentServiceImpl attachmentServiceImpl, Continuation<? super C09662> continuation) {
            super(2, continuation);
            this.$request = attachmentRequests;
            this.this$0 = attachmentServiceImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09662(this.$request, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ApiResult<AttachmentBatchAddHeadersResponse>> continuation) {
            return ((C09662) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0060  */
        /* JADX WARN: Code duplicated, block: B:25:0x007d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[LOOP:0: B:16:0x005a->B:27:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
        
            if (r8 == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r7.L$2
                com.cccis.cccone.domainobjects.WorkFileAttachment r1 = (com.cccis.cccone.p002domainobjects.WorkFileAttachment) r1
                java.lang.Object r1 = r7.L$1
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r7.L$0
                com.cccis.framework.core.common.objectmodel.ApiResult r3 = (com.cccis.framework.core.common.objectmodel.ApiResult) r3
                kotlin.ResultKt.throwOnFailure(r8)
                goto L5a
            L1e:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L26:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L4d
            L2a:
                kotlin.ResultKt.throwOnFailure(r8)
                com.cccis.cccone.domainobjects.AttachmentRequests r8 = r7.$request
                java.util.Collection r8 = r8.getAttachments()
                boolean r8 = r8.isEmpty()
                if (r8 != 0) goto L7f
                com.cccis.cccone.services.attachment.AttachmentServiceImpl r8 = r7.this$0
                com.cccis.cccone.services.attachment.AttachmentRestApi r8 = com.cccis.cccone.services.attachment.AttachmentServiceImpl.access$getAttachmentRestApi$p(r8)
                com.cccis.cccone.domainobjects.AttachmentRequests r1 = r7.$request
                r4 = r7
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r7.label = r3
                java.lang.Object r8 = r8.batchAddAttachmentHeaders(r1, r4)
                if (r8 != r0) goto L4d
                goto L7d
            L4d:
                com.cccis.framework.core.common.objectmodel.ApiResult r8 = (com.cccis.framework.core.common.objectmodel.ApiResult) r8
                com.cccis.cccone.domainobjects.AttachmentRequests r1 = r7.$request
                java.util.Collection r1 = r1.getAttachments()
                java.util.Iterator r1 = r1.iterator()
                r3 = r8
            L5a:
                boolean r8 = r1.hasNext()
                if (r8 == 0) goto L7e
                java.lang.Object r8 = r1.next()
                com.cccis.cccone.domainobjects.WorkFileAttachment r8 = (com.cccis.cccone.p002domainobjects.WorkFileAttachment) r8
                com.cccis.cccone.services.attachment.AttachmentServiceImpl r4 = r7.this$0
                r5 = r7
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r7.L$0 = r3
                r7.L$1 = r1
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r7.L$2 = r6
                r7.label = r2
                java.lang.Object r8 = r4.importPhotoAsync(r8, r5)
                if (r8 != r0) goto L5a
            L7d:
                return r0
            L7e:
                return r3
            L7f:
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                java.lang.String r8 = "Attempt to import an empty set of Attachment Headers.  Check client error logs for more details."
                java.lang.String r8 = r8.toString()
                r7.<init>(r8)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.attachment.AttachmentServiceImpl.C09662.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object importPhotosAsync(AttachmentRequests attachmentRequests, Continuation<? super ApiResult<AttachmentBatchAddHeadersResponse>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09662(attachmentRequests, this, null), continuation);
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object importPhotoAsync(WorkFileAttachment workFileAttachment, Continuation<? super Unit> continuation) {
        IBackgroundTaskService backgroundTaskService = getBackgroundTaskService();
        IBackgroundTaskService disconnectedBackgroundTaskService = getDisconnectedBackgroundTaskService();
        BackgroundTaskPriority attachmentUploadPriority = getAttachmentUploadPriority(workFileAttachment);
        String str = workFileAttachment.guid;
        Long workFileID = workFileAttachment.workFileID;
        Intrinsics.checkNotNullExpressionValue(workFileID, "workFileID");
        long jLongValue = workFileID.longValue();
        List<String> list = workFileAttachment.parts;
        AuthenticationResponse authenticationResponse = this.authenticationResponseProvider.getAuthenticationResponse();
        AttachmentImportBackgroundTask attachmentImportBackgroundTask = new AttachmentImportBackgroundTask(str, jLongValue, attachmentUploadPriority, list, authenticationResponse != null ? Boxing.boxLong(authenticationResponse.userID) : null);
        if (backgroundTaskService != null) {
            backgroundTaskService.submitTask(attachmentImportBackgroundTask);
        } else {
            disconnectedBackgroundTaskService.submitTask(attachmentImportBackgroundTask);
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object uploadAttachmentAsync(AttachmentUploadRequest attachmentUploadRequest, Continuation<? super Boolean> continuation) {
        Tracer.traceDebug("creating attachment upsert background task...", new Object[0]);
        AttachmentUpsertBackgroundTask attachmentUpsertBackgroundTask = new AttachmentUpsertBackgroundTask(attachmentUploadRequest.getAttachmentGuid(), attachmentUploadRequest.getAttachmentType(), attachmentUploadRequest.getExtension(), attachmentUploadRequest.getParts(), BackgroundTaskPriority.Normal);
        IBackgroundTaskService backgroundTaskService = getBackgroundTaskService();
        if (backgroundTaskService != null) {
            backgroundTaskService.submitTask(attachmentUpsertBackgroundTask);
        } else {
            getDisconnectedBackgroundTaskService().submitTask(attachmentUpsertBackgroundTask);
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.attachment.AttachmentServiceImpl$deletePhotoAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachmentServiceImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.attachment.AttachmentServiceImpl$deletePhotoAsync$2", f = "AttachmentServiceImpl.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, nl = {227}, s = {}, v = 2)
    static final class C09612 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $guid;
        final /* synthetic */ String $primaryAttachmentId;
        int label;
        final /* synthetic */ AttachmentServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09612(String str, String str2, AttachmentServiceImpl attachmentServiceImpl, Continuation<? super C09612> continuation) {
            super(2, continuation);
            this.$guid = str;
            this.$primaryAttachmentId = str2;
            this.this$0 = attachmentServiceImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09612(this.$guid, this.$primaryAttachmentId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09612) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Tracer.traceDebug("deleting photo ('%s'), primaryAttachmentId ('%s')", this.$guid, this.$primaryAttachmentId);
                this.label = 1;
                if (this.this$0.attachmentRestApi.deletePhotoAsync(new AttachmentDeleteRequest(this.$guid, this.$primaryAttachmentId), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Tracer.traceDebug("successfully deleted photo ('%s')", this.$guid);
            this.this$0.removeCachedBitmap(this.$guid, false);
            this.this$0.removeCachedBitmap(this.$guid, true);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object deletePhotoAsync(String str, String str2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C09612(str, str2, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b9, code lost:
    
        if (importPhotoAsync(r11, r0) == r1) goto L22;
     */
    @Override // com.cccis.cccone.services.attachment.AttachmentService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object retakePhotoAsync(long r7, java.lang.String r9, com.cccis.cccone.p002domainobjects.WorkFileAttachment r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof com.cccis.cccone.services.attachment.AttachmentServiceImpl.C09671
            if (r0 == 0) goto L14
            r0 = r11
            com.cccis.cccone.services.attachment.AttachmentServiceImpl$retakePhotoAsync$1 r0 = (com.cccis.cccone.services.attachment.AttachmentServiceImpl.C09671) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            com.cccis.cccone.services.attachment.AttachmentServiceImpl$retakePhotoAsync$1 r0 = new com.cccis.cccone.services.attachment.AttachmentServiceImpl$retakePhotoAsync$1
            r0.<init>(r11)
        L19:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5a
            if (r2 == r4) goto L48
            if (r2 != r3) goto L40
            long r6 = r0.J$0
            java.lang.Object r6 = r0.L$3
            com.cccis.cccone.domainobjects.WorkFileAttachment r6 = (com.cccis.cccone.p002domainobjects.WorkFileAttachment) r6
            java.lang.Object r6 = r0.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$1
            com.cccis.cccone.domainobjects.WorkFileAttachment r6 = (com.cccis.cccone.p002domainobjects.WorkFileAttachment) r6
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lbc
        L40:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L48:
            long r7 = r0.J$0
            java.lang.Object r9 = r0.L$2
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r0.L$1
            com.cccis.cccone.domainobjects.WorkFileAttachment r10 = (com.cccis.cccone.p002domainobjects.WorkFileAttachment) r10
            java.lang.Object r2 = r0.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8b
        L5a:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.String r11 = r10.guid
            java.lang.String r2 = "guid"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r7)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r9, r11}
            java.lang.String r5 = "retaking photo.  workFileID('%d'), attachmentId ('%s'), existingAttachmentID ('%s')"
            com.cccis.framework.core.common.api.Tracer.traceDebug(r5, r2)
            com.cccis.cccone.services.attachment.AttachmentRestApi r2 = r6.attachmentRestApi
            com.cccis.cccone.domainobjects.AttachmentRetakeRequest r5 = new com.cccis.cccone.domainobjects.AttachmentRetakeRequest
            r5.<init>(r7, r9, r11)
            r0.L$0 = r9
            r0.L$1 = r10
            r0.L$2 = r11
            r0.J$0 = r7
            r0.label = r4
            java.lang.Object r2 = r2.retakePhotoAsync(r5, r0)
            if (r2 != r1) goto L89
            goto Lbb
        L89:
            r2 = r9
            r9 = r11
        L8b:
            r11 = 0
            r6.removeCachedBitmap(r9, r11)
            r6.removeCachedBitmap(r9, r4)
            com.cccis.cccone.domainobjects.WorkFileAttachment r11 = new com.cccis.cccone.domainobjects.WorkFileAttachment
            r11.<init>(r10)
            r11.guid = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$0 = r2
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$1 = r10
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$2 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r0.L$3 = r9
            r0.J$0 = r7
            r0.label = r3
            java.lang.Object r6 = r6.importPhotoAsync(r11, r0)
            if (r6 != r1) goto Lbc
        Lbb:
            return r1
        Lbc:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.attachment.AttachmentServiceImpl.retakePhotoAsync(long, java.lang.String, com.cccis.cccone.domainobjects.WorkFileAttachment, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public void clearInMemoryBitmapCache() {
        Tracer.traceDebugC("AttachmentService", "clearing in memory cache...", new Object[0]);
        this.bitmapCache.clearAllMemory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap onBitmapDownloaded(ResponseBody response, String guid, String cacheKey, boolean isThumbnail) throws AttachmentNotFoundException, IOException {
        if (response.getContentLength() == 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("Attachment does not exist guid: %s", Arrays.copyOf(new Object[]{guid}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            throw new AttachmentNotFoundException(str);
        }
        try {
            Bitmap bitmapCreateBitmap = INSTANCE.createBitmap(response.bytes());
            if (bitmapCreateBitmap == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            this.bitmapCache.putAsync(cacheKey, bitmapCreateBitmap, isThumbnail);
            return bitmapCreateBitmap;
        } catch (IOException e) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("Fail to cache downloaded image for guid: %s", Arrays.copyOf(new Object[]{guid}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            Tracer.traceError(e, str2, new Object[0]);
            throw e;
        } catch (IllegalArgumentException e2) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String str3 = String.format("Fail to decode image for guid: %s", Arrays.copyOf(new Object[]{guid}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            Tracer.traceError(e2, str3, new Object[0]);
            throw e2;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.attachment.AttachmentServiceImpl$executeImageDownloadAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachmentServiceImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.attachment.AttachmentServiceImpl$executeImageDownloadAsync$2", f = "AttachmentServiceImpl.kt", i = {0, 1}, l = {303, 303}, m = "invokeSuspend", n = {"$this$async", "$this$async"}, nl = {303, 304}, s = {"L$0", "L$0"}, v = 2)
    static final class C09652 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ String $guid;
        final /* synthetic */ boolean $isThumbnail;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AttachmentServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09652(boolean z, AttachmentServiceImpl attachmentServiceImpl, String str, Continuation<? super C09652> continuation) {
            super(2, continuation);
            this.$isThumbnail = z;
            this.this$0 = attachmentServiceImpl;
            this.$guid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09652 c09652 = new C09652(this.$isThumbnail, this.this$0, this.$guid, continuation);
            c09652.L$0 = obj;
            return c09652;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((C09652) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
        
            if (r8 == r1) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws com.cccis.framework.core.common.exceptions.AttachmentNotFoundException {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r7.label
                r3 = 0
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L26
                if (r2 == r5) goto L20
                if (r2 != r4) goto L18
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                goto L5a
            L18:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L20:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                goto L43
            L24:
                r8 = move-exception
                goto L74
            L26:
                kotlin.ResultKt.throwOnFailure(r8)
                boolean r8 = r7.$isThumbnail     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                com.cccis.cccone.services.attachment.AttachmentServiceImpl r2 = r7.this$0
                if (r8 == 0) goto L46
                com.cccis.cccone.services.attachment.AttachmentRestApi r8 = com.cccis.cccone.services.attachment.AttachmentServiceImpl.access$getAttachmentRestApi$p(r2)     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                java.lang.String r2 = r7.$guid     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                r4 = r7
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                r7.L$0 = r0     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                r7.label = r5     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                java.lang.Object r8 = r8.downloadThumbnailAsync(r2, r4)     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                if (r8 != r1) goto L43
                goto L59
            L43:
                okhttp3.ResponseBody r8 = (okhttp3.ResponseBody) r8     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                goto L5c
            L46:
                com.cccis.cccone.services.attachment.AttachmentRestApi r8 = com.cccis.cccone.services.attachment.AttachmentServiceImpl.access$getAttachmentRestApi$p(r2)     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                java.lang.String r2 = r7.$guid     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                r5 = r7
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                r7.L$0 = r0     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                r7.label = r4     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                java.lang.Object r8 = r8.downloadImageAsync(r2, r5)     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                if (r8 != r1) goto L5a
            L59:
                return r1
            L5a:
                okhttp3.ResponseBody r8 = (okhttp3.ResponseBody) r8     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
            L5c:
                boolean r0 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                if (r0 == 0) goto L73
                com.cccis.cccone.services.attachment.AttachmentServiceImpl r0 = r7.this$0     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                java.lang.String r1 = r7.$guid     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                boolean r2 = r7.$isThumbnail     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                java.lang.String r2 = com.cccis.cccone.services.attachment.AttachmentServiceImpl.access$getCacheKey(r0, r1, r2)     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                boolean r4 = r7.$isThumbnail     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                android.graphics.Bitmap r7 = com.cccis.cccone.services.attachment.AttachmentServiceImpl.access$onBitmapDownloaded(r0, r8, r1, r2, r4)     // Catch: java.lang.Throwable -> L24 java.util.concurrent.CancellationException -> Lb1
                return r7
            L73:
                return r6
            L74:
                java.lang.Class<com.cccis.cccone.app.net.CCCHttpException> r0 = com.cccis.cccone.app.net.CCCHttpException.class
                java.lang.Throwable r0 = com.cccis.framework.core.common.tools.ExceptionUtilKt.unwrapExceptionToTypes(r8, r0)
                boolean r1 = r0 instanceof com.cccis.cccone.app.net.CCCHttpException
                if (r1 == 0) goto L81
                r6 = r0
                com.cccis.cccone.app.net.CCCHttpException r6 = (com.cccis.cccone.app.net.CCCHttpException) r6
            L81:
                if (r6 == 0) goto La2
                int r0 = r6.getHttpStatusCode()
                r1 = 204(0xcc, float:2.86E-43)
                if (r0 == r1) goto L8c
                goto La2
            L8c:
                com.cccis.framework.core.common.exceptions.AttachmentNotFoundException r8 = new com.cccis.framework.core.common.exceptions.AttachmentNotFoundException
                java.lang.String r7 = r7.$guid
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Attachment does not exist guid: "
                r0.<init>(r1)
                r0.append(r7)
                java.lang.String r7 = r0.toString()
                r8.<init>(r7)
                throw r8
            La2:
                boolean r7 = r7.$isThumbnail
                if (r7 == 0) goto La9
                java.lang.String r7 = "Failed to download attachment thumbnail image."
                goto Lab
            La9:
                java.lang.String r7 = "Failed to download attachment fullsize image"
            Lab:
                java.lang.Object[] r0 = new java.lang.Object[r3]
                com.cccis.framework.core.common.api.Tracer.traceError(r8, r7, r0)
                throw r8
            Lb1:
                java.lang.String r7 = r7.$guid
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                java.lang.String r0 = "image download was cancelled for guid: "
                r8.<init>(r0)
                r8.append(r7)
                java.lang.String r7 = r8.toString()
                java.lang.Object[] r8 = new java.lang.Object[r3]
                com.cccis.framework.core.common.api.Tracer.traceWarning(r7, r8)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.attachment.AttachmentServiceImpl.C09652.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object executeImageDownloadAsync(boolean z, String str, Continuation<? super Deferred<Bitmap>> continuation) {
        return BuildersKt__Builders_commonKt.async$default(this.defaultScope, null, null, new C09652(z, this, str, null), 3, null);
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object downloadThumbnailBitmapAsync(String str, Continuation<? super Deferred<Bitmap>> continuation) {
        Bitmap cachedBitmap = getCachedBitmap(str, true, new Size(150, 150));
        if (cachedBitmap != null) {
            return BuildersKt__Builders_commonKt.async$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new C09642(cachedBitmap, null), 3, null);
        }
        return executeImageDownloadAsync(true, str, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.attachment.AttachmentServiceImpl$downloadThumbnailBitmapAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachmentServiceImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.attachment.AttachmentServiceImpl$downloadThumbnailBitmapAsync$2", f = "AttachmentServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C09642 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09642(Bitmap bitmap, Continuation<? super C09642> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09642(this.$bitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((C09642) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$bitmap;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.attachment.AttachmentServiceImpl$downloadPDFDocument$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachmentServiceImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.attachment.AttachmentServiceImpl$downloadPDFDocument$2", f = "AttachmentServiceImpl.kt", i = {}, l = {336}, m = "invokeSuspend", n = {}, nl = {337}, s = {}, v = 2)
    static final class C09632 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ String $guid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09632(String str, Continuation<? super C09632> continuation) {
            super(2, continuation);
            this.$guid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AttachmentServiceImpl.this.new C09632(this.$guid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((C09632) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = AttachmentServiceImpl.this.attachmentRestApi.getPDFDocumentAsync(this.$guid, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((ResponseBody) obj).bytes();
            } catch (CancellationException unused) {
                Tracer.traceWarning("pdf download was cancelled for guid: " + this.$guid, new Object[0]);
                return null;
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to download pdf document for guid " + this.$guid, new Object[0]);
                throw e;
            }
        }
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object downloadPDFDocument(String str, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09632(str, null), continuation);
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public boolean removeCachedBitmap(String guid, boolean isThumbnail) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        String cacheKey = getCacheKey(guid, isThumbnail);
        return this.bitmapCache.remove(cacheKey) || this.secureBitmapCache.remove(cacheKey);
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object downloadBitmapAsync(String str, Continuation<? super Deferred<Bitmap>> continuation) {
        Size screenSize = ScreenUtil.getScreenSize(this.context);
        Intrinsics.checkNotNullExpressionValue(screenSize, "getScreenSize(...)");
        Bitmap cachedBitmap = getCachedBitmap(str, false, new Size((int) ScreenUtil.convertPxToDip(this.context, screenSize.getWidth()), (int) ScreenUtil.convertPxToDip(this.context, screenSize.getHeight())));
        if (cachedBitmap != null) {
            return BuildersKt__Builders_commonKt.async$default(this.defaultScope, null, null, new C09622(cachedBitmap, null), 3, null);
        }
        return executeImageDownloadAsync(false, str, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.attachment.AttachmentServiceImpl$downloadBitmapAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachmentServiceImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.attachment.AttachmentServiceImpl$downloadBitmapAsync$2", f = "AttachmentServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C09622 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09622(Bitmap bitmap, Continuation<? super C09622> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09622(this.$bitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((C09622) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$bitmap;
        }
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object cacheBitmapAsync(Bitmap bitmap, String str, boolean z, boolean z2, boolean z3, Continuation<? super Unit> continuation) {
        String cacheKey = getCacheKey(str, z);
        if (z3) {
            this.secureBitmapCache.put(cacheKey, bitmap, z2, z);
        } else {
            this.bitmapCache.put(cacheKey, bitmap, z);
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object cacheBitmapAsync(Bitmap bitmap, String str, boolean z, boolean z2, Continuation<? super Unit> continuation) {
        Object objCacheBitmapAsync = cacheBitmapAsync(bitmap, str, z, true, z2, continuation);
        return objCacheBitmapAsync == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCacheBitmapAsync : Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Bitmap getCachedBitmap(String guid, boolean isThumbnail, Size targetSize) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(guid, "guid");
        String cacheKey = getCacheKey(guid, isThumbnail);
        String strReplace$default = StringsKt.replace$default(cacheKey, "%", "%%", false, 4, (Object) null);
        try {
            bitmap = this.secureBitmapCache.get(byte[].class, cacheKey, isThumbnail, targetSize);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to get secure cached bitmap for key: " + strReplace$default, new Object[0]);
            bitmap = null;
        }
        if (bitmap == null) {
            bitmap = this.bitmapCache.get(byte[].class, cacheKey, isThumbnail, targetSize);
        }
        if (bitmap == null) {
            return null;
        }
        Tracer.traceInfo("Bitmap was found in cache by key %s", strReplace$default);
        return bitmap;
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Bitmap getCachedBitmap(String guid, boolean isThumbnail, Function<String> cacheKeyBuilder, Size targetSize) throws Exception {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(cacheKeyBuilder, "cacheKeyBuilder");
        String strInvoke = cacheKeyBuilder.invoke();
        Intrinsics.checkNotNull(strInvoke);
        String strReplace$default = StringsKt.replace$default(strInvoke, "%", "%%", false, 4, (Object) null);
        try {
            bitmap = this.secureBitmapCache.get(byte[].class, strInvoke, isThumbnail, targetSize);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to get secure cached bitmap for key: " + strReplace$default, new Object[0]);
            bitmap = null;
        }
        if (bitmap == null) {
            bitmap = this.bitmapCache.get(byte[].class, strInvoke, isThumbnail, targetSize);
        }
        if (bitmap == null) {
            return null;
        }
        Tracer.traceInfo("Bitmap was found in cache by key %s", strReplace$default);
        return bitmap;
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object cacheJpegImageBufferAsync(byte[] bArr, String str, boolean z, boolean z2, ExifData exifData, Continuation<? super File> continuation) throws Throwable {
        String cacheKey = getCacheKey(str, z);
        if (z2) {
            this.secureBitmapCache.putByteArray(cacheKey, bArr);
        } else {
            this.bitmapCache.putByteArray(cacheKey, bArr);
        }
        File fileForKey = z2 ? this.secureBitmapCache.getFileForKey(cacheKey) : this.bitmapCache.getFileForKey(cacheKey);
        if (exifData != null) {
            try {
                Context context = this.context;
                Intrinsics.checkNotNull(fileForKey);
                ExifData_UtilKt.saveToFile(exifData, context, fileForKey);
                return fileForKey;
            } catch (Exception e) {
                Tracer.traceError(e, "Unable to copy exif data to path [" + fileForKey.getAbsolutePath() + "] while caching jpeg buffer for guid [" + str + "]", new Object[0]);
            }
        }
        return fileForKey;
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public Object cacheJpegImageBufferAsync(byte[] bArr, String str, boolean z, boolean z2, Continuation<? super File> continuation) {
        String cacheKey = getCacheKey(str, z);
        if (z2) {
            this.secureBitmapCache.putByteArray(cacheKey, bArr);
        } else {
            this.bitmapCache.putByteArray(cacheKey, bArr);
        }
        File fileForKey = z2 ? this.secureBitmapCache.getFileForKey(cacheKey) : this.bitmapCache.getFileForKey(cacheKey);
        Intrinsics.checkNotNullExpressionValue(fileForKey, "getFileForKey(...)");
        return fileForKey;
    }

    @Override // com.cccis.cccone.services.attachment.AttachmentService
    public byte[] getCachedJpegImageBuffer(String guid, boolean isThumbnail) {
        byte[] byteArray;
        Intrinsics.checkNotNullParameter(guid, "guid");
        String cacheKey = getCacheKey(guid, isThumbnail);
        try {
            byteArray = this.secureBitmapCache.getByteArray(cacheKey);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to get cached image buffer from secureBitmapCache for key: " + cacheKey, new Object[0]);
            byteArray = null;
        }
        return byteArray == null ? this.bitmapCache.getByteArray(cacheKey) : byteArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCacheKey(String guid, boolean isThumbnail) {
        StringBuilder sb;
        String str;
        if (isThumbnail) {
            String upperCase = guid.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            sb = new StringBuilder("%");
            sb.append(upperCase);
            str = "tn";
        } else {
            String upperCase2 = guid.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            sb = new StringBuilder();
            sb.append(upperCase2);
            str = "s";
        }
        sb.append(str);
        return sb.toString();
    }

    private final BackgroundTaskPriority getAttachmentUploadPriority(AttachmentHeader attachment) {
        if (!(attachment instanceof WorkFileAttachment)) {
            return BackgroundTaskPriority.Normal;
        }
        AttachmentClassificationType attachmentClassificationType = ((WorkFileAttachment) attachment).classification;
        if (attachmentClassificationType == null) {
            return BackgroundTaskPriority.Normal;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[attachmentClassificationType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return BackgroundTaskPriority.High;
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                return BackgroundTaskPriority.VeryHigh;
            default:
                return BackgroundTaskPriority.Normal;
        }
    }

    /* JADX INFO: compiled from: AttachmentServiceImpl.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/services/attachment/AttachmentServiceImpl$Companion;", "", "<init>", "()V", "IMPORT_EMPTY_PHOTO_SET_ERROR_MESSAGE", "", "createBitmap", "Landroid/graphics/Bitmap;", "bytes", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bitmap createBitmap(byte[] bytes) throws IOException {
            return BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
        }
    }
}
