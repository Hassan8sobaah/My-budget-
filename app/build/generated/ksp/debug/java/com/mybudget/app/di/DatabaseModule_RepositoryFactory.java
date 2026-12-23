package com.mybudget.app.di;

import com.mybudget.app.data.AccountDao;
import com.mybudget.app.data.AppDatabase;
import com.mybudget.app.data.BudgetDao;
import com.mybudget.app.data.FinancialRepository;
import com.mybudget.app.data.TransactionDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class DatabaseModule_RepositoryFactory implements Factory<FinancialRepository> {
  private final Provider<AppDatabase> dbProvider;

  private final Provider<TransactionDao> transactionsProvider;

  private final Provider<AccountDao> accountsProvider;

  private final Provider<BudgetDao> budgetsProvider;

  public DatabaseModule_RepositoryFactory(Provider<AppDatabase> dbProvider,
      Provider<TransactionDao> transactionsProvider, Provider<AccountDao> accountsProvider,
      Provider<BudgetDao> budgetsProvider) {
    this.dbProvider = dbProvider;
    this.transactionsProvider = transactionsProvider;
    this.accountsProvider = accountsProvider;
    this.budgetsProvider = budgetsProvider;
  }

  @Override
  public FinancialRepository get() {
    return repository(dbProvider.get(), transactionsProvider.get(), accountsProvider.get(), budgetsProvider.get());
  }

  public static DatabaseModule_RepositoryFactory create(Provider<AppDatabase> dbProvider,
      Provider<TransactionDao> transactionsProvider, Provider<AccountDao> accountsProvider,
      Provider<BudgetDao> budgetsProvider) {
    return new DatabaseModule_RepositoryFactory(dbProvider, transactionsProvider, accountsProvider, budgetsProvider);
  }

  public static FinancialRepository repository(AppDatabase db, TransactionDao transactions,
      AccountDao accounts, BudgetDao budgets) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.repository(db, transactions, accounts, budgets));
  }
}
