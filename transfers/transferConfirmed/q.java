package com.fuib.android.spot.presentation.tab.transfers.transferConfirmed;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.fuib.android.spot.data.db.entities.PaymentType;
import com.fuib.android.spot.data.db.entities.payments.PaymentAttributes;
import com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.l;
import kd.C21408O;
import kd.e1;
import kd.g1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vY.PaymentDescriptor;

/* compiled from: P2PChoreograph.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/q;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/l;", "LvY/f;", "descriptor", "Lcom/fuib/android/spot/data/db/entities/PaymentType;", "paymentType", "<init>", "(LvY/f;Lcom/fuib/android/spot/data/db/entities/PaymentType;)V", "Lkd/O;", "binding", "Lkd/g1;", "innerBinding", "Lkd/e1;", "amountBinding", "", "o", "(Lkd/O;Lkd/g1;Lkd/e1;)V", "b", "LvY/f;", "getDescriptor", "()LvY/f;", "c", "Lcom/fuib/android/spot/data/db/entities/PaymentType;", "getPaymentType", "()Lcom/fuib/android/spot/data/db/entities/PaymentType;", "LAP/a;", "d", "LAP/a;", "formatter", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nP2PChoreograph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 P2PChoreograph.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/P2PChoreograph\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
/* loaded from: classes3.dex */
public final class q implements l {

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final PaymentDescriptor descriptor;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final PaymentType paymentType;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AP.a formatter;

    public q(@NotNull PaymentDescriptor descriptor, PaymentType paymentType) {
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

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041  */
    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(@org.jetbrains.annotations.NotNull kd.C21408O r11, @org.jetbrains.annotations.NotNull kd.g1 r12, @org.jetbrains.annotations.NotNull kd.e1 r13) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.q.h(kd.O, kd.g1, kd.e1):void");
    }

    @NotNull
    public String p(@NotNull String str) {
        return l.a.d(this, str);
    }

    public void q(@NotNull C21408O c21408o, PaymentType paymentType, PaymentDescriptor paymentDescriptor) {
        l.a.h(this, c21408o, paymentType, paymentDescriptor);
    }
}