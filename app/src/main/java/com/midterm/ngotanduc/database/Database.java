package com.midterm.ngotanduc.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.midterm.ngotanduc.model.Book;
import com.midterm.ngotanduc.model.BorrowingHistory;
import java.util.ArrayList;
import java.util.List;

public class Database extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "LibraryDB";
    private static final int DATABASE_VERSION = 1;

    // Books table
    private static final String TABLE_BOOKS = "books";
    private static final String BOOK_ID = "id";
    private static final String BOOK_TITLE = "title";
    private static final String BOOK_AUTHOR = "author";
    private static final String BOOK_YEAR = "publication_year";
    private static final String BOOK_PAGES = "number_of_pages";
    private static final String BOOK_GENRE = "genre";
    private static final String BOOK_STATUS = "status";
    private static final String BOOK_COVER = "cover_image";

    // Borrowing history table
    private static final String TABLE_HISTORY = "borrowing_history";
    private static final String HISTORY_ID = "id";
    private static final String HISTORY_BOOK_ID = "book_id";
    private static final String HISTORY_BOOK_TITLE = "book_title";
    private static final String HISTORY_BORROW_DATE = "borrow_date";
    private static final String HISTORY_DUE_DATE = "due_date";
    private static final String HISTORY_RETURN_DATE = "return_date";
    private static final String HISTORY_STATUS = "status";

    public Database(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_BOOKS_TABLE = "CREATE TABLE " + TABLE_BOOKS + "("
                + BOOK_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + BOOK_TITLE + " TEXT,"
                + BOOK_AUTHOR + " TEXT,"
                + BOOK_YEAR + " INTEGER,"
                + BOOK_PAGES + " INTEGER,"
                + BOOK_GENRE + " TEXT,"
                + BOOK_STATUS + " TEXT,"
                + BOOK_COVER + " TEXT"
                + ")";
        db.execSQL(CREATE_BOOKS_TABLE);

        String CREATE_HISTORY_TABLE = "CREATE TABLE " + TABLE_HISTORY + "("
                + HISTORY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + HISTORY_BOOK_ID + " INTEGER,"
                + HISTORY_BOOK_TITLE + " TEXT,"
                + HISTORY_BORROW_DATE + " INTEGER,"
                + HISTORY_DUE_DATE + " INTEGER,"
                + HISTORY_RETURN_DATE + " INTEGER,"
                + HISTORY_STATUS + " TEXT"
                + ")";
        db.execSQL(CREATE_HISTORY_TABLE);

        insertSampleData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HISTORY);
        onCreate(db);
    }

    private void insertSampleData(SQLiteDatabase db) {
        ContentValues values = new ContentValues();

        values.put(BOOK_TITLE, "Basic Java");
        values.put(BOOK_AUTHOR, "Nguyễn Văn A");
        values.put(BOOK_YEAR, 2019);
        values.put(BOOK_PAGES, 320);
        values.put(BOOK_GENRE, "IT");
        values.put(BOOK_STATUS, "Available");
        values.put(BOOK_COVER, "Basic Java");
        db.insert(TABLE_BOOKS, null, values);

        values.clear();
        values.put(BOOK_TITLE, "Artificial Intelligence");
        values.put(BOOK_AUTHOR, "Trần Thị B");
        values.put(BOOK_YEAR, 2020);
        values.put(BOOK_PAGES, 450);
        values.put(BOOK_GENRE, "IT");
        values.put(BOOK_STATUS, "Borrowed");
        values.put(BOOK_COVER, "Artificial Intelligence");
        db.insert(TABLE_BOOKS, null, values);

        values.clear();
        values.put(BOOK_TITLE, "Database");
        values.put(BOOK_AUTHOR, "Lê Văn C");
        values.put(BOOK_YEAR, 2018);
        values.put(BOOK_PAGES, 380);
        values.put(BOOK_GENRE, "IT");
        values.put(BOOK_STATUS, "Available");
        values.put(BOOK_COVER, "Database");
        db.insert(TABLE_BOOKS, null, values);
    }

    public long addBook(Book book) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(BOOK_TITLE, book.getTitle());
        values.put(BOOK_AUTHOR, book.getAuthor());
        values.put(BOOK_YEAR, book.getPublicationYear());
        values.put(BOOK_PAGES, book.getNumberOfPages());
        values.put(BOOK_GENRE, book.getGenre());
        values.put(BOOK_STATUS, book.getStatus());
        values.put(BOOK_COVER, book.getCoverImage());

        long id = db.insert(TABLE_BOOKS, null, values);
        db.close();
        return id;
    }

    public List<Book> getAllBooks() {
        List<Book> bookList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOKS;

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Book book = new Book();
                book.setId(cursor.getInt(0));
                book.setTitle(cursor.getString(1));
                book.setAuthor(cursor.getString(2));
                book.setPublicationYear(cursor.getInt(3));
                book.setNumberOfPages(cursor.getInt(4));
                book.setGenre(cursor.getString(5));
                book.setStatus(cursor.getString(6));
                book.setCoverImage(cursor.getString(7));
                bookList.add(book);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return bookList;
    }

    public Book getBook(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_BOOKS, null, BOOK_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null);

        Book book = null;
        if (cursor != null && cursor.moveToFirst()) {
            book = new Book();
            book.setId(cursor.getInt(0));
            book.setTitle(cursor.getString(1));
            book.setAuthor(cursor.getString(2));
            book.setPublicationYear(cursor.getInt(3));
            book.setNumberOfPages(cursor.getInt(4));
            book.setGenre(cursor.getString(5));
            book.setStatus(cursor.getString(6));
            book.setCoverImage(cursor.getString(7));
            cursor.close();
        }

        db.close();
        return book;
    }

    public int updateBook(Book book) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(BOOK_TITLE, book.getTitle());
        values.put(BOOK_AUTHOR, book.getAuthor());
        values.put(BOOK_YEAR, book.getPublicationYear());
        values.put(BOOK_PAGES, book.getNumberOfPages());
        values.put(BOOK_GENRE, book.getGenre());
        values.put(BOOK_STATUS, book.getStatus());
        values.put(BOOK_COVER, book.getCoverImage());

        int rowsAffected = db.update(TABLE_BOOKS, values, BOOK_ID + "=?",
                new String[]{String.valueOf(book.getId())});
        db.close();
        return rowsAffected;
    }

    public long addBorrowingHistory(BorrowingHistory history) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(HISTORY_BOOK_ID, history.getBookId());
        values.put(HISTORY_BOOK_TITLE, history.getBookTitle());
        values.put(HISTORY_BORROW_DATE, history.getBorrowDate());
        values.put(HISTORY_DUE_DATE, history.getDueDate());
        values.put(HISTORY_RETURN_DATE, history.getReturnDate());
        values.put(HISTORY_STATUS, history.getStatus());

        long id = db.insert(TABLE_HISTORY, null, values);
        db.close();
        return id;
    }

    public List<BorrowingHistory> getAllBorrowingHistory() {
        List<BorrowingHistory> historyList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_HISTORY +
                " WHERE " + HISTORY_STATUS + " != 'Returned' ORDER BY " + HISTORY_DUE_DATE;

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                BorrowingHistory history = new BorrowingHistory();
                history.setId(cursor.getInt(0));
                history.setBookId(cursor.getInt(1));
                history.setBookTitle(cursor.getString(2));
                history.setBorrowDate(cursor.getLong(3));
                history.setDueDate(cursor.getLong(4));
                history.setReturnDate(cursor.getLong(5));
                history.setStatus(cursor.getString(6));

                int daysRemaining = history.getDaysRemaining();
                if (daysRemaining < 0 && !history.getStatus().equals("Returned")) {
                    history.setStatus("Overdue");
                } else if (!history.getStatus().equals("Returned")) {
                    history.setStatus("Active");
                }

                historyList.add(history);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return historyList;
    }

    public int updateBorrowingHistory(BorrowingHistory history) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(HISTORY_BOOK_ID, history.getBookId());
        values.put(HISTORY_BOOK_TITLE, history.getBookTitle());
        values.put(HISTORY_BORROW_DATE, history.getBorrowDate());
        values.put(HISTORY_DUE_DATE, history.getDueDate());
        values.put(HISTORY_RETURN_DATE, history.getReturnDate());
        values.put(HISTORY_STATUS, history.getStatus());

        int rowsAffected = db.update(TABLE_HISTORY, values, HISTORY_ID + "=?",
                new String[]{String.valueOf(history.getId())});
        db.close();
        return rowsAffected;
    }

    public BorrowingHistory getActiveBorrowingByBookId(int bookId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_HISTORY, null,
                HISTORY_BOOK_ID + "=? AND " + HISTORY_STATUS + " != 'Returned'",
                new String[]{String.valueOf(bookId)}, null, null, null);

        BorrowingHistory history = null;
        if (cursor != null && cursor.moveToFirst()) {
            history = new BorrowingHistory();
            history.setId(cursor.getInt(0));
            history.setBookId(cursor.getInt(1));
            history.setBookTitle(cursor.getString(2));
            history.setBorrowDate(cursor.getLong(3));
            history.setDueDate(cursor.getLong(4));
            history.setReturnDate(cursor.getLong(5));
            history.setStatus(cursor.getString(6));
            cursor.close();
        }

        db.close();
        return history;
    }
}

