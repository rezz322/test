package com.fuib.android.spot.presentation.tab.transfers.transferConfirmed;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.fuib.android.spot.data.db.entities.PaymentType;
import com.fuib.android.spot.data.db.entities.payments.PaymentAttributes;
import com.fuib.android.spot.presentation.tab.services.utilities.FieldsAdapterHelper;
import com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k;
import kd.C21408O;
import kd.e1;
import kd.h1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vY.PaymentDescriptor;
import wb.X;

/* compiled from: ConfirmedUtilityChoreograph.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/n;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/k;", "Lkd/h1;", "Lkd/e1;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface n extends k<h1, e1> {

    /* compiled from: ConfirmedUtilityChoreograph.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static void a(@NotNull n nVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.b(nVar, binding);
        }

        @NotNull
        public static e1 b(@NotNull n nVar, @NotNull LayoutInflater inflater, @NotNull ViewGroup parent) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            e1 e1VarInflate = e1.inflate(inflater, parent);
            Intrinsics.checkNotNullExpressionValue(e1VarInflate, "inflate(...)");
            return e1VarInflate;
        }

        @NotNull
        public static h1 c(@NotNull n nVar, @NotNull LayoutInflater inflater, @NotNull ViewGroup parent) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            Intrinsics.checkNotNullParameter(parent, "parent");
            h1 h1VarInflate = h1.inflate(inflater, parent);
            Intrinsics.checkNotNullExpressionValue(h1VarInflate, "inflate(...)");
            return h1VarInflate;
        }

        @NotNull
        public static String d(@NotNull n nVar, @NotNull String cardNumber) {
            Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
            return k.b.c(nVar, cardNumber);
        }

        public static void e(@NotNull n nVar, @NotNull e1 binding, PaymentAttributes paymentAttributes, @NotNull AP.a formatter) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(formatter, "formatter");
            k.b.k(nVar, binding, paymentAttributes, formatter);
        }

        public static void f(@NotNull n nVar, @NotNull C21408O binding, PaymentType paymentType, PaymentDescriptor paymentDescriptor) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.l(nVar, binding, paymentType, paymentDescriptor);
        }

        public static void g(@NotNull n nVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.m(nVar, binding);
        }

        public static void h(@NotNull n nVar, RecyclerView recyclerView, @NotNull X fields) {
            Intrinsics.checkNotNullParameter(fields, "fields");
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
                FieldsAdapterHelper.INSTANCE.a(recyclerView, fields);
            }
        }

        public static void i(@NotNull n nVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.n(nVar, binding);
        }

        public static void j(@NotNull n nVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.o(nVar, binding);
        }

        public static void k(@NotNull n nVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.p(nVar, binding);
        }

        public static void l(@NotNull n nVar, @NotNull C21408O binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            k.b.q(nVar, binding);
        }
    }
}