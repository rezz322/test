package com.fuib.android.spot.presentation.tab.services.utilities.fields.options;

import IQ.Option;
import IQ.o;
import IQ.w;
import IQ.y;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.presentation.tab.services.utilities.fields.options.AbstractListOfOptionsFragment;
import gR.t1;
import j8.H;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tQ.C27308N;
import wb.AbstractC29218a;
import wb.C29222e;
import zP.C31378o;
import zP.FormDescriptor;

/* compiled from: FieldsListOfOptionsViewModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00130\r¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/options/a;", "LIQ/o;", "LzP/o;", "formDispatcher", "LgR/t1;", "upGateway", "<init>", "(LzP/o;LgR/t1;)V", "", NetworkFieldNames.ALIAS, "Lwb/a;", "J", "(Ljava/lang/String;)Lwb/a;", "", "params", "LIQ/w;", "L", "(Ljava/lang/String;Ljava/util/List;)LIQ/w;", NetworkFieldNames.NAME, "Lkotlin/Pair;", NetworkFieldNames.COUNTER_ITEM_VALUES, "K", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)LIQ/w;", "i", "LzP/o;", "j", "LgR/t1;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFieldsListOfOptionsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FieldsListOfOptionsViewModel.kt\ncom/fuib/android/spot/presentation/tab/services/utilities/fields/options/FieldsListOfOptionsViewModel\n+ 2 MultiLetCheckNull.kt\nio/multifunctions/MultiLetCheckNullKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n14#2,3:54\n17#2:58\n1#3:57\n1557#4:59\n1628#4,3:60\n*S KotlinDebug\n*F\n+ 1 FieldsListOfOptionsViewModel.kt\ncom/fuib/android/spot/presentation/tab/services/utilities/fields/options/FieldsListOfOptionsViewModel\n*L\n26#1:54,3\n26#1:58\n48#1:59\n48#1:60,3\n*E\n"})
/* loaded from: classes3.dex */
public class a extends o {

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C31378o formDispatcher;

    /* renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final t1 upGateway;

    public a(@NotNull C31378o formDispatcher, @NotNull t1 upGateway) {
        Intrinsics.checkNotNullParameter(formDispatcher, "formDispatcher");
        Intrinsics.checkNotNullParameter(upGateway, "upGateway");
        this.formDispatcher = formDispatcher;
        this.upGateway = upGateway;
    }

    public AbstractC29218a J(@NotNull String alias) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        return null;
    }

    @NotNull
    public final w K(@NotNull String alias, String name, @NotNull List<Pair<String, String>> values) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(values, "values");
        w wVarF = F(alias);
        wVarF.release();
        List<Pair<String, String>> list = values;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(new Option((String) pair.getFirst(), (String) pair.getSecond()));
        }
        wVarF.e(arrayList);
        this.formDispatcher.j(FormDescriptor.FIELDS_LIST_OF_OPTIONS, AbstractListOfOptionsFragment.Companion.b(AbstractListOfOptionsFragment.INSTANCE, alias, name, false, 4, null));
        return wVarF;
    }

    @NotNull
    public final w L(@NotNull String alias, List<String> params) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        w wVarF = F(alias);
        AbstractC29218a abstractC29218aJ = J(alias);
        C29222e c29222e = abstractC29218aJ instanceof C29222e ? (C29222e) abstractC29218aJ : null;
        if ((c29222e != null ? c29222e.getVocabularyId() : null) == null) {
            H.c("FieldsOptions", "combobox or its vocabularyId is null in VM", null, 4, null);
        }
        Pair pair = new Pair(c29222e, c29222e != null ? c29222e.getVocabularyId() : null);
        if (pair.getFirst() != null && pair.getSecond() != null) {
            Object first = pair.getFirst();
            String str = (String) pair.getSecond();
            C29222e c29222e2 = (C29222e) first;
            wVarF.release();
            InterfaceC14434H<y> interfaceC14434HH = H();
            if (interfaceC14434HH != null) {
                wVarF.a().removeObserver(interfaceC14434HH);
            }
            I(C27308N.INSTANCE.c(this.upGateway, str, params, wVarF));
            this.formDispatcher.j(FormDescriptor.FIELDS_LIST_OF_OPTIONS, AbstractListOfOptionsFragment.INSTANCE.a(alias, c29222e2.getName(), true));
        }
        return wVarF;
    }
}