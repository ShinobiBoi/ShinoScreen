package com.besha.shinobihub.feature.detail.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.besha.shinobihub.core.model.MediaType
import com.besha.shinobihub.core.model.detail.Credits
import com.besha.shinobihub.core.ui.components.SmallPosterItem

@Composable
fun CreditsList(
    creditsResponse: Credits,
    onItemClick: (Int, MediaType) -> Unit,
) {
    creditsResponse.cast?.let {
        Text(
            modifier = Modifier.padding(top = 32.dp, start = 18.dp),
            text = "Cast",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
        )

        LazyRow(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
        ) {
            items(
                creditsResponse.cast.orEmpty().filter {
                    !it?.profilePath.isNullOrEmpty()
                },
            ) { cast ->

                SmallPosterItem(
                    cast?.name,
                    cast?.profilePath,
                    MediaType.People,
                    cast?.id!!,
                ) { id, type ->
                    onItemClick(id, type)
                }
            }
        }
    }

    if (!creditsResponse.crew.isNullOrEmpty()) {
        Text(
            modifier = Modifier.padding(top = 32.dp, start = 18.dp),
            text = "Crew",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
        )

        LazyRow(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
        ) {
            items(creditsResponse.crew.orEmpty()) { crew ->
                SmallPosterItem(
                    crew?.name,
                    crew?.profilePath,
                    MediaType.People,
                    crew?.id ?: 0,
                ) { id, type ->
                    onItemClick(id, type)
                }
            }
        }
    }
}
