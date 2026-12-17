package org.hildan.krossbow.stomp.headers;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: HeaderDelegates.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003BE\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0012\u001a\u00028\u0000H\u0096\u0082\u0004¢\u0006\u0002\u0010\u0013R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00060\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lorg/hildan/krossbow/stomp/headers/MutableHeaderDelegate;", "T", "Lorg/hildan/krossbow/stomp/headers/HeaderDelegate;", "Lkotlin/properties/ReadWriteProperty;", "Lorg/hildan/krossbow/stomp/headers/StompHeaders;", "customName", "", "getTransform", "Lkotlin/Function2;", "setTransform", "Lkotlin/Function1;", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "setValue", "", "thisRef", "property", "Lkotlin/reflect/KProperty;", "value", "(Lorg/hildan/krossbow/stomp/headers/StompHeaders;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MutableHeaderDelegate<T> extends HeaderDelegate<T> implements ReadWriteProperty<StompHeaders, T> {
    private final String customName;
    private final Function1<T, String> setTransform;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MutableHeaderDelegate(String str, Function2<? super String, ? super String, ? extends T> getTransform, Function1<? super T, String> setTransform) {
        super(str, getTransform);
        Intrinsics.checkNotNullParameter(getTransform, "getTransform");
        Intrinsics.checkNotNullParameter(setTransform, "setTransform");
        this.customName = str;
        this.setTransform = setTransform;
    }

    public /* synthetic */ MutableHeaderDelegate(String str, Function2 function2, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, function2, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.properties.ReadWriteProperty
    public /* bridge */ /* synthetic */ void setValue(StompHeaders stompHeaders, KProperty kProperty, Object obj) {
        setValue2(stompHeaders, (KProperty<?>) kProperty, obj);
    }

    /* JADX INFO: renamed from: setValue, reason: avoid collision after fix types in other method */
    public void setValue2(StompHeaders thisRef, KProperty<?> property, T value) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        String name = this.customName;
        if (name == null) {
            name = property.getName();
        }
        String strInvoke = this.setTransform.invoke(value);
        if (strInvoke == null) {
            thisRef.remove(name);
        } else {
            thisRef.put(name, strInvoke);
        }
    }
}
