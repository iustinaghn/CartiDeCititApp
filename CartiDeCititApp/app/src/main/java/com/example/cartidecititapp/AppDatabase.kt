package com.example.cartidecititapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.cartidecititapp.model.Carte
import com.example.cartidecititapp.model.CarteCuDescriere
import com.example.cartidecititapp.model.User
import com.example.cartidecititapp.data.CarteCuDescriereDao
import com.example.cartidecititapp.data.UserDao
import com.example.cartidecititapp.CarteDao
import com.example.cartidecititapp.NoteCarte
import com.example.cartidecititapp.NoteDao
import com.example.cartidecititapp.repository.CarteRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Carte::class, CarteCuDescriere::class, User::class, NoteCarte::class],
    version = 12
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun carteDao(): CarteDao
    abstract fun carteCuDescriereDao(): CarteCuDescriereDao
    abstract fun userDao(): UserDao
    abstract fun noteDao(): NoteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "carti_database"
                )
                    .fallbackToDestructiveMigration()
                  //  .addCallback(roomCallback(context))
                    .build()
                    .also { INSTANCE = it }
            }
        }

//        private fun roomCallback(context: Context): RoomDatabase.Callback {
//            return object : RoomDatabase.Callback() {
//                override fun onCreate(db: SupportSQLiteDatabase) {
//                    super.onCreate(db)
//                    CoroutineScope(Dispatchers.IO).launch {
//                        val database = INSTANCE!!
//                        val repository = CarteRepository(database.carteDao())
//
//                        val cartiInitiale = listOf(
//                            Carte(titlu = "Micul Prinț", autor = "Antoine de Saint-Exupéry"),
//                            Carte(titlu = "1984", autor = "George Orwell"),
//                            Carte(titlu = "Pânza de păianjen", autor = "Cella Serghi")
//                        )
//
//                        repository.insertAll(cartiInitiale)
//                    }
//                }
//            }
//        }


    }
}
