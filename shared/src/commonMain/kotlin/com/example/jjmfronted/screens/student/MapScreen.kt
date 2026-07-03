package com.example.jjmfronted.screens.student

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jjmfronted.maps.MapViewComposable
import com.example.jjmfronted.models.MockData
import com.example.jjmfronted.models.MockCompany
import com.example.jjmfronted.models.MockVacancy
import com.example.jjmfronted.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    onBack: () -> Unit,
    onVacancyClick: (MockVacancy) -> Unit
) {
    var selectedCompany by remember { mutableStateOf<MockCompany?>(null) }
    var showVacancies by remember { mutableStateOf(false) }

    val companyVacancies = selectedCompany?.let { company ->
        MockData.vacancies.filter { it.companyId == company.id && it.isActive }
    } ?: emptyList()

    Column(modifier = Modifier.fillMaxSize().background(Gray50)) {
        TopAppBar(
            title = { Text("Mapa de empresas") },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Text("<", fontSize = 20.sp, color = Color.White)
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Blue800,
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White
            )
        )

        Box(modifier = Modifier.fillMaxWidth().weight(1f)) {
            MapViewComposable(
                companies = MockData.companies,
                selectedCompany = selectedCompany,
                onCompanyClick = { company ->
                    selectedCompany = company
                    showVacancies = false
                },
                modifier = Modifier.fillMaxSize()
            )

            // Indicador de n�mero de empresas en el mapa
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color.White.copy(alpha = 0.9f),
                shadowElevation = 4.dp,
                modifier = Modifier.padding(12.dp).align(Alignment.TopStart)
            ) {
                Text(
                    "${MockData.companies.size} empresas en Tulancingo",
                    color = Gray900,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        // Panel inferior con info de la empresa seleccionada
        if (selectedCompany != null && !showVacancies) {
            CompanyInfoPanel(
                company = selectedCompany!!,
                vacancyCount = companyVacancies.size,
                onClose = { selectedCompany = null },
                onViewVacancies = { showVacancies = true }
            )
        }

        // Lista de vacantes de la empresa seleccionada
        if (showVacancies && selectedCompany != null) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 300.dp),
                color = Color.White,
                shadowElevation = 8.dp
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Vacantes de ${selectedCompany!!.name}",
                            fontWeight = FontWeight.SemiBold,
                            color = Gray900,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = { showVacancies = false }) {
                            Text("Volver", color = Blue700)
                        }
                    }
                    if (companyVacancies.isEmpty()) {
                        Text(
                            "No hay vacantes disponibles",
                            color = Gray600,
                            modifier = Modifier.padding(16.dp),
                            fontSize = 13.sp
                        )
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(companyVacancies) { vacancy ->
                                Card(
                                    shape = RoundedCornerShape(12.dp),
                                    colors = CardDefaults.cardColors(containerColor = Gray50),
                                    modifier = Modifier.fillMaxWidth().clickable { onVacancyClick(vacancy) }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(vacancy.title, fontWeight = FontWeight.Medium, color = Gray900, fontSize = 14.sp)
                                            Text(vacancy.area, color = Gray600, fontSize = 12.sp)
                                        }
                                        Text("\u27A1", fontSize = 16.sp, color = Blue700)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CompanyInfoPanel(
    company: MockCompany,
    vacancyCount: Int,
    onClose: () -> Unit,
    onViewVacancies: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(company.name, fontWeight = FontWeight.Bold, color = Gray900, fontSize = 16.sp)
                    Text(company.industry, color = Blue700, fontSize = 13.sp)
                }
                IconButton(onClick = onClose) {
                    Text("\u2715", fontSize = 18.sp, color = Gray900)
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("\uD83D\uDCCD", fontSize = 14.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text(company.location, color = Gray600, fontSize = 12.sp)
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(company.description, color = Gray600, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onViewVacancies,
                modifier = Modifier.fillMaxWidth().height(40.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Blue800)
            ) {
                Text("\uD83D\uDCBC $vacancyCount vacante(s) disponible(s)", fontSize = 13.sp)
            }
        }
    }
}
