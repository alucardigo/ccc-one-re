package com.cccis.cccone.views.parts.invoicing.invoiceDetail;

import android.net.Uri;
import android.os.Bundle;
import androidx.navigation.NavType;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: InvoiceDetailNavType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u001b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\r"}, d2 = {"com/cccis/cccone/views/parts/invoicing/invoiceDetail/InvoiceDetailNavTypeKt$InvoiceDetailNavType$1", "Landroidx/navigation/NavType;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel;", "put", "", "bundle", "Landroid/os/Bundle;", "key", "", "value", "get", "serializeAsValue", "parseValue", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceDetailNavTypeKt$InvoiceDetailNavType$1 extends NavType<InvoiceDetailModel> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.navigation.NavType
    public InvoiceDetailModel get(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // androidx.navigation.NavType
    public void put(Bundle bundle, String key, InvoiceDetailModel value) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    InvoiceDetailNavTypeKt$InvoiceDetailNavType$1() {
        super(false);
    }

    @Override // androidx.navigation.NavType
    public String serializeAsValue(InvoiceDetailModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String strEncode = Uri.encode(JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailNavTypeKt$InvoiceDetailNavType$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InvoiceDetailNavTypeKt$InvoiceDetailNavType$1.serializeAsValue$lambda$0((JsonBuilder) obj);
            }
        }, 1, null).encodeToString(InvoiceDetailModel.INSTANCE.serializer(), value));
        Intrinsics.checkNotNull(strEncode);
        return strEncode;
    }

    static final Unit serializeAsValue$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.navigation.NavType
    public InvoiceDetailModel parseValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Json jsonJson$default = JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailNavTypeKt$InvoiceDetailNavType$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InvoiceDetailNavTypeKt$InvoiceDetailNavType$1.parseValue$lambda$1((JsonBuilder) obj);
            }
        }, 1, null);
        jsonJson$default.getSerializersModule();
        return (InvoiceDetailModel) jsonJson$default.decodeFromString(InvoiceDetailModel.INSTANCE.serializer(), value);
    }

    static final Unit parseValue$lambda$1(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
