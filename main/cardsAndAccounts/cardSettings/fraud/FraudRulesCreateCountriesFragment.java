package com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud;

import N7.o0;
import N7.u0;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.FraudRulesCreateCountriesFragment;
import eQ.C17311n;
import eQ.C17317q;
import eQ.C17327w;
import fQ.FraudRulePresentation;
import java.util.List;
import kd.C21447o;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: FraudRulesCreateCountriesFragment.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateCountriesFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LeQ/w;", "<init>", "()V", "", "e3", "j3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "g3", "LeQ/q;", "D", "LeQ/q;", "countriesAdapter", "Lkd/o;", "E", "Lkotlin/properties/ReadOnlyProperty;", "d3", "()Lkd/o;", "contentBinding", "H", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFraudRulesCreateCountriesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FraudRulesCreateCountriesFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateCountriesFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n*L\n1#1,80:1\n76#2:81\n*S KotlinDebug\n*F\n+ 1 FraudRulesCreateCountriesFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateCountriesFragment\n*L\n16#1:81\n*E\n"})
/* loaded from: classes3.dex */
public final class FraudRulesCreateCountriesFragment extends BackdropFragment<C17327w> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public C17317q countriesAdapter;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21447o.class));

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f131972L = {Reflection.property1(new PropertyReference1Impl(FraudRulesCreateCountriesFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentFraudRulesCreateSelectCountriesBinding;", 0))};

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: FraudRulesCreateCountriesFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateCountriesFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateCountriesFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateCountriesFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.FraudRulesCreateCountriesFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FraudRulesCreateCountriesFragment a() {
            return new FraudRulesCreateCountriesFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: FraudRulesCreateCountriesFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f131975a;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f131975a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f131975a.invoke(obj);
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
            return this.f131975a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* compiled from: FraudRulesCreateCountriesFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"com/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateCountriesFragment$c", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements TextWatcher {
        public c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            C17317q c17317q = FraudRulesCreateCountriesFragment.this.countriesAdapter;
            if (c17317q == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countriesAdapter");
                c17317q = null;
            }
            c17317q.getFilter().filter(String.valueOf(s11));
            FraudRulesCreateCountriesFragment.this.d3().f160088c.setVisibility(String.valueOf(s11).length() == 0 ? 8 : 0);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e3() {
        C17317q c17317q = this.countriesAdapter;
        if (c17317q == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countriesAdapter");
            c17317q = null;
        }
        List<FraudRulePresentation.b> listK = c17317q.K();
        if (listK.isEmpty()) {
            a.q1(this, getString(u0.fraud_rules_err_countries_empty), 2000L, false, null, null, 28, null);
        } else {
            ((C17327w) H1()).I(listK);
        }
    }

    public static final void f3(FraudRulesCreateCountriesFragment fraudRulesCreateCountriesFragment, View view) {
        fraudRulesCreateCountriesFragment.e3();
    }

    public static final Unit h3(FraudRulesCreateCountriesFragment fraudRulesCreateCountriesFragment, List list) {
        fraudRulesCreateCountriesFragment.d3().f160089d.setText("");
        C17317q c17317q = fraudRulesCreateCountriesFragment.countriesAdapter;
        if (c17317q == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countriesAdapter");
            c17317q = null;
        }
        c17317q.P(list);
        return Unit.INSTANCE;
    }

    public static final void i3(FraudRulesCreateCountriesFragment fraudRulesCreateCountriesFragment, View view) {
        fraudRulesCreateCountriesFragment.d3().f160089d.setText("");
    }

    private final void j3() {
        String string = getString(u0._956_operations_abroad_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C17327w> I1() {
        return C17327w.class;
    }

    @NotNull
    public C21447o d3() {
        return (C21447o) this.contentBinding.getValue(this, f131972L[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g3() {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            return;
        }
        d3().f160090e.setLayoutManager(new LinearLayoutManager(context));
        RecyclerView recyclerView = d3().f160090e;
        Context context2 = getContext();
        recyclerView.k(new C17311n(0, (context2 == null || (resources = context2.getResources()) == null) ? 0 : resources.getDimensionPixelSize(o0._64dp)));
        this.countriesAdapter = new C17317q(context);
        RecyclerView recyclerView2 = d3().f160090e;
        C17317q c17317q = this.countriesAdapter;
        if (c17317q == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countriesAdapter");
            c17317q = null;
        }
        recyclerView2.setAdapter(c17317q);
        ((C17327w) H1()).G().observe(D1(), new b(new Function1() { // from class: eQ.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FraudRulesCreateCountriesFragment.h3(this.f144990a, (List) obj);
            }
        }));
        d3().f160089d.addTextChangedListener(new c());
        d3().f160088c.setOnClickListener(new View.OnClickListener() { // from class: eQ.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FraudRulesCreateCountriesFragment.i3(this.f144992a, view);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        j3();
        g3();
        d3().f160087b.setOnClickListener(new View.OnClickListener() { // from class: eQ.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FraudRulesCreateCountriesFragment.f3(this.f144988a, view2);
            }
        });
    }
}