package com.fuib.android.spot.presentation.tab.transfers.transferConfirmed;

import N7.u0;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.fuib.android.spot.data.db.entities.PaymentType;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnAccount;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnAccountDetails;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnCard;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnCardDetails;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.Payer;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.Receiver;
import com.fuib.android.spot.data.db.entities.payments.PaymentAttributes;
import com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.m;
import kd.C21408O;
import kd.e1;
import kd.f1;
import kd.g1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import v8.C28341a;
import vY.PaymentDescriptor;

/* compiled from: Z2AInternalChoreograph.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/u;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/m;", "LvY/f;", "descriptor", "Lcom/fuib/android/spot/data/db/entities/PaymentType;", "paymentType", "<init>", "(LvY/f;Lcom/fuib/android/spot/data/db/entities/PaymentType;)V", "Lkd/O;", "binding", "Lkd/g1;", "innerBinding", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/m$a;", "amountBinding", "", "o", "(Lkd/O;Lkd/g1;Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/m$a;)V", "b", "LvY/f;", "getDescriptor", "()LvY/f;", "c", "Lcom/fuib/android/spot/data/db/entities/PaymentType;", "getPaymentType", "()Lcom/fuib/android/spot/data/db/entities/PaymentType;", "LAP/a;", "d", "LAP/a;", "formatter", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZ2AInternalChoreograph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Z2AInternalChoreograph.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/Z2AInternalChoreograph\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"})
/* loaded from: classes3.dex */
public final class u implements m {

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final PaymentDescriptor descriptor;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final PaymentType paymentType;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AP.a formatter;

    public u(@NotNull PaymentDescriptor descriptor, PaymentType paymentType) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.descriptor = descriptor;
        this.paymentType = paymentType;
        this.formatter = new AP.a();
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.m
    public void a(@NotNull f1 f1Var, PaymentAttributes paymentAttributes, @NotNull AP.a aVar) {
        m.b.h(this, f1Var, paymentAttributes, aVar);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void b(@NotNull C21408O c21408o) {
        m.b.a(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void c(@NotNull C21408O c21408o) {
        m.b.n(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void d(@NotNull C21408O c21408o) {
        m.b.j(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void e(@NotNull C21408O c21408o) {
        m.b.m(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public boolean f() {
        return m.b.e(this);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void g(@NotNull C21408O c21408o) {
        m.b.l(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    @NotNull
    public PaymentDescriptor getDescriptor() {
        return this.descriptor;
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void i(@NotNull e1 e1Var, PaymentAttributes paymentAttributes, @NotNull AP.a aVar) {
        m.b.g(this, e1Var, paymentAttributes, aVar);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void l(@NotNull C21408O c21408o) {
        m.b.k(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    @NotNull
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public m.a k(@NotNull LayoutInflater layoutInflater, @NotNull ViewGroup viewGroup) {
        return m.b.b(this, layoutInflater, viewGroup);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    @NotNull
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public g1 j(@NotNull LayoutInflater layoutInflater, @NotNull ViewGroup viewGroup) {
        return m.b.c(this, layoutInflater, viewGroup);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void h(@NotNull C21408O binding, @NotNull g1 innerBinding, @NotNull m.a amountBinding) {
        PTROwnCard ownCard;
        PTROwnCardDetails details;
        String cardNumber;
        String accountNumber;
        PTROwnAccount ownAccount;
        PTROwnAccountDetails details2;
        PTROwnAccount ownAccount2;
        PTROwnAccountDetails details3;
        String iban;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(innerBinding, "innerBinding");
        Intrinsics.checkNotNullParameter(amountBinding, "amountBinding");
        Payer payer = getDescriptor().getPayer();
        Receiver receiver = getDescriptor().getReceiver();
        if (payer == null || (ownCard = payer.getOwnCard()) == null || (details = ownCard.getDetails()) == null || (cardNumber = details.getCardNumber()) == null) {
            return;
        }
        Pair pair = new Pair(binding.a().getContext().getString(u0.transfers_a2a_confirmed_from_card), p(cardNumber));
        String string = binding.a().getContext().getString(u0.transfers_a2a_confirmed_to_acc);
        if (receiver == null || (ownAccount2 = receiver.getOwnAccount()) == null || (details3 = ownAccount2.getDetails()) == null || (iban = details3.getIban()) == null || (accountNumber = C28341a.INSTANCE.d().b(iban)) == null) {
            accountNumber = (receiver == null || (ownAccount = receiver.getOwnAccount()) == null || (details2 = ownAccount.getDetails()) == null) ? null : details2.getAccountNumber();
        }
        Pair pair2 = new Pair(string, accountNumber);
        innerBinding.f159940l.setText((CharSequence) pair.getFirst());
        innerBinding.f159941m.setText((CharSequence) pair.getSecond());
        innerBinding.f159947s.setText((CharSequence) pair2.getFirst());
        AppCompatTextView appCompatTextView = innerBinding.f159948t;
        String str = (String) pair2.getSecond();
        if (str == null) {
            str = "";
        }
        appCompatTextView.setText(str);
        q(amountBinding, getDescriptor().getAttributes(), this.formatter);
        r(binding, this.paymentType, getDescriptor());
    }

    @NotNull
    public String p(@NotNull String str) {
        return m.b.d(this, str);
    }

    public void q(@NotNull m.a aVar, PaymentAttributes paymentAttributes, @NotNull AP.a aVar2) {
        m.b.f(this, aVar, paymentAttributes, aVar2);
    }

    public void r(@NotNull C21408O c21408o, PaymentType paymentType, PaymentDescriptor paymentDescriptor) {
        m.b.i(this, c21408o, paymentType, paymentDescriptor);
    }
}