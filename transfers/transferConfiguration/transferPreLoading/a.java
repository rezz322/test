package com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferPreLoading;

import Ib.C8463c;
import Ib.EnumC8464d;
import androidx.view.C14431E;
import androidx.view.C14433G;
import androidx.view.C14450Y;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.core_transport.EnumC15715n;
import com.fuib.android.spot.data.db.entities.Account;
import com.fuib.android.spot.data.db.entities.AccountWithCards;
import com.fuib.android.spot.data.db.entities.CreditInfo;
import com.fuib.android.spot.data.db.entities.DynamicActionDbEntity;
import com.fuib.android.spot.data.db.entities.DynamicActionTransferEmbeddedDbEntity;
import com.fuib.android.spot.data.db.entities.DynamicActionTypeDb;
import com.fuib.android.spot.data.db.entities.Loan;
import com.fuib.android.spot.data.db.entities.LoanDetails;
import com.fuib.android.spot.data.db.entities.PaymentState;
import com.fuib.android.spot.data.db.entities.card.Card;
import com.fuib.android.spot.data.db.entities.payments.payerToReceiver.PTRLoanDbEntity;
import com.fuib.android.spot.data.db.entities.payments.payerToReceiver.PTROtherBankAccountDbEntity;
import com.fuib.android.spot.data.db.entities.payments.payerToReceiver.PTROwnCardDbEntity;
import com.fuib.android.spot.data.db.entities.payments.payerToReceiver.ReceiverDbEntity;
import com.fuib.android.spot.data.db.entities.payments.payerToReceiver.ReceiverInstrumentDb;
import com.fuib.android.spot.data.db.entities.user.UserNotification;
import com.fuib.android.spot.data.util.A;
import com.lexisnexisrisk.threatmetrix.tmxprofiling.tvttttv;
import gR.C18778g0;
import gR.D0;
import gR.InterfaceC18757F;
import j8.H;
import java.util.List;
import java.util.NoSuchElementException;
import k8.d;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.uuid.Uuid;
import mR.InterfaceC22815a;
import org.jetbrains.annotations.NotNull;
import rQ.InterfaceC25717a;
import sd.AbstractC26615a;
import sd.InterfaceC26671f;
import vY.l;
import zP.C31378o;
import zP.FormDescriptor;

/* compiled from: TransferPreLoaderViewModel.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 S2\u00020\u0001:\u0001TBA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00142\u0006\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0018J-\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00142\u0006\u0010\u001b\u001a\u00020\u00122\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J;\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00142\u0012\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00150\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b&\u0010'J=\u0010+\u001a\u00020\u001f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020$0\u00152\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150)2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b+\u0010,J1\u0010-\u001a\u00020\u001f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020$0\u00152\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150)H\u0002¢\u0006\u0004\b-\u0010.J9\u00101\u001a\u00020\u001f2\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150)2\u0006\u00100\u001a\u00020/2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020$0\u0015H\u0002¢\u0006\u0004\b1\u00102J9\u00103\u001a\u00020\u001f2\u0006\u00100\u001a\u00020/2\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150)2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020$0\u0015H\u0002¢\u0006\u0004\b3\u00104J=\u00105\u001a\u00020\u001f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020$0\u00152\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150)2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b5\u0010,J1\u00106\u001a\u00020\u001f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020$0\u00152\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150)H\u0002¢\u0006\u0004\b6\u0010.J+\u0010;\u001a\u00020\u001f2\b\u00107\u001a\u0004\u0018\u00010\u00122\b\u00108\u001a\u0004\u0018\u00010/2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J=\u0010C\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006U"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/a;", "LLP/a;", "LzP/o;", "formDispatcher", "LgR/D0;", "paymentGateway", "LgR/g0;", "loansRepository", "LgR/F;", "dynamicActionRepository", "Lsd/f;", "navigatorAsyncActionsConsumer", "LmR/a;", "transferPreLoaderDataFlow", "LrQ/a;", "plaDataFlow", "<init>", "(LzP/o;LgR/D0;LgR/g0;LgR/F;Lsd/f;LmR/a;LrQ/a;)V", "", "eventId", "Landroidx/lifecycle/LiveData;", "LIb/c;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/a$a$a;", "M", "(Ljava/lang/String;)Landroidx/lifecycle/LiveData;", "shortLinkId", "L", "id", "msgSubType", "K", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/lifecycle/LiveData;", "", "R", "(Ljava/lang/String;)V", "S", "()V", "Lcom/fuib/android/spot/data/db/entities/DynamicActionDbEntity;", "dynamicActionData", "T", "(Landroidx/lifecycle/LiveData;Ljava/lang/String;)Landroidx/lifecycle/LiveData;", "dynamicActionResource", "Landroidx/lifecycle/E;", "result", "Q", "(LIb/c;Landroidx/lifecycle/E;Ljava/lang/String;)V", "Z", "(LIb/c;Landroidx/lifecycle/E;)V", "", "agreementId", "d0", "(Landroidx/lifecycle/E;JLIb/c;)V", "O", "(JLandroidx/lifecycle/E;LIb/c;)V", "b0", "Y", "cc", "amount", "Lcom/fuib/android/spot/data/db/entities/Loan;", "loan", "X", "(Ljava/lang/String;Ljava/lang/Long;Lcom/fuib/android/spot/data/db/entities/Loan;)V", "Lcom/fuib/android/spot/data/db/entities/AccountWithCards;", "accountWithCards", "Lcom/fuib/android/spot/data/db/entities/Account;", "account", "cardId", "messageSubType", "W", "(Lcom/fuib/android/spot/data/db/entities/AccountWithCards;Lcom/fuib/android/spot/data/db/entities/Account;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "e", "LzP/o;", "f", "LgR/D0;", "g", "LgR/g0;", "h", "LgR/F;", "i", "Lsd/f;", "j", "LmR/a;", "k", "LrQ/a;", "l", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransferPreLoaderViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransferPreLoaderViewModel.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/TransferPreLoaderViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 MultiLetCheckNull.kt\nio/multifunctions/MultiLetCheckNullKt\n*L\n1#1,307:1\n1#2:308\n230#3,2:309\n14#4,4:311\n*S KotlinDebug\n*F\n+ 1 TransferPreLoaderViewModel.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/TransferPreLoaderViewModel\n*L\n259#1:309,2\n49#1:311,4\n*E\n"})
/* loaded from: classes3.dex */
public final class a extends LP.a {

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C31378o formDispatcher;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final D0 paymentGateway;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C18778g0 loansRepository;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC18757F dynamicActionRepository;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC26671f navigatorAsyncActionsConsumer;

    /* renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC22815a transferPreLoaderDataFlow;

    /* renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC25717a plaDataFlow;

    /* compiled from: TransferPreLoaderViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DynamicActionTypeDb.values().length];
            try {
                iArr[DynamicActionTypeDb.TRANSFER_SETUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ReceiverInstrumentDb.values().length];
            try {
                iArr2[ReceiverInstrumentDb.OTHER_BANK_ACCOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[ReceiverInstrumentDb.OWN_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ReceiverInstrumentDb.LOAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: TransferPreLoaderViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132394a;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132394a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132394a.invoke(obj);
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
            return this.f132394a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* compiled from: TransferPreLoaderViewModel.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/a$d", "LgR/D0$a;", "", "a", "()V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements D0.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f132395a;

        public d(String str) {
            this.f132395a = str;
        }

        @Override // gR.D0.a
        public void a() {
            String str = this.f132395a;
            if (str != null) {
                k8.d.INSTANCE.n(d.b.CC_TRANSFER_SETUP, d.f.ENTER_POINT_PUSH_NOTIFICATION_DETAILS, new Pair<>(d.e.MESSAGE_SUB_TYPE, str));
            }
        }
    }

    public a(@NotNull C31378o formDispatcher, @NotNull D0 paymentGateway, @NotNull C18778g0 loansRepository, @NotNull InterfaceC18757F dynamicActionRepository, @NotNull InterfaceC26671f navigatorAsyncActionsConsumer, @NotNull InterfaceC22815a transferPreLoaderDataFlow, @NotNull InterfaceC25717a plaDataFlow) {
        Intrinsics.checkNotNullParameter(formDispatcher, "formDispatcher");
        Intrinsics.checkNotNullParameter(paymentGateway, "paymentGateway");
        Intrinsics.checkNotNullParameter(loansRepository, "loansRepository");
        Intrinsics.checkNotNullParameter(dynamicActionRepository, "dynamicActionRepository");
        Intrinsics.checkNotNullParameter(navigatorAsyncActionsConsumer, "navigatorAsyncActionsConsumer");
        Intrinsics.checkNotNullParameter(transferPreLoaderDataFlow, "transferPreLoaderDataFlow");
        Intrinsics.checkNotNullParameter(plaDataFlow, "plaDataFlow");
        this.formDispatcher = formDispatcher;
        this.paymentGateway = paymentGateway;
        this.loansRepository = loansRepository;
        this.dynamicActionRepository = dynamicActionRepository;
        this.navigatorAsyncActionsConsumer = navigatorAsyncActionsConsumer;
        this.transferPreLoaderDataFlow = transferPreLoaderDataFlow;
        this.plaDataFlow = plaDataFlow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final LiveData N(a aVar, C8463c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C14433G c14433g = new C14433G();
        if (it.d()) {
            c14433g.setValue(C8463c.g(null));
        } else {
            Pair pair = (Pair) it.f22010c;
            if (pair != null && pair.getFirst() != null && pair.getSecond() != null) {
                Object first = pair.getFirst();
                Loan loan = (Loan) pair.getSecond();
                long jB2 = aVar.plaDataFlow.b((UserNotification) first);
                D0.q0(aVar.paymentGateway, Long.valueOf(loan.getNextPaymentAmount()), Long.valueOf(loan.getTotalPaymentAmount()), null, 4, null);
                D0.s0(aVar.paymentGateway, loan.getCc(), null, null, null, null, null, null, Long.valueOf(jB2), PaymentState.NEW, null, null, null, null, null, null, null, null, null, null, null, null, 2096766, null);
                D0 d02 = aVar.paymentGateway;
                Long lValueOf = Long.valueOf(loan.getId());
                String programName = loan.getProgramName();
                Long lValueOf2 = Long.valueOf(loan.getTotalPaymentAmount());
                LoanDetails details = loan.getDetails();
                d02.e0(lValueOf, programName, lValueOf2, details != null ? details.getAgreementNumber() : null);
            }
            c14433g.setValue(new C8463c(it.f22008a, Companion.EnumC4061a.SUCCESS, it.f22009b, it.f22011d));
        }
        return c14433g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit P(C14431E c14431e, LiveData liveData, a aVar, C8463c c8463c, C8463c c8463c2) {
        DynamicActionTransferEmbeddedDbEntity transfer;
        DynamicActionTransferEmbeddedDbEntity transfer2;
        if (c8463c2.e()) {
            c14431e.n(liveData);
            Loan loan = (Loan) c8463c2.f22010c;
            if (loan != null) {
                DynamicActionDbEntity dynamicActionDbEntity = (DynamicActionDbEntity) c8463c.f22010c;
                Long lValueOf = null;
                String cc2 = (dynamicActionDbEntity == null || (transfer2 = dynamicActionDbEntity.getTransfer()) == null) ? null : transfer2.getCc();
                DynamicActionDbEntity dynamicActionDbEntity2 = (DynamicActionDbEntity) c8463c.f22010c;
                if (dynamicActionDbEntity2 != null && (transfer = dynamicActionDbEntity2.getTransfer()) != null) {
                    lValueOf = Long.valueOf(transfer.getAmount());
                }
                aVar.X(cc2, lValueOf, loan);
            }
        }
        c14431e.setValue(new C8463c(c8463c2.f22008a, Companion.EnumC4061a.SUCCESS, c8463c2.f22009b, c8463c2.f22011d));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ LiveData U(a aVar, LiveData liveData, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        return aVar.T(liveData, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit V(C14431E c14431e, LiveData liveData, a aVar, String str, C8463c c8463c) {
        if (c8463c.e()) {
            c14431e.n(liveData);
            if (c8463c.f()) {
                DynamicActionDbEntity dynamicActionDbEntity = (DynamicActionDbEntity) c8463c.f22010c;
                String str2 = null;
                byte b11 = 0;
                DynamicActionTypeDb type = dynamicActionDbEntity != null ? dynamicActionDbEntity.getType() : null;
                int i11 = type == null ? -1 : b.$EnumSwitchMapping$0[type.ordinal()];
                if (i11 != -1) {
                    int i12 = 1;
                    if (i11 != 1) {
                        throw new NotImplementedError(str2, i12, b11 == true ? 1 : 0);
                    }
                    Intrinsics.checkNotNull(c8463c);
                    aVar.Q(c8463c, c14431e, str);
                } else {
                    c14431e.setValue(C8463c.a(c8463c.f22009b, Companion.EnumC4061a.ERROR, c8463c.f22011d));
                }
            } else {
                c14431e.setValue(new C8463c(c8463c.f22008a, Companion.EnumC4061a.SUCCESS, c8463c.f22009b, c8463c.f22011d));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit a0(C14431E c14431e, LiveData liveData, a aVar, long j11, C8463c c8463c, C8463c c8463c2) {
        if (c8463c2.e()) {
            c14431e.n(liveData);
            if (c8463c2.f22010c == 0) {
                aVar.d0(c14431e, j11, c8463c);
            } else {
                aVar.O(j11, c14431e, c8463c);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit c0(C14431E c14431e, C8463c c8463c, a aVar, String str, Long l11, String str2, C8463c c8463c2) {
        if (c8463c2.d()) {
            return Unit.INSTANCE;
        }
        if (c8463c2.f()) {
            Account account = ((AccountWithCards) c8463c2.f22010c).getAccount();
            if (account == null) {
                c14431e.setValue(C8463c.a(c8463c.f22009b, Companion.EnumC4061a.OWN_CARD_ERROR, c8463c.f22011d));
                return Unit.INSTANCE;
            }
            T data = c8463c2.f22010c;
            Intrinsics.checkNotNullExpressionValue(data, "data");
            aVar.W((AccountWithCards) data, account, str, l11, str2);
            c14431e.setValue(new C8463c(c8463c2.f22008a, Companion.EnumC4061a.SUCCESS, c8463c2.f22009b, c8463c2.f22011d));
        }
        if (c8463c2.c()) {
            c14431e.setValue(C8463c.a(c8463c.f22009b, Companion.EnumC4061a.OWN_CARD_ERROR, c8463c.f22011d));
        }
        return Unit.INSTANCE;
    }

    public static final Unit e0(C14431E c14431e, LiveData liveData, a aVar, long j11, C8463c c8463c, C8463c c8463c2) {
        if (c8463c2.e()) {
            c14431e.n(liveData);
            aVar.O(j11, c14431e, c8463c);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final LiveData<C8463c<Companion.EnumC4061a>> K(@NotNull String id2, String msgSubType) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return T(this.dynamicActionRepository.e(id2), msgSubType);
    }

    @NotNull
    public final LiveData<C8463c<Companion.EnumC4061a>> L(@NotNull String shortLinkId) {
        Intrinsics.checkNotNullParameter(shortLinkId, "shortLinkId");
        return U(this, this.dynamicActionRepository.f(shortLinkId), null, 2, null);
    }

    @NotNull
    public final LiveData<C8463c<Companion.EnumC4061a>> M(@NotNull String eventId) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        return C14450Y.b(this.plaDataFlow.c(eventId), new Function1() { // from class: bR.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferPreLoading.a.N(this.f79608a, (C8463c) obj);
            }
        });
    }

    public final void O(long agreementId, final C14431E<C8463c<Companion.EnumC4061a>> result, final C8463c<DynamicActionDbEntity> dynamicActionResource) {
        final LiveData liveDataJ = this.loansRepository.j(agreementId);
        result.m(liveDataJ, new c(new Function1() { // from class: bR.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferPreLoading.a.P(result, liveDataJ, this, dynamicActionResource, (C8463c) obj);
            }
        }));
    }

    public final void Q(C8463c<DynamicActionDbEntity> dynamicActionResource, C14431E<C8463c<Companion.EnumC4061a>> result, String msgSubType) {
        ReceiverDbEntity receiver;
        DynamicActionTransferEmbeddedDbEntity transfer = dynamicActionResource.f22010c.getTransfer();
        ReceiverInstrumentDb instrument = (transfer == null || (receiver = transfer.getReceiver()) == null) ? null : receiver.getInstrument();
        int i11 = instrument == null ? -1 : b.$EnumSwitchMapping$1[instrument.ordinal()];
        if (i11 == 1) {
            Y(dynamicActionResource, result);
            return;
        }
        if (i11 == 2) {
            b0(dynamicActionResource, result, msgSubType);
        } else if (i11 != 3) {
            result.setValue(C8463c.a(dynamicActionResource.f22009b, Companion.EnumC4061a.ERROR, dynamicActionResource.f22011d));
        } else {
            Z(dynamicActionResource, result);
        }
    }

    public final void R(@NotNull String eventId) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        this.navigatorAsyncActionsConsumer.c(new AbstractC26615a.TransferLoader(eventId, 0, 2, null));
    }

    public final void S() {
        this.formDispatcher.i(FormDescriptor.INSTANCE.a(this.paymentGateway.n(EnumC15715n.TRANSFER_PRE_LOADER)));
    }

    public final LiveData<C8463c<Companion.EnumC4061a>> T(final LiveData<C8463c<DynamicActionDbEntity>> dynamicActionData, final String msgSubType) {
        final C14431E c14431e = new C14431E();
        c14431e.setValue(C8463c.g(null));
        c14431e.m(dynamicActionData, new c(new Function1() { // from class: bR.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferPreLoading.a.V(c14431e, dynamicActionData, this, msgSubType, (C8463c) obj);
            }
        }));
        return c14431e;
    }

    public final void W(AccountWithCards accountWithCards, Account account, String cardId, Long amount, String messageSubType) {
        List<Card> cards = accountWithCards.getCards();
        if (!(cards != null ? !cards.isEmpty() : false)) {
            cards = null;
        }
        if (cards != null) {
            for (Card card : cards) {
                if (A.a(cardId, card.getCardId())) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        card = null;
        this.paymentGateway.u(l.CARD_REPLENISHMENT_FROM_PUSH, (58 & 2) != 0, (58 & 4) != 0 ? null : new d(messageSubType), (58 & 8) != 0 ? false : false, (58 & 16) != 0 ? false : false, (58 & 32) != 0 ? null : null);
        D0 d02 = this.paymentGateway;
        CreditInfo creditInfo = account.getCreditInfo();
        Long lValueOf = creditInfo != null ? Long.valueOf(creditInfo.getMinPayment()) : null;
        CreditInfo creditInfo2 = account.getCreditInfo();
        D0.q0(d02, lValueOf, creditInfo2 != null ? Long.valueOf(creditInfo2.getSumTotalDebtAmount()) : null, null, 4, null);
        D0 d03 = this.paymentGateway;
        String number = account.getNumber();
        Account.Status status = account.getStatus();
        String strShortNumber = card != null ? card.shortNumber() : null;
        String number2 = card != null ? card.getNumber() : null;
        String cardId2 = card != null ? card.getCardId() : null;
        d03.h0(number, account.getId(), status, (2048 & 8) != 0 ? null : cardId2, (2048 & 16) != 0 ? null : strShortNumber, (2048 & 32) != 0 ? null : number2, (2048 & 64) != 0 ? null : card != null ? card.getType() : null, (2048 & Uuid.SIZE_BITS) != 0 ? null : account.getType(), (2048 & 256) != 0 ? null : Long.valueOf(account.getBalance()), (2048 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : account.getCurrencyCode(), (2048 & tvttttv.nnnn006Enn) != 0 ? null : card != null ? Boolean.valueOf(card.isVirtual()) : null, (2048 & 2048) != 0 ? null : null, (2048 & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0 ? null : null);
        D0.s0(this.paymentGateway, account.getCurrencyCode(), null, null, null, null, null, null, amount, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097022, null);
    }

    public final void X(String cc2, Long amount, Loan loan) {
        this.paymentGateway.u(l.LOAN_REPLENISHMENT_FROM_PLA_PUSH, (58 & 2) != 0, (58 & 4) != 0 ? null : null, (58 & 8) != 0 ? false : false, (58 & 16) != 0 ? false : false, (58 & 32) != 0 ? null : null);
        D0.s0(this.paymentGateway, cc2, null, null, null, null, null, null, amount, PaymentState.NEW, null, null, null, null, null, null, null, null, null, null, null, null, 2096766, null);
        D0 d02 = this.paymentGateway;
        Long lValueOf = Long.valueOf(loan.getId());
        String programName = loan.getProgramName();
        Long lValueOf2 = Long.valueOf(loan.getTotalPaymentAmount());
        LoanDetails details = loan.getDetails();
        d02.e0(lValueOf, programName, lValueOf2, details != null ? details.getAgreementNumber() : null);
    }

    public final void Y(C8463c<DynamicActionDbEntity> dynamicActionResource, C14431E<C8463c<Companion.EnumC4061a>> result) {
        ReceiverDbEntity receiver;
        PTROtherBankAccountDbEntity otherBankAccount;
        DynamicActionTransferEmbeddedDbEntity transfer = dynamicActionResource.f22010c.getTransfer();
        if (transfer == null || (receiver = transfer.getReceiver()) == null || (otherBankAccount = receiver.getOtherBankAccount()) == null) {
            result.setValue(C8463c.a(dynamicActionResource.f22009b, Companion.EnumC4061a.OWN_CARD_ERROR, dynamicActionResource.f22011d));
            return;
        }
        this.paymentGateway.u(l.CARD_REPLENISHMENT_FROM_PUSH, (58 & 2) != 0, (58 & 4) != 0 ? null : null, (58 & 8) != 0 ? false : false, (58 & 16) != 0 ? false : false, (58 & 32) != 0 ? null : null);
        this.paymentGateway.Z(otherBankAccount.getNumber(), otherBankAccount.getIban(), otherBankAccount.getTaxId(), otherBankAccount.getReceiver(), otherBankAccount.getPassport(), null, otherBankAccount.getPurpose());
        result.setValue(new C8463c<>(EnumC8464d.SUCCESS, Companion.EnumC4061a.SUCCESS, null, -1));
    }

    public final void Z(final C8463c<DynamicActionDbEntity> dynamicActionResource, final C14431E<C8463c<Companion.EnumC4061a>> result) {
        DynamicActionTransferEmbeddedDbEntity transfer;
        ReceiverDbEntity receiver;
        PTRLoanDbEntity loan;
        Long agreementId;
        DynamicActionDbEntity dynamicActionDbEntity = dynamicActionResource.f22010c;
        if (dynamicActionDbEntity != null && (transfer = dynamicActionDbEntity.getTransfer()) != null && (receiver = transfer.getReceiver()) != null && (loan = receiver.getLoan()) != null && (agreementId = loan.getAgreementId()) != null) {
            final long jLongValue = agreementId.longValue();
            final LiveData liveDataH = this.loansRepository.h(jLongValue);
            result.m(liveDataH, new c(new Function1() { // from class: bR.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferPreLoading.a.a0(result, liveDataH, this, jLongValue, dynamicActionResource, (C8463c) obj);
                }
            }));
            return;
        }
        DynamicActionDbEntity dynamicActionDbEntity2 = dynamicActionResource.f22010c;
        H.c("PlaDetailsViewModel", "received unexpected dynamic action: " + (dynamicActionDbEntity2 != null ? dynamicActionDbEntity2.toString() : null), null, 4, null);
        result.setValue(C8463c.a(dynamicActionResource.f22009b, Companion.EnumC4061a.ERROR, dynamicActionResource.f22011d));
    }

    public final void b0(final C8463c<DynamicActionDbEntity> dynamicActionResource, final C14431E<C8463c<Companion.EnumC4061a>> result, final String msgSubType) {
        DynamicActionTransferEmbeddedDbEntity transfer;
        DynamicActionTransferEmbeddedDbEntity transfer2;
        ReceiverDbEntity receiver;
        PTROwnCardDbEntity ownCard;
        DynamicActionTransferEmbeddedDbEntity transfer3;
        ReceiverDbEntity receiver2;
        PTROwnCardDbEntity ownCard2;
        DynamicActionDbEntity dynamicActionDbEntity = dynamicActionResource.f22010c;
        Long accountId = (dynamicActionDbEntity == null || (transfer3 = dynamicActionDbEntity.getTransfer()) == null || (receiver2 = transfer3.getReceiver()) == null || (ownCard2 = receiver2.getOwnCard()) == null) ? null : ownCard2.getAccountId();
        DynamicActionDbEntity dynamicActionDbEntity2 = dynamicActionResource.f22010c;
        final String cardId = (dynamicActionDbEntity2 == null || (transfer2 = dynamicActionDbEntity2.getTransfer()) == null || (receiver = transfer2.getReceiver()) == null || (ownCard = receiver.getOwnCard()) == null) ? null : ownCard.getCardId();
        DynamicActionDbEntity dynamicActionDbEntity3 = dynamicActionResource.f22010c;
        final Long lValueOf = (dynamicActionDbEntity3 == null || (transfer = dynamicActionDbEntity3.getTransfer()) == null) ? null : Long.valueOf(transfer.getAmount());
        if (accountId != null && cardId != null) {
            result.m(this.transferPreLoaderDataFlow.a(accountId.longValue(), cardId), new c(new Function1() { // from class: bR.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferPreLoading.a.c0(result, dynamicActionResource, this, cardId, lValueOf, msgSubType, (C8463c) obj);
                }
            }));
            return;
        }
        DynamicActionDbEntity dynamicActionDbEntity4 = dynamicActionResource.f22010c;
        H.c("PlaDetailsViewModel", "received unexpected dynamic action: " + (dynamicActionDbEntity4 != null ? dynamicActionDbEntity4.toString() : null), null, 4, null);
        result.setValue(C8463c.a(dynamicActionResource.f22009b, Companion.EnumC4061a.OWN_CARD_ERROR, dynamicActionResource.f22011d));
    }

    public final void d0(final C14431E<C8463c<Companion.EnumC4061a>> result, final long agreementId, final C8463c<DynamicActionDbEntity> dynamicActionResource) {
        final LiveData<S> liveDataG = C18778g0.g(this.loansRepository, false, 1, null);
        result.m(liveDataG, new c(new Function1() { // from class: bR.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferPreLoading.a.e0(result, liveDataG, this, agreementId, dynamicActionResource, (C8463c) obj);
            }
        }));
    }
}