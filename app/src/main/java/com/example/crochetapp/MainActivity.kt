package com.example.crochetapp

//imports
import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.crochetapp.ui.theme.CrochetAppTheme
import com.example.crochetapp.screens.HomeScreen
import com.example.crochetapp.navigation.AppNavigation
import androidx.room.Room
import androidx.activity.viewModels
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.crochetapp.data.local.AppDatabase
import com.example.crochetapp.data.repository.ProjectRepository
import com.example.crochetapp.viewmodel.ProjectViewModel

class MainActivity : FragmentActivity() {

    //initialise room database
    private val database by lazy {

        Room.databaseBuilder(

            applicationContext,
            AppDatabase::class.java,
            "crochet_database"

        )
            //Reference: GenAi see prompt(s) (04) in report
            //upgrade from ver1 to 2 without changes
            .addMigrations(AppDatabase.MIGRATION_1_2)
            .build()

    }

    //connect the repository to the database
    private val repository by lazy {

        ProjectRepository(database.projectDataAccess())

    }

    //create the ViewModel
    //reference: GenAi see prompt(s) (05) in report
    private val projectViewModel: ProjectViewModel by viewModels {

        viewModelFactory {

            initializer {

                ProjectViewModel(repository)

            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            CrochetAppTheme {

                AppNavigation(projectViewModel)

            }
        }
    }
}