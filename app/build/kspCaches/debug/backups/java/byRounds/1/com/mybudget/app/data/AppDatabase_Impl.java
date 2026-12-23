package com.mybudget.app.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile TransactionDao _transactionDao;

  private volatile AccountDao _accountDao;

  private volatile BudgetDao _budgetDao;

  private volatile CategoryDao _categoryDao;

  private volatile BillDao _billDao;

  private volatile ShoppingDao _shoppingDao;

  private volatile PriceDao _priceDao;

  private volatile PlanDao _planDao;

  private volatile SavingsGoalDao _savingsGoalDao;

  private volatile ReceiptDao _receiptDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(5) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `transactions` (`id` TEXT NOT NULL, `amountLaari` INTEGER NOT NULL, `description` TEXT NOT NULL, `category` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `monthKey` TEXT NOT NULL, `mode` TEXT NOT NULL, `familyId` TEXT, `accountId` TEXT, `accountTransactionId` TEXT, `source` TEXT NOT NULL, `status` TEXT NOT NULL, `deletedAt` INTEGER, `kind` TEXT NOT NULL DEFAULT 'EXPENSE', `referenceHash` TEXT, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `accounts` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `type` TEXT NOT NULL, `openingBalanceLaari` INTEGER NOT NULL, `status` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `account_entries` (`id` TEXT NOT NULL, `accountId` TEXT NOT NULL, `linkedTransactionId` TEXT, `deltaLaari` INTEGER NOT NULL, `description` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `status` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `budgets` (`monthKey` TEXT NOT NULL, `mode` TEXT NOT NULL, `familyId` TEXT, `budgetLimitLaari` INTEGER NOT NULL, `spentLaari` INTEGER NOT NULL, `fundedLaari` INTEGER NOT NULL, `returnedLaari` INTEGER NOT NULL, PRIMARY KEY(`monthKey`, `mode`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `savings_goals` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `targetLaari` INTEGER NOT NULL, `savedLaari` INTEGER NOT NULL, `accountId` TEXT, `status` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `shopping_items` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `quantity` REAL NOT NULL, `unit` TEXT NOT NULL, `unitPriceLaari` INTEGER NOT NULL, `category` TEXT NOT NULL, `purchased` INTEGER NOT NULL, `mode` TEXT NOT NULL, `familyId` TEXT, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `price_records` (`id` TEXT NOT NULL, `productName` TEXT NOT NULL, `shopName` TEXT NOT NULL, `unit` TEXT NOT NULL, `packageSize` TEXT, `priceLaari` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `bills` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `amountLaari` INTEGER NOT NULL, `dueDate` INTEGER NOT NULL, `recurrence` TEXT NOT NULL, `paid` INTEGER NOT NULL, `category` TEXT NOT NULL, `status` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `plans` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `dueDate` INTEGER, `priority` TEXT NOT NULL, `reminderEnabled` INTEGER NOT NULL, `completed` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `receipt_records` (`id` TEXT NOT NULL, `shopName` TEXT, `receiptDate` INTEGER, `totalLaari` INTEGER, `gstLaari` INTEGER, `uncertainTax` INTEGER NOT NULL, `rawText` TEXT NOT NULL, `confirmedByUser` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `mode` TEXT NOT NULL DEFAULT 'PERSONAL', `familyId` TEXT, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `duplicate_payment_alerts` (`id` TEXT NOT NULL, `firstTransactionId` TEXT NOT NULL, `secondTransactionId` TEXT NOT NULL, `amountLaari` INTEGER NOT NULL, `merchantName` TEXT, `windowMinutes` INTEGER NOT NULL, `status` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `categories` (`mode` TEXT NOT NULL, `name` TEXT NOT NULL, `monthlyLimitLaari` INTEGER NOT NULL, `color` TEXT NOT NULL, PRIMARY KEY(`mode`, `name`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `bill_payments` (`id` TEXT NOT NULL, `billId` TEXT NOT NULL, `amountLaari` INTEGER NOT NULL, `paidAt` INTEGER NOT NULL, `method` TEXT NOT NULL, `note` TEXT, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `receipt_items` (`id` TEXT NOT NULL, `receiptId` TEXT NOT NULL, `description` TEXT NOT NULL, `quantityMilli` INTEGER NOT NULL, `unitPriceLaari` INTEGER, `totalLaari` INTEGER, `userConfirmed` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a78fd4849d024202783da6a9bce388c5')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `transactions`");
        db.execSQL("DROP TABLE IF EXISTS `accounts`");
        db.execSQL("DROP TABLE IF EXISTS `account_entries`");
        db.execSQL("DROP TABLE IF EXISTS `budgets`");
        db.execSQL("DROP TABLE IF EXISTS `savings_goals`");
        db.execSQL("DROP TABLE IF EXISTS `shopping_items`");
        db.execSQL("DROP TABLE IF EXISTS `price_records`");
        db.execSQL("DROP TABLE IF EXISTS `bills`");
        db.execSQL("DROP TABLE IF EXISTS `plans`");
        db.execSQL("DROP TABLE IF EXISTS `receipt_records`");
        db.execSQL("DROP TABLE IF EXISTS `duplicate_payment_alerts`");
        db.execSQL("DROP TABLE IF EXISTS `categories`");
        db.execSQL("DROP TABLE IF EXISTS `bill_payments`");
        db.execSQL("DROP TABLE IF EXISTS `receipt_items`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsTransactions = new HashMap<String, TableInfo.Column>(15);
        _columnsTransactions.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("amountLaari", new TableInfo.Column("amountLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("monthKey", new TableInfo.Column("monthKey", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("mode", new TableInfo.Column("mode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("familyId", new TableInfo.Column("familyId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("accountId", new TableInfo.Column("accountId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("accountTransactionId", new TableInfo.Column("accountTransactionId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("source", new TableInfo.Column("source", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("deletedAt", new TableInfo.Column("deletedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("kind", new TableInfo.Column("kind", "TEXT", true, 0, "'EXPENSE'", TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("referenceHash", new TableInfo.Column("referenceHash", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTransactions = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTransactions = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTransactions = new TableInfo("transactions", _columnsTransactions, _foreignKeysTransactions, _indicesTransactions);
        final TableInfo _existingTransactions = TableInfo.read(db, "transactions");
        if (!_infoTransactions.equals(_existingTransactions)) {
          return new RoomOpenHelper.ValidationResult(false, "transactions(com.mybudget.app.data.TransactionEntity).\n"
                  + " Expected:\n" + _infoTransactions + "\n"
                  + " Found:\n" + _existingTransactions);
        }
        final HashMap<String, TableInfo.Column> _columnsAccounts = new HashMap<String, TableInfo.Column>(5);
        _columnsAccounts.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAccounts.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAccounts.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAccounts.put("openingBalanceLaari", new TableInfo.Column("openingBalanceLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAccounts.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAccounts = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAccounts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAccounts = new TableInfo("accounts", _columnsAccounts, _foreignKeysAccounts, _indicesAccounts);
        final TableInfo _existingAccounts = TableInfo.read(db, "accounts");
        if (!_infoAccounts.equals(_existingAccounts)) {
          return new RoomOpenHelper.ValidationResult(false, "accounts(com.mybudget.app.data.AccountEntity).\n"
                  + " Expected:\n" + _infoAccounts + "\n"
                  + " Found:\n" + _existingAccounts);
        }
        final HashMap<String, TableInfo.Column> _columnsAccountEntries = new HashMap<String, TableInfo.Column>(7);
        _columnsAccountEntries.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAccountEntries.put("accountId", new TableInfo.Column("accountId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAccountEntries.put("linkedTransactionId", new TableInfo.Column("linkedTransactionId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAccountEntries.put("deltaLaari", new TableInfo.Column("deltaLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAccountEntries.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAccountEntries.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAccountEntries.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAccountEntries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAccountEntries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAccountEntries = new TableInfo("account_entries", _columnsAccountEntries, _foreignKeysAccountEntries, _indicesAccountEntries);
        final TableInfo _existingAccountEntries = TableInfo.read(db, "account_entries");
        if (!_infoAccountEntries.equals(_existingAccountEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "account_entries(com.mybudget.app.data.AccountEntryEntity).\n"
                  + " Expected:\n" + _infoAccountEntries + "\n"
                  + " Found:\n" + _existingAccountEntries);
        }
        final HashMap<String, TableInfo.Column> _columnsBudgets = new HashMap<String, TableInfo.Column>(7);
        _columnsBudgets.put("monthKey", new TableInfo.Column("monthKey", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("mode", new TableInfo.Column("mode", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("familyId", new TableInfo.Column("familyId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("budgetLimitLaari", new TableInfo.Column("budgetLimitLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("spentLaari", new TableInfo.Column("spentLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("fundedLaari", new TableInfo.Column("fundedLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("returnedLaari", new TableInfo.Column("returnedLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBudgets = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBudgets = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBudgets = new TableInfo("budgets", _columnsBudgets, _foreignKeysBudgets, _indicesBudgets);
        final TableInfo _existingBudgets = TableInfo.read(db, "budgets");
        if (!_infoBudgets.equals(_existingBudgets)) {
          return new RoomOpenHelper.ValidationResult(false, "budgets(com.mybudget.app.data.BudgetEntity).\n"
                  + " Expected:\n" + _infoBudgets + "\n"
                  + " Found:\n" + _existingBudgets);
        }
        final HashMap<String, TableInfo.Column> _columnsSavingsGoals = new HashMap<String, TableInfo.Column>(6);
        _columnsSavingsGoals.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavingsGoals.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavingsGoals.put("targetLaari", new TableInfo.Column("targetLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavingsGoals.put("savedLaari", new TableInfo.Column("savedLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavingsGoals.put("accountId", new TableInfo.Column("accountId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSavingsGoals.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSavingsGoals = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSavingsGoals = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSavingsGoals = new TableInfo("savings_goals", _columnsSavingsGoals, _foreignKeysSavingsGoals, _indicesSavingsGoals);
        final TableInfo _existingSavingsGoals = TableInfo.read(db, "savings_goals");
        if (!_infoSavingsGoals.equals(_existingSavingsGoals)) {
          return new RoomOpenHelper.ValidationResult(false, "savings_goals(com.mybudget.app.data.SavingsGoalEntity).\n"
                  + " Expected:\n" + _infoSavingsGoals + "\n"
                  + " Found:\n" + _existingSavingsGoals);
        }
        final HashMap<String, TableInfo.Column> _columnsShoppingItems = new HashMap<String, TableInfo.Column>(9);
        _columnsShoppingItems.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShoppingItems.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShoppingItems.put("quantity", new TableInfo.Column("quantity", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShoppingItems.put("unit", new TableInfo.Column("unit", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShoppingItems.put("unitPriceLaari", new TableInfo.Column("unitPriceLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShoppingItems.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShoppingItems.put("purchased", new TableInfo.Column("purchased", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShoppingItems.put("mode", new TableInfo.Column("mode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsShoppingItems.put("familyId", new TableInfo.Column("familyId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysShoppingItems = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesShoppingItems = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoShoppingItems = new TableInfo("shopping_items", _columnsShoppingItems, _foreignKeysShoppingItems, _indicesShoppingItems);
        final TableInfo _existingShoppingItems = TableInfo.read(db, "shopping_items");
        if (!_infoShoppingItems.equals(_existingShoppingItems)) {
          return new RoomOpenHelper.ValidationResult(false, "shopping_items(com.mybudget.app.data.ShoppingItemEntity).\n"
                  + " Expected:\n" + _infoShoppingItems + "\n"
                  + " Found:\n" + _existingShoppingItems);
        }
        final HashMap<String, TableInfo.Column> _columnsPriceRecords = new HashMap<String, TableInfo.Column>(7);
        _columnsPriceRecords.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceRecords.put("productName", new TableInfo.Column("productName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceRecords.put("shopName", new TableInfo.Column("shopName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceRecords.put("unit", new TableInfo.Column("unit", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceRecords.put("packageSize", new TableInfo.Column("packageSize", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceRecords.put("priceLaari", new TableInfo.Column("priceLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPriceRecords.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPriceRecords = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPriceRecords = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPriceRecords = new TableInfo("price_records", _columnsPriceRecords, _foreignKeysPriceRecords, _indicesPriceRecords);
        final TableInfo _existingPriceRecords = TableInfo.read(db, "price_records");
        if (!_infoPriceRecords.equals(_existingPriceRecords)) {
          return new RoomOpenHelper.ValidationResult(false, "price_records(com.mybudget.app.data.PriceRecordEntity).\n"
                  + " Expected:\n" + _infoPriceRecords + "\n"
                  + " Found:\n" + _existingPriceRecords);
        }
        final HashMap<String, TableInfo.Column> _columnsBills = new HashMap<String, TableInfo.Column>(8);
        _columnsBills.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("amountLaari", new TableInfo.Column("amountLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("dueDate", new TableInfo.Column("dueDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("recurrence", new TableInfo.Column("recurrence", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("paid", new TableInfo.Column("paid", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBills = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBills = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBills = new TableInfo("bills", _columnsBills, _foreignKeysBills, _indicesBills);
        final TableInfo _existingBills = TableInfo.read(db, "bills");
        if (!_infoBills.equals(_existingBills)) {
          return new RoomOpenHelper.ValidationResult(false, "bills(com.mybudget.app.data.BillEntity).\n"
                  + " Expected:\n" + _infoBills + "\n"
                  + " Found:\n" + _existingBills);
        }
        final HashMap<String, TableInfo.Column> _columnsPlans = new HashMap<String, TableInfo.Column>(6);
        _columnsPlans.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlans.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlans.put("dueDate", new TableInfo.Column("dueDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlans.put("priority", new TableInfo.Column("priority", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlans.put("reminderEnabled", new TableInfo.Column("reminderEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlans.put("completed", new TableInfo.Column("completed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPlans = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPlans = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPlans = new TableInfo("plans", _columnsPlans, _foreignKeysPlans, _indicesPlans);
        final TableInfo _existingPlans = TableInfo.read(db, "plans");
        if (!_infoPlans.equals(_existingPlans)) {
          return new RoomOpenHelper.ValidationResult(false, "plans(com.mybudget.app.data.PlanEntity).\n"
                  + " Expected:\n" + _infoPlans + "\n"
                  + " Found:\n" + _existingPlans);
        }
        final HashMap<String, TableInfo.Column> _columnsReceiptRecords = new HashMap<String, TableInfo.Column>(11);
        _columnsReceiptRecords.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptRecords.put("shopName", new TableInfo.Column("shopName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptRecords.put("receiptDate", new TableInfo.Column("receiptDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptRecords.put("totalLaari", new TableInfo.Column("totalLaari", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptRecords.put("gstLaari", new TableInfo.Column("gstLaari", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptRecords.put("uncertainTax", new TableInfo.Column("uncertainTax", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptRecords.put("rawText", new TableInfo.Column("rawText", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptRecords.put("confirmedByUser", new TableInfo.Column("confirmedByUser", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptRecords.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptRecords.put("mode", new TableInfo.Column("mode", "TEXT", true, 0, "'PERSONAL'", TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptRecords.put("familyId", new TableInfo.Column("familyId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysReceiptRecords = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesReceiptRecords = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoReceiptRecords = new TableInfo("receipt_records", _columnsReceiptRecords, _foreignKeysReceiptRecords, _indicesReceiptRecords);
        final TableInfo _existingReceiptRecords = TableInfo.read(db, "receipt_records");
        if (!_infoReceiptRecords.equals(_existingReceiptRecords)) {
          return new RoomOpenHelper.ValidationResult(false, "receipt_records(com.mybudget.app.data.ReceiptRecordEntity).\n"
                  + " Expected:\n" + _infoReceiptRecords + "\n"
                  + " Found:\n" + _existingReceiptRecords);
        }
        final HashMap<String, TableInfo.Column> _columnsDuplicatePaymentAlerts = new HashMap<String, TableInfo.Column>(8);
        _columnsDuplicatePaymentAlerts.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDuplicatePaymentAlerts.put("firstTransactionId", new TableInfo.Column("firstTransactionId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDuplicatePaymentAlerts.put("secondTransactionId", new TableInfo.Column("secondTransactionId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDuplicatePaymentAlerts.put("amountLaari", new TableInfo.Column("amountLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDuplicatePaymentAlerts.put("merchantName", new TableInfo.Column("merchantName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDuplicatePaymentAlerts.put("windowMinutes", new TableInfo.Column("windowMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDuplicatePaymentAlerts.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDuplicatePaymentAlerts.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDuplicatePaymentAlerts = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDuplicatePaymentAlerts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDuplicatePaymentAlerts = new TableInfo("duplicate_payment_alerts", _columnsDuplicatePaymentAlerts, _foreignKeysDuplicatePaymentAlerts, _indicesDuplicatePaymentAlerts);
        final TableInfo _existingDuplicatePaymentAlerts = TableInfo.read(db, "duplicate_payment_alerts");
        if (!_infoDuplicatePaymentAlerts.equals(_existingDuplicatePaymentAlerts)) {
          return new RoomOpenHelper.ValidationResult(false, "duplicate_payment_alerts(com.mybudget.app.data.DuplicatePaymentAlertEntity).\n"
                  + " Expected:\n" + _infoDuplicatePaymentAlerts + "\n"
                  + " Found:\n" + _existingDuplicatePaymentAlerts);
        }
        final HashMap<String, TableInfo.Column> _columnsCategories = new HashMap<String, TableInfo.Column>(4);
        _columnsCategories.put("mode", new TableInfo.Column("mode", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("name", new TableInfo.Column("name", "TEXT", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("monthlyLimitLaari", new TableInfo.Column("monthlyLimitLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("color", new TableInfo.Column("color", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCategories = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCategories = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCategories = new TableInfo("categories", _columnsCategories, _foreignKeysCategories, _indicesCategories);
        final TableInfo _existingCategories = TableInfo.read(db, "categories");
        if (!_infoCategories.equals(_existingCategories)) {
          return new RoomOpenHelper.ValidationResult(false, "categories(com.mybudget.app.data.CategoryEntity).\n"
                  + " Expected:\n" + _infoCategories + "\n"
                  + " Found:\n" + _existingCategories);
        }
        final HashMap<String, TableInfo.Column> _columnsBillPayments = new HashMap<String, TableInfo.Column>(6);
        _columnsBillPayments.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBillPayments.put("billId", new TableInfo.Column("billId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBillPayments.put("amountLaari", new TableInfo.Column("amountLaari", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBillPayments.put("paidAt", new TableInfo.Column("paidAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBillPayments.put("method", new TableInfo.Column("method", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBillPayments.put("note", new TableInfo.Column("note", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBillPayments = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBillPayments = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBillPayments = new TableInfo("bill_payments", _columnsBillPayments, _foreignKeysBillPayments, _indicesBillPayments);
        final TableInfo _existingBillPayments = TableInfo.read(db, "bill_payments");
        if (!_infoBillPayments.equals(_existingBillPayments)) {
          return new RoomOpenHelper.ValidationResult(false, "bill_payments(com.mybudget.app.data.BillPaymentEntity).\n"
                  + " Expected:\n" + _infoBillPayments + "\n"
                  + " Found:\n" + _existingBillPayments);
        }
        final HashMap<String, TableInfo.Column> _columnsReceiptItems = new HashMap<String, TableInfo.Column>(7);
        _columnsReceiptItems.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptItems.put("receiptId", new TableInfo.Column("receiptId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptItems.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptItems.put("quantityMilli", new TableInfo.Column("quantityMilli", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptItems.put("unitPriceLaari", new TableInfo.Column("unitPriceLaari", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptItems.put("totalLaari", new TableInfo.Column("totalLaari", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReceiptItems.put("userConfirmed", new TableInfo.Column("userConfirmed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysReceiptItems = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesReceiptItems = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoReceiptItems = new TableInfo("receipt_items", _columnsReceiptItems, _foreignKeysReceiptItems, _indicesReceiptItems);
        final TableInfo _existingReceiptItems = TableInfo.read(db, "receipt_items");
        if (!_infoReceiptItems.equals(_existingReceiptItems)) {
          return new RoomOpenHelper.ValidationResult(false, "receipt_items(com.mybudget.app.data.ReceiptItemEntity).\n"
                  + " Expected:\n" + _infoReceiptItems + "\n"
                  + " Found:\n" + _existingReceiptItems);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "a78fd4849d024202783da6a9bce388c5", "9a5f957d312587bfad2b7b525ac64365");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "transactions","accounts","account_entries","budgets","savings_goals","shopping_items","price_records","bills","plans","receipt_records","duplicate_payment_alerts","categories","bill_payments","receipt_items");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `transactions`");
      _db.execSQL("DELETE FROM `accounts`");
      _db.execSQL("DELETE FROM `account_entries`");
      _db.execSQL("DELETE FROM `budgets`");
      _db.execSQL("DELETE FROM `savings_goals`");
      _db.execSQL("DELETE FROM `shopping_items`");
      _db.execSQL("DELETE FROM `price_records`");
      _db.execSQL("DELETE FROM `bills`");
      _db.execSQL("DELETE FROM `plans`");
      _db.execSQL("DELETE FROM `receipt_records`");
      _db.execSQL("DELETE FROM `duplicate_payment_alerts`");
      _db.execSQL("DELETE FROM `categories`");
      _db.execSQL("DELETE FROM `bill_payments`");
      _db.execSQL("DELETE FROM `receipt_items`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(TransactionDao.class, TransactionDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AccountDao.class, AccountDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BudgetDao.class, BudgetDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CategoryDao.class, CategoryDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BillDao.class, BillDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ShoppingDao.class, ShoppingDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PriceDao.class, PriceDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PlanDao.class, PlanDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SavingsGoalDao.class, SavingsGoalDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ReceiptDao.class, ReceiptDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public TransactionDao transactionDao() {
    if (_transactionDao != null) {
      return _transactionDao;
    } else {
      synchronized(this) {
        if(_transactionDao == null) {
          _transactionDao = new TransactionDao_Impl(this);
        }
        return _transactionDao;
      }
    }
  }

  @Override
  public AccountDao accountDao() {
    if (_accountDao != null) {
      return _accountDao;
    } else {
      synchronized(this) {
        if(_accountDao == null) {
          _accountDao = new AccountDao_Impl(this);
        }
        return _accountDao;
      }
    }
  }

  @Override
  public BudgetDao budgetDao() {
    if (_budgetDao != null) {
      return _budgetDao;
    } else {
      synchronized(this) {
        if(_budgetDao == null) {
          _budgetDao = new BudgetDao_Impl(this);
        }
        return _budgetDao;
      }
    }
  }

  @Override
  public CategoryDao categoryDao() {
    if (_categoryDao != null) {
      return _categoryDao;
    } else {
      synchronized(this) {
        if(_categoryDao == null) {
          _categoryDao = new CategoryDao_Impl(this);
        }
        return _categoryDao;
      }
    }
  }

  @Override
  public BillDao billDao() {
    if (_billDao != null) {
      return _billDao;
    } else {
      synchronized(this) {
        if(_billDao == null) {
          _billDao = new BillDao_Impl(this);
        }
        return _billDao;
      }
    }
  }

  @Override
  public ShoppingDao shoppingDao() {
    if (_shoppingDao != null) {
      return _shoppingDao;
    } else {
      synchronized(this) {
        if(_shoppingDao == null) {
          _shoppingDao = new ShoppingDao_Impl(this);
        }
        return _shoppingDao;
      }
    }
  }

  @Override
  public PriceDao priceDao() {
    if (_priceDao != null) {
      return _priceDao;
    } else {
      synchronized(this) {
        if(_priceDao == null) {
          _priceDao = new PriceDao_Impl(this);
        }
        return _priceDao;
      }
    }
  }

  @Override
  public PlanDao planDao() {
    if (_planDao != null) {
      return _planDao;
    } else {
      synchronized(this) {
        if(_planDao == null) {
          _planDao = new PlanDao_Impl(this);
        }
        return _planDao;
      }
    }
  }

  @Override
  public SavingsGoalDao savingsGoalDao() {
    if (_savingsGoalDao != null) {
      return _savingsGoalDao;
    } else {
      synchronized(this) {
        if(_savingsGoalDao == null) {
          _savingsGoalDao = new SavingsGoalDao_Impl(this);
        }
        return _savingsGoalDao;
      }
    }
  }

  @Override
  public ReceiptDao receiptDao() {
    if (_receiptDao != null) {
      return _receiptDao;
    } else {
      synchronized(this) {
        if(_receiptDao == null) {
          _receiptDao = new ReceiptDao_Impl(this);
        }
        return _receiptDao;
      }
    }
  }
}
