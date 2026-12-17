package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels;

import android.content.res.AssetManager;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.p002domainobjects.jumpstart.GraphicData;
import com.cccis.cccone.p002domainobjects.jumpstart.PartSubGroupKey;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.SVGRestApi;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupingUpdateListener;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationAnswerViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationQuestionViewModel;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DisambiguationGraphicsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/DisambiguationGraphicsViewModel;", "Landroidx/lifecycle/ViewModel;", "question", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;", "svgCache", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;", "groupingUpdateListener", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupingUpdateListener;", "assetManager", "Landroid/content/res/AssetManager;", "svgRestApi", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupingUpdateListener;Landroid/content/res/AssetManager;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;)V", "selectionModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/GraphicsGroupSelectViewModel;", "getSelectionModel", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/GraphicsGroupSelectViewModel;", "pageModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/GraphicsPageModel;", "getPageModel", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/GraphicsPageModel;", "isSubgroupUpdating", "", "isIndexUpdating", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DisambiguationGraphicsViewModel extends ViewModel {
    private boolean isIndexUpdating;
    private boolean isSubgroupUpdating;
    private final GraphicsPageModel pageModel;
    private DisambiguationQuestionViewModel question;
    private final GraphicsGroupSelectViewModel selectionModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public DisambiguationGraphicsViewModel(DisambiguationQuestionViewModel question, SVGCache svgCache, GraphicsGroupingUpdateListener graphicsGroupingUpdateListener, AssetManager assetManager, SVGRestApi svgRestApi) {
        Object next;
        Number[] numberArr;
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(svgCache, "svgCache");
        Intrinsics.checkNotNullParameter(svgRestApi, "svgRestApi");
        this.question = question;
        DisambiguationQuestionViewModel lastDescendantQuestion = INSTANCE.getLastDescendantQuestion(question);
        if (lastDescendantQuestion != null) {
            this.question = lastDescendantQuestion;
        }
        ArrayList arrayList = new ArrayList();
        List<GraphicData> questionGraphics = this.question.getQuestionGraphics();
        if (questionGraphics != null) {
            Iterator<GraphicData> it = questionGraphics.iterator();
            while (it.hasNext()) {
                GraphicData next2 = it.next();
                String str = ((int) next2.getGroupId()) + ServerSentEventKt.SPACE + ((int) next2.getGroupOrder()) + ServerSentEventKt.SPACE + ((int) next2.getSubGroupId()) + ServerSentEventKt.SPACE + ((int) next2.getSubGroupOrder());
                ArrayList arrayList2 = new ArrayList();
                Iterator<DisambiguationAnswerViewModel> it2 = this.question.getAnswers().iterator();
                while (it2.hasNext()) {
                    DisambiguationAnswerViewModel next3 = it2.next();
                    List<PartSubGroupKey> subGroupKeys = next3.getAnswer().getSubGroupKeys();
                    if (subGroupKeys != null) {
                        for (PartSubGroupKey partSubGroupKey : subGroupKeys) {
                            Iterator<GraphicData> it3 = it;
                            Iterator<DisambiguationAnswerViewModel> it4 = it2;
                            String str2 = ((int) partSubGroupKey.getGroupID()) + ServerSentEventKt.SPACE + ((int) partSubGroupKey.getGroupOrder()) + ServerSentEventKt.SPACE + ((int) partSubGroupKey.getSubGroupID()) + ServerSentEventKt.SPACE + ((int) partSubGroupKey.getSubGroupOrder());
                            Map<String, Number[]> subGroupCallouts = next3.getAnswer().getSubGroupCallouts();
                            if (subGroupCallouts != null && (numberArr = subGroupCallouts.get(str2)) != null) {
                            }
                            if (Intrinsics.areEqual(str, str2)) {
                                Iterator it5 = arrayList.iterator();
                                do {
                                    if (!it5.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it5.next();
                                } while (!Intrinsics.areEqual(((QuestionGraphicData) next).getId(), str));
                                QuestionGraphicData questionGraphicData = (QuestionGraphicData) next;
                                if (questionGraphicData != null) {
                                    questionGraphicData.addCallouts((Number[]) arrayList2.toArray(new Number[0]));
                                } else {
                                    arrayList.add(new QuestionGraphicData(arrayList2, next2));
                                }
                            }
                            it = it3;
                            it2 = it4;
                        }
                    }
                }
            }
        }
        GraphicsGroupSelectViewModel graphicsGroupSelectViewModel = new GraphicsGroupSelectViewModel(arrayList);
        this.selectionModel = graphicsGroupSelectViewModel;
        this.pageModel = new GraphicsPageModel(graphicsGroupSelectViewModel.getSVGModels(), svgCache, assetManager, svgRestApi);
        DisambiguationGraphicsViewModel disambiguationGraphicsViewModel = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(disambiguationGraphicsViewModel), null, null, new AnonymousClass3(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(disambiguationGraphicsViewModel), null, null, new AnonymousClass4(graphicsGroupingUpdateListener, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(disambiguationGraphicsViewModel), null, null, new AnonymousClass5(graphicsGroupingUpdateListener, null), 3, null);
    }

    public /* synthetic */ DisambiguationGraphicsViewModel(DisambiguationQuestionViewModel disambiguationQuestionViewModel, SVGCache sVGCache, GraphicsGroupingUpdateListener graphicsGroupingUpdateListener, AssetManager assetManager, SVGRestApi sVGRestApi, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(disambiguationQuestionViewModel, sVGCache, (i & 4) != 0 ? null : graphicsGroupingUpdateListener, (i & 8) != 0 ? null : assetManager, sVGRestApi);
    }

    public final GraphicsGroupSelectViewModel getSelectionModel() {
        return this.selectionModel;
    }

    public final GraphicsPageModel getPageModel() {
        return this.pageModel;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: DisambiguationGraphicsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel$3", f = "DisambiguationGraphicsViewModel.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisambiguationGraphicsViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<JumpstartSubgroupModel> selectedSubgroupFlow = DisambiguationGraphicsViewModel.this.getSelectionModel().getSelectedSubgroupFlow();
                final DisambiguationGraphicsViewModel disambiguationGraphicsViewModel = DisambiguationGraphicsViewModel.this;
                this.label = 1;
                if (selectedSubgroupFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel.3.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((JumpstartSubgroupModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(JumpstartSubgroupModel jumpstartSubgroupModel, Continuation<? super Unit> continuation) {
                        if (jumpstartSubgroupModel != null) {
                            DisambiguationGraphicsViewModel disambiguationGraphicsViewModel2 = disambiguationGraphicsViewModel;
                            if (disambiguationGraphicsViewModel2.isSubgroupUpdating) {
                                return Unit.INSTANCE;
                            }
                            disambiguationGraphicsViewModel2.isIndexUpdating = true;
                            disambiguationGraphicsViewModel2.getPageModel().updatePageFromClickedGroups(jumpstartSubgroupModel);
                            disambiguationGraphicsViewModel2.isIndexUpdating = false;
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: DisambiguationGraphicsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel$4", f = "DisambiguationGraphicsViewModel.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GraphicsGroupingUpdateListener $groupingUpdateListener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(GraphicsGroupingUpdateListener graphicsGroupingUpdateListener, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$groupingUpdateListener = graphicsGroupingUpdateListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisambiguationGraphicsViewModel.this.new AnonymousClass4(this.$groupingUpdateListener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Integer> selectedIndexFlow = DisambiguationGraphicsViewModel.this.getPageModel().getSelectedIndexFlow();
                final DisambiguationGraphicsViewModel disambiguationGraphicsViewModel = DisambiguationGraphicsViewModel.this;
                final GraphicsGroupingUpdateListener graphicsGroupingUpdateListener = this.$groupingUpdateListener;
                this.label = 1;
                if (selectedIndexFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel.4.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(int i2, Continuation<? super Unit> continuation) {
                        if (disambiguationGraphicsViewModel.isIndexUpdating) {
                            return Unit.INSTANCE;
                        }
                        SVGModel sVGModel = disambiguationGraphicsViewModel.getPageModel().getSvgModels().get(i2);
                        disambiguationGraphicsViewModel.isSubgroupUpdating = true;
                        for (JumpstartGroupingModel jumpstartGroupingModel : disambiguationGraphicsViewModel.getSelectionModel().getGroupings()) {
                            for (JumpstartSubgroupModel jumpstartSubgroupModel : jumpstartGroupingModel.getSubgroups()) {
                                SVGModel svgModel = jumpstartSubgroupModel.getSvgModel();
                                if (Intrinsics.areEqual(svgModel != null ? svgModel.getSvgId() : null, sVGModel.getSvgId())) {
                                    jumpstartGroupingModel.setSelectedSubgroup(jumpstartSubgroupModel);
                                    disambiguationGraphicsViewModel.getSelectionModel().setCurrentGrouping(jumpstartGroupingModel);
                                    GraphicsGroupingUpdateListener graphicsGroupingUpdateListener2 = graphicsGroupingUpdateListener;
                                    if (graphicsGroupingUpdateListener2 != null) {
                                        graphicsGroupingUpdateListener2.updateGroupingSubgroupFromSwipe(jumpstartGroupingModel, jumpstartSubgroupModel, disambiguationGraphicsViewModel.getSelectionModel());
                                    }
                                }
                            }
                        }
                        disambiguationGraphicsViewModel.isSubgroupUpdating = false;
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel$5, reason: invalid class name */
    /* JADX INFO: compiled from: DisambiguationGraphicsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel$5", f = "DisambiguationGraphicsViewModel.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GraphicsGroupingUpdateListener $groupingUpdateListener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(GraphicsGroupingUpdateListener graphicsGroupingUpdateListener, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$groupingUpdateListener = graphicsGroupingUpdateListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisambiguationGraphicsViewModel.this.new AnonymousClass5(this.$groupingUpdateListener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<JumpstartGroupingModel> currentGroupingFlow = DisambiguationGraphicsViewModel.this.getSelectionModel().getCurrentGroupingFlow();
                final GraphicsGroupingUpdateListener graphicsGroupingUpdateListener = this.$groupingUpdateListener;
                final DisambiguationGraphicsViewModel disambiguationGraphicsViewModel = DisambiguationGraphicsViewModel.this;
                this.label = 1;
                if (currentGroupingFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel.5.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((JumpstartGroupingModel) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(JumpstartGroupingModel jumpstartGroupingModel, Continuation<? super Unit> continuation) {
                        JumpstartGroupingModel currentGrouping;
                        if (jumpstartGroupingModel != null) {
                            GraphicsGroupingUpdateListener graphicsGroupingUpdateListener2 = graphicsGroupingUpdateListener;
                            DisambiguationGraphicsViewModel disambiguationGraphicsViewModel2 = disambiguationGraphicsViewModel;
                            Integer numBoxInt = graphicsGroupingUpdateListener2 != null ? Boxing.boxInt(graphicsGroupingUpdateListener2.updateSubgroupFromClickedGroup(jumpstartGroupingModel)) : null;
                            if (numBoxInt != null) {
                                int iIntValue = numBoxInt.intValue();
                                if (numBoxInt.intValue() > -1 && (currentGrouping = disambiguationGraphicsViewModel2.getSelectionModel().getCurrentGrouping()) != null) {
                                    currentGrouping.setSelectedSubgroup(jumpstartGroupingModel.getSubgroups().get(iIntValue));
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: DisambiguationGraphicsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/DisambiguationGraphicsViewModel$Companion;", "", "<init>", "()V", "getLastDescendantQuestion", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationQuestionViewModel;", "root", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DisambiguationQuestionViewModel getLastDescendantQuestion(DisambiguationQuestionViewModel root) {
            Intrinsics.checkNotNullParameter(root, "root");
            DisambiguationQuestionViewModel disambiguationQuestionViewModel = (DisambiguationQuestionViewModel) CollectionsKt.firstOrNull((List) root.getChildQuestions());
            if (disambiguationQuestionViewModel != null) {
                return DisambiguationGraphicsViewModel.INSTANCE.getLastDescendantQuestion(disambiguationQuestionViewModel);
            }
            if (root.getParentQuestion() == null) {
                return null;
            }
            return root;
        }
    }
}
