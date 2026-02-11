package com.fuib.android.spot.presentation.tab.notifications.unknown;

import Ka.C8901e;
import N7.s0;
import Za.C13610d;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.view.C14476x;
import androidx.view.InterfaceC14434H;
import androidx.view.InterfaceC14475w;
import com.fuib.android.spot.common_android.update.a;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.data.db.entities.user.UserNotification;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.tab.notifications.unknown.NotificationUnknownFragment;
import h70.C19253k;
import h70.InterfaceC19229O;
import kd.C21400G;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import sQ.C26532f;

/* compiled from: NotificationUnknownFragment.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/notifications/unknown/NotificationUnknownFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LsQ/f;", "<init>", "()V", "", "y2", "()I", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lorg/joda/time/DateTime;", NetworkFieldNames.DATE, "", "b3", "(Lorg/joda/time/DateTime;)Ljava/lang/String;", "Lkd/G;", "D", "Lkd/G;", "binding", "E", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationUnknownFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationUnknownFragment.kt\ncom/fuib/android/spot/presentation/tab/notifications/unknown/NotificationUnknownFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
/* loaded from: classes3.dex */
public final class NotificationUnknownFragment extends BackdropFragment<C26532f> {

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public C21400G binding;

    /* compiled from: NotificationUnknownFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/notifications/unknown/NotificationUnknownFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/notifications/unknown/NotificationUnknownFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/notifications/unknown/NotificationUnknownFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.notifications.unknown.NotificationUnknownFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NotificationUnknownFragment a() {
            return new NotificationUnknownFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: NotificationUnknownFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.notifications.unknown.NotificationUnknownFragment$onViewCreated$1$1", f = "NotificationUnknownFragment.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f132049a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationUnknownFragment.this.new b(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.f132049a;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                FragmentActivity fragmentActivityRequireActivity = NotificationUnknownFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                a aVarA = C13610d.a(fragmentActivityRequireActivity);
                this.f132049a = 1;
                obj = aVarA.d(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                Context contextRequireContext = NotificationUnknownFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                C8901e.y(contextRequireContext, WX.a.INSTANCE.a().a());
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: NotificationUnknownFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132051a;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132051a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132051a.invoke(obj);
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
            return this.f132051a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public static final void c3(NotificationUnknownFragment notificationUnknownFragment, View view) {
        InterfaceC14475w viewLifecycleOwner = notificationUnknownFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C19253k.d(C14476x.a(viewLifecycleOwner), null, null, notificationUnknownFragment.new b(null), 3, null);
    }

    public static final Unit d3(NotificationUnknownFragment notificationUnknownFragment, UserNotification userNotification) {
        if (userNotification != null) {
            C21400G c21400g = notificationUnknownFragment.binding;
            if (c21400g == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                c21400g = null;
            }
            c21400g.f159439c.setText(notificationUnknownFragment.b3(userNotification.getFinalDate()));
        }
        return Unit.INSTANCE;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C26532f> I1() {
        return C26532f.class;
    }

    public final String b3(DateTime date) {
        String strPrint;
        return (date == null || (strPrint = DateTimeFormat.forPattern("dd-MM-YYYY, HH:mm").print(date)) == null) ? "" : strPrint;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        C21400G c21400gB = C21400G.b(view);
        this.binding = c21400gB;
        if (c21400gB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21400gB = null;
        }
        c21400gB.f159438b.setOnClickListener(new View.OnClickListener() { // from class: sQ.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NotificationUnknownFragment.c3(this.f183577a, view2);
            }
        });
        C26532f c26532f = (C26532f) H1();
        Bundle arguments = getArguments();
        c26532f.L(arguments != null ? arguments.getString("argument_push_message_id") : null);
        ((C26532f) H1()).H().observe(D1(), new c(new Function1() { // from class: sQ.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationUnknownFragment.d3(this.f183578a, (UserNotification) obj);
            }
        }));
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public int y2() {
        return s0.fragment_notification_unknown;
    }
}