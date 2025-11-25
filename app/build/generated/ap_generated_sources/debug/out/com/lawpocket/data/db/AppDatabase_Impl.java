package com.lawpocket.data.db;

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
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile LegalArticleDao _legalArticleDao;

  private volatile LegalCaseDao _legalCaseDao;

  private volatile AnnotationDao _annotationDao;

  private volatile CitationDao _citationDao;

  private volatile UserDao _userDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `legal_articles` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `section` TEXT NOT NULL, `title` TEXT NOT NULL, `body` TEXT NOT NULL, `category` TEXT NOT NULL, `bookmarked` INTEGER NOT NULL)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_legal_articles_section` ON `legal_articles` (`section`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_legal_articles_category` ON `legal_articles` (`category`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `legal_cases` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `caseName` TEXT NOT NULL, `caseNumber` TEXT NOT NULL, `clientName` TEXT, `description` TEXT, `caseType` TEXT, `createdDate` INTEGER NOT NULL, `lastModifiedDate` INTEGER NOT NULL, `isActive` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `annotations` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `articleId` INTEGER NOT NULL, `type` TEXT NOT NULL, `content` TEXT NOT NULL, `startIndex` INTEGER NOT NULL, `endIndex` INTEGER NOT NULL, `color` TEXT, `noteText` TEXT, `createdDate` INTEGER NOT NULL, `lastModifiedDate` INTEGER NOT NULL, FOREIGN KEY(`articleId`) REFERENCES `legal_articles`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_annotations_articleId` ON `annotations` (`articleId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `citations` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `articleId` INTEGER NOT NULL, `citationStyle` TEXT NOT NULL, `formattedCitation` TEXT NOT NULL, `caseName` TEXT, `volume` TEXT, `reporter` TEXT, `page` TEXT, `court` TEXT, `year` TEXT, `url` TEXT, `createdDate` INTEGER NOT NULL, `lastModifiedDate` INTEGER NOT NULL, FOREIGN KEY(`articleId`) REFERENCES `legal_articles`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_citations_articleId` ON `citations` (`articleId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `email` TEXT NOT NULL, `passwordHash` TEXT NOT NULL, `fullName` TEXT, `lawFirm` TEXT, `phoneNumber` TEXT, `isEmailVerified` INTEGER NOT NULL, `createdDate` INTEGER NOT NULL, `lastLoginDate` INTEGER NOT NULL, `isActive` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5214d777013c7765d28c4d2cfa28515d')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `legal_articles`");
        db.execSQL("DROP TABLE IF EXISTS `legal_cases`");
        db.execSQL("DROP TABLE IF EXISTS `annotations`");
        db.execSQL("DROP TABLE IF EXISTS `citations`");
        db.execSQL("DROP TABLE IF EXISTS `users`");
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
        db.execSQL("PRAGMA foreign_keys = ON");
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
        final HashMap<String, TableInfo.Column> _columnsLegalArticles = new HashMap<String, TableInfo.Column>(6);
        _columnsLegalArticles.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalArticles.put("section", new TableInfo.Column("section", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalArticles.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalArticles.put("body", new TableInfo.Column("body", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalArticles.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalArticles.put("bookmarked", new TableInfo.Column("bookmarked", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLegalArticles = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLegalArticles = new HashSet<TableInfo.Index>(2);
        _indicesLegalArticles.add(new TableInfo.Index("index_legal_articles_section", false, Arrays.asList("section"), Arrays.asList("ASC")));
        _indicesLegalArticles.add(new TableInfo.Index("index_legal_articles_category", false, Arrays.asList("category"), Arrays.asList("ASC")));
        final TableInfo _infoLegalArticles = new TableInfo("legal_articles", _columnsLegalArticles, _foreignKeysLegalArticles, _indicesLegalArticles);
        final TableInfo _existingLegalArticles = TableInfo.read(db, "legal_articles");
        if (!_infoLegalArticles.equals(_existingLegalArticles)) {
          return new RoomOpenHelper.ValidationResult(false, "legal_articles(com.lawpocket.data.db.LegalArticle).\n"
                  + " Expected:\n" + _infoLegalArticles + "\n"
                  + " Found:\n" + _existingLegalArticles);
        }
        final HashMap<String, TableInfo.Column> _columnsLegalCases = new HashMap<String, TableInfo.Column>(9);
        _columnsLegalCases.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalCases.put("caseName", new TableInfo.Column("caseName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalCases.put("caseNumber", new TableInfo.Column("caseNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalCases.put("clientName", new TableInfo.Column("clientName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalCases.put("description", new TableInfo.Column("description", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalCases.put("caseType", new TableInfo.Column("caseType", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalCases.put("createdDate", new TableInfo.Column("createdDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalCases.put("lastModifiedDate", new TableInfo.Column("lastModifiedDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLegalCases.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLegalCases = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLegalCases = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLegalCases = new TableInfo("legal_cases", _columnsLegalCases, _foreignKeysLegalCases, _indicesLegalCases);
        final TableInfo _existingLegalCases = TableInfo.read(db, "legal_cases");
        if (!_infoLegalCases.equals(_existingLegalCases)) {
          return new RoomOpenHelper.ValidationResult(false, "legal_cases(com.lawpocket.data.db.LegalCase).\n"
                  + " Expected:\n" + _infoLegalCases + "\n"
                  + " Found:\n" + _existingLegalCases);
        }
        final HashMap<String, TableInfo.Column> _columnsAnnotations = new HashMap<String, TableInfo.Column>(10);
        _columnsAnnotations.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnotations.put("articleId", new TableInfo.Column("articleId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnotations.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnotations.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnotations.put("startIndex", new TableInfo.Column("startIndex", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnotations.put("endIndex", new TableInfo.Column("endIndex", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnotations.put("color", new TableInfo.Column("color", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnotations.put("noteText", new TableInfo.Column("noteText", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnotations.put("createdDate", new TableInfo.Column("createdDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAnnotations.put("lastModifiedDate", new TableInfo.Column("lastModifiedDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAnnotations = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysAnnotations.add(new TableInfo.ForeignKey("legal_articles", "CASCADE", "NO ACTION", Arrays.asList("articleId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesAnnotations = new HashSet<TableInfo.Index>(1);
        _indicesAnnotations.add(new TableInfo.Index("index_annotations_articleId", false, Arrays.asList("articleId"), Arrays.asList("ASC")));
        final TableInfo _infoAnnotations = new TableInfo("annotations", _columnsAnnotations, _foreignKeysAnnotations, _indicesAnnotations);
        final TableInfo _existingAnnotations = TableInfo.read(db, "annotations");
        if (!_infoAnnotations.equals(_existingAnnotations)) {
          return new RoomOpenHelper.ValidationResult(false, "annotations(com.lawpocket.data.db.Annotation).\n"
                  + " Expected:\n" + _infoAnnotations + "\n"
                  + " Found:\n" + _existingAnnotations);
        }
        final HashMap<String, TableInfo.Column> _columnsCitations = new HashMap<String, TableInfo.Column>(13);
        _columnsCitations.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitations.put("articleId", new TableInfo.Column("articleId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitations.put("citationStyle", new TableInfo.Column("citationStyle", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitations.put("formattedCitation", new TableInfo.Column("formattedCitation", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitations.put("caseName", new TableInfo.Column("caseName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitations.put("volume", new TableInfo.Column("volume", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitations.put("reporter", new TableInfo.Column("reporter", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitations.put("page", new TableInfo.Column("page", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitations.put("court", new TableInfo.Column("court", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitations.put("year", new TableInfo.Column("year", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitations.put("url", new TableInfo.Column("url", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitations.put("createdDate", new TableInfo.Column("createdDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCitations.put("lastModifiedDate", new TableInfo.Column("lastModifiedDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCitations = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysCitations.add(new TableInfo.ForeignKey("legal_articles", "CASCADE", "NO ACTION", Arrays.asList("articleId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesCitations = new HashSet<TableInfo.Index>(1);
        _indicesCitations.add(new TableInfo.Index("index_citations_articleId", false, Arrays.asList("articleId"), Arrays.asList("ASC")));
        final TableInfo _infoCitations = new TableInfo("citations", _columnsCitations, _foreignKeysCitations, _indicesCitations);
        final TableInfo _existingCitations = TableInfo.read(db, "citations");
        if (!_infoCitations.equals(_existingCitations)) {
          return new RoomOpenHelper.ValidationResult(false, "citations(com.lawpocket.data.db.Citation).\n"
                  + " Expected:\n" + _infoCitations + "\n"
                  + " Found:\n" + _existingCitations);
        }
        final HashMap<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(10);
        _columnsUsers.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("email", new TableInfo.Column("email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("passwordHash", new TableInfo.Column("passwordHash", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("fullName", new TableInfo.Column("fullName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("lawFirm", new TableInfo.Column("lawFirm", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("phoneNumber", new TableInfo.Column("phoneNumber", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("isEmailVerified", new TableInfo.Column("isEmailVerified", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("createdDate", new TableInfo.Column("createdDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("lastLoginDate", new TableInfo.Column("lastLoginDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
        final TableInfo _existingUsers = TableInfo.read(db, "users");
        if (!_infoUsers.equals(_existingUsers)) {
          return new RoomOpenHelper.ValidationResult(false, "users(com.lawpocket.data.db.User).\n"
                  + " Expected:\n" + _infoUsers + "\n"
                  + " Found:\n" + _existingUsers);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "5214d777013c7765d28c4d2cfa28515d", "c6cae36a130b280590ee54a382cd983a");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "legal_articles","legal_cases","annotations","citations","users");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `legal_articles`");
      _db.execSQL("DELETE FROM `legal_cases`");
      _db.execSQL("DELETE FROM `annotations`");
      _db.execSQL("DELETE FROM `citations`");
      _db.execSQL("DELETE FROM `users`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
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
    _typeConvertersMap.put(LegalArticleDao.class, LegalArticleDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(LegalCaseDao.class, LegalCaseDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AnnotationDao.class, AnnotationDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CitationDao.class, CitationDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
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
  public LegalArticleDao legalArticleDao() {
    if (_legalArticleDao != null) {
      return _legalArticleDao;
    } else {
      synchronized(this) {
        if(_legalArticleDao == null) {
          _legalArticleDao = new LegalArticleDao_Impl(this);
        }
        return _legalArticleDao;
      }
    }
  }

  @Override
  public LegalCaseDao legalCaseDao() {
    if (_legalCaseDao != null) {
      return _legalCaseDao;
    } else {
      synchronized(this) {
        if(_legalCaseDao == null) {
          _legalCaseDao = new LegalCaseDao_Impl(this);
        }
        return _legalCaseDao;
      }
    }
  }

  @Override
  public AnnotationDao annotationDao() {
    if (_annotationDao != null) {
      return _annotationDao;
    } else {
      synchronized(this) {
        if(_annotationDao == null) {
          _annotationDao = new AnnotationDao_Impl(this);
        }
        return _annotationDao;
      }
    }
  }

  @Override
  public CitationDao citationDao() {
    if (_citationDao != null) {
      return _citationDao;
    } else {
      synchronized(this) {
        if(_citationDao == null) {
          _citationDao = new CitationDao_Impl(this);
        }
        return _citationDao;
      }
    }
  }

  @Override
  public UserDao userDao() {
    if (_userDao != null) {
      return _userDao;
    } else {
      synchronized(this) {
        if(_userDao == null) {
          _userDao = new UserDao_Impl(this);
        }
        return _userDao;
      }
    }
  }
}
