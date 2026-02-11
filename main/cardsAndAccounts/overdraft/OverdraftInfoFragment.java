package com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.overdraft;

import Ib.C8463c;
import N7.u0;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.data.db.entities.FullOverdraftInfo;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.overdraft.OverdraftInfoFragment;
import com.lexisnexisrisk.threatmetrix.TMXStrongAuth;
import jQ.C20712a;
import jQ.C20720i;
import k8.d;
import kd.C21427e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: OverdraftInfoFragment.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/overdraft/OverdraftInfoFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LjQ/i;", "<init>", "()V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkd/e;", "D", "Lkotlin/properties/ReadOnlyProperty;", "c3", "()Lkd/e;", "contentBinding", "", "E", "Ljava/lang/Long;", "accId", "", "H", "Ljava/lang/String;", "cardId", "LjQ/a;", "L", "LjQ/a;", "formatter", "M", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverdraftInfoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverdraftInfoFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/overdraft/OverdraftInfoFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n76#2:93\n1#3:94\n*S KotlinDebug\n*F\n+ 1 OverdraftInfoFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/overdraft/OverdraftInfoFragment\n*L\n17#1:93\n*E\n"})
/* loaded from: classes3.dex */
public final class OverdraftInfoFragment extends BackdropFragment<C20720i> {

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public Long accId;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public String cardId;

    /* renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132032Q = {Reflection.property1(new PropertyReference1Impl(OverdraftInfoFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentCardsAndAccountsOverdraftInfoBinding;", 0))};

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21427e.class));

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C20712a formatter = new C20712a();

    /* compiled from: OverdraftInfoFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/overdraft/OverdraftInfoFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/overdraft/OverdraftInfoFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/overdraft/OverdraftInfoFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.overdraft.OverdraftInfoFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OverdraftInfoFragment a() {
            return new OverdraftInfoFragment();
        }

        public Companion() {
        }
    }

    public static final boolean d3(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e3(final OverdraftInfoFragment overdraftInfoFragment, C8463c c8463c) throws Resources.NotFoundException {
        String str;
        final FullOverdraftInfo fullOverdraftInfo;
        if (c8463c != null) {
            if (c8463c.d()) {
                overdraftInfoFragment.c3().f159863l.setVisibility(c8463c.f22010c == 0 ? 0 : 4);
                overdraftInfoFragment.c3().f159862k.setVisibility(c8463c.f22010c != 0 ? 0 : 4);
                overdraftInfoFragment.c3().f159851D.setVisibility(c8463c.f22010c != 0 ? 0 : 4);
            } else {
                overdraftInfoFragment.c3().f159863l.setVisibility(4);
                overdraftInfoFragment.c3().f159862k.setVisibility(4);
                overdraftInfoFragment.c3().f159851D.setVisibility(4);
            }
            overdraftInfoFragment.c3().f159861j.setVisibility((c8463c.f() || c8463c.f22010c != 0) ? 0 : 4);
        }
        if (c8463c != null && (fullOverdraftInfo = (FullOverdraftInfo) c8463c.f22010c) != null) {
            String currencyCode = fullOverdraftInfo.getCurrencyCode();
            overdraftInfoFragment.c3().f159870s.setText(overdraftInfoFragment.formatter.a(currencyCode, fullOverdraftInfo.getAvailableAmount()));
            overdraftInfoFragment.c3().f159868q.setText(overdraftInfoFragment.formatter.a(currencyCode, fullOverdraftInfo.getBalance()));
            overdraftInfoFragment.c3().f159866o.setText(overdraftInfoFragment.formatter.a(currencyCode, fullOverdraftInfo.getCreditLimit()));
            overdraftInfoFragment.c3().f159876y.setText(overdraftInfoFragment.formatter.a(currencyCode, fullOverdraftInfo.getTotalDebt()));
            overdraftInfoFragment.c3().f159872u.setText(overdraftInfoFragment.formatter.a(currencyCode, fullOverdraftInfo.getUseAmount()));
            overdraftInfoFragment.c3().f159873v.setText(overdraftInfoFragment.getString(u0.main_card_account_overdraft_info_rate, overdraftInfoFragment.formatter.e(fullOverdraftInfo.getRate())));
            overdraftInfoFragment.c3().f159874w.setText(overdraftInfoFragment.formatter.a(currencyCode, fullOverdraftInfo.getCommissionDebt()));
            overdraftInfoFragment.c3().f159849B.setText(overdraftInfoFragment.getString(overdraftInfoFragment.formatter.m(fullOverdraftInfo.getStatusCode())));
            overdraftInfoFragment.c3().f159864m.setEnabled(overdraftInfoFragment.formatter.l(fullOverdraftInfo.getStatusCode()));
            overdraftInfoFragment.c3().f159864m.setChecked(overdraftInfoFragment.formatter.n(fullOverdraftInfo.getStatusCode()));
            overdraftInfoFragment.c3().f159848A.setText(overdraftInfoFragment.getString(overdraftInfoFragment.formatter.k(fullOverdraftInfo.getLongation())));
            overdraftInfoFragment.c3().f159854c.setOnClickListener(new View.OnClickListener() { // from class: jQ.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OverdraftInfoFragment.f3(this.f156940a, fullOverdraftInfo, view);
                }
            });
        }
        if (c8463c == null || (str = c8463c.f22009b) == null) {
            return;
        }
        overdraftInfoFragment.s1(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f3(OverdraftInfoFragment overdraftInfoFragment, FullOverdraftInfo fullOverdraftInfo, View view) {
        d.INSTANCE.r(d.b.CREDIT_REPLENISH);
        C20720i.N((C20720i) overdraftInfoFragment.H1(), Long.valueOf(fullOverdraftInfo.getTotalDebt()), null, 2, null);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C20720i> I1() {
        return C20720i.class;
    }

    @NotNull
    public C21427e c3() {
        return (C21427e) this.contentBinding.getValue(this, f132032Q[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        c3().f159864m.setOnTouchListener(new View.OnTouchListener() { // from class: jQ.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return OverdraftInfoFragment.d3(view2, motionEvent);
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(TMXStrongAuth.AUTH_TITLE);
            if (string != null) {
                R2(string);
            }
            Object obj = arguments.get("argument_account_id");
            if (obj != null) {
                this.accId = obj instanceof Long ? (Long) obj : null;
            }
            String string2 = arguments.getString("argument_card_id");
            if (string2 != null) {
                this.cardId = string2;
            }
            Object obj2 = arguments.get("argument_agreement_id");
            ((C20720i) H1()).O(obj2 instanceof Long ? (Long) obj2 : null, this.accId, this.cardId).observe(D1(), new InterfaceC14434H() { // from class: jQ.c
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj3) throws Resources.NotFoundException {
                    OverdraftInfoFragment.e3(this.f156939a, (C8463c) obj3);
                }
            });
        }
    }
}