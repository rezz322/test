package com.fuib.android.spot.presentation.tab.transfers.transferConfirmed;

import N7.u0;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fuib.android.spot.data.db.entities.PaymentType;
import com.fuib.android.spot.data.db.entities.payments.PaymentAttributes;
import com.fuib.android.spot.data.vo.TransferStatus;
import com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k;
import j8.G;
import java.util.Arrays;
import kb.C21390a;
import kd.C21408O;
import kd.e1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import vY.PaymentDescriptor;
import yb.C30757g;

/* compiled from: ConfirmedChoreograph.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u0000 0*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u00010J\u001f\u0010\b\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0001H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J)\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u0016J\u0017\u0010!\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\u0016J\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u0016J)\u0010'\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b+\u0010*J\u0017\u0010,\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010\u0016J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010\u0016R\u0014\u0010&\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/k;", "IB", "AB", "", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "parent", "j", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Ljava/lang/Object;", "k", "", "f", "()Z", "Lkd/O;", "binding", "innerBinding", "amountBinding", "", "h", "(Lkd/O;Ljava/lang/Object;Ljava/lang/Object;)V", "b", "(Lkd/O;)V", "d", "Lkd/e1;", "Lcom/fuib/android/spot/data/db/entities/payments/PaymentAttributes;", "attributes", "LAP/a;", "formatter", "i", "(Lkd/e1;Lcom/fuib/android/spot/data/db/entities/payments/PaymentAttributes;LAP/a;)V", "l", "c", "e", "g", "Lyb/g;", "possibilitiesDescriptor", "LvY/f;", "descriptor", "resolveSaveButtonPaymentWithoutTemplate", "(Lkd/O;Lyb/g;LvY/f;)V", "resolveSaveButtonTemplateModified", "(Lkd/O;Lyb/g;)V", "resolveSaveButtonTemplateWithoutModifications", "hideButton", "hideButtonToTheMoon", "getDescriptor", "()LvY/f;", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface k<IB, AB> {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f132469a;

    /* compiled from: ConfirmedChoreograph.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007R\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/k$a;", "", "<init>", "()V", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "TAG_SAVE", "c", "a", "TAG_RE_SAVE", "d", "TAG_SAVE_UTILITY", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Companion f132469a = new Companion();

        /* renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        public static final String TAG_SAVE = "save";

        /* renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        public static final String TAG_RE_SAVE = "reSave";

        /* renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        public static final String TAG_SAVE_UTILITY = "save_utility";

        @NotNull
        public final String a() {
            return TAG_RE_SAVE;
        }

        @NotNull
        public final String b() {
            return TAG_SAVE;
        }

        @NotNull
        public final String c() {
            return TAG_SAVE_UTILITY;
        }
    }

    /* compiled from: ConfirmedChoreograph.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        public static <IB, AB> void b(@NotNull k<IB, AB> kVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(binding.a().getContext());
            Intrinsics.checkNotNull(layoutInflaterFrom);
            ConstraintLayout layoutPaymentDetails = binding.f159621s;
            Intrinsics.checkNotNullExpressionValue(layoutPaymentDetails, "layoutPaymentDetails");
            IB ibJ = kVar.j(layoutInflaterFrom, layoutPaymentDetails);
            ConstraintLayout layoutPaymentAmount = binding.f159620r;
            Intrinsics.checkNotNullExpressionValue(layoutPaymentAmount, "layoutPaymentAmount");
            AB abK = kVar.k(layoutInflaterFrom, layoutPaymentAmount);
            kVar.d(binding);
            kVar.h(binding, ibJ, abK);
        }

        @NotNull
        public static <IB, AB> String c(@NotNull k<IB, AB> kVar, @NotNull String cardNumber) {
            Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
            return G.f(cardNumber);
        }

        public static <IB, AB> void d(k<IB, AB> kVar, C21408O c21408o) {
            c21408o.f159609g.setTag(null);
            c21408o.f159605c.setVisibility(8);
            c21408o.f159625w.setVisibility(8);
            c21408o.f159609g.setVisibility(8);
            c21408o.f159624v.setVisibility(8);
            c21408o.f159618p.setVisibility(8);
            c21408o.f159623u.setVisibility(8);
            c21408o.f159617o.setVisibility(8);
        }

        public static <IB, AB> void e(k<IB, AB> kVar, C21408O c21408o) {
            c21408o.f159613k.setVisibility(8);
        }

        public static <IB, AB> boolean f(@NotNull k<IB, AB> kVar) {
            return false;
        }

        public static <IB, AB> void g(k<IB, AB> kVar, C21408O c21408o, C30757g c30757g, PaymentDescriptor paymentDescriptor) {
            if (paymentDescriptor != null && paymentDescriptor.B()) {
                d(kVar, c21408o);
                return;
            }
            if (c30757g.g()) {
                kVar.c(c21408o);
            } else if (c30757g.e()) {
                kVar.e(c21408o);
            } else {
                if (c30757g.e()) {
                    return;
                }
                d(kVar, c21408o);
            }
        }

        public static <IB, AB> void h(k<IB, AB> kVar, C21408O c21408o, C30757g c30757g) {
            if (!c30757g.j()) {
                kVar.g(c21408o);
                return;
            }
            if (Intrinsics.areEqual(c30757g.getIsTemplateAlreadyPlantedToHousehold(), Boolean.TRUE) || !c30757g.i()) {
                d(kVar, c21408o);
            } else if (c30757g.i()) {
                kVar.c(c21408o);
            }
        }

        public static <IB, AB> void i(k<IB, AB> kVar, C21408O c21408o, C30757g c30757g) {
            if (!c30757g.j()) {
                d(kVar, c21408o);
            } else if (Intrinsics.areEqual(c30757g.getIsTemplateAlreadyPlantedToHousehold(), Boolean.TRUE)) {
                d(kVar, c21408o);
            } else if (c30757g.i()) {
                kVar.c(c21408o);
            }
        }

        public static <IB, AB> void j(@NotNull k<IB, AB> kVar, @NotNull e1 binding, PaymentAttributes paymentAttributes, @NotNull AP.a formatter, float f11) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(formatter, "formatter");
            if (paymentAttributes == null) {
                return;
            }
            Long amount = paymentAttributes.getAmount();
            long jLongValue = amount != null ? amount.longValue() : 0L;
            Long fee = paymentAttributes.getFee();
            long jLongValue2 = fee != null ? fee.longValue() : 0L;
            binding.f159884c.setText(AP.a.i(formatter, paymentAttributes.getCc(), jLongValue, false, 4, null));
            binding.f159886e.setText(formatter.a(C21390a.INSTANCE.t().getCode(), jLongValue - jLongValue2));
            binding.f159885d.setVisibility(0);
            AppCompatTextView appCompatTextView = binding.f159885d;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = binding.a().getContext().getString(u0._1930_cashback_withdrawal_taxes);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Float.valueOf(f11)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appCompatTextView.setText(str);
        }

        public static <IB, AB> void k(@NotNull k<IB, AB> kVar, @NotNull e1 binding, PaymentAttributes paymentAttributes, @NotNull AP.a formatter) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(formatter, "formatter");
            if (paymentAttributes == null) {
                return;
            }
            binding.f159885d.setVisibility(8);
            Long amount = paymentAttributes.getAmount();
            if (amount != null) {
                binding.f159884c.setText(AP.a.i(formatter, paymentAttributes.getCc(), amount.longValue(), false, 4, null));
            }
            Long fee = paymentAttributes.getFee();
            if (fee != null) {
                binding.f159886e.setText(formatter.a(C21390a.INSTANCE.t().getCode(), fee.longValue()));
                binding.f159885d.setVisibility(0);
            }
        }

        public static <IB, AB> void l(@NotNull k<IB, AB> kVar, @NotNull C21408O binding, PaymentType paymentType, PaymentDescriptor paymentDescriptor) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            C30757g c30757gX = paymentDescriptor != null ? paymentDescriptor.x() : null;
            if (c30757gX != null) {
                if (Intrinsics.areEqual(c30757gX.getHasPaymentDoneByTemplate(), Boolean.FALSE)) {
                    g(kVar, binding, c30757gX, paymentDescriptor);
                } else if (c30757gX.f()) {
                    h(kVar, binding, c30757gX);
                } else if (!c30757gX.f()) {
                    i(kVar, binding, c30757gX);
                }
            }
            kVar.l(binding);
        }

        public static <IB, AB> void m(@NotNull k<IB, AB> kVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            TransferStatus transferStatus = kVar.getDescriptor().getAttributes().getTransferStatus();
            int i11 = transferStatus == null ? -1 : c.$EnumSwitchMapping$0[transferStatus.ordinal()];
            if (i11 == 1) {
                binding.f159627y.setText(u0._852_success_screen_successful_status_title);
                binding.f159626x.setText(u0._853_success_screen_successful_status_description);
            } else {
                if (i11 != 2) {
                    return;
                }
                binding.f159627y.setText(u0._854_success_screen_processing_status_title);
                binding.f159626x.setText(u0._855_success_screen_processing_status_description);
            }
        }

        public static <IB, AB> void n(@NotNull k<IB, AB> kVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            binding.f159607e.setVisibility(8);
        }

        public static <IB, AB> void o(@NotNull k<IB, AB> kVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            binding.f159609g.setText(u0._146_hh_template_save_template_changes);
            binding.f159609g.setTag(k.INSTANCE.a());
            binding.f159605c.setVisibility(4);
            binding.f159625w.setVisibility(4);
            binding.f159624v.setVisibility(4);
            binding.f159618p.setVisibility(4);
            binding.f159623u.setVisibility(8);
            binding.f159609g.setVisibility(0);
            binding.f159617o.setVisibility(0);
        }

        public static <IB, AB> void p(@NotNull k<IB, AB> kVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            binding.f159609g.setText(u0.save_as_template_text);
            binding.f159609g.setTag(k.INSTANCE.b());
            binding.f159609g.setVisibility(4);
            binding.f159625w.setVisibility(4);
            binding.f159624v.setVisibility(4);
            binding.f159618p.setVisibility(4);
            binding.f159623u.setVisibility(8);
            binding.f159609g.setVisibility(0);
            binding.f159617o.setVisibility(0);
        }

        public static <IB, AB> void q(@NotNull k<IB, AB> kVar, @NotNull final C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            if (kVar.f()) {
                binding.f159601D.setVisibility(0);
                binding.f159600C.post(new Runnable() { // from class: dR.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        k.b.s(binding);
                    }
                });
                d(kVar, binding);
                e(kVar, binding);
                return;
            }
            binding.f159609g.setText(u0.save_template_text);
            binding.f159609g.setTag(k.INSTANCE.c());
            binding.f159625w.setText(u0.save_new_template_title_saved);
            binding.f159605c.setVisibility(4);
            binding.f159625w.setVisibility(4);
            binding.f159624v.setVisibility(4);
            binding.f159618p.setVisibility(4);
            binding.f159623u.setVisibility(8);
            binding.f159609g.setVisibility(0);
            binding.f159617o.setVisibility(0);
        }

        public static <IB, AB> boolean r(C21408O c21408o) {
            return c21408o.f159604b.getChildCount() > 0 && c21408o.f159604b.getMeasuredHeight() < (c21408o.f159604b.getChildAt(0).getMeasuredHeight() + c21408o.f159604b.getPaddingTop()) + c21408o.f159604b.getPaddingBottom();
        }

        public static void s(C21408O c21408o) {
            c21408o.f159600C.setVisibility(com.fuib.android.spot.data.util.v.j(Boolean.valueOf(r(c21408o)), 8));
        }
    }

    /* compiled from: ConfirmedChoreograph.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TransferStatus.values().length];
            try {
                iArr[TransferStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransferStatus.PROCESSING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    void b(@NotNull C21408O binding);

    void c(@NotNull C21408O binding);

    void d(@NotNull C21408O binding);

    void e(@NotNull C21408O binding);

    boolean f();

    void g(@NotNull C21408O binding);

    @NotNull
    PaymentDescriptor getDescriptor();

    void h(@NotNull C21408O binding, IB innerBinding, AB amountBinding);

    void i(@NotNull e1 binding, PaymentAttributes attributes, @NotNull AP.a formatter);

    IB j(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent);

    AB k(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent);

    void l(@NotNull C21408O binding);
}