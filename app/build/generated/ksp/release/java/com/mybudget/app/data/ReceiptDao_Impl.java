package com.mybudget.app.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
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
public final class ReceiptDao_Impl implements ReceiptDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ReceiptRecordEntity> __insertionAdapterOfReceiptRecordEntity;

  private final EntityInsertionAdapter<ReceiptItemEntity> __insertionAdapterOfReceiptItemEntity;

  public ReceiptDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfReceiptRecordEntity = new EntityInsertionAdapter<ReceiptRecordEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `receipt_records` (`id`,`shopName`,`receiptDate`,`totalLaari`,`gstLaari`,`uncertainTax`,`rawText`,`confirmedByUser`,`timestamp`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ReceiptRecordEntity entity) {
        statement.bindString(1, entity.getId());
        if (entity.getShopName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getShopName());
        }
        if (entity.getReceiptDate() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getReceiptDate());
        }
        if (entity.getTotalLaari() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getTotalLaari());
        }
        if (entity.getGstLaari() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getGstLaari());
        }
        final int _tmp = entity.getUncertainTax() ? 1 : 0;
        statement.bindLong(6, _tmp);
        statement.bindString(7, entity.getRawText());
        final int _tmp_1 = entity.getConfirmedByUser() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        statement.bindLong(9, entity.getTimestamp());
      }
    };
    this.__insertionAdapterOfReceiptItemEntity = new EntityInsertionAdapter<ReceiptItemEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `receipt_items` (`id`,`receiptId`,`description`,`quantityMilli`,`unitPriceLaari`,`totalLaari`,`userConfirmed`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ReceiptItemEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getReceiptId());
        statement.bindString(3, entity.getDescription());
        statement.bindLong(4, entity.getQuantityMilli());
        if (entity.getUnitPriceLaari() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getUnitPriceLaari());
        }
        if (entity.getTotalLaari() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getTotalLaari());
        }
        final int _tmp = entity.getUserConfirmed() ? 1 : 0;
        statement.bindLong(7, _tmp);
      }
    };
  }

  @Override
  public Object insert(final ReceiptRecordEntity receipt,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfReceiptRecordEntity.insert(receipt);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertItems(final List<ReceiptItemEntity> items,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfReceiptItemEntity.insert(items);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ReceiptRecordEntity>> observe() {
    final String _sql = "SELECT * FROM receipt_records ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"receipt_records"}, new Callable<List<ReceiptRecordEntity>>() {
      @Override
      @NonNull
      public List<ReceiptRecordEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfShopName = CursorUtil.getColumnIndexOrThrow(_cursor, "shopName");
          final int _cursorIndexOfReceiptDate = CursorUtil.getColumnIndexOrThrow(_cursor, "receiptDate");
          final int _cursorIndexOfTotalLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "totalLaari");
          final int _cursorIndexOfGstLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "gstLaari");
          final int _cursorIndexOfUncertainTax = CursorUtil.getColumnIndexOrThrow(_cursor, "uncertainTax");
          final int _cursorIndexOfRawText = CursorUtil.getColumnIndexOrThrow(_cursor, "rawText");
          final int _cursorIndexOfConfirmedByUser = CursorUtil.getColumnIndexOrThrow(_cursor, "confirmedByUser");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final List<ReceiptRecordEntity> _result = new ArrayList<ReceiptRecordEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReceiptRecordEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpShopName;
            if (_cursor.isNull(_cursorIndexOfShopName)) {
              _tmpShopName = null;
            } else {
              _tmpShopName = _cursor.getString(_cursorIndexOfShopName);
            }
            final Long _tmpReceiptDate;
            if (_cursor.isNull(_cursorIndexOfReceiptDate)) {
              _tmpReceiptDate = null;
            } else {
              _tmpReceiptDate = _cursor.getLong(_cursorIndexOfReceiptDate);
            }
            final Long _tmpTotalLaari;
            if (_cursor.isNull(_cursorIndexOfTotalLaari)) {
              _tmpTotalLaari = null;
            } else {
              _tmpTotalLaari = _cursor.getLong(_cursorIndexOfTotalLaari);
            }
            final Long _tmpGstLaari;
            if (_cursor.isNull(_cursorIndexOfGstLaari)) {
              _tmpGstLaari = null;
            } else {
              _tmpGstLaari = _cursor.getLong(_cursorIndexOfGstLaari);
            }
            final boolean _tmpUncertainTax;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfUncertainTax);
            _tmpUncertainTax = _tmp != 0;
            final String _tmpRawText;
            _tmpRawText = _cursor.getString(_cursorIndexOfRawText);
            final boolean _tmpConfirmedByUser;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfConfirmedByUser);
            _tmpConfirmedByUser = _tmp_1 != 0;
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new ReceiptRecordEntity(_tmpId,_tmpShopName,_tmpReceiptDate,_tmpTotalLaari,_tmpGstLaari,_tmpUncertainTax,_tmpRawText,_tmpConfirmedByUser,_tmpTimestamp);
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

  @Override
  public Object items(final String receiptId,
      final Continuation<? super List<ReceiptItemEntity>> $completion) {
    final String _sql = "SELECT * FROM receipt_items WHERE receiptId=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, receiptId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReceiptItemEntity>>() {
      @Override
      @NonNull
      public List<ReceiptItemEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfReceiptId = CursorUtil.getColumnIndexOrThrow(_cursor, "receiptId");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfQuantityMilli = CursorUtil.getColumnIndexOrThrow(_cursor, "quantityMilli");
          final int _cursorIndexOfUnitPriceLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPriceLaari");
          final int _cursorIndexOfTotalLaari = CursorUtil.getColumnIndexOrThrow(_cursor, "totalLaari");
          final int _cursorIndexOfUserConfirmed = CursorUtil.getColumnIndexOrThrow(_cursor, "userConfirmed");
          final List<ReceiptItemEntity> _result = new ArrayList<ReceiptItemEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReceiptItemEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpReceiptId;
            _tmpReceiptId = _cursor.getString(_cursorIndexOfReceiptId);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final long _tmpQuantityMilli;
            _tmpQuantityMilli = _cursor.getLong(_cursorIndexOfQuantityMilli);
            final Long _tmpUnitPriceLaari;
            if (_cursor.isNull(_cursorIndexOfUnitPriceLaari)) {
              _tmpUnitPriceLaari = null;
            } else {
              _tmpUnitPriceLaari = _cursor.getLong(_cursorIndexOfUnitPriceLaari);
            }
            final Long _tmpTotalLaari;
            if (_cursor.isNull(_cursorIndexOfTotalLaari)) {
              _tmpTotalLaari = null;
            } else {
              _tmpTotalLaari = _cursor.getLong(_cursorIndexOfTotalLaari);
            }
            final boolean _tmpUserConfirmed;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfUserConfirmed);
            _tmpUserConfirmed = _tmp != 0;
            _item = new ReceiptItemEntity(_tmpId,_tmpReceiptId,_tmpDescription,_tmpQuantityMilli,_tmpUnitPriceLaari,_tmpTotalLaari,_tmpUserConfirmed);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
