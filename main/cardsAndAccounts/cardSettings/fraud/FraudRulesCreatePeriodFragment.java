package com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud;

import Ka.C8901e;
import N7.n0;
import N7.u0;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.common.util.U;
import com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.FraudRulesCreatePeriodFragment;
import com.wdullaer.materialdatetimepicker.date.d;
import com.wdullaer.materialdatetimepicker.date.g;
import eQ.C17266G;
import eQ.C17303j;
import eQ.z0;
import java.util.Calendar;
import kd.C21443m;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import wP.C29075b;

/* compiled from: FraudRulesCreatePeriodFragment.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreatePeriodFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LeQ/G;", "<init>", "()V", "", "k3", "v3", "u3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "Y0", "()Z", "E2", "n3", "h3", "Lorg/joda/time/DateTime;", "dateTime", "l3", "(Lorg/joda/time/DateTime;)V", "j3", "LeQ/j;", "D", "LeQ/j;", "formatter", "Lcom/wdullaer/materialdatetimepicker/date/d;", "E", "Lcom/wdullaer/materialdatetimepicker/date/d;", "startDateDialog", "H", "endDateDialog", "Landroid/animation/ObjectAnimator;", "L", "Landroid/animation/ObjectAnimator;", "endDateErrorAnimator", "M", "Z", "isStayOnForm", "Lkd/m;", "Q", "Lkotlin/properties/ReadOnlyProperty;", "g3", "()Lkd/m;", "contentBinding", "V", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFraudRulesCreatePeriodFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FraudRulesCreatePeriodFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreatePeriodFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n*L\n1#1,159:1\n76#2:160\n*S KotlinDebug\n*F\n+ 1 FraudRulesCreatePeriodFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreatePeriodFragment\n*L\n27#1:160\n*E\n"})
/* loaded from: classes3.dex */
public final class FraudRulesCreatePeriodFragment extends BackdropFragment<C17266G> {

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public d startDateDialog;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public d endDateDialog;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator endDateErrorAnimator;

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f131978W = {Reflection.property1(new PropertyReference1Impl(FraudRulesCreatePeriodFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentFraudRulesCreatePeriodBinding;", 0))};

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C17303j formatter = new C17303j();

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    public boolean isStayOnForm = true;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21443m.class));

    /* compiled from: FraudRulesCreatePeriodFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreatePeriodFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreatePeriodFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreatePeriodFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.FraudRulesCreatePeriodFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FraudRulesCreatePeriodFragment a() {
            return new FraudRulesCreatePeriodFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: FraudRulesCreatePeriodFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[z0.values().length];
            try {
                iArr[z0.f145036OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[z0.END_DATE_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[z0.WRONG_END_DATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Unit i3(FraudRulesCreatePeriodFragment fraudRulesCreatePeriodFragment, boolean z11) {
        FragmentActivity activity;
        fraudRulesCreatePeriodFragment.isStayOnForm = !z11;
        if (z11 && (activity = fraudRulesCreatePeriodFragment.getActivity()) != null) {
            activity.onBackPressed();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void k3() {
        int i11 = b.$EnumSwitchMapping$0[((C17266G) H1()).K().ordinal()];
        if (i11 == 1) {
            ((C17266G) H1()).I();
        } else if (i11 == 2) {
            h3();
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            a.q1(this, getString(u0.wrong_end_date_error), null, false, null, null, 30, null);
        }
    }

    public static final void m3(FraudRulesCreatePeriodFragment fraudRulesCreatePeriodFragment, View view) {
        fraudRulesCreatePeriodFragment.k3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o3(FraudRulesCreatePeriodFragment fraudRulesCreatePeriodFragment, d dVar, int i11, int i12, int i13) {
        fraudRulesCreatePeriodFragment.l3(((C17266G) fraudRulesCreatePeriodFragment.H1()).H(i11, i12, i13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void p3(FraudRulesCreatePeriodFragment fraudRulesCreatePeriodFragment, d dVar, int i11, int i12, int i13) {
        fraudRulesCreatePeriodFragment.j3(((C17266G) fraudRulesCreatePeriodFragment.H1()).H(i11, i12, i13));
    }

    public static final void q3(FraudRulesCreatePeriodFragment fraudRulesCreatePeriodFragment, Calendar calendar) {
        if (calendar != null) {
            d dVar = fraudRulesCreatePeriodFragment.startDateDialog;
            d dVar2 = null;
            if (dVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("startDateDialog");
                dVar = null;
            }
            dVar.v1(calendar);
            d dVar3 = fraudRulesCreatePeriodFragment.endDateDialog;
            if (dVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endDateDialog");
            } else {
                dVar2 = dVar3;
            }
            dVar2.v1(calendar);
        }
    }

    public static final void r3(FraudRulesCreatePeriodFragment fraudRulesCreatePeriodFragment, FragmentManager fragmentManager, View view) {
        d dVar = fraudRulesCreatePeriodFragment.startDateDialog;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startDateDialog");
            dVar = null;
        }
        dVar.h1(fragmentManager, "StartDatepickerdialog");
    }

    public static final void s3(FraudRulesCreatePeriodFragment fraudRulesCreatePeriodFragment, FragmentManager fragmentManager, View view) {
        d dVar = fraudRulesCreatePeriodFragment.endDateDialog;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endDateDialog");
            dVar = null;
        }
        dVar.h1(fragmentManager, "StartDatepickerdialog");
    }

    public static final void t3(FraudRulesCreatePeriodFragment fraudRulesCreatePeriodFragment, d dVar) {
        int color = Build.VERSION.SDK_INT >= 23 ? fraudRulesCreatePeriodFragment.getResources().getColor(n0.calendar_button_text_color, null) : fraudRulesCreatePeriodFragment.getResources().getColor(n0.calendar_button_text_color);
        dVar.A1(d.EnumC4187d.VERSION_2);
        dVar.x1(color);
        dVar.s1(color);
        Context contextRequireContext = fraudRulesCreatePeriodFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        dVar.y1(C8901e.v(contextRequireContext));
    }

    private final void u3() {
        this.endDateErrorAnimator = C29075b.c(g3().f160064g);
    }

    private final void v3() {
        String string = getString(u0._956_operations_abroad_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public void E2() {
        C15987s.f131562a.C(getActivity(), new Function1() { // from class: eQ.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FraudRulesCreatePeriodFragment.i3(this.f145028a, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C17266G> I1() {
        return C17266G.class;
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a
    /* renamed from: Y0, reason: from getter */
    public boolean getIsStayOnForm() {
        return this.isStayOnForm;
    }

    @NotNull
    public C21443m g3() {
        return (C21443m) this.contentBinding.getValue(this, f131978W[0]);
    }

    public final void h3() {
        ObjectAnimator objectAnimator = this.endDateErrorAnimator;
        if (objectAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endDateErrorAnimator");
            objectAnimator = null;
        }
        objectAnimator.start();
        U.Companion companion = U.INSTANCE;
        ConstraintLayout layoutEndDate = g3().f160064g;
        Intrinsics.checkNotNullExpressionValue(layoutEndDate, "layoutEndDate");
        companion.u(layoutEndDate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j3(DateTime dateTime) {
        ((C17266G) H1()).J(dateTime);
        g3().f160061d.setText(this.formatter.b(dateTime));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l3(DateTime dateTime) {
        ((C17266G) H1()).L(dateTime);
        g3().f160067j.setText(this.formatter.b(dateTime));
        Calendar calendar = Calendar.getInstance();
        d dVar = this.startDateDialog;
        d dVar2 = null;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startDateDialog");
            dVar = null;
        }
        g.a aVarR0 = dVar.r0();
        calendar.set(aVarR0.c(), aVarR0.b(), aVarR0.a());
        d dVar3 = this.endDateDialog;
        if (dVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endDateDialog");
        } else {
            dVar2 = dVar3;
        }
        dVar2.w1(calendar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n3() {
        Calendar calendar = Calendar.getInstance();
        this.startDateDialog = d.p1(new d.b() { // from class: eQ.A
            @Override // com.wdullaer.materialdatetimepicker.date.d.b
            public final void a(com.wdullaer.materialdatetimepicker.date.d dVar, int i11, int i12, int i13) {
                FraudRulesCreatePeriodFragment.o3(this.f144859a, dVar, i11, i12, i13);
            }
        }, calendar.get(1), calendar.get(2), calendar.get(5));
        this.endDateDialog = d.o1(new d.b() { // from class: eQ.B
            @Override // com.wdullaer.materialdatetimepicker.date.d.b
            public final void a(com.wdullaer.materialdatetimepicker.date.d dVar, int i11, int i12, int i13) {
                FraudRulesCreatePeriodFragment.p3(this.f144860a, dVar, i11, i12, i13);
            }
        });
        d dVar = this.startDateDialog;
        d dVar2 = null;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startDateDialog");
            dVar = null;
        }
        t3(this, dVar);
        d dVar3 = this.endDateDialog;
        if (dVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endDateDialog");
            dVar3 = null;
        }
        t3(this, dVar3);
        d dVar4 = this.startDateDialog;
        if (dVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startDateDialog");
            dVar4 = null;
        }
        g.a aVarR0 = dVar4.r0();
        l3(((C17266G) H1()).H(aVarR0.c(), aVarR0.b(), aVarR0.a()));
        d dVar5 = this.startDateDialog;
        if (dVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startDateDialog");
        } else {
            dVar2 = dVar5;
        }
        dVar2.w1(calendar);
        ((C17266G) H1()).F().observe(D1(), new InterfaceC14434H() { // from class: eQ.C
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                FraudRulesCreatePeriodFragment.q3(this.f144861a, (Calendar) obj);
            }
        });
        final FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            g3().f160065h.setOnClickListener(new View.OnClickListener() { // from class: eQ.D
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FraudRulesCreatePeriodFragment.r3(this.f144862a, fragmentManager, view);
                }
            });
            g3().f160064g.setOnClickListener(new View.OnClickListener() { // from class: eQ.E
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FraudRulesCreatePeriodFragment.s3(this.f144864a, fragmentManager, view);
                }
            });
        }
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        v3();
        n3();
        u3();
        g3().f160059b.setOnClickListener(new View.OnClickListener() { // from class: eQ.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FraudRulesCreatePeriodFragment.m3(this.f145035a, view2);
            }
        });
    }
}