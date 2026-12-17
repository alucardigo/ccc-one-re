package com.cccis.cccone.views.repairMethods;

import android.content.res.AssetManager;
import com.cccis.cccone.app.UserSessionScope;
import com.cccis.cccone.app.file.FileDownloader;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.p002domainobjects.ClientDeploymentFeatureCodes;
import com.cccis.cccone.p002domainobjects.ClientUrl;
import com.cccis.cccone.p002domainobjects.ClientUrlType;
import com.cccis.cccone.p002domainobjects.ReferenceDataEntry;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.FileSystemCache;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.io.IOUtil;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RepairMethodsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@UserSessionScope
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0014\u001a\u00020\rH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0002J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0096@¢\u0006\u0002\u0010\u001dJ:\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020#2\u0016\u0010$\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\u0016\u0018\u00010%H\u0016J\n\u0010&\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010'\u001a\u00020\u0016H\u0002J\b\u0010(\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006)"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/RepairMethodsService;", "Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "assetManager", "Landroid/content/res/AssetManager;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/FileSystemCache;", "<init>", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;Landroid/content/res/AssetManager;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;Lcom/cccis/framework/core/common/caching/FileSystemCache;)V", "REPAIR_METHOD_SCRIPT_KEY", "", "getREPAIR_METHOD_SCRIPT_KEY", "()Ljava/lang/String;", "SUPPORTED_SCRIPT_VERSION", "", "getSUPPORTED_SCRIPT_VERSION", "()I", "getScriptFileContents", "cachedScriptFileExists", "", "downloadScriptFileAsync", "", "clientUrlChanged", "clientUrls", "Lcom/cccis/cccone/domainobjects/ReferenceDataEntry;", "Lcom/cccis/cccone/domainobjects/ClientUrl;", "(ZLcom/cccis/cccone/domainobjects/ReferenceDataEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFeatureEnabled", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "hasFeatureCode", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "vehicleValidator", "Lkotlin/Function1;", "getCachedScriptFileContents", "useLocalScriptOverride", "loadEmbedScript", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RepairMethodsService implements IRepairMethodsService {
    public static final int $stable = 8;
    private final String REPAIR_METHOD_SCRIPT_KEY;
    private final int SUPPORTED_SCRIPT_VERSION;
    private final AssetManager assetManager;
    private final FileSystemCache<?> fileSystemCache;
    private final ReferenceDataService referenceDataService;
    private final UserSettingsService userSettingsService;

    @Inject
    public RepairMethodsService(UserSettingsService userSettingsService, AssetManager assetManager, ReferenceDataService referenceDataService, FileSystemCache<?> fileSystemCache) {
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        this.userSettingsService = userSettingsService;
        this.assetManager = assetManager;
        this.referenceDataService = referenceDataService;
        this.fileSystemCache = fileSystemCache;
        this.REPAIR_METHOD_SCRIPT_KEY = "repairMethodsScript";
        this.SUPPORTED_SCRIPT_VERSION = 1;
    }

    public final String getREPAIR_METHOD_SCRIPT_KEY() {
        return this.REPAIR_METHOD_SCRIPT_KEY;
    }

    public final int getSUPPORTED_SCRIPT_VERSION() {
        return this.SUPPORTED_SCRIPT_VERSION;
    }

    @Override // com.cccis.cccone.views.repairMethods.IRepairMethodsService
    public String getScriptFileContents() {
        String cachedScriptFileContents = getCachedScriptFileContents();
        return (cachedScriptFileContents == null || useLocalScriptOverride()) ? loadEmbedScript() : cachedScriptFileContents;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean cachedScriptFileExists() {
        return getCachedScriptFileContents() != null;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.repairMethods.RepairMethodsService$downloadScriptFileAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: RepairMethodsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.repairMethods.RepairMethodsService$downloadScriptFileAsync$2", f = "RepairMethodsService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $clientUrlChanged;
        int label;
        final /* synthetic */ RepairMethodsService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, RepairMethodsService repairMethodsService, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$clientUrlChanged = z;
            this.this$0 = repairMethodsService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$clientUrlChanged, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$clientUrlChanged || !this.this$0.cachedScriptFileExists()) {
                Iterator it = this.this$0.referenceDataService.mo10966getItemList(ReferenceDataType.REFERENCE_DATA_TYPE_CLIENT_URL, true).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((ClientUrl) next).urlTypeID != ClientUrlType.RepairMethodsScriptUrl);
                ClientUrl clientUrl = (ClientUrl) next;
                String str = clientUrl != null ? clientUrl.url : null;
                if (str == null) {
                    Tracer.traceError(new CCCException("Missing RepairMethods Script URL", null, 2, null), "There is no repair methods script url in Client Urls reference data", new Object[0]);
                    return Unit.INSTANCE;
                }
                String name = new File(str).getName();
                String str2 = "RepairMethods-v" + this.this$0.getSUPPORTED_SCRIPT_VERSION() + ".js";
                Intrinsics.checkNotNull(name);
                String lowerCase = name.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (!Intrinsics.areEqual(lowerCase, lowerCase2)) {
                    Tracer.traceDebugC("RepairMethods", "Attempt to download Repair Methods script file will be cancelled because of version mismatch.  Supported Version: " + str2 + ", Latest Version: " + name, new Object[0]);
                    return Unit.INSTANCE;
                }
                Tracer.traceDebugC("RepairMethods", "Downloading Repair Methods script file from " + str + "...", new Object[0]);
                try {
                    String strDownloadFileContentsFromUrl = FileDownloader.INSTANCE.downloadFileContentsFromUrl(new URL(str));
                    FileSystemCache fileSystemCache = this.this$0.fileSystemCache;
                    Intrinsics.checkNotNull(fileSystemCache, "null cannot be cast to non-null type com.cccis.framework.core.common.caching.FileSystemCache<kotlin.String>");
                    if (fileSystemCache.put(this.this$0.getREPAIR_METHOD_SCRIPT_KEY(), strDownloadFileContentsFromUrl)) {
                        Tracer.traceDebugC("RepairMethods", "Successfully downloaded Repair Methods script file.", new Object[0]);
                    } else {
                        Tracer.traceError(new CCCException("FileSystemCacheError", null, 2, null), "Failed to cache repair methods script.", new Object[0]);
                    }
                } catch (Exception e) {
                    Tracer.traceError(e, "Failed to download repair methods script from " + str, new Object[0]);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.repairMethods.IRepairMethodsService
    public Object downloadScriptFileAsync(boolean z, ReferenceDataEntry<ClientUrl> referenceDataEntry, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(z, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003c  */
    @Override // com.cccis.cccone.views.repairMethods.IRepairMethodsService
    public boolean isFeatureEnabled(Vehicle vehicle, boolean hasFeatureCode, IClientFeatureService clientFeatureService, Function1<? super Vehicle, Boolean> vehicleValidator) {
        boolean zBooleanValue;
        String str;
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        if (vehicleValidator != null) {
            zBooleanValue = vehicleValidator.invoke(vehicle).booleanValue();
        } else {
            if (((vehicle == null || (str = vehicle.vin) == null) ? 0 : str.length()) < 17) {
                zBooleanValue = false;
            } else {
                String str2 = vehicle != null ? vehicle.cccRefID : null;
                if (str2 == null || str2.length() == 0) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = true;
                }
            }
        }
        return hasFeatureCode && zBooleanValue && !clientFeatureService.isClientFeatureEnabled(ClientDeploymentFeatureCodes.DisableRepairMethods);
    }

    private final String getCachedScriptFileContents() {
        Object obj = this.fileSystemCache.get(String.class, this.REPAIR_METHOD_SCRIPT_KEY);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private final boolean useLocalScriptOverride() {
        Object setting = this.userSettingsService.getSetting(SettingKeys.User.UseLocalRepairMethodsScript, false);
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        return ((Boolean) setting).booleanValue();
    }

    private final String loadEmbedScript() throws IOException {
        InputStream inputStreamOpen = this.assetManager.open("repairMethods.js");
        try {
            byte[] bytesFromStream = IOUtil.getBytesFromStream(inputStreamOpen);
            Intrinsics.checkNotNullExpressionValue(bytesFromStream, "getBytesFromStream(...)");
            Charset charsetDefaultCharset = Charset.defaultCharset();
            Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
            String str = new String(bytesFromStream, charsetDefaultCharset);
            if (str.length() > 0) {
                CloseableKt.closeFinally(inputStreamOpen, null);
                return str;
            }
            throw new Exception("Unable to read repairMethods javascript");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }
}
