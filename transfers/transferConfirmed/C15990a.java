package com.fuib.android.spot.presentation.tab.transfers.transferConfirmed;

import N7.u0;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.fuib.android.spot.data.db.entities.PaymentType;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROtherBankAccount;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnAccount;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnAccountDetails;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.Payer;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.Receiver;
import com.fuib.android.spot.data.db.entities.payments.PaymentAttributes;
import com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.l;
import kd.C21408O;
import kd.e1;
import kd.g1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import v8.C28341a;
import vY.PaymentDescriptor;

/* compiled from: A2AExternalChoreograph.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/a;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/l;", "LvY/f;", "descriptor", "Lcom/fuib/android/spot/data/db/entities/PaymentType;", "paymentType", "<init>", "(LvY/f;Lcom/fuib/android/spot/data/db/entities/PaymentType;)V", "Lkd/O;", "binding", "Lkd/g1;", "innerBinding", "Lkd/e1;", "amountBinding", "", "o", "(Lkd/O;Lkd/g1;Lkd/e1;)V", "b", "LvY/f;", "getDescriptor", "()LvY/f;", "c", "Lcom/fuib/android/spot/data/db/entities/PaymentType;", "getPaymentType", "()Lcom/fuib/android/spot/data/db/entities/PaymentType;", "LAP/a;", "d", "LAP/a;", "formatter", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nA2AExternalChoreograph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 A2AExternalChoreograph.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/A2AExternalChoreograph\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n1#2:70\n*E\n"})
/* renamed from: com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C15990a implements l {

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final PaymentDescriptor descriptor;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final PaymentType paymentType;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AP.a formatter;

    public C15990a(@NotNull PaymentDescriptor descriptor, PaymentType paymentType) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.descriptor = descriptor;
        this.paymentType = paymentType;
        this.formatter = new AP.a();
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void b(@NotNull C21408O c21408o) {
        l.a.a(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void c(@NotNull C21408O c21408o) {
        l.a.m(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void d(@NotNull C21408O c21408o) {
        l.a.i(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void e(@NotNull C21408O c21408o) {
        l.a.l(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public boolean f() {
        return l.a.e(this);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void g(@NotNull C21408O c21408o) {
        l.a.k(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    @NotNull
    public PaymentDescriptor getDescriptor() {
        return this.descriptor;
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void i(@NotNull e1 e1Var, PaymentAttributes paymentAttributes, @NotNull AP.a aVar) {
        l.a.g(this, e1Var, paymentAttributes, aVar);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void l(@NotNull C21408O c21408o) {
        l.a.j(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    @NotNull
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public e1 k(@NotNull LayoutInflater layoutInflater, @NotNull ViewGroup viewGroup) {
        return l.a.b(this, layoutInflater, viewGroup);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    @NotNull
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public g1 j(@NotNull LayoutInflater layoutInflater, @NotNull ViewGroup viewGroup) {
        return l.a.c(this, layoutInflater, viewGroup);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void h(@NotNull C21408O binding, @NotNull g1 innerBinding, @NotNull e1 amountBinding) {
        String accountNumber;
        PTROwnAccount ownAccount;
        PTROwnAccountDetails details;
        String number;
        PTROtherBankAccount otherBankAccount;
        PTROtherBankAccount otherBankAccount2;
        PTROtherBankAccount otherBankAccount3;
        PTROtherBankAccount otherBankAccount4;
        PTROtherBankAccount otherBankAccount5;
        PTROtherBankAccount otherBankAccount6;
        PTROtherBankAccount otherBankAccount7;
        PTROtherBankAccount otherBankAccount8;
        PTROtherBankAccount otherBankAccount9;
        String iban;
        PTROwnAccount ownAccount2;
        PTROwnAccountDetails details2;
        String iban2;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(innerBinding, "innerBinding");
        Intrinsics.checkNotNullParameter(amountBinding, "amountBinding");
        Payer payer = getDescriptor().getPayer();
        Receiver receiver = getDescriptor().getReceiver();
        String string = binding.a().getContext().getString(u0.transfers_a2a_confirmed_from_acc);
        String passport = null;
        if (payer == null || (ownAccount2 = payer.getOwnAccount()) == null || (details2 = ownAccount2.getDetails()) == null || (iban2 = details2.getIban()) == null || (accountNumber = C28341a.INSTANCE.d().b(iban2)) == null) {
            accountNumber = (payer == null || (ownAccount = payer.getOwnAccount()) == null || (details = ownAccount.getDetails()) == null) ? null : details.getAccountNumber();
        }
        Pair pair = new Pair(string, accountNumber);
        String string2 = binding.a().getContext().getString(u0.transfers_a2a_confirmed_to_acc);
        if (receiver == null || (otherBankAccount9 = receiver.getOtherBankAccount()) == null || (iban = otherBankAccount9.getIban()) == null || (number = C28341a.INSTANCE.d().b(iban)) == null) {
            number = (receiver == null || (otherBankAccount = receiver.getOtherBankAccount()) == null) ? null : otherBankAccount.getNumber();
        }
        Pair pair2 = new Pair(string2, number);
        AppCompatTextView appCompatTextView = innerBinding.f159940l;
        String str = (String) pair.getFirst();
        if (str == null) {
            str = "";
        }
        appCompatTextView.setText(str);
        AppCompatTextView appCompatTextView2 = innerBinding.f159941m;
        String str2 = (String) pair.getSecond();
        if (str2 == null) {
            str2 = "";
        }
        appCompatTextView2.setText(str2);
        AppCompatTextView appCompatTextView3 = innerBinding.f159947s;
        String str3 = (String) pair2.getFirst();
        if (str3 == null) {
            str3 = "";
        }
        appCompatTextView3.setText(str3);
        AppCompatTextView appCompatTextView4 = innerBinding.f159948t;
        String str4 = (String) pair2.getSecond();
        appCompatTextView4.setText(str4 != null ? str4 : "");
        i(amountBinding, getDescriptor().getAttributes(), this.formatter);
        innerBinding.f159942n.setText((receiver == null || (otherBankAccount8 = receiver.getOtherBankAccount()) == null) ? null : otherBankAccount8.getBankCode());
        innerBinding.f159946r.setText((receiver == null || (otherBankAccount7 = receiver.getOtherBankAccount()) == null) ? null : otherBankAccount7.getReceiver());
        innerBinding.f159944p.setText((receiver == null || (otherBankAccount6 = receiver.getOtherBankAccount()) == null) ? null : otherBankAccount6.getPurpose());
        innerBinding.f159935g.setVisibility(((receiver == null || (otherBankAccount5 = receiver.getOtherBankAccount()) == null) ? null : otherBankAccount5.getIban()) == null ? 0 : 8);
        innerBinding.f159942n.setVisibility(((receiver == null || (otherBankAccount4 = receiver.getOtherBankAccount()) == null) ? null : otherBankAccount4.getIban()) == null ? 0 : 8);
        innerBinding.f159939k.setVisibility(0);
        innerBinding.f159946r.setVisibility(0);
        innerBinding.f159937i.setVisibility(0);
        innerBinding.f159944p.setVisibility(0);
        innerBinding.f159933e.setVisibility(0);
        innerBinding.f159945q.setText((receiver == null || (otherBankAccount3 = receiver.getOtherBankAccount()) == null) ? null : otherBankAccount3.getTaxId());
        innerBinding.f159938j.setVisibility(0);
        innerBinding.f159945q.setVisibility(0);
        if (receiver != null && (otherBankAccount2 = receiver.getOtherBankAccount()) != null) {
            passport = otherBankAccount2.getPassport();
        }
        if (!(passport == null || passport.length() == 0)) {
            innerBinding.f159943o.setText(passport);
            innerBinding.f159936h.setVisibility(0);
            innerBinding.f159943o.setVisibility(0);
        }
        p(binding, this.paymentType, getDescriptor());
    }

    public void p(@NotNull C21408O c21408o, PaymentType paymentType, PaymentDescriptor paymentDescriptor) {
        l.a.h(this, c21408o, paymentType, paymentDescriptor);
    }
}