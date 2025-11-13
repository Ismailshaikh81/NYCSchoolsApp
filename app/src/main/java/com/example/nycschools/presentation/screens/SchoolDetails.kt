package com.example.nycschools.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nycschools.domain.model.SchoolsDetailsData
import com.example.nycschools.presentation.viewmodels.SchoolsDetailsViewModel
import com.example.nycschools.presentation.viewmodels.UiState


@Composable
fun SchoolDetails(viewModel: SchoolsDetailsViewModel) {

    val uiState by viewModel.uiState.collectAsState()

    when (uiState) {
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
            val schoolDetail = (uiState as UiState.Success).data
            LazyVerticalGrid(
                columns = GridCells.Fixed(2), // 👈 2 columns
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 30.dp),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(schoolDetail) { list ->
                    SchoolsDetails(
                        schoolsListData = list
                    )
                }
            }
        }

        is UiState.Error -> Text("Error loading school details")

    }
}


@Composable
fun SchoolsDetails(schoolsListData: SchoolsDetailsData) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(30.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(10.dp)
        ) {
            Column {

                Text(
                    text = "SchoolName : ${schoolsListData.schoolName.toString()}",
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 10.sp,
                    maxLines = 1
                )
                Text(
                    text = "Math : ${schoolsListData.satMathAvgScore.toString()}",
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 13.sp,
                    maxLines = 1
                )
                Text(
                    text = "Writing : ${schoolsListData.satWritingAvgScore.toString()}",
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 13.sp,
                    maxLines = 1
                )
                Text(
                    text = "Reading : ${schoolsListData.satCriticalReadingAvgScore.toString()}",
                    modifier = Modifier.fillMaxWidth(),
                    fontSize = 13.sp,
                    maxLines = 1
                )
            }
        }
    }

}