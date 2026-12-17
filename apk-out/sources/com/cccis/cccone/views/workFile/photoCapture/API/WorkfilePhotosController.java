package com.cccis.cccone.views.workFile.photoCapture.API;

import androidx.compose.runtime.ComposerKt;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.app.async.IResult;
import com.cccis.cccone.app.async.Result;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.AttachmentBatchAddHeadersResponse;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationTypeKt;
import com.cccis.cccone.p002domainobjects.AttachmentRequests;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkfileAttachmentExtensions;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.totalLoss.TotalLossUtil;
import com.cccis.cccone.views.workFile.areas.photos.events.PhotoDeletedEvent;
import com.cccis.cccone.views.workFile.areas.photos.events.WorkFileAttachmentUpdatedEvent;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.async.LifecycleAwareSuspendBlock;
import com.cccis.framework.core.android.imaging.ExifData;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.exceptions.InvalidServerSessionException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import external.sdk.pendo.io.mozilla.javascript.Token;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: WorkfilePhotosController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ]2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001]BY\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0015H\u0016J\u0016\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020*H\u0096@¢\u0006\u0002\u0010+J\"\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020%00H\u0096@¢\u0006\u0002\u00101J\u001c\u00102\u001a\b\u0012\u0004\u0012\u0002030-2\u0006\u00104\u001a\u00020%H\u0096@¢\u0006\u0002\u00105J\u001c\u00106\u001a\b\u0012\u0004\u0012\u0002070-2\u0006\u00104\u001a\u00020%H\u0096@¢\u0006\u0002\u00105J\u001c\u00108\u001a\b\u0012\u0004\u0012\u0002090-2\u0006\u00104\u001a\u00020%H\u0096@¢\u0006\u0002\u00105J\u001e\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020%H\u0096@¢\u0006\u0002\u0010>J\u0010\u0010?\u001a\u0002072\u0006\u0010@\u001a\u00020%H\u0002J\u0016\u0010A\u001a\u0002072\u0006\u0010@\u001a\u00020%H\u0082@¢\u0006\u0002\u00105J\u001a\u0010B\u001a\u0002072\b\u0010C\u001a\u0004\u0018\u00010%2\u0006\u0010=\u001a\u00020%H\u0002J\n\u0010D\u001a\u0004\u0018\u00010%H\u0002J\u0018\u0010E\u001a\b\u0012\u0004\u0012\u00020%0F*\b\u0012\u0004\u0012\u00020%0GH\u0002J\u001c\u00108\u001a\u000207*\b\u0012\u0004\u0012\u00020%0F2\b\u0010C\u001a\u0004\u0018\u00010%H\u0002J\u001c\u0010H\u001a\u0002072\f\u0010I\u001a\b\u0012\u0004\u0012\u00020%0GH\u0082@¢\u0006\u0002\u0010JJ\u0018\u0010K\u001a\u0002072\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020<H\u0002J\u001c\u0010O\u001a\b\u0012\u0004\u0012\u0002030-2\u0006\u0010@\u001a\u00020%H\u0082@¢\u0006\u0002\u00105J\u001c\u0010P\u001a\b\u0012\u0004\u0012\u0002030-2\u0006\u0010@\u001a\u00020%H\u0082@¢\u0006\u0002\u00105J\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u0002030-2\u0006\u0010@\u001a\u00020%H\u0082@¢\u0006\u0002\u00105J\u0017\u0010R\u001a\u00020<2\b\u0010S\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0002\u0010TJ\b\u0010U\u001a\u00020<H\u0002J\b\u0010V\u001a\u00020\"H\u0002J\u0010\u0010W\u001a\u0002072\u0006\u0010X\u001a\u00020YH\u0016J\u001a\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020M2\b\b\u0002\u0010N\u001a\u00020<H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006^"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/API/WorkfilePhotosController;", "Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "eventBus", "Lcom/squareup/otto/Bus;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "dispatcher", "Lcom/cccis/framework/core/android/async/Dispatcher;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "isUserTechnician", "", "eaasSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "<init>", "(Lcom/cccis/cccone/services/attachment/AttachmentService;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/squareup/otto/Bus;Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;Lcom/cccis/framework/core/android/async/Dispatcher;Landroidx/lifecycle/Lifecycle;Lkotlin/coroutines/CoroutineContext;Lcom/cccis/framework/ui/android/ApplicationDialog;ZLcom/cccis/cccone/services/estimating/EstimatingSessionManager;)V", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "workfile", "Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "getWorkfile", "()Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "canAddPhotosFromLibrary", "librarySize", "", "canAddPhoto", "primaryPhoto", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "getPrimaryPhoto", "()Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "createAttachmentAsync", "metaData", "Lcom/cccis/cccone/views/workFile/photoCapture/API/WorkfilePhotoMetaData;", "(Lcom/cccis/cccone/views/workFile/photoCapture/API/WorkfilePhotoMetaData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAttachments", "Lcom/cccis/cccone/app/async/IResult;", "Lcom/cccis/cccone/domainobjects/AttachmentBatchAddHeadersResponse;", "attachments", "", "([Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAttachment", "", "attachment", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeAttachmentBackground", "", "removeAttachment", "Lcom/cccis/cccone/views/workFile/photoViewer/presenter/WorkfileAttachmentRemovedResult;", "replaceAttachment", "imageGuid", "", "newAttachment", "(Ljava/lang/String;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAttachmentQueuedSuccess", "workFileAttachment", "removeAttachmentFromWorkfile", "replaceAttachmentFromWorkfile", "existingAttachment", "updatePrimaryPhoto", "mutableCopy", "", "", "addAttachmentsToWorkfile", "workFileAttachments", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAttachmentQueuedError", "throwable", "", "message", "tryQueueOnlineAttachment", "queueOnlineAttachment", "queueOfflineAttachmentAsync", "generateAttachmentLabel", FirebaseAnalytics.Param.INDEX, "(Ljava/lang/Integer;)Ljava/lang/String;", "generateNextAttachmentLabel", "getNextUnclassifiedAttachmentIndex", "onDestroy", "owner", "Landroidx/lifecycle/LifecycleOwner;", "displayError", "Lkotlinx/coroutines/Job;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotosController implements IWorkfilePhotoManager, CoroutineScope, DefaultLifecycleObserver {
    public static final int maxPhotosPerWorkfile = 300;
    private final ApplicationDialog appDialog;
    private final AttachmentService attachmentService;
    private final CoroutineContext coroutineContext;
    private final Dispatcher dispatcher;
    private final EstimatingSessionManager eaasSessionManager;
    private final Bus eventBus;
    private final boolean isUserTechnician;
    private final Lifecycle lifecycle;
    private final NetworkConnectivityService networkConnectivityService;
    private final IWorkfileBusinessLogic workfileBusinessLogic;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$addAttachment$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController", f = "WorkfilePhotosController.kt", i = {0, 1, 2}, l = {125, 135, 137}, m = "addAttachment", n = {"attachment", "attachment", "attachment"}, nl = {128, 139, 139}, s = {"L$0", "L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotosController.this.addAttachment(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$addAttachments$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController", f = "WorkfilePhotosController.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {105, 107}, m = "addAttachments", n = {"attachments", "startIndex", "request", "attachments", "startIndex", "request", "apiResult"}, nl = {107, -1}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C11961 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C11961(Continuation<? super C11961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotosController.this.addAttachments(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$createAttachmentAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController", f = "WorkfilePhotosController.kt", i = {0, 1}, l = {66, 72}, m = "createAttachmentAsync", n = {"metaData", "metaData"}, nl = {72, 77}, s = {"L$0", "L$0"}, v = 2)
    static final class C11971 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11971(Continuation<? super C11971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotosController.this.createAttachmentAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$queueOfflineAttachmentAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController", f = "WorkfilePhotosController.kt", i = {0}, l = {334}, m = "queueOfflineAttachmentAsync", n = {"workFileAttachment"}, nl = {335}, s = {"L$0"}, v = 2)
    static final class C11991 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11991(Continuation<? super C11991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotosController.this.queueOfflineAttachmentAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$removeAttachment$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController", f = "WorkfilePhotosController.kt", i = {0, 1}, l = {Token.TEMPLATE_CHARS, Token.TEMPLATE_LITERAL_SUBST}, m = "removeAttachment", n = {"attachment", "attachment"}, nl = {Token.TEMPLATE_LITERAL_SUBST, Token.TAGGED_TEMPLATE_LITERAL}, s = {"L$0", "L$0"}, v = 2)
    static final class C12011 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12011(Continuation<? super C12011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotosController.this.removeAttachment((WorkFileAttachment) null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$replaceAttachment$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController", f = "WorkfilePhotosController.kt", i = {0, 0, 0, 0}, l = {193}, m = "replaceAttachment", n = {"imageGuid", "newAttachment", "existingAttachment", "$i$a$-let-WorkfilePhotosController$replaceAttachment$3"}, nl = {195}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    static final class C12031 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12031(Continuation<? super C12031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotosController.this.replaceAttachment(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$tryQueueOnlineAttachment$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController", f = "WorkfilePhotosController.kt", i = {0, 1, 1, 2, 2}, l = {301, 304, 307}, m = "tryQueueOnlineAttachment", n = {"workFileAttachment", "workFileAttachment", "ex", "workFileAttachment", "ex"}, nl = {302, 307, 309}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C12061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12061(Continuation<? super C12061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotosController.this.tryQueueOnlineAttachment(null, this);
        }
    }

    public WorkfilePhotosController(AttachmentService attachmentService, NetworkConnectivityService networkConnectivityService, Bus eventBus, IWorkfileBusinessLogic workfileBusinessLogic, Dispatcher dispatcher, Lifecycle lifecycle, CoroutineContext coroutineContext, ApplicationDialog appDialog, boolean z, EstimatingSessionManager eaasSessionManager) {
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(eaasSessionManager, "eaasSessionManager");
        this.attachmentService = attachmentService;
        this.networkConnectivityService = networkConnectivityService;
        this.eventBus = eventBus;
        this.workfileBusinessLogic = workfileBusinessLogic;
        this.dispatcher = dispatcher;
        this.lifecycle = lifecycle;
        this.coroutineContext = coroutineContext;
        this.appDialog = appDialog;
        this.isUserTechnician = z;
        this.eaasSessionManager = eaasSessionManager;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    public /* synthetic */ WorkfilePhotosController(AttachmentService attachmentService, NetworkConnectivityService networkConnectivityService, Bus bus, IWorkfileBusinessLogic iWorkfileBusinessLogic, Dispatcher dispatcher, Lifecycle lifecycle, CoroutineContext coroutineContext, ApplicationDialog applicationDialog, boolean z, EstimatingSessionManager estimatingSessionManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(attachmentService, networkConnectivityService, bus, iWorkfileBusinessLogic, dispatcher, lifecycle, (i & 64) != 0 ? JobKt__JobKt.Job$default((Job) null, 1, (Object) null) : coroutineContext, applicationDialog, z, estimatingSessionManager);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WorkFileModel getWorkfile() {
        WorkFileModel value = this.workfileBusinessLogic.getWorkfileState().getValue();
        if (value != null) {
            return value;
        }
        throw new IllegalStateException("WorkfileBusinessLogic state has not been initialized.");
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager
    public boolean canAddPhotosFromLibrary(int librarySize) {
        return getWorkfile().getAttachments().size() + librarySize <= 300;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager
    public boolean canAddPhoto() {
        return getWorkfile().getAttachments().size() < 300;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager
    public WorkFileAttachment getPrimaryPhoto() {
        return this.workfileBusinessLogic.getPrimaryAttachment();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager
    public Object createAttachmentAsync(WorkfilePhotoMetaData workfilePhotoMetaData, Continuation<? super WorkFileAttachment> continuation) {
        C11971 c11971;
        WorkfilePhotoMetaData workfilePhotoMetaData2;
        WorkfilePhotoMetaData workfilePhotoMetaData3;
        String strValueOf;
        String labelOverride;
        String str;
        Boolean isPrimary;
        boolean z;
        if (continuation instanceof C11971) {
            c11971 = (C11971) continuation;
            if ((c11971.label & Integer.MIN_VALUE) != 0) {
                c11971.label -= Integer.MIN_VALUE;
            } else {
                c11971 = new C11971(continuation);
            }
        } else {
            c11971 = new C11971(continuation);
        }
        C11971 c11972 = c11971;
        Object obj = c11972.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11972.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AttachmentService attachmentService = this.attachmentService;
            byte[] fullsizeImage = workfilePhotoMetaData.getFullsizeImage();
            String upperCase = workfilePhotoMetaData.getGuid().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            ExifData exifData = workfilePhotoMetaData.getExifData();
            workfilePhotoMetaData2 = workfilePhotoMetaData;
            c11972.L$0 = workfilePhotoMetaData2;
            c11972.label = 1;
            if (attachmentService.cacheJpegImageBufferAsync(fullsizeImage, upperCase, false, true, exifData, c11972) != coroutine_suspended) {
            }
            c11972 = c11972;
            return coroutine_suspended;
        }
        if (i == 1) {
            WorkfilePhotoMetaData workfilePhotoMetaData4 = (WorkfilePhotoMetaData) c11972.L$0;
            ResultKt.throwOnFailure(obj);
            workfilePhotoMetaData2 = workfilePhotoMetaData4;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            workfilePhotoMetaData3 = (WorkfilePhotoMetaData) c11972.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (AttachmentClassificationTypeKt.isNullOrUndefinedType(workfilePhotoMetaData3.getClassificationType())) {
            strValueOf = generateNextAttachmentLabel();
        } else {
            strValueOf = String.valueOf(workfilePhotoMetaData3.getClassificationType());
        }
        WorkfileAttachmentExtensions.Companion companion = WorkfileAttachmentExtensions.INSTANCE;
        Date createDateTime = workfilePhotoMetaData3.getCreateDateTime();
        long id = getWorkfile().getId();
        String guid = workfilePhotoMetaData3.getGuid();
        labelOverride = workfilePhotoMetaData3.getLabelOverride();
        if (labelOverride == null) {
            str = strValueOf;
        } else {
            str = labelOverride;
        }
        WorkFileAttachment workFileAttachmentCreate = companion.create((1072 & 1) != 0 ? null : createDateTime, guid, id, (1072 & 8) != 0 ? null : str, (1072 & 16) != 0 ? null : null, (1072 & 32) != 0 ? null : null, workfilePhotoMetaData3.getClassificationType(), (1072 & 128) != 0 ? true : workfilePhotoMetaData3.getIsVisibleInsurance(), (1072 & 256) != 0 ? false : false, (1072 & 512) != 0 ? null : workfilePhotoMetaData3.getInternalAttachmentTypeCode(), (1072 & 1024) != 0 ? false : false);
        isPrimary = workfilePhotoMetaData3.getIsPrimary();
        if (isPrimary == null) {
            if (getPrimaryPhoto() == null || !workFileAttachmentCreate.canBecomePrimary()) {
                z = false;
            } else {
                z = true;
            }
            isPrimary = Boxing.boxBoolean(z);
        }
        workFileAttachmentCreate.isPrimary = isPrimary;
        workFileAttachmentCreate.isImageBufferDirty = true;
        Tracer.traceDebug("WorkfileAttachmentFactory Created an attachment " + workFileAttachmentCreate.guid + ServerSentEventKt.SPACE + strValueOf + " isPrimary=" + workFileAttachmentCreate.isPrimaryPhoto(), new Object[0]);
        return workFileAttachmentCreate;
        c11972 = c11972;
        AttachmentService attachmentService2 = this.attachmentService;
        byte[] thumbnail = workfilePhotoMetaData2.getThumbnail();
        String upperCase2 = workfilePhotoMetaData2.getGuid().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        c11972.L$0 = workfilePhotoMetaData2;
        c11972.label = 2;
        if (attachmentService2.cacheJpegImageBufferAsync(thumbnail, upperCase2, true, true, c11972) != coroutine_suspended) {
            workfilePhotoMetaData3 = workfilePhotoMetaData2;
            if (AttachmentClassificationTypeKt.isNullOrUndefinedType(workfilePhotoMetaData3.getClassificationType())) {
                strValueOf = generateNextAttachmentLabel();
            } else {
                strValueOf = String.valueOf(workfilePhotoMetaData3.getClassificationType());
            }
            WorkfileAttachmentExtensions.Companion companion2 = WorkfileAttachmentExtensions.INSTANCE;
            Date createDateTime2 = workfilePhotoMetaData3.getCreateDateTime();
            long id2 = getWorkfile().getId();
            String guid2 = workfilePhotoMetaData3.getGuid();
            labelOverride = workfilePhotoMetaData3.getLabelOverride();
            if (labelOverride == null) {
                str = strValueOf;
            } else {
                str = labelOverride;
            }
            WorkFileAttachment workFileAttachmentCreate2 = companion2.create((1072 & 1) != 0 ? null : createDateTime2, guid2, id2, (1072 & 8) != 0 ? null : str, (1072 & 16) != 0 ? null : null, (1072 & 32) != 0 ? null : null, workfilePhotoMetaData3.getClassificationType(), (1072 & 128) != 0 ? true : workfilePhotoMetaData3.getIsVisibleInsurance(), (1072 & 256) != 0 ? false : false, (1072 & 512) != 0 ? null : workfilePhotoMetaData3.getInternalAttachmentTypeCode(), (1072 & 1024) != 0 ? false : false);
            isPrimary = workfilePhotoMetaData3.getIsPrimary();
            if (isPrimary == null) {
                if (getPrimaryPhoto() == null) {
                    z = false;
                } else {
                    z = false;
                }
                isPrimary = Boxing.boxBoolean(z);
            }
            workFileAttachmentCreate2.isPrimary = isPrimary;
            workFileAttachmentCreate2.isImageBufferDirty = true;
            Tracer.traceDebug("WorkfileAttachmentFactory Created an attachment " + workFileAttachmentCreate2.guid + ServerSentEventKt.SPACE + strValueOf + " isPrimary=" + workFileAttachmentCreate2.isPrimaryPhoto(), new Object[0]);
            return workFileAttachmentCreate2;
        }
        c11972 = c11972;
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager
    public Object addAttachments(WorkFileAttachment[] workFileAttachmentArr, Continuation<? super IResult<AttachmentBatchAddHeadersResponse>> continuation) {
        C11961 c11961;
        Ref.IntRef intRef;
        AttachmentRequests attachmentRequests;
        Object objWithContext;
        if (continuation instanceof C11961) {
            c11961 = (C11961) continuation;
            if ((c11961.label & Integer.MIN_VALUE) != 0) {
                c11961.label -= Integer.MIN_VALUE;
            } else {
                c11961 = new C11961(continuation);
            }
        } else {
            c11961 = new C11961(continuation);
        }
        Object obj = c11961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11961.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            intRef = new Ref.IntRef();
            intRef.element = this.workfileBusinessLogic.getUnclassifiedAttachments().size();
            for (WorkFileAttachment workFileAttachment : workFileAttachmentArr) {
                intRef.element++;
                workFileAttachment.label = generateAttachmentLabel(Boxing.boxInt(intRef.element));
                Tracer.traceDebug("Label created: " + workFileAttachment.label, new Object[0]);
                Tracer.traceDebug("Unclassified count is " + this.workfileBusinessLogic.getUnclassifiedAttachments(), new Object[0]);
            }
            attachmentRequests = new AttachmentRequests(getWorkfile().getId(), ArraysKt.toList(workFileAttachmentArr));
            CoroutineDispatcher io2 = Dispatchers.getIO();
            WorkfilePhotosController$addAttachments$apiResult$1 workfilePhotosController$addAttachments$apiResult$1 = new WorkfilePhotosController$addAttachments$apiResult$1(this, attachmentRequests, null);
            c11961.L$0 = workFileAttachmentArr;
            c11961.L$1 = SpillingKt.nullOutSpilledVariable(intRef);
            c11961.L$2 = SpillingKt.nullOutSpilledVariable(attachmentRequests);
            c11961.label = 1;
            objWithContext = BuildersKt.withContext(io2, workfilePhotosController$addAttachments$apiResult$1, c11961);
            if (objWithContext != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        AttachmentRequests attachmentRequests2 = (AttachmentRequests) c11961.L$2;
        intRef = (Ref.IntRef) c11961.L$1;
        WorkFileAttachment[] workFileAttachmentArr2 = (WorkFileAttachment[]) c11961.L$0;
        ResultKt.throwOnFailure(obj);
        attachmentRequests = attachmentRequests2;
        workFileAttachmentArr = workFileAttachmentArr2;
        objWithContext = obj;
        ApiResult apiResult = (ApiResult) objWithContext;
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(workFileAttachmentArr, apiResult, null);
        c11961.L$0 = SpillingKt.nullOutSpilledVariable(workFileAttachmentArr);
        c11961.L$1 = SpillingKt.nullOutSpilledVariable(intRef);
        c11961.L$2 = SpillingKt.nullOutSpilledVariable(attachmentRequests);
        c11961.L$3 = SpillingKt.nullOutSpilledVariable(apiResult);
        c11961.label = 2;
        Object objWithContext2 = BuildersKt.withContext(main, anonymousClass3, c11961);
        return objWithContext2 == coroutine_suspended ? coroutine_suspended : objWithContext2;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$addAttachments$3, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/app/async/Result;", "Lcom/cccis/cccone/domainobjects/AttachmentBatchAddHeadersResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$addAttachments$3", f = "WorkfilePhotosController.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, nl = {113}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends AttachmentBatchAddHeadersResponse>>, Object> {
        final /* synthetic */ ApiResult<AttachmentBatchAddHeadersResponse> $apiResult;
        final /* synthetic */ WorkFileAttachment[] $attachments;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(WorkFileAttachment[] workFileAttachmentArr, ApiResult<AttachmentBatchAddHeadersResponse> apiResult, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$attachments = workFileAttachmentArr;
            this.$apiResult = apiResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotosController.this.new AnonymousClass3(this.$attachments, this.$apiResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends AttachmentBatchAddHeadersResponse>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<AttachmentBatchAddHeadersResponse>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<AttachmentBatchAddHeadersResponse>> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WorkfilePhotosController.this.addAttachmentsToWorkfile(ArraysKt.toList(this.$attachments), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            WorkFileAttachment workFileAttachmentUpdatePrimaryPhoto = WorkfilePhotosController.this.updatePrimaryPhoto();
            if (workFileAttachmentUpdatePrimaryPhoto != null) {
                Bus bus = WorkfilePhotosController.this.eventBus;
                WorkFileModel value = WorkfilePhotosController.this.workfileBusinessLogic.getWorkfileState().getValue();
                Intrinsics.checkNotNull(value);
                bus.post(new WorkFileAttachmentUpdatedEvent(workFileAttachmentUpdatePrimaryPhoto, value));
            }
            return new Result(this.$apiResult.response, null, 2, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager
    public Object addAttachment(WorkFileAttachment workFileAttachment, Continuation<? super IResult> continuation) throws Exception {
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<? extends WorkFileAttachment> listArrayListOf = CollectionsKt.arrayListOf(workFileAttachment);
            anonymousClass1.L$0 = workFileAttachment;
            anonymousClass1.label = 1;
            if (addAttachmentsToWorkfile(listArrayListOf, anonymousClass1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        workFileAttachment = (WorkFileAttachment) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        if (this.eaasSessionManager.isSessionOpened(getWorkfile().getId()) && TotalLossUtil.INSTANCE.getRequiredPhotoTypes().contains(workFileAttachment.requireClassification())) {
            this.eaasSessionManager.setSessionStateIsDirty(getWorkfile().getId(), true);
        }
        if (this.networkConnectivityService.isDeviceOnline()) {
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(workFileAttachment);
            anonymousClass1.label = 2;
            Object objTryQueueOnlineAttachment = tryQueueOnlineAttachment(workFileAttachment, anonymousClass1);
            if (objTryQueueOnlineAttachment != coroutine_suspended) {
                return objTryQueueOnlineAttachment;
            }
        } else {
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(workFileAttachment);
            anonymousClass1.label = 3;
            Object objQueueOfflineAttachmentAsync = queueOfflineAttachmentAsync(workFileAttachment, anonymousClass1);
            if (objQueueOfflineAttachmentAsync != coroutine_suspended) {
                return objQueueOfflineAttachmentAsync;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$storeAttachmentBackground$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/app/async/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$storeAttachmentBackground$2", f = "WorkfilePhotosController.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, nl = {149}, s = {}, v = 2)
    static final class C12052 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ WorkFileAttachment $attachment;
        int label;
        final /* synthetic */ WorkfilePhotosController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12052(WorkFileAttachment workFileAttachment, WorkfilePhotosController workfilePhotosController, Continuation<? super C12052> continuation) {
            super(2, continuation);
            this.$attachment = workFileAttachment;
            this.this$0 = workfilePhotosController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12052(this.$attachment, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((C12052) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCBusinessLogicException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Tracer.traceDebug("StoringAttachmentBackground: " + this.$attachment.guid + ServerSentEventKt.SPACE + this.$attachment.label + " workfileId=" + this.$attachment.workFileID, new Object[0]);
                    this.label = 1;
                    if (this.this$0.attachmentService.queueAttachmentAsync(this.$attachment, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                WorkFileAttachment workFileAttachmentUpdatePrimaryPhoto = this.this$0.updatePrimaryPhoto();
                this.this$0.workfileBusinessLogic.updateAttachment(this.$attachment);
                if (workFileAttachmentUpdatePrimaryPhoto != null && Intrinsics.areEqual(this.$attachment.guid, workFileAttachmentUpdatePrimaryPhoto.guid)) {
                    Bus bus = this.this$0.eventBus;
                    WorkFileModel value = this.this$0.workfileBusinessLogic.getWorkfileState().getValue();
                    Intrinsics.checkNotNull(value);
                    bus.post(new WorkFileAttachmentUpdatedEvent(workFileAttachmentUpdatePrimaryPhoto, value));
                }
                return new Result(null, null);
            } catch (Exception e) {
                Exception exc = e;
                this.this$0.onAttachmentQueuedError(exc, "storeAttachmentBackground failed");
                return new Result(null, exc, 1, null);
            }
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager
    public Object storeAttachmentBackground(WorkFileAttachment workFileAttachment, Continuation<? super IResult<Unit>> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C12052(workFileAttachment, this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (removeAttachmentFromWorkfile(r8, r0) == r1) goto L26;
     */
    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object removeAttachment(com.cccis.cccone.p002domainobjects.WorkFileAttachment r8, kotlin.coroutines.Continuation<? super com.cccis.cccone.app.async.IResult<com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfileAttachmentRemovedResult>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController.C12011
            if (r0 == 0) goto L14
            r0 = r9
            com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$removeAttachment$1 r0 = (com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController.C12011) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$removeAttachment$1 r0 = new com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$removeAttachment$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L42
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r8 = r0.L$0
            com.cccis.cccone.domainobjects.WorkFileAttachment r8 = (com.cccis.cccone.p002domainobjects.WorkFileAttachment) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L82
            goto L64
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            java.lang.Object r8 = r0.L$0
            com.cccis.cccone.domainobjects.WorkFileAttachment r8 = (com.cccis.cccone.p002domainobjects.WorkFileAttachment) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L82
            goto L59
        L42:
            kotlin.ResultKt.throwOnFailure(r9)
            com.cccis.cccone.services.attachment.AttachmentService r9 = r7.attachmentService     // Catch: java.lang.Exception -> L82
            java.lang.String r2 = r8.guid     // Catch: java.lang.Exception -> L82
            java.lang.String r6 = "guid"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r6)     // Catch: java.lang.Exception -> L82
            r0.L$0 = r8     // Catch: java.lang.Exception -> L82
            r0.label = r4     // Catch: java.lang.Exception -> L82
            java.lang.Object r9 = r9.deletePhotoAsync(r2, r5, r0)     // Catch: java.lang.Exception -> L82
            if (r9 != r1) goto L59
            goto L63
        L59:
            r0.L$0 = r8     // Catch: java.lang.Exception -> L82
            r0.label = r3     // Catch: java.lang.Exception -> L82
            java.lang.Object r9 = r7.removeAttachmentFromWorkfile(r8, r0)     // Catch: java.lang.Exception -> L82
            if (r9 != r1) goto L64
        L63:
            return r1
        L64:
            com.cccis.cccone.app.async.Result r9 = new com.cccis.cccone.app.async.Result
            com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfileAttachmentRemovedResult r0 = new com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfileAttachmentRemovedResult
            com.cccis.cccone.businessLogic.IWorkfileBusinessLogic r1 = r7.workfileBusinessLogic
            com.cccis.cccone.businessLogic.WorkfileState r1 = r1.getWorkfileState()
            java.lang.Object r1 = r1.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.cccis.cccone.views.workFile.models.WorkFileModel r1 = (com.cccis.cccone.views.workFile.models.WorkFileModel) r1
            com.cccis.cccone.domainobjects.WorkFileAttachment r7 = r7.getPrimaryPhoto()
            r0.<init>(r1, r8, r7)
            r9.<init>(r0, r5)
            return r9
        L82:
            r8 = move-exception
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            displayError$default(r7, r8, r5, r3, r5)
            com.cccis.cccone.app.async.Result r7 = new com.cccis.cccone.app.async.Result
            r7.<init>(r5, r8, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController.removeAttachment(com.cccis.cccone.domainobjects.WorkFileAttachment, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager
    public Object replaceAttachment(String str, WorkFileAttachment workFileAttachment, Continuation<? super Unit> continuation) throws CCCException {
        C12031 c12031;
        Object next;
        WorkFileAttachment workFileAttachment2;
        if (continuation instanceof C12031) {
            c12031 = (C12031) continuation;
            if ((c12031.label & Integer.MIN_VALUE) != 0) {
                c12031.label -= Integer.MIN_VALUE;
            } else {
                c12031 = new C12031(continuation);
            }
        } else {
            c12031 = new C12031(continuation);
        }
        C12031 c12032 = c12031;
        Object obj = c12032.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12032.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Tracer.traceDebug("Replacing existing attachment " + str + " with new attachment " + workFileAttachment.guid + ", label=" + workFileAttachment.label + ", isPrimary=" + workFileAttachment.isPrimaryPhoto(), new Object[0]);
            Iterator<T> it = getWorkfile().getAttachments().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((WorkFileAttachment) next).guid, str));
            WorkFileAttachment workFileAttachment3 = (WorkFileAttachment) next;
            if (workFileAttachment3 != null) {
                Tracer.traceDebug("Found existing attachment by guid: " + str, new Object[0]);
                workFileAttachment3.workFileID = Boxing.boxLong(getWorkfile().getId());
                workFileAttachment3.isImageBufferDirty = true;
                AttachmentService attachmentService = this.attachmentService;
                long id = getWorkfile().getId();
                String guid = workFileAttachment.guid;
                Intrinsics.checkNotNullExpressionValue(guid, "guid");
                c12032.L$0 = str;
                c12032.L$1 = workFileAttachment;
                c12032.L$2 = workFileAttachment3;
                c12032.I$0 = 0;
                c12032.label = 1;
                if (attachmentService.retakePhotoAsync(id, guid, workFileAttachment3, c12032) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                workFileAttachment2 = workFileAttachment3;
            } else {
                throw new CCCException("tried to replace non-existant attachment " + str, null, 2, null);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c12032.I$0;
            workFileAttachment2 = (WorkFileAttachment) c12032.L$2;
            workFileAttachment = (WorkFileAttachment) c12032.L$1;
            ResultKt.throwOnFailure(obj);
        }
        replaceAttachmentFromWorkfile(workFileAttachment2, workFileAttachment);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$onAttachmentQueuedSuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$onAttachmentQueuedSuccess$1", f = "WorkfilePhotosController.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, nl = {ComposerKt.reuseKey}, s = {}, v = 2)
    static final class C11981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkFileAttachment $workFileAttachment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11981(WorkFileAttachment workFileAttachment, Continuation<? super C11981> continuation) {
            super(2, continuation);
            this.$workFileAttachment = workFileAttachment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotosController.this.new C11981(this.$workFileAttachment, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11981) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WorkfilePhotosController workfilePhotosController = WorkfilePhotosController.this;
                WorkFileAttachment[] workFileAttachmentArr = {this.$workFileAttachment};
                this.label = 1;
                if (workfilePhotosController.addAttachmentsToWorkfile(CollectionsKt.arrayListOf(workFileAttachmentArr), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            WorkFileAttachment workFileAttachmentUpdatePrimaryPhoto = WorkfilePhotosController.this.updatePrimaryPhoto();
            if (workFileAttachmentUpdatePrimaryPhoto != null && Intrinsics.areEqual(this.$workFileAttachment.guid, workFileAttachmentUpdatePrimaryPhoto.guid)) {
                Tracer.traceDebug("Primary Photo Event posted", new Object[0]);
                Bus bus = WorkfilePhotosController.this.eventBus;
                WorkFileModel value = WorkfilePhotosController.this.workfileBusinessLogic.getWorkfileState().getValue();
                Intrinsics.checkNotNull(value);
                bus.post(new WorkFileAttachmentUpdatedEvent(workFileAttachmentUpdatePrimaryPhoto, value));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAttachmentQueuedSuccess(WorkFileAttachment workFileAttachment) {
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new C11981(workFileAttachment, null), 2, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$removeAttachmentFromWorkfile$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$removeAttachmentFromWorkfile$2", f = "WorkfilePhotosController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkFileAttachment $workFileAttachment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12022(WorkFileAttachment workFileAttachment, Continuation<? super C12022> continuation) {
            super(2, continuation);
            this.$workFileAttachment = workFileAttachment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotosController.this.new C12022(this.$workFileAttachment, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12022) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WorkFileModel value = WorkfilePhotosController.this.workfileBusinessLogic.getWorkfileState().getValue();
                Intrinsics.checkNotNull(value);
                List<? extends WorkFileAttachment> listMutableCopy = WorkfilePhotosController.this.mutableCopy(value.getAttachments());
                List<? extends WorkFileAttachment> list = listMutableCopy;
                Tracer.traceDebug("Before Remove count: " + list.size(), new Object[0]);
                WorkfilePhotosController.this.removeAttachment((List<WorkFileAttachment>) listMutableCopy, this.$workFileAttachment);
                Tracer.traceDebug("After Remove count: " + list.size(), new Object[0]);
                WorkfilePhotosController.this.workfileBusinessLogic.updateAttachments(listMutableCopy);
                if (this.$workFileAttachment.isPrimaryPhoto()) {
                    Tracer.traceDebug("Removed Primary photo " + this.$workFileAttachment.guid, new Object[0]);
                    WorkFileAttachment nextPrimaryAttachment = WorkfilePhotosController.this.workfileBusinessLogic.getNextPrimaryAttachment();
                    WorkfilePhotosController workfilePhotosController = WorkfilePhotosController.this;
                    if (nextPrimaryAttachment != null) {
                        Bus bus = workfilePhotosController.eventBus;
                        WorkFileModel value2 = WorkfilePhotosController.this.workfileBusinessLogic.getWorkfileState().getValue();
                        Intrinsics.checkNotNull(value2);
                        bus.post(new WorkFileAttachmentUpdatedEvent(nextPrimaryAttachment, value2));
                    } else {
                        Bus bus2 = workfilePhotosController.eventBus;
                        WorkFileAttachment workFileAttachment = this.$workFileAttachment;
                        WorkFileModel value3 = WorkfilePhotosController.this.workfileBusinessLogic.getWorkfileState().getValue();
                        Intrinsics.checkNotNull(value3);
                        bus2.post(new PhotoDeletedEvent(workFileAttachment, nextPrimaryAttachment, value3));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object removeAttachmentFromWorkfile(WorkFileAttachment workFileAttachment, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C12022(workFileAttachment, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private final void replaceAttachmentFromWorkfile(WorkFileAttachment existingAttachment, WorkFileAttachment newAttachment) {
        String str = existingAttachment != null ? existingAttachment.guid : null;
        String str2 = existingAttachment != null ? existingAttachment.label : null;
        Tracer.traceDebug("ReplaceAttachment: existing: " + str + ServerSentEventKt.SPACE + str2 + " isPrimary=" + newAttachment.isPrimaryPhoto(), new Object[0]);
        Tracer.traceDebug("ReplaceAttachment: new: " + newAttachment.guid + ServerSentEventKt.SPACE + newAttachment.label + " isPrimary=" + newAttachment.isPrimaryPhoto(), new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new C12041(existingAttachment, newAttachment, null), 2, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$replaceAttachmentFromWorkfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$replaceAttachmentFromWorkfile$1", f = "WorkfilePhotosController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkFileAttachment $existingAttachment;
        final /* synthetic */ WorkFileAttachment $newAttachment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12041(WorkFileAttachment workFileAttachment, WorkFileAttachment workFileAttachment2, Continuation<? super C12041> continuation) {
            super(2, continuation);
            this.$existingAttachment = workFileAttachment;
            this.$newAttachment = workFileAttachment2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotosController.this.new C12041(this.$existingAttachment, this.$newAttachment, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<WorkFileAttachment> attachments;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WorkFileModel value = WorkfilePhotosController.this.workfileBusinessLogic.getWorkfileState().getValue();
                if (value != null && (attachments = value.getAttachments()) != null) {
                    WorkfilePhotosController workfilePhotosController = WorkfilePhotosController.this;
                    WorkFileAttachment workFileAttachment = this.$existingAttachment;
                    WorkFileAttachment workFileAttachment2 = this.$newAttachment;
                    List<? extends WorkFileAttachment> listMutableCopy = workfilePhotosController.mutableCopy(attachments);
                    List<? extends WorkFileAttachment> list = listMutableCopy;
                    Tracer.traceDebug("Before Replacing Attachments count: " + list.size(), new Object[0]);
                    List<? extends WorkFileAttachment> list2 = listMutableCopy;
                    for (WorkFileAttachment workFileAttachment3 : list2) {
                        Tracer.traceDebug("WorkfileBusinessLogic attachment " + workFileAttachment3.guid + " label=" + workFileAttachment3.label + " isPrimary=" + workFileAttachment3.isPrimaryPhoto(), new Object[0]);
                    }
                    workfilePhotosController.removeAttachment((List<WorkFileAttachment>) listMutableCopy, workFileAttachment);
                    listMutableCopy.add(new WorkFileAttachment(workFileAttachment2));
                    Tracer.traceDebug("After Replacing Attachments count: " + list.size(), new Object[0]);
                    for (WorkFileAttachment workFileAttachment4 : list2) {
                        Tracer.traceDebug("WorkfileBusinessLogic attachment " + workFileAttachment4.guid + " label=" + workFileAttachment4.label + " isPrimary=" + workFileAttachment4.isPrimaryPhoto(), new Object[0]);
                    }
                    workfilePhotosController.workfileBusinessLogic.updateAttachments(listMutableCopy);
                    if (workFileAttachment2.isPrimaryPhoto()) {
                        Tracer.traceDebug("Replaced Primary photo with " + workFileAttachment2.guid, new Object[0]);
                        Bus bus = workfilePhotosController.eventBus;
                        WorkFileModel value2 = workfilePhotosController.workfileBusinessLogic.getWorkfileState().getValue();
                        Intrinsics.checkNotNull(value2);
                        bus.post(new WorkFileAttachmentUpdatedEvent(workFileAttachment2, value2));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WorkFileAttachment updatePrimaryPhoto() {
        WorkFileAttachment primaryAttachment = this.workfileBusinessLogic.getPrimaryAttachment();
        return primaryAttachment == null ? this.workfileBusinessLogic.getNextPrimaryAttachment() : primaryAttachment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<WorkFileAttachment> mutableCopy(List<? extends WorkFileAttachment> list) {
        List<? extends WorkFileAttachment> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new WorkFileAttachment((WorkFileAttachment) it.next()));
        }
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeAttachment(List<WorkFileAttachment> list, WorkFileAttachment workFileAttachment) {
        final String str = workFileAttachment != null ? workFileAttachment.guid : null;
        final Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WorkfilePhotosController.removeAttachment$lambda$0$0(str, (WorkFileAttachment) obj));
            }
        };
        list.removeIf(new Predicate() { // from class: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return WorkfilePhotosController.removeAttachment$lambda$0$1(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeAttachment$lambda$0$0(String str, WorkFileAttachment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.guid, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeAttachment$lambda$0$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$addAttachmentsToWorkfile$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$addAttachmentsToWorkfile$2", f = "WorkfilePhotosController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<WorkFileAttachment> $workFileAttachments;
        int label;
        final /* synthetic */ WorkfilePhotosController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<? extends WorkFileAttachment> list, WorkfilePhotosController workfilePhotosController, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$workFileAttachments = list;
            this.this$0 = workfilePhotosController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$workFileAttachments, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<WorkFileAttachment> list = this.$workFileAttachments;
            WorkfilePhotosController workfilePhotosController = this.this$0;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                workfilePhotosController.workfileBusinessLogic.updateAttachment((WorkFileAttachment) it.next());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object addAttachmentsToWorkfile(List<? extends WorkFileAttachment> list, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(list, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAttachmentQueuedError(Throwable throwable, String message) throws CCCBusinessLogicException {
        Tracer.traceError(throwable, message, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object tryQueueOnlineAttachment(WorkFileAttachment workFileAttachment, Continuation<? super IResult> continuation) throws Exception {
        C12061 c12061;
        if (continuation instanceof C12061) {
            c12061 = (C12061) continuation;
            if ((c12061.label & Integer.MIN_VALUE) != 0) {
                c12061.label -= Integer.MIN_VALUE;
            } else {
                c12061 = new C12061(continuation);
            }
        } else {
            c12061 = new C12061(continuation);
        }
        Object obj = c12061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12061.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c12061.L$0 = workFileAttachment;
                c12061.label = 1;
                Object objQueueOnlineAttachment = queueOnlineAttachment(workFileAttachment, c12061);
                return objQueueOnlineAttachment == coroutine_suspended ? coroutine_suspended : objQueueOnlineAttachment;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Exception exc = (Exception) c12061.L$1;
            ResultKt.throwOnFailure(obj);
            throw exc;
        } catch (Exception e) {
            Exception exc2 = e;
            if (ExceptionUtilExtensions.INSTANCE.isNetworkError(exc2) || ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(exc2)) {
                c12061.L$0 = SpillingKt.nullOutSpilledVariable(workFileAttachment);
                c12061.L$1 = SpillingKt.nullOutSpilledVariable(e);
                c12061.label = 2;
                Object objQueueOfflineAttachmentAsync = queueOfflineAttachmentAsync(workFileAttachment, c12061);
                if (objQueueOfflineAttachmentAsync != coroutine_suspended) {
                    return objQueueOfflineAttachmentAsync;
                }
            } else {
                c12061.L$0 = SpillingKt.nullOutSpilledVariable(workFileAttachment);
                c12061.L$1 = e;
                c12061.label = 3;
                if (removeAttachmentFromWorkfile(workFileAttachment, c12061) != coroutine_suspended) {
                    throw e;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$queueOnlineAttachment$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotosController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/app/async/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$queueOnlineAttachment$2", f = "WorkfilePhotosController.kt", i = {0, 1, 1}, l = {319, 323}, m = "invokeSuspend", n = {"request", "request", "apiResult"}, nl = {321, 324}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class C12002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result>, Object> {
        final /* synthetic */ WorkFileAttachment $workFileAttachment;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12002(WorkFileAttachment workFileAttachment, Continuation<? super C12002> continuation) {
            super(2, continuation);
            this.$workFileAttachment = workFileAttachment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfilePhotosController.this.new C12002(this.$workFileAttachment, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result> continuation) {
            return ((C12002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AttachmentRequests attachmentRequests;
            ApiResult apiResult;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                attachmentRequests = new AttachmentRequests(WorkfilePhotosController.this.getWorkfile().getId(), CollectionsKt.listOf(this.$workFileAttachment));
                this.L$0 = SpillingKt.nullOutSpilledVariable(attachmentRequests);
                this.label = 1;
                obj = WorkfilePhotosController.this.attachmentService.importPhotosAsync(attachmentRequests, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                attachmentRequests = (AttachmentRequests) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                apiResult = (ApiResult) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            return new Result(null, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()));
            ApiResult apiResult2 = (ApiResult) obj;
            boolean zHasError = apiResult2.hasError();
            WorkfilePhotosController workfilePhotosController = WorkfilePhotosController.this;
            if (zHasError) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(attachmentRequests);
                this.L$1 = apiResult2;
                this.label = 2;
                if (workfilePhotosController.removeAttachmentFromWorkfile(this.$workFileAttachment, this) != coroutine_suspended) {
                    apiResult = apiResult2;
                    return new Result(null, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()));
                }
                return coroutine_suspended;
            }
            workfilePhotosController.onAttachmentQueuedSuccess(this.$workFileAttachment);
            return new Result(null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queueOnlineAttachment(WorkFileAttachment workFileAttachment, Continuation<? super IResult> continuation) throws CCCBusinessLogicException {
        return BuildersKt.withContext(Dispatchers.getDefault(), new C12002(workFileAttachment, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object queueOfflineAttachmentAsync(WorkFileAttachment workFileAttachment, Continuation<? super IResult> continuation) throws CCCBusinessLogicException {
        C11991 c11991;
        if (continuation instanceof C11991) {
            c11991 = (C11991) continuation;
            if ((c11991.label & Integer.MIN_VALUE) != 0) {
                c11991.label -= Integer.MIN_VALUE;
            } else {
                c11991 = new C11991(continuation);
            }
        } else {
            c11991 = new C11991(continuation);
        }
        Object obj = c11991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11991.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AttachmentService attachmentService = this.attachmentService;
                c11991.L$0 = workFileAttachment;
                c11991.label = 1;
                if (attachmentService.queueAttachmentAsync(workFileAttachment, c11991) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                workFileAttachment = (WorkFileAttachment) c11991.L$0;
                ResultKt.throwOnFailure(obj);
            }
            onAttachmentQueuedSuccess(workFileAttachment);
        } catch (Exception e) {
            onAttachmentQueuedError(e, "queueOfflineAttachmentAsync failed");
        }
        return new Result(null, null);
    }

    private final String generateAttachmentLabel(Integer index) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(this.isUserTechnician ? "Tech Photo %02d" : "Photo %02d", Arrays.copyOf(new Object[]{index}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String generateNextAttachmentLabel() {
        return generateAttachmentLabel(Integer.valueOf(getNextUnclassifiedAttachmentIndex()));
    }

    private final int getNextUnclassifiedAttachmentIndex() {
        return this.workfileBusinessLogic.getUnclassifiedAttachments().size() + 1;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        owner.getLifecycleRegistry().removeObserver(this);
    }

    static /* synthetic */ Job displayError$default(WorkfilePhotosController workfilePhotosController, Throwable th, String str, int i, Object obj) {
        if ((i & 2) != 0 && (str = th.getMessage()) == null) {
            str = th.toString();
        }
        return workfilePhotosController.displayError(th, str);
    }

    private final Job displayError(final Throwable error, final String message) {
        final Throwable thUnwrapExceptionToTypes = ExceptionUtilKt.INSTANCE.unwrapExceptionToTypes(error, Reflection.getOrCreateKotlinClass(InvalidServerSessionException.class));
        if (!ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(thUnwrapExceptionToTypes)) {
            thUnwrapExceptionToTypes = null;
        }
        return BuildersKt__Builders_commonKt.launch$default(this, this.dispatcher.main(), null, new LifecycleAwareSuspendBlock(this.lifecycle, null, new Function0() { // from class: com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotosController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfilePhotosController.displayError$lambda$0(this.f$0, thUnwrapExceptionToTypes, error, message);
            }
        }, 2, null).getBlock(), 2, null);
    }

    static final Unit displayError$lambda$0(WorkfilePhotosController workfilePhotosController, Throwable th, Throwable th2, String str) {
        ApplicationDialog applicationDialog = workfilePhotosController.appDialog;
        if (th == null) {
            th = th2;
        }
        applicationDialog.displayError(th, str);
        return Unit.INSTANCE;
    }
}
