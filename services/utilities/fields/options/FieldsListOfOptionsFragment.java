package com.fuib.android.spot.presentation.tab.services.utilities.fields.options;

import IQ.Option;
import IQ.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FieldsListOfOptionsFragment.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J7\u0010\f\u001a\u00020\u000b2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0005H\u0014¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/options/FieldsListOfOptionsFragment;", "Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/options/AbstractListOfOptionsFragment;", "Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/options/a;", "<init>", "()V", "Lkotlin/Function1;", "LIQ/v;", "", "onItemClicked", "", "onDataSetChangedIsEmpty", "LIQ/s;", "K3", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LIQ/s;", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "D1", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FieldsListOfOptionsFragment extends AbstractListOfOptionsFragment<a> {

    /* renamed from: D1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: FieldsListOfOptionsFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/options/FieldsListOfOptionsFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/options/FieldsListOfOptionsFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/options/FieldsListOfOptionsFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.utilities.fields.options.FieldsListOfOptionsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FieldsListOfOptionsFragment a() {
            return new FieldsListOfOptionsFragment();
        }

        public Companion() {
        }
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<a> I1() {
        return a.class;
    }

    @Override // com.fuib.android.spot.presentation.tab.services.utilities.fields.options.AbstractListOfOptionsFragment
    @NotNull
    /* renamed from: K3, reason: merged with bridge method [inline-methods] */
    public s q3(@NotNull Function1<? super Option, Unit> onItemClicked, @NotNull Function1<? super Boolean, Unit> onDataSetChangedIsEmpty) {
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        Intrinsics.checkNotNullParameter(onDataSetChangedIsEmpty, "onDataSetChangedIsEmpty");
        return new s(onItemClicked, onDataSetChangedIsEmpty);
    }
}