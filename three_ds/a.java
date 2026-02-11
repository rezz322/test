package com.fuib.android.spot.presentation.tab.three_ds;

import N7.u0;
import android.app.Activity;
import android.content.DialogInterface;
import android.widget.Button;
import androidx.appcompat.app.DialogInterfaceC14221a;
import com.fuib.android.spot.presentation.common.util.C15987s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThreeDsDialogsDelegate.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\r\u0010\fJ-\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0003R$\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/three_ds/a;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "Lkotlin/Function1;", "Lcom/fuib/android/spot/presentation/tab/three_ds/a$a;", "", "callback", "Landroidx/appcompat/app/a;", "q", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)Landroidx/appcompat/app/a;", "m", "j", "i", "a", "Landroidx/appcompat/app/a;", "getDialog", "()Landroidx/appcompat/app/a;", "setDialog", "(Landroidx/appcompat/app/a;)V", "dialog", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    public DialogInterfaceC14221a dialog;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ThreeDsDialogsDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/three_ds/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "MAIN_ACTION", "SEND_SMS", "CANCEL_OPERATION", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.three_ds.a$a, reason: collision with other inner class name */
    public static final class EnumC4055a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC4055a[] $VALUES;
        public static final EnumC4055a MAIN_ACTION = new EnumC4055a("MAIN_ACTION", 0);
        public static final EnumC4055a SEND_SMS = new EnumC4055a("SEND_SMS", 1);
        public static final EnumC4055a CANCEL_OPERATION = new EnumC4055a("CANCEL_OPERATION", 2);

        private static final /* synthetic */ EnumC4055a[] $values() {
            return new EnumC4055a[]{MAIN_ACTION, SEND_SMS, CANCEL_OPERATION};
        }

        static {
            EnumC4055a[] enumC4055aArr$values = $values();
            $VALUES = enumC4055aArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(enumC4055aArr$values);
        }

        private EnumC4055a(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<EnumC4055a> getEntries() {
            return $ENTRIES;
        }

        public static EnumC4055a valueOf(String str) {
            return (EnumC4055a) Enum.valueOf(EnumC4055a.class, str);
        }

        public static EnumC4055a[] values() {
            return (EnumC4055a[]) $VALUES.clone();
        }
    }

    public static final void k(Function1 function1, DialogInterface dialogInterface, int i11) {
        function1.invoke(EnumC4055a.SEND_SMS);
    }

    public static final void l(Function1 function1, DialogInterface dialogInterface, int i11) {
        function1.invoke(EnumC4055a.CANCEL_OPERATION);
    }

    public static final void n(Function1 function1, DialogInterface dialogInterface, int i11) {
        function1.invoke(EnumC4055a.MAIN_ACTION);
    }

    public static final void o(Function1 function1, DialogInterface dialogInterface, int i11) {
        function1.invoke(EnumC4055a.SEND_SMS);
    }

    public static final void p(Function1 function1, DialogInterface dialogInterface, int i11) {
        function1.invoke(EnumC4055a.CANCEL_OPERATION);
    }

    public static final void r(Function1 function1, DialogInterface dialogInterface, int i11) {
        function1.invoke(EnumC4055a.MAIN_ACTION);
    }

    public static final void s(Function1 function1, DialogInterface dialogInterface, int i11) {
        function1.invoke(EnumC4055a.SEND_SMS);
    }

    public static final void t(Function1 function1, DialogInterface dialogInterface, int i11) {
        function1.invoke(EnumC4055a.CANCEL_OPERATION);
    }

    public final void i() {
        DialogInterfaceC14221a dialogInterfaceC14221a = this.dialog;
        if (dialogInterfaceC14221a != null) {
            dialogInterfaceC14221a.dismiss();
        }
        this.dialog = null;
    }

    public final DialogInterfaceC14221a j(Activity activity, @NotNull final Function1<? super EnumC4055a, Unit> callback) {
        Button buttonK;
        Button buttonK2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity == null) {
            return null;
        }
        DialogInterfaceC14221a dialogInterfaceC14221a = this.dialog;
        if (dialogInterfaceC14221a != null) {
            dialogInterfaceC14221a.dismiss();
        }
        this.dialog = null;
        DialogInterfaceC14221a.C1368a c1368aL = C15987s.f131562a.l(activity);
        c1368aL.t(u0._459_3ds_confirmation_bio_failed_to_confirm_title);
        c1368aL.h(u0._458_3ds_confirmation_bio_failed_to_confirm_body);
        c1368aL.p(u0._435_3ds_confirmation_send_pass_sms, new DialogInterface.OnClickListener() { // from class: NQ.Z
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.fuib.android.spot.presentation.tab.three_ds.a.k(callback, dialogInterface, i11);
            }
        });
        c1368aL.j(u0._436_3ds_confirmation_cancel_operation, new DialogInterface.OnClickListener() { // from class: NQ.a0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.fuib.android.spot.presentation.tab.three_ds.a.l(callback, dialogInterface, i11);
            }
        });
        c1368aL.d(false);
        DialogInterfaceC14221a dialogInterfaceC14221aA = c1368aL.a();
        this.dialog = dialogInterfaceC14221aA;
        if (dialogInterfaceC14221aA != null) {
            dialogInterfaceC14221aA.show();
        }
        DialogInterfaceC14221a dialogInterfaceC14221a2 = this.dialog;
        if (dialogInterfaceC14221a2 != null && (buttonK2 = dialogInterfaceC14221a2.k(-1)) != null) {
            buttonK2.setAllCaps(false);
        }
        DialogInterfaceC14221a dialogInterfaceC14221a3 = this.dialog;
        if (dialogInterfaceC14221a3 != null && (buttonK = dialogInterfaceC14221a3.k(-2)) != null) {
            buttonK.setAllCaps(false);
        }
        return this.dialog;
    }

    public final DialogInterfaceC14221a m(Activity activity, @NotNull final Function1<? super EnumC4055a, Unit> callback) {
        Button buttonK;
        Button buttonK2;
        Button buttonK3;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity == null) {
            return null;
        }
        DialogInterfaceC14221a dialogInterfaceC14221a = this.dialog;
        if (dialogInterfaceC14221a != null) {
            dialogInterfaceC14221a.dismiss();
        }
        this.dialog = null;
        DialogInterfaceC14221a.C1368a c1368aL = C15987s.f131562a.l(activity);
        c1368aL.t(u0._444_3ds_confirmation_configure_biometry_header);
        c1368aL.h(u0._433_3ds_confirmation_configure_biometry);
        c1368aL.p(u0._434_3ds_confirmation_to_settings, new DialogInterface.OnClickListener() { // from class: NQ.T
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.fuib.android.spot.presentation.tab.three_ds.a.n(callback, dialogInterface, i11);
            }
        });
        c1368aL.j(u0._435_3ds_confirmation_send_pass_sms, new DialogInterface.OnClickListener() { // from class: NQ.U
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.fuib.android.spot.presentation.tab.three_ds.a.o(callback, dialogInterface, i11);
            }
        });
        c1368aL.l(u0._436_3ds_confirmation_cancel_operation, new DialogInterface.OnClickListener() { // from class: NQ.V
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.fuib.android.spot.presentation.tab.three_ds.a.p(callback, dialogInterface, i11);
            }
        });
        c1368aL.d(false);
        DialogInterfaceC14221a dialogInterfaceC14221aA = c1368aL.a();
        this.dialog = dialogInterfaceC14221aA;
        if (dialogInterfaceC14221aA != null) {
            dialogInterfaceC14221aA.show();
        }
        DialogInterfaceC14221a dialogInterfaceC14221a2 = this.dialog;
        if (dialogInterfaceC14221a2 != null && (buttonK3 = dialogInterfaceC14221a2.k(-1)) != null) {
            buttonK3.setAllCaps(false);
        }
        DialogInterfaceC14221a dialogInterfaceC14221a3 = this.dialog;
        if (dialogInterfaceC14221a3 != null && (buttonK2 = dialogInterfaceC14221a3.k(-3)) != null) {
            buttonK2.setAllCaps(false);
        }
        DialogInterfaceC14221a dialogInterfaceC14221a4 = this.dialog;
        if (dialogInterfaceC14221a4 != null && (buttonK = dialogInterfaceC14221a4.k(-2)) != null) {
            buttonK.setAllCaps(false);
        }
        return this.dialog;
    }

    public final DialogInterfaceC14221a q(Activity activity, @NotNull final Function1<? super EnumC4055a, Unit> callback) {
        Button buttonK;
        Button buttonK2;
        Button buttonK3;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity == null) {
            return null;
        }
        DialogInterfaceC14221a dialogInterfaceC14221a = this.dialog;
        if (dialogInterfaceC14221a != null) {
            dialogInterfaceC14221a.dismiss();
        }
        this.dialog = null;
        DialogInterfaceC14221a.C1368a c1368aL = C15987s.f131562a.l(activity);
        c1368aL.t(u0._440_3ds_confirmation_bio_failed_to_confirm_header);
        c1368aL.h(u0._441_3ds_confirmation_bio_failed_to_confirm_body);
        c1368aL.p(u0._439_3ds_confirmation_retry_btn, new DialogInterface.OnClickListener() { // from class: NQ.W
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.fuib.android.spot.presentation.tab.three_ds.a.r(callback, dialogInterface, i11);
            }
        });
        c1368aL.j(u0._435_3ds_confirmation_send_pass_sms, new DialogInterface.OnClickListener() { // from class: NQ.X
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.fuib.android.spot.presentation.tab.three_ds.a.s(callback, dialogInterface, i11);
            }
        });
        c1368aL.l(u0._436_3ds_confirmation_cancel_operation, new DialogInterface.OnClickListener() { // from class: NQ.Y
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                com.fuib.android.spot.presentation.tab.three_ds.a.t(callback, dialogInterface, i11);
            }
        });
        c1368aL.d(false);
        DialogInterfaceC14221a dialogInterfaceC14221aA = c1368aL.a();
        this.dialog = dialogInterfaceC14221aA;
        if (dialogInterfaceC14221aA != null) {
            dialogInterfaceC14221aA.show();
        }
        DialogInterfaceC14221a dialogInterfaceC14221a2 = this.dialog;
        if (dialogInterfaceC14221a2 != null && (buttonK3 = dialogInterfaceC14221a2.k(-1)) != null) {
            buttonK3.setAllCaps(false);
        }
        DialogInterfaceC14221a dialogInterfaceC14221a3 = this.dialog;
        if (dialogInterfaceC14221a3 != null && (buttonK2 = dialogInterfaceC14221a3.k(-3)) != null) {
            buttonK2.setAllCaps(false);
        }
        DialogInterfaceC14221a dialogInterfaceC14221a4 = this.dialog;
        if (dialogInterfaceC14221a4 != null && (buttonK = dialogInterfaceC14221a4.k(-2)) != null) {
            buttonK.setAllCaps(false);
        }
        return this.dialog;
    }
}