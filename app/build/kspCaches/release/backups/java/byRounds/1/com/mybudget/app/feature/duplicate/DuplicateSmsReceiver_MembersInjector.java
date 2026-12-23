package com.mybudget.app.feature.duplicate;

import com.mybudget.app.data.AppDatabase;
import com.mybudget.app.data.FinancialRepository;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class DuplicateSmsReceiver_MembersInjector implements MembersInjector<DuplicateSmsReceiver> {
  private final Provider<AppDatabase> databaseProvider;

  private final Provider<FinancialRepository> repositoryProvider;

  public DuplicateSmsReceiver_MembersInjector(Provider<AppDatabase> databaseProvider,
      Provider<FinancialRepository> repositoryProvider) {
    this.databaseProvider = databaseProvider;
    this.repositoryProvider = repositoryProvider;
  }

  public static MembersInjector<DuplicateSmsReceiver> create(Provider<AppDatabase> databaseProvider,
      Provider<FinancialRepository> repositoryProvider) {
    return new DuplicateSmsReceiver_MembersInjector(databaseProvider, repositoryProvider);
  }

  @Override
  public void injectMembers(DuplicateSmsReceiver instance) {
    injectDatabase(instance, databaseProvider.get());
    injectRepository(instance, repositoryProvider.get());
  }

  @InjectedFieldSignature("com.mybudget.app.feature.duplicate.DuplicateSmsReceiver.database")
  public static void injectDatabase(DuplicateSmsReceiver instance, AppDatabase database) {
    instance.database = database;
  }

  @InjectedFieldSignature("com.mybudget.app.feature.duplicate.DuplicateSmsReceiver.repository")
  public static void injectRepository(DuplicateSmsReceiver instance,
      FinancialRepository repository) {
    instance.repository = repository;
  }
}
