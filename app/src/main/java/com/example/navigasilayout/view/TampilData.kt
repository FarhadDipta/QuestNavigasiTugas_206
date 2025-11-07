package com.example.navigasilayout.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navigasilayout.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TampilData(
    OnBackBtnClick: () -> Unit,
    onBackToHomeClick: () -> Unit = {}
){
    val items = listOf(
        Pair(first = stringResource(id = R.string.nama_lengkap), second = "Contoh Nama"),
        Pair(first = stringResource(id = R.string.jenis_kelamin), second = "Lainnya"),
        Pair(first = stringResource(id = R.string.alamat), second = "Yogyakarta")
    )
    Scaffold(
        modifier = Modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Data Pendaftaran",
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.mediumTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary, // Using primary color
                    titleContentColor = Color.White
                )
            )
        }){ isiRuang ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = isiRuang)
                .padding(24.dp), // Added general padding
            verticalArrangement = Arrangement.SpaceBetween
        ){
            Column(
                verticalArrangement = Arrangement.spacedBy(
                    space = 16.dp // Increased space between cards
                )
            ){
                items.forEach { item ->
                    ElevatedCard(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ){
                        Column(modifier = Modifier.padding(16.dp)) { // Added internal padding
                            Text(
                                text = item.first.uppercase(),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.secondary // Color to stand out
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = item.second,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 24.sp, // Increased font size for data
                                color = MaterialTheme.colorScheme.primary
                            )
                            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(height = 32.dp))

                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    onClick = OnBackBtnClick
                ){
                    Text(text = "Kembali ke Formulir", fontSize = 16.sp)
                }
                Spacer(modifier = Modifier.height(height = 10.dp))
                OutlinedButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    onClick = onBackToHomeClick
                ){
                    Text(text = "Kembali ke Home", fontSize = 16.sp)
                }
            }
        }
    }
}