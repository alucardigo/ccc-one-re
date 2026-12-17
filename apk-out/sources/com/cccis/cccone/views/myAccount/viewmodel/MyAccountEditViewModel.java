package com.cccis.cccone.views.myAccount.viewmodel;

import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.compose.component.TextFieldProperty;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.ContactPhoneType;
import com.cccis.cccone.p002domainobjects.worker.EmergencyContactRelationshipType;
import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.cccone.services.worker.IWorkerService;
import com.cccis.cccone.views.myAccount.MyAccountCache;
import com.cccis.cccone.views.myAccount.util.RequiredFieldUtil;
import com.cccis.cccone.views.navigationHub.user_profile.MyAccountDataChanged;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.domainObjects.StatesList;
import com.cccis.framework.core.common.domainObjects.USState;
import com.cccis.framework.core.common.tools.DateExtensionsKt;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import j$.util.DesugarDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MyAccountEditViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010T\u001a\u00020U2\b\u00105\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0002\u0010VJ\u000e\u0010W\u001a\u00020U2\u0006\u0010X\u001a\u00020\u0011J\u0006\u0010Y\u001a\u00020ZJ\u000e\u0010[\u001a\u00020ZH\u0086@¢\u0006\u0002\u0010\\J\u0010\u0010]\u001a\u00020U2\u0006\u0010X\u001a\u00020\u0011H\u0002J\u0010\u0010^\u001a\u0002092\u0006\u0010_\u001a\u00020\u001bH\u0002J\u0010\u0010`\u001a\u00020\u001b2\u0006\u0010a\u001a\u000209H\u0002J\u000e\u0010b\u001a\u00020\u001b2\u0006\u0010a\u001a\u000209J\u0006\u0010c\u001a\u00020UJ\u000e\u0010d\u001a\u00020U2\u0006\u0010e\u001a\u00020\u001bJ\u000e\u0010f\u001a\u00020U2\u0006\u0010g\u001a\u00020\u001bJ\u000e\u0010h\u001a\u00020U2\u0006\u0010g\u001a\u00020\u001bJ\u000e\u0010i\u001a\u00020U2\u0006\u0010j\u001a\u00020\u001bJ\u000e\u0010k\u001a\u00020U2\u0006\u0010g\u001a\u00020\u001bJ\u000e\u0010l\u001a\u00020U2\u0006\u0010g\u001a\u00020\u001bJ\u000e\u0010m\u001a\u00020U2\u0006\u0010n\u001a\u00020oJ\u000e\u0010p\u001a\u00020U2\u0006\u0010q\u001a\u00020oR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR0\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u001d8F¢\u0006\u0006\u001a\u0004\b(\u0010\u001fR0\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R\u001a\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u001d8F¢\u0006\u0006\u001a\u0004\b.\u0010\u001fR0\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010#\"\u0004\b1\u0010%R\u001a\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u001d8F¢\u0006\u0006\u001a\u0004\b4\u0010\u001fR0\u00105\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010#\"\u0004\b7\u0010%R\u001a\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u001a0\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u001a0\u001d8F¢\u0006\u0006\u001a\u0004\b;\u0010\u001fR0\u0010<\u001a\b\u0012\u0004\u0012\u0002090\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u0002090\u001a@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010#\"\u0004\b>\u0010%R\u001a\u0010?\u001a\u00020@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010E\u001a\u00020FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020M0L¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020M0L¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010OR\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020M0L¢\u0006\b\n\u0000\u001a\u0004\bS\u0010O¨\u0006r"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;", "Landroidx/lifecycle/ViewModel;", "workerService", "Lcom/cccis/cccone/services/worker/IWorkerService;", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "cache", "Lcom/cccis/cccone/views/myAccount/MyAccountCache;", "stateList", "Lcom/cccis/framework/core/common/domainObjects/StatesList;", "eventBus", "Lcom/squareup/otto/Bus;", "<init>", "(Lcom/cccis/cccone/services/worker/IWorkerService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/views/myAccount/MyAccountCache;Lcom/cccis/framework/core/common/domainObjects/StatesList;Lcom/squareup/otto/Bus;)V", "pendingWorker", "Lcom/cccis/cccone/domainobjects/worker/Worker;", "getPendingWorker", "()Lcom/cccis/cccone/domainobjects/worker/Worker;", "setPendingWorker", "(Lcom/cccis/cccone/domainobjects/worker/Worker;)V", "bundler", "Lcom/cccis/cccone/views/myAccount/viewmodel/EditMyAccountBundler;", "_firstNameFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "", "firstNameFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getFirstNameFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "newValue", "firstName", "getFirstName", "()Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "setFirstName", "(Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;)V", "_middleFlow", "middleFlow", "getMiddleFlow", "middle", "getMiddle", "setMiddle", "_lastNameFlow", "lastNameFlow", "getLastNameFlow", "lastName", "getLastName", "setLastName", "_displayNameFlow", "displayNameFlow", "getDisplayNameFlow", "displayName", "getDisplayName", "setDisplayName", "_dateOfBirthFlow", "Ljava/util/Date;", "dateOfBirthFlow", "getDateOfBirthFlow", "dateOfBirth", "getDateOfBirth", "setDateOfBirth", "contactInfo", "Lcom/cccis/cccone/views/myAccount/viewmodel/ContactInfoModel;", "getContactInfo", "()Lcom/cccis/cccone/views/myAccount/viewmodel/ContactInfoModel;", "setContactInfo", "(Lcom/cccis/cccone/views/myAccount/viewmodel/ContactInfoModel;)V", "emergencyContactInfo", "Lcom/cccis/cccone/views/myAccount/viewmodel/EmergencyContactInfoModel;", "getEmergencyContactInfo", "()Lcom/cccis/cccone/views/myAccount/viewmodel/EmergencyContactInfoModel;", "setEmergencyContactInfo", "(Lcom/cccis/cccone/views/myAccount/viewmodel/EmergencyContactInfoModel;)V", "states", "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", "getStates", "()Ljava/util/List;", "phoneTypes", "getPhoneTypes", "relationTypes", "getRelationTypes", "preLoad", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateState", "worker", "validate", "", EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensurePhoneFormat", "convertToOffsetDate", "s", "convertToOffsetDateString", "d", "convertToLocalDateString", "trackValidateError", "updateStateCode", "stateCode", "updatePrimaryPhoneType", "type", "updateAlternatePhoneType", "updateEmergencyRelationship", "relation", "updateEmergencyPrimaryPhoneType", "updateEmergencyAlternatePhoneType", "restoreState", "savedInstanceState", "Landroid/os/Bundle;", "saveState", "outState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyAccountEditViewModel extends ViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<TextFieldProperty<Date>> _dateOfBirthFlow;
    private MutableStateFlow<TextFieldProperty<String>> _displayNameFlow;
    private MutableStateFlow<TextFieldProperty<String>> _firstNameFlow;
    private MutableStateFlow<TextFieldProperty<String>> _lastNameFlow;
    private MutableStateFlow<TextFieldProperty<String>> _middleFlow;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appVM;
    private final EditMyAccountBundler bundler;
    private final MyAccountCache cache;
    private ContactInfoModel contactInfo;
    private TextFieldProperty<Date> dateOfBirth;
    private TextFieldProperty<String> displayName;
    private EmergencyContactInfoModel emergencyContactInfo;
    private final Bus eventBus;
    private TextFieldProperty<String> firstName;
    private TextFieldProperty<String> lastName;
    private TextFieldProperty<String> middle;
    private Worker pendingWorker;
    private final List<BottomSheetPickerItem> phoneTypes;
    private final List<BottomSheetPickerItem> relationTypes;
    private final List<BottomSheetPickerItem> states;
    private final IWorkerService workerService;

    /* JADX INFO: renamed from: com.cccis.cccone.views.myAccount.viewmodel.MyAccountEditViewModel$preLoad$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyAccountEditViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myAccount.viewmodel.MyAccountEditViewModel", f = "MyAccountEditViewModel.kt", i = {0, 0, 0}, l = {154}, m = "preLoad", n = {"displayName", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "$i$a$-let-MyAccountEditViewModel$preLoad$2"}, nl = {155}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return MyAccountEditViewModel.this.preLoad(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myAccount.viewmodel.MyAccountEditViewModel$save$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MyAccountEditViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myAccount.viewmodel.MyAccountEditViewModel", f = "MyAccountEditViewModel.kt", i = {0, 0}, l = {195}, m = EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, n = {"it", "$i$a$-let-MyAccountEditViewModel$save$2"}, nl = {196}, s = {"L$0", "I$0"}, v = 2)
    static final class C10951 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10951(Continuation<? super C10951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyAccountEditViewModel.this.save(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MyAccountEditViewModel(IWorkerService workerService, AppViewModel appVM, IAnalyticsService analyticsService, MyAccountCache cache, StatesList stateList, Bus eventBus) {
        Intrinsics.checkNotNullParameter(workerService, "workerService");
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(stateList, "stateList");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        this.workerService = workerService;
        this.appVM = appVM;
        this.analyticsService = analyticsService;
        this.cache = cache;
        this.eventBus = eventBus;
        this.bundler = new EditMyAccountBundler(this);
        this._firstNameFlow = StateFlowKt.MutableStateFlow(new TextFieldProperty("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appVM, "firstName"), 35, null, false, null, 114, null));
        this.firstName = new TextFieldProperty<>("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appVM, "firstName"), 35, null, false, null, 114, null);
        this._middleFlow = StateFlowKt.MutableStateFlow(new TextFieldProperty("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appVM, "middleInitial"), 1, null, false, null, 114, null));
        this.middle = new TextFieldProperty<>("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appVM, "middleInitial"), 1, null, false, null, 114, null);
        this._lastNameFlow = StateFlowKt.MutableStateFlow(new TextFieldProperty("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appVM, "lastName"), 35, null, false, null, 114, null));
        this.lastName = new TextFieldProperty<>("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appVM, "lastName"), 35, null, false, null, 114, null);
        this._displayNameFlow = StateFlowKt.MutableStateFlow(new TextFieldProperty("", false, true, 35, null, false, null, 114, null));
        this.displayName = new TextFieldProperty<>("", false, true, 35, null, false, null, 114, null);
        this._dateOfBirthFlow = StateFlowKt.MutableStateFlow(new TextFieldProperty(new Date(), false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appVM, "birthDate"), 12, null, false, null, 114, null));
        this.dateOfBirth = new TextFieldProperty<>(new Date(), false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appVM, "birthDate"), 12, null, false, null, 114, null);
        int i = 30;
        DefaultConstructorMarker defaultConstructorMarker = null;
        TextFieldProperty textFieldProperty = null;
        PhoneModel phoneModel = null;
        PhoneModel phoneModel2 = null;
        this.contactInfo = new ContactInfoModel(appVM, null, textFieldProperty, phoneModel, phoneModel2, i, defaultConstructorMarker);
        this.emergencyContactInfo = new EmergencyContactInfoModel(appVM, 0 == true ? 1 : 0, textFieldProperty, phoneModel, phoneModel2, i, defaultConstructorMarker);
        List<USState> list = stateList.getList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (USState uSState : list) {
            long jHashCode = uSState.hashCode();
            String abbrev = uSState.abbrev;
            Intrinsics.checkNotNullExpressionValue(abbrev, "abbrev");
            arrayList.add(new BottomSheetPickerItem(jHashCode, abbrev, uSState));
        }
        this.states = arrayList;
        List<ContactPhoneType> listListOf = CollectionsKt.listOf((Object[]) new ContactPhoneType[]{ContactPhoneType.Business, ContactPhoneType.Mobile, ContactPhoneType.Day, ContactPhoneType.Evening, ContactPhoneType.Fax, ContactPhoneType.Other});
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        for (ContactPhoneType contactPhoneType : listListOf) {
            arrayList2.add(new BottomSheetPickerItem(contactPhoneType.getId(), contactPhoneType.toString(), contactPhoneType));
        }
        this.phoneTypes = arrayList2;
        List<EmergencyContactRelationshipType> listListOf2 = CollectionsKt.listOf((Object[]) new EmergencyContactRelationshipType[]{EmergencyContactRelationshipType.Spouse, EmergencyContactRelationshipType.Relative, EmergencyContactRelationshipType.Friend, EmergencyContactRelationshipType.Other});
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf2, 10));
        for (EmergencyContactRelationshipType emergencyContactRelationshipType : listListOf2) {
            arrayList3.add(new BottomSheetPickerItem(emergencyContactRelationshipType.getValue(), emergencyContactRelationshipType.toString(), emergencyContactRelationshipType));
        }
        this.relationTypes = arrayList3;
    }

    public final Worker getPendingWorker() {
        return this.pendingWorker;
    }

    public final void setPendingWorker(Worker worker) {
        this.pendingWorker = worker;
    }

    public final StateFlow<TextFieldProperty<String>> getFirstNameFlow() {
        return this._firstNameFlow;
    }

    public final TextFieldProperty<String> getFirstName() {
        return this.firstName;
    }

    public final void setFirstName(TextFieldProperty<String> newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        this.firstName = newValue;
        this._firstNameFlow.setValue(newValue);
        Worker worker = this.pendingWorker;
        if (worker != null) {
            worker.setFirstName(newValue.getValue());
        }
    }

    public final StateFlow<TextFieldProperty<String>> getMiddleFlow() {
        return this._middleFlow;
    }

    public final TextFieldProperty<String> getMiddle() {
        return this.middle;
    }

    public final void setMiddle(TextFieldProperty<String> newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        this.middle = newValue;
        this._middleFlow.setValue(newValue);
        Worker worker = this.pendingWorker;
        if (worker != null) {
            worker.setMiddleInitial(newValue.getValue());
        }
    }

    public final StateFlow<TextFieldProperty<String>> getLastNameFlow() {
        return this._lastNameFlow;
    }

    public final TextFieldProperty<String> getLastName() {
        return this.lastName;
    }

    public final void setLastName(TextFieldProperty<String> newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        this.lastName = newValue;
        this._lastNameFlow.setValue(newValue);
        Worker worker = this.pendingWorker;
        if (worker != null) {
            worker.setLastName(newValue.getValue());
        }
    }

    public final StateFlow<TextFieldProperty<String>> getDisplayNameFlow() {
        return this._displayNameFlow;
    }

    public final TextFieldProperty<String> getDisplayName() {
        return this.displayName;
    }

    public final void setDisplayName(TextFieldProperty<String> newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        this.displayName = newValue;
        this._displayNameFlow.setValue(newValue);
        Worker worker = this.pendingWorker;
        if (worker != null) {
            worker.setDisplayName(newValue.getValue());
        }
    }

    public final StateFlow<TextFieldProperty<Date>> getDateOfBirthFlow() {
        return this._dateOfBirthFlow;
    }

    public final TextFieldProperty<Date> getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final void setDateOfBirth(TextFieldProperty<Date> newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        this.dateOfBirth = newValue;
        this._dateOfBirthFlow.setValue(newValue);
        Worker worker = this.pendingWorker;
        if (worker != null) {
            worker.setBirthDate(convertToOffsetDateString(newValue.getValue()));
        }
    }

    public final ContactInfoModel getContactInfo() {
        return this.contactInfo;
    }

    public final void setContactInfo(ContactInfoModel contactInfoModel) {
        Intrinsics.checkNotNullParameter(contactInfoModel, "<set-?>");
        this.contactInfo = contactInfoModel;
    }

    public final EmergencyContactInfoModel getEmergencyContactInfo() {
        return this.emergencyContactInfo;
    }

    public final void setEmergencyContactInfo(EmergencyContactInfoModel emergencyContactInfoModel) {
        Intrinsics.checkNotNullParameter(emergencyContactInfoModel, "<set-?>");
        this.emergencyContactInfo = emergencyContactInfoModel;
    }

    public final List<BottomSheetPickerItem> getStates() {
        return this.states;
    }

    public final List<BottomSheetPickerItem> getPhoneTypes() {
        return this.phoneTypes;
    }

    public final List<BottomSheetPickerItem> getRelationTypes() {
        return this.relationTypes;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object preLoad(String str, Continuation<? super Unit> continuation) {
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
        Object objLoadWorker = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLoadWorker);
            if (str != null) {
                MyAccountCache myAccountCache = this.cache;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                objLoadWorker = myAccountCache.loadWorker(str, anonymousClass1);
                if (objLoadWorker == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = anonymousClass1.I$0;
        ResultKt.throwOnFailure(objLoadWorker);
        Worker worker = (Worker) objLoadWorker;
        if (worker != null) {
            updateState(worker);
            this.pendingWorker = worker;
        }
        return Unit.INSTANCE;
    }

    public final void updateState(Worker worker) {
        Intrinsics.checkNotNullParameter(worker, "worker");
        TextFieldProperty<String> textFieldProperty = this.firstName;
        String firstName = worker.getFirstName();
        setFirstName(TextFieldProperty.copy$default(textFieldProperty, firstName == null ? "" : firstName, null, null, null, 14, null));
        TextFieldProperty<String> textFieldProperty2 = this.middle;
        String middleInitial = worker.getMiddleInitial();
        setMiddle(TextFieldProperty.copy$default(textFieldProperty2, middleInitial == null ? "" : middleInitial, null, null, null, 14, null));
        TextFieldProperty<String> textFieldProperty3 = this.lastName;
        String lastName = worker.getLastName();
        setLastName(TextFieldProperty.copy$default(textFieldProperty3, lastName == null ? "" : lastName, null, null, null, 14, null));
        TextFieldProperty<String> textFieldProperty4 = this.displayName;
        String displayName = worker.getDisplayName();
        setDisplayName(TextFieldProperty.copy$default(textFieldProperty4, displayName == null ? "" : displayName, null, null, null, 14, null));
        String birthDate = worker.getBirthDate();
        if (birthDate != null && birthDate.length() > 0) {
            setDateOfBirth(TextFieldProperty.copy$default(this.dateOfBirth, convertToOffsetDate(birthDate), null, null, false, 6, null));
        }
        this.contactInfo = this.contactInfo.update(this.appVM, worker);
        this.emergencyContactInfo = this.emergencyContactInfo.update(this.appVM, worker);
    }

    public final boolean validate() {
        TextFieldProperty<String> textFieldProperty = this.firstName;
        setFirstName(TextFieldProperty.copy$default(textFieldProperty, null, Boolean.valueOf(!textFieldProperty.validate()), null, null, 13, null));
        TextFieldProperty<String> textFieldProperty2 = this.middle;
        setMiddle(TextFieldProperty.copy$default(textFieldProperty2, null, Boolean.valueOf(!textFieldProperty2.validate()), null, null, 13, null));
        TextFieldProperty<String> textFieldProperty3 = this.lastName;
        setLastName(TextFieldProperty.copy$default(textFieldProperty3, null, Boolean.valueOf(!textFieldProperty3.validate()), null, null, 13, null));
        TextFieldProperty<String> textFieldProperty4 = this.displayName;
        setDisplayName(TextFieldProperty.copy$default(textFieldProperty4, null, Boolean.valueOf(!textFieldProperty4.validate()), null, null, 13, null));
        TextFieldProperty<Date> textFieldProperty5 = this.dateOfBirth;
        setDateOfBirth(TextFieldProperty.copy$default(textFieldProperty5, null, Boolean.valueOf(!textFieldProperty5.validate()), null, null, 13, null));
        return (this.firstName.getIsInvalid() || this.middle.getIsInvalid() || this.lastName.getIsInvalid() || this.dateOfBirth.getIsInvalid() || this.displayName.getIsInvalid() || !this.contactInfo.validate() || !this.emergencyContactInfo.validate()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object save(Continuation<? super Boolean> continuation) {
        C10951 c10951;
        Worker worker;
        if (continuation instanceof C10951) {
            c10951 = (C10951) continuation;
            if ((c10951.label & Integer.MIN_VALUE) != 0) {
                c10951.label -= Integer.MIN_VALUE;
            } else {
                c10951 = new C10951(continuation);
            }
        } else {
            c10951 = new C10951(continuation);
        }
        Object obj = c10951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10951.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Worker worker2 = this.pendingWorker;
            if (worker2 != null) {
                ensurePhoneFormat(worker2);
                IWorkerService iWorkerService = this.workerService;
                c10951.L$0 = worker2;
                c10951.I$0 = 0;
                c10951.label = 1;
                if (iWorkerService.updateEmployeeInfo(worker2, c10951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                worker = worker2;
            } else {
                return Boxing.boxBoolean(false);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c10951.I$0;
            worker = (Worker) c10951.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ACCOUNT, EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, null);
        this.eventBus.post(new MyAccountDataChanged(worker));
        return Boxing.boxBoolean(true);
    }

    private final void ensurePhoneFormat(Worker worker) {
        String phoneNumber = worker.getPhoneNumber();
        if (phoneNumber != null) {
            worker.setPhoneNumber(MyAccountEditViewModelKt.ensureCCCPhoneFormat(phoneNumber));
        }
        String alternativePhoneNumber = worker.getAlternativePhoneNumber();
        if (alternativePhoneNumber != null) {
            worker.setAlternativePhoneNumber(MyAccountEditViewModelKt.ensureCCCPhoneFormat(alternativePhoneNumber));
        }
        String emergencyContactPrimaryPhone = worker.getEmergencyContactPrimaryPhone();
        if (emergencyContactPrimaryPhone != null) {
            worker.setEmergencyContactPrimaryPhone(MyAccountEditViewModelKt.ensureCCCPhoneFormat(emergencyContactPrimaryPhone));
        }
        String emergencyContactSecondaryPhone = worker.getEmergencyContactSecondaryPhone();
        if (emergencyContactSecondaryPhone != null) {
            worker.setEmergencyContactSecondaryPhone(MyAccountEditViewModelKt.ensureCCCPhoneFormat(emergencyContactSecondaryPhone));
        }
    }

    private final Date convertToOffsetDate(String s) {
        Date dateFrom = DesugarDate.from(LocalDate.parse(s, DateTimeFormatter.ofPattern("yyyy-MM-dd")).atStartOfDay(ZoneId.systemDefault()).toInstant());
        Intrinsics.checkNotNullExpressionValue(dateFrom, "from(...)");
        return dateFrom;
    }

    private final String convertToOffsetDateString(Date d) {
        String str = DateExtensionsKt.toLocalDate(d).format(org.threeten.bp.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String convertToLocalDateString(Date d) {
        Intrinsics.checkNotNullParameter(d, "d");
        String str = DateExtensionsKt.toLocalDate(d).format(org.threeten.bp.format.DateTimeFormatter.ofPattern("M/d/yyyy"));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void trackValidateError() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ACCOUNT, EventNames.EVENT_NAME_SAVE_MY_ACCOUNT_ERROR, "other");
    }

    public final void updateStateCode(String stateCode) {
        Intrinsics.checkNotNullParameter(stateCode, "stateCode");
        this.contactInfo.updateStateCode(stateCode);
    }

    public final void updatePrimaryPhoneType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.contactInfo.updatePrimaryPhoneType(type);
    }

    public final void updateAlternatePhoneType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.contactInfo.updateAlternatePhoneType(type);
    }

    public final void updateEmergencyRelationship(String relation) {
        Intrinsics.checkNotNullParameter(relation, "relation");
        this.emergencyContactInfo.updateEmergencyRelationship(relation);
    }

    public final void updateEmergencyPrimaryPhoneType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.emergencyContactInfo.updatePrimaryPhoneType(type);
    }

    public final void updateEmergencyAlternatePhoneType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.emergencyContactInfo.updateAlternatePhoneType(type);
    }

    public final void restoreState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        this.bundler.restore(savedInstanceState);
    }

    public final void saveState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        this.bundler.save(outState);
    }
}
