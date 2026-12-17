package com.cccis.cccone.views.workFile.areas.vehicle;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyItemSpacingDecorator;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.WorkfileCardFuelLevelBindingModel_;
import com.cccis.cccone.WorkfileCardVehicleBindingModel_;
import com.cccis.cccone.WorkfileCardVehicleConditionBindingModel_;
import com.cccis.cccone.WorkfileCardVehicleDriveStatusBindingModel_;
import com.cccis.cccone.WorkfileCardVehicleExteriorBindingModel_;
import com.cccis.cccone.WorkfileCardVehicleInteriorBindingModel_;
import com.cccis.cccone.WorkfileCardVehicleLicenseBindingModel_;
import com.cccis.cccone.WorkfileCardVehicleOdometerBindingModel_;
import com.cccis.cccone.WorkfileCardVehiclePointOfImpactBindingModel_;
import com.cccis.cccone.WorkfileTabBottomSpaceBindingModel_;
import com.cccis.cccone.app.camera.fusionai.FusionAIUtil;
import com.cccis.cccone.app.ui.ViewExtensionsKt;
import com.cccis.cccone.constants.AppPermissions;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.databinding.VehiclePoiPickerDialogBinding;
import com.cccis.cccone.databinding.WorkfileTabVehicleBinding;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.vinScan.AddVinToWorkfileSource;
import com.cccis.cccone.views.vinScan.VinScannerActivity;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode;
import com.cccis.cccone.views.workFile.IWorkfileAreaViewController;
import com.cccis.cccone.views.workFile.WorkfileInputFiltersKt;
import com.cccis.cccone.views.workFile.WorkfileTabItemIdentifier;
import com.cccis.cccone.views.workFile.WorkfileViewController;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerAdapter;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerView;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPoiPickerAdapter;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBar;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBarDataBindingKt;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.OnFuelBarChangeListener;
import com.cccis.cccone.views.workFile.areas.photos.ViewEvent;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.PoiEntry;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.ConditionRatingBar;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.OnConditionRatingBarListener;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.PointOfImpactIndicator;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPickerViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorsListFactory;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.DriveStatus;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.DriveStatusListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.DropdownState;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.OdometerCardDelegate;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.PointOfImpactOrdinal;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleColorArea;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleConditionViewModelKt;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleDriveStatusViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleExteriorListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleInteriorListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseCardDelegate;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactViewModelKt;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.WorkfileVehicleTabViewModel;
import com.cccis.cccone.views.workFile.menu.addPhoto.AddPhotoFromMenuDelegate;
import com.cccis.cccone.views.workFile.models.VehicleDateField;
import com.cccis.cccone.views.workFile.models.WorkfileVehicleModel;
import com.cccis.cccone.views.workFile.photoCapture.CameraMode;
import com.cccis.cccone.views.workFile.photoCapture.CameraType;
import com.cccis.cccone.views.workFile.photoCapture.IPhotoCaptureControllerFactory;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureStatus;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContextOrigin;
import com.cccis.cccone.views.workFile.photoCapture.controller.IPhotoCaptureDelegate;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController;
import com.cccis.cccone.views.workFile.photoViewer.controller.IPhotoViewerDelegate;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerCancelled;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerDialogResult;
import com.cccis.cccone.views.workFile.photoViewer.controller.PhotoViewerLauncher;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModelKt;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.tools.DateExtensionsKt;
import com.cccis.framework.monthYearPicker.MonthYearPickerDialog;
import com.cccis.framework.monthYearPicker.MonthYearPickerDialogFragment;
import com.cccis.framework.ui.NumericTextInputEditText;
import com.cccis.framework.ui.ViewExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.UINavigator;
import com.cccis.framework.ui.android.tools.FragmentUtil;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.threeten.bp.LocalDate;

/* JADX INFO: compiled from: WorkFileVehicleViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¶\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u00102\u00020\u0011B)\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010k\u001a\u00020lH\u0014J\b\u0010m\u001a\u00020lH\u0002J\b\u0010n\u001a\u00020lH\u0014J\u0010\u0010o\u001a\u00020l2\u0006\u0010p\u001a\u00020qH\u0016J\u0010\u0010r\u001a\u00020l2\u0006\u0010p\u001a\u00020qH\u0016J\b\u0010s\u001a\u00020lH\u0014J\b\u0010t\u001a\u00020lH\u0014J\"\u0010u\u001a\u00020l2\u0006\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020w2\b\u0010y\u001a\u0004\u0018\u00010zH\u0016J\u0010\u0010{\u001a\u00020l2\u0006\u0010|\u001a\u00020}H\u0016J\u0011\u0010~\u001a\u00020l2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0016J\u0012\u0010\u0081\u0001\u001a\u00020l2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0002J\u0013\u0010\u0082\u0001\u001a\u00020l2\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0016J\u0012\u0010\u0085\u0001\u001a\u00020l2\u0007\u0010\u0018\u001a\u00030\u0080\u0001H\u0002J\u0013\u0010\u0086\u0001\u001a\u00020l2\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0002J\t\u0010\u0089\u0001\u001a\u00020lH\u0016J\u0013\u0010\u008a\u0001\u001a\u00020l2\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001H\u0016J\u0013\u0010\u008d\u0001\u001a\u00020l2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0016J\t\u0010\u0090\u0001\u001a\u00020lH\u0016J\u0013\u0010\u0091\u0001\u001a\u00020l2\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0016J\u0013\u0010\u0094\u0001\u001a\u00020l2\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0016J\u0013\u0010\u0097\u0001\u001a\u00020l2\b\u0010\u0098\u0001\u001a\u00030\u008f\u0001H\u0016J\u0013\u0010¥\u0001\u001a\u00020l2\b\u0010¦\u0001\u001a\u00030§\u0001H\u0016J\u0013\u0010¨\u0001\u001a\u00020l2\b\u0010¦\u0001\u001a\u00030§\u0001H\u0016J\u0013\u0010©\u0001\u001a\u00020l2\b\u0010¦\u0001\u001a\u00030§\u0001H\u0002J\u001c\u0010ª\u0001\u001a\u00020l2\u0007\u0010«\u0001\u001a\u00020w2\b\u0010¦\u0001\u001a\u00030§\u0001H\u0016J\u001c\u0010¬\u0001\u001a\u00020l2\u0007\u0010«\u0001\u001a\u00020w2\b\u0010¦\u0001\u001a\u00030§\u0001H\u0016J\u001f\u0010\u00ad\u0001\u001a\u0005\u0018\u00010®\u00012\u0007\u0010«\u0001\u001a\u00020w2\b\u0010¯\u0001\u001a\u00030°\u0001H\u0002J\u0013\u0010±\u0001\u001a\u00020l2\b\u0010²\u0001\u001a\u00030³\u0001H\u0016J\u0013\u0010´\u0001\u001a\u00020l2\b\u0010¦\u0001\u001a\u00030µ\u0001H\u0016J\"\u0010¶\u0001\u001a\n\u0012\u0005\u0012\u00030¸\u00010·\u00012\u000f\u0010¹\u0001\u001a\n\u0012\u0005\u0012\u00030\u008f\u00010·\u0001H\u0002J\"\u0010º\u0001\u001a\n\u0012\u0005\u0012\u00030¸\u00010·\u00012\u000f\u0010¹\u0001\u001a\n\u0012\u0005\u0012\u00030»\u00010·\u0001H\u0002J\u001c\u0010¼\u0001\u001a\u00020l2\u0007\u0010«\u0001\u001a\u00020w2\b\u0010¦\u0001\u001a\u00030µ\u0001H\u0016J\t\u0010½\u0001\u001a\u00020lH\u0016J\u000e\u0010È\u0001\u001a\u00030É\u0001*\u00020zH\u0002J\u001b\u0010Ê\u0001\u001a\u00020l2\u0006\u0010x\u001a\u00020w2\b\u0010y\u001a\u0004\u0018\u00010zH\u0002J\u001b\u0010Ë\u0001\u001a\u00020l2\u0006\u0010x\u001a\u00020w2\b\u0010y\u001a\u0004\u0018\u00010zH\u0002J\u0012\u0010Ð\u0001\u001a\u00020l2\u0007\u0010y\u001a\u00030Ñ\u0001H\u0002J\u0013\u0010Ò\u0001\u001a\u00020l2\b\u0010Ó\u0001\u001a\u00030Ô\u0001H\u0002J\u0013\u0010Õ\u0001\u001a\u00020l2\b\u0010Ó\u0001\u001a\u00030Ô\u0001H\u0002J\u0013\u0010Ö\u0001\u001a\u00020l2\b\u0010Ó\u0001\u001a\u00030Ô\u0001H\u0002J\u0013\u0010×\u0001\u001a\u00020l2\b\u0010Ó\u0001\u001a\u00030Ø\u0001H\u0002J\n\u0010Ù\u0001\u001a\u00030\u009e\u0001H\u0002J\u0012\u0010Ú\u0001\u001a\u00020l2\u0007\u0010Û\u0001\u001a\u00020WH\u0016R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u00020\u001d8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020/8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00104\u001a\u0002058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010:\u001a\u00020;8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001e\u0010@\u001a\u00020A8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001e\u0010F\u001a\u00020G8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001e\u0010L\u001a\u00020M8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0014\u0010R\u001a\u00020SX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0014\u0010V\u001a\u00020WX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u000e\u0010Z\u001a\u00020[X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020]X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020_X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010b\u001a\n d*\u0004\u0018\u00010c0cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010e\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bg\u0010hR\u0018\u0010\u0099\u0001\u001a\u00030\u009a\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009e\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¡\u0001\u001a\u00030\u009a\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b¢\u0001\u0010\u009c\u0001R\u0018\u0010£\u0001\u001a\u00030\u009e\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b¤\u0001\u0010 \u0001R\"\u0010¾\u0001\u001a\n\u0012\u0005\u0012\u00030À\u00010¿\u0001X\u0096\u0004¢\u0006\r\n\u0003\u0010Ã\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u0018\u0010Ä\u0001\u001a\u00030\u009a\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\bÅ\u0001\u0010\u009c\u0001R\u0018\u0010Æ\u0001\u001a\u00030\u009e\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\bÇ\u0001\u0010 \u0001R\u0018\u0010Ì\u0001\u001a\u00030\u009a\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\bÍ\u0001\u0010\u009c\u0001R\u0018\u0010Î\u0001\u001a\u00030\u009e\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\bÏ\u0001\u0010 \u0001¨\u0006Ü\u0001"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/WorkfileVehicleViewController;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabViewController;", "Lcom/cccis/cccone/views/workFile/IWorkfileAreaViewController;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/OnConditionRatingBarListener;", "Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/OnFuelBarChangeListener;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleExteriorListener;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DriveStatusListener;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleInteriorListener;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehiclePointOfImpactListener;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleLicenseCardDelegate;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/OdometerCardDelegate;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailDelegate;", "Lcom/cccis/cccone/views/workFile/menu/addPhoto/AddPhotoFromMenuDelegate;", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/IPhotoCaptureDelegate;", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/IPhotoViewerDelegate;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/VehicleTabDelegate;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "Lcom/cccis/cccone/views/workFile/WorkfileViewController;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/WorkfileVehicleTabViewModel;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/views/workFile/WorkfileViewController;Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/WorkfileVehicleTabViewModel;)V", "uiNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getUiNavigator$androidApp", "()Lcom/cccis/framework/ui/android/UINavigator;", "setUiNavigator$androidApp", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "loader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "getLoader$androidApp", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "setLoader$androidApp", "(Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getResolver$androidApp", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "setResolver$androidApp", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "attachmentResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "getAttachmentResolver$androidApp", "()Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "setAttachmentResolver$androidApp", "(Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;)V", "colorsListFactory", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorsListFactory;", "getColorsListFactory$androidApp", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorsListFactory;", "setColorsListFactory$androidApp", "(Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorsListFactory;)V", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "getClientFeatureService$androidApp", "()Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "setClientFeatureService$androidApp", "(Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "dispatcher", "Lcom/cccis/framework/core/android/async/Dispatcher;", "getDispatcher$androidApp", "()Lcom/cccis/framework/core/android/async/Dispatcher;", "setDispatcher$androidApp", "(Lcom/cccis/framework/core/android/async/Dispatcher;)V", "photoCaptureControllerFactory", "Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "getPhotoCaptureControllerFactory$androidApp", "()Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "setPhotoCaptureControllerFactory$androidApp", "(Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;)V", "workfileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getWorkfileViewModel$androidApp", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "setWorkfileViewModel$androidApp", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "tabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "getTabId", "()Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "photoCaptureController", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;", "photoViewerLauncher", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/PhotoViewerLauncher;", "bottomDialog", "Lcom/cccis/framework/ui/widget/bottomSheet/CCCBottomSheetDialog;", "isVisible", "", "binding", "Lcom/cccis/cccone/databinding/WorkfileTabVehicleBinding;", "kotlin.jvm.PlatformType", "recyclerView", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "getRecyclerView", "()Lcom/airbnb/epoxy/EpoxyRecyclerView;", "recyclerView$delegate", "Lkotlin/Lazy;", "run", "", "configureObservables", "onDispose", "onResume", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onDestroy", "onActivated", "onDeactivated", "onActivityResult", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onPhotoCaptureSessionEnded", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus;", "selectPhotoThumbnail", "thumbnail", "Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "showPhotoViewer", "onPhotoViewerDismissed", "result", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/PhotoViewerDialogResult;", "showCamera", "renderCards", "model", "Lcom/cccis/cccone/views/workFile/models/WorkfileVehicleModel;", "onAddVinClicked", "onDriveStatusChanged", "driveStatus", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DriveStatus;", "onInteriorColorClicked", "currentInteriorColor", "", "onProductionDateClicked", "onRatingChanged", "rating", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/ConditionRatingBar$Rating;", "onFuelLevelChanged", FirebaseAnalytics.Param.LEVEL, "Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", "onExteriorColorClicked", "currentExteriorColor", "paintCodeTextFocusListener", "Landroid/view/View$OnFocusChangeListener;", "getPaintCodeTextFocusListener", "()Landroid/view/View$OnFocusChangeListener;", "paintCodeTextController", "Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "getPaintCodeTextController", "()Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "trimCodeTextFocusListener", "getTrimCodeTextFocusListener", "trimCodeTextController", "getTrimCodeTextController", "showPrimaryPoiBottomSheet", "vm", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehiclePointOfImpactViewModel;", "showSecondaryPoiBottomSheet", "showPoiPickerBottomSheet", "onPrimaryPoiItemClicked", "position", "onSecondaryPoiItemClicked", "getPoiFromDropDown", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DropdownState;", "onSelected", "indicator", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/PointOfImpactIndicator;", "showLicenseStateBottomSheet", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleLicenseViewModel;", "createPickerItems", "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "createPoiPickerItems", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/PoiEntry;", "onLicenseStateItemClicked", "onExpirationDateClicked", "licenseFilters", "", "Landroid/text/InputFilter;", "getLicenseFilters", "()[Landroid/text/InputFilter;", "[Landroid/text/InputFilter;", "licenseNumberTextFocusListener", "getLicenseNumberTextFocusListener", "licenseNumberTextController", "getLicenseNumberTextController", "getUpdatedColor", "Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorPickerResult;", "handleUpdateExteriorColor", "handleUpdateInteriorColor", "odometerTextFocusListener", "getOdometerTextFocusListener", "odometerTextController", "getOdometerTextController", "showDatePicker", "Lcom/cccis/cccone/views/workFile/areas/vehicle/ShowDatePicker;", "showColorSelect", "event", "Lcom/cccis/cccone/views/workFile/areas/vehicle/ShowColorSelect;", "showExteriorColorSelect", "showInteriorColorSelect", "showPoiBottomSheet", "Lcom/cccis/cccone/views/workFile/areas/vehicle/ShowPoiBottomSheet;", "clearableEditTextController", "onPhotoCapturedFromMenu", "sourceTabId", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileVehicleViewController extends WorkfileTabViewController implements IWorkfileAreaViewController, OnConditionRatingBarListener, OnFuelBarChangeListener, VehicleExteriorListener, DriveStatusListener, VehicleInteriorListener, VehiclePointOfImpactListener, VehicleLicenseCardDelegate, OdometerCardDelegate, CoroutineScope, DefaultLifecycleObserver, ThumbnailDelegate, AddPhotoFromMenuDelegate, IPhotoCaptureDelegate, IPhotoViewerDelegate, VehicleTabDelegate {
    public static final int $stable = 8;

    @Inject
    public AttachmentResourceResolver attachmentResolver;
    private final WorkfileTabVehicleBinding binding;
    private CCCBottomSheetDialog bottomDialog;

    @Inject
    public IClientFeatureService clientFeatureService;

    @Inject
    public ColorsListFactory colorsListFactory;
    private final CoroutineContext coroutineContext;

    @Inject
    public Dispatcher dispatcher;
    private boolean isVisible;
    private final InputFilter[] licenseFilters;
    private final ClearableEditTextController licenseNumberTextController;
    private final View.OnFocusChangeListener licenseNumberTextFocusListener;

    @Inject
    public ImageLoader loader;
    private final ClearableEditTextController odometerTextController;
    private final View.OnFocusChangeListener odometerTextFocusListener;
    private final ClearableEditTextController paintCodeTextController;
    private final View.OnFocusChangeListener paintCodeTextFocusListener;
    private WorkfilePhotoCaptureController photoCaptureController;

    @Inject
    public IPhotoCaptureControllerFactory photoCaptureControllerFactory;
    private PhotoViewerLauncher photoViewerLauncher;

    /* JADX INFO: renamed from: recyclerView$delegate, reason: from kotlin metadata */
    private final Lazy recyclerView;

    @Inject
    public ResourceResolver resolver;
    private final WorkfileTabItemIdentifier tabId;
    private final ClearableEditTextController trimCodeTextController;
    private final View.OnFocusChangeListener trimCodeTextFocusListener;

    @Inject
    public UINavigator uiNavigator;
    private final WorkfileVehicleTabViewModel viewModel;

    @Inject
    public WorkfileViewModel workfileViewModel;

    /* JADX INFO: compiled from: WorkFileVehicleViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VehicleColorArea.values().length];
            try {
                iArr[VehicleColorArea.Interior.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VehicleColorArea.Exterior.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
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
    public /* bridge */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileVehicleViewController(BaseActivity activity, INavigationController iNavigationController, WorkfileViewController parent, WorkfileVehicleTabViewModel viewModel) {
        super(activity, R.layout.workfile_tab_vehicle, iNavigationController, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.tabId = WorkfileTabItemIdentifier.Vehicle;
        ViewExtensions viewExtensions = ViewExtensions.INSTANCE;
        View view = this.view;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        this.binding = WorkfileTabVehicleBinding.bind(viewExtensions.firstChild(view));
        this.recyclerView = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileVehicleViewController.recyclerView_delegate$lambda$0(this.f$0);
            }
        });
        this.title = getTabId().title();
        setIconResourceId(Integer.valueOf(R.drawable.vehicle_tab_icon));
        setScreenName(ScreenNames.SCREEN_NAME_WORKFILE_VEHICLE);
        setBackIndicatorDrawable(ResourcesCompat.getDrawable(activity.getResources(), com.cccis.framework.ui.R.drawable.ic_close_white_22dp, null));
        activity.getLifecycle().addObserver(this);
        this.paintCodeTextFocusListener = ViewExtensionsKt.textFieldFocusReleaseListener(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileVehicleViewController.paintCodeTextFocusListener$lambda$0(this.f$0, (TextView) obj);
            }
        });
        this.paintCodeTextController = clearableEditTextController();
        this.trimCodeTextFocusListener = ViewExtensionsKt.textFieldFocusReleaseListener(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileVehicleViewController.trimCodeTextFocusListener$lambda$0(this.f$0, (TextView) obj);
            }
        });
        this.trimCodeTextController = clearableEditTextController();
        this.licenseFilters = WorkfileInputFiltersKt.createLicensePlateInputFilters();
        this.licenseNumberTextFocusListener = ViewExtensionsKt.textFieldFocusReleaseListener(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileVehicleViewController.licenseNumberTextFocusListener$lambda$0(this.f$0, (TextView) obj);
            }
        });
        this.licenseNumberTextController = clearableEditTextController();
        this.odometerTextFocusListener = ViewExtensionsKt.textFieldFocusReleaseListener(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileVehicleViewController.odometerTextFocusListener$lambda$0(this.f$0, (TextView) obj);
            }
        });
        this.odometerTextController = clearableEditTextController();
    }

    public final UINavigator getUiNavigator$androidApp() {
        UINavigator uINavigator = this.uiNavigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiNavigator");
        return null;
    }

    public final void setUiNavigator$androidApp(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.uiNavigator = uINavigator;
    }

    public final ImageLoader getLoader$androidApp() {
        ImageLoader imageLoader = this.loader;
        if (imageLoader != null) {
            return imageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loader");
        return null;
    }

    public final void setLoader$androidApp(ImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(imageLoader, "<set-?>");
        this.loader = imageLoader;
    }

    public final ResourceResolver getResolver$androidApp() {
        ResourceResolver resourceResolver = this.resolver;
        if (resourceResolver != null) {
            return resourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resolver");
        return null;
    }

    public final void setResolver$androidApp(ResourceResolver resourceResolver) {
        Intrinsics.checkNotNullParameter(resourceResolver, "<set-?>");
        this.resolver = resourceResolver;
    }

    public final AttachmentResourceResolver getAttachmentResolver$androidApp() {
        AttachmentResourceResolver attachmentResourceResolver = this.attachmentResolver;
        if (attachmentResourceResolver != null) {
            return attachmentResourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attachmentResolver");
        return null;
    }

    public final void setAttachmentResolver$androidApp(AttachmentResourceResolver attachmentResourceResolver) {
        Intrinsics.checkNotNullParameter(attachmentResourceResolver, "<set-?>");
        this.attachmentResolver = attachmentResourceResolver;
    }

    public final ColorsListFactory getColorsListFactory$androidApp() {
        ColorsListFactory colorsListFactory = this.colorsListFactory;
        if (colorsListFactory != null) {
            return colorsListFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("colorsListFactory");
        return null;
    }

    public final void setColorsListFactory$androidApp(ColorsListFactory colorsListFactory) {
        Intrinsics.checkNotNullParameter(colorsListFactory, "<set-?>");
        this.colorsListFactory = colorsListFactory;
    }

    public final IClientFeatureService getClientFeatureService$androidApp() {
        IClientFeatureService iClientFeatureService = this.clientFeatureService;
        if (iClientFeatureService != null) {
            return iClientFeatureService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clientFeatureService");
        return null;
    }

    public final void setClientFeatureService$androidApp(IClientFeatureService iClientFeatureService) {
        Intrinsics.checkNotNullParameter(iClientFeatureService, "<set-?>");
        this.clientFeatureService = iClientFeatureService;
    }

    public final Dispatcher getDispatcher$androidApp() {
        Dispatcher dispatcher = this.dispatcher;
        if (dispatcher != null) {
            return dispatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }

    public final void setDispatcher$androidApp(Dispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "<set-?>");
        this.dispatcher = dispatcher;
    }

    public final IPhotoCaptureControllerFactory getPhotoCaptureControllerFactory$androidApp() {
        IPhotoCaptureControllerFactory iPhotoCaptureControllerFactory = this.photoCaptureControllerFactory;
        if (iPhotoCaptureControllerFactory != null) {
            return iPhotoCaptureControllerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoCaptureControllerFactory");
        return null;
    }

    public final void setPhotoCaptureControllerFactory$androidApp(IPhotoCaptureControllerFactory iPhotoCaptureControllerFactory) {
        Intrinsics.checkNotNullParameter(iPhotoCaptureControllerFactory, "<set-?>");
        this.photoCaptureControllerFactory = iPhotoCaptureControllerFactory;
    }

    public final WorkfileViewModel getWorkfileViewModel$androidApp() {
        WorkfileViewModel workfileViewModel = this.workfileViewModel;
        if (workfileViewModel != null) {
            return workfileViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileViewModel");
        return null;
    }

    public final void setWorkfileViewModel$androidApp(WorkfileViewModel workfileViewModel) {
        Intrinsics.checkNotNullParameter(workfileViewModel, "<set-?>");
        this.workfileViewModel = workfileViewModel;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController, kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileAreaViewController
    public WorkfileTabItemIdentifier getTabId() {
        return this.tabId;
    }

    private final EpoxyRecyclerView getRecyclerView() {
        Object value = this.recyclerView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EpoxyRecyclerView) value;
    }

    static final EpoxyRecyclerView recyclerView_delegate$lambda$0(WorkfileVehicleViewController workfileVehicleViewController) {
        return (EpoxyRecyclerView) workfileVehicleViewController.view.findViewById(R.id.recyclerView);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        getRecyclerView().addItemDecoration(new EpoxyItemSpacingDecorator(((BaseActivity) this.activity).getResources().getDimensionPixelSize(R.dimen.card_view_list_item_spacing)));
        WorkfileVehicleViewController workfileVehicleViewController = this;
        WorkfilePhotoCaptureController workfilePhotoCaptureControllerCreateInstance = getPhotoCaptureControllerFactory$androidApp().createInstance(workfileVehicleViewController, this);
        workfilePhotoCaptureControllerCreateInstance.execute();
        addViewController(workfilePhotoCaptureControllerCreateInstance);
        this.photoCaptureController = workfilePhotoCaptureControllerCreateInstance;
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        PhotoViewerLauncher photoViewerLauncher = new PhotoViewerLauncher(workfileVehicleViewController, (BaseActivity) activity, this);
        photoViewerLauncher.execute();
        addViewController(photoViewerLauncher);
        this.photoViewerLauncher = photoViewerLauncher;
        configureObservables();
    }

    private final void configureObservables() {
        this.viewModel.getState().observe((LifecycleOwner) this.activity, new WorkFileVehicleViewControllerKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileVehicleViewController.configureObservables$lambda$0(this.f$0, (WorkfileVehicleModel) obj);
            }
        }));
        this.viewModel.getEvents().observe((LifecycleOwner) this.activity, new WorkFileVehicleViewControllerKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileVehicleViewController.configureObservables$lambda$1(this.f$0, (ViewEvent) obj);
            }
        }));
    }

    static final Unit configureObservables$lambda$0(WorkfileVehicleViewController workfileVehicleViewController, WorkfileVehicleModel workfileVehicleModel) {
        if (workfileVehicleModel != null) {
            workfileVehicleViewController.renderCards(workfileVehicleModel);
        }
        return Unit.INSTANCE;
    }

    static final Unit configureObservables$lambda$1(WorkfileVehicleViewController workfileVehicleViewController, ViewEvent viewEvent) {
        if (viewEvent instanceof ShowPoiBottomSheet) {
            workfileVehicleViewController.showPoiBottomSheet((ShowPoiBottomSheet) viewEvent);
        } else if (viewEvent instanceof ShowDatePicker) {
            workfileVehicleViewController.showDatePicker((ShowDatePicker) viewEvent);
        } else if (viewEvent instanceof ShowColorSelect) {
            workfileVehicleViewController.showColorSelect((ShowColorSelect) viewEvent);
        } else if (viewEvent instanceof LaunchCamera) {
            workfileVehicleViewController.showCamera(((LaunchCamera) viewEvent).getViewModel());
        } else if (viewEvent instanceof ViewPhoto) {
            workfileVehicleViewController.showPhotoViewer(((ViewPhoto) viewEvent).getViewModel());
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        getRecyclerView().setAdapter(null);
        this.viewModel.getState().removeObservers((LifecycleOwner) this.activity);
        this.viewModel.getEvents().removeObservers((LifecycleOwner) this.activity);
        super.onDispose();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.isVisible = true;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.isVisible = false;
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        owner.getLifecycle().removeObserver(this);
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        this.viewModel.refreshState();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        super.onDeactivated();
        this.keyboardManager.hideKeyboard();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 284) {
            handleUpdateInteriorColor(resultCode, data);
        } else if (requestCode == 828) {
            handleUpdateExteriorColor(resultCode, data);
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.IPhotoCaptureDelegate
    public void onPhotoCaptureSessionEnded(PhotoCaptureStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (Intrinsics.areEqual(status, PhotoCaptureStatus.CancelCapture.INSTANCE)) {
            return;
        }
        this.viewModel.refreshState();
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.ThumbnailDelegate
    public void selectPhotoThumbnail(ThumbnailViewModel thumbnail) {
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        this.viewModel.onThumbnailClicked(thumbnail);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$showPhotoViewer$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkFileVehicleViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$showPhotoViewer$1", f = "WorkFileVehicleViewController.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, nl = {272}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ThumbnailViewModel $thumbnail;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ThumbnailViewModel thumbnailViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$thumbnail = thumbnailViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileVehicleViewController.this.new AnonymousClass1(this.$thumbnail, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = BuildersKt.withContext(WorkfileVehicleViewController.this.getDispatcher$androidApp().mo11513default(), new WorkfileVehicleViewController$showPhotoViewer$1$result$1(WorkfileVehicleViewController.this, this.$thumbnail, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                WorkfileVehicleViewController.this.onPhotoViewerDismissed((PhotoViewerDialogResult) obj);
            } catch (Exception e) {
                WorkfileVehicleViewController.this.appDialog.displayError(e, "Failed displaying Photo Viewer");
            }
            return Unit.INSTANCE;
        }
    }

    private final void showPhotoViewer(ThumbnailViewModel thumbnail) {
        BuildersKt__Builders_commonKt.launch$default(this, getDispatcher$androidApp().main(), null, new AnonymousClass1(thumbnail, null), 2, null);
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.controller.IPhotoViewerDelegate
    public void onPhotoViewerDismissed(PhotoViewerDialogResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (Intrinsics.areEqual(result, PhotoViewerCancelled.INSTANCE)) {
            return;
        }
        this.viewModel.refreshState();
    }

    private final void showCamera(ThumbnailViewModel viewModel) {
        CameraType cameraType;
        IPermissionManager iPermissionManager = this.permissionManager;
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        if (iPermissionManager.isNeverAskAgainPermission("android.permission.CAMERA", activity)) {
            this.appDialog.displayAlertBar(AppPermissions.Camera.CAMERA_PERMISSION_ERROR, AppPermissions.Camera.CAMERA_PERMISSION_ERROR_TITLE);
            return;
        }
        try {
            boolean zIsFusionAIPhotoFeatureEnabled = FusionAIUtil.isFusionAIPhotoFeatureEnabled(getClientFeatureService$androidApp());
            if (zIsFusionAIPhotoFeatureEnabled) {
                cameraType = CameraType.FusionAI;
            } else {
                cameraType = CameraType.Normal;
            }
            AttachmentClassificationType classificationType = viewModel.getType().getClassificationType();
            WorkfilePhotoCaptureContext workfilePhotoCaptureContext = new WorkfilePhotoCaptureContext(null, null, classificationType, cameraType, CameraMode.Manual, false, false, zIsFusionAIPhotoFeatureEnabled, false, null, viewModel.getLabel(), Boolean.valueOf(viewModel.getType() instanceof PhotoThumbnailType.PrimaryPhoto), ThumbnailViewModelKt.toAnalyticsLabel(viewModel), WorkfilePhotoCaptureContextOrigin.PhotoCard, false, false, false, 115555, null);
            WorkfilePhotoCaptureController workfilePhotoCaptureController = this.photoCaptureController;
            if (workfilePhotoCaptureController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
                workfilePhotoCaptureController = null;
            }
            workfilePhotoCaptureController.startSession(workfilePhotoCaptureContext);
        } catch (Exception e) {
            this.appDialog.displayError(e, "Failed to add photo from camera", null, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    WorkfileVehicleViewController.showCamera$lambda$0(this.f$0, dialogInterface);
                }
            });
        }
    }

    static final void showCamera$lambda$0(WorkfileVehicleViewController workfileVehicleViewController, DialogInterface dialogInterface) {
        WorkfilePhotoCaptureController workfilePhotoCaptureController = workfileVehicleViewController.photoCaptureController;
        if (workfilePhotoCaptureController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoCaptureController");
            workfilePhotoCaptureController = null;
        }
        workfilePhotoCaptureController.endSessionByCancellation();
    }

    private final void renderCards(final WorkfileVehicleModel model) {
        Tracer.traceDebug("RenderCards: PrimaryGuid is " + model.getVehiclePrimary().getThumbnail().getGuid(), new Object[0]);
        this.binding.setViewModel(this.viewModel);
        this.binding.setDelegate(this);
        getRecyclerView().withModels(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileVehicleViewController.renderCards$lambda$0(this.f$0, model, (EpoxyController) obj);
            }
        });
    }

    static final Unit renderCards$lambda$0(WorkfileVehicleViewController workfileVehicleViewController, WorkfileVehicleModel workfileVehicleModel, EpoxyController withModels) {
        Intrinsics.checkNotNullParameter(withModels, "$this$withModels");
        EpoxyController epoxyController = withModels;
        WorkfileCardVehicleBindingModel_ workfileCardVehicleBindingModel_ = new WorkfileCardVehicleBindingModel_();
        WorkfileCardVehicleBindingModel_ workfileCardVehicleBindingModel_2 = workfileCardVehicleBindingModel_;
        workfileCardVehicleBindingModel_2.mo10491id((CharSequence) EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE);
        workfileCardVehicleBindingModel_2.viewModel(workfileVehicleModel.getVehiclePrimary());
        workfileCardVehicleBindingModel_2.loader(workfileVehicleViewController.getLoader$androidApp());
        workfileCardVehicleBindingModel_2.resolver(workfileVehicleViewController.getAttachmentResolver$androidApp());
        WorkfileVehicleViewController workfileVehicleViewController2 = workfileVehicleViewController;
        workfileCardVehicleBindingModel_2.delegate((ThumbnailDelegate) workfileVehicleViewController2);
        epoxyController.add(workfileCardVehicleBindingModel_);
        WorkfileCardVehiclePointOfImpactBindingModel_ workfileCardVehiclePointOfImpactBindingModel_ = new WorkfileCardVehiclePointOfImpactBindingModel_();
        WorkfileCardVehiclePointOfImpactBindingModel_ workfileCardVehiclePointOfImpactBindingModel_2 = workfileCardVehiclePointOfImpactBindingModel_;
        workfileCardVehiclePointOfImpactBindingModel_2.mo10547id((CharSequence) "Point of Impact");
        workfileCardVehiclePointOfImpactBindingModel_2.viewModel(workfileVehicleModel.getPointOfImpact());
        workfileCardVehiclePointOfImpactBindingModel_2.delegate((VehiclePointOfImpactListener) workfileVehicleViewController);
        epoxyController.add(workfileCardVehiclePointOfImpactBindingModel_);
        WorkfileCardVehicleDriveStatusBindingModel_ workfileCardVehicleDriveStatusBindingModel_ = new WorkfileCardVehicleDriveStatusBindingModel_();
        WorkfileCardVehicleDriveStatusBindingModel_ workfileCardVehicleDriveStatusBindingModel_2 = workfileCardVehicleDriveStatusBindingModel_;
        workfileCardVehicleDriveStatusBindingModel_2.mo10507id((CharSequence) "Drive Status");
        VehicleDriveStatusViewModel driveStatus = workfileVehicleModel.getDriveStatus();
        driveStatus.setListener(workfileVehicleViewController);
        workfileCardVehicleDriveStatusBindingModel_2.viewModel(driveStatus);
        epoxyController.add(workfileCardVehicleDriveStatusBindingModel_);
        WorkfileCardVehicleConditionBindingModel_ workfileCardVehicleConditionBindingModel_ = new WorkfileCardVehicleConditionBindingModel_();
        WorkfileCardVehicleConditionBindingModel_ workfileCardVehicleConditionBindingModel_2 = workfileCardVehicleConditionBindingModel_;
        workfileCardVehicleConditionBindingModel_2.mo10499id((CharSequence) "Condition");
        workfileCardVehicleConditionBindingModel_2.viewModel(workfileVehicleModel.getVehicleCondition());
        workfileCardVehicleConditionBindingModel_2.delegate((OnConditionRatingBarListener) workfileVehicleViewController);
        epoxyController.add(workfileCardVehicleConditionBindingModel_);
        WorkfileCardVehicleLicenseBindingModel_ workfileCardVehicleLicenseBindingModel_ = new WorkfileCardVehicleLicenseBindingModel_();
        WorkfileCardVehicleLicenseBindingModel_ workfileCardVehicleLicenseBindingModel_2 = workfileCardVehicleLicenseBindingModel_;
        workfileCardVehicleLicenseBindingModel_2.mo10531id((CharSequence) "License");
        workfileCardVehicleLicenseBindingModel_2.viewModel(workfileVehicleModel.getLicense());
        workfileCardVehicleLicenseBindingModel_2.imageLoader(workfileVehicleViewController.getLoader$androidApp());
        workfileCardVehicleLicenseBindingModel_2.resolver(workfileVehicleViewController.getAttachmentResolver$androidApp());
        workfileCardVehicleLicenseBindingModel_2.delegate((VehicleLicenseCardDelegate) workfileVehicleViewController);
        workfileCardVehicleLicenseBindingModel_2.thumbnailDelegate((ThumbnailDelegate) workfileVehicleViewController2);
        epoxyController.add(workfileCardVehicleLicenseBindingModel_);
        WorkfileCardVehicleExteriorBindingModel_ workfileCardVehicleExteriorBindingModel_ = new WorkfileCardVehicleExteriorBindingModel_();
        WorkfileCardVehicleExteriorBindingModel_ workfileCardVehicleExteriorBindingModel_2 = workfileCardVehicleExteriorBindingModel_;
        workfileCardVehicleExteriorBindingModel_2.mo10515id((CharSequence) "Exterior");
        workfileCardVehicleExteriorBindingModel_2.viewModel(workfileVehicleModel.getExterior());
        workfileCardVehicleExteriorBindingModel_2.thumbnailViewModel(workfileVehicleModel.getExterior().getThumbnail());
        workfileCardVehicleExteriorBindingModel_2.loader(workfileVehicleViewController.getLoader$androidApp());
        workfileCardVehicleExteriorBindingModel_2.resolver(workfileVehicleViewController.getAttachmentResolver$androidApp());
        workfileCardVehicleExteriorBindingModel_2.delegate((VehicleExteriorListener) workfileVehicleViewController);
        workfileCardVehicleExteriorBindingModel_2.thumbnailDelegate((ThumbnailDelegate) workfileVehicleViewController2);
        epoxyController.add(workfileCardVehicleExteriorBindingModel_);
        WorkfileCardVehicleInteriorBindingModel_ workfileCardVehicleInteriorBindingModel_ = new WorkfileCardVehicleInteriorBindingModel_();
        WorkfileCardVehicleInteriorBindingModel_ workfileCardVehicleInteriorBindingModel_2 = workfileCardVehicleInteriorBindingModel_;
        workfileCardVehicleInteriorBindingModel_2.mo10523id((CharSequence) "Interior");
        workfileCardVehicleInteriorBindingModel_2.viewModel(workfileVehicleModel.getInterior());
        workfileCardVehicleInteriorBindingModel_2.thumbnailViewModel(workfileVehicleModel.getInterior().getThumbnail());
        workfileCardVehicleInteriorBindingModel_2.loader(workfileVehicleViewController.getLoader$androidApp());
        workfileCardVehicleInteriorBindingModel_2.resolver(workfileVehicleViewController.getAttachmentResolver$androidApp());
        workfileCardVehicleInteriorBindingModel_2.delegate((VehicleInteriorListener) workfileVehicleViewController);
        workfileCardVehicleInteriorBindingModel_2.thumbnailDelegate((ThumbnailDelegate) workfileVehicleViewController2);
        epoxyController.add(workfileCardVehicleInteriorBindingModel_);
        WorkfileCardVehicleOdometerBindingModel_ workfileCardVehicleOdometerBindingModel_ = new WorkfileCardVehicleOdometerBindingModel_();
        WorkfileCardVehicleOdometerBindingModel_ workfileCardVehicleOdometerBindingModel_2 = workfileCardVehicleOdometerBindingModel_;
        workfileCardVehicleOdometerBindingModel_2.mo10539id((CharSequence) "Odometer");
        workfileCardVehicleOdometerBindingModel_2.viewModel(workfileVehicleModel.getOdometer());
        workfileCardVehicleOdometerBindingModel_2.thumbnailViewModel(workfileVehicleModel.getOdometer().getThumbnail());
        workfileCardVehicleOdometerBindingModel_2.loader(workfileVehicleViewController.getLoader$androidApp());
        workfileCardVehicleOdometerBindingModel_2.resolver(workfileVehicleViewController.getAttachmentResolver$androidApp());
        workfileCardVehicleOdometerBindingModel_2.delegate((OdometerCardDelegate) workfileVehicleViewController);
        workfileCardVehicleOdometerBindingModel_2.thumbnailDelegate((ThumbnailDelegate) workfileVehicleViewController2);
        epoxyController.add(workfileCardVehicleOdometerBindingModel_);
        WorkfileCardFuelLevelBindingModel_ workfileCardFuelLevelBindingModel_ = new WorkfileCardFuelLevelBindingModel_();
        WorkfileCardFuelLevelBindingModel_ workfileCardFuelLevelBindingModel_2 = workfileCardFuelLevelBindingModel_;
        workfileCardFuelLevelBindingModel_2.mo10371id((CharSequence) "Fuel Level");
        workfileCardFuelLevelBindingModel_2.viewModel(workfileVehicleModel.getFuelLevel());
        workfileCardFuelLevelBindingModel_2.delegate((OnFuelBarChangeListener) workfileVehicleViewController);
        epoxyController.add(workfileCardFuelLevelBindingModel_);
        if (workfileVehicleViewController.viewModel.isVinAllowedToAdd()) {
            WorkfileTabBottomSpaceBindingModel_ workfileTabBottomSpaceBindingModel_ = new WorkfileTabBottomSpaceBindingModel_();
            workfileTabBottomSpaceBindingModel_.mo10555id((CharSequence) "wf-overview-bottom");
            epoxyController.add(workfileTabBottomSpaceBindingModel_);
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.VehicleTabDelegate
    public void onAddVinClicked() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, EventNames.EVENT_NAME_VEHICLE_VIN_SCAN_BUTTON_SELECTED, null);
        UINavigator subsequentTransitions = getUiNavigator$androidApp().setNextUI(VinScannerActivity.class).setExitTransitionResourceId(com.cccis.framework.ui.R.anim.hold).setEnterTransitionResourceId(com.cccis.framework.ui.R.anim.slide_in_bottom).setSubsequentTransitions(com.cccis.framework.ui.R.anim.hold, com.cccis.framework.ui.R.anim.slide_out_bottom);
        Bundle bundle = new Bundle();
        bundle.putInt(VinScannerActivity.modeKey, VinScannerMode.AddVehicle.ordinal());
        bundle.putInt(VinScannerActivity.sourceKey, AddVinToWorkfileSource.VehicleTab.ordinal());
        bundle.putLong(VinScannerActivity.wfIdToUpdateKey, this.viewModel.getWorkFileID());
        subsequentTransitions.showNextUI(bundle);
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.DriveStatusListener
    public void onDriveStatusChanged(DriveStatus driveStatus) {
        Intrinsics.checkNotNullParameter(driveStatus, "driveStatus");
        this.viewModel.onDriveStatusChanged(driveStatus);
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleInteriorListener
    public void onInteriorColorClicked(String currentInteriorColor) {
        Intrinsics.checkNotNullParameter(currentInteriorColor, "currentInteriorColor");
        boolean z = this.isVisible;
        if (z) {
            this.isVisible = !z;
            this.viewModel.onInteriorColorClicked();
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleInteriorListener
    public void onProductionDateClicked() {
        this.viewModel.onProductionDateClicked();
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.controls.OnConditionRatingBarListener
    public void onRatingChanged(ConditionRatingBar.Rating rating) {
        Intrinsics.checkNotNullParameter(rating, "rating");
        this.viewModel.onVehicleConditionChanged(VehicleConditionViewModelKt.toCondition(rating));
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.OnFuelBarChangeListener
    public void onFuelLevelChanged(FuelLevelBar.FuelLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.viewModel.onFuelLevelChanged(FuelLevelBarDataBindingKt.toInt(level));
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleExteriorListener
    public void onExteriorColorClicked(String currentExteriorColor) {
        Intrinsics.checkNotNullParameter(currentExteriorColor, "currentExteriorColor");
        boolean z = this.isVisible;
        if (z) {
            this.isVisible = !z;
            this.viewModel.onExteriorColorClicked();
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleExteriorListener
    public View.OnFocusChangeListener getPaintCodeTextFocusListener() {
        return this.paintCodeTextFocusListener;
    }

    static final Unit paintCodeTextFocusListener$lambda$0(WorkfileVehicleViewController workfileVehicleViewController, TextView paintCode) {
        Intrinsics.checkNotNullParameter(paintCode, "paintCode");
        workfileVehicleViewController.viewModel.onPaintCodeChanged(ViewExtensionsKt.textString(paintCode));
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleExteriorListener
    public ClearableEditTextController getPaintCodeTextController() {
        return this.paintCodeTextController;
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleExteriorListener
    public View.OnFocusChangeListener getTrimCodeTextFocusListener() {
        return this.trimCodeTextFocusListener;
    }

    static final Unit trimCodeTextFocusListener$lambda$0(WorkfileVehicleViewController workfileVehicleViewController, TextView trimCode) {
        Intrinsics.checkNotNullParameter(trimCode, "trimCode");
        workfileVehicleViewController.viewModel.onTrimCodeChanged(ViewExtensionsKt.textString(trimCode));
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleExteriorListener
    public ClearableEditTextController getTrimCodeTextController() {
        return this.trimCodeTextController;
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactListener
    public void showPrimaryPoiBottomSheet(VehiclePointOfImpactViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        vm.setPrimaryClicked(true);
        showPoiPickerBottomSheet(vm);
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactListener
    public void showSecondaryPoiBottomSheet(VehiclePointOfImpactViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        vm.setPrimaryClicked(false);
        showPoiPickerBottomSheet(vm);
    }

    private final void showPoiPickerBottomSheet(VehiclePointOfImpactViewModel vm) {
        BottomSheetPickerView bottomSheetPickerViewInitBottomSheetPickerAdapter;
        Boolean isPrimaryClicked = vm.getIsPrimaryClicked();
        Intrinsics.checkNotNull(isPrimaryClicked);
        if (isPrimaryClicked.booleanValue()) {
            Context activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            bottomSheetPickerViewInitBottomSheetPickerAdapter = new BottomSheetPickerView(activity, R.string.vehicleCardFieldPrimaryPointOfImpact).initBottomSheetPickerAdapter(new BottomSheetPoiPickerAdapter(createPoiPickerItems(vm.getPrimaryDropdownState().getEntries()), this, vm, vm.getPrimaryDropdownState().getSelectedEntryIndex()));
        } else {
            Context activity2 = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity2, "activity");
            bottomSheetPickerViewInitBottomSheetPickerAdapter = new BottomSheetPickerView(activity2, R.string.vehicleCardFieldSecondaryPointOfImpact).initBottomSheetPickerAdapter(new BottomSheetPoiPickerAdapter(createPoiPickerItems(vm.getSecondaryDropdownState().getEntries()), this, vm, vm.getSecondaryDropdownState().getSelectedEntryIndex()));
        }
        Context activity3 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity3, "activity");
        CCCBottomSheetDialog cCCBottomSheetDialog = new CCCBottomSheetDialog(activity3, R.style.BottomSheetDialogTheme);
        CCCBottomSheetDialog cCCBottomSheetDialog2 = null;
        if (bottomSheetPickerViewInitBottomSheetPickerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sheet");
            bottomSheetPickerViewInitBottomSheetPickerAdapter = null;
        }
        CCCBottomSheetDialog cCCBottomSheetDialogInitContentView = cCCBottomSheetDialog.initContentView(bottomSheetPickerViewInitBottomSheetPickerAdapter);
        this.bottomDialog = cCCBottomSheetDialogInitContentView;
        if (cCCBottomSheetDialogInitContentView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
        } else {
            cCCBottomSheetDialog2 = cCCBottomSheetDialogInitContentView;
        }
        cCCBottomSheetDialog2.show();
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactListener
    public void onPrimaryPoiItemClicked(int position, VehiclePointOfImpactViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        CCCBottomSheetDialog cCCBottomSheetDialog = this.bottomDialog;
        if (cCCBottomSheetDialog != null) {
            if (cCCBottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
                cCCBottomSheetDialog = null;
            }
            cCCBottomSheetDialog.dismiss();
        }
        PointOfImpact poiFromDropDown = getPoiFromDropDown(position, vm.getPrimaryDropdownState());
        if (poiFromDropDown != null) {
            this.viewModel.onChangePoi(poiFromDropDown, PointOfImpactOrdinal.Primary);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehiclePointOfImpactListener
    public void onSecondaryPoiItemClicked(int position, VehiclePointOfImpactViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        CCCBottomSheetDialog cCCBottomSheetDialog = this.bottomDialog;
        if (cCCBottomSheetDialog != null) {
            if (cCCBottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
                cCCBottomSheetDialog = null;
            }
            cCCBottomSheetDialog.dismiss();
        }
        PointOfImpact poiFromDropDown = getPoiFromDropDown(position, vm.getSecondaryDropdownState());
        if (poiFromDropDown != null) {
            this.viewModel.onChangePoi(poiFromDropDown, PointOfImpactOrdinal.Secondary);
        }
    }

    private final PointOfImpact getPoiFromDropDown(int position, DropdownState state) {
        PoiEntry poiEntry = (PoiEntry) CollectionsKt.getOrNull(state.getEntries(), position);
        if (poiEntry != null) {
            return poiEntry.getPoi();
        }
        return null;
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.controls.OnPoiSelectedListener
    public void onSelected(PointOfImpactIndicator indicator) {
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        this.viewModel.onPoiSelected(VehiclePointOfImpactViewModelKt.toPoi(indicator));
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseCardDelegate
    public void showLicenseStateBottomSheet(VehicleLicenseViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Context activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        BottomSheetPickerView bottomSheetPickerViewInitBottomSheetPickerAdapter = new BottomSheetPickerView(activity, R.string.vehicleCardFieldState).initBottomSheetPickerAdapter(new BottomSheetPickerAdapter(createPickerItems(vm.getDropdownEntries()), this, vm.getSelectedDropdownItemIndex(), true).initViewModel(vm));
        Context activity2 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity2, "activity");
        CCCBottomSheetDialog cCCBottomSheetDialogInitContentView = new CCCBottomSheetDialog(activity2, R.style.BottomSheetDialogTheme).initContentView(bottomSheetPickerViewInitBottomSheetPickerAdapter);
        this.bottomDialog = cCCBottomSheetDialogInitContentView;
        if (cCCBottomSheetDialogInitContentView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
            cCCBottomSheetDialogInitContentView = null;
        }
        cCCBottomSheetDialogInitContentView.show();
    }

    private final List<BottomSheetPickerItem> createPickerItems(List<String> entries) {
        List<String> list = entries;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            arrayList.add(new BottomSheetPickerItem(0L, str, str));
        }
        return arrayList;
    }

    private final List<BottomSheetPickerItem> createPoiPickerItems(List<PoiEntry> entries) {
        List<PoiEntry> list = entries;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PoiEntry poiEntry : list) {
            arrayList.add(new BottomSheetPickerItem(0L, poiEntry.getLabel(), poiEntry.getPoi()));
        }
        return arrayList;
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseCardDelegate
    public void onLicenseStateItemClicked(int position, VehicleLicenseViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        CCCBottomSheetDialog cCCBottomSheetDialog = this.bottomDialog;
        if (cCCBottomSheetDialog != null) {
            if (cCCBottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
                cCCBottomSheetDialog = null;
            }
            cCCBottomSheetDialog.dismiss();
        }
        this.viewModel.onLicenseStateChanged(vm.getDropdownEntries().get(position));
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseCardDelegate
    public void onExpirationDateClicked() {
        this.viewModel.onLicenseExpirationDateClicked();
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseCardDelegate
    public InputFilter[] getLicenseFilters() {
        return this.licenseFilters;
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseCardDelegate
    public View.OnFocusChangeListener getLicenseNumberTextFocusListener() {
        return this.licenseNumberTextFocusListener;
    }

    static final Unit licenseNumberTextFocusListener$lambda$0(WorkfileVehicleViewController workfileVehicleViewController, TextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        workfileVehicleViewController.viewModel.onLicenseNumberChanged(it.getText().toString());
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleLicenseCardDelegate
    public ClearableEditTextController getLicenseNumberTextController() {
        return this.licenseNumberTextController;
    }

    private final ColorPickerResult getUpdatedColor(Intent intent) {
        Context activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        return EditColorViewControllerKt.getColorPickerResult(intent, EditColorViewControllerKt.editColorIntentKey(activity));
    }

    private final void handleUpdateExteriorColor(int resultCode, Intent data) {
        ColorPickerResult updatedColor;
        if (resultCode != -1 || data == null || (updatedColor = getUpdatedColor(data)) == null) {
            return;
        }
        this.viewModel.onColorChanged(updatedColor.getColor(), VehicleColorArea.Exterior, updatedColor.getSource());
    }

    private final void handleUpdateInteriorColor(int resultCode, Intent data) {
        ColorPickerResult updatedColor;
        if (resultCode != -1 || data == null || (updatedColor = getUpdatedColor(data)) == null) {
            return;
        }
        this.viewModel.onColorChanged(updatedColor.getColor(), VehicleColorArea.Interior, updatedColor.getSource());
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.OdometerCardDelegate
    public View.OnFocusChangeListener getOdometerTextFocusListener() {
        return this.odometerTextFocusListener;
    }

    static final Unit odometerTextFocusListener$lambda$0(WorkfileVehicleViewController workfileVehicleViewController, TextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WorkfileVehicleTabViewModel workfileVehicleTabViewModel = workfileVehicleViewController.viewModel;
        Number numericValue = ((NumericTextInputEditText) it).getNumericValue();
        workfileVehicleTabViewModel.onOdometerChanged(numericValue instanceof Long ? (Long) numericValue : null);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.OdometerCardDelegate
    public ClearableEditTextController getOdometerTextController() {
        return this.odometerTextController;
    }

    private final void showDatePicker(ShowDatePicker data) {
        final VehicleDateField field = data.getField();
        MonthYearPickerDialogFragment instance$default = MonthYearPickerDialogFragment.Companion.getInstance$default(MonthYearPickerDialogFragment.INSTANCE, data.getMonth(), data.getYear(), data.getMinDate(), data.getMaxDate(), 0, 16, null);
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        if (FragmentUtil.canCommitFragmentTransaction((FragmentActivity) activity)) {
            instance$default.show(((BaseActivity) this.activity).getSupportFragmentManager(), (String) null);
            instance$default.setDateChangeListener(new MonthYearPickerDialog.DateChangeListener() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$showDatePicker$1$1
                @Override // com.cccis.framework.monthYearPicker.MonthYearPickerDialog.DateChangeListener
                public void onDateChanged(int year, int monthOfYear) {
                }

                @Override // com.cccis.framework.monthYearPicker.MonthYearPickerDialog.DateChangeListener
                public void onDateSet(int year, int monthOfYear) {
                    this.this$0.viewModel.updateDate(field, LocalDate.of(year, DateExtensionsKt.toOneIndexedMonth(monthOfYear), 1));
                }
            });
        }
    }

    private final void showColorSelect(ShowColorSelect event) {
        int i = WhenMappings.$EnumSwitchMapping$0[event.getArea().ordinal()];
        if (i == 1) {
            showInteriorColorSelect(event);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            showExteriorColorSelect(event);
        }
    }

    private final void showExteriorColorSelect(ShowColorSelect event) {
        ColorPickerViewModel colorPickerViewModelCreateExteriorColorPickerViewModel = ColorPickerViewModel.INSTANCE.createExteriorColorPickerViewModel(event.getCurrentColor(), getResolver$androidApp(), getColorsListFactory$androidApp());
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        EditColorViewControllerKt.startEditExteriorColorActivity(activity, colorPickerViewModelCreateExteriorColorPickerViewModel);
    }

    private final void showInteriorColorSelect(ShowColorSelect event) {
        ColorPickerViewModel colorPickerViewModelCreateInteriorColorPickerViewModel = ColorPickerViewModel.INSTANCE.createInteriorColorPickerViewModel(event.getCurrentColor(), getResolver$androidApp(), getColorsListFactory$androidApp());
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        EditColorViewControllerKt.startEditInteriorColorActivity(activity, colorPickerViewModelCreateInteriorColorPickerViewModel);
    }

    private final void showPoiBottomSheet(final ShowPoiBottomSheet event) {
        VehiclePoiPickerDialogBinding vehiclePoiPickerDialogBinding = (VehiclePoiPickerDialogBinding) DataBindingUtil.inflate(((BaseActivity) this.activity).getLayoutInflater(), R.layout.vehicle_poi_picker_dialog, null, false);
        FrameLayout primaryClick = vehiclePoiPickerDialogBinding.primaryClick;
        Intrinsics.checkNotNullExpressionValue(primaryClick, "primaryClick");
        FrameLayout secondaryClick = vehiclePoiPickerDialogBinding.secondaryClick;
        Intrinsics.checkNotNullExpressionValue(secondaryClick, "secondaryClick");
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.activity);
        bottomSheetDialog.setContentView(vehiclePoiPickerDialogBinding.getRoot());
        primaryClick.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WorkfileVehicleViewController.showPoiBottomSheet$lambda$0$0(this.f$0, event, bottomSheetDialog, view);
            }
        });
        secondaryClick.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WorkfileVehicleViewController.showPoiBottomSheet$lambda$0$1(this.f$0, event, bottomSheetDialog, view);
            }
        });
        bottomSheetDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPoiBottomSheet$lambda$0$0(WorkfileVehicleViewController workfileVehicleViewController, ShowPoiBottomSheet showPoiBottomSheet, BottomSheetDialog bottomSheetDialog, View view) {
        WorkfileVehicleTabViewModel workfileVehicleTabViewModel = workfileVehicleViewController.viewModel;
        PointOfImpactIndicator indicator = showPoiBottomSheet.getIndicator();
        workfileVehicleTabViewModel.onChangePoi(indicator != null ? VehiclePointOfImpactViewModelKt.toPoi(indicator) : null, PointOfImpactOrdinal.Primary);
        bottomSheetDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPoiBottomSheet$lambda$0$1(WorkfileVehicleViewController workfileVehicleViewController, ShowPoiBottomSheet showPoiBottomSheet, BottomSheetDialog bottomSheetDialog, View view) {
        WorkfileVehicleTabViewModel workfileVehicleTabViewModel = workfileVehicleViewController.viewModel;
        PointOfImpactIndicator indicator = showPoiBottomSheet.getIndicator();
        workfileVehicleTabViewModel.onChangePoi(indicator != null ? VehiclePointOfImpactViewModelKt.toPoi(indicator) : null, PointOfImpactOrdinal.Secondary);
        bottomSheetDialog.dismiss();
    }

    private final ClearableEditTextController clearableEditTextController() {
        Context context = this.activity;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.content.Context");
        return new ClearableEditTextController(context, 0, 2, null);
    }

    @Override // com.cccis.cccone.views.workFile.menu.addPhoto.AddPhotoFromMenuDelegate
    public void onPhotoCapturedFromMenu(WorkfileTabItemIdentifier sourceTabId) {
        Intrinsics.checkNotNullParameter(sourceTabId, "sourceTabId");
        this.viewModel.refreshState();
    }
}
