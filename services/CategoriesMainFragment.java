package com.fuib.android.spot.presentation.tab.services;

import Ib.C8463c;
import Ib.EnumC8464d;
import LQ.K;
import LQ.O;
import N7.o0;
import N7.u0;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.core_ui.W;
import com.fuib.android.spot.data.util.t;
import com.fuib.android.spot.data.util.w;
import com.fuib.android.spot.feature_car_fines.FeatureCarFines;
import com.fuib.android.spot.iban_payment.FeatureIbanPayment;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.tab.services.CategoriesMainFragment;
import com.fuib.android.spot.presentation.tab.services.utility_services.send_photo.UtilityServicesPhotoTakenFragment;
import com.fuib.android.spot.utility_payment_history.FeatureUtilityPaymentHistory;
import com.huawei.hms.actions.SearchIntents;
import com.huawei.hms.push.constant.RemoteMessageConst;
import g.AbstractC18455c;
import g.InterfaceC18453a;
import h.j;
import java.util.Iterator;
import java.util.List;
import kd.C21429f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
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
import tQ.C27300F;
import tQ.C27338x;
import tQ.Category;
import tQ.UtilityCategoryFormTransition;
import tQ.V;
import tQ.Y;
import vQ.C28452m;
import wQ.AbstractC29090d;
import wQ.C29091e;
import wQ.UtilitiesCollection;
import wb.b0;
import zP.C31378o;
import zP.FormDescriptor;

/* compiled from: CategoriesMainFragment.kt */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0011\u001a\u00020\u00072\f\u0010\f\u001a\b\u0018\u00010\nR\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J!\u0010%\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0004R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R(\u0010:\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u000106\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R*\u0010>\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;\u0018\u000106058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u00109R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\"\u0010M\u001a\u0010\u0012\f\u0012\n J*\u0004\u0018\u00010I0I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010O\u001a\u0010\u0012\f\u0012\n J*\u0004\u0018\u00010\r0\r0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010LR\u001b\u0010U\u001a\u00020P8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR$\u0010Y\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u0001060V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006\\"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/CategoriesMainFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LtQ/x;", "<init>", "()V", "", "isSearchState", "", "N3", "(Z)V", "LvQ/m$c;", "LvQ/m;", "observer", "", SearchIntents.EXTRA_QUERY, "", "offset", "A3", "(LvQ/m$c;Ljava/lang/String;Ljava/lang/Long;)V", "O3", "w3", "Q3", "LtQ/G;", "category", "B3", "(LtQ/G;)V", "isLoadingInProgress", "isError", "z3", "(ZZ)V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "M1", "O1", "LtQ/F;", "D", "LtQ/F;", "categoriesAdapter", "LDQ/i;", "E", "LDQ/i;", "templatesAdapter", "Landroidx/recyclerview/widget/LinearLayoutManager;", "H", "Landroidx/recyclerview/widget/LinearLayoutManager;", "rvLayoutManager", "Landroidx/lifecycle/LiveData;", "LIb/c;", "LwQ/s0;", "L", "Landroidx/lifecycle/LiveData;", RemoteMessageConst.DATA, "", "LLQ/K;", "M", "servicesData", "LLQ/O;", "Q", "Lkotlin/Lazy;", "y3", "()LLQ/O;", "searchAdapter", "V", "LvQ/m;", "searchDelegate", "Lg/c;", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "W", "Lg/c;", "takePhoto", "X", "requestPermission", "Lkd/f;", "Y", "Lkotlin/properties/ReadOnlyProperty;", "x3", "()Lkd/f;", "contentBinding", "Landroidx/lifecycle/H;", "Z", "Landroidx/lifecycle/H;", "dataObserver", "B1", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCategoriesMainFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CategoriesMainFragment.kt\ncom/fuib/android/spot/presentation/tab/services/CategoriesMainFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,308:1\n76#2:309\n257#3,2:310\n257#3,2:312\n1#4:314\n295#5,2:315\n*S KotlinDebug\n*F\n+ 1 CategoriesMainFragment.kt\ncom/fuib/android/spot/presentation/tab/services/CategoriesMainFragment\n*L\n74#1:309\n152#1:310,2\n153#1:312,2\n203#1:315,2\n*E\n"})
/* loaded from: classes3.dex */
public final class CategoriesMainFragment extends BackdropFragment<C27338x> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public C27300F categoriesAdapter;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public DQ.i templatesAdapter;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public LinearLayoutManager rvLayoutManager;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<UtilitiesCollection>> data;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<List<K>>> servicesData;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Lazy searchAdapter = LazyKt.lazy(new Function0() { // from class: tQ.u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CategoriesMainFragment.L3(this.f185750a);
        }
    });

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    public C28452m searchDelegate;

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractC18455c<Uri> takePhoto;

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractC18455c<String> requestPermission;

    /* renamed from: Y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding;

    /* renamed from: Z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<UtilitiesCollection>> dataObserver;

    /* renamed from: C1, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132053C1 = {Reflection.property1(new PropertyReference1Impl(CategoriesMainFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentCategoriesBinding;", 0))};

    /* renamed from: B1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CategoriesMainFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/CategoriesMainFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/CategoriesMainFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/CategoriesMainFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.CategoriesMainFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CategoriesMainFragment a() {
            return new CategoriesMainFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: CategoriesMainFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC8464d.values().length];
            try {
                iArr[EnumC8464d.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8464d.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8464d.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: CategoriesMainFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<Category, Unit> {
        public c(Object obj) {
            super(1, obj, CategoriesMainFragment.class, "onCategoryClick", "onCategoryClick(Lcom/fuib/android/spot/presentation/tab/services/Category;)V", 0);
        }

        public final void a(Category p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((CategoriesMainFragment) this.receiver).B3(p02);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Category category) {
            a(category);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: CategoriesMainFragment.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\t\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"com/fuib/android/spot/presentation/tab/services/CategoriesMainFragment$d", "LvQ/m$b;", "Landroidx/appcompat/widget/SearchView;", "a", "Landroidx/appcompat/widget/SearchView;", "c", "()Landroidx/appcompat/widget/SearchView;", "searchView", "Landroidx/recyclerview/widget/RecyclerView;", "b", "Landroidx/recyclerview/widget/RecyclerView;", "()Landroidx/recyclerview/widget/RecyclerView;", "rvSearchResults", "Landroid/widget/ProgressBar;", "Landroid/widget/ProgressBar;", "()Landroid/widget/ProgressBar;", "bottomProgress", "d", "centralProgress", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements C28452m.b {

        /* renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final SearchView searchView;

        /* renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final RecyclerView rvSearchResults;

        /* renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final ProgressBar bottomProgress;

        /* renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final ProgressBar centralProgress;

        public d(CategoriesMainFragment categoriesMainFragment) {
            SearchView searchView = categoriesMainFragment.x3().f159900l;
            Intrinsics.checkNotNullExpressionValue(searchView, "searchView");
            this.searchView = searchView;
            RecyclerView rvSearchResults = categoriesMainFragment.x3().f159897i;
            Intrinsics.checkNotNullExpressionValue(rvSearchResults, "rvSearchResults");
            this.rvSearchResults = rvSearchResults;
            ContentLoadingProgressBar bottomUtilityProgress = categoriesMainFragment.x3().f159890b;
            Intrinsics.checkNotNullExpressionValue(bottomUtilityProgress, "bottomUtilityProgress");
            this.bottomProgress = bottomUtilityProgress;
            ProgressBar centralUtilityProgress = categoriesMainFragment.x3().f159891c;
            Intrinsics.checkNotNullExpressionValue(centralUtilityProgress, "centralUtilityProgress");
            this.centralProgress = centralUtilityProgress;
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

    /* compiled from: CategoriesMainFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {
        public e(Object obj) {
            super(0, obj, C27338x.class, "onPayByIban", "onPayByIban()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C27338x) this.receiver).c0();
        }
    }

    /* compiled from: CategoriesMainFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        public f(Object obj) {
            super(0, obj, C27338x.class, "requestCameraPermission", "requestCameraPermission()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C27338x) this.receiver).k0();
        }
    }

    /* compiled from: CategoriesMainFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        public g(Object obj) {
            super(0, obj, CategoriesMainFragment.class, "hideAnyKeyboard", "hideAnyKeyboard()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((CategoriesMainFragment) this.receiver).h1();
        }
    }

    /* compiled from: CategoriesMainFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function3<C28452m.c, String, Long, Unit> {
        public h(Object obj) {
            super(3, obj, CategoriesMainFragment.class, "loadUtilityServices", "loadUtilityServices(Lcom/fuib/android/spot/presentation/tab/services/global_search/UtilityGlobalSearchDelegate$ServicesObserver;Ljava/lang/String;Ljava/lang/Long;)V", 0);
        }

        public final void a(C28452m.c cVar, String str, Long l11) {
            ((CategoriesMainFragment) this.receiver).A3(cVar, str, l11);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C28452m.c cVar, String str, Long l11) {
            a(cVar, str, l11);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: CategoriesMainFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function0<Unit> {
        public i(Object obj) {
            super(0, obj, C27338x.class, "onSearchResultEmpty", "onSearchResultEmpty()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C27338x) this.receiver).e0();
        }
    }

    public CategoriesMainFragment() {
        AbstractC18455c<Uri> abstractC18455cRegisterForActivityResult = registerForActivityResult(new j(), new InterfaceC18453a() { // from class: tQ.v
            @Override // g.InterfaceC18453a
            public final void a(Object obj) {
                CategoriesMainFragment.W3(this.f185751a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC18455cRegisterForActivityResult, "registerForActivityResult(...)");
        this.takePhoto = abstractC18455cRegisterForActivityResult;
        AbstractC18455c<String> abstractC18455cRegisterForActivityResult2 = registerForActivityResult(new h.g(), new InterfaceC18453a() { // from class: tQ.e
            @Override // g.InterfaceC18453a
            public final void a(Object obj) {
                CategoriesMainFragment.K3(this.f185733a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC18455cRegisterForActivityResult2, "registerForActivityResult(...)");
        this.requestPermission = abstractC18455cRegisterForActivityResult2;
        this.contentBinding = l2(Reflection.getOrCreateKotlinClass(C21429f.class));
        this.dataObserver = new InterfaceC14434H() { // from class: tQ.f
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                CategoriesMainFragment.v3(this.f185734a, (C8463c) obj);
            }
        };
    }

    public static final Unit C3(CategoriesMainFragment categoriesMainFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        categoriesMainFragment.b1().f(new FeatureIbanPayment.Input.Default(null, null, null, 7, null));
        return Unit.INSTANCE;
    }

    public static final Unit D3(CategoriesMainFragment categoriesMainFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        categoriesMainFragment.b1().f(FeatureUtilityPaymentHistory.Input.AllHistory.f133561a);
        return Unit.INSTANCE;
    }

    public static final Unit E3(CategoriesMainFragment categoriesMainFragment, boolean z11) {
        categoriesMainFragment.N3(z11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit F3(CategoriesMainFragment categoriesMainFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C27338x) categoriesMainFragment.H1()).b0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit G3(CategoriesMainFragment categoriesMainFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (w.b(categoriesMainFragment, "android.permission.CAMERA")) {
            ((C27338x) categoriesMainFragment.H1()).m0();
        } else if (categoriesMainFragment.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
            categoriesMainFragment.b1().i(FormDescriptor.UTILITY_PAYMENT_SERVICES_CAMERA_PERMISSION_RATIONALE);
        } else {
            categoriesMainFragment.requestPermission.a("android.permission.CAMERA");
        }
        return Unit.INSTANCE;
    }

    public static final Unit H3(CategoriesMainFragment categoriesMainFragment, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        categoriesMainFragment.takePhoto.a(it);
        return Unit.INSTANCE;
    }

    public static final Unit I3(CategoriesMainFragment categoriesMainFragment, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C31378o c31378oB1 = categoriesMainFragment.b1();
        FormDescriptor formDescriptor = FormDescriptor.UTILITY_PAYMENT_SERVICES_PHOTO_TAKEN;
        UtilityServicesPhotoTakenFragment.Companion companion = UtilityServicesPhotoTakenFragment.INSTANCE;
        String simpleName = CategoriesMainFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        C28452m c28452m = categoriesMainFragment.searchDelegate;
        if (c28452m == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchDelegate");
            c28452m = null;
        }
        c31378oB1.j(formDescriptor, companion.a(it, simpleName, c28452m.y()));
        return Unit.INSTANCE;
    }

    public static final Unit J3(CategoriesMainFragment categoriesMainFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        categoriesMainFragment.b1().f(new FeatureCarFines.Input.CarsList(false, 1, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void K3(CategoriesMainFragment categoriesMainFragment, Boolean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            ((C27338x) categoriesMainFragment.H1()).m0();
        } else {
            if (categoriesMainFragment.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                return;
            }
            categoriesMainFragment.b1().i(FormDescriptor.UTILITY_PAYMENT_SERVICES_CAMERA_PERMISSION_RATIONALE);
        }
    }

    public static final O L3(final CategoriesMainFragment categoriesMainFragment) {
        return new O(new Function1() { // from class: tQ.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CategoriesMainFragment.M3(this.f185735a, (LQ.K) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit M3(CategoriesMainFragment categoriesMainFragment, K utilityService) {
        Intrinsics.checkNotNullParameter(utilityService, "utilityService");
        ((C27338x) categoriesMainFragment.H1()).f0(utilityService);
        return Unit.INSTANCE;
    }

    private final void O3() {
        x3().f159896h.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: tQ.j
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void c() {
                CategoriesMainFragment.P3(this.f185738a);
            }
        });
        x3().f159896h.setColorSchemeResources(W.colorPrimary);
        x3().f159896h.setProgressViewOffset(true, 0, getResources().getDimensionPixelOffset(o0.pull_to_refresh_padding_top_account_info));
    }

    public static final void P3(CategoriesMainFragment categoriesMainFragment) {
        categoriesMainFragment.w3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit R3(CategoriesMainFragment categoriesMainFragment, b0 template) {
        Intrinsics.checkNotNullParameter(template, "template");
        DQ.i iVar = categoriesMainFragment.templatesAdapter;
        Object obj = null;
        if (iVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
            iVar = null;
        }
        Iterator<T> it = iVar.h0().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((b0) next).getId(), template.getId())) {
                obj = next;
                break;
            }
        }
        b0 b0Var = (b0) obj;
        if (b0Var != null) {
            ((C27338x) categoriesMainFragment.H1()).g0(b0Var);
        }
        return Unit.INSTANCE;
    }

    public static final Unit S3(final CategoriesMainFragment categoriesMainFragment, final String templateId, String str) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        C15987s.f131562a.F(categoriesMainFragment.getActivity(), str, new Function1() { // from class: tQ.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CategoriesMainFragment.T3(this.f185739a, templateId, ((Boolean) obj).booleanValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit T3(final CategoriesMainFragment categoriesMainFragment, String str, boolean z11) {
        if (z11) {
            DQ.i iVar = categoriesMainFragment.templatesAdapter;
            if (iVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
                iVar = null;
            }
            iVar.j0(str);
            ((C27338x) categoriesMainFragment.H1()).d0(str).observe(categoriesMainFragment.D1(), new InterfaceC14434H() { // from class: tQ.l
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    CategoriesMainFragment.U3(this.f185741a, (C8463c) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void U3(final CategoriesMainFragment categoriesMainFragment, C8463c c8463c) {
        String str = (String) c8463c.f22010c;
        if (str == null) {
            return;
        }
        int i11 = b.$EnumSwitchMapping$0[c8463c.f22008a.ordinal()];
        DQ.i iVar = null;
        if (i11 == 1) {
            DQ.i iVar2 = categoriesMainFragment.templatesAdapter;
            if (iVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
            } else {
                iVar = iVar2;
            }
            iVar.q0(str, new Function0() { // from class: tQ.m
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CategoriesMainFragment.V3(this.f185742a);
                }
            });
            return;
        }
        if (i11 == 2) {
            DQ.i iVar3 = categoriesMainFragment.templatesAdapter;
            if (iVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
            } else {
                iVar = iVar3;
            }
            iVar.o0(str);
            return;
        }
        if (i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        DQ.i iVar4 = categoriesMainFragment.templatesAdapter;
        if (iVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
        } else {
            iVar = iVar4;
        }
        iVar.p0(str);
    }

    public static final Unit V3(CategoriesMainFragment categoriesMainFragment) {
        DQ.i iVar = categoriesMainFragment.templatesAdapter;
        if (iVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
            iVar = null;
        }
        if (iVar.h0().isEmpty()) {
            categoriesMainFragment.w3();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void W3(CategoriesMainFragment categoriesMainFragment, Boolean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            ((C27338x) categoriesMainFragment.H1()).j0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void v3(CategoriesMainFragment categoriesMainFragment, C8463c c8463c) {
        if (c8463c == null) {
            categoriesMainFragment.z3(true, false);
            return;
        }
        DQ.i iVar = null;
        if (c8463c.d()) {
            UtilitiesCollection utilitiesCollection = (UtilitiesCollection) c8463c.f22010c;
            if (utilitiesCollection != null ? utilitiesCollection.c() : false) {
                UtilitiesCollection utilitiesCollection2 = (UtilitiesCollection) c8463c.f22010c;
                if (utilitiesCollection2 != null) {
                    C27300F c27300f = categoriesMainFragment.categoriesAdapter;
                    if (c27300f == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("categoriesAdapter");
                        c27300f = null;
                    }
                    List<Category> listA = utilitiesCollection2.a();
                    if (listA == null) {
                        listA = CollectionsKt.emptyList();
                    }
                    c27300f.M(listA);
                    DQ.i iVar2 = categoriesMainFragment.templatesAdapter;
                    if (iVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
                    } else {
                        iVar = iVar2;
                    }
                    iVar.r0(C29091e.a(utilitiesCollection2.b()));
                }
                categoriesMainFragment.z3(true, false);
                return;
            }
        }
        if (!c8463c.f()) {
            if (c8463c.c()) {
                categoriesMainFragment.s1(c8463c.f22009b);
                categoriesMainFragment.z3(false, true);
                return;
            }
            return;
        }
        UtilitiesCollection utilitiesCollection3 = (UtilitiesCollection) c8463c.f22010c;
        if (utilitiesCollection3 != null) {
            C27300F c27300f2 = categoriesMainFragment.categoriesAdapter;
            if (c27300f2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoriesAdapter");
                c27300f2 = null;
            }
            List<Category> listA2 = utilitiesCollection3.a();
            if (listA2 == null) {
                listA2 = CollectionsKt.emptyList();
            }
            c27300f2.M(listA2);
            DQ.i iVar3 = categoriesMainFragment.templatesAdapter;
            if (iVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
            } else {
                iVar = iVar3;
            }
            iVar.r0(C29091e.a(utilitiesCollection3.b()));
        }
        categoriesMainFragment.z3(false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A3(C28452m.c observer, String query, Long offset) {
        if (observer == null) {
            return;
        }
        LiveData<C8463c<List<K>>> liveData = this.servicesData;
        LiveData<C8463c<List<K>>> liveData2 = null;
        if (liveData != null) {
            if (liveData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("servicesData");
                liveData = null;
            }
            liveData.removeObservers(D1());
        }
        LiveData<C8463c<List<K>>> liveDataT = ((C27338x) H1()).T(offset, query);
        this.servicesData = liveDataT;
        if (liveDataT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("servicesData");
        } else {
            liveData2 = liveDataT;
        }
        liveData2.observe(D1(), observer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B3(Category category) {
        V action = category.getAction();
        if (action instanceof UtilityCategoryFormTransition) {
            ((C27338x) H1()).i0(category, ((UtilityCategoryFormTransition) category.getAction()).getFormId());
        } else if (action instanceof tQ.W) {
            ((C27338x) H1()).h0();
        } else if (action instanceof Y) {
            ((C27338x) H1()).c0();
        }
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C27338x> I1() {
        return C27338x.class;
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

    public final void N3(boolean isSearchState) {
        Group groupSearchResults = x3().f159893e;
        Intrinsics.checkNotNullExpressionValue(groupSearchResults, "groupSearchResults");
        groupSearchResults.setVisibility(isSearchState ? 0 : 8);
        SwipeRefreshLayout pullToRefresh = x3().f159896h;
        Intrinsics.checkNotNullExpressionValue(pullToRefresh, "pullToRefresh");
        pullToRefresh.setVisibility(isSearchState ? 8 : 0);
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

    public final void Q3() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.rvLayoutManager = new LinearLayoutManager(context);
        RecyclerView recyclerView = x3().f159899k;
        LinearLayoutManager linearLayoutManager = this.rvLayoutManager;
        DQ.i iVar = null;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvLayoutManager");
            linearLayoutManager = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView rvTemplates = x3().f159899k;
        Intrinsics.checkNotNullExpressionValue(rvTemplates, "rvTemplates");
        this.templatesAdapter = new DQ.i(context, rvTemplates, true, new Function1() { // from class: tQ.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CategoriesMainFragment.R3(this.f185736a, (b0) obj);
            }
        }, new Function2() { // from class: tQ.i
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CategoriesMainFragment.S3(this.f185737a, (String) obj, (String) obj2);
            }
        });
        RecyclerView recyclerView2 = x3().f159899k;
        androidx.recyclerview.widget.i iVar2 = new androidx.recyclerview.widget.i();
        iVar2.R(false);
        recyclerView2.setItemAnimator(iVar2);
        RecyclerView recyclerView3 = x3().f159899k;
        DQ.i iVar3 = this.templatesAdapter;
        if (iVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
        } else {
            iVar = iVar3;
        }
        recyclerView3.setAdapter(iVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.searchDelegate = new C28452m(new d(this), y3(), new Function1() { // from class: tQ.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CategoriesMainFragment.E3(this.f185732a, ((Boolean) obj).booleanValue());
            }
        }, new e(H1()), new f(H1()), new g(this), new h(this), new i(H1()));
        r2(new Function1() { // from class: tQ.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CategoriesMainFragment.F3(this.f185743a, (View) obj);
            }
        });
        this.categoriesAdapter = new C27300F();
        RecyclerView recyclerView = x3().f159898j;
        C27300F c27300f = this.categoriesAdapter;
        if (c27300f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoriesAdapter");
            c27300f = null;
        }
        recyclerView.setAdapter(c27300f);
        x3().f159898j.setLayoutManager(new LinearLayoutManager(getContext()));
        O3();
        Q3();
        w3();
        ((C27338x) H1()).Z().observe(D1(), new t(new Function1() { // from class: tQ.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CategoriesMainFragment.G3(this.f185744a, (Unit) obj);
            }
        }));
        ((C27338x) H1()).a0().observe(D1(), new t(new Function1() { // from class: tQ.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CategoriesMainFragment.H3(this.f185745a, (Uri) obj);
            }
        }));
        ((C27338x) H1()).Y().observe(D1(), new t(new Function1() { // from class: tQ.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CategoriesMainFragment.I3(this.f185746a, (Uri) obj);
            }
        }));
        ((C27338x) H1()).V().b(D1(), new t<>(new Function1() { // from class: tQ.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CategoriesMainFragment.J3(this.f185747a, (Unit) obj);
            }
        }));
        ((C27338x) H1()).W().b(D1(), new t<>(new Function1() { // from class: tQ.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CategoriesMainFragment.C3(this.f185748a, (Unit) obj);
            }
        }));
        ((C27338x) H1()).X().b(D1(), new t<>(new Function1() { // from class: tQ.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CategoriesMainFragment.D3(this.f185749a, (Unit) obj);
            }
        }));
        Q2(u0._381_utillity_payments_header);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w3() {
        LiveData<C8463c<UtilitiesCollection>> liveData = this.data;
        if (liveData != null) {
            liveData.removeObserver(this.dataObserver);
        }
        LiveData<C8463c<UtilitiesCollection>> liveDataI = AbstractC29090d.I((AbstractC29090d) H1(), false, new c(this), 1, null);
        this.data = liveDataI;
        if (liveDataI != null) {
            liveDataI.observe(D1(), this.dataObserver);
        }
    }

    @NotNull
    public C21429f x3() {
        return (C21429f) this.contentBinding.getValue(this, f132053C1[0]);
    }

    public final O y3() {
        return (O) this.searchAdapter.getValue();
    }

    public final void z3(boolean isLoadingInProgress, boolean isError) {
        DQ.i iVar = this.templatesAdapter;
        C27300F c27300f = null;
        if (iVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
            iVar = null;
        }
        List<b0> listH0 = iVar.h0();
        boolean z11 = true;
        boolean z12 = listH0 == null || listH0.isEmpty();
        C27300F c27300f2 = this.categoriesAdapter;
        if (c27300f2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoriesAdapter");
        } else {
            c27300f = c27300f2;
        }
        List<Category> listJ = c27300f.J();
        if (listJ != null && !listJ.isEmpty()) {
            z11 = false;
        }
        x3().f159902n.setVisibility((!z12 || isLoadingInProgress || isError) ? 8 : 0);
        x3().f159894f.setVisibility((!z12 || isLoadingInProgress || isError) ? 8 : 0);
        x3().f159903o.setVisibility(((z12 && isError) || (z12 && isLoadingInProgress)) ? 8 : 0);
        x3().f159892d.setVisibility((isError && z11 && z12) ? 0 : 8);
        x3().f159896h.setRefreshing(isLoadingInProgress);
    }
}