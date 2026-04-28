@file:OptIn(
    androidx.compose.foundation.layout.ExperimentalLayoutApi::class,
    androidx.compose.material3.ExperimentalMaterial3Api::class
)

package com.borgofood.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.borgofood.app.data.Borgo
import com.borgofood.app.data.MenuItem
import com.borgofood.app.data.MockData
import com.borgofood.app.data.Restaurant
import com.borgofood.app.ui.theme.BorgoFoodTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BorgoFoodTheme {
                BorgoFoodApp()
            }
        }
    }
}

private object Routes {
    const val Welcome = "welcome"
    const val Preferences = "preferences"
    const val Borghi = "borghi"
    const val Restaurants = "restaurants/{borgoId}"
    const val RestaurantDetail = "restaurant/{restaurantId}"
    const val ScanMenu = "scan/{restaurantId}"

    fun restaurants(borgoId: String) = "restaurants/$borgoId"
    fun restaurantDetail(restaurantId: String) = "restaurant/$restaurantId"
    fun scanMenu(restaurantId: String) = "scan/$restaurantId"
}

private enum class MenuStatus(
    val label: String,
    val color: Color,
    val container: Color
) {
    Compatible("Compatibile", Color(0xFF2E7D32), Color(0xFFE8F5E9)),
    NotCompatible("Non compatibile", Color(0xFFB23A3A), Color(0xFFFFEAEA)),
    Verify("Da verificare", Color(0xFF946200), Color(0xFFFFF3CD))
}

private data class RestaurantMatch(
    val restaurant: Restaurant,
    val compatibility: Int,
    val needsVerification: Boolean
)

@Composable
private fun BorgoFoodApp() {
    val navController = rememberNavController()
    val selectedPreferences = remember { mutableStateListOf<String>() }

    NavHost(
        navController = navController,
        startDestination = Routes.Welcome
    ) {
        composable(Routes.Welcome) {
            WelcomeScreen(
                onStart = { navController.navigate(Routes.Preferences) },
                onSkip = { navController.navigate(Routes.Borghi) }
            )
        }
        composable(Routes.Preferences) {
            PreferencesScreen(
                selectedPreferences = selectedPreferences,
                onContinue = { navController.navigate(Routes.Borghi) }
            )
        }
        composable(Routes.Borghi) {
            BorghiScreen(
                navController = navController,
                onBorgoSelected = { navController.navigate(Routes.restaurants(it.id)) }
            )
        }
        composable(
            route = Routes.Restaurants,
            arguments = listOf(navArgument("borgoId") { type = NavType.StringType })
        ) { entry ->
            val borgoId = entry.arguments?.getString("borgoId").orEmpty()
            RestaurantsScreen(
                navController = navController,
                borgo = MockData.borghi.firstOrNull { it.id == borgoId },
                selectedPreferences = selectedPreferences,
                onRestaurantSelected = {
                    navController.navigate(Routes.restaurantDetail(it.id))
                }
            )
        }
        composable(
            route = Routes.RestaurantDetail,
            arguments = listOf(navArgument("restaurantId") { type = NavType.StringType })
        ) { entry ->
            val restaurantId = entry.arguments?.getString("restaurantId").orEmpty()
            RestaurantDetailScreen(
                navController = navController,
                restaurant = MockData.restaurantById(restaurantId),
                selectedPreferences = selectedPreferences,
                onScanMenu = { navController.navigate(Routes.scanMenu(restaurantId)) }
            )
        }
        composable(
            route = Routes.ScanMenu,
            arguments = listOf(navArgument("restaurantId") { type = NavType.StringType })
        ) { entry ->
            val restaurantId = entry.arguments?.getString("restaurantId").orEmpty()
            ScanMenuScreen(
                navController = navController,
                restaurant = MockData.restaurantById(restaurantId),
                selectedPreferences = selectedPreferences
            )
        }
    }
}

@Composable
private fun WelcomeScreen(
    onStart: () -> Unit,
    onSkip: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Spacer(modifier = Modifier.height(44.dp))
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.secondary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "BF",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSecondary,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(32.dp))
                Text(
                    text = "BorgoFood",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .width(56.dp)
                        .height(4.dp)
                        .background(MaterialTheme.colorScheme.secondary)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Trova subito dove puoi mangiare in sicurezza nei borghi italiani.",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(28.dp))
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    PitchBullet("✔ Filtra per allergie")
                    PitchBullet("✔ Scopri ristoranti compatibili")
                    PitchBullet("✔ Evita rischi alimentari")
                }
            }
            Column {
                Button(
                    onClick = onStart,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Scegli preferenze")
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = onSkip,
                    modifier = Modifier.fillMaxWidth(),
                    colors = secondaryButtonColors(),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary)
                ) {
                    Text("Esplora subito")
                }
            }
        }
    }
}

@Composable
private fun PreferencesScreen(
    selectedPreferences: MutableList<String>,
    onContinue: () -> Unit
) {
    BorgoScaffold(
        title = "Preferenze",
        canGoBack = false
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
        ) {
            Text(
                text = "Seleziona le tue esigenze alimentari",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Puoi modificarle durante la sessione. I dati restano solo sul dispositivo.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(28.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MockData.foodPreferences.forEach { preference ->
                    val selected = preference in selectedPreferences
                    FilterChip(
                        selected = selected,
                        onClick = {
                            if (selected) {
                                selectedPreferences.remove(preference)
                            } else {
                                selectedPreferences.add(preference)
                            }
                        },
                        label = { Text(preference) }
                    )
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mostra borghi")
            }
        }
    }
}

@Composable
private fun BorghiScreen(
    navController: NavHostController,
    onBorgoSelected: (Borgo) -> Unit
) {
    BorgoScaffold(
        title = "Borghi",
        navController = navController
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Scegli una destinazione",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            items(MockData.borghi) { borgo ->
                BorgoCard(
                    borgo = borgo,
                    onClick = { onBorgoSelected(borgo) }
                )
            }
        }
    }
}

@Composable
private fun RestaurantsScreen(
    navController: NavHostController,
    borgo: Borgo?,
    selectedPreferences: List<String>,
    onRestaurantSelected: (Restaurant) -> Unit
) {
    val allRestaurants = borgo?.let { MockData.restaurantsForBorgo(it.id) }.orEmpty()
    val rankedRestaurants = allRestaurants
        .map { restaurant ->
            RestaurantMatch(
                restaurant = restaurant,
                compatibility = compatibilityFor(restaurant, selectedPreferences),
                needsVerification = selectedPreferences.isNotEmpty() &&
                    restaurant.tags.none { it in selectedPreferences }
            )
        }
        .sortedByDescending { it.compatibility }
    val compatibleRestaurants = if (selectedPreferences.isEmpty()) {
        rankedRestaurants
    } else {
        rankedRestaurants.filter { !it.needsVerification }
    }
    val visibleRestaurants = if (compatibleRestaurants.isEmpty()) {
        rankedRestaurants.take(2)
    } else {
        compatibleRestaurants
    }
    val showEmptyState = selectedPreferences.isNotEmpty() && compatibleRestaurants.isEmpty()

    BorgoScaffold(
        title = borgo?.name ?: "Ristoranti",
        navController = navController
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = borgo?.description ?: "Borgo non trovato.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(12.dp))
                PreferenceSummary(selectedPreferences)
            }
            if (showEmptyState) {
                item {
                    EmptyState(
                        "Non abbiamo ancora abbastanza dati per queste preferenze in questo borgo.\nPuoi comunque esplorare i ristoranti e verificare i piatti disponibili."
                    )
                }
            }
            items(visibleRestaurants) { match ->
                RestaurantCard(
                    match = match,
                    onClick = { onRestaurantSelected(match.restaurant) }
                )
            }
        }
    }
}

@Composable
private fun RestaurantDetailScreen(
    navController: NavHostController,
    restaurant: Restaurant?,
    selectedPreferences: List<String>,
    onScanMenu: () -> Unit
) {
    BorgoScaffold(
        title = restaurant?.name ?: "Dettaglio",
        navController = navController
    ) { padding ->
        if (restaurant == null) {
            EmptyState(
                text = "Ristorante non trovato.",
                modifier = Modifier.padding(padding)
            )
            return@BorgoScaffold
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Text(
                    text = restaurant.name,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                LocalCuisineBadge(restaurant.cuisine)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${restaurant.priceRange} - ${restaurant.rating}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = restaurant.description,
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = onScanMenu,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Apri scan menu demo")
                }
            }
            item {
                SectionTitle("Menu locale")
            }
            items(restaurant.menu) { item ->
                MenuItemCard(
                    item = item,
                    status = menuStatusFor(item, selectedPreferences)
                )
            }
            item {
                DisclaimerCard()
            }
        }
    }
}

@Composable
private fun ScanMenuScreen(
    navController: NavHostController,
    restaurant: Restaurant?,
    selectedPreferences: List<String>
) {
    BorgoScaffold(
        title = "Scan menu demo",
        navController = navController
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Demo offline",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Simulazione di lettura menu per ${restaurant?.name ?: "un ristorante"}: nessuna fotocamera, nessuna API, solo dati mock.",
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
            item {
                SectionTitle("Piatti riconosciuti")
            }
            items(restaurant?.menu.orEmpty()) { item ->
                MenuItemCard(
                    item = item.copy(description = "Riconosciuto nel menu demo. ${item.description}"),
                    status = menuStatusFor(item, selectedPreferences)
                )
            }
            item {
                Card {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Risultato scan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("3 piatti trovati, allergeni non verificati, suggerimenti basati sui tag locali.")
                    }
                }
            }
        }
    }
}

@Composable
private fun BorgoScaffold(
    title: String,
    navController: NavHostController? = null,
    canGoBack: Boolean = true,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Text(
                            text = title,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    },
                    navigationIcon = {
                        if (canGoBack && navController?.previousBackStackEntry != null) {
                            OutlinedButton(
                                onClick = { navController.popBackStack() },
                                modifier = Modifier.padding(start = 8.dp),
                                colors = secondaryButtonColors(),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary)
                            ) {
                                Text("Indietro")
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp)
                        .background(MaterialTheme.colorScheme.secondary)
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.background,
        content = content
    )
}

@Composable
private fun secondaryButtonColors() = ButtonDefaults.outlinedButtonColors(
    containerColor = MaterialTheme.colorScheme.surface,
    contentColor = MaterialTheme.colorScheme.secondary
)

@Composable
private fun BorgoCard(
    borgo: Borgo,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = borgo.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary
            )
            Text(
                text = borgo.region,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = borgo.description,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(12.dp))
            TagRow(borgo.specialties, localAccent = true)
        }
    }
}

@Composable
private fun PitchBullet(text: String) {
    Surface(
        color = MenuStatus.Compatible.container,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, MenuStatus.Compatible.color.copy(alpha = 0.25f))
    ) {
        Text(
            text = text,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            style = MaterialTheme.typography.bodyLarge,
            color = MenuStatus.Compatible.color,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun LocalCuisineBadge(text: String) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.secondary,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.42f))
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun RestaurantCard(
    match: RestaurantMatch,
    onClick: () -> Unit
) {
    val restaurant = match.restaurant
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .background(MaterialTheme.colorScheme.secondary)
        )
        Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = restaurant.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    LocalCuisineBadge(restaurant.cuisine)
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            CompatibilityBadge(
                text = if (match.needsVerification) {
                    "Compatibilita da verificare"
                } else {
                    "${match.compatibility}% compatibile"
                },
                status = if (match.needsVerification) MenuStatus.Verify else MenuStatus.Compatible
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "${restaurant.priceRange} - ${restaurant.distance} - ${restaurant.rating}",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(14.dp))
            TagRow(restaurant.tags, localAccent = true)
        }
    }
}

@Composable
private fun MenuItemCard(
    item: MenuItem,
    status: MenuStatus
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, status.color.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Text(
                    text = item.name,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = item.price,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            CompatibilityBadge(text = status.label, status = status)
            Spacer(modifier = Modifier.height(10.dp))
            Text(item.description)
            Spacer(modifier = Modifier.height(12.dp))
            TagRow(item.dietaryTags)
        }
    }
}

@Composable
private fun TagRow(
    tags: List<String>,
    localAccent: Boolean = false
) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tags.forEach { tag ->
            AssistChip(
                onClick = {},
                label = { Text(tag) },
                colors = if (localAccent) {
                    AssistChipDefaults.assistChipColors(
                        labelColor = MaterialTheme.colorScheme.secondary,
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                } else {
                    AssistChipDefaults.assistChipColors()
                },
                border = if (localAccent) {
                    BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f))
                } else {
                    AssistChipDefaults.assistChipBorder(enabled = true)
                }
            )
        }
    }
}

@Composable
private fun CompatibilityBadge(
    text: String,
    status: MenuStatus
) {
    Surface(
        color = status.container,
        contentColor = status.color,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, status.color.copy(alpha = 0.45f))
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun DisclaimerCard() {
    Surface(
        color = MenuStatus.Verify.container,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, MenuStatus.Verify.color.copy(alpha = 0.35f))
    ) {
        Text(
            text = "Le informazioni sugli allergeni sono indicative. Verifica sempre con il personale.",
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MenuStatus.Verify.color,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun PreferenceSummary(preferences: List<String>) {
    val text = if (preferences.isEmpty()) {
        "Nessun filtro attivo"
    } else {
        "Filtri: ${preferences.joinToString()}"
    }
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.secondary
    )
}

@Composable
private fun SectionTitle(text: String) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.secondary
        )
        Box(
            modifier = Modifier
                .width(44.dp)
                .height(3.dp)
                .background(MaterialTheme.colorScheme.secondary)
        )
    }
}

@Composable
private fun EmptyState(
    text: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MenuStatus.Verify.container),
        border = BorderStroke(1.dp, MenuStatus.Verify.color.copy(alpha = 0.35f))
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(18.dp),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.SemiBold
        )
    }
}

private fun compatibilityFor(
    restaurant: Restaurant,
    selectedPreferences: List<String>
): Int {
    if (selectedPreferences.isEmpty()) return 100

    val matchedPreferences = selectedPreferences.count { it in restaurant.tags }
    val base = if (matchedPreferences == 0) {
        35
    } else {
        60 + (matchedPreferences * 25 / selectedPreferences.size)
    }
    val compatibleDishes = restaurant.menu.count {
        menuStatusFor(it, selectedPreferences) == MenuStatus.Compatible
    }
    val menuBonus = if (restaurant.menu.isEmpty()) 0 else compatibleDishes * 15 / restaurant.menu.size

    return (base + menuBonus).coerceIn(35, 98)
}

private fun menuStatusFor(
    item: MenuItem,
    selectedPreferences: List<String>
): MenuStatus {
    if (selectedPreferences.isEmpty()) return MenuStatus.Verify

    val searchableText = "${item.name} ${item.description}".lowercase()
    val tags = item.dietaryTags

    if ("Allergia frutta secca" in selectedPreferences &&
        listOf("mandorle", "nocciole", "noci", "pinoli", "pistacchi").any { it in searchableText }
    ) {
        return MenuStatus.NotCompatible
    }

    if ("Vegano" in selectedPreferences && tags.any { it == "Carne" || it == "Pesce" || it == "Tradizionale" }) {
        return MenuStatus.NotCompatible
    }

    if ("Senza lattosio" in selectedPreferences &&
        listOf("latte", "formaggio", "caciocavallo", "crema", "squacquerone").any { it in searchableText }
    ) {
        return MenuStatus.NotCompatible
    }

    if ("Senza glutine" in selectedPreferences &&
        tags.none { it == "Senza glutine" } &&
        listOf("pasta", "focaccia", "tagliatelle", "cappelletti", "pane", "frolla").any { it in searchableText }
    ) {
        return MenuStatus.NotCompatible
    }

    return if (selectedPreferences.any { it in tags }) {
        MenuStatus.Compatible
    } else {
        MenuStatus.Verify
    }
}
