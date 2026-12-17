package com.cccis.cccone.views.workFile.areas.notes.createNote;

import com.cccis.cccone.services.workfile.INotesServiceFactory;
import com.cccis.cccone.services.workfile.NotesRestApi;
import com.cccis.cccone.services.workfile.NotesServiceFactory;
import com.cccis.cccone.views.common.ViewScope;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: CreateNoteModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteModule;", "", "bindNotesServiceFactory", "Lcom/cccis/cccone/services/workfile/INotesServiceFactory;", "impl", "Lcom/cccis/cccone/services/workfile/NotesServiceFactory;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface CreateNoteModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @ViewScope
    @Binds
    INotesServiceFactory bindNotesServiceFactory(NotesServiceFactory impl);

    /* JADX INFO: compiled from: CreateNoteModule.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/notes/createNote/CreateNoteModule$Companion;", "", "<init>", "()V", "provideNotesRestApi", "Lcom/cccis/cccone/services/workfile/NotesRestApi;", "retrofit", "Lretrofit2/Retrofit;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @ViewScope
        public final NotesRestApi provideNotesRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(NotesRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (NotesRestApi) objCreate;
        }
    }
}
