package com.fuib.android.spot.presentation.tab.services.households.link;

import AQ.r;
import Ib.C8463c;
import LQ.K;
import LQ.O;
import N7.u0;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ProgressBar;
import androidx.appcompat.app.DialogInterfaceC14221a;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.data.util.t;
import com.fuib.android.spot.data.util.v;
import com.fuib.android.spot.data.util.w;
import com.fuib.android.spot.iban_payment.FeatureIbanPayment;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.tab.services.households.link.LinkUtilityCategoryFragment;
import com.fuib.android.spot.presentation.tab.services.utility_services.send_photo.UtilityServicesPhotoTakenFragment;
import com.huawei.hms.actions.SearchIntents;
import com.huawei.hms.push.constant.RemoteMessageConst;
import g.AbstractC18455c;
import g.InterfaceC18453a;
import java.util.List;
import kd.C21459u;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import tQ.C27300F;
import tQ.Category;
import vQ.C28452m;
import wQ.C29091e;
import wQ.UtilitiesCollection;
import wb.b0;
import zP.C31378o;
import zP.FormDescriptor;

/* compiled from: LinkUtilityCategoryFragment.kt */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J3\u0010\u001d\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0018\u00010\u0017R\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J!\u0010)\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\u0004R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R(\u0010B\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010?\u0018\u00010>\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR*\u0010F\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0C\u0018\u00010>0=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010AR\u001b\u0010L\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\"\u0010U\u001a\u0010\u0012\f\u0012\n R*\u0004\u0018\u00010Q0Q0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\"\u0010W\u001a\u0010\u0012\f\u0012\n R*\u0004\u0018\u00010\r0\r0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TR\u001b\u0010]\u001a\u00020X8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R$\u0010a\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010?\u0018\u00010>0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006d"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityCategoryFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LAQ/r;", "<init>", "()V", "", "J3", "s3", "H3", "Lwb/b0;", NetworkFieldNames.TEMPLATE, "w3", "(Lwb/b0;)V", "", "templateId", "y3", "(Ljava/lang/String;)V", "", "needToShow", "O3", "(Z)V", "isSearchState", "G3", "LvQ/m$c;", "LvQ/m;", "observer", SearchIntents.EXTRA_QUERY, "", "offset", "v3", "(LvQ/m$c;Ljava/lang/String;Ljava/lang/Long;)V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment$a;", "x2", "()Lcom/fuib/android/spot/presentation/common/form/BackdropFragment$a;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "M1", "O1", "LtQ/F;", "D", "LtQ/F;", "categoriesAdapter", "LDQ/i;", "E", "LDQ/i;", "templatesAdapter", "Landroidx/recyclerview/widget/LinearLayoutManager;", "H", "Landroidx/recyclerview/widget/LinearLayoutManager;", "rvLayoutManager", "Landroidx/appcompat/app/a;", "L", "Landroidx/appcompat/app/a;", "alertDialog", "Landroidx/lifecycle/LiveData;", "LIb/c;", "LwQ/s0;", "M", "Landroidx/lifecycle/LiveData;", RemoteMessageConst.DATA, "", "LLQ/K;", "Q", "servicesData", "LLQ/O;", "V", "Lkotlin/Lazy;", "u3", "()LLQ/O;", "searchAdapter", "W", "LvQ/m;", "searchDelegate", "Lg/c;", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "X", "Lg/c;", "takePhoto", "Y", "requestPermission", "Lkd/u;", "Z", "Lkotlin/properties/ReadOnlyProperty;", "t3", "()Lkd/u;", "contentBinding", "Landroidx/lifecycle/H;", "B1", "Landroidx/lifecycle/H;", "dataObserver", "C1", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkUtilityCategoryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkUtilityCategoryFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityCategoryFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,270:1\n76#2:271\n1#3:272\n257#4,2:273\n257#4,2:275\n*S KotlinDebug\n*F\n+ 1 LinkUtilityCategoryFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityCategoryFragment\n*L\n76#1:271\n239#1:273,2\n240#1:275,2\n*E\n"})
/* loaded from: classes3.dex */
public final class LinkUtilityCategoryFragment extends BackdropFragment<r> {

    /* renamed from: B1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<UtilitiesCollection>> dataObserver;

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public C27300F categoriesAdapter;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public DQ.i templatesAdapter;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public LinearLayoutManager rvLayoutManager;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public DialogInterfaceC14221a alertDialog;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<UtilitiesCollection>> data;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<List<K>>> servicesData;

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Lazy searchAdapter = LazyKt.lazy(new Function0() { // from class: AQ.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LinkUtilityCategoryFragment.E3(this.f999a);
        }
    });

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    public C28452m searchDelegate;

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractC18455c<Uri> takePhoto;

    /* renamed from: Y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractC18455c<String> requestPermission;

    /* renamed from: Z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding;

    /* renamed from: D1, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132124D1 = {Reflection.property1(new PropertyReference1Impl(LinkUtilityCategoryFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentHhLinkUtilityBinding;", 0))};

    /* renamed from: C1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: LinkUtilityCategoryFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityCategoryFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityCategoryFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityCategoryFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.households.link.LinkUtilityCategoryFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LinkUtilityCategoryFragment a() {
            return new LinkUtilityCategoryFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: LinkUtilityCategoryFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Category, Unit> {
        public b(Object obj) {
            super(1, obj, r.class, "onCategoryClick", "onCategoryClick(Lcom/fuib/android/spot/presentation/tab/services/Category;)V", 0);
        }

        public final void a(Category p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((r) this.receiver).b0(p02);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Category category) {
            a(category);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: LinkUtilityCategoryFragment.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\t\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"com/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityCategoryFragment$c", "LvQ/m$b;", "Landroidx/appcompat/widget/SearchView;", "a", "Landroidx/appcompat/widget/SearchView;", "c", "()Landroidx/appcompat/widget/SearchView;", "searchView", "Landroidx/recyclerview/widget/RecyclerView;", "b", "Landroidx/recyclerview/widget/RecyclerView;", "()Landroidx/recyclerview/widget/RecyclerView;", "rvSearchResults", "Landroid/widget/ProgressBar;", "Landroid/widget/ProgressBar;", "()Landroid/widget/ProgressBar;", "bottomProgress", "d", "centralProgress", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements C28452m.b {

        /* renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final SearchView searchView;

        /* renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final RecyclerView rvSearchResults;

        /* renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final ProgressBar bottomProgress;

        /* renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final ProgressBar centralProgress;

        public c(LinkUtilityCategoryFragment linkUtilityCategoryFragment) {
            SearchView searchView = linkUtilityCategoryFragment.t3().f160198o;
            Intrinsics.checkNotNullExpressionValue(searchView, "searchView");
            this.searchView = searchView;
            RecyclerView rvSearchResults = linkUtilityCategoryFragment.t3().f160194k;
            Intrinsics.checkNotNullExpressionValue(rvSearchResults, "rvSearchResults");
            this.rvSearchResults = rvSearchResults;
            ContentLoadingProgressBar bottomUtilityProgress = linkUtilityCategoryFragment.t3().f160186c;
            Intrinsics.checkNotNullExpressionValue(bottomUtilityProgress, "bottomUtilityProgress");
            this.bottomProgress = bottomUtilityProgress;
            ProgressBar centralUtilityProgress = linkUtilityCategoryFragment.t3().f160187d;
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

    /* compiled from: LinkUtilityCategoryFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {
        public d(Object obj) {
            super(0, obj, r.class, "onPayByRequisites", "onPayByRequisites()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((r) this.receiver).c0();
        }
    }

    /* compiled from: LinkUtilityCategoryFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {
        public e(Object obj) {
            super(0, obj, r.class, "requestCameraPermission", "requestCameraPermission()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((r) this.receiver).i0();
        }
    }

    /* compiled from: LinkUtilityCategoryFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        public f(Object obj) {
            super(0, obj, LinkUtilityCategoryFragment.class, "hideAnyKeyboard", "hideAnyKeyboard()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((LinkUtilityCategoryFragment) this.receiver).h1();
        }
    }

    /* compiled from: LinkUtilityCategoryFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function3<C28452m.c, String, Long, Unit> {
        public g(Object obj) {
            super(3, obj, LinkUtilityCategoryFragment.class, "loadUtilityServices", "loadUtilityServices(Lcom/fuib/android/spot/presentation/tab/services/global_search/UtilityGlobalSearchDelegate$ServicesObserver;Ljava/lang/String;Ljava/lang/Long;)V", 0);
        }

        public final void a(C28452m.c cVar, String str, Long l11) {
            ((LinkUtilityCategoryFragment) this.receiver).v3(cVar, str, l11);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C28452m.c cVar, String str, Long l11) {
            a(cVar, str, l11);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: LinkUtilityCategoryFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        public h(Object obj) {
            super(0, obj, r.class, "onSearchResultEmpty", "onSearchResultEmpty()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((r) this.receiver).d0();
        }
    }

    /* compiled from: LinkUtilityCategoryFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class i implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132141a;

        public i(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132141a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132141a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC14434H) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.f132141a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* compiled from: LinkUtilityCategoryFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function1<b0, Unit> {
        public j(Object obj) {
            super(1, obj, LinkUtilityCategoryFragment.class, "onTemplateClick", "onTemplateClick(Lcom/fuib/android/spot/core/product/payment/utility/UtilityTemplatePresentation;)V", 0);
        }

        public final void a(b0 p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((LinkUtilityCategoryFragment) this.receiver).w3(p02);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b0 b0Var) {
            a(b0Var);
            return Unit.INSTANCE;
        }
    }

    public LinkUtilityCategoryFragment() {
        AbstractC18455c<Uri> abstractC18455cRegisterForActivityResult = registerForActivityResult(new h.j(), new InterfaceC18453a() { // from class: AQ.h
            @Override // g.InterfaceC18453a
            public final void a(Object obj) {
                LinkUtilityCategoryFragment.P3(this.f1000a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC18455cRegisterForActivityResult, "registerForActivityResult(...)");
        this.takePhoto = abstractC18455cRegisterForActivityResult;
        AbstractC18455c<String> abstractC18455cRegisterForActivityResult2 = registerForActivityResult(new h.g(), new InterfaceC18453a() { // from class: AQ.i
            @Override // g.InterfaceC18453a
            public final void a(Object obj) {
                LinkUtilityCategoryFragment.D3(this.f1001a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC18455cRegisterForActivityResult2, "registerForActivityResult(...)");
        this.requestPermission = abstractC18455cRegisterForActivityResult2;
        this.contentBinding = l2(Reflection.getOrCreateKotlinClass(C21459u.class));
        this.dataObserver = new InterfaceC14434H() { // from class: AQ.j
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                LinkUtilityCategoryFragment.r3(this.f1002a, (C8463c) obj);
            }
        };
    }

    public static final Unit A3() {
        return Unit.INSTANCE;
    }

    public static final void B3(LinkUtilityCategoryFragment linkUtilityCategoryFragment, String str, View view) {
        linkUtilityCategoryFragment.y3(str);
    }

    public static final Unit C3(LinkUtilityCategoryFragment linkUtilityCategoryFragment, boolean z11) {
        linkUtilityCategoryFragment.G3(z11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void D3(LinkUtilityCategoryFragment linkUtilityCategoryFragment, Boolean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            ((r) linkUtilityCategoryFragment.H1()).j0();
        } else {
            if (linkUtilityCategoryFragment.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                return;
            }
            linkUtilityCategoryFragment.b1().i(FormDescriptor.UTILITY_PAYMENT_SERVICES_CAMERA_PERMISSION_RATIONALE);
        }
    }

    public static final O E3(final LinkUtilityCategoryFragment linkUtilityCategoryFragment) {
        return new O(new Function1() { // from class: AQ.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinkUtilityCategoryFragment.F3(this.f992a, (K) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit F3(LinkUtilityCategoryFragment linkUtilityCategoryFragment, K utilityService) {
        Intrinsics.checkNotNullParameter(utilityService, "utilityService");
        ((r) linkUtilityCategoryFragment.H1()).e0(utilityService);
        return Unit.INSTANCE;
    }

    private final void G3(boolean isSearchState) {
        Group groupSearchResults = t3().f160189f;
        Intrinsics.checkNotNullExpressionValue(groupSearchResults, "groupSearchResults");
        groupSearchResults.setVisibility(isSearchState ? 0 : 8);
        NestedScrollView scrollContainer = t3().f160197n;
        Intrinsics.checkNotNullExpressionValue(scrollContainer, "scrollContainer");
        scrollContainer.setVisibility(isSearchState ? 8 : 0);
    }

    private final void H3() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.rvLayoutManager = new LinearLayoutManager(context);
        RecyclerView recyclerView = t3().f160196m;
        LinearLayoutManager linearLayoutManager = this.rvLayoutManager;
        DQ.i iVar = null;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvLayoutManager");
            linearLayoutManager = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        j jVar = new j(this);
        RecyclerView rvTemplates = t3().f160196m;
        Intrinsics.checkNotNullExpressionValue(rvTemplates, "rvTemplates");
        this.templatesAdapter = new DQ.i(context, rvTemplates, false, jVar, new Function2() { // from class: AQ.o
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LinkUtilityCategoryFragment.I3((String) obj, (String) obj2);
            }
        });
        RecyclerView recyclerView2 = t3().f160196m;
        androidx.recyclerview.widget.i iVar2 = new androidx.recyclerview.widget.i();
        iVar2.R(false);
        recyclerView2.setItemAnimator(iVar2);
        RecyclerView recyclerView3 = t3().f160196m;
        DQ.i iVar3 = this.templatesAdapter;
        if (iVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
        } else {
            iVar = iVar3;
        }
        recyclerView3.setAdapter(iVar);
    }

    public static final Unit I3(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit K3(LinkUtilityCategoryFragment linkUtilityCategoryFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (w.b(linkUtilityCategoryFragment, "android.permission.CAMERA")) {
            ((r) linkUtilityCategoryFragment.H1()).j0();
        } else if (linkUtilityCategoryFragment.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
            linkUtilityCategoryFragment.b1().i(FormDescriptor.UTILITY_PAYMENT_SERVICES_CAMERA_PERMISSION_RATIONALE);
        } else {
            linkUtilityCategoryFragment.requestPermission.a("android.permission.CAMERA");
        }
        return Unit.INSTANCE;
    }

    public static final Unit L3(LinkUtilityCategoryFragment linkUtilityCategoryFragment, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        linkUtilityCategoryFragment.takePhoto.a(it);
        return Unit.INSTANCE;
    }

    public static final Unit M3(LinkUtilityCategoryFragment linkUtilityCategoryFragment, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C31378o c31378oB1 = linkUtilityCategoryFragment.b1();
        FormDescriptor formDescriptor = FormDescriptor.UTILITY_PAYMENT_SERVICES_PHOTO_TAKEN;
        UtilityServicesPhotoTakenFragment.Companion companion = UtilityServicesPhotoTakenFragment.INSTANCE;
        String simpleName = LinkUtilityCategoryFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        C28452m c28452m = linkUtilityCategoryFragment.searchDelegate;
        if (c28452m == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchDelegate");
            c28452m = null;
        }
        c31378oB1.j(formDescriptor, companion.a(it, simpleName, c28452m.y()));
        return Unit.INSTANCE;
    }

    public static final Unit N3(LinkUtilityCategoryFragment linkUtilityCategoryFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        linkUtilityCategoryFragment.b1().f(new FeatureIbanPayment.Input.Default(null, null, null, 7, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void P3(LinkUtilityCategoryFragment linkUtilityCategoryFragment, Boolean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            ((r) linkUtilityCategoryFragment.H1()).h0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void r3(LinkUtilityCategoryFragment linkUtilityCategoryFragment, C8463c c8463c) {
        if (c8463c != null) {
            DQ.i iVar = null;
            if (c8463c.d()) {
                UtilitiesCollection utilitiesCollection = (UtilitiesCollection) c8463c.f22010c;
                if (utilitiesCollection != null ? utilitiesCollection.c() : false) {
                    UtilitiesCollection utilitiesCollection2 = (UtilitiesCollection) c8463c.f22010c;
                    if (utilitiesCollection2 != null) {
                        C27300F c27300f = linkUtilityCategoryFragment.categoriesAdapter;
                        if (c27300f == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("categoriesAdapter");
                            c27300f = null;
                        }
                        c27300f.M(C29091e.b(utilitiesCollection2.a()));
                        DQ.i iVar2 = linkUtilityCategoryFragment.templatesAdapter;
                        if (iVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
                        } else {
                            iVar = iVar2;
                        }
                        iVar.r0(C29091e.a(utilitiesCollection2.b()));
                        return;
                    }
                    return;
                }
            }
            if (!c8463c.f()) {
                if (c8463c.c()) {
                    linkUtilityCategoryFragment.s1(c8463c.f22009b);
                    return;
                }
                return;
            }
            UtilitiesCollection utilitiesCollection3 = (UtilitiesCollection) c8463c.f22010c;
            if (utilitiesCollection3 != null) {
                C27300F c27300f2 = linkUtilityCategoryFragment.categoriesAdapter;
                if (c27300f2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoriesAdapter");
                    c27300f2 = null;
                }
                c27300f2.M(C29091e.b(utilitiesCollection3.a()));
                List<b0> listA = C29091e.a(utilitiesCollection3.b());
                DQ.i iVar3 = linkUtilityCategoryFragment.templatesAdapter;
                if (iVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
                } else {
                    iVar = iVar3;
                }
                iVar.r0(listA);
                linkUtilityCategoryFragment.O3(listA.isEmpty());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void s3() {
        LiveData<C8463c<UtilitiesCollection>> liveData = this.data;
        if (liveData != null) {
            liveData.removeObserver(this.dataObserver);
        }
        LiveData<C8463c<UtilitiesCollection>> liveDataH = ((r) H1()).H(true, new b(H1()));
        this.data = liveDataH;
        if (liveDataH != null) {
            liveDataH.observe(D1(), this.dataObserver);
        }
    }

    private final O u3() {
        return (O) this.searchAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void v3(C28452m.c observer, String query, Long offset) {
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
        LiveData<C8463c<List<K>>> liveDataU = ((r) H1()).U(offset, query);
        this.servicesData = liveDataU;
        if (liveDataU == null) {
            Intrinsics.throwUninitializedPropertyAccessException("servicesData");
        } else {
            liveData2 = liveDataU;
        }
        liveData2.observe(D1(), observer);
    }

    public static final Unit x3(LinkUtilityCategoryFragment linkUtilityCategoryFragment, b0 b0Var, boolean z11) {
        if (z11) {
            linkUtilityCategoryFragment.y3(b0Var.getId());
            DialogInterfaceC14221a dialogInterfaceC14221a = linkUtilityCategoryFragment.alertDialog;
            if (dialogInterfaceC14221a != null) {
                dialogInterfaceC14221a.dismiss();
            }
        } else {
            DialogInterfaceC14221a dialogInterfaceC14221a2 = linkUtilityCategoryFragment.alertDialog;
            if (dialogInterfaceC14221a2 != null) {
                dialogInterfaceC14221a2.dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit z3(final LinkUtilityCategoryFragment linkUtilityCategoryFragment, final String str, C8463c c8463c) {
        if (c8463c != null) {
            DQ.i iVar = null;
            if (c8463c.d()) {
                DQ.i iVar2 = linkUtilityCategoryFragment.templatesAdapter;
                if (iVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
                } else {
                    iVar = iVar2;
                }
                iVar.p0(str);
            } else if (c8463c.f()) {
                DQ.i iVar3 = linkUtilityCategoryFragment.templatesAdapter;
                if (iVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
                } else {
                    iVar = iVar3;
                }
                iVar.q0(str, new Function0() { // from class: AQ.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LinkUtilityCategoryFragment.A3();
                    }
                });
            } else if (c8463c.c()) {
                String string = linkUtilityCategoryFragment.getString(u0._242_hh_delete_error_subtitle);
                String string2 = linkUtilityCategoryFragment.getString(u0._243_hh_delete_error_retry_btn);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                linkUtilityCategoryFragment.t1(string, string2, new View.OnClickListener() { // from class: AQ.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LinkUtilityCategoryFragment.B3(this.f997a, str, view);
                    }
                });
                DQ.i iVar4 = linkUtilityCategoryFragment.templatesAdapter;
                if (iVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("templatesAdapter");
                } else {
                    iVar = iVar4;
                }
                iVar.o0(str);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<r> I1() {
        return r.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J3() {
        ((r) H1()).Z().observe(D1(), new t(new Function1() { // from class: AQ.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinkUtilityCategoryFragment.K3(this.f1003a, (Unit) obj);
            }
        }));
        ((r) H1()).a0().observe(D1(), new t(new Function1() { // from class: AQ.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinkUtilityCategoryFragment.L3(this.f1004a, (Uri) obj);
            }
        }));
        ((r) H1()).Y().observe(D1(), new t(new Function1() { // from class: AQ.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinkUtilityCategoryFragment.M3(this.f1005a, (Uri) obj);
            }
        }));
        ((r) H1()).X().b(D1(), new t<>(new Function1() { // from class: AQ.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinkUtilityCategoryFragment.N3(this.f1006a, (Unit) obj);
            }
        }));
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

    public final void O3(boolean needToShow) {
        t3().f160188e.setVisibility(v.j(Boolean.valueOf(needToShow), 8));
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.searchDelegate = new C28452m(new c(this), u3(), new Function1() { // from class: AQ.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinkUtilityCategoryFragment.C3(this.f991a, ((Boolean) obj).booleanValue());
            }
        }, new d(H1()), new e(H1()), new f(this), new g(this), new h(H1()));
        this.categoriesAdapter = new C27300F();
        RecyclerView recyclerView = t3().f160195l;
        C27300F c27300f = this.categoriesAdapter;
        if (c27300f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoriesAdapter");
            c27300f = null;
        }
        recyclerView.setAdapter(c27300f);
        t3().f160195l.setLayoutManager(new LinearLayoutManager(getContext()));
        H3();
        s3();
        String string = getString(u0._228_hh_add_service_to_hh_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
        view.setAlpha(0.0f);
        view.animate().alpha(1.0f).setDuration(200L).setStartDelay(50L).setInterpolator(new DecelerateInterpolator()).start();
        J3();
    }

    @NotNull
    public C21459u t3() {
        return (C21459u) this.contentBinding.getValue(this, f132124D1[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w3(final b0 template) {
        DialogInterfaceC14221a dialogInterfaceC14221a = this.alertDialog;
        if (dialogInterfaceC14221a != null) {
            dialogInterfaceC14221a.dismiss();
        }
        String string = getString(u0._230_hh_add_template_to_hh_alert_subtitle, template.getName(), ((r) H1()).W());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.alertDialog = C15987s.K(C15987s.f131562a, getActivity(), string, 0, 0, false, new Function1() { // from class: AQ.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinkUtilityCategoryFragment.x3(this.f993a, template, ((Boolean) obj).booleanValue());
            }
        }, 28, null);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    @NotNull
    public BackdropFragment.a x2() {
        return BackdropFragment.a.GRAY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y3(final String templateId) {
        ((r) H1()).f0(templateId).observe(getViewLifecycleOwner(), new i(new Function1() { // from class: AQ.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinkUtilityCategoryFragment.z3(this.f995a, templateId, (C8463c) obj);
            }
        }));
    }
}