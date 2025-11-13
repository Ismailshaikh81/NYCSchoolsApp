package com.example.nycschools.presentation.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nycschools.R
import com.example.nycschools.domain.model.SchoolsListData
import com.example.nycschools.presentation.screens.SchoolDetails
import com.example.nycschools.presentation.viewmodels.SchoolsDetailsViewModel
import com.example.nycschools.presentation.viewmodels.SchoolsListViewModel
import com.example.nycschools.presentation.viewmodels.UiState
import com.example.nycschools.ui.theme.NYCSchoolsTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SchoolsDashboard : ComponentActivity() {
    private val viewModel: SchoolsListViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NYCSchoolsTheme {
                MyAppNavHost()
            }
        }
    }

    @Composable
    fun GetSchoolsList(navController: NavHostController) {
        val state by viewModel.uiState.collectAsState()

        when (state) {
            is UiState.Loading -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Success -> {
                val schoolsList = (state as UiState.Success).data
                val query by viewModel.searchQuery.collectAsState()

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp, 30.dp, 10.dp, 10.dp)
                ) {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { viewModel.onSearchQueryChanged(it) },
                        label = { Text("Search Schools") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        shape = RoundedCornerShape(35.dp),
                        singleLine = true
                    )

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        items(schoolsList) { list ->
                            SchoolsList(
                                schoolsListData = list,
                                onItemClick = {
                                    navController.navigate("details_screen")
                                }
                            )
                        }
                    }
                }
            }

            is UiState.Error -> {
                val msg = (state as UiState.Error).message
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "Error: $msg")
                    Button(onClick = { viewModel.fetchSchoolsList() }) {
                        Text(text = "Retry")
                    }
                }
            }

        }
    }


    @Composable
    fun SchoolsList(schoolsListData: SchoolsListData, onItemClick: (SchoolsListData) -> Unit) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(3.dp,5.dp,3.dp,5.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(15.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable { onItemClick(schoolsListData) }
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = schoolsListData.schoolName.toString(),
                    color = Color.White,
                    modifier = Modifier
                        .height(42.dp)
                        .fillMaxSize(),
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp
                )
            }
        }
    }

    @Composable
    fun MyAppNavHost() {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = "schools_list"
        ) {
            composable("schools_list") {
                GetSchoolsList(navController)
            }
            composable("details_screen") {
                val viewModel: SchoolsDetailsViewModel by viewModels()
                SchoolDetails(viewModel)
            }
        }
    }

}