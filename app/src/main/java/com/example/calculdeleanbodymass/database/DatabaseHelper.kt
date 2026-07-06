package com.example.calculdeleanbodymass.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.calculdeleanbodymass.model.HistoryModel

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object {
        private const val DATABASE_NAME = "LeanMass.db"
        private const val DATABASE_VERSION = 1


        const val TABLE_USERS = "users"
        const val COL_USER_ID = "id"
        const val COL_USER_EMAIL = "email"
        const val COL_USER_PASSWORD = "password"

        // Table History
        const val TABLE_HISTORY = "history"
        const val COL_HIST_ID = "id"
        const val COL_HIST_DATE = "date_calcul"
        const val COL_HIST_WEIGHT = "poids"
        const val COL_HIST_HEIGHT = "taille"
        const val COL_HIST_GENDER = "sexe"
        const val COL_HIST_LBM = "lbm"
        const val COL_HIST_STATUS = "statut"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createUsersTable = """
            CREATE TABLE $TABLE_USERS (
                $COL_USER_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_USER_EMAIL TEXT UNIQUE,
                $COL_USER_PASSWORD TEXT
            )
        """.trimIndent()
        db.execSQL(createUsersTable)

        val createHistoryTable = """
            CREATE TABLE $TABLE_HISTORY (
                $COL_HIST_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_HIST_DATE TEXT,
                $COL_HIST_WEIGHT REAL,
                $COL_HIST_HEIGHT REAL,
                $COL_HIST_GENDER TEXT,
                $COL_HIST_LBM REAL,
                $COL_HIST_STATUS TEXT
            )
        """.trimIndent()
        db.execSQL(createHistoryTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_HISTORY")
        onCreate(db)
    }

    fun insertUser(email: String, password: String): Boolean {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COL_USER_EMAIL, email)
            put(COL_USER_PASSWORD, password)
        }

        val result = db.insert(TABLE_USERS, null, values)
        return result != -1L
    }

    fun checkUser(email: String, password: String): Boolean {
        val db = this.readableDatabase
        val columns = arrayOf(COL_USER_ID)
        val selection = "$COL_USER_EMAIL = ? AND $COL_USER_PASSWORD = ?"
        val selectionArgs = arrayOf(email, password)

        val cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null)
        val count = cursor.count
        cursor.close()

        return count > 0
    }
    fun insertHistory(date: String, weight: Double, height: Double, gender: String, lbm: Double, status: String): Boolean {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COL_HIST_DATE, date)
            put(COL_HIST_WEIGHT, weight)
            put(COL_HIST_HEIGHT, height)
            put(COL_HIST_GENDER, gender)
            put(COL_HIST_LBM, lbm)
            put(COL_HIST_STATUS, status)
        }
        val result = db.insert(TABLE_HISTORY, null, values)
        return result != -1L
    }

    fun getAllHistory(): ArrayList<HistoryModel> {
        val historyList = ArrayList<HistoryModel>()
        val db = this.readableDatabase

        val selectQuery = "SELECT * FROM $TABLE_HISTORY ORDER BY $COL_HIST_ID DESC"
        val cursor = db.rawQuery(selectQuery, null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_HIST_ID))
                val date = cursor.getString(cursor.getColumnIndexOrThrow(COL_HIST_DATE))
                val weight = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_HIST_WEIGHT))
                val height = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_HIST_HEIGHT))
                val gender = cursor.getString(cursor.getColumnIndexOrThrow(COL_HIST_GENDER))
                val lbm = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_HIST_LBM))
                val status = cursor.getString(cursor.getColumnIndexOrThrow(COL_HIST_STATUS))

                val item = HistoryModel(id, date, weight, height, gender, lbm, status)
                historyList.add(item)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return historyList
    }

    fun deleteHistoryItem(id: Int): Boolean {
        val db = this.writableDatabase
        val result = db.delete(TABLE_HISTORY, "$COL_HIST_ID = ?", arrayOf(id.toString()))
        return result > 0
    }
}