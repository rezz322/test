package com.fuib.android.spot.presentation.tab.services.households.recommendations;

import CQ.h;
import Ib.C8463c;
import LQ.K;
import LQ.O;
import N7.u0;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LiveData;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.tab.services.households.recommendations.HouseholdRecommendationsFragment;
import com.huawei.hms.actions.SearchIntents;
import java.util.List;
import kd.C21469z;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vQ.C28452m;

/* compiled from: HouseholdRecommendationsFragment.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J3\u0010\r\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0018\u00010\u0005R\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R*\u0010*\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&\u0018\u00010%0$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/recommendations/HouseholdRecommendationsFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LCQ/h;", "<init>", "()V", "LvQ/m$c;", "LvQ/m;", "observer", "", SearchIntents.EXTRA_QUERY, "", "offset", "", "l3", "(LvQ/m$c;Ljava/lang/String;Ljava/lang/Long;)V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "M1", "O1", "", "show", "q3", "(Z)V", "LLQ/O;", "D", "Lkotlin/Lazy;", "j3", "()LLQ/O;", "adapter", "Landroidx/lifecycle/LiveData;", "LIb/c;", "", "LLQ/K;", "E", "Landroidx/lifecycle/LiveData;", "servicesData", "H", "LvQ/m;", "searchDelegate", "Lkd/z;", "L", "Lkotlin/properties/ReadOnlyProperty;", "k3", "()Lkd/z;", "contentBinding", "M", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHouseholdRecommendationsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HouseholdRecommendationsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/recommendations/HouseholdRecommendationsFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,89:1\n76#2:90\n257#3,2:91\n257#3,2:93\n*S KotlinDebug\n*F\n+ 1 HouseholdRecommendationsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/recommendations/HouseholdRecommendationsFragment\n*L\n27#1:90\n31#1:91,2\n32#1:93,2\n*E\n"})
/* loaded from: classes3.dex */
public final class HouseholdRecommendationsFragment extends BackdropFragment<h> {

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<List<K>>> servicesData;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public C28452m searchDelegate;

    /* renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132150Q = {Reflection.property1(new PropertyReference1Impl(HouseholdRecommendationsFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentHouseholdRecommendationsBinding;", 0))};

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Lazy adapter = LazyKt.lazy(new Function0() { // from class: CQ.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HouseholdRecommendationsFragment.h3(this.f9090a);
        }
    });

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21469z.class));

    /* compiled from: HouseholdRecommendationsFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/recommendations/HouseholdRecommendationsFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/households/recommendations/HouseholdRecommendationsFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/households/recommendations/HouseholdRecommendationsFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.households.recommendations.HouseholdRecommendationsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HouseholdRecommendationsFragment a() {
            return new HouseholdRecommendationsFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: HouseholdRecommendationsFragment.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\t\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"com/fuib/android/spot/presentation/tab/services/households/recommendations/HouseholdRecommendationsFragment$b", "LvQ/m$b;", "Landroidx/appcompat/widget/SearchView;", "a", "Landroidx/appcompat/widget/SearchView;", "c", "()Landroidx/appcompat/widget/SearchView;", "searchView", "Landroidx/recyclerview/widget/RecyclerView;", "b", "Landroidx/recyclerview/widget/RecyclerView;", "()Landroidx/recyclerview/widget/RecyclerView;", "rvSearchResults", "Landroid/widget/ProgressBar;", "Landroid/widget/ProgressBar;", "()Landroid/widget/ProgressBar;", "bottomProgress", "d", "centralProgress", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements C28452m.b {

        /* renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final SearchView searchView;

        /* renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final RecyclerView rvSearchResults;

        /* renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final ProgressBar bottomProgress;

        /* renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final ProgressBar centralProgress;

        public b(HouseholdRecommendationsFragment householdRecommendationsFragment) {
            RecyclerView rvServices = householdRecommendationsFragment.k3().f160302g;
            Intrinsics.checkNotNullExpressionValue(rvServices, "rvServices");
            this.rvSearchResults = rvServices;
            ContentLoadingProgressBar bottomProgress = householdRecommendationsFragment.k3().f160297b;
            Intrinsics.checkNotNullExpressionValue(bottomProgress, "bottomProgress");
            this.bottomProgress = bottomProgress;
            ProgressBar centralProgress = householdRecommendationsFragment.k3().f160298c;
            Intrinsics.checkNotNullExpressionValue(centralProgress, "centralProgress");
            this.centralProgress = centralProgress;
        }

        @Override // vQ.C28452m.b
        /* renamed from: a, reason: from getter */
        public RecyclerView getRvSearchResults() {
            return this.rvSearchResults;
        }

        @Override // vQ.C28452m.b
        /* renamed from: b, reason: from getter */
        public ProgressBar getBottomProgress() {
            return this.bottomProgress;
        }

        @Override // vQ.C28452m.b
        /* renamed from: c, reason: from getter */
        public SearchView getSearchView() {
            return this.searchView;
        }

        @Override // vQ.C28452m.b
        /* renamed from: d, reason: from getter */
        public ProgressBar getCentralProgress() {
            return this.centralProgress;
        }
    }

    /* compiled from: HouseholdRecommendationsFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {
        public c(Object obj) {
            super(0, obj, HouseholdRecommendationsFragment.class, "hideAnyKeyboard", "hideAnyKeyboard()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((HouseholdRecommendationsFragment) this.receiver).h1();
        }
    }

    /* compiled from: HouseholdRecommendationsFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function3<C28452m.c, String, Long, Unit> {
        public d(Object obj) {
            super(3, obj, HouseholdRecommendationsFragment.class, "loadUtilityServices", "loadUtilityServices(Lcom/fuib/android/spot/presentation/tab/services/global_search/UtilityGlobalSearchDelegate$ServicesObserver;Ljava/lang/String;Ljava/lang/Long;)V", 0);
        }

        public final void a(C28452m.c cVar, String str, Long l11) {
            ((HouseholdRecommendationsFragment) this.receiver).l3(cVar, str, l11);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C28452m.c cVar, String str, Long l11) {
            a(cVar, str, l11);
            return Unit.INSTANCE;
        }
    }

    public static final O h3(final HouseholdRecommendationsFragment householdRecommendationsFragment) {
        return new O(new Function1() { // from class: CQ.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HouseholdRecommendationsFragment.i3(this.f9092a, (K) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit i3(HouseholdRecommendationsFragment householdRecommendationsFragment, K utilityService) {
        Intrinsics.checkNotNullParameter(utilityService, "utilityService");
        ((h) householdRecommendationsFragment.H1()).H(utilityService);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void l3(C28452m.c observer, String query, Long offset) {
        if (observer == null) {
            return;
        }
        q3(false);
        LiveData<C8463c<List<K>>> liveData = this.servicesData;
        LiveData<C8463c<List<K>>> liveData2 = null;
        if (liveData != null) {
            if (liveData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("servicesData");
                liveData = null;
            }
            liveData.removeObservers(D1());
        }
        LiveData<C8463c<List<K>>> liveDataF = ((h) H1()).F(offset);
        this.servicesData = liveDataF;
        if (liveDataF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("servicesData");
        } else {
            liveData2 = liveDataF;
        }
        liveData2.observe(D1(), observer);
    }

    public static final Unit m3(boolean z11) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n3() {
        return Unit.INSTANCE;
    }

    public static final Unit o3() {
        return Unit.INSTANCE;
    }

    public static final Unit p3(HouseholdRecommendationsFragment householdRecommendationsFragment) {
        householdRecommendationsFragment.q3(true);
        return Unit.INSTANCE;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<h> I1() {
        return h.class;
    }

    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        super.M1();
        C28452m c28452m = this.searchDelegate;
        if (c28452m == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchDelegate");
            c28452m = null;
        }
        c28452m.G();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        C28452m c28452m = this.searchDelegate;
        if (c28452m == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchDelegate");
            c28452m = null;
        }
        c28452m.H();
        super.O1();
    }

    public final O j3() {
        return (O) this.adapter.getValue();
    }

    @NotNull
    public C21469z k3() {
        return (C21469z) this.contentBinding.getValue(this, f132150Q[0]);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Q2(u0._3687_hh_details_recommended_services_screen_title);
        this.searchDelegate = new C28452m(new b(this), j3(), new Function1() { // from class: CQ.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HouseholdRecommendationsFragment.m3(((Boolean) obj).booleanValue());
            }
        }, new Function0() { // from class: CQ.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HouseholdRecommendationsFragment.n3();
            }
        }, new Function0() { // from class: CQ.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HouseholdRecommendationsFragment.o3();
            }
        }, new c(this), new d(this), new Function0() { // from class: CQ.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HouseholdRecommendationsFragment.p3(this.f9091a);
            }
        });
    }

    public final void q3(boolean show) {
        C21469z c21469zK3 = k3();
        ConstraintLayout layoutContent = c21469zK3.f160301f;
        Intrinsics.checkNotNullExpressionValue(layoutContent, "layoutContent");
        layoutContent.setVisibility(!show ? 0 : 8);
        Group groupEmpty = c21469zK3.f160299d;
        Intrinsics.checkNotNullExpressionValue(groupEmpty, "groupEmpty");
        groupEmpty.setVisibility(show ? 0 : 8);
    }
}