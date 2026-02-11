package com.fuib.android.spot.presentation.tab.services.households;

import CP.d;
import Ib.C8463c;
import N7.o0;
import N7.u0;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.core_ui.W;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.data.db.entities.services.Household;
import com.fuib.android.spot.data.util.v;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.util.A;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.common.widget.w;
import com.fuib.android.spot.presentation.tab.main.deposits.OpenItemComponent;
import com.fuib.android.spot.presentation.tab.services.households.HouseholdListFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kd.C21463w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import mQ.OpenItemPresentation;
import org.jetbrains.annotations.NotNull;
import wQ.c0;
import wQ.j0;

/* compiled from: HouseholdListFragment.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J'\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R.\u00107\u001a\u001a\u0012\u0014\u0012\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u000204\u0018\u000103\u0018\u000102\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R*\u0010;\u001a\u0018\u0012\u0014\u0012\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u000204\u0018\u000103\u0018\u000102088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/HouseholdListFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LwQ/c0;", "<init>", "()V", "", "x3", "t3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "i3", "", "position", "", "id", NetworkFieldNames.NAME, "j3", "(ILjava/lang/String;Ljava/lang/String;)V", "n3", "(Ljava/lang/String;Ljava/lang/String;)V", "", "isListEmpty", "o3", "(Z)V", "Lcom/fuib/android/spot/presentation/common/util/A;", "D", "Lcom/fuib/android/spot/presentation/common/util/A;", "p3", "()Lcom/fuib/android/spot/presentation/common/util/A;", "setColorProvider", "(Lcom/fuib/android/spot/presentation/common/util/A;)V", "colorProvider", "Lkd/w;", "E", "Lkotlin/properties/ReadOnlyProperty;", "q3", "()Lkd/w;", "contentBinding", "LwQ/j0;", "H", "LwQ/j0;", "adapter", "Landroidx/lifecycle/LiveData;", "LIb/c;", "", "Lcom/fuib/android/spot/data/db/entities/services/Household;", "L", "Landroidx/lifecycle/LiveData;", "households", "Landroidx/lifecycle/H;", "M", "Landroidx/lifecycle/H;", "householdObserver", "Q", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHouseholdListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HouseholdListFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/HouseholdListFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n76#2:172\n1#3:173\n*S KotlinDebug\n*F\n+ 1 HouseholdListFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/HouseholdListFragment\n*L\n28#1:172\n*E\n"})
/* loaded from: classes3.dex */
public final class HouseholdListFragment extends BackdropFragment<c0> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public A colorProvider;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public j0 adapter;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<List<Household>>> households;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132086V = {Reflection.property1(new PropertyReference1Impl(HouseholdListFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentHhListBinding;", 0))};

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21463w.class));

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<List<Household>>> householdObserver = new InterfaceC14434H() { // from class: wQ.V
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            HouseholdListFragment.r3(this.f191235a, (C8463c) obj);
        }
    };

    /* compiled from: HouseholdListFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/HouseholdListFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/households/HouseholdListFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/households/HouseholdListFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.households.HouseholdListFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HouseholdListFragment a() {
            return new HouseholdListFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: HouseholdListFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b extends AdaptedFunctionReference implements Function1<Household, Unit> {
        public b(Object obj) {
            super(1, obj, c0.class, "onHouseHoldClick", "onHouseHoldClick(Lcom/fuib/android/spot/data/db/entities/services/Household;Ljava/util/List;)V", 0);
        }

        public final void a(Household p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            c0.L((c0) this.receiver, p02, null, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Household household) {
            a(household);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit k3(final HouseholdListFragment householdListFragment, String str, final int i11, boolean z11) {
        if (z11) {
            LiveData<C8463c<List<Household>>> liveData = householdListFragment.households;
            if (liveData != null) {
                liveData.removeObserver(householdListFragment.householdObserver);
            }
            ((c0) householdListFragment.H1()).G(str).observe(householdListFragment.D1(), new InterfaceC14434H() { // from class: wQ.Z
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    HouseholdListFragment.l3(this.f191241a, i11, (C8463c) obj);
                }
            });
            j0 j0Var = householdListFragment.adapter;
            if (j0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                j0Var = null;
            }
            j0Var.P(i11);
        }
        return Unit.INSTANCE;
    }

    public static final void l3(final HouseholdListFragment householdListFragment, int i11, C8463c c8463c) {
        j0 j0Var;
        j0 j0Var2 = householdListFragment.adapter;
        if (j0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            j0Var2 = null;
        }
        j0Var2.d0(c8463c.d(), i11);
        if (c8463c.f()) {
            j0 j0Var3 = householdListFragment.adapter;
            if (j0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                j0Var = null;
            } else {
                j0Var = j0Var3;
            }
            d.b0(j0Var, i11, 400L, null, 4, null);
            new Handler().postDelayed(new Runnable() { // from class: wQ.a0
                @Override // java.lang.Runnable
                public final void run() {
                    HouseholdListFragment.m3(this.f191243a);
                }
            }, 400L);
        }
        if (c8463c.c()) {
            com.fuib.android.spot.presentation.common.fragment.a.q1(householdListFragment, c8463c.f22009b, null, false, null, null, 30, null);
        }
    }

    public static final void m3(HouseholdListFragment householdListFragment) {
        LiveData<C8463c<List<Household>>> liveData = householdListFragment.households;
        if (liveData != null) {
            liveData.observe(householdListFragment.D1(), householdListFragment.householdObserver);
        }
    }

    public static final void r3(final HouseholdListFragment householdListFragment, C8463c c8463c) {
        List list;
        if (c8463c != null) {
            householdListFragment.q3().f160236i.setRefreshing(c8463c.d());
            householdListFragment.q3().f160235h.setVisibility((!c8463c.d() || householdListFragment.q3().f160236i.o()) ? 4 : 0);
            if (c8463c.e()) {
                householdListFragment.q3().f160236i.setRefreshing(false);
            }
            j0 j0Var = null;
            if (c8463c.d() && (list = (List) c8463c.f22010c) != null) {
                if (list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    j0 j0Var2 = householdListFragment.adapter;
                    if (j0Var2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        j0Var2 = null;
                    }
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<com.fuib.android.spot.data.db.entities.services.Household>");
                    j0Var2.s0((ArrayList) list);
                    j0 j0Var3 = householdListFragment.adapter;
                    if (j0Var3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        j0Var3 = null;
                    }
                    d.R(j0Var3, null, 1, null);
                    j0 j0Var4 = householdListFragment.adapter;
                    if (j0Var4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        j0Var4 = null;
                    }
                    j0Var4.n();
                }
            }
            if (c8463c.f()) {
                List list2 = (List) c8463c.f22010c;
                if (list2 != null) {
                    j0 j0Var5 = householdListFragment.adapter;
                    if (j0Var5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        j0Var5 = null;
                    }
                    Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type java.util.ArrayList<com.fuib.android.spot.data.db.entities.services.Household>");
                    j0Var5.s0((ArrayList) list2);
                    j0 j0Var6 = householdListFragment.adapter;
                    if (j0Var6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        j0Var6 = null;
                    }
                    d.R(j0Var6, null, 1, null);
                    j0 j0Var7 = householdListFragment.adapter;
                    if (j0Var7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        j0Var = j0Var7;
                    }
                    j0Var.n();
                    householdListFragment.i3();
                }
                View view = householdListFragment.getView();
                if (view != null) {
                    view.post(new Runnable() { // from class: wQ.Y
                        @Override // java.lang.Runnable
                        public final void run() {
                            HouseholdListFragment.s3(this.f191240a);
                        }
                    });
                }
            }
            if (c8463c.c()) {
                com.fuib.android.spot.presentation.common.fragment.a.q1(householdListFragment, c8463c.f22009b, null, false, null, null, 30, null);
            }
        }
    }

    public static final void s3(HouseholdListFragment householdListFragment) {
        j0 j0Var = householdListFragment.adapter;
        if (j0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            j0Var = null;
        }
        householdListFragment.o3(j0Var.k0().isEmpty());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void t3() {
        LiveData<C8463c<List<Household>>> liveData = this.households;
        if (liveData != null) {
            liveData.removeObserver(this.householdObserver);
        }
        LiveData<C8463c<List<Household>>> liveDataI = ((c0) H1()).I();
        this.households = liveDataI;
        if (liveDataI != null) {
            liveDataI.observe(D1(), this.householdObserver);
        }
    }

    public static final Unit u3(HouseholdListFragment householdListFragment, String id2, String name) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        householdListFragment.n3(id2, name);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit v3(HouseholdListFragment householdListFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((c0) householdListFragment.H1()).J();
        return Unit.INSTANCE;
    }

    public static final Unit w3(HouseholdListFragment householdListFragment, int i11, String id2, String name) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        householdListFragment.j3(i11, id2, name);
        return Unit.INSTANCE;
    }

    private final void x3() {
        q3().f160236i.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: wQ.W
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void c() {
                HouseholdListFragment.y3(this.f191236a);
            }
        });
        q3().f160236i.setColorSchemeResources(W.colorPrimary);
        q3().f160236i.setProgressViewOffset(true, 0, getResources().getDimensionPixelOffset(o0.pull_to_refresh_padding_top_account_info));
    }

    public static final void y3(HouseholdListFragment householdListFragment) {
        householdListFragment.q3().f160236i.setRefreshing(true);
        householdListFragment.t3();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<c0> I1() {
        return c0.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i3() {
        String string;
        Object next;
        String string2;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("HOUSEHOLD_ID")) == null) {
            return;
        }
        Bundle arguments2 = getArguments();
        List listSplit$default = (arguments2 == null || (string2 = arguments2.getString("INVOICES_IDES")) == null) ? null : StringsKt.split$default((CharSequence) string2, new char[]{','}, false, 0, 6, (Object) null);
        j0 j0Var = this.adapter;
        if (j0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            j0Var = null;
        }
        Iterator<T> it = j0Var.k0().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((Household) next).getId(), string)) {
                    break;
                }
            }
        }
        Household household = (Household) next;
        if (household != null) {
            ((c0) H1()).K(household, listSplit$default != null ? CollectionsKt.toList(listSplit$default) : null);
        }
        setArguments(null);
    }

    public final void j3(final int position, final String id2, String name) {
        C15987s.o(C15987s.f131562a, getActivity(), Integer.valueOf(u0._198_hh_delete_title), null, null, getResources().getString(u0._201_hh_delete_body, name), 0, 0, false, new Function1() { // from class: wQ.X
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HouseholdListFragment.k3(this.f191237a, id2, position, ((Boolean) obj).booleanValue());
            }
        }, 236, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n3(String id2, String name) {
        ((c0) H1()).H(id2, name);
    }

    public final void o3(boolean isListEmpty) {
        q3().f160230c.setVisibility(v.k(Boolean.valueOf(isListEmpty), 0, 1, null));
        q3().f160234g.setVisibility(v.k(Boolean.valueOf(!isListEmpty), 0, 1, null));
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        A aP3 = p3();
        RecyclerView hhList = q3().f160231d;
        Intrinsics.checkNotNullExpressionValue(hhList, "hhList");
        this.adapter = new j0(resources, aP3, hhList, new b(H1()), new Function3() { // from class: wQ.S
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HouseholdListFragment.w3(this.f191232a, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
            }
        }, new Function2() { // from class: wQ.T
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HouseholdListFragment.u3(this.f191233a, (String) obj, (String) obj2);
            }
        });
        q3().f160231d.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView = q3().f160231d;
        j0 j0Var = this.adapter;
        if (j0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            j0Var = null;
        }
        recyclerView.setAdapter(j0Var);
        q3().f160236i.setRefreshing(true);
        OpenItemComponent addAddressComponent = q3().f160229b;
        Intrinsics.checkNotNullExpressionValue(addAddressComponent, "addAddressComponent");
        w.e(addAddressComponent);
        OpenItemComponent openItemComponent = q3().f160229b;
        String string = getResources().getString(u0._155_hh_new_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getResources().getString(u0._154_hh_list_add_address_subtitle);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getResources().getString(u0._231_hh_add_template_to_hh_alert_btn_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        openItemComponent.G(new OpenItemPresentation(string, string2, string3, new Function1() { // from class: wQ.U
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HouseholdListFragment.v3(this.f191234a, (View) obj);
            }
        }));
        t3();
        x3();
        Q2(u0._149_hh_list_pay_for_address);
    }

    @NotNull
    public final A p3() {
        A a11 = this.colorProvider;
        if (a11 != null) {
            return a11;
        }
        Intrinsics.throwUninitializedPropertyAccessException("colorProvider");
        return null;
    }

    @NotNull
    public C21463w q3() {
        return (C21463w) this.contentBinding.getValue(this, f132086V[0]);
    }
}