package com.fuib.android.spot.presentation.tab.transfers.transferConfirmed;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.fuib.android.spot.data.api.transfer.cexchange.CurrencyExchangePeer;
import com.fuib.android.spot.data.db.entities.PaymentType;
import com.fuib.android.spot.data.db.entities.payments.ExchangeAmounts;
import com.fuib.android.spot.data.db.entities.payments.ExchangeAttributes;
import com.fuib.android.spot.data.db.entities.payments.PaymentAttributes;
import com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k;
import j8.H;
import kb.C21390a;
import kd.C21408O;
import kd.e1;
import kd.f1;
import kd.g1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vY.PaymentDescriptor;

/* compiled from: ConfirmedExchangeChoreograph.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000bJ)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/m;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/k;", "Lkd/g1;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/m$a;", "Lkd/f1;", "binding", "Lcom/fuib/android/spot/data/db/entities/payments/PaymentAttributes;", "attributes", "LAP/a;", "formatter", "", "a", "(Lkd/f1;Lcom/fuib/android/spot/data/db/entities/payments/PaymentAttributes;LAP/a;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface m extends k<g1, a> {

    /* compiled from: ConfirmedExchangeChoreograph.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/m$a;", "", "<init>", "()V", "a", "b", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/m$a$a;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/m$a$b;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class a {

        /* compiled from: ConfirmedExchangeChoreograph.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/m$a$a;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/m$a;", "Lkd/e1;", "binding", "<init>", "(Lkd/e1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkd/e1;", "()Lkd/e1;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        /* renamed from: com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.m$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class Default extends a {

            /* renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            @NotNull
            public final e1 binding;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Default(@NotNull e1 binding) {
                super(null);
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.binding = binding;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final e1 getBinding() {
                return this.binding;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Default) && Intrinsics.areEqual(this.binding, ((Default) other).binding);
            }

            public int hashCode() {
                return this.binding.hashCode();
            }

            @NotNull
            public String toString() {
                return "Default(binding=" + this.binding + ")";
            }
        }

        /* compiled from: ConfirmedExchangeChoreograph.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/m$a$b;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/m$a;", "Lkd/f1;", "binding", "<init>", "(Lkd/f1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkd/f1;", "()Lkd/f1;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        /* renamed from: com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.m$a$b, reason: from toString */
        public static final /* data */ class Exchange extends a {

            /* renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            @NotNull
            public final f1 binding;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Exchange(@NotNull f1 binding) {
                super(null);
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.binding = binding;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final f1 getBinding() {
                return this.binding;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Exchange) && Intrinsics.areEqual(this.binding, ((Exchange) other).binding);
            }

            public int hashCode() {
                return this.binding.hashCode();
            }

            @NotNull
            public String toString() {
                return "Exchange(binding=" + this.binding + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* compiled from: ConfirmedExchangeChoreograph.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConfirmedExchangeChoreograph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmedExchangeChoreograph.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/ConfirmedExchangeChoreograph$DefaultImpls\n+ 2 MultiLetCheckNull.kt\nio/multifunctions/MultiLetCheckNullKt\n*L\n1#1,91:1\n14#2,4:92\n*S KotlinDebug\n*F\n+ 1 ConfirmedExchangeChoreograph.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/ConfirmedExchangeChoreograph$DefaultImpls\n*L\n69#1:92,4\n*E\n"})
    public static final class b {
        public static void a(@NotNull m mVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.b(mVar, binding);
        }

        @NotNull
        public static a b(@NotNull m mVar, @NotNull LayoutInflater inflater, @NotNull ViewGroup parent) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (mVar.getDescriptor().B()) {
                f1 f1VarInflate = f1.inflate(inflater, parent);
                Intrinsics.checkNotNullExpressionValue(f1VarInflate, "inflate(...)");
                return new a.Exchange(f1VarInflate);
            }
            e1 e1VarInflate = e1.inflate(inflater, parent);
            Intrinsics.checkNotNullExpressionValue(e1VarInflate, "inflate(...)");
            return new a.Default(e1VarInflate);
        }

        @NotNull
        public static g1 c(@NotNull m mVar, @NotNull LayoutInflater inflater, @NotNull ViewGroup parent) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            g1 g1VarInflate = g1.inflate(inflater, parent);
            Intrinsics.checkNotNullExpressionValue(g1VarInflate, "inflate(...)");
            return g1VarInflate;
        }

        @NotNull
        public static String d(@NotNull m mVar, @NotNull String cardNumber) {
            Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
            return k.b.c(mVar, cardNumber);
        }

        public static boolean e(@NotNull m mVar) {
            return k.b.f(mVar);
        }

        public static void f(@NotNull m mVar, @NotNull a binding, PaymentAttributes paymentAttributes, @NotNull AP.a formatter) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(formatter, "formatter");
            if (binding instanceof a.Default) {
                mVar.i(((a.Default) binding).getBinding(), paymentAttributes, formatter);
            } else {
                if (!(binding instanceof a.Exchange)) {
                    throw new NoWhenBranchMatchedException();
                }
                mVar.a(((a.Exchange) binding).getBinding(), paymentAttributes, formatter);
            }
        }

        public static void g(@NotNull m mVar, @NotNull e1 binding, PaymentAttributes paymentAttributes, @NotNull AP.a formatter) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(formatter, "formatter");
            k.b.k(mVar, binding, paymentAttributes, formatter);
        }

        public static void h(@NotNull m mVar, @NotNull f1 binding, PaymentAttributes paymentAttributes, @NotNull AP.a formatter) {
            String strC;
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(formatter, "formatter");
            AP.a aVar = new AP.a();
            if (paymentAttributes != null) {
                ExchangeAttributes exchangeAttributes = paymentAttributes.getExchangeAttributes();
                if (exchangeAttributes != null) {
                    C21390a typedCc = exchangeAttributes.getUserInputBuy().getTypedCc();
                    CurrencyExchangePeer actualBuy = exchangeAttributes.getActualBuy();
                    if (actualBuy != null) {
                        binding.f159912c.setText(AP.a.i(formatter, typedCc.getCode(), actualBuy.getAmount(), false, 4, null));
                    }
                    C21390a typedCc2 = exchangeAttributes.getUserInputSell().getTypedCc();
                    CurrencyExchangePeer actualSell = exchangeAttributes.getActualSell();
                    if (actualSell != null) {
                        binding.f159914e.setText(AP.a.i(formatter, typedCc2.getCode(), actualSell.getAmount(), false, 4, null));
                    }
                    ExchangeAmounts actualAmounts = exchangeAttributes.getActualAmounts();
                    C21390a baseCurrency = actualAmounts != null ? actualAmounts.getBaseCurrency() : null;
                    Double actualExchangeRate = exchangeAttributes.getActualExchangeRate();
                    AppCompatTextView appCompatTextView = binding.f159918i;
                    Pair pair = new Pair(baseCurrency, actualExchangeRate);
                    if (pair.getFirst() == null || pair.getSecond() == null) {
                        strC = null;
                    } else {
                        strC = aVar.c((C21390a) pair.getFirst(), typedCc2, typedCc, ((Number) pair.getSecond()).doubleValue());
                    }
                    if (strC == null) {
                        H.c("ConfirmedChoreograph", "Rate presentation failed. Rate: " + actualExchangeRate + ", baseCurrency: " + baseCurrency, null, 4, null);
                        strC = "-";
                    }
                    appCompatTextView.setText(strC);
                }
                binding.f159915f.setVisibility(8);
                Long fee = paymentAttributes.getFee();
                if (fee != null) {
                    binding.f159916g.setText(formatter.a(C21390a.INSTANCE.t().getCode(), fee.longValue()));
                    binding.f159915f.setVisibility(0);
                }
            }
        }

        public static void i(@NotNull m mVar, @NotNull C21408O binding, PaymentType paymentType, PaymentDescriptor paymentDescriptor) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.l(mVar, binding, paymentType, paymentDescriptor);
        }

        public static void j(@NotNull m mVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.m(mVar, binding);
        }

        public static void k(@NotNull m mVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.n(mVar, binding);
        }

        public static void l(@NotNull m mVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.o(mVar, binding);
        }

        public static void m(@NotNull m mVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.p(mVar, binding);
        }

        public static void n(@NotNull m mVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.q(mVar, binding);
        }
    }

    void a(@NotNull f1 binding, PaymentAttributes attributes, @NotNull AP.a formatter);
}