package com.example.frag.ui.theme.matches

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import com.example.frag.domain.model.League
import com.example.frag.domain.model.Match
import com.example.frag.domain.model.MatchStatus
import com.example.frag.domain.model.Team
import com.example.frag.ui.theme.AppBarTitleStyle
import com.example.frag.ui.theme.FragTheme
import com.example.frag.ui.theme.ScoreCardStyle
import com.example.frag.ui.theme.StateSubtitleStyle
import com.example.frag.ui.theme.StateTitleStyle
import com.example.frag.ui.theme.TeamLetterCardStyle
import kotlin.time.Instant

private val TABS = listOf("LIVE", "UPCOMING", "FINISHED")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatchesScreen(
    uiState: MatchesUiState,
    onRetry: () -> Unit,
    onCardClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable { mutableStateOf(0) }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text("FRAG", style = AppBarTitleStyle, color = MaterialTheme.colorScheme.onSurface)
                },
                actions = {
                    IconButton(onClick = onRetry) {
                        Icon(
                            imageVector = Icons.Outlined.Refresh,
                            contentDescription = "Обновить",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            MatchTabRow(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            when (uiState) {
                is MatchesUiState.Loading -> LoadingState()
                is MatchesUiState.Error -> ErrorState(onRetry = onRetry)
                is MatchesUiState.Success -> {
                    val filtered = remember(uiState.matches, selectedTab) {
                        uiState.matches.filter { it.belongsToTab(selectedTab) }
                    }
                    if (filtered.isEmpty()) {
                        EmptyState()
                    } else {
                        MatchesContent(filtered, onCardClick)
                    }
                }
            }
        }
    }
}

@Composable
private fun MatchTabRow(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier.fillMaxWidth()) {
        TABS.forEachIndexed { index, label ->
            val selected = index == selectedTab
            val color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
            Column(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clickable { onTabSelected(index) },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(label, style = MaterialTheme.typography.labelMedium, color = color)
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp)
                        .background(
                            color = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
                            shape = RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp)
                        )
                )
            }
        }
    }
}

@Composable
private fun LoadingState(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
private fun ErrorState(onRetry: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.errorContainer),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "!",
                color = MaterialTheme.colorScheme.onErrorContainer,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(Modifier.height(16.dp))
        Text("Не удалось загрузить матчи", color = MaterialTheme.colorScheme.onSurface, style = StateTitleStyle)
        Spacer(Modifier.height(2.dp))
        Text(
            "Проверьте соединение и попробуйте снова",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = StateSubtitleStyle,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = onRetry,
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text("Повторить")
        }
    }
}

@Composable
private fun EmptyState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically)
    ) {
        Text("Нет матчей", color = MaterialTheme.colorScheme.onSurface, style = StateTitleStyle)
        Text("В этой категории пока пусто", color = MaterialTheme.colorScheme.onSurfaceVariant, style = StateSubtitleStyle)
    }
}

@Composable
fun MatchesContent(
    matches: List<Match>,
    onCardClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(matches, key = { it.id }) { match ->
            MatchCard(
                match = match,
                onClick = { onCardClick(match.id) }
            )
        }
    }
}

@Composable
fun MatchCard(
    match: Match,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth().height(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatusBadge(match.status)
                Text(
                    text = cardTimeText(match),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TeamColumn(
                    team = match.teamA,
                    circleSize = 40.dp,
                    letterStyle = TeamLetterCardStyle,
                    nameStyle = MaterialTheme.typography.bodyMedium,
                    gap = 8.dp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = scoreText(match),
                    color = scoreColor(match.status),
                    style = ScoreCardStyle,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.widthIn(min = 76.dp)
                )
                TeamColumn(
                    team = match.teamB,
                    circleSize = 40.dp,
                    letterStyle = TeamLetterCardStyle,
                    nameStyle = MaterialTheme.typography.bodyMedium,
                    gap = 8.dp,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(14.dp))

            Text(
                text = matchMetaText(match),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun StatusBadge(status: MatchStatus, modifier: Modifier = Modifier) {
    when (status) {
        MatchStatus.RUNNING -> {
            Box(
                modifier = modifier
                    .height(20.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.errorContainer)
                    .padding(horizontal = 8.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = "● LIVE",
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }

        MatchStatus.NOT_STARTED -> {
            Box(
                modifier = modifier
                    .height(20.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainerHighest)
                    .padding(horizontal = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "UPCOMING",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }

        MatchStatus.FINISHED -> {
            Box(modifier = modifier.height(20.dp), contentAlignment = Alignment.CenterStart) {
                Text(
                    text = "FINISHED",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }

        MatchStatus.CANCELED -> {
            Box(modifier = modifier.height(20.dp), contentAlignment = Alignment.CenterStart) {
                Text(
                    text = "CANCELED",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }

        MatchStatus.UNKNOWN -> {
            Spacer(modifier.size(1.dp))
        }
    }
}

@Composable
fun TeamColumn(
    team: Team?,
    circleSize: Dp,
    letterStyle: TextStyle,
    nameStyle: TextStyle,
    gap: Dp,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(gap)
    ) {
        Box(
            modifier = Modifier
                .size(circleSize)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceContainerHighest),
            contentAlignment = Alignment.Center
        ) {
            val logoUrl = team?.logoUrl
            if (!logoUrl.isNullOrBlank()) {
                AsyncImage(
                    model = logoUrl,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Text(
                    text = team?.name?.firstOrNull()?.uppercaseChar()?.toString() ?: "?",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = letterStyle
                )
            }
        }
        Text(
            text = team?.name ?: "TBD",
            color = MaterialTheme.colorScheme.onSurface,
            style = nameStyle,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview(name = "Dark Mode", uiMode = UI_MODE_NIGHT_YES, showBackground = true)
@Composable
private fun MatchesScreenSuccessPrw() {
    FragTheme {
        MatchesScreen(
            uiState = MatchesUiState.Success(sampleMatches()),
            onRetry = {},
            onCardClick = {}
        )
    }
}

@Preview(name = "Loading", showBackground = true)
@Composable
private fun MatchesScreenLoadingPrw() {
    FragTheme {
        MatchesScreen(uiState = MatchesUiState.Loading, onRetry = {}, onCardClick = {})
    }
}

@Preview(name = "Error", showBackground = true)
@Composable
private fun MatchesScreenErrorPrw() {
    FragTheme {
        MatchesScreen(uiState = MatchesUiState.Error("Ошибка"), onRetry = {}, onCardClick = {})
    }
}

@Preview(name = "Card", showBackground = true)
@Composable
private fun MatchCardPrw() {
    FragTheme {
        MatchCard(match = sampleMatches().first(), onClick = {})
    }
}

private fun sampleMatches(): List<Match> = listOf(
    Match(
        id = 1L,
        name = "Vertex vs Aurora",
        startTime = Instant.parse("2026-08-10T18:30:00Z"),
        numberOfGames = 3,
        status = MatchStatus.RUNNING,
        teamA = Team(id = 1L, name = "Vertex", logoUrl = "", acronym = "VTX"),
        teamB = Team(id = 2L, name = "Aurora9", logoUrl = "", acronym = "AUR"),
        scoreA = 1,
        scoreB = 0,
        league = League(id = 1L, name = "IEM Katowice 2026", logoUrl = "")
    ),
    Match(
        id = 2L,
        name = "Ronin vs Signal",
        startTime = Instant.parse("2026-08-10T21:00:00Z"),
        numberOfGames = 3,
        status = MatchStatus.NOT_STARTED,
        teamA = Team(id = 3L, name = "Ronin", logoUrl = "", acronym = "RON"),
        teamB = Team(id = 4L, name = "Signal", logoUrl = "", acronym = "SIG"),
        scoreA = 0,
        scoreB = 0,
        league = League(id = 1L, name = "IEM Katowice 2026", logoUrl = "")
    ),
    Match(
        id = 3L,
        name = "Aurora9 vs Ronin",
        startTime = Instant.parse("2026-08-09T18:30:00Z"),
        numberOfGames = 3,
        status = MatchStatus.FINISHED,
        teamA = Team(id = 2L, name = "Aurora9", logoUrl = "", acronym = "AUR"),
        teamB = Team(id = 3L, name = "Ronin", logoUrl = "", acronym = "RON"),
        scoreA = 2,
        scoreB = 1,
        league = League(id = 2L, name = "ESL Pro League S25", logoUrl = "")
    )
)
