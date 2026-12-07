package com.sss.monikaapps.feature.update_customer.presentation.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sss.monikaapps.R
import com.sss.monikaapps.common.component.ReadOnlyFieldWithBorderBox
import com.sss.monikaapps.common.component.ReadOnlyFieldBox
import com.sss.monikaapps.common.component.RequiredFieldLabel
import com.sss.monikaapps.common.theme.Dimens
import com.sss.monikaapps.common.theme.Spruce
import com.sss.monikaapps.common.theme.TitlePopBold
import com.sss.monikaapps.common.theme.TitlePopSemiBold
import com.sss.monikaapps.common.theme.brownAccent
import com.sss.monikaapps.common.theme.peachTint
import com.sss.monikaapps.common.theme.warmBorder

@Composable
fun CardInfoSalesLocation(
    salesName: String,
    date: String,
    latitude: String,
    longitude: String,
    modifier: Modifier = Modifier,
    @DrawableRes headerIcon: Int = R.drawable.icon_form_user,
    @DrawableRes userIcon: Int = R.drawable.icon_user,
    @DrawableRes calendarIcon: Int = R.drawable.icon_form_user,
    @DrawableRes mapIcon: Int = R.drawable.icon_form_user,
    @DrawableRes targetIcon: Int = R.drawable.icon_form_user,
    onOpenMapsClick: () -> Unit,
    onRefreshCoordinateClick: () -> Unit,
) {
    // Palet warna sesuai desain referensi

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Dimens.MediumCornerRadius),
        elevation = CardDefaults.cardElevation(Dimens.ExtraSmallCornerRadius),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.MediumMargin)
        ) {
            // 1. Header Card
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(peachTint),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = headerIcon),
                        contentDescription = null,
                        tint = brownAccent,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = "Info Sales & Lokasi",
                    style = TitlePopBold.copy(fontSize = 17.sp),
                    color = Color(0xFF1A1A1A)
                )
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 14.dp),
                thickness = 1.dp,
                color = Color(0xFFEDE6E1)
            )

            // 2. Field Nama Sales
            RequiredFieldLabel(label = "Nama Sales")
            Spacer(modifier = Modifier.height(6.dp))
            ReadOnlyFieldBox(
                text = salesName,
                icon = userIcon,
                backgroundColor = peachTint,
                borderColor = warmBorder
            )

            Spacer(modifier = Modifier.height(14.dp))

            // 3. Field Tanggal
            RequiredFieldLabel(label = "Tanggal")
            Spacer(modifier = Modifier.height(6.dp))
            ReadOnlyFieldBox(
                text = date,
                icon = calendarIcon,
                backgroundColor = peachTint,
                borderColor = warmBorder
            )

            Spacer(modifier = Modifier.height(14.dp))

            // 4. Label Koordinat + Tombol Kecil "Buka Maps"
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RequiredFieldLabel(label = "Koordinat Anda Saat Ini")

                Row(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Spruce)
                        .clickable { onOpenMapsClick() }
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = mapIcon),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Buka Maps",
                        color = Color.White,
                        style = TitlePopSemiBold.copy(fontSize = 12.sp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 5. Kotak Latitude & Longitude Sejajar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ReadOnlyFieldWithBorderBox(
                    value = latitude,
                    borderColor = warmBorder,
                    modifier = Modifier.weight(1f)
                )
                ReadOnlyFieldWithBorderBox(
                    value = longitude,
                    borderColor = warmBorder,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 6. Tombol Full-Width "Refresh Koordinat"
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(46.dp)
                    .clip(RoundedCornerShape(Dimens.MediumCornerRadius))
                    .background(peachTint)
                    .clickable { onRefreshCoordinateClick() },
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        painter = painterResource(id = targetIcon),
                        contentDescription = null,
                        tint = brownAccent,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Refresh Koordinat",
                        color = brownAccent,
                        style = TitlePopSemiBold.copy(fontSize = 14.sp)
                    )
                }
            }
        }
    }
}
