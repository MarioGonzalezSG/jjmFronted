package com.example.jjmfronted.maps

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.jjmfronted.models.MockCompany

/**
 * Composable expect que renderiza un mapa con marcadores de empresas.
 *
 * En Android la implementaci�n real usa OSMDroid (OpenStreetMap).
 * En iOS se puede implementar con MKMapView en el futuro.
 *
 * @param companies Lista de empresas a mostrar como marcadores
 * @param selectedCompany Empresa actualmente seleccionada (para centrar)
 * @param onCompanyClick Callback al seleccionar un marcador
 * @param modifier Modifier de Compose
 */
@Composable
expect fun MapViewComposable(
    companies: List<MockCompany>,
    selectedCompany: MockCompany?,
    onCompanyClick: (MockCompany) -> Unit,
    modifier: Modifier
)
