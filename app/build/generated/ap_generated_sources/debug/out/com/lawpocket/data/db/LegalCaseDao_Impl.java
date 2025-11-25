package com.lawpocket.data.db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class LegalCaseDao_Impl implements LegalCaseDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<LegalCase> __insertionAdapterOfLegalCase;

  private final EntityDeletionOrUpdateAdapter<LegalCase> __deletionAdapterOfLegalCase;

  private final EntityDeletionOrUpdateAdapter<LegalCase> __updateAdapterOfLegalCase;

  private final SharedSQLiteStatement __preparedStmtOfArchiveCase;

  public LegalCaseDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLegalCase = new EntityInsertionAdapter<LegalCase>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `legal_cases` (`id`,`caseName`,`caseNumber`,`clientName`,`description`,`caseType`,`createdDate`,`lastModifiedDate`,`isActive`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final LegalCase entity) {
        statement.bindLong(1, entity.id);
        if (entity.caseName == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.caseName);
        }
        if (entity.caseNumber == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.caseNumber);
        }
        if (entity.clientName == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.clientName);
        }
        if (entity.description == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.description);
        }
        if (entity.caseType == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.caseType);
        }
        statement.bindLong(7, entity.createdDate);
        statement.bindLong(8, entity.lastModifiedDate);
        final int _tmp = entity.isActive ? 1 : 0;
        statement.bindLong(9, _tmp);
      }
    };
    this.__deletionAdapterOfLegalCase = new EntityDeletionOrUpdateAdapter<LegalCase>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `legal_cases` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final LegalCase entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfLegalCase = new EntityDeletionOrUpdateAdapter<LegalCase>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `legal_cases` SET `id` = ?,`caseName` = ?,`caseNumber` = ?,`clientName` = ?,`description` = ?,`caseType` = ?,`createdDate` = ?,`lastModifiedDate` = ?,`isActive` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final LegalCase entity) {
        statement.bindLong(1, entity.id);
        if (entity.caseName == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.caseName);
        }
        if (entity.caseNumber == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.caseNumber);
        }
        if (entity.clientName == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.clientName);
        }
        if (entity.description == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.description);
        }
        if (entity.caseType == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.caseType);
        }
        statement.bindLong(7, entity.createdDate);
        statement.bindLong(8, entity.lastModifiedDate);
        final int _tmp = entity.isActive ? 1 : 0;
        statement.bindLong(9, _tmp);
        statement.bindLong(10, entity.id);
      }
    };
    this.__preparedStmtOfArchiveCase = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE legal_cases SET isActive = 0 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public long insert(final LegalCase legalCase) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfLegalCase.insertAndReturnId(legalCase);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final LegalCase legalCase) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfLegalCase.handle(legalCase);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final LegalCase legalCase) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfLegalCase.handle(legalCase);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void archiveCase(final long caseId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfArchiveCase.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, caseId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfArchiveCase.release(_stmt);
    }
  }

  @Override
  public LiveData<List<LegalCase>> getAllActiveCases() {
    final String _sql = "SELECT * FROM legal_cases WHERE isActive = 1 ORDER BY lastModifiedDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"legal_cases"}, false, new Callable<List<LegalCase>>() {
      @Override
      @Nullable
      public List<LegalCase> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCaseName = CursorUtil.getColumnIndexOrThrow(_cursor, "caseName");
          final int _cursorIndexOfCaseNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "caseNumber");
          final int _cursorIndexOfClientName = CursorUtil.getColumnIndexOrThrow(_cursor, "clientName");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCaseType = CursorUtil.getColumnIndexOrThrow(_cursor, "caseType");
          final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
          final int _cursorIndexOfLastModifiedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModifiedDate");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<LegalCase> _result = new ArrayList<LegalCase>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LegalCase _item;
            final String _tmpCaseName;
            if (_cursor.isNull(_cursorIndexOfCaseName)) {
              _tmpCaseName = null;
            } else {
              _tmpCaseName = _cursor.getString(_cursorIndexOfCaseName);
            }
            final String _tmpCaseNumber;
            if (_cursor.isNull(_cursorIndexOfCaseNumber)) {
              _tmpCaseNumber = null;
            } else {
              _tmpCaseNumber = _cursor.getString(_cursorIndexOfCaseNumber);
            }
            final String _tmpClientName;
            if (_cursor.isNull(_cursorIndexOfClientName)) {
              _tmpClientName = null;
            } else {
              _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpCaseType;
            if (_cursor.isNull(_cursorIndexOfCaseType)) {
              _tmpCaseType = null;
            } else {
              _tmpCaseType = _cursor.getString(_cursorIndexOfCaseType);
            }
            _item = new LegalCase(_tmpCaseName,_tmpCaseNumber,_tmpClientName,_tmpDescription,_tmpCaseType);
            _item.id = _cursor.getLong(_cursorIndexOfId);
            _item.createdDate = _cursor.getLong(_cursorIndexOfCreatedDate);
            _item.lastModifiedDate = _cursor.getLong(_cursorIndexOfLastModifiedDate);
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _item.isActive = _tmp != 0;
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
  public LegalCase getCaseById(final long caseId) {
    final String _sql = "SELECT * FROM legal_cases WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, caseId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfCaseName = CursorUtil.getColumnIndexOrThrow(_cursor, "caseName");
      final int _cursorIndexOfCaseNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "caseNumber");
      final int _cursorIndexOfClientName = CursorUtil.getColumnIndexOrThrow(_cursor, "clientName");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfCaseType = CursorUtil.getColumnIndexOrThrow(_cursor, "caseType");
      final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
      final int _cursorIndexOfLastModifiedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModifiedDate");
      final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
      final LegalCase _result;
      if (_cursor.moveToFirst()) {
        final String _tmpCaseName;
        if (_cursor.isNull(_cursorIndexOfCaseName)) {
          _tmpCaseName = null;
        } else {
          _tmpCaseName = _cursor.getString(_cursorIndexOfCaseName);
        }
        final String _tmpCaseNumber;
        if (_cursor.isNull(_cursorIndexOfCaseNumber)) {
          _tmpCaseNumber = null;
        } else {
          _tmpCaseNumber = _cursor.getString(_cursorIndexOfCaseNumber);
        }
        final String _tmpClientName;
        if (_cursor.isNull(_cursorIndexOfClientName)) {
          _tmpClientName = null;
        } else {
          _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
        }
        final String _tmpDescription;
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _tmpDescription = null;
        } else {
          _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
        }
        final String _tmpCaseType;
        if (_cursor.isNull(_cursorIndexOfCaseType)) {
          _tmpCaseType = null;
        } else {
          _tmpCaseType = _cursor.getString(_cursorIndexOfCaseType);
        }
        _result = new LegalCase(_tmpCaseName,_tmpCaseNumber,_tmpClientName,_tmpDescription,_tmpCaseType);
        _result.id = _cursor.getLong(_cursorIndexOfId);
        _result.createdDate = _cursor.getLong(_cursorIndexOfCreatedDate);
        _result.lastModifiedDate = _cursor.getLong(_cursorIndexOfLastModifiedDate);
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsActive);
        _result.isActive = _tmp != 0;
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<List<LegalCase>> searchCases(final String query) {
    final String _sql = "SELECT * FROM legal_cases WHERE caseName LIKE '%' || ? || '%' OR clientName LIKE '%' || ? || '%' OR caseNumber LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    _argIndex = 2;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    _argIndex = 3;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"legal_cases"}, false, new Callable<List<LegalCase>>() {
      @Override
      @Nullable
      public List<LegalCase> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCaseName = CursorUtil.getColumnIndexOrThrow(_cursor, "caseName");
          final int _cursorIndexOfCaseNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "caseNumber");
          final int _cursorIndexOfClientName = CursorUtil.getColumnIndexOrThrow(_cursor, "clientName");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfCaseType = CursorUtil.getColumnIndexOrThrow(_cursor, "caseType");
          final int _cursorIndexOfCreatedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "createdDate");
          final int _cursorIndexOfLastModifiedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModifiedDate");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<LegalCase> _result = new ArrayList<LegalCase>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LegalCase _item;
            final String _tmpCaseName;
            if (_cursor.isNull(_cursorIndexOfCaseName)) {
              _tmpCaseName = null;
            } else {
              _tmpCaseName = _cursor.getString(_cursorIndexOfCaseName);
            }
            final String _tmpCaseNumber;
            if (_cursor.isNull(_cursorIndexOfCaseNumber)) {
              _tmpCaseNumber = null;
            } else {
              _tmpCaseNumber = _cursor.getString(_cursorIndexOfCaseNumber);
            }
            final String _tmpClientName;
            if (_cursor.isNull(_cursorIndexOfClientName)) {
              _tmpClientName = null;
            } else {
              _tmpClientName = _cursor.getString(_cursorIndexOfClientName);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpCaseType;
            if (_cursor.isNull(_cursorIndexOfCaseType)) {
              _tmpCaseType = null;
            } else {
              _tmpCaseType = _cursor.getString(_cursorIndexOfCaseType);
            }
            _item = new LegalCase(_tmpCaseName,_tmpCaseNumber,_tmpClientName,_tmpDescription,_tmpCaseType);
            _item.id = _cursor.getLong(_cursorIndexOfId);
            _item.createdDate = _cursor.getLong(_cursorIndexOfCreatedDate);
            _item.lastModifiedDate = _cursor.getLong(_cursorIndexOfLastModifiedDate);
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _item.isActive = _tmp != 0;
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
  public LiveData<Integer> getActiveCaseCount() {
    final String _sql = "SELECT COUNT(*) FROM legal_cases WHERE isActive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"legal_cases"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
