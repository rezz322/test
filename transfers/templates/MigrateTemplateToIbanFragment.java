package com.fuib.android.spot.presentation.tab.transfers.templates;

import Ib.C8463c;
import N7.u0;
import android.os.Bundle;
import android.view.View;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.data.db.entities.PaymentTemplate;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTRFuibBankAccount;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.PTROtherBankAccount;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.Receiver;
import com.fuib.android.spot.data.db.entities.paymentToReceiver.ReceiverInstrument;
import com.fuib.android.spot.data.util.v;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.common.otp.OtpMainFragment;
import com.fuib.android.spot.presentation.tab.transfers.templates.MigrateTemplateToIbanFragment;
import com.fuib.android.spot.shared_cloud.ConfirmPhoneValidationResponse;
import kd.C21398E;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import ob.EnumC23856h;
import org.jetbrains.annotations.NotNull;
import v8.C28342b;

/* compiled from: MigrateTemplateToIbanFragment.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 12\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u000223B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\nJ\u0015\u0010%\u001a\u0004\u0018\u00010$*\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010)\u001a\u00020\u0006*\u00020#2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*R\u001b\u00100\u001a\u00020+8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00064"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/templates/MigrateTemplateToIbanFragment;", "Lcom/fuib/android/spot/presentation/common/otp/OtpMainFragment;", "Lob/h;", "LWQ/d;", "<init>", "()V", "", "toCollapse", "", "w3", "(Z)V", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment$a;", "x2", "()Lcom/fuib/android/spot/presentation/common/form/BackdropFragment$a;", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "M1", "O1", "", "state", "m1", "(I)V", "Lcom/fuib/android/spot/data/db/entities/PaymentTemplate;", NetworkFieldNames.TEMPLATE, "x3", "(Lcom/fuib/android/spot/data/db/entities/PaymentTemplate;)V", "isInProgress", "A3", "Lcom/fuib/android/spot/data/db/entities/paymentToReceiver/Receiver;", "Lcom/fuib/android/spot/presentation/tab/transfers/templates/MigrateTemplateToIbanFragment$b;", "t3", "(Lcom/fuib/android/spot/data/db/entities/paymentToReceiver/Receiver;)Lcom/fuib/android/spot/presentation/tab/transfers/templates/MigrateTemplateToIbanFragment$b;", "", "iban", "u3", "(Lcom/fuib/android/spot/data/db/entities/paymentToReceiver/Receiver;Ljava/lang/String;)Z", "Lkd/E;", "E", "Lkotlin/properties/ReadOnlyProperty;", "s3", "()Lkd/E;", "contentBinding", "H", "a", "b", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMigrateTemplateToIbanFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrateTemplateToIbanFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/templates/MigrateTemplateToIbanFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n*L\n1#1,190:1\n76#2:191\n*S KotlinDebug\n*F\n+ 1 MigrateTemplateToIbanFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/templates/MigrateTemplateToIbanFragment\n*L\n19#1:191\n*E\n"})
/* loaded from: classes3.dex */
public final class MigrateTemplateToIbanFragment extends OtpMainFragment<EnumC23856h, WQ.d> {

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21398E.class));

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132356L = {Reflection.property1(new PropertyReference1Impl(MigrateTemplateToIbanFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentMigrateTemplateToIbanBinding;", 0))};

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: MigrateTemplateToIbanFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/templates/MigrateTemplateToIbanFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/transfers/templates/MigrateTemplateToIbanFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/transfers/templates/MigrateTemplateToIbanFragment;", "", "ARG_TEMPLATE_ID", "Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.templates.MigrateTemplateToIbanFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MigrateTemplateToIbanFragment a() {
            return new MigrateTemplateToIbanFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: MigrateTemplateToIbanFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EnumC23856h.values().length];
            try {
                iArr[EnumC23856h.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23856h.INITIATING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23856h.INITIATING_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23856h.WAITING_ON_CONFIRMATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23856h.CONFIRMATION_PROCESSING_FINISHED_WITH_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23856h.COMPLETED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ReceiverInstrument.values().length];
            try {
                iArr2[ReceiverInstrument.OTHER_BANK_ACCOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ReceiverInstrument.FUIB_BANK_ACCOUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: MigrateTemplateToIbanFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132363a;

        public d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132363a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132363a.invoke(obj);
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
            return this.f132363a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public static final Unit v3(MigrateTemplateToIbanFragment migrateTemplateToIbanFragment, PaymentTemplate paymentTemplate) {
        Intrinsics.checkNotNull(paymentTemplate);
        migrateTemplateToIbanFragment.x3(paymentTemplate);
        return Unit.INSTANCE;
    }

    private final void w3(boolean toCollapse) {
        if (toCollapse) {
            s3().f159403b.Q0();
        } else {
            s3().f159403b.S0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y3(final MigrateTemplateToIbanFragment migrateTemplateToIbanFragment, PaymentTemplate paymentTemplate, View view) {
        if (new C28342b().a(migrateTemplateToIbanFragment.s3().f159405d.getText()) == null) {
            migrateTemplateToIbanFragment.s3().f159405d.Y();
            return;
        }
        if (!new v8.d().a(migrateTemplateToIbanFragment.s3().f159405d.getText())) {
            migrateTemplateToIbanFragment.s3().f159405d.a0();
            a.q1(migrateTemplateToIbanFragment, migrateTemplateToIbanFragment.getString(u0.transfers_input_dst_iban_error), 4000L, false, null, null, 28, null);
            return;
        }
        Receiver receiver = paymentTemplate.getReceiver();
        if (receiver != null) {
            migrateTemplateToIbanFragment.u3(receiver, StringsKt.replace$default(migrateTemplateToIbanFragment.s3().f159405d.getText(), " ", "", false, 4, (Object) null));
        }
        LiveData<C8463c<EnumC23856h>> liveDataA0 = ((WQ.d) migrateTemplateToIbanFragment.H1()).a0(paymentTemplate);
        if (liveDataA0 != null) {
            liveDataA0.observe(migrateTemplateToIbanFragment.D1(), new InterfaceC14434H() { // from class: WQ.c
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    MigrateTemplateToIbanFragment.z3(this.f59766a, (C8463c) obj);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void z3(MigrateTemplateToIbanFragment migrateTemplateToIbanFragment, C8463c c8463c) {
        EnumC23856h enumC23856h = c8463c != null ? (EnumC23856h) c8463c.f22010c : null;
        switch (enumC23856h == null ? -1 : c.$EnumSwitchMapping$0[enumC23856h.ordinal()]) {
            case -1:
            case 1:
                migrateTemplateToIbanFragment.A3(false);
                break;
            case 2:
                migrateTemplateToIbanFragment.A3(true);
                break;
            case 3:
                migrateTemplateToIbanFragment.A3(false);
                a.q1(migrateTemplateToIbanFragment, c8463c.f22009b, null, false, null, null, 30, null);
                break;
            case 4:
                migrateTemplateToIbanFragment.A3(false);
                migrateTemplateToIbanFragment.h1();
                migrateTemplateToIbanFragment.o3(Boolean.TRUE);
                break;
            case 5:
                a.q1(migrateTemplateToIbanFragment, c8463c.f22009b, null, false, null, null, 30, null);
                break;
            case 6:
                ((WQ.d) migrateTemplateToIbanFragment.H1()).Y();
                ((WQ.d) migrateTemplateToIbanFragment.H1()).b0();
                break;
        }
    }

    public final void A3(boolean isInProgress) {
        s3().f159406e.setVisibility(v.j(Boolean.valueOf(isInProgress), 8));
        s3().f159411j.setVisibility(v.j(Boolean.valueOf(isInProgress), 8));
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<WQ.d> I1() {
        return WQ.d.class;
    }

    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        super.M1();
        V0();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        n1();
        super.O1();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public void m1(int state) {
        if (state == 1) {
            w3(true);
        } else {
            w3(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        String string2 = getString(u0._223_iban_only_template_message_header);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        R2(string2);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("template_id")) == null) {
            return;
        }
        ((WQ.d) H1()).Z(string).observe(D1(), new d(new Function1() { // from class: WQ.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MigrateTemplateToIbanFragment.v3(this.f59763a, (PaymentTemplate) obj);
            }
        }));
    }

    @NotNull
    public C21398E s3() {
        return (C21398E) this.contentBinding.getValue(this, f132356L[0]);
    }

    public final TemplateInfo t3(Receiver receiver) {
        PTRFuibBankAccount fuibBankAccount;
        ReceiverInstrument instrument = receiver.getInstrument();
        int i11 = instrument == null ? -1 : c.$EnumSwitchMapping$1[instrument.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 && (fuibBankAccount = receiver.getFuibBankAccount()) != null) {
                return new TemplateInfo(fuibBankAccount.getIban(), fuibBankAccount.getReceiver(), fuibBankAccount.getPurpose(), null, null, 24, null);
            }
            return null;
        }
        PTROtherBankAccount otherBankAccount = receiver.getOtherBankAccount();
        if (otherBankAccount != null) {
            return new TemplateInfo(otherBankAccount.getIban(), otherBankAccount.getReceiver(), otherBankAccount.getPurpose(), otherBankAccount.getTaxId(), otherBankAccount.getPassport());
        }
        return null;
    }

    public final boolean u3(Receiver receiver, String str) {
        ReceiverInstrument instrument = receiver.getInstrument();
        int i11 = instrument == null ? -1 : c.$EnumSwitchMapping$1[instrument.ordinal()];
        if (i11 == 1) {
            PTROtherBankAccount otherBankAccount = receiver.getOtherBankAccount();
            if (otherBankAccount != null) {
                otherBankAccount.setIban(str);
            }
            PTROtherBankAccount otherBankAccount2 = receiver.getOtherBankAccount();
            if (otherBankAccount2 == null) {
                return true;
            }
            otherBankAccount2.setNumber(null);
            return true;
        }
        if (i11 != 2) {
            return false;
        }
        PTRFuibBankAccount fuibBankAccount = receiver.getFuibBankAccount();
        if (fuibBankAccount != null) {
            fuibBankAccount.setIban(str);
        }
        PTRFuibBankAccount fuibBankAccount2 = receiver.getFuibBankAccount();
        if (fuibBankAccount2 == null) {
            return true;
        }
        fuibBankAccount2.setNumber(null);
        return true;
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    @NotNull
    public BackdropFragment.a x2() {
        return BackdropFragment.a.TRANSPARENT;
    }

    public final void x3(final PaymentTemplate template) {
        TemplateInfo templateInfoT3;
        Receiver receiver = template.getReceiver();
        if (receiver != null && (templateInfoT3 = t3(receiver)) != null) {
            s3().f159413l.setText(templateInfoT3.getReceiver());
            s3().f159413l.setVisibility(v.j(Boolean.valueOf(templateInfoT3.getReceiver() != null), 8));
            s3().f159414m.setVisibility(v.j(Boolean.valueOf(templateInfoT3.getReceiver() != null), 8));
            s3().f159409h.setText(templateInfoT3.getTaxId());
            s3().f159409h.setVisibility(v.j(Boolean.valueOf(templateInfoT3.getTaxId() != null), 8));
            s3().f159410i.setVisibility(v.j(Boolean.valueOf(templateInfoT3.getTaxId() != null), 8));
            String passport = templateInfoT3.getPassport();
            if (passport != null) {
                s3().f159407f.setVisibility(0);
                s3().f159408g.setVisibility(0);
                s3().f159407f.setText(passport);
            }
            s3().f159412k.setText(templateInfoT3.getPurpose());
            s3().f159403b.setProceedEnabled(true);
        }
        s3().f159403b.setText(getString(u0._166_hh_new_save));
        s3().f159403b.setOnClickListener(new View.OnClickListener() { // from class: WQ.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MigrateTemplateToIbanFragment.y3(this.f59764a, template, view);
            }
        });
    }

    /* compiled from: MigrateTemplateToIbanFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/templates/MigrateTemplateToIbanFragment$b;", "", "", "iban", ConfirmPhoneValidationResponse.ARG_SCR_RECEIVER, "purpose", "taxId", "passport", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getIban", "b", "c", "d", "e", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.templates.MigrateTemplateToIbanFragment$b, reason: from toString */
    public static final /* data */ class TemplateInfo {

        /* renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        public final String iban;

        /* renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        public final String receiver;

        /* renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        public final String purpose;

        /* renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        public final String taxId;

        /* renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        public final String passport;

        public TemplateInfo(String str, String str2, String str3, String str4, String str5) {
            this.iban = str;
            this.receiver = str2;
            this.purpose = str3;
            this.taxId = str4;
            this.passport = str5;
        }

        /* renamed from: a, reason: from getter */
        public final String getPassport() {
            return this.passport;
        }

        /* renamed from: b, reason: from getter */
        public final String getPurpose() {
            return this.purpose;
        }

        /* renamed from: c, reason: from getter */
        public final String getReceiver() {
            return this.receiver;
        }

        /* renamed from: d, reason: from getter */
        public final String getTaxId() {
            return this.taxId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TemplateInfo)) {
                return false;
            }
            TemplateInfo templateInfo = (TemplateInfo) other;
            return Intrinsics.areEqual(this.iban, templateInfo.iban) && Intrinsics.areEqual(this.receiver, templateInfo.receiver) && Intrinsics.areEqual(this.purpose, templateInfo.purpose) && Intrinsics.areEqual(this.taxId, templateInfo.taxId) && Intrinsics.areEqual(this.passport, templateInfo.passport);
        }

        public int hashCode() {
            String str = this.iban;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.receiver;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.purpose;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.taxId;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.passport;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TemplateInfo(iban=" + this.iban + ", receiver=" + this.receiver + ", purpose=" + this.purpose + ", taxId=" + this.taxId + ", passport=" + this.passport + ")";
        }

        public /* synthetic */ TemplateInfo(String str, String str2, String str3, String str4, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? null : str2, str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : str5);
        }
    }
}