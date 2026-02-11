package com.fuib.android.spot.presentation.tab.services.households;

import Ib.C8463c;
import N7.u0;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.core_ui.W;
import com.fuib.android.spot.data.db.entities.services.Household;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.util.A;
import com.fuib.android.spot.presentation.tab.services.households.HouseHoldsSaveUtilityFragment;
import com.fuib.android.spot.uikit.household.textInput.TextInput;
import hY.InterfaceC19442d;
import java.util.List;
import kd.C21465x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import wQ.C29093g;
import wQ.P;
import wQ.f0;
import wQ.l0;

/* compiled from: HouseHoldsSaveUtilityFragment.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u0017\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010\nR\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R.\u00104\u001a\u001a\u0012\u0014\u0012\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u000201\u0018\u000100\u0018\u00010/\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010>\u001a\u0002098VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R*\u0010B\u001a\u0018\u0012\u0014\u0012\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u000201\u0018\u000100\u0018\u00010/0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/HouseHoldsSaveUtilityFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LwQ/P;", "<init>", "()V", "", "r3", "", "enabled", "o3", "(Z)V", "toCollapse", "p3", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment$a;", "x2", "()Lcom/fuib/android/spot/presentation/common/form/BackdropFragment$a;", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Y0", "()Z", "G1", "()Landroid/view/View;", "M1", "O1", "", "state", "m1", "(I)V", "j3", "k3", "q3", "Lcom/fuib/android/spot/presentation/common/util/A;", "D", "Lcom/fuib/android/spot/presentation/common/util/A;", "g3", "()Lcom/fuib/android/spot/presentation/common/util/A;", "setColorProvider", "(Lcom/fuib/android/spot/presentation/common/util/A;)V", "colorProvider", "Landroidx/lifecycle/LiveData;", "LIb/c;", "", "Lcom/fuib/android/spot/data/db/entities/services/Household;", "E", "Landroidx/lifecycle/LiveData;", "households", "LwQ/l0;", "H", "LwQ/l0;", "adapter", "Lkd/x;", "L", "Lkotlin/properties/ReadOnlyProperty;", "h3", "()Lkd/x;", "contentBinding", "Landroidx/lifecycle/H;", "M", "Landroidx/lifecycle/H;", "householdObserver", "Q", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHouseHoldsSaveUtilityFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HouseHoldsSaveUtilityFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/HouseHoldsSaveUtilityFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n76#2:180\n1#3:181\n*S KotlinDebug\n*F\n+ 1 HouseHoldsSaveUtilityFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/HouseHoldsSaveUtilityFragment\n*L\n23#1:180\n*E\n"})
/* loaded from: classes3.dex */
public final class HouseHoldsSaveUtilityFragment extends BackdropFragment<P> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public A colorProvider;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<List<Household>>> households;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public l0 adapter;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21465x.class));

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<List<Household>>> householdObserver = new InterfaceC14434H() { // from class: wQ.I
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            HouseHoldsSaveUtilityFragment.i3(this.f191206a, (C8463c) obj);
        }
    };

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132079V = {Reflection.property1(new PropertyReference1Impl(HouseHoldsSaveUtilityFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentHhSaveUtilityBinding;", 0))};

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: HouseHoldsSaveUtilityFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/HouseHoldsSaveUtilityFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/households/HouseHoldsSaveUtilityFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/households/HouseHoldsSaveUtilityFragment;", "", "TAG", "Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.households.HouseHoldsSaveUtilityFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HouseHoldsSaveUtilityFragment a() {
            return new HouseHoldsSaveUtilityFragment();
        }

        public Companion() {
        }
    }

    public static final void i3(HouseHoldsSaveUtilityFragment houseHoldsSaveUtilityFragment, C8463c c8463c) {
        List list;
        List list2;
        if (c8463c != null) {
            houseHoldsSaveUtilityFragment.h3().f160247f.setRefreshing(c8463c.d());
            if (c8463c.e()) {
                houseHoldsSaveUtilityFragment.h3().f160247f.setRefreshing(false);
            }
            l0 l0Var = null;
            if (c8463c.d() && (list2 = (List) c8463c.f22010c) != null) {
                if (list2.isEmpty()) {
                    list2 = null;
                }
                if (list2 != null) {
                    l0 l0Var2 = houseHoldsSaveUtilityFragment.adapter;
                    if (l0Var2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        l0Var2 = null;
                    }
                    l0Var2.X(f0.b(list2));
                    l0 l0Var3 = houseHoldsSaveUtilityFragment.adapter;
                    if (l0Var3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        l0Var3 = null;
                    }
                    l0Var3.n();
                }
            }
            if (c8463c.f() && (list = (List) c8463c.f22010c) != null) {
                l0 l0Var4 = houseHoldsSaveUtilityFragment.adapter;
                if (l0Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    l0Var4 = null;
                }
                l0Var4.X(f0.b(list));
                l0 l0Var5 = houseHoldsSaveUtilityFragment.adapter;
                if (l0Var5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    l0Var = l0Var5;
                }
                l0Var.n();
            }
            if (c8463c.c()) {
                com.fuib.android.spot.presentation.common.fragment.a.q1(houseHoldsSaveUtilityFragment, c8463c.f22009b, null, false, null, null, 30, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l3(HouseHoldsSaveUtilityFragment houseHoldsSaveUtilityFragment, C8463c c8463c) {
        if (c8463c == null) {
            return;
        }
        if (c8463c.e()) {
            houseHoldsSaveUtilityFragment.o3(true);
            houseHoldsSaveUtilityFragment.q3(false);
        }
        if (c8463c.c()) {
            com.fuib.android.spot.presentation.common.fragment.a.q1(houseHoldsSaveUtilityFragment, c8463c.f22009b, null, false, null, null, 30, null);
        }
        if (c8463c.f()) {
            P p11 = (P) houseHoldsSaveUtilityFragment.H1();
            l0 l0Var = houseHoldsSaveUtilityFragment.adapter;
            if (l0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                l0Var = null;
            }
            p11.L(l0Var.getSelectedId() != null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit m3(HouseHoldsSaveUtilityFragment houseHoldsSaveUtilityFragment) {
        ((P) houseHoldsSaveUtilityFragment.H1()).K();
        return Unit.INSTANCE;
    }

    public static final void n3(HouseHoldsSaveUtilityFragment houseHoldsSaveUtilityFragment, View view) {
        houseHoldsSaveUtilityFragment.k3();
    }

    private final void o3(boolean enabled) {
        h3().f160248g.setVisibility(enabled ? 4 : 0);
        h3().f160244c.setEnabled(enabled);
        h3().f160246e.setVisibility(enabled ? 0 : 4);
    }

    private final void p3(boolean toCollapse) {
        if (toCollapse) {
            h3().f160246e.Q0();
        } else {
            h3().f160246e.S0();
        }
    }

    private final void r3() {
        TextInput textInput = h3().f160244c;
        String string = getString(u0._253_hh_new_service_name);
        Bundle arguments = getArguments();
        InterfaceC19442d.a.c(textInput, arguments != null ? arguments.getString(a.INSTANCE.a()) : null, string, null, 4, null);
        h3().f160244c.setRequestKeyboard(new Function2() { // from class: wQ.K
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HouseHoldsSaveUtilityFragment.t3(this.f191208a, ((Boolean) obj).booleanValue(), (EditText) obj2);
            }
        });
        h3().f160244c.a(new Function1() { // from class: wQ.L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HouseHoldsSaveUtilityFragment.s3(this.f191209a, ((Boolean) obj).booleanValue());
            }
        });
        C29093g c29093g = new C29093g();
        TextInput inputName = h3().f160244c;
        Intrinsics.checkNotNullExpressionValue(inputName, "inputName");
        c29093g.c(inputName);
    }

    public static final Unit s3(HouseHoldsSaveUtilityFragment houseHoldsSaveUtilityFragment, boolean z11) {
        if (z11) {
            InterfaceC19442d.a.a(houseHoldsSaveUtilityFragment.h3().f160244c, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit t3(final HouseHoldsSaveUtilityFragment houseHoldsSaveUtilityFragment, boolean z11, final EditText inputName) {
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        inputName.postDelayed(new Runnable() { // from class: wQ.M
            @Override // java.lang.Runnable
            public final void run() {
                HouseHoldsSaveUtilityFragment.u3(this.f191210a, inputName);
            }
        }, 200L);
        return Unit.INSTANCE;
    }

    public static final void u3(HouseHoldsSaveUtilityFragment houseHoldsSaveUtilityFragment, EditText editText) {
        houseHoldsSaveUtilityFragment.x1(editText);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public View G1() {
        return h3().f160246e.getViewForKeyboard();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<P> I1() {
        return P.class;
    }

    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        super.M1();
        V0();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        n1();
        super.O1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a
    /* renamed from: Y0 */
    public boolean getIsStayOnForm() {
        ((P) H1()).f();
        return true;
    }

    @NotNull
    public final A g3() {
        A a11 = this.colorProvider;
        if (a11 != null) {
            return a11;
        }
        Intrinsics.throwUninitializedPropertyAccessException("colorProvider");
        return null;
    }

    @NotNull
    public C21465x h3() {
        return (C21465x) this.contentBinding.getValue(this, f132079V[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j3() {
        LiveData<C8463c<List<Household>>> liveData = this.households;
        if (liveData != null) {
            liveData.removeObserver(this.householdObserver);
        }
        LiveData<C8463c<List<Household>>> liveDataF = ((P) H1()).F();
        this.households = liveDataF;
        if (liveDataF != null) {
            liveDataF.observe(D1(), this.householdObserver);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k3() {
        h3().f160244c.clearFocus();
        l0 l0Var = null;
        InterfaceC19442d.a.a(h3().f160244c, null, 1, null);
        if (!((P) H1()).P(h3().f160244c.getText())) {
            h3().f160244c.setError(getString(u0._195_hh_new_name_length_error));
            return;
        }
        o3(false);
        q3(true);
        P p11 = (P) H1();
        l0 l0Var2 = this.adapter;
        if (l0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            l0Var = l0Var2;
        }
        p11.M(l0Var.getSelectedId()).observe(D1(), new InterfaceC14434H() { // from class: wQ.J
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                HouseHoldsSaveUtilityFragment.l3(this.f191207a, (C8463c) obj);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public void m1(int state) {
        if (state == 1) {
            p3(true);
        } else {
            p3(false);
        }
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        String string = getString(u0.save_template_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
        h3().f160247f.setEnabled(false);
        h3().f160247f.setColorSchemeResources(W.colorPrimary);
        h3().f160246e.setProceedEnabled(true);
        h3().f160246e.setText(u0._3679_hh_pay_add_address_save_button);
        r3();
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        A aG3 = g3();
        RecyclerView hhList = h3().f160243b;
        Intrinsics.checkNotNullExpressionValue(hhList, "hhList");
        this.adapter = new l0(resources, aG3, hhList, new Function0() { // from class: wQ.G
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HouseHoldsSaveUtilityFragment.m3(this.f191204a);
            }
        });
        h3().f160243b.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView = h3().f160243b;
        l0 l0Var = this.adapter;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var = null;
        }
        recyclerView.setAdapter(l0Var);
        h3().f160246e.animate().alpha(1.0f).setStartDelay(100L).start();
        h3().f160246e.setOnClickListener(new View.OnClickListener() { // from class: wQ.H
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HouseHoldsSaveUtilityFragment.n3(this.f191205a, view2);
            }
        });
        j3();
    }

    public final void q3(boolean enabled) {
        h3().f160247f.setRefreshing(enabled);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    @NotNull
    public BackdropFragment.a x2() {
        return BackdropFragment.a.GRAY;
    }
}