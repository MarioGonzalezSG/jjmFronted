package com.example.jjmfronted.maps

import android.content.Context
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.FrameLayout
import android.widget.TextView
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.example.jjmfronted.models.MockCompany
import org.osmdroid.config.Configuration
import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.MapEventsOverlay
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.compass.CompassOverlay
import org.osmdroid.views.overlay.gestures.RotationGestureOverlay

/**
 * Implementaci�n real del mapa para Android usando OSMDroid.
 *
 * OSMDroid renderiza mapas de OpenStreetMap sin necesidad de API keys.
 * El mapa se centra en Tulancingo de Bravo, Hidalgo (20.0833� N, -98.3667� O).
 *
 * Incluye:
 * - Marcadores personalizados para cada empresa
 * - Overlay de ubicaci�n actual
 * - Br�jula
 * - Zoom controls
 * - Gestos de rotaci�n
 */
@Composable
actual fun MapViewComposable(
    companies: List<MockCompany>,
    selectedCompany: MockCompany?,
    onCompanyClick: (MockCompany) -> Unit,
    modifier: Modifier
) {
    // Configuraci�n global de OSMDroid (se ejecuta una vez)
    val context = androidx.compose.ui.platform.LocalContext.current

    AndroidView(
        modifier = modifier,
        factory = { ctx ->
            Configuration.getInstance().apply {
                userAgentValue = ctx.packageName
                // Configurar cache de tiles
                osmdroidTileCache = ctx.cacheDir
            }

            MapView(ctx).apply {
                setTileSource(TileSourceFactory.MAPNIK)
                setMultiTouchControls(true)
                isTilesScaledToDpi = true

                // Centrar en Tulancingo de Bravo, Hidalgo
                controller.setZoom(14.0)
                controller.setCenter(GeoPoint(20.0833, -98.3667))

                // Br�jula
                val compassOverlay = CompassOverlay(ctx, this)
                compassOverlay.enableCompass()
                overlays.add(compassOverlay)

                // Rotaci�n por gestos
                val rotationOverlay = RotationGestureOverlay(this)
                rotationOverlay.isEnabled = true
                overlays.add(rotationOverlay)

                // Evento para ocultar info al tocar el mapa vac�o
                val eventsReceiver = object : MapEventsReceiver {
                    override fun singleTapConfirmedHelper(p: GeoPoint?): Boolean = false
                    override fun longPressHelper(p: GeoPoint?): Boolean = false
                }
                overlays.add(MapEventsOverlay(eventsReceiver))

                // Crear marcadores para cada empresa
                companies.forEach { company ->
                    val marker = Marker(this).apply {
                        position = GeoPoint(company.latitude, company.longitude)
                        title = company.name
                        snippet = company.industry
                        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                        icon = createCompanyMarker(ctx, company.id)

                        setOnMarkerClickListener { _, _ ->
                            onCompanyClick(company)
                            true
                        }
                    }
                    overlays.add(marker)
                }

                // Info flotante para la empresa seleccionada
                if (selectedCompany != null) {
                    controller.animateTo(GeoPoint(
                        selectedCompany.latitude,
                        selectedCompany.longitude
                    ))
                }
            }
        },
        update = { mapView ->
            // Actualizar marcadores si cambia selectedCompany
            if (selectedCompany != null) {
                mapView.controller.animateTo(GeoPoint(
                    selectedCompany.latitude,
                    selectedCompany.longitude
                ))
            }
        }
    )
}

/**
 * Crea un marcador circular con el n�mero de la empresa,
 * similar al estilo actual de la app (c�rculo azul con n�mero blanco).
 */
private fun createCompanyMarker(context: Context, companyId: Int): android.graphics.drawable.Drawable {
    val size = 80
    val textView = TextView(context).apply {
        text = "$companyId"
        textSize = 22f
        setTextColor(android.graphics.Color.WHITE)
        gravity = Gravity.CENTER
        setPadding(0, 0, 0, 0)
    }

    val bg = GradientDrawable().apply {
        shape = GradientDrawable.OVAL
        setSize(size, size)
        setColor(android.graphics.Color.parseColor("#1565C0"))
        setStroke(3, android.graphics.Color.WHITE)
    }

    textView.background = bg

    val layout = FrameLayout(context)
    layout.addView(textView, FrameLayout.LayoutParams(size, size))
    layout.measure(size, size)
    layout.layout(0, 0, size, size)

    val bitmap = android.graphics.Bitmap.createBitmap(size, size, android.graphics.Bitmap.Config.ARGB_8888)
    val canvas = android.graphics.Canvas(bitmap)
    layout.draw(canvas)

    return android.graphics.drawable.BitmapDrawable(context.resources, bitmap)
}
