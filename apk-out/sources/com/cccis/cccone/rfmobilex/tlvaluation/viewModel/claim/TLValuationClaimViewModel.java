package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim;

import com.cccis.cccone.domainObjects.eaas.contact.ContactPhoneInformation;
import com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact;
import com.cccis.cccone.domainObjects.eaas.contact.ModernPhoneType;
import com.cccis.cccone.domainObjects.eaas.contact.StandardContact;
import com.cccis.cccone.domainObjects.rfcloud.claim.Claim;
import com.cccis.cccone.domainObjects.rfcloud.claim.WorkfileInsuranceLoss;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactAddress;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactCommunicationType;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactPhone;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactPhoneType;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactType;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactVehicleOwnerType;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.ITLValuationRequestSectionViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.date.LocalTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.ValidationException;
import com.cccis.cccone.xrfmobile.core.number.PhoneNumberFormatter;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.RequiredFieldValidationError;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TLValuationClaimViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u00109\u001a\u00020:H\u0094@¢\u0006\u0002\u0010;J\u000e\u0010<\u001a\u00020:H\u0086@¢\u0006\u0002\u0010;J\u0015\u0010=\u001a\u00020:2\u0006\u0010>\u001a\u000206H\u0000¢\u0006\u0002\b?J\u0018\u0010@\u001a\u00020:2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0002J\u0010\u0010E\u001a\u00020:2\b\u0010F\u001a\u0004\u0018\u00010\u0013J\u0010\u0010G\u001a\u00020:2\b\u0010F\u001a\u0004\u0018\u00010\u0013J\u0010\u0010H\u001a\u00020:2\b\u0010F\u001a\u0004\u0018\u00010\u0013J\u0010\u0010I\u001a\u00020:2\b\u0010F\u001a\u0004\u0018\u00010\u0013J\u0016\u0010J\u001a\u00020:2\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010KJ\u0010\u0010L\u001a\u00020:2\b\u0010F\u001a\u0004\u0018\u00010.J\u0010\u0010M\u001a\u00020:2\b\u0010F\u001a\u0004\u0018\u00010.J\u0006\u0010N\u001a\u00020:J\u0006\u0010O\u001a\u00020:J\b\u0010P\u001a\u000206H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0015R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0015R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0012¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0015R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020.0\u0012¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0015R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020403X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00107R\u0011\u00108\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b8\u00107¨\u0006Q"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/ITLValuationRequestSectionViewModel;", "initialState", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;", "parent", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;)V", "_lastSavedModel", "Lkotlinx/coroutines/flow/MutableStateFlow;", "lastSavedModel", "Lkotlinx/coroutines/flow/StateFlow;", "_model", "model", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "insuranceCompany", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "", "getInsuranceCompany", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "city", "getCity", RemoteConfigConstants.ResponseFieldKey.STATE, "getState", "zip", "getZip", "claimNumber", "getClaimNumber", "adjusterFirstName", "getAdjusterFirstName", "adjusterLastName", "getAdjusterLastName", "adjusterEmail", "getAdjusterEmail", "adjusterPhoneNumber", "getAdjusterPhoneNumber", "adjusterPhoneType", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "Lcom/cccis/cccone/domainObjects/eaas/contact/ModernPhoneType;", "getAdjusterPhoneType", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "lossType", "getLossType", "lossDate", "Lkotlinx/datetime/LocalDateTime;", "getLossDate", "lossTime", "getLossTime", "fields", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/IFormFieldValidatable;", "isCompleted", "", "()Z", "isDirty", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSavePressed", "updateReadOnly", "isReadOnly", "updateReadOnly$tlvaluation", "syncChangesToWorkfileViewModel", "updatedInsurance", "Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;", "updatedAdjuster", "Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;", "onAdjusterFirstNameChanged", "newValue", "onAdjusterLastNameChanged", "onAdjusterEmailChanged", "onAdjusterPhoneNumberChanged", "onAdjusterPhoneTypeChanged", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "onLossDateChanged", "onLossTimeChanged", "onResetAndDismiss", "onDismissed", "validate", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationClaimViewModel extends CCCSharedViewModelBase implements ITLValuationRequestSectionViewModel {
    private final MutableStateFlow<TLValuationClaimModel> _lastSavedModel;
    private final MutableStateFlow<TLValuationClaimModel> _model;
    private final FormFieldPropertyViewModel<String> adjusterEmail;
    private final FormFieldPropertyViewModel<String> adjusterFirstName;
    private final FormFieldPropertyViewModel<String> adjusterLastName;
    private final FormFieldPropertyViewModel<String> adjusterPhoneNumber;
    private final DropDownFormFieldPropertyViewModel<ModernPhoneType> adjusterPhoneType;
    private final FormFieldPropertyViewModel<String> city;
    private final FormFieldPropertyViewModel<String> claimNumber;
    private final List<IFormFieldValidatable> fields;
    private final FormFieldPropertyViewModel<String> insuranceCompany;
    private final StateFlow<TLValuationClaimModel> lastSavedModel;
    private final FormFieldPropertyViewModel<LocalDateTime> lossDate;
    private final FormFieldPropertyViewModel<LocalDateTime> lossTime;
    private final FormFieldPropertyViewModel<String> lossType;
    private final StateFlow<TLValuationClaimModel> model;
    private final TLValuationRequestViewModel parent;
    private final FormFieldPropertyViewModel<String> state;
    private final FormFieldPropertyViewModel<String> zip;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationClaimViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel", f = "TLValuationClaimViewModel.kt", i = {}, l = {106}, m = "onActivated", n = {}, nl = {109}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationClaimViewModel.this.onActivated(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel$onSavePressed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationClaimViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel", f = "TLValuationClaimViewModel.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {129, Token.LETEXPR, Token.WITHEXPR, Token.DEBUGGER}, m = "onSavePressed", n = {"insuranceContact", "requiredFieldError", "insuranceContact", "updatedInsurance", "adjuster", "phoneParts", "updatedAdjuster", "workfileService", "insuranceContact", "updatedInsurance", "adjuster", "phoneParts", "updatedAdjuster", "workfileService", "insuranceContact", "updatedInsurance", "adjuster", "phoneParts", "updatedAdjuster", "workfileService"}, nl = {134, Token.WITHEXPR, Token.DEBUGGER, Token.GENEXPR}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
    static final class C09391 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C09391(Continuation<? super C09391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationClaimViewModel.this.onSavePressed(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TLValuationClaimViewModel(TLValuationClaimModel initialState, TLValuationRequestViewModel parent) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.parent = parent;
        MutableStateFlow<TLValuationClaimModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._lastSavedModel = MutableStateFlow;
        this.lastSavedModel = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<TLValuationClaimModel> MutableStateFlow2 = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow2;
        StateFlow<TLValuationClaimModel> stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow2);
        this.model = stateFlowAsStateFlow;
        int i = 2;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getInsuranceCompany(), null, i, 0 == true ? 1 : 0);
        this.insuranceCompany = formFieldPropertyViewModel;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel2 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getCity(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.city = formFieldPropertyViewModel2;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel3 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getState(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.state = formFieldPropertyViewModel3;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel4 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getZip(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.zip = formFieldPropertyViewModel4;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel5 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getClaimNumber(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.claimNumber = formFieldPropertyViewModel5;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel6 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getAdjusterFirstName(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.adjusterFirstName = formFieldPropertyViewModel6;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel7 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getAdjusterLastName(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.adjusterLastName = formFieldPropertyViewModel7;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel8 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getAdjusterEmail(), new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TLValuationClaimViewModel.adjusterEmail$lambda$0((String) obj);
            }
        });
        this.adjusterEmail = formFieldPropertyViewModel8;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel9 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getAdjusterPhoneNumber(), new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TLValuationClaimViewModel.adjusterPhoneNumber$lambda$0((String) obj);
            }
        });
        this.adjusterPhoneNumber = formFieldPropertyViewModel9;
        DropDownFormFieldPropertyViewModel<ModernPhoneType> dropDownFormFieldPropertyViewModel = new DropDownFormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getPhoneType(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.adjusterPhoneType = dropDownFormFieldPropertyViewModel;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel10 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getLossType(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.lossType = formFieldPropertyViewModel10;
        FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel11 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getLossDate(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.lossDate = formFieldPropertyViewModel11;
        FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel12 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getLossTime(), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        this.lossTime = formFieldPropertyViewModel12;
        this.fields = CollectionsKt.listOf((Object[]) new IFormFieldValidatable[]{formFieldPropertyViewModel, formFieldPropertyViewModel2, formFieldPropertyViewModel3, formFieldPropertyViewModel4, formFieldPropertyViewModel5, formFieldPropertyViewModel6, formFieldPropertyViewModel7, formFieldPropertyViewModel8, formFieldPropertyViewModel9, dropDownFormFieldPropertyViewModel, formFieldPropertyViewModel10, formFieldPropertyViewModel11, formFieldPropertyViewModel12});
    }

    public final StateFlow<TLValuationClaimModel> getModel() {
        return this.model;
    }

    public final FormFieldPropertyViewModel<String> getInsuranceCompany() {
        return this.insuranceCompany;
    }

    public final FormFieldPropertyViewModel<String> getCity() {
        return this.city;
    }

    public final FormFieldPropertyViewModel<String> getState() {
        return this.state;
    }

    public final FormFieldPropertyViewModel<String> getZip() {
        return this.zip;
    }

    public final FormFieldPropertyViewModel<String> getClaimNumber() {
        return this.claimNumber;
    }

    public final FormFieldPropertyViewModel<String> getAdjusterFirstName() {
        return this.adjusterFirstName;
    }

    public final FormFieldPropertyViewModel<String> getAdjusterLastName() {
        return this.adjusterLastName;
    }

    public final FormFieldPropertyViewModel<String> getAdjusterEmail() {
        return this.adjusterEmail;
    }

    static final FormFieldValidationError adjusterEmail$lambda$0(String str) {
        String str2;
        if (new Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$").matches(String.valueOf(str)) || (str2 = str) == null || str2.length() == 0) {
            return null;
        }
        return new RequiredFieldValidationError("Email address is invalid.", null, 2, null);
    }

    public final FormFieldPropertyViewModel<String> getAdjusterPhoneNumber() {
        return this.adjusterPhoneNumber;
    }

    static final FormFieldValidationError adjusterPhoneNumber$lambda$0(String str) {
        String str2 = str;
        if (str2 == null || str2.length() == 0 || PhoneNumberFormatter.INSTANCE.isValidPhoneNumber(str)) {
            return null;
        }
        return new RequiredFieldValidationError("Phone number is invalid.", null, 2, null);
    }

    public final DropDownFormFieldPropertyViewModel<ModernPhoneType> getAdjusterPhoneType() {
        return this.adjusterPhoneType;
    }

    public final FormFieldPropertyViewModel<String> getLossType() {
        return this.lossType;
    }

    public final FormFieldPropertyViewModel<LocalDateTime> getLossDate() {
        return this.lossDate;
    }

    public final FormFieldPropertyViewModel<LocalDateTime> getLossTime() {
        return this.lossTime;
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.ITLValuationRequestSectionViewModel
    public boolean isCompleted() {
        return this.model.getValue().isCompleted();
    }

    public final boolean isDirty() {
        return !Intrinsics.areEqual(this.lastSavedModel.getValue().toJson(), this.model.getValue().toJson());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected Object onActivated(Continuation<? super Unit> continuation) {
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
            anonymousClass1.label = 1;
            if (super.onActivated(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this._model.setValue(TLValuationClaimModel.copy$default(this.model.getValue(), null, validate(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131069, null));
        this._lastSavedModel.setValue(this.model.getValue());
        this.parent.onClaimModelChanged$tlvaluation(this.model.getValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e3, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r1, r5, r2) == r3) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onSavePressed(kotlin.coroutines.Continuation<? super kotlin.Unit> r56) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 791
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel.onSavePressed(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel$onSavePressed$2, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationClaimViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel$onSavePressed$2", f = "TLValuationClaimViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<?>, Object> {
        final /* synthetic */ String $requiredFieldError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$requiredFieldError = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$requiredFieldError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<?> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ValidationException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new ValidationException(this.$requiredFieldError, null, 2, null);
        }
    }

    public final void updateReadOnly$tlvaluation(boolean isReadOnly) {
        this._model.setValue(this.model.getValue().updateReadOnly$tlvaluation(isReadOnly));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:51:0x0108  */
    /* JADX WARN: Code duplicated, block: B:52:0x010d  */
    private final void syncChangesToWorkfileViewModel(InsuranceContact updatedInsurance, StandardContact updatedAdjuster) {
        Scope rootScope;
        Claim claimCopy$default;
        ContactPhone contactPhone;
        ContactPhoneInformation primaryPhoneNumber;
        String number;
        ContactPhoneInformation primaryPhoneNumber2;
        String extension;
        ContactPhoneInformation primaryPhoneNumber3;
        ModernPhoneType type;
        WorkfileContact adjuster;
        ContactPhone primaryPhone;
        WorkfileInsuranceLoss loss;
        WorkfileContact adjuster2;
        TLValuationClaimViewModel tLValuationClaimViewModel = this;
        if (tLValuationClaimViewModel instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) tLValuationClaimViewModel).getScope();
        } else {
            rootScope = tLValuationClaimViewModel.getKoin().getScopeRegistry().getRootScope();
        }
        SharedWorkfileViewModel sharedWorkfileViewModel = (SharedWorkfileViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), null, null);
        Claim claimInfo = sharedWorkfileViewModel.getModel().getValue().getClaimInfo();
        WorkfileContact workfileContact = (claimInfo == null || (adjuster2 = claimInfo.getAdjuster()) == null) ? new WorkfileContact((Integer) null, true, (String) null, (String) null, (String) null, (String) null, ContactType.Adjuster, (ContactPhone) null, (ContactAddress) null, (ContactPhone) null, (Boolean) null, (ContactCommunicationType) null, (ContactVehicleOwnerType) null, 8125, (DefaultConstructorMarker) null) : adjuster2;
        Claim claimInfo2 = sharedWorkfileViewModel.getModel().getValue().getClaimInfo();
        if (claimInfo2 != null) {
            Claim claimInfo3 = sharedWorkfileViewModel.getModel().getValue().getClaimInfo();
            WorkfileInsuranceLoss workfileInsuranceLossCopy$default = (claimInfo3 == null || (loss = claimInfo3.getLoss()) == null) ? null : WorkfileInsuranceLoss.copy$default(loss, null, updatedInsurance.getLossDate(), null, 5, null);
            String firstName = updatedAdjuster.getFirstName();
            String lastName = updatedAdjuster.getLastName();
            String email = updatedAdjuster.getEmail();
            Claim claimInfo4 = sharedWorkfileViewModel.getModel().getValue().getClaimInfo();
            if (claimInfo4 != null && (adjuster = claimInfo4.getAdjuster()) != null && (primaryPhone = adjuster.getPrimaryPhone()) != null) {
                ContactPhoneInformation primaryPhoneNumber4 = updatedAdjuster.getPrimaryPhoneNumber();
                String number2 = primaryPhoneNumber4 != null ? primaryPhoneNumber4.getNumber() : null;
                ContactPhoneInformation primaryPhoneNumber5 = updatedAdjuster.getPrimaryPhoneNumber();
                String extension2 = primaryPhoneNumber5 != null ? primaryPhoneNumber5.getExtension() : null;
                ContactPhoneType.Companion companion = ContactPhoneType.INSTANCE;
                ContactPhoneInformation primaryPhoneNumber6 = updatedAdjuster.getPrimaryPhoneNumber();
                contactPhone = primaryPhone.copy(number2, extension2, companion.fromModernPhoneType(primaryPhoneNumber6 != null ? primaryPhoneNumber6.getType() : null));
                if (contactPhone == null) {
                    primaryPhoneNumber = updatedAdjuster.getPrimaryPhoneNumber();
                    if (primaryPhoneNumber != null) {
                        number = primaryPhoneNumber.getNumber();
                    } else {
                        number = null;
                    }
                    primaryPhoneNumber2 = updatedAdjuster.getPrimaryPhoneNumber();
                    if (primaryPhoneNumber2 != null) {
                        extension = primaryPhoneNumber2.getExtension();
                    } else {
                        extension = null;
                    }
                    ContactPhoneType.Companion companion2 = ContactPhoneType.INSTANCE;
                    primaryPhoneNumber3 = updatedAdjuster.getPrimaryPhoneNumber();
                    if (primaryPhoneNumber3 != null) {
                        type = primaryPhoneNumber3.getType();
                    } else {
                        type = null;
                    }
                    contactPhone = new ContactPhone(number, extension, companion2.fromModernPhoneType(type));
                }
            } else {
                primaryPhoneNumber = updatedAdjuster.getPrimaryPhoneNumber();
                if (primaryPhoneNumber != null) {
                    number = primaryPhoneNumber.getNumber();
                } else {
                    number = null;
                }
                primaryPhoneNumber2 = updatedAdjuster.getPrimaryPhoneNumber();
                if (primaryPhoneNumber2 != null) {
                    extension = primaryPhoneNumber2.getExtension();
                } else {
                    extension = null;
                }
                ContactPhoneType.Companion companion3 = ContactPhoneType.INSTANCE;
                primaryPhoneNumber3 = updatedAdjuster.getPrimaryPhoneNumber();
                if (primaryPhoneNumber3 != null) {
                    type = primaryPhoneNumber3.getType();
                } else {
                    type = null;
                }
                contactPhone = new ContactPhone(number, extension, companion3.fromModernPhoneType(type));
            }
            claimCopy$default = Claim.copy$default(claimInfo2, null, null, null, null, WorkfileContact.copy$default(workfileContact, null, false, firstName, lastName, null, email, null, contactPhone, null, null, null, null, null, 8019, null), null, null, null, workfileInsuranceLossCopy$default, null, null, 1775, null);
        } else {
            claimCopy$default = null;
        }
        sharedWorkfileViewModel.updateClaimInfo(claimCopy$default);
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Updated shared workfileViewModel with latest Claim info from Valuation Insurance View", null, 2, null);
    }

    public final void onAdjusterFirstNameChanged(String newValue) {
        this.adjusterFirstName.onValueChanged(newValue, newValue == null ? "" : newValue);
        MutableStateFlow<TLValuationClaimModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TLValuationClaimModel.copy$default(mutableStateFlow.getValue(), null, false, null, null, null, null, null, this.adjusterFirstName.getModel().getValue(), null, null, null, null, null, null, null, null, null, 130943, null));
    }

    public final void onAdjusterLastNameChanged(String newValue) {
        this.adjusterLastName.onValueChanged(newValue, newValue == null ? "" : newValue);
        MutableStateFlow<TLValuationClaimModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TLValuationClaimModel.copy$default(mutableStateFlow.getValue(), null, false, null, null, null, null, null, null, this.adjusterLastName.getModel().getValue(), null, null, null, null, null, null, null, null, 130815, null));
    }

    public final void onAdjusterEmailChanged(String newValue) {
        this.adjusterEmail.onValueChanged(newValue, newValue == null ? "" : newValue);
        MutableStateFlow<TLValuationClaimModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TLValuationClaimModel.copy$default(mutableStateFlow.getValue(), null, false, null, null, null, null, null, null, null, this.adjusterEmail.getModel().getValue(), null, null, null, null, null, null, null, 130559, null));
    }

    public final void onAdjusterPhoneTypeChanged(PickerItem<ModernPhoneType> newValue) {
        this.adjusterPhoneType.onValueChanged(newValue);
        MutableStateFlow<TLValuationClaimModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TLValuationClaimModel.copy$default(mutableStateFlow.getValue(), null, false, null, null, null, null, null, null, null, null, null, this.adjusterPhoneType.getModel().getValue(), null, null, null, null, null, 129023, null));
    }

    public final void onLossDateChanged(LocalDateTime newValue) {
        String standardDateString$default;
        FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel = this.lossDate;
        if (newValue == null || (standardDateString$default = LocalDateTime_ExtKt.toStandardDateString$default(newValue, false, 1, null)) == null) {
            standardDateString$default = "";
        }
        formFieldPropertyViewModel.onValueChanged(newValue, standardDateString$default);
        MutableStateFlow<TLValuationClaimModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TLValuationClaimModel.copy$default(mutableStateFlow.getValue(), null, false, null, null, null, null, null, null, null, null, null, null, null, this.lossDate.getModel().getValue(), null, null, null, 122879, null));
        if (this.lossTime.getModel().getValue().getValue() != null || newValue == null) {
            return;
        }
        onLossTimeChanged(new LocalDateTime(newValue.getDate(), new LocalTime(0, 0, 0, 0)));
    }

    public final void onLossTimeChanged(LocalDateTime newValue) {
        String standardTimeString;
        LocalTime time;
        FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel = this.lossTime;
        if (newValue == null || (time = newValue.getTime()) == null || (standardTimeString = LocalTime_ExtKt.toStandardTimeString(time)) == null) {
            standardTimeString = "";
        }
        formFieldPropertyViewModel.onValueChanged(newValue, standardTimeString);
        MutableStateFlow<TLValuationClaimModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TLValuationClaimModel.copy$default(mutableStateFlow.getValue(), null, false, null, null, null, null, null, null, null, null, null, null, null, null, this.lossTime.getModel().getValue(), null, null, 114687, null));
    }

    public final void onResetAndDismiss() {
        this._model.setValue(this.lastSavedModel.getValue());
        this.insuranceCompany.reset();
        this.city.reset();
        this.state.reset();
        this.zip.reset();
        this.claimNumber.reset();
        this.adjusterFirstName.reset();
        this.adjusterLastName.reset();
        this.adjusterEmail.reset();
        this.adjusterPhoneNumber.reset();
        this.adjusterPhoneType.reset();
        this.lossType.reset();
        this.lossDate.reset();
        this.lossTime.reset();
    }

    public final void onDismissed() {
        this._model.setValue(TLValuationClaimModel.copy$default(this.model.getValue(), null, validate(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131069, null));
        this.parent.onClaimModelChanged$tlvaluation(this.model.getValue());
    }

    private final boolean validate() {
        Iterator<T> it = this.fields.iterator();
        boolean z = true;
        while (it.hasNext()) {
            if (!IFormFieldValidatable.validate$default((IFormFieldValidatable) it.next(), false, 1, null)) {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    public final void onAdjusterPhoneNumberChanged(String newValue) throws IOException {
        String str;
        Object next;
        if (newValue != null) {
            String str2 = newValue;
            StringBuilder sb = new StringBuilder();
            int length = str2.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str2.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            if (string != null) {
                String str3 = string;
                if (str3.length() == 0) {
                    str3 = null;
                }
                str = str3;
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        this.adjusterPhoneNumber.onValueChanged(str, newValue == null ? "" : newValue);
        MutableStateFlow<TLValuationClaimModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(TLValuationClaimModel.copy$default(mutableStateFlow.getValue(), null, false, null, null, null, null, null, null, null, null, this.adjusterPhoneNumber.getModel().getValue(), null, null, null, null, null, null, 130047, null));
        if (this._model.getValue().getPhoneType().getSelectedItem() == null) {
            Iterator<T> it = this._model.getValue().getPhoneType().getItems().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((PickerItem) next).getValue() != ModernPhoneType.Business);
            onAdjusterPhoneTypeChanged((PickerItem) next);
        }
        String str4 = newValue;
        if (str4 == null || str4.length() == 0) {
            onAdjusterPhoneTypeChanged(null);
        }
    }
}
