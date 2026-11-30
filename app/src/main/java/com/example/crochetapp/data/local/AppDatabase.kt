package com.example.crochetapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

//database for the crochet app
@Database(

    entities = [ProjectEntity::class],
    version = 2,
    exportSchema = false

)
abstract class AppDatabase : RoomDatabase() {

    abstract fun projectDataAccess(): ProjectDataAccess

    companion object {

        //Reference: GenAi see prompt(s) (05) in report
        //updates the database without deleting existing projects
        val MIGRATION_1_2 = object : Migration(1, 2) {

            override fun migrate(db: SupportSQLiteDatabase) {

                db.execSQL(

                    "ALTER TABLE projects ADD COLUMN completedRows INTEGER NOT NULL DEFAULT 0"

                )

                db.execSQL(

                    "ALTER TABLE projects ADD COLUMN totalRows INTEGER NOT NULL DEFAULT 0"

                )
            }
        }
    }
}