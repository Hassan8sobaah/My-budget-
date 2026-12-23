package com.mybudget.app;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<FinancialRepository> financialRepositoryProvider;

  public MainActivity_MembersInjector(Provider<FinancialRepository> financialRepositoryProvider) {
    this.financialRepositoryProvider = financialRepositoryProvider;
  }

  public static MembersInjector<MainActivity> create(
      Provider<FinancialRepository> financialRepositoryProvider) {
    return new MainActivity_MembersInjector(financialRepositoryProvider);
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectFinancialRepository(instance, financialRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.mybudget.app.MainActivity.financialRepository")
  public static void injectFinancialRepository(MainActivity instance,
      FinancialRepository financialRepository) {
    instance.financialRepository = financialRepository;
  }
}
