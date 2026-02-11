package com.fuib.android.spot.presentation.tab.transfers.transferConfirmed;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.fuib.android.spot.data.db.entities.PaymentType;
import com.fuib.android.spot.data.db.entities.payments.PaymentAttributes;
import com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k;
import kd.C21408O;
import kd.e1;
import kd.g1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vY.PaymentDescriptor;

/* compiled from: ConfirmedChoreograph.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/l;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/k;", "Lkd/g1;", "Lkd/e1;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface l extends k<g1, e1> {

    /* compiled from: ConfirmedChoreograph.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static void a(@NotNull l lVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.b(lVar, binding);
        }

        @NotNull
        public static e1 b(@NotNull l lVar, @NotNull LayoutInflater inflater, @NotNull ViewGroup parent) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            e1 e1VarInflate = e1.inflate(inflater, parent);
            Intrinsics.checkNotNullExpressionValue(e1VarInflate, "inflate(...)");
            return e1VarInflate;
        }

        @NotNull
        public static g1 c(@NotNull l lVar, @NotNull LayoutInflater inflater, @NotNull ViewGroup parent) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            g1 g1VarInflate = g1.inflate(inflater, parent);
            Intrinsics.checkNotNullExpressionValue(g1VarInflate, "inflate(...)");
            return g1VarInflate;
        }

        @NotNull
        public static String d(@NotNull l lVar, @NotNull String cardNumber) {
            Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
            return k.b.c(lVar, cardNumber);
        }

        public static boolean e(@NotNull l lVar) {
            return k.b.f(lVar);
        }

        public static void f(@NotNull l lVar, @NotNull e1 binding, PaymentAttributes paymentAttributes, @NotNull AP.a formatter, float f11) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(formatter, "formatter");
            k.b.j(lVar, binding, paymentAttributes, formatter, f11);
        }

        public static void g(@NotNull l lVar, @NotNull e1 binding, PaymentAttributes paymentAttributes, @NotNull AP.a formatter) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(formatter, "formatter");
            k.b.k(lVar, binding, paymentAttributes, formatter);
        }

        public static void h(@NotNull l lVar, @NotNull C21408O binding, PaymentType paymentType, PaymentDescriptor paymentDescriptor) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.l(lVar, binding, paymentType, paymentDescriptor);
        }

        public static void i(@NotNull l lVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.m(lVar, binding);
        }

        public static void j(@NotNull l lVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.n(lVar, binding);
        }

        public static void k(@NotNull l lVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.o(lVar, binding);
        }

        public static void l(@NotNull l lVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.p(lVar, binding);
        }

        public static void m(@NotNull l lVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.q(lVar, binding);
        }
    }
}