package com.sss.monikaapps.feature.market_map.presentation.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sss.monikaapps.R
import com.sss.monikaapps.common.theme.BodyBitterBold
import com.sss.monikaapps.common.theme.Dimens
import com.sss.monikaapps.common.theme.Gray
import com.sss.monikaapps.common.theme.Primary
import com.sss.monikaapps.common.theme.TitlePopBold
import com.sss.monikaapps.feature.market_map.data.response.DataItemMarketMap

@Composable
fun CardMarketMap(
    data: DataItemMarketMap,
    onClick: () -> Unit,
    onDownloadClick: () -> Unit = {},
    onAddCommentClick: () -> Unit = {}
) {
    val desc = data.description ?: "-"

    val commentText = remember(data.comment) {
        data.comment
            .orEmpty()
            .mapNotNull { it.komen?.trim()?.takeIf { text -> text.isNotEmpty() } }
            .joinToString(", ")
            .ifEmpty { "-" }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        shape = RoundedCornerShape(Dimens.MediumCornerRadius),
        elevation = CardDefaults.cardElevation(8.dp),
        border = BorderStroke(2.dp, Primary),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // LEFT
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "${data.nameMarket} - LANTAI $desc",
                    style = TitlePopBold.copy(
                        fontSize = Dimens.LargeFont,
                        color = Color.Black
                    )
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Komen : $commentText",
                    style = BodyBitterBold.copy(
                        color = Gray,
                        fontSize = Dimens.MediumFont
                    ),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(8.dp))
                // BADGE TAMBAH KOMENTAR
                AddCommentBadge(
                    onClick = onAddCommentClick
                )
            }

            // RIGHT
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "SHOW",
                    style = TitlePopBold.copy(
                        fontSize = Dimens.MediumFont,
                        color = Primary
                    ),
                    modifier = Modifier.clickable {
                        onClick()
                    }
                )

                Spacer(modifier = Modifier.width(12.dp))

                Image(
                    painter = painterResource(
                        id = R.drawable.icon_download_map_market
                    ),
                    contentDescription = "Download",
                    modifier = Modifier
                        .size(32.dp)
                        .clickable {
                            onDownloadClick()
                        },
                    colorFilter = ColorFilter.tint(Primary)
                )
            }
        }
    }
}

@Composable
fun AddCommentBadge(
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Primary.copy(alpha = 0.10f))
            .clickable(onClick = onClick)
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = null,
            tint = Primary,
            modifier = Modifier.size(18.dp)
        )

        Spacer(modifier = Modifier.width(3.dp))

        Text(
            text = "Tambah Komentar",
            style = TitlePopBold.copy(
                fontSize = 12.sp,
                color = Primary
            )
        )
    }
}

@Preview(
    showBackground = true,
    backgroundColor = 0xFFF5F5F5,
    widthDp = 400
)
@Composable
private fun CardMarketMapPreview() {

    val dummyData = DataItemMarketMap(
        nameMarket = "PASAR BANJARJO",
        description = "Lantai 12390909"
    )

    CardMarketMap(
        data = dummyData,
        onClick = {
            // Test SHOW / card click
        },
        onDownloadClick = {
            // Test download
        }
    )
}