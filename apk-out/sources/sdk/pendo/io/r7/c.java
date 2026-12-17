package sdk.pendo.io.r7;

import android.content.Context;
import androidx.room.Room;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import sdk.pendo.io.Pendo;
import sdk.pendo.io.db.PendoDatabase;
import sdk.pendo.io.e2.z;
import sdk.pendo.io.l4.s;
import sdk.pendo.io.l7.x;
import sdk.pendo.io.t7.f;
import sdk.pendo.io.v7.g;
import sdk.pendo.io.v7.h;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u001a\b\u0010\u0003\u001a\u00020\u0002H\u0000\"\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "appContext", "Lsdk/pendo/io/b3/a;", "b", "a", "Lsdk/pendo/io/b3/a;", "mainModule", "pendoIO_release"}, k = 2, mv = {1, 9, 0})
public final class c {
    private static final sdk.pendo.io.b3.a a = sdk.pendo.io.g3.b.a(false, a.a, 1, null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lsdk/pendo/io/b3/a;", "", "a", "(Lsdk/pendo/io/b3/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function1<sdk.pendo.io.b3.a, Unit> {
        public static final a a = new a();

        /* JADX INFO: renamed from: sdk.pendo.io.r7.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "it", "Lsdk/pendo/io/a7/a;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/a7/a;"}, k = 3, mv = {1, 9, 0})
        static final class C0338a extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, sdk.pendo.io.a7.a> {
            public static final C0338a a = new C0338a();

            C0338a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final sdk.pendo.io.a7.a invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                return new sdk.pendo.io.a7.a();
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "it", "Lsdk/pendo/io/b7/a;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/b7/a;"}, k = 3, mv = {1, 9, 0})
        static final class b extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, sdk.pendo.io.b7.a> {
            public static final b a = new b();

            b() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final sdk.pendo.io.b7.a invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                return new sdk.pendo.io.b7.a();
            }
        }

        /* JADX INFO: renamed from: sdk.pendo.io.r7.c$a$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "<name for destructuring parameter 0>", "Lsdk/pendo/io/v7/h;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/v7/h;"}, k = 3, mv = {1, 9, 0})
        static final class C0339c extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, h> {
            public static final C0339c a = new C0339c();

            C0339c() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final h invoke(sdk.pendo.io.f3.a factory, sdk.pendo.io.c3.a aVar) {
                Intrinsics.checkNotNullParameter(factory, "$this$factory");
                Intrinsics.checkNotNullParameter(aVar, "<name for destructuring parameter 0>");
                return g.a.a((Pendo.PendoOptions.Framework) aVar.a(0, Reflection.getOrCreateKotlinClass(Pendo.PendoOptions.Framework.class)));
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "<name for destructuring parameter 0>", "Lsdk/pendo/io/p7/a;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/p7/a;"}, k = 3, mv = {1, 9, 0})
        static final class d extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, sdk.pendo.io.p7.a> {
            public static final d a = new d();

            /* JADX INFO: renamed from: sdk.pendo.io.r7.c$a$d$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lsdk/pendo/io/c3/a;", "a", "()Lsdk/pendo/io/c3/a;"}, k = 3, mv = {1, 9, 0})
            static final class C0340a extends Lambda implements Function0<sdk.pendo.io.c3.a> {
                final /* synthetic */ String a;
                final /* synthetic */ String b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0340a(String str, String str2) {
                    super(0);
                    this.a = str;
                    this.b = str2;
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final sdk.pendo.io.c3.a invoke() {
                    return sdk.pendo.io.c3.b.a(this.a, this.b);
                }
            }

            d() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final sdk.pendo.io.p7.a invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a aVar) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(aVar, "<name for destructuring parameter 0>");
                return new sdk.pendo.io.p7.c((sdk.pendo.io.t7.d) single.b(Reflection.getOrCreateKotlinClass(sdk.pendo.io.t7.d.class), null, new C0340a((String) aVar.a(0, Reflection.getOrCreateKotlinClass(String.class)), (String) aVar.a(1, Reflection.getOrCreateKotlinClass(String.class)))), x.a);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "<name for destructuring parameter 0>", "Lsdk/pendo/io/u7/a;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/u7/a;"}, k = 3, mv = {1, 9, 0})
        static final class e extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, sdk.pendo.io.u7.a> {
            public static final e a = new e();

            /* JADX INFO: renamed from: sdk.pendo.io.r7.c$a$e$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lsdk/pendo/io/c3/a;", "a", "()Lsdk/pendo/io/c3/a;"}, k = 3, mv = {1, 9, 0})
            static final class C0341a extends Lambda implements Function0<sdk.pendo.io.c3.a> {
                final /* synthetic */ String a;
                final /* synthetic */ String b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0341a(String str, String str2) {
                    super(0);
                    this.a = str;
                    this.b = str2;
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final sdk.pendo.io.c3.a invoke() {
                    return sdk.pendo.io.c3.b.a(this.a, this.b);
                }
            }

            e() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final sdk.pendo.io.u7.a invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a aVar) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(aVar, "<name for destructuring parameter 0>");
                return new sdk.pendo.io.u7.b((sdk.pendo.io.p7.a) single.b(Reflection.getOrCreateKotlinClass(sdk.pendo.io.p7.a.class), null, new C0341a((String) aVar.a(0, Reflection.getOrCreateKotlinClass(String.class)), (String) aVar.a(1, Reflection.getOrCreateKotlinClass(String.class)))), (sdk.pendo.io.o7.a) single.b(Reflection.getOrCreateKotlinClass(sdk.pendo.io.o7.a.class), null, null), (sdk.pendo.io.f6.e) single.b(Reflection.getOrCreateKotlinClass(sdk.pendo.io.f6.e.class), null, null), (sdk.pendo.io.z6.c) single.b(Reflection.getOrCreateKotlinClass(sdk.pendo.io.z6.c.class), null, null), null, null, 48, null);
            }
        }

        a() {
            super(1);
        }

        public final void a(sdk.pendo.io.b3.a module) {
            Intrinsics.checkNotNullParameter(module, "$this$module");
            C0338a c0338a = C0338a.a;
            sdk.pendo.io.e3.c.Companion companion = sdk.pendo.io.e3.c.INSTANCE;
            sdk.pendo.io.d3.c cVarA = companion.a();
            sdk.pendo.io.w2.d dVar = sdk.pendo.io.w2.d.Singleton;
            sdk.pendo.io.z2.d<?> dVar2 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(cVarA, Reflection.getOrCreateKotlinClass(sdk.pendo.io.a7.a.class), null, c0338a, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar2);
            if (module.get_createdAtStart()) {
                module.a(dVar2);
            }
            new sdk.pendo.io.w2.e(module, dVar2);
            b bVar = b.a;
            sdk.pendo.io.z2.d<?> dVar3 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(companion.a(), Reflection.getOrCreateKotlinClass(sdk.pendo.io.b7.a.class), null, bVar, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar3);
            if (module.get_createdAtStart()) {
                module.a(dVar3);
            }
            new sdk.pendo.io.w2.e(module, dVar3);
            C0339c c0339c = C0339c.a;
            sdk.pendo.io.z2.c<?> aVar = new sdk.pendo.io.z2.a<>(new sdk.pendo.io.w2.a(companion.a(), Reflection.getOrCreateKotlinClass(h.class), null, c0339c, sdk.pendo.io.w2.d.Factory, CollectionsKt.emptyList()));
            module.a(aVar);
            new sdk.pendo.io.w2.e(module, aVar);
            d dVar4 = d.a;
            sdk.pendo.io.z2.d<?> dVar5 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(companion.a(), Reflection.getOrCreateKotlinClass(sdk.pendo.io.p7.a.class), null, dVar4, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar5);
            if (module.get_createdAtStart()) {
                module.a(dVar5);
            }
            new sdk.pendo.io.w2.e(module, dVar5);
            e eVar = e.a;
            sdk.pendo.io.z2.d<?> dVar6 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(companion.a(), Reflection.getOrCreateKotlinClass(sdk.pendo.io.u7.a.class), null, eVar, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar6);
            if (module.get_createdAtStart()) {
                module.a(dVar6);
            }
            new sdk.pendo.io.w2.e(module, dVar6);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(sdk.pendo.io.b3.a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lsdk/pendo/io/b3/a;", "", "a", "(Lsdk/pendo/io/b3/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends Lambda implements Function1<sdk.pendo.io.b3.a, Unit> {
        public static final b a = new b();

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "<name for destructuring parameter 0>", "Lsdk/pendo/io/t7/f;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/t7/f;"}, k = 3, mv = {1, 9, 0})
        static final class a extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, f> {
            public static final a a = new a();

            a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final f invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a aVar) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(aVar, "<name for destructuring parameter 0>");
                return new f((String) aVar.a(0, Reflection.getOrCreateKotlinClass(String.class)));
            }
        }

        /* JADX INFO: renamed from: sdk.pendo.io.r7.c$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "it", "Lsdk/pendo/io/t7/h;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/t7/h;"}, k = 3, mv = {1, 9, 0})
        static final class C0342b extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, sdk.pendo.io.t7.h> {
            public static final C0342b a = new C0342b();

            C0342b() {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final sdk.pendo.io.t7.h invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                return new sdk.pendo.io.t7.h(null, 1, 0 == true ? 1 : 0);
            }
        }

        /* JADX INFO: renamed from: sdk.pendo.io.r7.c$b$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "<name for destructuring parameter 0>", "Lsdk/pendo/io/e2/z;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/e2/z;"}, k = 3, mv = {1, 9, 0})
        static final class C0343c extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, z> {
            public static final C0343c a = new C0343c();

            /* JADX INFO: renamed from: sdk.pendo.io.r7.c$b$c$a */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lsdk/pendo/io/c3/a;", "a", "()Lsdk/pendo/io/c3/a;"}, k = 3, mv = {1, 9, 0})
            static final class a extends Lambda implements Function0<sdk.pendo.io.c3.a> {
                final /* synthetic */ String a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(String str) {
                    super(0);
                    this.a = str;
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final sdk.pendo.io.c3.a invoke() {
                    return sdk.pendo.io.c3.b.a(this.a);
                }
            }

            C0343c() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final z invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a aVar) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(aVar, "<name for destructuring parameter 0>");
                String str = (String) aVar.a(0, Reflection.getOrCreateKotlinClass(String.class));
                sdk.pendo.io.t7.h hVar = (sdk.pendo.io.t7.h) single.b(Reflection.getOrCreateKotlinClass(sdk.pendo.io.t7.h.class), null, null);
                return new z.a().a(hVar).a((f) single.b(Reflection.getOrCreateKotlinClass(f.class), null, new a(str))).a();
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "<name for destructuring parameter 0>", "Lsdk/pendo/io/l4/s;", "kotlin.jvm.PlatformType", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/l4/s;"}, k = 3, mv = {1, 9, 0})
        static final class d extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, s> {
            public static final d a = new d();

            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lsdk/pendo/io/c3/a;", "a", "()Lsdk/pendo/io/c3/a;"}, k = 3, mv = {1, 9, 0})
            static final class a extends Lambda implements Function0<sdk.pendo.io.c3.a> {
                final /* synthetic */ String a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(String str) {
                    super(0);
                    this.a = str;
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final sdk.pendo.io.c3.a invoke() {
                    return sdk.pendo.io.c3.b.a(this.a);
                }
            }

            d() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final s invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a aVar) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(aVar, "<name for destructuring parameter 0>");
                String str = (String) aVar.a(0, Reflection.getOrCreateKotlinClass(String.class));
                return new s.b().a(str).a((z) single.b(Reflection.getOrCreateKotlinClass(z.class), null, new a((String) aVar.a(1, Reflection.getOrCreateKotlinClass(String.class))))).a(sdk.pendo.io.m4.a.a()).a();
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "<name for destructuring parameter 0>", "Lsdk/pendo/io/t7/d;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/t7/d;"}, k = 3, mv = {1, 9, 0})
        static final class e extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, sdk.pendo.io.t7.d> {
            public static final e a = new e();

            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lsdk/pendo/io/c3/a;", "a", "()Lsdk/pendo/io/c3/a;"}, k = 3, mv = {1, 9, 0})
            static final class a extends Lambda implements Function0<sdk.pendo.io.c3.a> {
                final /* synthetic */ String a;
                final /* synthetic */ String b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(String str, String str2) {
                    super(0);
                    this.a = str;
                    this.b = str2;
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final sdk.pendo.io.c3.a invoke() {
                    return sdk.pendo.io.c3.b.a(this.a, this.b);
                }
            }

            e() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final sdk.pendo.io.t7.d invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a aVar) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(aVar, "<name for destructuring parameter 0>");
                Object objA = ((s) single.b(Reflection.getOrCreateKotlinClass(s.class), null, new a((String) aVar.a(0, Reflection.getOrCreateKotlinClass(String.class)), (String) aVar.a(1, Reflection.getOrCreateKotlinClass(String.class))))).a((Class<Object>) sdk.pendo.io.t7.d.class);
                Intrinsics.checkNotNullExpressionValue(objA, "create(...)");
                return (sdk.pendo.io.t7.d) objA;
            }
        }

        b() {
            super(1);
        }

        public final void a(sdk.pendo.io.b3.a module) {
            Intrinsics.checkNotNullParameter(module, "$this$module");
            a aVar = a.a;
            sdk.pendo.io.e3.c.Companion companion = sdk.pendo.io.e3.c.INSTANCE;
            sdk.pendo.io.d3.c cVarA = companion.a();
            sdk.pendo.io.w2.d dVar = sdk.pendo.io.w2.d.Singleton;
            sdk.pendo.io.z2.d<?> dVar2 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(cVarA, Reflection.getOrCreateKotlinClass(f.class), null, aVar, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar2);
            if (module.get_createdAtStart()) {
                module.a(dVar2);
            }
            new sdk.pendo.io.w2.e(module, dVar2);
            C0342b c0342b = C0342b.a;
            sdk.pendo.io.z2.d<?> dVar3 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(companion.a(), Reflection.getOrCreateKotlinClass(sdk.pendo.io.t7.h.class), null, c0342b, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar3);
            if (module.get_createdAtStart()) {
                module.a(dVar3);
            }
            new sdk.pendo.io.w2.e(module, dVar3);
            C0343c c0343c = C0343c.a;
            sdk.pendo.io.z2.d<?> dVar4 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(companion.a(), Reflection.getOrCreateKotlinClass(z.class), null, c0343c, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar4);
            if (module.get_createdAtStart()) {
                module.a(dVar4);
            }
            new sdk.pendo.io.w2.e(module, dVar4);
            d dVar5 = d.a;
            sdk.pendo.io.z2.d<?> dVar6 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(companion.a(), Reflection.getOrCreateKotlinClass(s.class), null, dVar5, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar6);
            if (module.get_createdAtStart()) {
                module.a(dVar6);
            }
            new sdk.pendo.io.w2.e(module, dVar6);
            e eVar = e.a;
            sdk.pendo.io.z2.d<?> dVar7 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(companion.a(), Reflection.getOrCreateKotlinClass(sdk.pendo.io.t7.d.class), null, eVar, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar7);
            if (module.get_createdAtStart()) {
                module.a(dVar7);
            }
            new sdk.pendo.io.w2.e(module, dVar7);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(sdk.pendo.io.b3.a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: sdk.pendo.io.r7.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lsdk/pendo/io/b3/a;", "", "a", "(Lsdk/pendo/io/b3/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0344c extends Lambda implements Function1<sdk.pendo.io.b3.a, Unit> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: sdk.pendo.io.r7.c$c$a */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "it", "Lsdk/pendo/io/db/PendoDatabase;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/db/PendoDatabase;"}, k = 3, mv = {1, 9, 0})
        static final class a extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, PendoDatabase> {
            final /* synthetic */ Context a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context) {
                super(2);
                this.a = context;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PendoDatabase invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                return (PendoDatabase) Room.databaseBuilder(this.a, PendoDatabase.class, "pendo_database.db").fallbackToDestructiveMigration().build();
            }
        }

        /* JADX INFO: renamed from: sdk.pendo.io.r7.c$c$b */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "it", "Lsdk/pendo/io/q7/a;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/q7/a;"}, k = 3, mv = {1, 9, 0})
        static final class b extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, sdk.pendo.io.q7.a> {
            public static final b a = new b();

            b() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final sdk.pendo.io.q7.a invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                return ((PendoDatabase) single.b(Reflection.getOrCreateKotlinClass(PendoDatabase.class), null, null)).a();
            }
        }

        /* JADX INFO: renamed from: sdk.pendo.io.r7.c$c$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "it", "Lsdk/pendo/io/o7/a;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/o7/a;"}, k = 3, mv = {1, 9, 0})
        static final class C0345c extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, sdk.pendo.io.o7.a> {
            public static final C0345c a = new C0345c();

            C0345c() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final sdk.pendo.io.o7.a invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                return new sdk.pendo.io.o7.b((sdk.pendo.io.q7.a) single.b(Reflection.getOrCreateKotlinClass(sdk.pendo.io.q7.a.class), null, null));
            }
        }

        /* JADX INFO: renamed from: sdk.pendo.io.r7.c$c$d */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "it", "Lsdk/pendo/io/f6/e;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/f6/e;"}, k = 3, mv = {1, 9, 0})
        static final class d extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, sdk.pendo.io.f6.e> {
            final /* synthetic */ Context a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(Context context) {
                super(2);
                this.a = context;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final sdk.pendo.io.f6.e invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                return new sdk.pendo.io.f6.e(this.a);
            }
        }

        /* JADX INFO: renamed from: sdk.pendo.io.r7.c$c$e */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsdk/pendo/io/f3/a;", "Lsdk/pendo/io/c3/a;", "it", "Lsdk/pendo/io/z6/c;", "a", "(Lsdk/pendo/io/f3/a;Lsdk/pendo/io/c3/a;)Lsdk/pendo/io/z6/c;"}, k = 3, mv = {1, 9, 0})
        static final class e extends Lambda implements Function2<sdk.pendo.io.f3.a, sdk.pendo.io.c3.a, sdk.pendo.io.z6.c> {
            public static final e a = new e();

            e() {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final sdk.pendo.io.z6.c invoke(sdk.pendo.io.f3.a single, sdk.pendo.io.c3.a it) {
                Intrinsics.checkNotNullParameter(single, "$this$single");
                Intrinsics.checkNotNullParameter(it, "it");
                return new sdk.pendo.io.z6.c(null, 1, 0 == true ? 1 : 0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0344c(Context context) {
            super(1);
            this.a = context;
        }

        public final void a(sdk.pendo.io.b3.a module) {
            Intrinsics.checkNotNullParameter(module, "$this$module");
            a aVar = new a(this.a);
            sdk.pendo.io.e3.c.Companion companion = sdk.pendo.io.e3.c.INSTANCE;
            sdk.pendo.io.d3.c cVarA = companion.a();
            sdk.pendo.io.w2.d dVar = sdk.pendo.io.w2.d.Singleton;
            sdk.pendo.io.z2.d<?> dVar2 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(cVarA, Reflection.getOrCreateKotlinClass(PendoDatabase.class), null, aVar, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar2);
            if (module.get_createdAtStart()) {
                module.a(dVar2);
            }
            new sdk.pendo.io.w2.e(module, dVar2);
            b bVar = b.a;
            sdk.pendo.io.z2.d<?> dVar3 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(companion.a(), Reflection.getOrCreateKotlinClass(sdk.pendo.io.q7.a.class), null, bVar, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar3);
            if (module.get_createdAtStart()) {
                module.a(dVar3);
            }
            new sdk.pendo.io.w2.e(module, dVar3);
            C0345c c0345c = C0345c.a;
            sdk.pendo.io.z2.d<?> dVar4 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(companion.a(), Reflection.getOrCreateKotlinClass(sdk.pendo.io.o7.a.class), null, c0345c, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar4);
            if (module.get_createdAtStart()) {
                module.a(dVar4);
            }
            new sdk.pendo.io.w2.e(module, dVar4);
            d dVar5 = new d(this.a);
            sdk.pendo.io.z2.d<?> dVar6 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(companion.a(), Reflection.getOrCreateKotlinClass(sdk.pendo.io.f6.e.class), null, dVar5, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar6);
            if (module.get_createdAtStart()) {
                module.a(dVar6);
            }
            new sdk.pendo.io.w2.e(module, dVar6);
            e eVar = e.a;
            sdk.pendo.io.z2.d<?> dVar7 = new sdk.pendo.io.z2.d<>(new sdk.pendo.io.w2.a(companion.a(), Reflection.getOrCreateKotlinClass(sdk.pendo.io.z6.c.class), null, eVar, dVar, CollectionsKt.emptyList()));
            module.a((sdk.pendo.io.z2.c<?>) dVar7);
            if (module.get_createdAtStart()) {
                module.a(dVar7);
            }
            new sdk.pendo.io.w2.e(module, dVar7);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(sdk.pendo.io.b3.a aVar) {
            a(aVar);
            return Unit.INSTANCE;
        }
    }

    public static final sdk.pendo.io.b3.a b() {
        return sdk.pendo.io.g3.b.a(false, b.a, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final sdk.pendo.io.b3.a b(Context context) {
        return sdk.pendo.io.g3.b.a(false, new C0344c(context), 1, null);
    }
}
