package org.hildan.krossbow.stomp.headers;

import com.squareup.otto.Bus;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeaderDelegates.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000\u001a(\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000\u001a<\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00060\u0001\"\u0004\b\u0000\u0010\u00062\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0004\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00060\bH\u0080\bø\u0001\u0000\u001a(\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000\u001a-\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0002\u0010\r\u001a:\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0001\"\u0004\b\u0000\u0010\u00062\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0004\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00060\bH\u0080\bø\u0001\u0000\u001aG\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0001\"\u0004\b\u0000\u0010\u00062\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u0002H\u00062\u0014\b\u0004\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00060\bH\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\u000e\u001a_\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\n\"\u0004\b\u0000\u0010\u00062\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u0002H\u00062\u0014\b\u0004\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00060\b2\u0016\b\b\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u0002H\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00020\bH\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"header", "Lorg/hildan/krossbow/stomp/headers/HeaderDelegate;", "", "customKey", "optionalHeader", Bus.DEFAULT_IDENTIFIER, "T", "transform", "Lkotlin/Function1;", "mutableOptionalHeader", "Lorg/hildan/krossbow/stomp/headers/MutableHeaderDelegate;", "mutableOptionalIntHeader", "", "(Ljava/lang/String;Ljava/lang/Integer;)Lorg/hildan/krossbow/stomp/headers/MutableHeaderDelegate;", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lorg/hildan/krossbow/stomp/headers/HeaderDelegate;", "getTransform", "setTransform", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lorg/hildan/krossbow/stomp/headers/MutableHeaderDelegate;", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class HeaderDelegatesKt {
    static final String mutableOptionalHeader$lambda$1(String str) {
        return str;
    }

    public static /* synthetic */ HeaderDelegate header$default(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return header(str);
    }

    public static /* synthetic */ HeaderDelegate optionalHeader$default(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return optionalHeader(str, str2);
    }

    public static /* synthetic */ HeaderDelegate optionalHeader$default(String str, Function1 transform, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new HeaderDelegate(str, new C16002(transform, null));
    }

    public static /* synthetic */ MutableHeaderDelegate mutableOptionalHeader$default(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return mutableOptionalHeader(str, str2);
    }

    public static final MutableHeaderDelegate<String> mutableOptionalHeader(String str, final String str2) {
        return new MutableHeaderDelegate<>(str, new Function2<String, String, String>() { // from class: org.hildan.krossbow.stomp.headers.HeaderDelegatesKt$mutableOptionalHeader$$inlined$mutableOptionalHeader$1
            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final String invoke(String str3, String str4) {
                Intrinsics.checkNotNullParameter(str4, "<unused var>");
                return (str3 == null || str3 == null) ? str2 : str3;
            }
        }, new Function1() { // from class: org.hildan.krossbow.stomp.headers.HeaderDelegatesKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeaderDelegatesKt.mutableOptionalHeader$lambda$1((String) obj);
            }
        });
    }

    public static /* synthetic */ MutableHeaderDelegate mutableOptionalIntHeader$default(String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        return mutableOptionalIntHeader(str, num);
    }

    public static final MutableHeaderDelegate<Integer> mutableOptionalIntHeader(String str, final Integer num) {
        return new MutableHeaderDelegate<>(str, new Function2<String, String, Integer>() { // from class: org.hildan.krossbow.stomp.headers.HeaderDelegatesKt$mutableOptionalIntHeader$$inlined$mutableOptionalHeader$1
            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Integer, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public final Integer invoke(String str2, String str3) {
                Intrinsics.checkNotNullParameter(str3, "<unused var>");
                if (str2 == null) {
                    return num;
                }
                return Integer.valueOf(Integer.parseInt(str2));
            }
        }, new Function1() { // from class: org.hildan.krossbow.stomp.headers.HeaderDelegatesKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return String.valueOf((Integer) obj);
            }
        });
    }

    public static /* synthetic */ HeaderDelegate header$default(String str, Function1 transform, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new HeaderDelegate(str, new AnonymousClass2(transform));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.headers.HeaderDelegatesKt$header$2, reason: invalid class name */
    /* JADX INFO: compiled from: HeaderDelegates.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
    public static final class AnonymousClass2<T> implements Function2<String, String, T> {
        final /* synthetic */ Function1<String, T> $transform;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super String, ? extends T> function1) {
            this.$transform = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final T invoke(String str, String key) {
            T tInvoke;
            Intrinsics.checkNotNullParameter(key, "key");
            if (str != null && (tInvoke = this.$transform.invoke(str)) != null) {
                return tInvoke;
            }
            throw new IllegalStateException("missing required header '" + key + "'");
        }
    }

    public static final <T> HeaderDelegate<T> header(String str, Function1<? super String, ? extends T> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new HeaderDelegate<>(str, new AnonymousClass2(transform));
    }

    public static /* synthetic */ HeaderDelegate optionalHeader$default(String str, Object obj, Function1 transform, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new HeaderDelegate(str, new C16002(transform, obj));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.headers.HeaderDelegatesKt$optionalHeader$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HeaderDelegates.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
    public static final class C16002<T> implements Function2<String, String, T> {
        final /* synthetic */ T $default;
        final /* synthetic */ Function1<String, T> $transform;

        /* JADX WARN: Multi-variable type inference failed */
        public C16002(Function1<? super String, ? extends T> function1, T t) {
            this.$transform = function1;
            this.$default = t;
        }

        @Override // kotlin.jvm.functions.Function2
        public final T invoke(String str, String str2) {
            T tInvoke;
            Intrinsics.checkNotNullParameter(str2, "<unused var>");
            return (str == null || (tInvoke = this.$transform.invoke(str)) == null) ? this.$default : tInvoke;
        }
    }

    public static final <T> HeaderDelegate<T> optionalHeader(String str, T t, Function1<? super String, ? extends T> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new HeaderDelegate<>(str, new C16002(transform, t));
    }

    public static /* synthetic */ MutableHeaderDelegate mutableOptionalHeader$default(String str, Object obj, Function1 getTransform, Function1 setTransform, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(getTransform, "getTransform");
        Intrinsics.checkNotNullParameter(setTransform, "setTransform");
        return new MutableHeaderDelegate(str, new AnonymousClass3(getTransform, obj), setTransform);
    }

    public static final <T> MutableHeaderDelegate<T> mutableOptionalHeader(String str, T t, Function1<? super String, ? extends T> getTransform, Function1<? super T, String> setTransform) {
        Intrinsics.checkNotNullParameter(getTransform, "getTransform");
        Intrinsics.checkNotNullParameter(setTransform, "setTransform");
        return new MutableHeaderDelegate<>(str, new AnonymousClass3(getTransform, t), setTransform);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: org.hildan.krossbow.stomp.headers.HeaderDelegatesKt$mutableOptionalHeader$3, reason: invalid class name */
    /* JADX INFO: compiled from: HeaderDelegates.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
    public static final class AnonymousClass3<T> implements Function2<String, String, T> {
        final /* synthetic */ T $default;
        final /* synthetic */ Function1<String, T> $getTransform;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function1<? super String, ? extends T> function1, T t) {
            this.$getTransform = function1;
            this.$default = t;
        }

        @Override // kotlin.jvm.functions.Function2
        public final T invoke(String str, String str2) {
            T tInvoke;
            Intrinsics.checkNotNullParameter(str2, "<unused var>");
            return (str == null || (tInvoke = this.$getTransform.invoke(str)) == null) ? this.$default : tInvoke;
        }
    }

    public static final HeaderDelegate<String> header(String str) {
        return new HeaderDelegate<>(str, new Function2<String, String, String>() { // from class: org.hildan.krossbow.stomp.headers.HeaderDelegatesKt$header$$inlined$header$1
            @Override // kotlin.jvm.functions.Function2
            public final String invoke(String str2, String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (str2 != null && str2 != null) {
                    return str2;
                }
                throw new IllegalStateException("missing required header '" + key + "'");
            }
        });
    }

    public static final HeaderDelegate<String> optionalHeader(String str, final String str2) {
        return new HeaderDelegate<>(str, new Function2<String, String, String>() { // from class: org.hildan.krossbow.stomp.headers.HeaderDelegatesKt$optionalHeader$$inlined$optionalHeader$1
            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.String] */
            @Override // kotlin.jvm.functions.Function2
            public final String invoke(String str3, String str4) {
                Intrinsics.checkNotNullParameter(str4, "<unused var>");
                return (str3 == null || str3 == null) ? str2 : str3;
            }
        });
    }

    public static final <T> HeaderDelegate<T> optionalHeader(String str, Function1<? super String, ? extends T> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        return new HeaderDelegate<>(str, new C16002(transform, null));
    }
}
