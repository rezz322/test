package com.fuib.android.spot.presentation.tab.transfers.selectAmount;

import RQ.ViewPolicy;
import android.content.Context;
import androidx.view.C14431E;
import androidx.view.C14433G;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.core_transport.EnumC15715n;
import com.fuib.android.spot.data.api.notification.NotificationsService;
import com.fuib.android.spot.data.db.entities.PaymentState;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnCard;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnCardDetails;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTRPublicService;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.Payer;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PaymentInstrument;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.Receiver;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.ReceiverInstrument;
import com.fuib.android.spot.data.db.entities.payments.PaymentAmountState;
import com.fuib.android.spot.data.db.entities.payments.PaymentAttributes;
import com.fuib.android.spot.data.vo.PaymentFeeRules;
import com.fuib.android.spot.data.vo.PaymentLimits;
import com.fuib.android.spot.presentation.tab.transfers.selectAmount.AmountLimitsValidator;
import eR.C17335e;
import gR.D0;
import k8.d;
import kb.C21390a;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import q8.EnumC24877b;
import vY.PaymentDescriptor;
import vY.l;
import vb.C28524g;
import x8.InterfaceC29796a;

/* compiled from: AmountSelectorViewModel.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u000e¢\u0006\u0004\b!\u0010\u0010J\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010\u0010J\u000f\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u000e¢\u0006\u0004\b&\u0010\u0010J\u000f\u0010'\u001a\u00020\u000eH\u0002¢\u0006\u0004\b'\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u001cR\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001a068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R$\u0010B\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010D\u001a\u0004\u0018\u00010\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010?¨\u0006E"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/a;", "LLP/a;", "Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountLimitsValidator;", "amountLimitsValidator", "LgR/D0;", "gateway", "Lvb/g;", "feeCalculatorMobile", "Lcom/fuib/android/spot/data/api/notification/NotificationsService;", "notificationsService", "Lx8/a;", "analytic", "<init>", "(Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountLimitsValidator;LgR/D0;Lvb/g;Lcom/fuib/android/spot/data/api/notification/NotificationsService;Lx8/a;)V", "", "D", "()V", "Landroid/content/Context;", "context", "", "z", "(Landroid/content/Context;)Ljava/lang/String;", "LRQ/q;", "M", "()LRQ/q;", "Landroidx/lifecycle/G;", "", "J", "()Landroidx/lifecycle/G;", "F", "Lcom/fuib/android/spot/data/db/entities/paymentToReceiver/PaymentInstrument;", "H", "()Lcom/fuib/android/spot/data/db/entities/paymentToReceiver/PaymentInstrument;", "P", "O", "Lcom/fuib/android/spot/core_transport/n;", "G", "()Lcom/fuib/android/spot/core_transport/n;", "L", "N", "e", "Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountLimitsValidator;", "f", "LgR/D0;", "g", "Lvb/g;", "h", "Lcom/fuib/android/spot/data/api/notification/NotificationsService;", "i", "Lx8/a;", "j", "Landroidx/lifecycle/G;", "getInput", "input", "Landroidx/lifecycle/E;", "k", "Landroidx/lifecycle/E;", "getCommission", "()Landroidx/lifecycle/E;", "commission", "l", "Ljava/lang/String;", "getCc", "()Ljava/lang/String;", "setCc", "(Ljava/lang/String;)V", "cc", "I", "receiverCardId", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAmountSelectorViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AmountSelectorViewModel.kt\ncom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountSelectorViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Currency.kt\ncom/fuib/android/spot/common_types/Currency$Companion\n*L\n1#1,130:1\n1#2:131\n66#3:132\n65#3:133\n*S KotlinDebug\n*F\n+ 1 AmountSelectorViewModel.kt\ncom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountSelectorViewModel\n*L\n75#1:132\n75#1:133\n*E\n"})
/* loaded from: classes3.dex */
public final class a extends LP.a {

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AmountLimitsValidator amountLimitsValidator;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final D0 gateway;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C28524g feeCalculatorMobile;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final NotificationsService notificationsService;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC29796a analytic;

    /* renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C14433G<Long> input;

    /* renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C14431E<Long> commission;

    /* renamed from: l, reason: collision with root package name and from kotlin metadata */
    public String cc;

    /* compiled from: AmountSelectorViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.selectAmount.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C4057a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.ACCOUNT_CARD_DETAILS_TOP_UP_FROM_MINIMUM_PAYMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PaymentInstrument.values().length];
            try {
                iArr2[PaymentInstrument.EXTERNAL_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[PaymentInstrument.PAYMENT_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: AmountSelectorViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132293a;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132293a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132293a.invoke(obj);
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
            return this.f132293a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public a(@NotNull AmountLimitsValidator amountLimitsValidator, @NotNull D0 gateway, @NotNull C28524g feeCalculatorMobile, @NotNull NotificationsService notificationsService, @NotNull InterfaceC29796a analytic) {
        PaymentAttributes attributes;
        Intrinsics.checkNotNullParameter(amountLimitsValidator, "amountLimitsValidator");
        Intrinsics.checkNotNullParameter(gateway, "gateway");
        Intrinsics.checkNotNullParameter(feeCalculatorMobile, "feeCalculatorMobile");
        Intrinsics.checkNotNullParameter(notificationsService, "notificationsService");
        Intrinsics.checkNotNullParameter(analytic, "analytic");
        this.amountLimitsValidator = amountLimitsValidator;
        this.gateway = gateway;
        this.feeCalculatorMobile = feeCalculatorMobile;
        this.notificationsService = notificationsService;
        this.analytic = analytic;
        C14433G<Long> c14433g = new C14433G<>();
        this.input = c14433g;
        C14431E<Long> c14431e = new C14431E<>();
        this.commission = c14431e;
        c14433g.setValue(0L);
        PaymentDescriptor descriptor = gateway.getDescriptor();
        String cc2 = null;
        if (descriptor != null && (feeRules = descriptor.getFeeRules()) != null) {
            final PaymentFeeRules feeRules = gateway.w() ? null : feeRules;
            if (feeRules != null) {
                c14431e.m(c14433g, new b(new Function1() { // from class: RQ.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return com.fuib.android.spot.presentation.tab.transfers.selectAmount.a.K(this.f48101a, feeRules, (Long) obj);
                    }
                }));
            }
        }
        PaymentDescriptor descriptor2 = gateway.getDescriptor();
        if (descriptor2 != null && (attributes = descriptor2.getAttributes()) != null) {
            cc2 = attributes.getCc();
        }
        this.cc = cc2;
    }

    public static final Unit K(a aVar, PaymentFeeRules paymentFeeRules, Long l11) {
        if (l11 != null) {
            aVar.commission.setValue(Long.valueOf(aVar.feeCalculatorMobile.c(paymentFeeRules, l11.longValue())));
        }
        return Unit.INSTANCE;
    }

    @Override // LP.a
    public void D() {
        super.D();
        this.notificationsService.notifyForm(EnumC15715n.TRANSFER_AMOUNT_105);
    }

    @NotNull
    public final C14433G<Long> F() {
        return this.commission;
    }

    public final EnumC15715n G() {
        return this.gateway.n(EnumC15715n.TRANSFER_AMOUNT_105);
    }

    public final PaymentInstrument H() {
        Payer payer;
        PaymentDescriptor descriptor = this.gateway.getDescriptor();
        if (descriptor == null || (payer = descriptor.getPayer()) == null) {
            return null;
        }
        return payer.getInstrument();
    }

    public final String I() {
        Receiver receiver;
        PTROwnCard ownCard;
        PaymentDescriptor descriptor = this.gateway.getDescriptor();
        if (descriptor == null || (receiver = descriptor.getReceiver()) == null || (ownCard = receiver.getOwnCard()) == null) {
            return null;
        }
        return ownCard.getCardId();
    }

    @NotNull
    public final C14433G<Long> J() {
        return this.input;
    }

    public final void L() {
        this.gateway.M(EnumC15715n.TRANSFER_AMOUNT_105);
    }

    @NotNull
    public final ViewPolicy M() {
        Receiver receiver;
        PaymentAttributes attributes;
        Receiver receiver2;
        Payer payer;
        Receiver receiver3;
        PTROwnCard ownCard;
        PTROwnCardDetails details;
        PaymentAmountState paymentAmountStateF = this.gateway.f();
        Intrinsics.checkNotNull(paymentAmountStateF);
        PaymentDescriptor descriptor = this.gateway.getDescriptor();
        PTRPublicService publicService = null;
        EnumC24877b enumC24877bA = EnumC24877b.INSTANCE.a((descriptor == null || (receiver3 = descriptor.getReceiver()) == null || (ownCard = receiver3.getOwnCard()) == null || (details = ownCard.getDetails()) == null) ? null : details.getAccountType());
        PaymentInstrument instrument = (descriptor == null || (payer = descriptor.getPayer()) == null) ? null : payer.getInstrument();
        ReceiverInstrument instrument2 = (descriptor == null || (receiver2 = descriptor.getReceiver()) == null) ? null : receiver2.getInstrument();
        Long firstSuggestion = paymentAmountStateF.getFirstSuggestion();
        Long secondSuggestion = paymentAmountStateF.getSecondSuggestion();
        String suggestionsValue = paymentAmountStateF.getSuggestionsValue();
        Long topAmountLimit = paymentAmountStateF.getTopAmountLimit();
        Long bottomAmountLimit = paymentAmountStateF.getBottomAmountLimit();
        String cc2 = paymentAmountStateF.getCc();
        if (cc2 == null) {
            cc2 = C21390a.INSTANCE.t().w();
        }
        String str = cc2;
        Long availableAmount = paymentAmountStateF.getAvailableAmount();
        Boolean boolValueOf = Boolean.valueOf(paymentAmountStateF.getIsSrcCardKnown());
        Long amount = (descriptor == null || (attributes = descriptor.getAttributes()) == null) ? null : attributes.getAmount();
        if (descriptor != null && (receiver = descriptor.getReceiver()) != null) {
            publicService = receiver.getPublicService();
        }
        return new ViewPolicy(instrument, instrument2, firstSuggestion, secondSuggestion, suggestionsValue, topAmountLimit, bottomAmountLimit, str, availableAmount, boolValueOf, amount, publicService, enumC24877bA);
    }

    public final void N() {
        String strI = I();
        if (strI == null) {
            return;
        }
        PaymentInstrument paymentInstrumentH = H();
        int i11 = paymentInstrumentH == null ? -1 : C4057a.$EnumSwitchMapping$1[paymentInstrumentH.ordinal()];
        if (i11 == 1 || i11 == 2) {
            this.analytic.V(strI);
        } else {
            this.analytic.o1(strI);
        }
    }

    public final void O() {
        PaymentDescriptor descriptor = this.gateway.getDescriptor();
        l paymentStartPoint = descriptor != null ? descriptor.getPaymentStartPoint() : null;
        if ((paymentStartPoint == null ? -1 : C4057a.$EnumSwitchMapping$0[paymentStartPoint.ordinal()]) == 1) {
            d.Companion.o(d.INSTANCE, d.b.CC_TRANSFER_AMOUNT, d.f.ENTER_POINT_MINIMUM_PAYMENT, null, 4, null);
        }
        this.gateway.S();
        D0.s0(this.gateway, this.cc, null, null, null, null, null, this.commission.getValue(), this.input.getValue(), PaymentState.NEW, null, null, null, null, null, null, null, null, null, null, null, null, 2096702, null);
        N();
    }

    public final void P() throws AmountLimitsValidator.OutOfMinLimit, AmountLimitsValidator.OutOfMaxLimit, AmountLimitsValidator.WrongLimits {
        PaymentLimits limits;
        Long max;
        PaymentLimits limits2;
        Long min;
        AmountLimitsValidator amountLimitsValidator = this.amountLimitsValidator;
        Long value = this.input.getValue();
        long jLongValue = value != null ? value.longValue() : 0L;
        PaymentDescriptor descriptor = this.gateway.getDescriptor();
        long jLongValue2 = (descriptor == null || (limits2 = descriptor.getLimits()) == null || (min = limits2.getMin()) == null) ? 0L : min.longValue();
        PaymentDescriptor descriptor2 = this.gateway.getDescriptor();
        amountLimitsValidator.a(jLongValue, jLongValue2, (descriptor2 == null || (limits = descriptor2.getLimits()) == null || (max = limits.getMax()) == null) ? LongCompanionObject.MAX_VALUE : max.longValue());
    }

    @Override // LP.a
    @NotNull
    public String z(Context context) {
        return C17335e.INSTANCE.b(context, this.gateway.getDescriptor(), EnumC15715n.TRANSFER_AMOUNT_105);
    }
}