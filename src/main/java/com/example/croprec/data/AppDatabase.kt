import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.croprec.data.RecommendationDao
import com.example.croprec.data.RecommendationEntity
import androidx.room.Room


@Database(entities = [RecommendationEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun recommendationDao(): RecommendationDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "croprec.db"
                ).build().also { instance = it }
            }
    }
}
