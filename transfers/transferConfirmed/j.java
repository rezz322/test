package com.fuib.android.spot.presentation.tab.transfers.transferConfirmed;

import N7.p0;
import N7.u0;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.fuib.android.spot.data.db.entities.PaymentType;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnAccount;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnAccountDetails;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnCard;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnCardDetails;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.Receiver;
import com.fuib.android.spot.data.db.entities.payments.PaymentAttributes;
import com.fuib.android.spot.data.vo.PaymentFeeRules;
import com.fuib.android.spot.presentation.common.widget.MorphingButton;
import com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.l;
import kd.C21408O;
import kd.e1;
import kd.g1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o8.C23687j;
import o8.InterfaceC23680c;
import org.jetbrains.annotations.NotNull;
import v8.C28341a;
import vY.PaymentDescriptor;

/* compiled from: CB2AChoreograph.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/j;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/l;", "LvY/f;", "descriptor", "Lcom/fuib/android/spot/data/db/entities/PaymentType;", "paymentType", "Lo8/c;", "featureConfig", "<init>", "(LvY/f;Lcom/fuib/android/spot/data/db/entities/PaymentType;Lo8/c;)V", "Lkd/O;", "binding", "Lkd/g1;", "innerBinding", "Lkd/e1;", "amountBinding", "", "o", "(Lkd/O;Lkd/g1;Lkd/e1;)V", "l", "(Lkd/O;)V", "b", "LvY/f;", "getDescriptor", "()LvY/f;", "c", "Lcom/fuib/android/spot/data/db/entities/PaymentType;", "getPaymentType", "()Lcom/fuib/android/spot/data/db/entities/PaymentType;", "d", "Lo8/c;", "getFeatureConfig", "()Lo8/c;", "LAP/a;", "e", "LAP/a;", "formatter", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCB2AChoreograph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CB2AChoreograph.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/CB2AChoreograph\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n257#2,2:67\n257#2,2:70\n257#2,2:72\n257#2,2:74\n1#3:69\n*S KotlinDebug\n*F\n+ 1 CB2AChoreograph.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/CB2AChoreograph\n*L\n35#1:67,2\n46#1:70,2\n47#1:72,2\n48#1:74,2\n*E\n"})
/* loaded from: classes3.dex */
public final class j implements l {

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final PaymentDescriptor descriptor;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final PaymentType paymentType;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC23680c featureConfig;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AP.a formatter;

    public j(@NotNull PaymentDescriptor descriptor, PaymentType paymentType, @NotNull InterfaceC23680c featureConfig) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        this.descriptor = descriptor;
        this.paymentType = paymentType;
        this.featureConfig = featureConfig;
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
    public void l(@NotNull C21408O binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        if (!((Boolean) this.featureConfig.f(C23687j.f168332a.Q2())).booleanValue()) {
            binding.f159607e.setVisibility(8);
        } else {
            binding.f159607e.setText(binding.a().getContext().getString(jz.v._5001_main_item_zsu_title));
            binding.f159607e.setVisibility(0);
        }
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
        Pair pair;
        PTROwnCard ownCard;
        PTROwnCardDetails details;
        String cardNumber;
        String str;
        PTROwnAccount ownAccount;
        String accountNumber;
        String iban;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(innerBinding, "innerBinding");
        Intrinsics.checkNotNullParameter(amountBinding, "amountBinding");
        binding.f159622t.setImageResource(p0.ic_cashback_withdrawal_success);
        binding.f159627y.setText(binding.a().getContext().getString(u0._1931_cashback_withdrawal_success_title));
        binding.f159626x.setText(binding.a().getContext().getString(u0._1932_cashback_withdrawal_success_description));
        binding.f159609g.setEnabled(false);
        MorphingButton buttonSaveAsTemplate = binding.f159609g;
        Intrinsics.checkNotNullExpressionValue(buttonSaveAsTemplate, "buttonSaveAsTemplate");
        buttonSaveAsTemplate.setVisibility(8);
        Receiver receiver = getDescriptor().getReceiver();
        if (receiver == null || (ownAccount = receiver.getOwnAccount()) == null) {
            pair = (receiver == null || (ownCard = receiver.getOwnCard()) == null || (details = ownCard.getDetails()) == null || (cardNumber = details.getCardNumber()) == null) ? null : new Pair(binding.a().getContext().getString(u0.transfers_a2a_confirmed_to_card), p(cardNumber));
        } else {
            String string = binding.a().getContext().getString(u0.transfers_a2a_confirmed_to_acc);
            PTROwnAccountDetails details2 = ownAccount.getDetails();
            if (details2 == null || (iban = details2.getIban()) == null || (accountNumber = C28341a.INSTANCE.d().b(iban)) == null) {
                PTROwnAccountDetails details3 = ownAccount.getDetails();
                accountNumber = details3 != null ? details3.getAccountNumber() : null;
            }
            pair = new Pair(string, accountNumber);
        }
        View dividerFrom = innerBinding.f159931c;
        Intrinsics.checkNotNullExpressionValue(dividerFrom, "dividerFrom");
        dividerFrom.setVisibility(8);
        AppCompatTextView textFromLabel = innerBinding.f159940l;
        Intrinsics.checkNotNullExpressionValue(textFromLabel, "textFromLabel");
        textFromLabel.setVisibility(8);
        AppCompatTextView textFromValue = innerBinding.f159941m;
        Intrinsics.checkNotNullExpressionValue(textFromValue, "textFromValue");
        textFromValue.setVisibility(8);
        innerBinding.f159947s.setText(pair != null ? (String) pair.getFirst() : null);
        AppCompatTextView appCompatTextView = innerBinding.f159948t;
        if (pair == null || (str = (String) pair.getSecond()) == null) {
            str = "";
        }
        appCompatTextView.setText(str);
        PaymentAttributes attributes = getDescriptor().getAttributes();
        AP.a aVar = this.formatter;
        PaymentFeeRules feeRules = getDescriptor().getFeeRules();
        q(amountBinding, attributes, aVar, feeRules != null ? feeRules.getPercentage() : 0.0f);
        r(binding, this.paymentType, getDescriptor());
    }

    @NotNull
    public String p(@NotNull String str) {
        return l.a.d(this, str);
    }

    public void q(@NotNull e1 e1Var, PaymentAttributes paymentAttributes, @NotNull AP.a aVar, float f11) {
        l.a.f(this, e1Var, paymentAttributes, aVar, f11);
    }

    public void r(@NotNull C21408O c21408o, PaymentType paymentType, PaymentDescriptor paymentDescriptor) {
        l.a.h(this, c21408o, paymentType, paymentDescriptor);
    }
}