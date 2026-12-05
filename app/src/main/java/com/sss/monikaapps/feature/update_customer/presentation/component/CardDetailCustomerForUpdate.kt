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
import com.sss.monikaapps.common.component.ReadOnlyFieldBox
import com.sss.monikaapps.common.component.ReadOnlyFieldWithBorderBox
import com.sss.monikaapps.common.component.RequiredFieldLabel
import com.sss.monikaapps.common.theme.Dimens
import com.sss.monikaapps.common.theme.TitlePopBold
import com.sss.monikaapps.common.theme.TitlePopSemiBold
import com.sss.monikaapps.feature.visit.data.entity.VisitEntity

@Composable
fun CardDetailCustomerForUpdate(
    data: VisitEntity,
    modifier: Modifier = Modifier,
    @DrawableRes headerIcon: Int = R.drawable.icon_form_user,
    @DrawableRes mapIcon: Int = R.drawable.icon_form_user,
    onOpenMapsClick: () -> Unit,
) {
    // Palet warna sesuai desain referensi
    val peachTint = Color(0xFFF6EBE4)
    val warmBorder = Color(0xFFD8CCC4)
    val brownAccent = Color(0xFF8B4513)
    val spruceGreen = Color(0xFF00603A)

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

            // 4. Label Koordinat + Tombol Kecil "Buka Maps"
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RequiredFieldLabel(label = "Koordinat Customer")

                Row(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(spruceGreen)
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
                    value = data.customerLatitude,
                    borderColor = warmBorder,
                    modifier = Modifier.weight(1f)
                )
                ReadOnlyFieldWithBorderBox(
                    value = data.customerLatitude,
                    borderColor = warmBorder,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
            // 3. Field customer name
            RequiredFieldLabel(label = "Nama Customer")
            Spacer(modifier = Modifier.height(6.dp))
            ReadOnlyFieldBox(
                text = data.customerName,
                backgroundColor = peachTint,
                borderColor = warmBorder
            )

            Spacer(modifier = Modifier.height(14.dp))
            // 3. Field customer address
            RequiredFieldLabel(label = "Alamat Customer")
            Spacer(modifier = Modifier.height(6.dp))
            ReadOnlyFieldBox(
                text = data.address,
                backgroundColor = peachTint,
                borderColor = warmBorder
            )
        }
    }
}
