package com.fuib.android.spot.presentation.tab.transfers.transferConfirmed;

import Ma.C9607c;
import N7.u0;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.fuib.android.spot.data.db.entities.PaymentType;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnAccount;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnAccountDetails;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTRPublicService;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.Payer;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.Receiver;
import com.fuib.android.spot.data.db.entities.payments.PaymentAttributes;
import com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.l;
import kd.C21408O;
import kd.e1;
import kd.g1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import v8.C28341a;
import vY.PaymentDescriptor;

/* compiled from: A2MChoreograph.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/f;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/l;", "LvY/f;", "descriptor", "Lcom/fuib/android/spot/data/db/entities/PaymentType;", "paymentType", "<init>", "(LvY/f;Lcom/fuib/android/spot/data/db/entities/PaymentType;)V", "Lkd/O;", "binding", "Lkd/g1;", "innerBinding", "Lkd/e1;", "amountBinding", "", "o", "(Lkd/O;Lkd/g1;Lkd/e1;)V", "b", "LvY/f;", "getDescriptor", "()LvY/f;", "c", "Lcom/fuib/android/spot/data/db/entities/PaymentType;", "getPaymentType", "()Lcom/fuib/android/spot/data/db/entities/PaymentType;", "LAP/a;", "d", "LAP/a;", "formatter", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nA2MChoreograph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 A2MChoreograph.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/A2MChoreograph\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
/* loaded from: classes3.dex */
public final class f implements l {

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final PaymentDescriptor descriptor;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final PaymentType paymentType;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AP.a formatter;

    public f(@NotNull PaymentDescriptor descriptor, PaymentType paymentType) {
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
        String value;
        PTRPublicService publicService;
        PTROwnAccount ownAccount2;
        PTROwnAccountDetails details2;
        String iban;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(innerBinding, "innerBinding");
        Intrinsics.checkNotNullParameter(amountBinding, "amountBinding");
        binding.f159626x.setText(binding.a().getContext().getResources().getString(u0._45_mobile_refill_final_success));
        Payer payer = getDescriptor().getPayer();
        Receiver receiver = getDescriptor().getReceiver();
        String string = binding.a().getContext().getString(u0.transfers_a2a_confirmed_from_acc);
        if (payer == null || (ownAccount2 = payer.getOwnAccount()) == null || (details2 = ownAccount2.getDetails()) == null || (iban = details2.getIban()) == null || (accountNumber = C28341a.INSTANCE.d().b(iban)) == null) {
            accountNumber = (payer == null || (ownAccount = payer.getOwnAccount()) == null || (details = ownAccount.getDetails()) == null) ? null : details.getAccountNumber();
        }
        Pair pair = new Pair(string, accountNumber);
        String string2 = binding.a().getContext().getString(u0.transfers_a2a_confirmed_to_mobile);
        C9607c c9607c = C9607c.f30651a;
        if (receiver == null || (publicService = receiver.getPublicService()) == null || (value = publicService.getValue()) == null) {
            value = "";
        }
        Pair pair2 = TuplesKt.to(string2, c9607c.a(value));
        innerBinding.f159940l.setText((CharSequence) pair.getFirst());
        AppCompatTextView appCompatTextView = innerBinding.f159941m;
        String str = (String) pair.getSecond();
        appCompatTextView.setText(str != null ? str : "");
        innerBinding.f159947s.setText((CharSequence) pair2.getFirst());
        innerBinding.f159948t.setText((CharSequence) pair2.getSecond());
        PaymentDescriptor descriptor = getDescriptor();
        i(amountBinding, descriptor != null ? descriptor.getAttributes() : null, this.formatter);
        p(binding, this.paymentType, getDescriptor());
    }

    public void p(@NotNull C21408O c21408o, PaymentType paymentType, PaymentDescriptor paymentDescriptor) {
        l.a.h(this, c21408o, paymentType, paymentDescriptor);
    }
}