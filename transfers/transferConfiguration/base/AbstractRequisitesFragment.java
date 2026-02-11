package com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base;

import Ib.C8463c;
import N7.q0;
import N7.u0;
import XQ.c;
import YQ.o;
import ZQ.AmountChoreograph;
import ZQ.BottomPartChoreograph;
import ZQ.l;
import ZQ.n;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.presentation.common.otp.OtpMainFragment;
import com.fuib.android.spot.presentation.common.util.U;
import com.fuib.android.spot.presentation.common.widget.TransferItemView;
import com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB;
import com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment;
import d70.Quad;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k8.d;
import kd.P0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tb.C27389f;
import tb.ParticipantName;
import vY.EnumC28500a;

/* compiled from: AbstractRequisitesFragment.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u00019B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\u0006J!\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\tH$¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0004¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0004¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0004¢\u0006\u0004\b\u001f\u0010\u001cJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0004¢\u0006\u0004\b \u0010\u001cJ\u000f\u0010\"\u001a\u00020!H\u0004¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\u00072\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00072\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$H\u0002¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\u0006R\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018$X¤\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058$X¤\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment;", "OTP_RESULT", "LYQ/o;", "T", "Lcom/fuib/android/spot/presentation/common/otp/OtpMainFragment;", "<init>", "()V", "", "I3", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "G2", "", "Y0", "()Z", "H3", "G3", "w3", "()Landroid/view/View;", "", "z3", "()Ljava/util/List;", "clickedView", "B3", "(Landroid/view/View;)V", "D3", "F3", "C3", "E3", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "v3", "()Landroidx/constraintlayout/motion/widget/MotionLayout;", "LIb/c;", "Ltb/a;", "info", "Q3", "(LIb/c;)V", "R3", "N3", "LAP/a;", "E", "LAP/a;", "y3", "()LAP/a;", "currencyFormatter", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment$a;", "x3", "()Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment$a;", "commonContentBinding", "Lkd/P0;", "A3", "()Lkd/P0;", "layoutContentBinding", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbstractRequisitesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractRequisitesFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,261:1\n1#2:262\n1863#3,2:263\n1863#3,2:265\n*S KotlinDebug\n*F\n+ 1 AbstractRequisitesFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment\n*L\n219#1:263,2\n87#1:265,2\n*E\n"})
/* loaded from: classes3.dex */
public abstract class AbstractRequisitesFragment<OTP_RESULT, T extends o<OTP_RESULT>> extends OtpMainFragment<OTP_RESULT, T> {

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AP.a currencyFormatter = new AP.a();

    /* compiled from: AbstractRequisitesFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment$a;", "", "Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "a", "()Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "buttonProceed", "Landroid/view/View;", "b", "()Landroid/view/View;", "nameBg", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        @NotNull
        ExtendableFAB a();

        View b();
    }

    /* compiled from: AbstractRequisitesFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.TRANSFER_CE_BUY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.TRANSFER_CE_SELL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l.TRANSFER_CE_CONVERT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[c.values().length];
            try {
                iArr2[c.Name.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[c.From.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[c.Amount.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[c.f62002To.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[c.DetailedTo.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[EnumC28500a.values().length];
            try {
                iArr3[EnumC28500a.EDITABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC28500a.NOT_DUE_TO_RECEIVER_SERVICE_PROVIDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC28500a.NOT_DUE_TO_REQUISITES.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void J3(AbstractRequisitesFragment abstractRequisitesFragment, Quad quad) {
        BottomPartChoreograph bottomPartChoreograph;
        BottomPartChoreograph bottomPartChoreograph2;
        C8463c<ParticipantName> value;
        AmountChoreograph amountChoreograph;
        C8463c<ParticipantName> value2;
        l proceedType = null;
        if ((quad != null ? (n) quad.a() : null) != null) {
            abstractRequisitesFragment.A3().f159645F.setVisibility(0);
            abstractRequisitesFragment.A3().f159651d.setVisibility(8);
            n nVar = (n) quad.a();
            if (nVar != null) {
                TransferItemView transferItemFrom = abstractRequisitesFragment.A3().f159645F;
                Intrinsics.checkNotNullExpressionValue(transferItemFrom, "transferItemFrom");
                nVar.a(transferItemFrom);
            }
            C27389f c27389fQ0 = ((o) abstractRequisitesFragment.H1()).q0();
            if (c27389fQ0 != null && (value2 = c27389fQ0.getValue()) != null) {
                abstractRequisitesFragment.Q3(value2);
            }
        } else {
            abstractRequisitesFragment.A3().f159645F.setVisibility(8);
            abstractRequisitesFragment.A3().f159651d.setVisibility(0);
        }
        if (quad != null && (amountChoreograph = (AmountChoreograph) quad.c()) != null) {
            amountChoreograph.a(abstractRequisitesFragment.A3());
        }
        if ((quad != null ? (n) quad.d() : null) != null) {
            abstractRequisitesFragment.A3().f159646G.setVisibility(0);
            abstractRequisitesFragment.A3().f159652e.setVisibility(8);
            abstractRequisitesFragment.A3().f159653f.setVisibility(8);
            n nVar2 = (n) quad.d();
            if (nVar2 != null) {
                TransferItemView transferItemTo = abstractRequisitesFragment.A3().f159646G;
                Intrinsics.checkNotNullExpressionValue(transferItemTo, "transferItemTo");
                nVar2.a(transferItemTo);
            }
            C27389f c27389fV0 = ((o) abstractRequisitesFragment.H1()).v0();
            if (c27389fV0 != null && (value = c27389fV0.getValue()) != null) {
                abstractRequisitesFragment.R3(value);
            }
        } else {
            abstractRequisitesFragment.A3().f159646G.setVisibility(8);
            if (quad != null && (bottomPartChoreograph = (BottomPartChoreograph) quad.b()) != null) {
                proceedType = bottomPartChoreograph.getProceedType();
            }
            int i11 = proceedType == null ? -1 : b.$EnumSwitchMapping$0[proceedType.ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3) {
                abstractRequisitesFragment.A3().f159652e.setVisibility(0);
            } else {
                abstractRequisitesFragment.A3().f159652e.setVisibility(8);
            }
            abstractRequisitesFragment.A3().f159653f.setVisibility(0);
        }
        abstractRequisitesFragment.A3().f159644E.setVisibility(8);
        if (quad != null && (bottomPartChoreograph2 = (BottomPartChoreograph) quad.b()) != null) {
            bottomPartChoreograph2.a(abstractRequisitesFragment.w3());
        }
        Pair<Boolean, Boolean> pairZ0 = ((o) abstractRequisitesFragment.H1()).z0();
        abstractRequisitesFragment.A3().f159650c.setVisibility(pairZ0.getFirst().booleanValue() ? 0 : 8);
        abstractRequisitesFragment.A3().f159649b.setVisibility(pairZ0.getSecond().booleanValue() ? 0 : 8);
        Pair<Boolean, Boolean> pairA0 = ((o) abstractRequisitesFragment.H1()).A0();
        abstractRequisitesFragment.A3().f159645F.setEnabled(pairA0.getFirst().booleanValue());
        abstractRequisitesFragment.A3().f159646G.setEnabled(pairA0.getSecond().booleanValue());
    }

    public static final void K3(AbstractRequisitesFragment abstractRequisitesFragment, ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int i11 = b.$EnumSwitchMapping$1[((c) it.next()).ordinal()];
                if (i11 == 1) {
                    View viewB = abstractRequisitesFragment.x3().b();
                    if (viewB != null) {
                        abstractRequisitesFragment.F3(viewB);
                    }
                } else if (i11 == 2) {
                    TextView btnFrom = abstractRequisitesFragment.A3().f159651d;
                    Intrinsics.checkNotNullExpressionValue(btnFrom, "btnFrom");
                    abstractRequisitesFragment.E3(btnFrom);
                } else if (i11 == 3) {
                    abstractRequisitesFragment.F3(abstractRequisitesFragment.v3());
                } else if (i11 == 4) {
                    TextView btnToAcc = abstractRequisitesFragment.A3().f159652e;
                    Intrinsics.checkNotNullExpressionValue(btnToAcc, "btnToAcc");
                    abstractRequisitesFragment.E3(btnToAcc);
                    TextView btnToCard = abstractRequisitesFragment.A3().f159653f;
                    Intrinsics.checkNotNullExpressionValue(btnToCard, "btnToCard");
                    abstractRequisitesFragment.E3(btnToCard);
                } else {
                    if (i11 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    TextView btnToAcc2 = abstractRequisitesFragment.A3().f159652e;
                    Intrinsics.checkNotNullExpressionValue(btnToAcc2, "btnToAcc");
                    abstractRequisitesFragment.E3(btnToAcc2);
                    TextView btnToCard2 = abstractRequisitesFragment.A3().f159653f;
                    Intrinsics.checkNotNullExpressionValue(btnToCard2, "btnToCard");
                    abstractRequisitesFragment.E3(btnToCard2);
                }
            }
        }
    }

    public static final void L3(AbstractRequisitesFragment abstractRequisitesFragment, C8463c c8463c) {
        Intrinsics.checkNotNull(c8463c);
        abstractRequisitesFragment.Q3(c8463c);
    }

    public static final void M3(AbstractRequisitesFragment abstractRequisitesFragment, C8463c c8463c) {
        Intrinsics.checkNotNull(c8463c);
        abstractRequisitesFragment.R3(c8463c);
    }

    public static final Unit O3(AbstractRequisitesFragment abstractRequisitesFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractRequisitesFragment.B3(it);
        return Unit.INSTANCE;
    }

    public static final Unit P3(AbstractRequisitesFragment abstractRequisitesFragment, boolean z11) {
        if (z11) {
            abstractRequisitesFragment.B3(abstractRequisitesFragment.x3().a());
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public abstract P0 A3();

    public void B3(View clickedView) {
        Integer numValueOf = clickedView != null ? Integer.valueOf(clickedView.getId()) : null;
        int i11 = q0.container_amount;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            d.INSTANCE.r(d.b.TRANSFER_SUM_TAP);
            int i12 = b.$EnumSwitchMapping$2[H1().w0().ordinal()];
            if (i12 == 1) {
                H1().D0();
                return;
            }
            if (i12 == 2) {
                Context context = getContext();
                if (context != null) {
                    s1(context.getResources().getString(u0._71_house_holds_amount_change_alert_body));
                    return;
                }
                return;
            }
            if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            com.fuib.android.spot.presentation.common.fragment.a.q1(this, getString(u0.transfer_err_amount_early), 3000L, false, null, null, 28, null);
            TextView btnFrom = A3().f159651d;
            Intrinsics.checkNotNullExpressionValue(btnFrom, "btnFrom");
            C3(btnFrom);
            TextView btnToAcc = A3().f159652e;
            Intrinsics.checkNotNullExpressionValue(btnToAcc, "btnToAcc");
            C3(btnToAcc);
            TextView btnToCard = A3().f159653f;
            Intrinsics.checkNotNullExpressionValue(btnToCard, "btnToCard");
            C3(btnToCard);
            return;
        }
        int i13 = q0.container_exchange_amount;
        if (numValueOf != null && numValueOf.intValue() == i13) {
            H1().L0();
            return;
        }
        int i14 = q0.btn_from;
        if (numValueOf != null && numValueOf.intValue() == i14) {
            H1().P0();
            return;
        }
        int i15 = q0.btn_to_acc;
        if (numValueOf != null && numValueOf.intValue() == i15) {
            H1().M0();
            return;
        }
        int i16 = q0.btn_to_card;
        if (numValueOf != null && numValueOf.intValue() == i16) {
            H1().N0();
            return;
        }
        int i17 = q0.transfer_item_from;
        if (numValueOf != null && numValueOf.intValue() == i17) {
            H1().P0();
            return;
        }
        int i18 = q0.transfer_item_to;
        if (numValueOf != null && numValueOf.intValue() == i18) {
            H1().M0();
            return;
        }
        int i19 = q0.button_proceed;
        if (numValueOf != null && numValueOf.intValue() == i19) {
            I3();
            return;
        }
        int i21 = q0.btn_clear_src;
        if (numValueOf != null && numValueOf.intValue() == i21) {
            H1().I0();
            return;
        }
        int i22 = q0.btn_clear_dst;
        if (numValueOf != null && numValueOf.intValue() == i22) {
            H1().F0();
        }
    }

    public final void C3(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        U.INSTANCE.r(view);
    }

    public final void D3(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        U.INSTANCE.u(view);
    }

    public final void E3(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        U.INSTANCE.x(view);
    }

    public final void F3(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        U.INSTANCE.A(view);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public void G2() {
        H1().V0();
    }

    public void G3() {
        x3().a().S0();
    }

    public void H3() {
        x3().a().W0();
    }

    public abstract void I3();

    public final void N3() {
        com.fuib.android.spot.core_ui.ext.d dVar = new com.fuib.android.spot.core_ui.ext.d(0L, new Function1() { // from class: YQ.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractRequisitesFragment.O3(this.f63910a, (View) obj);
            }
        }, 1, null);
        A3().f159655h.setOnClickListener(dVar);
        MotionLayout motionLayout = A3().f159656i;
        if (motionLayout != null) {
            motionLayout.setOnClickListener(dVar);
        }
        A3().f159651d.setOnClickListener(dVar);
        A3().f159652e.setOnClickListener(dVar);
        A3().f159653f.setOnClickListener(dVar);
        A3().f159645F.setOnClickListener(dVar);
        A3().f159646G.setOnClickListener(dVar);
        x3().a().setOnProceedClickListener(new Function1() { // from class: YQ.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractRequisitesFragment.P3(this.f63911a, ((Boolean) obj).booleanValue());
            }
        });
        A3().f159650c.setOnClickListener(dVar);
        A3().f159649b.setOnClickListener(dVar);
        List<View> listZ3 = z3();
        if (listZ3 != null) {
            for (View view : listZ3) {
                if (view != null) {
                    view.setOnClickListener(dVar);
                }
            }
        }
    }

    public final void Q3(C8463c<ParticipantName> info) {
        n<TransferItemView> nVarA;
        Quad<n<TransferItemView>, AmountChoreograph, n<TransferItemView>, BottomPartChoreograph> value = H1().j0().getValue();
        if (value == null || (nVarA = value.a()) == null) {
            return;
        }
        TransferItemView transferItemFrom = A3().f159645F;
        Intrinsics.checkNotNullExpressionValue(transferItemFrom, "transferItemFrom");
        nVarA.b(transferItemFrom, info.f22010c);
    }

    public final void R3(C8463c<ParticipantName> info) {
        n<TransferItemView> nVarD;
        Quad<n<TransferItemView>, AmountChoreograph, n<TransferItemView>, BottomPartChoreograph> value = H1().j0().getValue();
        if (value == null || (nVarD = value.d()) == null) {
            return;
        }
        TransferItemView transferItemTo = A3().f159646G;
        Intrinsics.checkNotNullExpressionValue(transferItemTo, "transferItemTo");
        nVarD.b(transferItemTo, info.f22010c);
    }

    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a
    /* renamed from: Y0 */
    public boolean getIsStayOnForm() {
        if (H1().E0()) {
            return true;
        }
        return super.getIsStayOnForm();
    }

    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        N3();
        H1().j0().observe(D1(), new InterfaceC14434H() { // from class: YQ.a
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                AbstractRequisitesFragment.J3(this.f63906a, (Quad) obj);
            }
        });
        H1().l0().observe(D1(), new InterfaceC14434H() { // from class: YQ.b
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                AbstractRequisitesFragment.K3(this.f63907a, (ArrayList) obj);
            }
        });
        C27389f c27389fQ0 = H1().q0();
        if (c27389fQ0 != null) {
            c27389fQ0.observe(D1(), new InterfaceC14434H() { // from class: YQ.c
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    AbstractRequisitesFragment.L3(this.f63908a, (C8463c) obj);
                }
            });
        }
        C27389f c27389fV0 = H1().v0();
        if (c27389fV0 != null) {
            c27389fV0.observe(D1(), new InterfaceC14434H() { // from class: YQ.d
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    AbstractRequisitesFragment.M3(this.f63909a, (C8463c) obj);
                }
            });
        }
        S2(true, getString(u0.cancel_payment_flow_msg), getString(u0._368_operation_cancel_dialog_body));
        String strZ = H1().z(getContext());
        Intrinsics.checkNotNullExpressionValue(strZ, "getFormTitle(...)");
        R2(strZ);
    }

    @NotNull
    public final MotionLayout v3() {
        MotionLayout motionLayout = H1().y0() ? A3().f159656i : A3().f159655h;
        Intrinsics.checkNotNull(motionLayout);
        return motionLayout;
    }

    @NotNull
    public abstract View w3();

    @NotNull
    public abstract a x3();

    @NotNull
    /* renamed from: y3, reason: from getter */
    public final AP.a getCurrencyFormatter() {
        return this.currencyFormatter;
    }

    public List<View> z3() {
        return null;
    }
}