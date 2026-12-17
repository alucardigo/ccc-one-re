package io.ktor.client.plugins.compression;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.call.DelegatedCallKt;
import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.CreatePluginUtilsKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.ContentEncoder;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: ContentEncoding.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a:\u0010\b\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0019\b\u0002\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000e\u001a\u00020\u0005*\u00020\n2\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b\"\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u000e\u001a\u00020\u0005*\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\u0004\b\u000e\u0010\u0012\"\u0018\u0010\u0015\u001a\u00060\u0013j\u0002`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00178\u0006¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001a\"&\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00100\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"&\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00100\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!\"\u001b\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u0010*\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lio/ktor/client/HttpClientConfig;", "Lio/ktor/client/plugins/compression/ContentEncodingConfig$Mode;", "mode", "Lkotlin/Function1;", "Lio/ktor/client/plugins/compression/ContentEncodingConfig;", "", "Lkotlin/ExtensionFunctionType;", "block", "ContentEncoding", "(Lio/ktor/client/HttpClientConfig;Lio/ktor/client/plugins/compression/ContentEncodingConfig$Mode;Lkotlin/jvm/functions/Function1;)V", "Lio/ktor/client/request/HttpRequestBuilder;", "", "", "contentEncoderName", "compress", "(Lio/ktor/client/request/HttpRequestBuilder;[Ljava/lang/String;)V", "", "contentEncoderNames", "(Lio/ktor/client/request/HttpRequestBuilder;Ljava/util/List;)V", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "LOGGER", "Lorg/slf4j/Logger;", "Lio/ktor/client/plugins/api/ClientPlugin;", "Lio/ktor/client/plugins/api/ClientPlugin;", "getContentEncoding", "()Lio/ktor/client/plugins/api/ClientPlugin;", "getContentEncoding$annotations", "()V", "Lio/ktor/util/AttributeKey;", "CompressionListAttribute", "Lio/ktor/util/AttributeKey;", "getCompressionListAttribute", "()Lio/ktor/util/AttributeKey;", "DecompressionListAttribute", "getDecompressionListAttribute", "Lio/ktor/client/statement/HttpResponse;", "getAppliedDecoders", "(Lio/ktor/client/statement/HttpResponse;)Ljava/util/List;", "appliedDecoders", "ktor-client-encoding"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ContentEncodingKt {
    private static final AttributeKey<List<String>> CompressionListAttribute;
    private static final AttributeKey<List<String>> DecompressionListAttribute;
    private static final Logger LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.compression.ContentEncoding");
    private static final ClientPlugin<ContentEncodingConfig> ContentEncoding = CreatePluginUtilsKt.createClientPlugin("HttpEncoding", AnonymousClass1.INSTANCE, new Function1() { // from class: io.ktor.client.plugins.compression.ContentEncodingKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ContentEncodingKt.ContentEncoding$lambda$0((ClientPluginBuilder) obj);
        }
    });

    public static /* synthetic */ void getContentEncoding$annotations() {
    }

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
        KType kTypeTypeOf2 = null;
        try {
            kTypeTypeOf = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)));
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        CompressionListAttribute = new AttributeKey<>("CompressionListAttribute", new TypeInfo(orCreateKotlinClass, kTypeTypeOf));
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(List.class);
        try {
            kTypeTypeOf2 = Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)));
        } catch (Throwable unused2) {
        }
        DecompressionListAttribute = new AttributeKey<>("DecompressionListAttribute", new TypeInfo(orCreateKotlinClass2, kTypeTypeOf2));
    }

    public static final ClientPlugin<ContentEncodingConfig> getContentEncoding() {
        return ContentEncoding;
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.compression.ContentEncodingKt$ContentEncoding$1, reason: invalid class name */
    /* JADX INFO: compiled from: ContentEncoding.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<ContentEncodingConfig> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, ContentEncodingConfig.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ContentEncodingConfig invoke() {
            return new ContentEncodingConfig();
        }
    }

    static final Unit ContentEncoding$lambda$0(ClientPluginBuilder createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        Map<String, ContentEncoder> encoders$ktor_client_encoding = ((ContentEncodingConfig) createClientPlugin.getPluginConfig()).getEncoders$ktor_client_encoding();
        Map<String, Float> qualityValues$ktor_client_encoding = ((ContentEncodingConfig) createClientPlugin.getPluginConfig()).getQualityValues$ktor_client_encoding();
        ContentEncodingConfig.Mode mode = ((ContentEncodingConfig) createClientPlugin.getPluginConfig()).getMode();
        StringBuilder sb = new StringBuilder();
        for (ContentEncoder contentEncoder : encoders$ktor_client_encoding.values()) {
            if (sb.length() > 0) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            sb.append(contentEncoder.getName());
            Float f = qualityValues$ktor_client_encoding.get(contentEncoder.getName());
            if (f != null) {
                float fFloatValue = f.floatValue();
                double d = fFloatValue;
                if (0.0d > d || d > 1.0d) {
                    throw new IllegalStateException(("Invalid quality value: " + fFloatValue + " for encoder: " + contentEncoder).toString());
                }
                sb.append(";q=" + StringsKt.take(String.valueOf(fFloatValue), 5));
            }
        }
        createClientPlugin.onRequest(new ContentEncodingKt$ContentEncoding$2$1(mode, sb.toString(), null));
        createClientPlugin.on(AfterRenderHook.INSTANCE, new ContentEncodingKt$ContentEncoding$2$2(mode, createClientPlugin, encoders$ktor_client_encoding, null));
        createClientPlugin.on(ReceiveStateHook.INSTANCE, new ContentEncodingKt$ContentEncoding$2$3(mode, encoders$ktor_client_encoding, null));
        return Unit.INSTANCE;
    }

    private static final ByteReadChannel ContentEncoding$lambda$0$decodeContent(HttpResponse httpResponse, List<? extends ContentEncoder> list) {
        ByteReadChannel rawContent = httpResponse.getRawContent();
        for (ContentEncoder contentEncoder : list) {
            Logger logger = LOGGER;
            if (LoggerJvmKt.isTraceEnabled(logger)) {
                logger.trace("Decoding response with " + contentEncoder + " for " + httpResponse.getCall().getRequest().getUrl());
            }
            rawContent = contentEncoder.decode(rawContent, httpResponse.getJob());
        }
        return rawContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpResponse ContentEncoding$lambda$0$decode(Map<String, ? extends ContentEncoder> map, final HttpResponse httpResponse) {
        if (!ContentEncoding_jvmKt.shouldDecode(httpResponse)) {
            return httpResponse;
        }
        String str = httpResponse.getHeaders().get("Content-Encoding");
        if (str == null) {
            throw new IllegalStateException("Content-Encoding unavailable".toString());
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            String lowerCase = StringsKt.trim((CharSequence) it.next()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        final ArrayList arrayList2 = arrayList;
        List<String> listAsReversed = CollectionsKt.asReversed(arrayList2);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAsReversed, 10));
        for (String str2 : listAsReversed) {
            ContentEncoder contentEncoder = map.get(str2);
            if (contentEncoder == null) {
                throw new UnsupportedContentEncodingException(str2);
            }
            arrayList3.add(contentEncoder);
        }
        final ArrayList arrayList4 = arrayList3;
        Headers headers = HeadersKt.headers(new Function1() { // from class: io.ktor.client.plugins.compression.ContentEncodingKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContentEncodingKt.ContentEncoding$lambda$0$decode$4(httpResponse, arrayList2, (HeadersBuilder) obj);
            }
        });
        httpResponse.getCall().getAttributes().put(DecompressionListAttribute, arrayList2);
        return DelegatedCallKt.replaceResponse(httpResponse.getCall(), headers, new Function1() { // from class: io.ktor.client.plugins.compression.ContentEncodingKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContentEncodingKt.ContentEncoding$lambda$0$decode$5(arrayList4, (HttpResponse) obj);
            }
        }).getResponse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentEncoding$lambda$0$decode$4(HttpResponse httpResponse, List list, final HeadersBuilder headers) {
        Intrinsics.checkNotNullParameter(headers, "$this$headers");
        httpResponse.getHeaders().forEach(new Function2() { // from class: io.ktor.client.plugins.compression.ContentEncodingKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ContentEncodingKt.ContentEncoding$lambda$0$decode$4$0(headers, (String) obj, (List) obj2);
            }
        });
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!list.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            headers.append("Content-Encoding", CollectionsKt.joinToString$default(arrayList2, ",", null, null, 0, null, null, 62, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentEncoding$lambda$0$decode$4$0(HeadersBuilder headersBuilder, String name, List values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        if (StringsKt.equals(name, "Content-Encoding", true) || StringsKt.equals(name, "Content-Length", true)) {
            return Unit.INSTANCE;
        }
        headersBuilder.appendAll(name, values);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel ContentEncoding$lambda$0$decode$5(List list, HttpResponse replaceResponse) {
        Intrinsics.checkNotNullParameter(replaceResponse, "$this$replaceResponse");
        return ContentEncoding$lambda$0$decodeContent(replaceResponse, list);
    }

    public static /* synthetic */ void ContentEncoding$default(HttpClientConfig httpClientConfig, ContentEncodingConfig.Mode mode, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            mode = ContentEncodingConfig.Mode.DecompressResponse;
        }
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: io.ktor.client.plugins.compression.ContentEncodingKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ContentEncodingKt.ContentEncoding$lambda$1((ContentEncodingConfig) obj2);
                }
            };
        }
        ContentEncoding(httpClientConfig, mode, function1);
    }

    static final Unit ContentEncoding$lambda$1(ContentEncodingConfig contentEncodingConfig) {
        Intrinsics.checkNotNullParameter(contentEncodingConfig, "<this>");
        ContentEncodingConfig.gzip$default(contentEncodingConfig, null, 1, null);
        ContentEncodingConfig.deflate$default(contentEncodingConfig, null, 1, null);
        ContentEncodingConfig.identity$default(contentEncodingConfig, null, 1, null);
        return Unit.INSTANCE;
    }

    public static final void ContentEncoding(HttpClientConfig<?> httpClientConfig, final ContentEncodingConfig.Mode mode, final Function1<? super ContentEncodingConfig, Unit> block) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(block, "block");
        httpClientConfig.install(ContentEncoding, new Function1() { // from class: io.ktor.client.plugins.compression.ContentEncodingKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContentEncodingKt.ContentEncoding$lambda$2(mode, block, (ContentEncodingConfig) obj);
            }
        });
    }

    static final Unit ContentEncoding$lambda$2(ContentEncodingConfig.Mode mode, Function1 function1, ContentEncodingConfig install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        install.setMode(mode);
        function1.invoke(install);
        return Unit.INSTANCE;
    }

    public static final AttributeKey<List<String>> getCompressionListAttribute() {
        return CompressionListAttribute;
    }

    public static final AttributeKey<List<String>> getDecompressionListAttribute() {
        return DecompressionListAttribute;
    }

    public static final void compress(HttpRequestBuilder httpRequestBuilder, String... contentEncoderName) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "<this>");
        Intrinsics.checkNotNullParameter(contentEncoderName, "contentEncoderName");
        httpRequestBuilder.getAttributes().put(CompressionListAttribute, ArraysKt.toList(contentEncoderName));
    }

    public static final void compress(HttpRequestBuilder httpRequestBuilder, List<String> contentEncoderNames) {
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "<this>");
        Intrinsics.checkNotNullParameter(contentEncoderNames, "contentEncoderNames");
        httpRequestBuilder.getAttributes().put(CompressionListAttribute, contentEncoderNames);
    }

    public static final List<String> getAppliedDecoders(HttpResponse httpResponse) {
        Intrinsics.checkNotNullParameter(httpResponse, "<this>");
        List<String> list = (List) httpResponse.getCall().getAttributes().getOrNull(DecompressionListAttribute);
        return list == null ? CollectionsKt.emptyList() : list;
    }
}
