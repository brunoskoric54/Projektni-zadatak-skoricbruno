package hr.ferit.projektni_zadatak_skoricbruno

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


val DarkBackground = Color(0xFF101722)
val CardColor = Color(0xFF202C40)
val BlueColor = Color(0xFF3498F5)
val LightText = Color(0xFFEAF0FA)
val GrayText = Color(0xFFAAB7CA)


enum class AppScreen(val title: String) {
    HOME("Početna"),
    VEHICLE("Moje vozilo"),
    HISTORY("Povijest"),
    STATISTICS("Statistika"),
    EXPENSES("Evidencija troškova"),
    SERVICE("Servisna povijest"),
    FUEL("Potrošnja goriva"),
    REMINDERS("Podsjetnici")
}







class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CarCareScreen()
        }
    }
}

@Composable
fun CarCareScreen() {

    var currentScreen by remember {
        mutableStateOf(AppScreen.HOME)
    }


    BackHandler(enabled = currentScreen != AppScreen.HOME) {
        currentScreen = AppScreen.HOME
    }

    Scaffold(
        containerColor = DarkBackground,

        bottomBar = {
            NavigationBar(
                containerColor = CardColor
            ) {

                val tabs = listOf(
                    AppScreen.HOME,
                    AppScreen.VEHICLE,
                    AppScreen.HISTORY,
                    AppScreen.STATISTICS
                )

                val icons = listOf(
                    Icons.Default.Home,
                    Icons.Default.DirectionsCar,
                    Icons.Default.History,
                    Icons.Default.BarChart
                )

                tabs.forEachIndexed { index, screen ->

                    val selected = currentScreen == screen


                    val animatedColor by animateColorAsState(
                        targetValue = if (selected) BlueColor else GrayText,
                        label = "NavigationColor"
                    )


                    val animatedScale by animateFloatAsState(
                        targetValue = if (selected) 1.2f else 1f,
                        label = "NavigationScale"
                    )

                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            currentScreen = screen
                        },
                        icon = {
                            Icon(
                                imageVector = icons[index],
                                contentDescription = screen.title,
                                modifier = Modifier.graphicsLayer {
                                    scaleX = animatedScale
                                    scaleY = animatedScale
                                }
                            )
                        },
                        label = {
                            Text(
                                text = screen.title,
                                color = animatedColor,
                                fontSize = 11.sp
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = BlueColor,
                            unselectedIconColor = GrayText,
                            indicatorColor = Color(0xFF30445F)
                        )
                    )
                }
            }
        }
    ) { padding ->


        AnimatedContent(
            targetState = currentScreen,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            transitionSpec = {
                (fadeIn() + slideInHorizontally { it / 4 }) togetherWith
                        (fadeOut() + slideOutHorizontally { -it / 4 })
            },
            label = "ScreenTransition"
        ) { screen ->

            when (screen) {

                AppScreen.HOME -> HomeScreen(
                    onNavigate = { currentScreen = it }
                )

                else -> EmptyScreen(
                    title = screen.title,
                    onBack = {
                        currentScreen = AppScreen.HOME
                    }
                )
            }
        }
    }
}

@Composable
fun HomeScreen(
    onNavigate: (AppScreen) -> Unit
) {

    var visible by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {
        visible = true
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        item {
            Spacer(modifier = Modifier.height(15.dp))

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn() + slideInHorizontally()
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.DirectionsCar,
                            contentDescription = null,
                            tint = BlueColor,
                            modifier = Modifier.size(36.dp)
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = "CarCare",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = BlueColor
                        )
                    }

                    Text(
                        text = "Brini o svom automobilu!",
                        fontSize = 16.sp,
                        color = GrayText
                    )
                }
            }
        }

        item {
            VehicleCard(
                onClick = {
                    onNavigate(AppScreen.VEHICLE)
                }
            )
        }




        item {
            ExpenseCard()
        }

        item {
            ServiceCard(
                onClick = {
                    onNavigate(AppScreen.SERVICE)
                }
            )
        }

        item {
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun VehicleCard(
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .animateContentSize(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Icon(
                imageVector = Icons.Default.DirectionsCar,
                contentDescription = "Automobil",
                tint = BlueColor,
                modifier = Modifier.size(48.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "BMW 320d",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = LightText
            )

            Text(
                text = "2019. godište",
                color = GrayText
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Registracija: ZG-1234-AA",
                color = LightText
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Speed,
                    contentDescription = null,
                    tint = BlueColor,
                    modifier = Modifier.size(20.dp)
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "78.500 km",
                    color = BlueColor,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}



@Composable
fun ExpenseCard() {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.BarChart,
                    contentDescription = null,
                    tint = BlueColor,
                    modifier = Modifier.size(26.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "Pregled troškova",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = LightText
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Ukupni troškovi: 1.280 €",
                fontSize = 18.sp,
                color = BlueColor,
                fontWeight = FontWeight.Bold
            )

            Text("Gorivo: 576 €", color = GrayText)
            Text("Servis: 384 €", color = GrayText)
            Text("Ostalo: 320 €", color = GrayText)
        }
    }
}

@Composable
fun ServiceCard(
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {

        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.CalendarMonth,
                contentDescription = null,
                tint = BlueColor,
                modifier = Modifier.size(34.dp)
            )

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "Sljedeći servis",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = LightText
                )

                Text(
                    text = "Za 2.500 km ili 3 mjeseca",
                    color = GrayText,
                    fontSize = 14.sp
                )
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Više detalja",
                tint = GrayText
            )
        }
    }
}


@Composable
fun EmptyScreen(
    title: String,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = title,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = LightText
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Sadržaj će biti dodan naknadno.",
            color = GrayText,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = onBack,
            colors = ButtonDefaults.buttonColors(
                containerColor = BlueColor
            )
        ) {

            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Povratak na početnu")
        }
    }
}