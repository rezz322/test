package com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.limits;

import Ib.C8463c;
import N7.u0;
import android.os.Bundle;
import android.view.View;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.core_transport.EnumC15715n;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.limits.LimitsDetailsFragment;
import gQ.C18736A;
import gQ.LimitsPresentation;
import gQ.w;
import kd.C21396C;
import kd.G0;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import qb.EnumC25187d;
import zP.FormDescriptor;

/* compiled from: LimitsDetailsFragment.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J#\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004R\u001b\u0010\u001d\u001a\u00020\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsDetailsFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LgQ/A;", "<init>", "()V", "", "k3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "isEnabled", "", "errResId", "g3", "(ZLjava/lang/Integer;)V", "e3", "Lkd/C;", "D", "Lkotlin/properties/ReadOnlyProperty;", "c3", "()Lkd/C;", "contentBinding", "Lkd/G0;", "E", "Lkd/G0;", "_limitsControlsBinding", "d3", "()Lkd/G0;", "limitsControlsBinding", "H", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLimitsDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimitsDetailsFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsDetailsFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 MultiLetCheckNull.kt\nio/multifunctions/MultiLetCheckNullKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n76#2:132\n23#3,4:133\n1#4:137\n*S KotlinDebug\n*F\n+ 1 LimitsDetailsFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsDetailsFragment\n*L\n18#1:132\n56#1:133,4\n*E\n"})
/* loaded from: classes3.dex */
public final class LimitsDetailsFragment extends BackdropFragment<C18736A> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21396C.class));

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public G0 _limitsControlsBinding;

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132028L = {Reflection.property1(new PropertyReference1Impl(LimitsDetailsFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentLimitsDetailsBinding;", 0))};

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: LimitsDetailsFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsDetailsFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsDetailsFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsDetailsFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.limits.LimitsDetailsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LimitsDetailsFragment a() {
            return new LimitsDetailsFragment();
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f3(LimitsDetailsFragment limitsDetailsFragment, C8463c c8463c) {
        LimitsPresentation limitsPresentation;
        String str;
        if (c8463c != null) {
            if (!c8463c.e()) {
                c8463c = null;
            }
            if (c8463c != null) {
                limitsDetailsFragment.e3();
                C8463c c8463c2 = c8463c.c() ? c8463c : null;
                if (c8463c2 != null && (str = c8463c2.f22009b) != null) {
                    a.q1(limitsDetailsFragment, str, null, false, null, null, 30, null);
                    h3(limitsDetailsFragment, false, null, 2, null);
                }
                if (!c8463c.f()) {
                    c8463c = null;
                }
                if (c8463c == null || (limitsPresentation = (LimitsPresentation) c8463c.f22010c) == null) {
                    h3(limitsDetailsFragment, true, null, 2, null);
                    return;
                }
                if (limitsPresentation.getIsCardBlockedByBank()) {
                    limitsDetailsFragment.g3(false, Integer.valueOf(u0.permanent_blocked_switcher_error));
                } else if (limitsPresentation.getIsCardBlockedByUser()) {
                    limitsDetailsFragment.g3(false, Integer.valueOf(u0.temporary_blocked_switcher_error));
                } else {
                    h3(limitsDetailsFragment, true, null, 2, null);
                }
                new w().a(limitsDetailsFragment.d3(), limitsPresentation);
            }
        }
    }

    public static /* synthetic */ void h3(LimitsDetailsFragment limitsDetailsFragment, boolean z11, Integer num, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            num = null;
        }
        limitsDetailsFragment.g3(z11, num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i3(boolean z11, LimitsDetailsFragment limitsDetailsFragment, Integer num, View view) {
        if (z11) {
            ((C18736A) limitsDetailsFragment.H1()).F();
        } else if (num != null) {
            a.q1(limitsDetailsFragment, limitsDetailsFragment.getString(num.intValue()), null, false, null, null, 30, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void j3(boolean z11, LimitsDetailsFragment limitsDetailsFragment, Integer num, View view) {
        if (z11) {
            ((C18736A) limitsDetailsFragment.H1()).G();
        } else if (num != null) {
            a.q1(limitsDetailsFragment, limitsDetailsFragment.getString(num.intValue()), null, false, null, null, 30, null);
        }
    }

    private final void k3() {
        Object obj;
        Bundle arguments = getArguments();
        if (arguments == null || (obj = arguments.get("argument_card_short_number")) == null) {
            return;
        }
        int i11 = u0.limits_toolbar_title;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String string = getString(i11, obj);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C18736A> I1() {
        return C18736A.class;
    }

    @NotNull
    public C21396C c3() {
        return (C21396C) this.contentBinding.getValue(this, f132028L[0]);
    }

    public final G0 d3() {
        G0 g02 = this._limitsControlsBinding;
        if (g02 != null) {
            return g02;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void e3() {
        d3().f159455k.setVisibility(8);
        d3().f159456l.setVisibility(8);
    }

    public final void g3(final boolean isEnabled, final Integer errResId) {
        d3().f159453i.setEnabled(isEnabled);
        d3().f159453i.setOnClickListener(new View.OnClickListener() { // from class: gQ.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LimitsDetailsFragment.i3(isEnabled, this, errResId, view);
            }
        });
        d3().f159454j.setEnabled(isEnabled);
        d3().f159454j.setOnClickListener(new View.OnClickListener() { // from class: gQ.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LimitsDetailsFragment.j3(isEnabled, this, errResId, view);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._limitsControlsBinding = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        EnumC25187d enumC25187d;
        int i11;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this._limitsControlsBinding = G0.b(c3().a());
        k3();
        EnumC15715n formId = getFormId();
        FormDescriptor formDescriptor = FormDescriptor.CARD_LIMITS_POS_66;
        if (formId == formDescriptor.getId()) {
            enumC25187d = EnumC25187d.POS;
        } else {
            if (formId != FormDescriptor.CARD_LIMITS_ATM_65.getId()) {
                throw new IllegalStateException("This form mustn't be dispatched with this id: " + getFormId());
            }
            enumC25187d = EnumC25187d.ATM;
        }
        EnumC15715n formId2 = getFormId();
        if (formId2 == formDescriptor.getId()) {
            i11 = u0.limit_details_pos_header;
        } else {
            if (formId2 != FormDescriptor.CARD_LIMITS_ATM_65.getId()) {
                throw new IllegalStateException("This form mustn't be dispatched with this id: " + getFormId());
            }
            i11 = u0.limit_details_atm_header;
        }
        h3(this, false, null, 2, null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Triple triple = new Triple(Long.valueOf(arguments.getLong("argument_account_id")), arguments.getString("argument_card_id"), enumC25187d);
            if (triple.getFirst() != null && triple.getSecond() != null && triple.getThird() != null) {
                Object first = triple.getFirst();
                Object second = triple.getSecond();
                EnumC25187d enumC25187d2 = (EnumC25187d) triple.getThird();
                ((C18736A) H1()).E(((Number) first).longValue(), (String) second, enumC25187d2).observe(D1(), new InterfaceC14434H() { // from class: gQ.x
                    @Override // androidx.view.InterfaceC14434H
                    public final void a(Object obj) {
                        LimitsDetailsFragment.f3(this.f149358a, (C8463c) obj);
                    }
                });
            }
            if (savedInstanceState == null) {
                c3().f159373b.setText(i11);
            }
        }
    }
}