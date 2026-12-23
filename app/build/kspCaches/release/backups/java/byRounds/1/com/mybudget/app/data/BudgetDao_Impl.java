package com.mybudget.app.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class BudgetDao_Impl implements BudgetDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<BudgetEntity> __insertionAdapterOfBudgetEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSpent;

  public BudgetDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBudgetEntity = new EntityInsertionAdapter<BudgetEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `budgets` (`monthKey`,`mode`,`familyId`,`budgetLimitLaari`,`spentLaari`,`fundedLaari`,`returnedLaari`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final BudgetEntity entity) {
        statement.bindString(1, entity.getMonthKey());
        statement.bindString(2, entity.getMode());
        if (entity.getFamilyId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getFamilyId());
        }
        statement.bindLong(4, entity.getBudgetLimitLaari());
        statement.bindLong(5, entity.getSpentLaari());
        statement.bindLong(6, entity.getFundedLaari());
        statement.bindLong(7, entity.getReturnedLaari());
      }
    };
    this.__preparedStmtOfUpdateSpent = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE budgets SET spentLaari=? WHERE monthKey=? AND mode=?";
        return _query;
      }
    };
  }

  @Override
  public Object upsert(final BudgetEntity budget, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfBudgetEntity.insert(budget);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateSpent(final String monthKey, final String mode, final long spent,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateSpent.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, spent);
        _argIndex = 2;
        _stmt.bindString(_argIndex, monthKey);
        _argIndex = 3;
        _stmt.bindString(_argIndex, mode);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateSpent.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object find(final String monthKey, final String mode,
      final Continuation<? super BudgetEntity> $completion) {
    final String _sql = "SELECT * FROM budgets WHERE monthKey=? AND mode=? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, monthKey);
    _argIndex = 2;
    _statement.bindString(_argIndex, mode);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<BudgetEntity>() {
      @Override
      @Nullable
      public BudgetEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfMonthKey = CursorUtil.getColumnIndexOrThrow(_cursor, "monthKey");
          final int _cursorIndexOfMode = CursorUtil.getColumnIndexOrThrow(_cursor, "mode");
          final int _cursorIndexOfFamilyId = CursorUtil.getColumnIndexOrThrow(_cursor, "familyId");
          final int _cursorIndexOfBudgetLimitLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "budgetLimitLaari");
          final int _cursorIndexOfSpentLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "spentLaari");
          final int _cursorIndexOfFundedLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "fundedLaari");
          final int _cursorIndexOfReturnedLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "returnedLaari");
          final BudgetEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpMonthKey;
            _tmpMonthKey = _cursor.getString(_cursorIndexOfMonthKey);
            final String _tmpMode;
            _tmpMode = _cursor.getString(_cursorIndexOfMode);
            final String _tmpFamilyId;
            if (_cursor.isNull(_cursorIndexOfFamilyId)) {
              _tmpFamilyId = null;
            } else {
              _tmpFamilyId = _cursor.getString(_cursorIndexOfFamilyId);
            }
            final long _tmpBudgetLimitLaari;
            _tmpBudgetLimitLaari = _cursor.getLong(_cursorIndexOfBudgetLimitLaari);
            final long _tmpSpentLaari;
            _tmpSpentLaari = _cursor.getLong(_cursorIndexOfSpentLaari);
            final long _tmpFundedLaari;
            _tmpFundedLaari = _cursor.getLong(_cursorIndexOfFundedLaari);
            final long _tmpReturnedLaari;
            _tmpReturnedLaari = _cursor.getLong(_cursorIndexOfReturnedLaari);
            _result = new BudgetEntity(_tmpMonthKey,_tmpMode,_tmpFamilyId,_tmpBudgetLimitLaari,_tmpSpentLaari,_tmpFundedLaari,_tmpReturnedLaari);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<BudgetEntity> observe(final String monthKey, final String mode) {
    final String _sql = "SELECT * FROM budgets WHERE monthKey=? AND mode=? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, monthKey);
    _argIndex = 2;
    _statement.bindString(_argIndex, mode);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"budgets"}, new Callable<BudgetEntity>() {
      @Override
      @Nullable
      public BudgetEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfMonthKey = CursorUtil.getColumnIndexOrThrow(_cursor, "monthKey");
          final int _cursorIndexOfMode = CursorUtil.getColumnIndexOrThrow(_cursor, "mode");
          final int _cursorIndexOfFamilyId = CursorUtil.getColumnIndexOrThrow(_cursor, "familyId");
          final int _cursorIndexOfBudgetLimitLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "budgetLimitLaari");
          final int _cursorIndexOfSpentLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "spentLaari");
          final int _cursorIndexOfFundedLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "fundedLaari");
          final int _cursorIndexOfReturnedLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "returnedLaari");
          final BudgetEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpMonthKey;
            _tmpMonthKey = _cursor.getString(_cursorIndexOfMonthKey);
            final String _tmpMode;
            _tmpMode = _cursor.getString(_cursorIndexOfMode);
            final String _tmpFamilyId;
            if (_cursor.isNull(_cursorIndexOfFamilyId)) {
              _tmpFamilyId = null;
            } else {
              _tmpFamilyId = _cursor.getString(_cursorIndexOfFamilyId);
            }
            final long _tmpBudgetLimitLaari;
            _tmpBudgetLimitLaari = _cursor.getLong(_cursorIndexOfBudgetLimitLaari);
            final long _tmpSpentLaari;
            _tmpSpentLaari = _cursor.getLong(_cursorIndexOfSpentLaari);
            final long _tmpFundedLaari;
            _tmpFundedLaari = _cursor.getLong(_cursorIndexOfFundedLaari);
            final long _tmpReturnedLaari;
            _tmpReturnedLaari = _cursor.getLong(_cursorIndexOfReturnedLaari);
            _result = new BudgetEntity(_tmpMonthKey,_tmpMode,_tmpFamilyId,_tmpBudgetLimitLaari,_tmpSpentLaari,_tmpFundedLaari,_tmpReturnedLaari);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<BudgetEntity>> history(final String mode) {
    final String _sql = "SELECT * FROM budgets WHERE mode=? ORDER BY monthKey DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, mode);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"budgets"}, new Callable<List<BudgetEntity>>() {
      @Override
      @NonNull
      public List<BudgetEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfMonthKey = CursorUtil.getColumnIndexOrThrow(_cursor, "monthKey");
          final int _cursorIndexOfMode = CursorUtil.getColumnIndexOrThrow(_cursor, "mode");
          final int _cursorIndexOfFamilyId = CursorUtil.getColumnIndexOrThrow(_cursor, "familyId");
          final int _cursorIndexOfBudgetLimitLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "budgetLimitLaari");
          final int _cursorIndexOfSpentLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "spentLaari");
          final int _cursorIndexOfFundedLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "fundedLaari");
          final int _cursorIndexOfReturnedLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "returnedLaari");
          final List<BudgetEntity> _result = new ArrayList<BudgetEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final BudgetEntity _item;
            final String _tmpMonthKey;
            _tmpMonthKey = _cursor.getString(_cursorIndexOfMonthKey);
            final String _tmpMode;
            _tmpMode = _cursor.getString(_cursorIndexOfMode);
            final String _tmpFamilyId;
            if (_cursor.isNull(_cursorIndexOfFamilyId)) {
              _tmpFamilyId = null;
            } else {
              _tmpFamilyId = _cursor.getString(_cursorIndexOfFamilyId);
            }
            final long _tmpBudgetLimitLaari;
            _tmpBudgetLimitLaari = _cursor.getLong(_cursorIndexOfBudgetLimitLaari);
            final long _tmpSpentLaari;
            _tmpSpentLaari = _cursor.getLong(_cursorIndexOfSpentLaari);
            final long _tmpFundedLaari;
            _tmpFundedLaari = _cursor.getLong(_cursorIndexOfFundedLaari);
            final long _tmpReturnedLaari;
            _tmpReturnedLaari = _cursor.getLong(_cursorIndexOfReturnedLaari);
            _item = new BudgetEntity(_tmpMonthKey,_tmpMode,_tmpFamilyId,_tmpBudgetLimitLaari,_tmpSpentLaari,_tmpFundedLaari,_tmpReturnedLaari);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
