package com.cccis.framework.camera;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.net.Uri;
import android.os.Bundle;
import android.transition.ChangeBounds;
import android.transition.ChangeImageTransform;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.cccis.framework.camera.core.CCCCameraException;
import com.cccis.framework.camera.core.CameraCaptureState;
import com.cccis.framework.camera.core.CameraError;
import com.cccis.framework.camera.core.CameraFocusState;
import com.cccis.framework.camera.core.CannotWriteToDisk;
import com.cccis.framework.camera.core.ExposureSettings;
import com.cccis.framework.camera.core.FlashMode;
import com.cccis.framework.camera.core.ICameraController;
import com.cccis.framework.camera.core.ICameraControllerDelegate;
import com.cccis.framework.camera.core.ICameraKt;
import com.cccis.framework.camera.core.ICameraPermissionDelegate;
import com.cccis.framework.camera.core.ICameraSettings;
import com.cccis.framework.camera.core.ICameraSettingsKt;
import com.cccis.framework.camera.core.ShutterState;
import com.cccis.framework.camera.core.SurfaceContainerView;
import com.cccis.framework.camera.core.TakePhotoResult;
import com.cccis.framework.camera.core.camera1.Camera1Controller;
import com.cccis.framework.camera.core.camera1.Camera1Manager;
import com.cccis.framework.camera.core.camera1.Camera1Settings;
import com.cccis.framework.camera.core.camera2.CameraUtil;
import com.cccis.framework.camera.databinding.CameraViewBinding;
import com.cccis.framework.camera.ui.CameraControls;
import com.cccis.framework.camera.ui.ICameraControlsDelegate;
import com.cccis.framework.camera.ui.ZoomControl;
import com.cccis.framework.camera.ui.ZoomDisplayItem;
import com.cccis.framework.camera.ui.thumbnails.CameraThumbnailsFragment;
import com.cccis.framework.camera.ui.thumbnails.ThumbnailViewModel;
import com.cccis.framework.camera.ui.thumbnails.TrackableObject;
import com.cccis.framework.core.android.base.Activity_UtilKt;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.cccis.framework.core.android.net.UriPair;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.AnimationUtil;
import com.cccis.framework.core.android.tools.FileUtil;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.core.android.videoCapture.camera.open.CameraFacing;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.extensions.View_UtilKt;
import com.cccis.framework.core.common.system.Guid;
import com.cccis.framework.core.common.tools.ConcurrencyUtilKt;
import com.cccis.framework.core.common.tools.DeferredWork;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.GuidanceKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: compiled from: CameraFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0088\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000  \u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004\u009f\u0002 \u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010I\u001a\u00020JH\u0014J\b\u0010V\u001a\u00020'H\u0004J.\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0086\u00012\b\u0010\u0090\u0001\u001a\u00030\u0091\u00012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0016J\b\u0010\u0096\u0001\u001a\u00030\u0097\u0001J\u0011\u0010\u0098\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u0099\u0001\u001a\u00020tJ\u0016\u0010\u009a\u0001\u001a\u00030\u0097\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0016J\u0014\u0010\u009b\u0001\u001a\u00030\u0097\u00012\b\u0010\u009c\u0001\u001a\u00030\u0095\u0001H\u0016J\n\u0010\u009d\u0001\u001a\u00030\u0097\u0001H\u0004J\n\u0010\u009e\u0001\u001a\u00030\u0097\u0001H\u0004J\u0011\u0010\u009f\u0001\u001a\u00030\u0097\u00012\u0007\u0010 \u0001\u001a\u00020JJ\n\u0010¡\u0001\u001a\u00030\u0097\u0001H\u0014J\u0016\u0010¢\u0001\u001a\u00030\u0097\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0017J\t\u0010£\u0001\u001a\u00020'H\u0002J\n\u0010¤\u0001\u001a\u00030\u0097\u0001H\u0016J\n\u0010¥\u0001\u001a\u00030\u0086\u0001H\u0002J\u0014\u0010ª\u0001\u001a\u00030\u0097\u00012\b\u0010«\u0001\u001a\u00030¬\u0001H\u0016J\u0014\u0010\u00ad\u0001\u001a\u00030\u0097\u00012\b\u0010«\u0001\u001a\u00030®\u0001H\u0016J\t\u0010¯\u0001\u001a\u00020'H\u0002J\u0013\u0010°\u0001\u001a\u00030\u0097\u00012\u0007\u0010±\u0001\u001a\u00020JH\u0016J-\u0010²\u0001\u001a\u00030\u0097\u00012\u0007\u0010±\u0001\u001a\u00020J2\u0007\u0010³\u0001\u001a\u00020'2\t\u0010´\u0001\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0003\u0010µ\u0001J\u0011\u0010¶\u0001\u001a\u00030\u0097\u0001H\u0096@¢\u0006\u0003\u0010·\u0001J\u0013\u0010¸\u0001\u001a\u00030\u0097\u00012\u0007\u0010¹\u0001\u001a\u00020JH\u0004J\n\u0010º\u0001\u001a\u00030\u0097\u0001H\u0002J\u0019\u0010»\u0001\u001a\u00030\u0097\u00012\r\u0010¼\u0001\u001a\b0½\u0001j\u0003`¾\u0001H\u0016J\n\u0010À\u0001\u001a\u00030\u0097\u0001H\u0002J\n\u0010Ç\u0001\u001a\u00030\u0097\u0001H\u0002J\t\u0010Ë\u0001\u001a\u00020'H\u0002J\u001c\u0010Ì\u0001\u001a\u00020J2\u000b\b\u0002\u0010Í\u0001\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0003\u0010Î\u0001J/\u0010Ï\u0001\u001a\u00030\u0097\u00012\u0007\u0010±\u0001\u001a\u00020J2\u0007\u0010Ð\u0001\u001a\u00020J2\u000b\b\u0002\u0010´\u0001\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0003\u0010Ñ\u0001J\u001a\u0010Ò\u0001\u001a\n\u0012\u0005\u0012\u00030Ô\u00010Ó\u00012\u0007\u0010Õ\u0001\u001a\u00020tH\u0002J\n\u0010Ö\u0001\u001a\u00030\u0097\u0001H\u0002J\n\u0010×\u0001\u001a\u00030\u0097\u0001H\u0016J\n\u0010Ø\u0001\u001a\u00030\u0097\u0001H\u0016J\n\u0010Ù\u0001\u001a\u00030\u0097\u0001H\u0016J\n\u0010Ü\u0001\u001a\u00030\u0097\u0001H\u0016J\u0014\u0010Ý\u0001\u001a\u00030\u0097\u00012\b\u0010Þ\u0001\u001a\u00030\u0086\u0001H\u0002J\u0013\u0010ß\u0001\u001a\u00030\u0097\u00012\u0007\u0010à\u0001\u001a\u00020JH\u0016J\u0012\u0010á\u0001\u001a\u00030\u0097\u00012\u0006\u00108\u001a\u000209H\u0016J\u0014\u0010â\u0001\u001a\u0004\u0018\u00010 2\u0007\u0010ã\u0001\u001a\u00020tH\u0016J\n\u0010ä\u0001\u001a\u00030\u0097\u0001H\u0016J\b\u0010è\u0001\u001a\u00030\u0097\u0001J\u0011\u0010é\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ë\u00010ê\u0001J\n\u0010í\u0001\u001a\u00030\u0097\u0001H\u0016J\u0015\u0010î\u0001\u001a\u00030\u0097\u00012\t\u0010ï\u0001\u001a\u0004\u0018\u00010 H\u0002J\u001b\u0010ð\u0001\u001a\u0005\u0018\u00010\u0097\u00012\u0007\u0010ñ\u0001\u001a\u00020JH\u0004¢\u0006\u0003\u0010ò\u0001J\u0014\u0010ó\u0001\u001a\u00030\u0097\u00012\b\u0010ô\u0001\u001a\u00030õ\u0001H\u0014JB\u0010ö\u0001\u001a\u00030\u0097\u00012\t\u0010÷\u0001\u001a\u0004\u0018\u00010 2$\u0010ø\u0001\u001a\u001f\u0012\f\u0012\n\u0012\u0005\u0012\u00030û\u00010ú\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030û\u00010ú\u00010ù\u0001H\u0094@¢\u0006\u0003\u0010ü\u0001J\u001e\u0010\u0080\u0002\u001a\u00030\u0097\u00012\b\u0010\u0081\u0002\u001a\u00030\u0082\u00022\b\u0010\u0083\u0002\u001a\u00030\u0084\u0002H\u0014J$\u0010\u0089\u0002\u001a\u00030\u0097\u00012\u0007\u0010\u008a\u0002\u001a\u00020 2\b\u0010\u008b\u0002\u001a\u00030\u008c\u0002H\u0094@¢\u0006\u0003\u0010\u008d\u0002J\n\u0010\u008e\u0002\u001a\u00030\u0097\u0001H\u0002J\u001b\u0010\u008f\u0002\u001a\u00030\u0090\u00022\b\u0010\u0091\u0002\u001a\u00030\u0082\u0002H\u0084@¢\u0006\u0003\u0010\u0092\u0002J\u0014\u0010\u0093\u0002\u001a\u00030\u0097\u00012\b\u0010\u0094\u0002\u001a\u00030\u0095\u0002H\u0016J\u0014\u0010\u0096\u0002\u001a\u00030\u0097\u00012\b\u0010\u0097\u0002\u001a\u00030\u0098\u0002H\u0016J\u0013\u0010\u0099\u0002\u001a\u0005\u0018\u00010\u008c\u0002H\u0084@¢\u0006\u0003\u0010·\u0001J7\u0010\u009a\u0002\u001a\u00030\u0097\u00012$\u0010ø\u0001\u001a\u001f\u0012\f\u0012\n\u0012\u0005\u0012\u00030û\u00010ú\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030û\u00010ú\u00010ù\u0001H\u0082@¢\u0006\u0003\u0010\u009b\u0002J\u0013\u0010\u009c\u0002\u001a\u00030\u0097\u00012\u0007\u0010\u009d\u0002\u001a\u000209H\u0004J\n\u0010\u009e\u0002\u001a\u00030\u0097\u0001H\u0016R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010(\"\u0004\b3\u0010*R\u0014\u00104\u001a\u00020'8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b5\u0010(R\u0014\u00106\u001a\u00020'8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b7\u0010(R\u001c\u00108\u001a\u0004\u0018\u000109X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001b\u0010>\u001a\u00020?8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b@\u0010AR\u001d\u0010D\u001a\u0004\u0018\u00010E8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bH\u0010C\u001a\u0004\bF\u0010GR\u001b\u0010K\u001a\u00020L8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bO\u0010C\u001a\u0004\bM\u0010NR\u001c\u0010P\u001a\u0004\u0018\u00010QX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020'X\u0094D¢\u0006\b\n\u0000\u001a\u0004\bX\u0010(R\u0014\u0010Y\u001a\b\u0012\u0002\b\u0003\u0018\u00010ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010[\u001a\b\u0012\u0002\b\u0003\u0018\u00010ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\\\u001a\u0004\u0018\u00010]X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020_X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010`\u001a\u00020a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0011\u0010d\u001a\u00020J8F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010g\u001a\b\u0012\u0004\u0012\u00020J0hX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010i\u001a\u00020jX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u0013\u0010o\u001a\u0004\u0018\u00010p8F¢\u0006\u0006\u001a\u0004\bq\u0010rR\u001a\u0010s\u001a\u00020tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0013\u0010y\u001a\u0004\u0018\u00010z8F¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0015\u0010}\u001a\u00020~8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0015\u0010\u0081\u0001\u001a\u00030\u0082\u00018F¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0015\u0010\u0085\u0001\u001a\u00030\u0086\u00018F¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0015\u0010\u0089\u0001\u001a\u00030\u0086\u00018F¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u0088\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u008c\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010¦\u0001\u001a\u0005\u0018\u00010§\u00018DX\u0084\u0004¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001R\u000f\u0010¿\u0001\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010Á\u0001\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\bÃ\u0001\u0010C\u001a\u0005\bÂ\u0001\u0010fR\u001e\u0010Ä\u0001\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\bÆ\u0001\u0010C\u001a\u0005\bÅ\u0001\u0010fR\u000f\u0010È\u0001\u001a\u00020JX\u0082D¢\u0006\u0002\n\u0000R\u000f\u0010É\u0001\u001a\u00020JX\u0082D¢\u0006\u0002\n\u0000R\u000f\u0010Ê\u0001\u001a\u00020JX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010Ú\u0001\u001a\u00030Û\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010å\u0001\u001a\u00030Û\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bæ\u0001\u0010ç\u0001R\u0015\u0010ì\u0001\u001a\u00030Û\u0001¢\u0006\n\n\u0000\u001a\u0006\bì\u0001\u0010ç\u0001R\u001f\u0010ý\u0001\u001a\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030Z0Ó\u0001¢\u0006\n\n\u0000\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u0018\u0010\u0085\u0002\u001a\u00030\u0086\u0002X\u0084\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002¨\u0006¡\u0002"}, d2 = {"Lcom/cccis/framework/camera/CameraFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/cccis/framework/camera/ui/ICameraControlsDelegate;", "Lcom/cccis/framework/camera/core/ICameraControllerDelegate;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "parameterCache", "Lcom/cccis/framework/camera/CameraParameterCache;", "getParameterCache", "()Lcom/cccis/framework/camera/CameraParameterCache;", "setParameterCache", "(Lcom/cccis/framework/camera/CameraParameterCache;)V", "appSettings", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "getAppSettings", "()Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "setAppSettings", "(Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;)V", "permissionManager", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "getPermissionManager", "()Lcom/cccis/framework/core/android/security/IPermissionManager;", "setPermissionManager", "(Lcom/cccis/framework/core/android/security/IPermissionManager;)V", "permissionDelegate", "Lcom/cccis/framework/camera/core/ICameraPermissionDelegate;", "getPermissionDelegate", "()Lcom/cccis/framework/camera/core/ICameraPermissionDelegate;", "setPermissionDelegate", "(Lcom/cccis/framework/camera/core/ICameraPermissionDelegate;)V", "cameraIdKey", "", CameraActivityKt.EXTRA_PHOTO_TITLE, "getPhotoTitle", "()Ljava/lang/String;", "setPhotoTitle", "(Ljava/lang/String;)V", "isMultiShot", "", "()Z", "setMultiShot", "(Z)V", "imageOutputUri", "Landroid/net/Uri;", "getImageOutputUri", "()Landroid/net/Uri;", "setImageOutputUri", "(Landroid/net/Uri;)V", CameraActivityKt.EXTRA_DISPLAY_THUMBNAILS, "getShouldDisplayThumbnails", "setShouldDisplayThumbnails", "shouldDisplayPhotoCountLabel", "getShouldDisplayPhotoCountLabel", "shouldDismissAfterPhotoTaken", "getShouldDismissAfterPhotoTaken", "flashMode", "Lcom/cccis/framework/camera/core/FlashMode;", "getFlashMode", "()Lcom/cccis/framework/camera/core/FlashMode;", "setFlashMode", "(Lcom/cccis/framework/camera/core/FlashMode;)V", "cameraController", "Lcom/cccis/framework/camera/core/ICameraController;", "getCameraController", "()Lcom/cccis/framework/camera/core/ICameraController;", "cameraController$delegate", "Lkotlin/Lazy;", "cameraControls", "Lcom/cccis/framework/camera/ui/CameraControls;", "getCameraControls", "()Lcom/cccis/framework/camera/ui/CameraControls;", "cameraControls$delegate", "getCameraControlsLayoutId", "", "thumbnailList", "Lcom/cccis/framework/camera/ui/thumbnails/CameraThumbnailsFragment;", "getThumbnailList", "()Lcom/cccis/framework/camera/ui/thumbnails/CameraThumbnailsFragment;", "thumbnailList$delegate", "viewBinding", "Lcom/cccis/framework/camera/databinding/CameraViewBinding;", "getViewBinding", "()Lcom/cccis/framework/camera/databinding/CameraViewBinding;", "setViewBinding", "(Lcom/cccis/framework/camera/databinding/CameraViewBinding;)V", "shouldExecuteAnimations", "shouldLogCameraParameters", "getShouldLogCameraParameters", "saveAttachmentsDeferred", "Lkotlinx/coroutines/Deferred;", "takePhotoDeferred", "lastThumbnailTaken", "Lcom/cccis/framework/camera/ui/thumbnails/ThumbnailViewModel;", "job", "Lkotlinx/coroutines/CompletableJob;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "numberPhotosTaken", "getNumberPhotosTaken", "()I", "liveCounter", "Landroidx/lifecycle/MutableLiveData;", "photosCaptured", "Ljava/util/concurrent/atomic/AtomicInteger;", "getPhotosCaptured", "()Ljava/util/concurrent/atomic/AtomicInteger;", "setPhotosCaptured", "(Ljava/util/concurrent/atomic/AtomicInteger;)V", "duration", "", "getDuration", "()Ljava/lang/Long;", "currentLux", "", "getCurrentLux", "()F", "setCurrentLux", "(F)V", "capturedImageView", "Landroid/widget/ImageView;", "getCapturedImageView", "()Landroid/widget/ImageView;", "surfaceView", "Landroid/view/SurfaceView;", "getSurfaceView", "()Landroid/view/SurfaceView;", "textureView", "Landroid/view/TextureView;", "getTextureView", "()Landroid/view/TextureView;", "shutterAnimationView", "Landroid/view/View;", "getShutterAnimationView", "()Landroid/view/View;", "viewFinder", "getViewFinder", "surfaceViewContainer", "Lcom/cccis/framework/camera/core/SurfaceContainerView;", "getSurfaceViewContainer", "()Lcom/cccis/framework/camera/core/SurfaceContainerView;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onVolumePressed", "", "onLuxChanged", "lux", "onViewStateRestored", "onSaveInstanceState", "outState", "incrementPhotoCaptured", "decrementPhotoCaptured", "setPhotoCaptured", "value", "observeLivePhotoCounter", "onActivityCreated", "isCamera1", "onResume", "getPreviewLayer", "cameraToolbarHost", "Lcom/cccis/framework/camera/ICameraToolbarHost;", "getCameraToolbarHost", "()Lcom/cccis/framework/camera/ICameraToolbarHost;", "onShutterStateChanged", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/cccis/framework/camera/core/ShutterState;", "onCameraCaptureStateChanged", "Lcom/cccis/framework/camera/core/CameraCaptureState;", "shouldSimulateSelfieFlash", "onCameraClosed", "cameraId", "onCameraOpened", "isFlashSupported", "shouldResetZoom", "(IZLjava/lang/Boolean;)V", "onCameraReadyForPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismissCamera", "activityResult", "configureSurfaceViewFrame", "onCameraError", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "initializedCameraControls", "initCameraControls", "scaledMaxExposure", "getScaledMaxExposure", "scaledMaxExposure$delegate", "scaledDefaultExposure", "getScaledDefaultExposure", "scaledDefaultExposure$delegate", "initExposureControl", "normalZoom", "wideAngleEnabledZoom", "wideAngleSupportedZoom", "supportsWideAngleLens", "getInitialZoom", "shouldReset", "(Ljava/lang/Boolean;)I", "initZoomControl", "defaultZoom", "(IILjava/lang/Boolean;)V", "createZoomDisplayMap", "", "Lcom/cccis/framework/camera/ui/ZoomDisplayItem;", "maxZoom", "resetFocus", "onPause", "onDestroy", "onAutoFocusReset", "isAnimatingCameraFlip", "Ljava/util/concurrent/atomic/AtomicBoolean;", "onSwitchFrontOrBackCamera", "cameraFlipAnimation", Promotion.ACTION_VIEW, "onExposureCompensationChanged", "exposureCompenstation", "onFlashModeChanged", "onZoomLevelChanged", "zoom", "onResetZoom", "rushTermination", "getRushTermination$FrameworkCamera", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setExitOverrides", "checkTakePhotoStatus", "Lcom/cccis/framework/core/common/tools/DeferredWork;", "", "isTakingPhoto", "onShutterReleased", "logCameraParameters", "flattenedParams", "updatePhotoCounter", "count", "(I)Lkotlin/Unit;", "onTakePhotoError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/framework/camera/core/CameraError;", "onAfterProcessImage", "attachmentGuid", "images", "Lkotlin/Pair;", "Lcom/cccis/framework/camera/ui/thumbnails/TrackableObject;", "Landroid/graphics/Bitmap;", "(Ljava/lang/String;Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photosPendingSave", "getPhotosPendingSave", "()Ljava/util/List;", "onTakePhotoSuccess", "imageBytes", "", "result", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "multishotThreadContext", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "getMultishotThreadContext", "()Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "onMultiShotPhotoCaptured", "photoGuid", "imageUri", "Lcom/cccis/framework/core/android/net/UriPair;", "(Ljava/lang/String;Lcom/cccis/framework/core/android/net/UriPair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSinglePhotoCaptured", "saveImageToDisk", "Lcom/cccis/framework/camera/CameraFragment$SaveImageResult;", "bytes", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAutoFocusStateChanged", "focusState", "Lcom/cccis/framework/camera/core/CameraFocusState;", "onFocalPointChanged", "focalPoint", "Landroid/graphics/PointF;", "getNextImageUri", "renderImageToThumbnailTransition", "(Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreFlashModeState", "mode", "onDestroyView", "SaveImageResult", "Companion", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CameraFragment extends Fragment implements ICameraControlsDelegate, ICameraControllerDelegate, CoroutineScope {
    private static final String FLASH_MODE_SAVED_STATE_KEY = "flashState";

    @Inject
    public ApplicationSettingsService appSettings;
    private float currentLux;
    private FlashMode flashMode;
    private Uri imageOutputUri;
    private boolean initializedCameraControls;
    private boolean isMultiShot;
    private ThumbnailViewModel lastThumbnailTaken;
    private final int normalZoom;

    @Inject
    public CameraParameterCache parameterCache;

    @Inject
    public ICameraPermissionDelegate permissionDelegate;

    @Inject
    public IPermissionManager permissionManager;
    private String photoTitle;
    private Deferred<?> saveAttachmentsDeferred;
    private boolean shouldDisplayThumbnails;
    private final boolean shouldLogCameraParameters;
    private Deferred<?> takePhotoDeferred;
    private CameraViewBinding viewBinding;
    private final int wideAngleEnabledZoom;
    private final String cameraIdKey = "CAMERA_ID_KEY";

    /* JADX INFO: renamed from: cameraController$delegate, reason: from kotlin metadata */
    private final Lazy cameraController = LazyKt.lazy(new Function0() { // from class: com.cccis.framework.camera.CameraFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CameraFragment.cameraController_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: cameraControls$delegate, reason: from kotlin metadata */
    private final Lazy cameraControls = LazyKt.lazy(new Function0() { // from class: com.cccis.framework.camera.CameraFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CameraFragment.cameraControls_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: thumbnailList$delegate, reason: from kotlin metadata */
    private final Lazy thumbnailList = LazyKt.lazy(new Function0() { // from class: com.cccis.framework.camera.CameraFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CameraFragment.thumbnailList_delegate$lambda$0(this.f$0);
        }
    });
    private final CompletableJob job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
    private final MutableLiveData<Integer> liveCounter = new MutableLiveData<>();
    private AtomicInteger photosCaptured = new AtomicInteger(0);

    /* JADX INFO: renamed from: scaledMaxExposure$delegate, reason: from kotlin metadata */
    private final Lazy scaledMaxExposure = LazyKt.lazy(new Function0() { // from class: com.cccis.framework.camera.CameraFragment$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(CameraFragment.scaledMaxExposure_delegate$lambda$0(this.f$0));
        }
    });

    /* JADX INFO: renamed from: scaledDefaultExposure$delegate, reason: from kotlin metadata */
    private final Lazy scaledDefaultExposure = LazyKt.lazy(new Function0() { // from class: com.cccis.framework.camera.CameraFragment$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(CameraFragment.scaledDefaultExposure_delegate$lambda$0(this.f$0));
        }
    });
    private final int wideAngleSupportedZoom = 1;
    private final AtomicBoolean isAnimatingCameraFlip = new AtomicBoolean(false);
    private final AtomicBoolean rushTermination = new AtomicBoolean(false);
    private final AtomicBoolean isTakingPhoto = new AtomicBoolean(false);
    private final List<Deferred<?>> photosPendingSave = new ArrayList();
    private final ExecutorCoroutineDispatcher multishotThreadContext = ConcurrencyUtilKt.singleThreadDispatcher();

    protected Object onAfterProcessImage(String str, Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair, Continuation<? super Unit> continuation) {
        return onAfterProcessImage$suspendImpl(this, str, pair, continuation);
    }

    public Object onCameraReadyForPreview(Continuation<? super Unit> continuation) {
        return onCameraReadyForPreview$suspendImpl(this, continuation);
    }

    protected Object onMultiShotPhotoCaptured(String str, UriPair uriPair, Continuation<? super Unit> continuation) {
        return onMultiShotPhotoCaptured$suspendImpl(this, str, uriPair, continuation);
    }

    public final CameraParameterCache getParameterCache() {
        CameraParameterCache cameraParameterCache = this.parameterCache;
        if (cameraParameterCache != null) {
            return cameraParameterCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parameterCache");
        return null;
    }

    public final void setParameterCache(CameraParameterCache cameraParameterCache) {
        Intrinsics.checkNotNullParameter(cameraParameterCache, "<set-?>");
        this.parameterCache = cameraParameterCache;
    }

    public final ApplicationSettingsService getAppSettings() {
        ApplicationSettingsService applicationSettingsService = this.appSettings;
        if (applicationSettingsService != null) {
            return applicationSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appSettings");
        return null;
    }

    public final void setAppSettings(ApplicationSettingsService applicationSettingsService) {
        Intrinsics.checkNotNullParameter(applicationSettingsService, "<set-?>");
        this.appSettings = applicationSettingsService;
    }

    public final IPermissionManager getPermissionManager() {
        IPermissionManager iPermissionManager = this.permissionManager;
        if (iPermissionManager != null) {
            return iPermissionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionManager");
        return null;
    }

    public final void setPermissionManager(IPermissionManager iPermissionManager) {
        Intrinsics.checkNotNullParameter(iPermissionManager, "<set-?>");
        this.permissionManager = iPermissionManager;
    }

    public final ICameraPermissionDelegate getPermissionDelegate() {
        ICameraPermissionDelegate iCameraPermissionDelegate = this.permissionDelegate;
        if (iCameraPermissionDelegate != null) {
            return iCameraPermissionDelegate;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionDelegate");
        return null;
    }

    public final void setPermissionDelegate(ICameraPermissionDelegate iCameraPermissionDelegate) {
        Intrinsics.checkNotNullParameter(iCameraPermissionDelegate, "<set-?>");
        this.permissionDelegate = iCameraPermissionDelegate;
    }

    public final String getPhotoTitle() {
        return this.photoTitle;
    }

    public final void setPhotoTitle(String str) {
        this.photoTitle = str;
    }

    /* JADX INFO: renamed from: isMultiShot, reason: from getter */
    public final boolean getIsMultiShot() {
        return this.isMultiShot;
    }

    public final void setMultiShot(boolean z) {
        this.isMultiShot = z;
    }

    public final Uri getImageOutputUri() {
        return this.imageOutputUri;
    }

    public final void setImageOutputUri(Uri uri) {
        this.imageOutputUri = uri;
    }

    public final boolean getShouldDisplayThumbnails() {
        return this.shouldDisplayThumbnails;
    }

    public final void setShouldDisplayThumbnails(boolean z) {
        this.shouldDisplayThumbnails = z;
    }

    /* JADX INFO: renamed from: getShouldDisplayPhotoCountLabel, reason: from getter */
    protected boolean getShouldDisplayThumbnails() {
        return this.shouldDisplayThumbnails;
    }

    protected final boolean getShouldDismissAfterPhotoTaken() {
        return !this.isMultiShot;
    }

    protected final FlashMode getFlashMode() {
        return this.flashMode;
    }

    protected final void setFlashMode(FlashMode flashMode) {
        this.flashMode = flashMode;
    }

    protected final ICameraController getCameraController() {
        return (ICameraController) this.cameraController.getValue();
    }

    static final Camera1Controller cameraController_delegate$lambda$0(CameraFragment cameraFragment) {
        Context contextRequireContext = cameraFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new Camera1Controller(contextRequireContext, cameraFragment, cameraFragment.getAppSettings(), cameraFragment.getPermissionManager(), cameraFragment.getPermissionDelegate());
    }

    protected CameraControls getCameraControls() {
        return (CameraControls) this.cameraControls.getValue();
    }

    static final CameraControls cameraControls_delegate$lambda$0(CameraFragment cameraFragment) {
        return (CameraControls) cameraFragment.getChildFragmentManager().findFragmentById(cameraFragment.getCameraControlsLayoutId());
    }

    protected int getCameraControlsLayoutId() {
        return R.id.cameraControls;
    }

    static final CameraThumbnailsFragment thumbnailList_delegate$lambda$0(CameraFragment cameraFragment) {
        Fragment fragmentFindFragmentById = cameraFragment.getChildFragmentManager().findFragmentById(R.id.thumbnailsFragment);
        Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type com.cccis.framework.camera.ui.thumbnails.CameraThumbnailsFragment");
        return (CameraThumbnailsFragment) fragmentFindFragmentById;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final CameraThumbnailsFragment getThumbnailList() {
        return (CameraThumbnailsFragment) this.thumbnailList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final CameraViewBinding getViewBinding() {
        return this.viewBinding;
    }

    protected final void setViewBinding(CameraViewBinding cameraViewBinding) {
        this.viewBinding = cameraViewBinding;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean shouldExecuteAnimations() {
        return !this.rushTermination.get();
    }

    protected boolean getShouldLogCameraParameters() {
        return this.shouldLogCameraParameters;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.job.plus(Dispatchers.getMain());
    }

    public final int getNumberPhotosTaken() {
        return getThumbnailList().getNumberPhotosTaken();
    }

    public final AtomicInteger getPhotosCaptured() {
        return this.photosCaptured;
    }

    public final void setPhotosCaptured(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.photosCaptured = atomicInteger;
    }

    public final Long getDuration() {
        return getThumbnailList().endShooting();
    }

    public final float getCurrentLux() {
        return this.currentLux;
    }

    public final void setCurrentLux(float f) {
        this.currentLux = f;
    }

    public final ImageView getCapturedImageView() {
        CameraViewBinding cameraViewBinding = this.viewBinding;
        if (cameraViewBinding != null) {
            return cameraViewBinding.capturedImageView;
        }
        return null;
    }

    public SurfaceView getSurfaceView() {
        CameraViewBinding cameraViewBinding = this.viewBinding;
        Intrinsics.checkNotNull(cameraViewBinding);
        SurfaceView surfaceView = cameraViewBinding.surfaceView;
        Intrinsics.checkNotNullExpressionValue(surfaceView, "surfaceView");
        return surfaceView;
    }

    public final TextureView getTextureView() {
        CameraViewBinding cameraViewBinding = this.viewBinding;
        TextureView textureView = cameraViewBinding != null ? cameraViewBinding.textureView : null;
        Intrinsics.checkNotNull(textureView);
        return textureView;
    }

    public final View getShutterAnimationView() {
        CameraControls cameraControls = getCameraControls();
        View shutterAnimationView = cameraControls != null ? cameraControls.getShutterAnimationView() : null;
        Intrinsics.checkNotNull(shutterAnimationView);
        return shutterAnimationView;
    }

    public final View getViewFinder() {
        CameraControls cameraControls = getCameraControls();
        View viewFinder = cameraControls != null ? cameraControls.getViewFinder() : null;
        Intrinsics.checkNotNull(viewFinder);
        return viewFinder;
    }

    public SurfaceContainerView getSurfaceViewContainer() {
        CameraViewBinding cameraViewBinding = this.viewBinding;
        Intrinsics.checkNotNull(cameraViewBinding);
        SurfaceContainerView surfaceViewContainer = cameraViewBinding.surfaceViewContainer;
        Intrinsics.checkNotNullExpressionValue(surfaceViewContainer, "surfaceViewContainer");
        return surfaceViewContainer;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        CameraViewBinding cameraViewBinding = (CameraViewBinding) DataBindingUtil.inflate(inflater, R.layout.camera_view, container, false);
        this.viewBinding = cameraViewBinding;
        Intrinsics.checkNotNull(cameraViewBinding);
        return cameraViewBinding.getRoot();
    }

    public final void onVolumePressed() {
        onShutterReleased();
    }

    public final void onLuxChanged(float lux) {
        this.currentLux = lux;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            getCameraController().restoreCameraId(savedInstanceState.getInt(this.cameraIdKey, CameraFacing.BACK.ordinal()));
            int i = savedInstanceState.getInt(FLASH_MODE_SAVED_STATE_KEY, -1);
            if (i != -1) {
                restoreFlashModeState(ICameraSettingsKt.toFlashMode(i));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt(this.cameraIdKey, getCameraController().getCameraId());
        FlashMode flashMode = this.flashMode;
        if (flashMode != null) {
            outState.putInt(FLASH_MODE_SAVED_STATE_KEY, flashMode.toInt());
        }
        Tracer.traceInfo("Saved camera instance state", new Object[0]);
    }

    protected final void incrementPhotoCaptured() {
        this.liveCounter.postValue(Integer.valueOf(this.photosCaptured.incrementAndGet()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void decrementPhotoCaptured() {
        this.liveCounter.postValue(Integer.valueOf(this.photosCaptured.decrementAndGet()));
    }

    public final void setPhotoCaptured(int value) {
        this.photosCaptured.set(value);
        this.liveCounter.postValue(Integer.valueOf(value));
    }

    static final Unit observeLivePhotoCounter$lambda$0(CameraFragment cameraFragment, Integer num) {
        Intrinsics.checkNotNull(num);
        cameraFragment.updatePhotoCounter(num.intValue());
        return Unit.INSTANCE;
    }

    protected void observeLivePhotoCounter() {
        this.liveCounter.observe(getViewLifecycleOwner(), new CameraFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.framework.camera.CameraFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CameraFragment.observeLivePhotoCounter$lambda$0(this.f$0, (Integer) obj);
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setTitle("");
        }
        CameraControls cameraControls = getCameraControls();
        if (cameraControls != null) {
            cameraControls.setPhotoTitleVisibility(true);
            cameraControls.setPhotoTitle(this.photoTitle);
            cameraControls.setDelegate(this);
        }
        observeLivePhotoCounter();
        ICameraToolbarHost cameraToolbarHost = getCameraToolbarHost();
        if (cameraToolbarHost != null) {
            cameraToolbarHost.setPhotoCountLabelVisible(getShouldDisplayThumbnails());
        }
        if (this.shouldDisplayThumbnails) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.hide(getThumbnailList());
        fragmentTransactionBeginTransaction.commit();
    }

    private final boolean isCamera1() {
        return getCameraController() instanceof Camera1Controller;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Deferred<?> deferred = this.takePhotoDeferred;
        if (deferred != null) {
            Job.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
        }
        Tracer.traceInfo(getClass().getSimpleName() + "::OnResume", new Object[0]);
        try {
            getThumbnailList().beginShooting();
            getCameraController().openCamera(getPreviewLayer());
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to initialize Camera Preview.  camId: " + getCameraController().getCameraId(), new Object[0]);
        }
    }

    private final View getPreviewLayer() {
        return isCamera1() ? getSurfaceView() : getTextureView();
    }

    protected final ICameraToolbarHost getCameraToolbarHost() {
        return (ICameraToolbarHost) getActivity();
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onShutterStateChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onShutterStateChanged$1", f = "CameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ShutterState $state;
        int label;
        final /* synthetic */ CameraFragment this$0;

        /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onShutterStateChanged$1$WhenMappings */
        /* JADX INFO: compiled from: CameraFragment.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ShutterState.values().length];
                try {
                    iArr[ShutterState.Closed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ShutterState.Opening.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ShutterState.Opened.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12501(ShutterState shutterState, CameraFragment cameraFragment, Continuation<? super C12501> continuation) {
            super(2, continuation);
            this.$state = shutterState;
            this.this$0 = cameraFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12501(this.$state, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                int i = WhenMappings.$EnumSwitchMapping$0[this.$state.ordinal()];
                if (i == 1) {
                    this.this$0.getShutterAnimationView().setVisibility(4);
                } else if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.this$0.getShutterAnimationView().setVisibility(0);
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    final CameraFragment cameraFragment = this.this$0;
                    alphaAnimation.setAnimationListener(new BasicAnimationListener() { // from class: com.cccis.framework.camera.CameraFragment$onShutterStateChanged$1$animation$1$1
                        @Override // com.cccis.framework.camera.BasicAnimationListener, android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation) {
                            cameraFragment.getShutterAnimationView().setVisibility(4);
                            cameraFragment.getShutterAnimationView().setAlpha(1.0f);
                        }
                    });
                    alphaAnimation.setDuration(350L);
                    this.this$0.getShutterAnimationView().startAnimation(alphaAnimation);
                }
            } catch (Exception e) {
                Tracer.traceError(new CCCCameraException("An error occurred while handling onShutterStateChanged event", e, null, 4, null), "Failed to display shutter animation.  camId: " + this.this$0.getCameraController().getCameraId(), new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.framework.camera.core.ICameraControllerDelegate
    public void onShutterStateChanged(ShutterState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12501(state, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onCameraCaptureStateChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onCameraCaptureStateChanged$1", f = "CameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CameraCaptureState $state;
        int label;
        final /* synthetic */ CameraFragment this$0;

        /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onCameraCaptureStateChanged$1$WhenMappings */
        /* JADX INFO: compiled from: CameraFragment.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CameraCaptureState.values().length];
                try {
                    iArr[CameraCaptureState.ReadyToCapturePhoto.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CameraCaptureState.Previewing.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CameraCaptureState.WaitingAFLock.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CameraCaptureState.WaitingPrecapture.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CameraCaptureState.WaitingPreview.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[CameraCaptureState.WaitingNonPrecapture.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12451(CameraCaptureState cameraCaptureState, CameraFragment cameraFragment, Continuation<? super C12451> continuation) {
            super(2, continuation);
            this.$state = cameraCaptureState;
            this.this$0 = cameraFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12451(this.$state, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Button shutterButton;
            Button shutterButton2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Tracer.traceInfo("Camera captureState changed: " + this.$state.name(), new Object[0]);
                switch (WhenMappings.$EnumSwitchMapping$0[this.$state.ordinal()]) {
                    case 1:
                    case 2:
                        CameraControls cameraControls = this.this$0.getCameraControls();
                        if (cameraControls != null && (shutterButton = cameraControls.getShutterButton()) != null) {
                            shutterButton.setEnabled(true);
                        }
                        CameraControls cameraControls2 = this.this$0.getCameraControls();
                        if (cameraControls2 != null) {
                            cameraControls2.setTapToFocusEnabled(this.this$0.getCameraController().getCameraSettings().isAFAreasSupported());
                        }
                        FragmentActivity activity = this.this$0.getActivity();
                        if (activity != null) {
                            Activity_UtilKt.brightenScreen(activity, Boxing.boxFloat(0.7f));
                        }
                        break;
                    case 3:
                    case 4:
                        break;
                    case 5:
                    case 6:
                        CameraControls cameraControls3 = this.this$0.getCameraControls();
                        if (cameraControls3 != null && (shutterButton2 = cameraControls3.getShutterButton()) != null) {
                            shutterButton2.setEnabled(false);
                        }
                        FragmentActivity activity2 = this.this$0.getActivity();
                        if (activity2 != null) {
                            Activity_UtilKt.resetScreenBrightness(activity2);
                        }
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            } catch (Exception e) {
                Tracer.traceError(new CCCCameraException("An error occurred while handling onCameraCaptureStateChanged event", e, null, 4, null), "Failed to update shutter enabled state.  CameraCaptureState[" + this.$state + "]", new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.framework.camera.core.ICameraControllerDelegate
    public void onCameraCaptureStateChanged(CameraCaptureState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12451(state, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldSimulateSelfieFlash() throws CameraAccessException {
        Button flashButton;
        boolean z = getCameraController().getCameraId() == CameraFacing.FRONT.ordinal();
        CameraUtil.Companion companion = CameraUtil.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        boolean zIsFlashAvailable = companion.isFlashAvailable(contextRequireContext, 0);
        CameraControls cameraControls = getCameraControls();
        return z && !zIsFlashAvailable && (((cameraControls == null || (flashButton = cameraControls.getFlashButton()) == null) ? false : flashButton.isSelected()) || (this.currentLux > 3.0f ? 1 : (this.currentLux == 3.0f ? 0 : -1)) < 0);
    }

    @Override // com.cccis.framework.camera.core.ICameraControllerDelegate
    public void onCameraClosed(int cameraId) {
        this.initializedCameraControls = false;
    }

    public void onCameraOpened(int cameraId, boolean isFlashSupported, Boolean shouldResetZoom) {
        Deferred<?> deferred = this.takePhotoDeferred;
        if (deferred != null) {
            Job.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
        }
        this.takePhotoDeferred = null;
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12461(shouldResetZoom, this, cameraId, isFlashSupported, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onCameraOpened$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onCameraOpened$1", f = "CameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $cameraId;
        final /* synthetic */ boolean $isFlashSupported;
        final /* synthetic */ Boolean $shouldResetZoom;
        int label;
        final /* synthetic */ CameraFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12461(Boolean bool, CameraFragment cameraFragment, int i, boolean z, Continuation<? super C12461> continuation) {
            super(2, continuation);
            this.$shouldResetZoom = bool;
            this.this$0 = cameraFragment;
            this.$cameraId = i;
            this.$isFlashSupported = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12461(this.$shouldResetZoom, this.this$0, this.$cameraId, this.$isFlashSupported, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Button flashButton;
            Button flashButton2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z = true;
            if (Intrinsics.areEqual(this.$shouldResetZoom, Boxing.boxBoolean(true))) {
                CameraFragment cameraFragment = this.this$0;
                cameraFragment.initZoomControl(this.$cameraId, cameraFragment.getInitialZoom(Boxing.boxBoolean(true)), this.$shouldResetZoom);
                CameraControls cameraControls = this.this$0.getCameraControls();
                if (cameraControls != null) {
                    cameraControls.resetExposure();
                }
                this.this$0.resetFocus();
            }
            CameraControls cameraControls2 = this.this$0.getCameraControls();
            if (cameraControls2 != null && (flashButton2 = cameraControls2.getFlashButton()) != null && flashButton2.isSelected() && this.$isFlashSupported) {
                this.this$0.getCameraController().setFlashMode(FlashMode.Torch);
            }
            try {
                CameraControls cameraControls3 = this.this$0.getCameraControls();
                if (cameraControls3 != null && (flashButton = cameraControls3.getFlashButton()) != null) {
                    int i = this.$cameraId;
                    Integer wideAngleCameraId = Camera1Manager.INSTANCE.getWideAngleCameraId();
                    if (wideAngleCameraId != null && i == wideAngleCameraId.intValue()) {
                        z = false;
                    }
                    flashButton.setEnabled(z);
                }
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to set flashButton enabled state after camera opened.  camId: " + this.this$0.getCameraController().getCameraId(), new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onCameraReadyForPreview$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onCameraReadyForPreview$2", f = "CameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12472 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C12472(Continuation<? super C12472> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CameraFragment.this.new C12472(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12472) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Tracer.traceDebug("onCameraReady for Preview", new Object[0]);
            CameraFragment.this.configureSurfaceViewFrame();
            CameraFragment.this.initCameraControls();
            CameraFragment.this.resetFocus();
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object onCameraReadyForPreview$suspendImpl(CameraFragment cameraFragment, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), cameraFragment.new C12472(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void dismissCamera(int activityResult) {
        FragmentActivity activity = getActivity();
        FragmentActivity activity2 = getActivity();
        Intent intent = new Intent(activity, activity2 != null ? activity2.getClass() : null);
        intent.putExtra(CameraActivityKt.EXTRA_CUSTOM_CAMERA_FLAG, true);
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            activity3.setResult(activityResult, intent);
        }
        FragmentActivity activity4 = getActivity();
        if (activity4 != null) {
            activity4.finishAfterTransition();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configureSurfaceViewFrame() {
        Size previewSize = getCameraController().getPreviewSize();
        if (previewSize != null) {
            SurfaceContainerView surfaceViewContainer = getSurfaceViewContainer();
            surfaceViewContainer.setPreviewSize(new Size(previewSize.getHeight(), previewSize.getWidth()));
            surfaceViewContainer.requestLayout();
            getCameraController().setPreviewSize(previewSize);
        }
    }

    public void onCameraError(Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        Tracer.traceError(ex, "A camera error has occurred.  camId: " + getCameraController().getCameraId(), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initCameraControls() {
        if (this.initializedCameraControls) {
            return;
        }
        initZoomControl$default(this, getCameraController().getCameraId(), getInitialZoom$default(this, null, 1, null), null, 4, null);
        initExposureControl();
        this.initializedCameraControls = true;
    }

    private final int getScaledMaxExposure() {
        return ((Number) this.scaledMaxExposure.getValue()).intValue();
    }

    static final int scaledMaxExposure_delegate$lambda$0(CameraFragment cameraFragment) {
        ExposureSettings exposureSettings = cameraFragment.getCameraController().getCameraSettings().getExposureSettings();
        return Math.abs(exposureSettings.getMinCompensation()) + exposureSettings.getMaxCompensation();
    }

    private final int getScaledDefaultExposure() {
        return ((Number) this.scaledDefaultExposure.getValue()).intValue();
    }

    static final int scaledDefaultExposure_delegate$lambda$0(CameraFragment cameraFragment) {
        return cameraFragment.getScaledMaxExposure() / 2;
    }

    private final void initExposureControl() {
        SeekBar exposureCompensationControl;
        ExposureSettings exposureSettings = getCameraController().getCameraSettings().getExposureSettings();
        if (exposureSettings.getMaxCompensation() == 0 && exposureSettings.getMinCompensation() == 0) {
            CameraControls cameraControls = getCameraControls();
            if (cameraControls == null || (exposureCompensationControl = cameraControls.getExposureCompensationControl()) == null) {
                return;
            }
            View_UtilKt.hide(exposureCompensationControl);
            return;
        }
        CameraControls cameraControls2 = getCameraControls();
        if (cameraControls2 != null) {
            SeekBar exposureCompensationControl2 = cameraControls2.getExposureCompensationControl();
            if (exposureCompensationControl2 != null) {
                exposureCompensationControl2.setMax(getScaledMaxExposure());
                exposureCompensationControl2.setProgress(Integer.MIN_VALUE);
            }
            cameraControls2.setExposureCompensationDefaultValue(getScaledDefaultExposure());
            cameraControls2.resetExposure();
        }
    }

    private final boolean supportsWideAngleLens() {
        return getCameraController().getCameraSettings().isWideAngleLensSupported() && getCameraController().getCameraId() != 1;
    }

    static /* synthetic */ int getInitialZoom$default(CameraFragment cameraFragment, Boolean bool, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInitialZoom");
        }
        if ((i & 1) != 0) {
            bool = null;
        }
        return cameraFragment.getInitialZoom(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getInitialZoom(Boolean shouldReset) {
        Float lastZoomLevel;
        if (Intrinsics.areEqual((Object) shouldReset, (Object) true)) {
            return supportsWideAngleLens() ? this.wideAngleSupportedZoom : this.normalZoom;
        }
        int i = this.normalZoom;
        if (supportsWideAngleLens()) {
            i = this.wideAngleSupportedZoom;
            if (getCameraController().isCameraWideAngle()) {
                i = this.wideAngleEnabledZoom;
            }
        }
        CameraControls cameraControls = getCameraControls();
        return (cameraControls == null || (lastZoomLevel = cameraControls.getLastZoomLevel()) == null) ? i : (int) lastZoomLevel.floatValue();
    }

    static /* synthetic */ void initZoomControl$default(CameraFragment cameraFragment, int i, int i2, Boolean bool, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initZoomControl");
        }
        if ((i3 & 4) != 0) {
            bool = null;
        }
        cameraFragment.initZoomControl(i, i2, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initZoomControl(int cameraId, int defaultZoom, Boolean shouldResetZoom) {
        ZoomControl zoomControl;
        ZoomControl zoomControl2;
        Float maxZoomLevel = getCameraController().getCameraSettings().getMaxZoomLevel();
        float fFloatValue = maxZoomLevel != null ? maxZoomLevel.floatValue() : 1.0f;
        List<ZoomDisplayItem> listCreateZoomDisplayMap = createZoomDisplayMap(fFloatValue);
        if (supportsWideAngleLens()) {
            listCreateZoomDisplayMap.add(0, new ZoomDisplayItem(-1, "0.5x"));
            fFloatValue += 1.0f;
        }
        CameraControls cameraControls = getCameraControls();
        if (cameraControls == null || (zoomControl = cameraControls.getZoomControl()) == null) {
            return;
        }
        zoomControl.setMax((int) fFloatValue);
        if (zoomControl.getProgress() != defaultZoom) {
            zoomControl.setProgress(defaultZoom);
            cameraControls.setDefaultZoomLevel(defaultZoom);
        }
        zoomControl.setZoomDisplayMap(listCreateZoomDisplayMap);
        CameraControls cameraControls2 = getCameraControls();
        if (cameraControls2 != null && (zoomControl2 = cameraControls2.getZoomControl()) != null) {
            int progress = zoomControl2.getProgress();
            getCameraController().resetZoom();
            getCameraController().setZoomLevel(progress);
        }
        CameraControls cameraControls3 = getCameraControls();
        if (cameraControls3 != null) {
            cameraControls3.registerZoomListener();
        }
    }

    private final List<ZoomDisplayItem> createZoomDisplayMap(float maxZoom) {
        int i;
        ArrayList arrayList = new ArrayList();
        ICameraSettings cameraSettings = getCameraController().getCameraSettings();
        Intrinsics.checkNotNull(cameraSettings, "null cannot be cast to non-null type com.cccis.framework.camera.core.camera1.Camera1Settings");
        List<Integer> zoomRatios = ((Camera1Settings) cameraSettings).getZoomRatios();
        if (zoomRatios != null && (i = (int) maxZoom) >= 0) {
            int i2 = 0;
            while (true) {
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(zoomRatios.get(i2).intValue() / 100.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                arrayList.add(new ZoomDisplayItem(i2, str + "x"));
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetFocus() {
        CameraControls cameraControls;
        CameraControls cameraControls2 = getCameraControls();
        if (cameraControls2 != null) {
            cameraControls2.displayFocusIndicator(null);
        }
        getCameraController().setFocusRegion(null);
        if (getCameraController().getCameraSettings().isAutoFocusSupported() || (cameraControls = getCameraControls()) == null) {
            return;
        }
        cameraControls.renderFocusIndicatorVisualState(CameraFocusState.Focused);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Tracer.traceInfo(getClass().getSimpleName() + "::onPause", new Object[0]);
        try {
            ICameraController.stopPreviewAsync$default(getCameraController(), false, null, 3, null);
            Deferred<?> deferred = this.takePhotoDeferred;
            if (deferred != null) {
                Job.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
            }
            this.isTakingPhoto.set(false);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to stop Camera Preview.  camId: " + getCameraController().getCameraId(), new Object[0]);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        super.onDestroy();
        Tracer.traceInfo(getClass().getSimpleName() + " destroyed", new Object[0]);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onAutoFocusReset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onAutoFocusReset$1", f = "CameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C12431(Continuation<? super C12431> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CameraFragment.this.new C12431(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                CameraControls cameraControls = CameraFragment.this.getCameraControls();
                if (cameraControls != null) {
                    cameraControls.displayFocusIndicator(null);
                }
            } catch (Exception e) {
                Tracer.traceError(new CCCCameraException("An error occurred while handling onAutoFocusReset event", e, null, 4, null), "Failed to display focus indicator.  camId: " + CameraFragment.this.getCameraController().getCameraId(), new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.framework.camera.core.ICameraControllerDelegate
    public void onAutoFocusReset() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12431(null), 3, null);
    }

    @Override // com.cccis.framework.camera.ui.ICameraControlsDelegate
    public void onSwitchFrontOrBackCamera() {
        if (this.isAnimatingCameraFlip.get()) {
            return;
        }
        try {
            Deferred<?> deferred = this.takePhotoDeferred;
            if (deferred != null) {
                Job.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
            }
            CameraControls cameraControls = getCameraControls();
            if (cameraControls != null) {
                cameraControls.disableControls();
            }
            View previewLayer = getPreviewLayer();
            cameraFlipAnimation(previewLayer);
            getCameraController().switchFrontOrBackCamera(previewLayer, new Function0() { // from class: com.cccis.framework.camera.CameraFragment$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CameraFragment.onSwitchFrontOrBackCamera$lambda$0(this.f$0);
                }
            }, new Function1() { // from class: com.cccis.framework.camera.CameraFragment$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CameraFragment.onSwitchFrontOrBackCamera$lambda$1(this.f$0, (Throwable) obj);
                }
            });
        } catch (Exception e) {
            CameraControls cameraControls2 = getCameraControls();
            if (cameraControls2 != null) {
                cameraControls2.enableControls();
            }
            Tracer.traceError(e, "Failed to switch front or back Camera.  camId: " + getCameraController().getCameraId(), new Object[0]);
        }
    }

    static final Unit onSwitchFrontOrBackCamera$lambda$0(CameraFragment cameraFragment) {
        CameraControls cameraControls = cameraFragment.getCameraControls();
        if (cameraControls != null) {
            cameraControls.enableControls();
        }
        return Unit.INSTANCE;
    }

    static final Unit onSwitchFrontOrBackCamera$lambda$1(CameraFragment cameraFragment, Throwable ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        CameraControls cameraControls = cameraFragment.getCameraControls();
        if (cameraControls != null) {
            cameraControls.enableControls();
        }
        Tracer.traceError(ex, "Failed to switch front or back Camera.  camId: " + cameraFragment.getCameraController().getCameraId(), new Object[0]);
        return Unit.INSTANCE;
    }

    private final void cameraFlipAnimation(View view) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f).setDuration(500L);
        duration.setInterpolator(new DecelerateInterpolator());
        Intrinsics.checkNotNullExpressionValue(duration, "apply(...)");
        final ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "scaleX", 0.0f, 1.0f).setDuration(500L);
        duration2.setInterpolator(new AccelerateDecelerateInterpolator());
        Intrinsics.checkNotNullExpressionValue(duration2, "apply(...)");
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.cccis.framework.camera.CameraFragment.cameraFlipAnimation.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                duration2.start();
            }
        });
        duration2.addListener(new AnimatorListenerAdapter() { // from class: com.cccis.framework.camera.CameraFragment.cameraFlipAnimation.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation, boolean isReverse) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation, isReverse);
                CameraFragment.this.isAnimatingCameraFlip.set(false);
            }
        });
        this.isAnimatingCameraFlip.set(true);
        duration.start();
    }

    @Override // com.cccis.framework.camera.ui.ICameraControlsDelegate
    public void onExposureCompensationChanged(int exposureCompenstation) {
        getCameraController().setExposureCompensation(exposureCompenstation + getCameraController().getCameraSettings().getExposureSettings().getMinCompensation());
    }

    @Override // com.cccis.framework.camera.ui.ICameraControlsDelegate
    public void onFlashModeChanged(FlashMode flashMode) {
        Intrinsics.checkNotNullParameter(flashMode, "flashMode");
        this.flashMode = flashMode;
        boolean z = getCameraController().getCameraId() == CameraFacing.FRONT.ordinal();
        boolean zIsFlashSupported = getCameraController().getCameraSettings().isFlashSupported();
        if (z && !zIsFlashSupported) {
            if (flashMode == FlashMode.Torch) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    Activity_UtilKt.brightenScreen$default(activity, null, 1, null);
                }
            } else {
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    Activity_UtilKt.brightenScreen(activity2, Float.valueOf(0.7f));
                }
            }
        }
        if (zIsFlashSupported) {
            getCameraController().setFlashMode(flashMode);
        } else {
            getCameraController().setFlashMode(FlashMode.Off);
        }
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onZoomLevelChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onZoomLevelChanged$1", f = "CameraFragment.kt", i = {}, l = {630}, m = "invokeSuspend", n = {}, nl = {632}, s = {}, v = 2)
    static final class C12521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ float $zoom;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12521(float f, Continuation<? super C12521> continuation) {
            super(2, continuation);
            this.$zoom = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CameraFragment.this.new C12521(this.$zoom, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C12521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onZoomLevelChanged$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: CameraFragment.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onZoomLevelChanged$1$1", f = "CameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
            final /* synthetic */ float $zoom;
            int label;
            final /* synthetic */ CameraFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01401(CameraFragment cameraFragment, float f, Continuation<? super C01401> continuation) {
                super(2, continuation);
                this.this$0 = cameraFragment;
                this.$zoom = f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01401(this.this$0, this.$zoom, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                return ((C01401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.getCameraController().setZoomLevel(this.$zoom);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new C01401(CameraFragment.this, this.$zoom, null), this);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
    }

    @Override // com.cccis.framework.camera.ui.ICameraControlsDelegate
    public String onZoomLevelChanged(float zoom) {
        try {
            return (String) BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new C12521(zoom, null), 1, null);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to set zoom value to " + zoom + ".  camId: " + getCameraController().getCameraId(), new Object[0]);
            return null;
        }
    }

    @Override // com.cccis.framework.camera.ui.ICameraControlsDelegate
    public void onResetZoom() {
        getCameraController().resetZoom();
    }

    /* JADX INFO: renamed from: getRushTermination$FrameworkCamera, reason: from getter */
    public final AtomicBoolean getRushTermination() {
        return this.rushTermination;
    }

    public final void setExitOverrides() {
        this.rushTermination.set(true);
    }

    public final DeferredWork<Object> checkTakePhotoStatus() {
        return new DeferredWork<>(this.isTakingPhoto.get(), this.takePhotoDeferred);
    }

    /* JADX INFO: renamed from: isTakingPhoto, reason: from getter */
    public final AtomicBoolean getIsTakingPhoto() {
        return this.isTakingPhoto;
    }

    public void onShutterReleased() {
        if (checkTakePhotoStatus().isBusy()) {
            return;
        }
        this.isTakingPhoto.set(true);
        this.takePhotoDeferred = BuildersKt__Builders_commonKt.async$default(this, null, null, new C12491(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onShutterReleased$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onShutterReleased$1", f = "CameraFragment.kt", i = {}, l = {666, 668, 678, 678}, m = "invokeSuspend", n = {}, nl = {668, 669, 684, 685}, s = {}, v = 2)
    static final class C12491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C12491(Continuation<? super C12491> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CameraFragment.this.new C12491(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x0096 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002b, B:35:0x008e, B:37:0x0096, B:38:0x00a0, B:40:0x00a6, B:42:0x00ac, B:43:0x00b5, B:13:0x002f, B:32:0x0075, B:18:0x0039, B:20:0x0041, B:22:0x0049, B:23:0x004e, B:25:0x0056, B:26:0x005b, B:28:0x0063, B:29:0x0066), top: B:54:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00a0 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002b, B:35:0x008e, B:37:0x0096, B:38:0x00a0, B:40:0x00a6, B:42:0x00ac, B:43:0x00b5, B:13:0x002f, B:32:0x0075, B:18:0x0039, B:20:0x0041, B:22:0x0049, B:23:0x004e, B:25:0x0056, B:26:0x005b, B:28:0x0063, B:29:0x0066), top: B:54:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:40:0x00a6 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002b, B:35:0x008e, B:37:0x0096, B:38:0x00a0, B:40:0x00a6, B:42:0x00ac, B:43:0x00b5, B:13:0x002f, B:32:0x0075, B:18:0x0039, B:20:0x0041, B:22:0x0049, B:23:0x004e, B:25:0x0056, B:26:0x005b, B:28:0x0063, B:29:0x0066), top: B:54:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:42:0x00ac A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002b, B:35:0x008e, B:37:0x0096, B:38:0x00a0, B:40:0x00a6, B:42:0x00ac, B:43:0x00b5, B:13:0x002f, B:32:0x0075, B:18:0x0039, B:20:0x0041, B:22:0x0049, B:23:0x004e, B:25:0x0056, B:26:0x005b, B:28:0x0063, B:29:0x0066), top: B:54:0x000b }] */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00d4, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.NonCancellable.INSTANCE, new com.cccis.framework.camera.CameraFragment.C12491.AnonymousClass2(r8.this$0, null), r8) == r0) goto L51;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 247
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.framework.camera.CameraFragment.C12491.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onShutterReleased$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: CameraFragment.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onShutterReleased$1$2", f = "CameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CameraFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(CameraFragment cameraFragment, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = cameraFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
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
                this.this$0.getIsTakingPhoto().set(false);
                CameraControls cameraControls = this.this$0.getCameraControls();
                if (cameraControls != null) {
                    cameraControls.resetExposure();
                }
                ICameraToolbarHost cameraToolbarHost = this.this$0.getCameraToolbarHost();
                if (cameraToolbarHost != null) {
                    cameraToolbarHost.setSelfieFlashVisible(false);
                }
                this.this$0.takePhotoDeferred = null;
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logCameraParameters(String flattenedParams) {
        if (getShouldLogCameraParameters()) {
            Uri uri = this.imageOutputUri;
            String path = uri != null ? uri.getPath() : null;
            if (flattenedParams == null || path == null) {
                return;
            }
            getParameterCache().put(path, new CameraParameters(flattenedParams));
        }
    }

    protected final Unit updatePhotoCounter(int count) {
        ICameraToolbarHost cameraToolbarHost = getCameraToolbarHost();
        if (cameraToolbarHost == null) {
            return null;
        }
        cameraToolbarHost.setPhotoCountText(count + " Photos");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onTakePhotoError(CameraError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Tracer.traceError(new CCCCameraException("An error occurred while taking a photo.", null, null, 6, null), "Camera error: " + error + ".  camId: " + getCameraController().getCameraId(), new Object[0]);
    }

    static /* synthetic */ Object onAfterProcessImage$suspendImpl(CameraFragment cameraFragment, String str, Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair, Continuation<? super Unit> continuation) {
        Object objRenderImageToThumbnailTransition;
        return (cameraFragment.shouldExecuteAnimations() && (objRenderImageToThumbnailTransition = cameraFragment.renderImageToThumbnailTransition(pair, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objRenderImageToThumbnailTransition : Unit.INSTANCE;
    }

    public final List<Deferred<?>> getPhotosPendingSave() {
        return this.photosPendingSave;
    }

    protected void onTakePhotoSuccess(byte[] imageBytes, TakePhotoResult result) {
        Intrinsics.checkNotNullParameter(imageBytes, "imageBytes");
        Intrinsics.checkNotNullParameter(result, "result");
        Tracer.traceInfo("Picture has been captured", new Object[0]);
        incrementPhotoCaptured();
        String strNewGuid = Guid.newGuid();
        Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
        getThumbnailList().addPrecaptureThumbnailGuid(strNewGuid);
        Deferred<?> deferredAsync$default = GuidanceKt.async$default((CoroutineScope) this, NonCancellable.INSTANCE, (CoroutineStart) null, (Function2) new C12511(imageBytes, strNewGuid, null), 2, (Object) null);
        this.saveAttachmentsDeferred = deferredAsync$default;
        if (deferredAsync$default != null) {
            this.photosPendingSave.add(deferredAsync$default);
        }
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onTakePhotoSuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onTakePhotoSuccess$1", f = "CameraFragment.kt", i = {1, 2}, l = {725, 732, 739}, m = "invokeSuspend", n = {"saveResult", "ex"}, nl = {726, 734, 743}, s = {"L$0", "L$0"}, v = 2)
    static final class C12511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $imageBytes;
        final /* synthetic */ String $photoGuid;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12511(byte[] bArr, String str, Continuation<? super C12511> continuation) {
            super(2, continuation);
            this.$imageBytes = bArr;
            this.$photoGuid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CameraFragment.this.new C12511(this.$imageBytes, this.$photoGuid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCCameraException {
            Exception exc;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = CameraFragment.this.saveImageToDisk(this.$imageBytes, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Exception exc2 = (Exception) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        exc = exc2;
                        throw new CCCCameraException(ICameraKt.GENERAL_CAMERA_ERROR_TITLE, exc, null, 4, null);
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                SaveImageResult saveImageResult = (SaveImageResult) obj;
                boolean saved = saveImageResult.getSaved();
                CameraFragment cameraFragment = CameraFragment.this;
                if (!saved) {
                    cameraFragment.onTakePhotoError(CannotWriteToDisk.INSTANCE);
                    return Unit.INSTANCE;
                }
                boolean isMultiShot = cameraFragment.getIsMultiShot();
                CameraFragment cameraFragment2 = CameraFragment.this;
                if (!isMultiShot) {
                    cameraFragment2.onSinglePhotoCaptured();
                } else {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(saveImageResult);
                    this.label = 2;
                    if (cameraFragment2.onMultiShotPhotoCaptured(this.$photoGuid, saveImageResult.getImageUri(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            } catch (CancellationException unused) {
                Tracer.traceWarning("Unable to capture photo because job was cancelled.", new Object[0]);
            } catch (Exception e) {
                this.L$0 = e;
                this.label = 3;
                if (BuildersKt.withContext(NonCancellable.INSTANCE, new C01391(CameraFragment.this, this.$photoGuid, null), this) != coroutine_suspended) {
                    exc = e;
                }
                return coroutine_suspended;
            }
        }

        /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onTakePhotoSuccess$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: CameraFragment.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onTakePhotoSuccess$1$1", f = "CameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $photoGuid;
            int label;
            final /* synthetic */ CameraFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01391(CameraFragment cameraFragment, String str, Continuation<? super C01391> continuation) {
                super(2, continuation);
                this.this$0 = cameraFragment;
                this.$photoGuid = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01391(this.this$0, this.$photoGuid, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.decrementPhotoCaptured();
                this.this$0.getThumbnailList().removeThumbnail(this.$photoGuid);
                return Unit.INSTANCE;
            }
        }
    }

    protected final ExecutorCoroutineDispatcher getMultishotThreadContext() {
        return this.multishotThreadContext;
    }

    static /* synthetic */ Object onMultiShotPhotoCaptured$suspendImpl(CameraFragment cameraFragment, String str, UriPair uriPair, Continuation<? super Unit> continuation) throws CCCException {
        Bitmap bitmapLoadSampledDownImage = ImageUtil.loadSampledDownImage(cameraFragment.requireContext(), uriPair.getExternalUri(), 800, 600);
        Intrinsics.checkNotNullExpressionValue(bitmapLoadSampledDownImage, "loadSampledDownImage(...)");
        Bitmap bitmapResizeImageWithCompression = ImageUtil.resizeImageWithCompression(bitmapLoadSampledDownImage, new com.cccis.framework.core.common.objectmodel.Size(150, 150), Bitmap.CompressFormat.JPEG, 100, 60, 15360);
        Intrinsics.checkNotNullExpressionValue(bitmapResizeImageWithCompression, "resizeImageWithCompression(...)");
        Object objOnAfterProcessImage = cameraFragment.onAfterProcessImage(str, new Pair<>(new TrackableObject(str, bitmapLoadSampledDownImage), new TrackableObject(str, bitmapResizeImageWithCompression)), continuation);
        return objOnAfterProcessImage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnAfterProcessImage : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSinglePhotoCaptured() {
        Intent intent = new Intent(getActivity(), (Class<?>) CameraActivity.class);
        intent.putExtra(CameraActivityKt.EXTRA_CUSTOM_CAMERA_FLAG, true);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finishAfterTransition();
        }
    }

    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/cccis/framework/camera/CameraFragment$SaveImageResult;", "", "saved", "", "imageUri", "Lcom/cccis/framework/core/android/net/UriPair;", "<init>", "(ZLcom/cccis/framework/core/android/net/UriPair;)V", "getSaved", "()Z", "getImageUri", "()Lcom/cccis/framework/core/android/net/UriPair;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SaveImageResult {
        private final UriPair imageUri;
        private final boolean saved;

        public static /* synthetic */ SaveImageResult copy$default(SaveImageResult saveImageResult, boolean z, UriPair uriPair, int i, Object obj) {
            if ((i & 1) != 0) {
                z = saveImageResult.saved;
            }
            if ((i & 2) != 0) {
                uriPair = saveImageResult.imageUri;
            }
            return saveImageResult.copy(z, uriPair);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSaved() {
            return this.saved;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UriPair getImageUri() {
            return this.imageUri;
        }

        public final SaveImageResult copy(boolean saved, UriPair imageUri) {
            Intrinsics.checkNotNullParameter(imageUri, "imageUri");
            return new SaveImageResult(saved, imageUri);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SaveImageResult)) {
                return false;
            }
            SaveImageResult saveImageResult = (SaveImageResult) other;
            return this.saved == saveImageResult.saved && Intrinsics.areEqual(this.imageUri, saveImageResult.imageUri);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.saved) * 31) + this.imageUri.hashCode();
        }

        public String toString() {
            return "SaveImageResult(saved=" + this.saved + ", imageUri=" + this.imageUri + ")";
        }

        public SaveImageResult(boolean z, UriPair imageUri) {
            Intrinsics.checkNotNullParameter(imageUri, "imageUri");
            this.saved = z;
            this.imageUri = imageUri;
        }

        public final UriPair getImageUri() {
            return this.imageUri;
        }

        public final boolean getSaved() {
            return this.saved;
        }
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$saveImageToDisk$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/framework/camera/CameraFragment$SaveImageResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$saveImageToDisk$2", f = "CameraFragment.kt", i = {}, l = {777}, m = "invokeSuspend", n = {}, nl = {778}, s = {}, v = 2)
    static final class C12542 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SaveImageResult>, Object> {
        final /* synthetic */ byte[] $bytes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12542(byte[] bArr, Continuation<? super C12542> continuation) {
            super(2, continuation);
            this.$bytes = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CameraFragment.this.new C12542(this.$bytes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SaveImageResult> continuation) {
            return ((C12542) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0046  */
        /* JADX WARN: Code duplicated, block: B:22:0x0084  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            UriPair uriPairCreateFromExternalUri;
            Uri externalUri;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (CameraFragment.this.getIsMultiShot()) {
                    this.label = 1;
                    obj = CameraFragment.this.getNextImageUri(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    UriPair.Companion companion = UriPair.INSTANCE;
                    Uri imageOutputUri = CameraFragment.this.getImageOutputUri();
                    Intrinsics.checkNotNull(imageOutputUri);
                    uriPairCreateFromExternalUri = companion.createFromExternalUri(imageOutputUri);
                }
                if (uriPairCreateFromExternalUri != null) {
                    throw new CCCException("Could not create a new target Uri for multi-shot photo capture", null, 2, null);
                }
                externalUri = uriPairCreateFromExternalUri.getExternalUri();
                try {
                    Tracer.traceDebug("[Saving] captured image to " + externalUri, new Object[0]);
                    FileUtil.saveBytesToDisk(CameraFragment.this.requireContext(), externalUri, this.$bytes);
                    return new SaveImageResult(true, uriPairCreateFromExternalUri);
                } catch (Exception e) {
                    throw new CCCException("Failed to save capture image to " + externalUri, e);
                }
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            uriPairCreateFromExternalUri = (UriPair) obj;
            if (uriPairCreateFromExternalUri != null) {
                throw new CCCException("Could not create a new target Uri for multi-shot photo capture", null, 2, null);
            }
            externalUri = uriPairCreateFromExternalUri.getExternalUri();
            Tracer.traceDebug("[Saving] captured image to " + externalUri, new Object[0]);
            FileUtil.saveBytesToDisk(CameraFragment.this.requireContext(), externalUri, this.$bytes);
            return new SaveImageResult(true, uriPairCreateFromExternalUri);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Object saveImageToDisk(byte[] bArr, Continuation<? super SaveImageResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C12542(bArr, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onAutoFocusStateChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onAutoFocusStateChanged$1", f = "CameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CameraFocusState $focusState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12441(CameraFocusState cameraFocusState, Continuation<? super C12441> continuation) {
            super(2, continuation);
            this.$focusState = cameraFocusState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CameraFragment.this.new C12441(this.$focusState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                CameraControls cameraControls = CameraFragment.this.getCameraControls();
                if (cameraControls != null) {
                    cameraControls.renderFocusIndicatorVisualState(this.$focusState);
                }
            } catch (Exception e) {
                Tracer.traceError(new CCCCameraException("An error occurred while handling onAutofocusStateChanged event", e, null, 4, null), "Failed to render auto focus indicator.  camId: " + CameraFragment.this.getCameraController().getCameraId(), new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.framework.camera.core.ICameraControllerDelegate
    public void onAutoFocusStateChanged(CameraFocusState focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12441(focusState, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$onFocalPointChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$onFocalPointChanged$1", f = "CameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PointF $focalPoint;
        int label;
        final /* synthetic */ CameraFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12481(PointF pointF, CameraFragment cameraFragment, Continuation<? super C12481> continuation) {
            super(2, continuation);
            this.$focalPoint = pointF;
            this.this$0 = cameraFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12481(this.$focalPoint, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12481) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int right;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                int bottom = 0;
                if (((int) this.$focalPoint.x) - 25 < 0) {
                    right = 0;
                } else {
                    right = this.$focalPoint.x + 50.0f > ((float) this.this$0.getViewFinder().getRight()) ? this.this$0.getViewFinder().getRight() - 50 : ((int) this.$focalPoint.x) - 25;
                }
                if (((int) this.$focalPoint.y) - 25 >= 0) {
                    bottom = this.$focalPoint.y + 50.0f > ((float) this.this$0.getViewFinder().getBottom()) ? this.this$0.getViewFinder().getBottom() - 50 : ((int) this.$focalPoint.y) - 25;
                }
                this.this$0.getCameraController().setFocusRegion(new Rect(right, bottom, right + 50, bottom + 50));
            } catch (Exception e) {
                this.this$0.onCameraError(new CCCCameraException("Failed to set Camera Focus region", e, null, 4, null));
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.framework.camera.ui.ICameraControlsDelegate
    public void onFocalPointChanged(PointF focalPoint) {
        Intrinsics.checkNotNullParameter(focalPoint, "focalPoint");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C12481(focalPoint, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$getNextImageUri$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/framework/core/android/net/UriPair;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$getNextImageUri$2", f = "CameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12422 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UriPair>, Object> {
        int label;

        C12422(Continuation<? super C12422> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CameraFragment.this.new C12422(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UriPair> continuation) {
            return ((C12422) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            File fileCreateOutputImageFile;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FragmentActivity activity = CameraFragment.this.getActivity();
            if (activity == null) {
                return null;
            }
            try {
                fileCreateOutputImageFile = CameraStorageUtil.INSTANCE.createOutputImageFile(activity);
            } catch (IOException e) {
                Tracer.traceError(e, "createCameraIntentImageFile", new Object[0]);
                fileCreateOutputImageFile = null;
            }
            if (fileCreateOutputImageFile != null) {
                return UriPair.INSTANCE.createFromInternalFile(fileCreateOutputImageFile, activity);
            }
            return null;
        }
    }

    protected final Object getNextImageUri(Continuation<? super UriPair> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C12422(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.framework.camera.CameraFragment$renderImageToThumbnailTransition$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.camera.CameraFragment$renderImageToThumbnailTransition$2", f = "CameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12532 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> $images;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12532(Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair, Continuation<? super C12532> continuation) {
            super(2, continuation);
            this.$images = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CameraFragment.this.new C12532(this.$images, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12532) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (CameraFragment.this.getContext() != null && CameraFragment.this.getViewBinding() != null) {
                ImageView capturedImageView = CameraFragment.this.getCapturedImageView();
                if (capturedImageView != null) {
                    Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair = this.$images;
                    capturedImageView.setVisibility(0);
                    capturedImageView.setImageBitmap(pair.getFirst().getItem());
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setInterpolator(new AccelerateDecelerateInterpolator());
                Context contextRequireContext = CameraFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                long shortAnimationDuration = AnimationUtil.getShortAnimationDuration(contextRequireContext);
                int iConvertDipToPixel = (int) ScreenUtil.convertDipToPixel(contextRequireContext, 50);
                int iConvertDipToPixel2 = (int) ScreenUtil.convertDipToPixel(contextRequireContext, 8);
                CameraViewBinding viewBinding = CameraFragment.this.getViewBinding();
                Intrinsics.checkNotNull(viewBinding);
                final ConstraintLayout constraintLayout = viewBinding.constraintLayout;
                Intrinsics.checkNotNullExpressionValue(constraintLayout, "constraintLayout");
                final ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.clear(R.id.capturedImageView);
                constraintSet.connect(R.id.capturedImageView, 3, R.id.thumbnailsFragment, 3, 0);
                constraintSet.connect(R.id.capturedImageView, 1, R.id.thumbnailsFragment, 1, iConvertDipToPixel2);
                constraintSet.constrainHeight(R.id.capturedImageView, iConvertDipToPixel);
                constraintSet.constrainWidth(R.id.capturedImageView, iConvertDipToPixel);
                if (CameraFragment.this.shouldExecuteAnimations()) {
                    constraintSet.applyTo(constraintLayout);
                    TransitionSet duration = new TransitionSet().addTransition(changeBounds).addTransition(new ChangeImageTransform()).addTransition(new Fade(2)).setDuration(shortAnimationDuration);
                    final CameraFragment cameraFragment = CameraFragment.this;
                    final Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair2 = this.$images;
                    duration.addListener((Transition.TransitionListener) new BasicTransitionListener() { // from class: com.cccis.framework.camera.CameraFragment.renderImageToThumbnailTransition.2.2
                        @Override // com.cccis.framework.camera.BasicTransitionListener, android.transition.Transition.TransitionListener
                        public void onTransitionEnd(Transition transition) {
                            if (cameraFragment.shouldExecuteAnimations()) {
                                ThumbnailViewModel thumbnailViewModel = new ThumbnailViewModel(pair2.getSecond().getGuid(), pair2.getSecond().getItem());
                                CameraFragment cameraFragment2 = cameraFragment;
                                cameraFragment2.getThumbnailList().addThumbnail(thumbnailViewModel);
                                cameraFragment2.lastThumbnailTaken = thumbnailViewModel;
                                ImageView capturedImageView2 = cameraFragment.getCapturedImageView();
                                if (capturedImageView2 != null) {
                                    capturedImageView2.setImageBitmap(null);
                                    capturedImageView2.setVisibility(4);
                                }
                                constraintSet.clear(R.id.capturedImageView);
                                constraintSet.connect(R.id.capturedImageView, 3, R.id.thumbnailsFragment, 4, 0);
                                constraintSet.connect(R.id.capturedImageView, 4, R.id.constraintLayout, 4, 0);
                                constraintSet.connect(R.id.capturedImageView, 1, R.id.constraintLayout, 1, 0);
                                constraintSet.connect(R.id.capturedImageView, 2, R.id.constraintLayout, 2, 0);
                                constraintSet.constrainHeight(R.id.capturedImageView, constraintLayout.getHeight());
                                constraintSet.constrainWidth(R.id.capturedImageView, constraintLayout.getWidth());
                                constraintSet.applyTo(constraintLayout);
                            }
                        }
                    });
                    TransitionManager.beginDelayedTransition(constraintLayout, duration);
                    ImageView capturedImageView2 = CameraFragment.this.getCapturedImageView();
                    if (capturedImageView2 != null) {
                        capturedImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object renderImageToThumbnailTransition(Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C12532(pair, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    protected final void restoreFlashModeState(FlashMode mode) {
        CameraControls cameraControls;
        Button flashButton;
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == FlashMode.Torch && (cameraControls = getCameraControls()) != null && (flashButton = cameraControls.getFlashButton()) != null) {
            flashButton.setSelected(true);
        }
        onFlashModeChanged(mode);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.viewBinding = null;
    }
}
