package org.hildan.krossbow.stomp.conversions;

import kotlin.Metadata;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: StompSessionWithClassToTextConversions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J-\u0010\u0006\u001a\u00020\u0003\"\b\b\u0000\u0010\u0007*\u00020\u00012\u0006\u0010\b\u001a\u0002H\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00070\nH&¢\u0006\u0002\u0010\u000bJ-\u0010\f\u001a\u0002H\u0007\"\b\b\u0000\u0010\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00070\nH&¢\u0006\u0002\u0010\rR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lorg/hildan/krossbow/stomp/conversions/TextMessageConverter;", "", "mimeType", "", "getMimeType", "()Ljava/lang/String;", "convertToString", "T", "body", "bodyType", "Lkotlin/reflect/KClass;", "(Ljava/lang/Object;Lkotlin/reflect/KClass;)Ljava/lang/String;", "convertFromString", "(Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/lang/Object;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TextMessageConverter {
    <T> T convertFromString(String body, KClass<T> bodyType);

    <T> String convertToString(T body, KClass<T> bodyType);

    String getMimeType();
}
