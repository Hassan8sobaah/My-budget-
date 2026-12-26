package com.mybudget.app.di

import android.content.Context
import androidx.room.Room
import com.mybudget.app.data.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides @Singleton
    fun database(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "my_budget.db")
            .addMigrations(AppDatabase.MIGRATION_1_2)
            .addMigrations(AppDatabase.MIGRATION_2_3)
            .addMigrations(AppDatabase.MIGRATION_3_4)
            .addMigrations(AppDatabase.MIGRATION_4_5)
            .addMigrations(AppDatabase.MIGRATION_5_6)
            .build()

    @Provides fun transactionDao(db: AppDatabase): TransactionDao = db.transactionDao()
    @Provides fun accountDao(db: AppDatabase): AccountDao = db.accountDao()
    @Provides fun budgetDao(db: AppDatabase): BudgetDao = db.budgetDao()

    @Provides @Singleton
    fun repository(db: AppDatabase, transactions: TransactionDao, accounts: AccountDao, budgets: BudgetDao) =
        FinancialRepository(db, transactions, accounts, budgets)
}
