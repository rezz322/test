package com.fuib.android.spot.presentation.tab.transfers.transferConfirmed;

import N7.u0;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.fuib.android.spot.data.api.services.utility_payment.general.response.Fields;
import com.fuib.android.spot.data.db.entities.PaymentType;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnCard;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROwnCardDetails;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTRUtility;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTRUtilityDetails;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.Payer;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.Receiver;
import com.fuib.android.spot.data.db.entities.payments.PaymentAttributes;
import com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.n;
import kd.C21408O;
import kd.e1;
import kd.h1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vY.PaymentDescriptor;
import wb.X;
import wb.Y;

/* compiled from: Z2UChoreograph.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/y;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/n;", "LvY/f;", "descriptor", "Lcom/fuib/android/spot/data/db/entities/PaymentType;", "paymentType", "Lkotlin/Function1;", "", "onHistoryClick", "<init>", "(LvY/f;Lcom/fuib/android/spot/data/db/entities/PaymentType;Lkotlin/jvm/functions/Function1;)V", "Lkd/O;", "binding", "Lkd/h1;", "innerBinding", "Lkd/e1;", "amountBinding", "p", "(Lkd/O;Lkd/h1;Lkd/e1;)V", "", "f", "()Z", "b", "LvY/f;", "getDescriptor", "()LvY/f;", "c", "Lcom/fuib/android/spot/data/db/entities/PaymentType;", "getPaymentType", "()Lcom/fuib/android/spot/data/db/entities/PaymentType;", "d", "Lkotlin/jvm/functions/Function1;", "LAP/a;", "e", "LAP/a;", "formatter", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZ2UChoreograph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Z2UChoreograph.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/Z2UChoreograph\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,68:1\n257#2,2:69\n*S KotlinDebug\n*F\n+ 1 Z2UChoreograph.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/Z2UChoreograph\n*L\n31#1:69,2\n*E\n"})
/* loaded from: classes3.dex */
public final class y implements n {

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final PaymentDescriptor descriptor;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final PaymentType paymentType;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Function1<Unit, Unit> onHistoryClick;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AP.a formatter;

    /* JADX WARN: Multi-variable type inference failed */
    public y(@NotNull PaymentDescriptor descriptor, PaymentType paymentType, @NotNull Function1<? super Unit, Unit> onHistoryClick) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(onHistoryClick, "onHistoryClick");
        this.descriptor = descriptor;
        this.paymentType = paymentType;
        this.onHistoryClick = onHistoryClick;
        this.formatter = new AP.a();
    }

    public static final Unit q(y yVar, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1<Unit, Unit> function1 = yVar.onHistoryClick;
        Unit unit = Unit.INSTANCE;
        function1.invoke(unit);
        return unit;
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void b(@NotNull C21408O c21408o) {
        n.a.a(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void c(@NotNull C21408O c21408o) {
        n.a.l(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void d(@NotNull C21408O c21408o) {
        n.a.g(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void e(@NotNull C21408O c21408o) {
        n.a.k(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public boolean f() {
        return true;
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void g(@NotNull C21408O c21408o) {
        n.a.j(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    @NotNull
    public PaymentDescriptor getDescriptor() {
        return this.descriptor;
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void i(@NotNull e1 e1Var, PaymentAttributes paymentAttributes, @NotNull AP.a aVar) {
        n.a.e(this, e1Var, paymentAttributes, aVar);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    public void l(@NotNull C21408O c21408o) {
        n.a.i(this, c21408o);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    @NotNull
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public e1 k(@NotNull LayoutInflater layoutInflater, @NotNull ViewGroup viewGroup) {
        return n.a.b(this, layoutInflater, viewGroup);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    @NotNull
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public h1 j(@NotNull LayoutInflater layoutInflater, @NotNull ViewGroup viewGroup) {
        return n.a.c(this, layoutInflater, viewGroup);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public void h(@NotNull C21408O binding, @NotNull h1 innerBinding, @NotNull e1 amountBinding) {
        PTROwnCard ownCard;
        PTROwnCardDetails details;
        String cardNumber;
        String category;
        X x11;
        PTRUtility utility;
        PTRUtilityDetails details2;
        Fields userInfo;
        PTRUtility utility2;
        PTRUtilityDetails details3;
        Integer categoryIconResId;
        PTRUtility utility3;
        PTRUtilityDetails details4;
        String serviceName;
        PTRUtility utility4;
        PTRUtilityDetails details5;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(innerBinding, "innerBinding");
        Intrinsics.checkNotNullParameter(amountBinding, "amountBinding");
        binding.f159626x.setText(binding.a().getContext().getResources().getString(u0._45_mobile_refill_final_success));
        Group groupGetBill = binding.f159616n;
        Intrinsics.checkNotNullExpressionValue(groupGetBill, "groupGetBill");
        groupGetBill.setVisibility(0);
        TextView tvLinkHistory = binding.f159598A;
        Intrinsics.checkNotNullExpressionValue(tvLinkHistory, "tvLinkHistory");
        com.fuib.android.spot.core_ui.ext.e.b(tvLinkHistory, new Function1() { // from class: dR.B
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.y.q(this.f143297a, (View) obj);
            }
        });
        Receiver receiver = getDescriptor().getReceiver();
        Payer payer = getDescriptor().getPayer();
        i(amountBinding, getDescriptor().getAttributes(), this.formatter);
        if (payer == null || (ownCard = payer.getOwnCard()) == null || (details = ownCard.getDetails()) == null || (cardNumber = details.getCardNumber()) == null) {
            return;
        }
        Pair pair = new Pair(binding.a().getContext().getString(u0.transfers_a2a_confirmed_from_card), r(cardNumber));
        innerBinding.f159967d.setText((CharSequence) pair.getFirst());
        innerBinding.f159968e.setText((CharSequence) pair.getSecond());
        AppCompatTextView appCompatTextView = innerBinding.f159969f;
        String str = "";
        if (receiver == null || (utility4 = receiver.getUtility()) == null || (details5 = utility4.getDetails()) == null || (category = details5.getCategory()) == null) {
            category = "";
        }
        appCompatTextView.setText(category);
        AppCompatTextView appCompatTextView2 = innerBinding.f159971h;
        if (receiver != null && (utility3 = receiver.getUtility()) != null && (details4 = utility3.getDetails()) != null && (serviceName = details4.getServiceName()) != null) {
            str = serviceName;
        }
        appCompatTextView2.setText(str);
        if (receiver != null && (utility2 = receiver.getUtility()) != null && (details3 = utility2.getDetails()) != null && (categoryIconResId = details3.getCategoryIconResId()) != null) {
            innerBinding.f159973j.setImageResource(categoryIconResId.intValue());
        }
        RecyclerView recyclerView = innerBinding.f159970g;
        if (receiver == null || (utility = receiver.getUtility()) == null || (details2 = utility.getDetails()) == null || (userInfo = details2.getUserInfo()) == null || (x11 = Y.b(userInfo)) == null) {
            x11 = new X();
        }
        t(recyclerView, x11);
        s(binding, this.paymentType, getDescriptor());
    }

    @NotNull
    public String r(@NotNull String str) {
        return n.a.d(this, str);
    }

    public void s(@NotNull C21408O c21408o, PaymentType paymentType, PaymentDescriptor paymentDescriptor) {
        n.a.f(this, c21408o, paymentType, paymentDescriptor);
    }

    public void t(RecyclerView recyclerView, @NotNull X x11) {
        n.a.h(this, recyclerView, x11);
    }
}