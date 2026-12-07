package com.sss.monikaapps.feature.update_customer.presentation.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sss.monikaapps.R
import com.sss.monikaapps.common.component.CustomTextField
import com.sss.monikaapps.common.component.RequiredFieldLabel
import com.sss.monikaapps.common.theme.Dimens
import com.sss.monikaapps.common.theme.Gray
import com.sss.monikaapps.common.theme.TitlePopBold
import com.sss.monikaapps.common.theme.TitlePopSemiBold
import com.sss.monikaapps.common.theme.brownAccent
import com.sss.monikaapps.common.theme.peachTint
import com.sss.monikaapps.feature.photo.CustomSinglePhotoCard

@Composable
fun CardDetailOwner(
    modifier: Modifier = Modifier,
    @DrawableRes headerIcon: Int = R.drawable.icon_form_user,
    focusManager: FocusManager = LocalFocusManager.current,
    // State Values
    ownerName: String,
    ownerPhone: String,
    ownerNik: String,
    changeReason: String,
    ktpPhotoUri: String,
    npwpPhotoUri: String,
    // Event Callbacks
    onOwnerNameChange: (String) -> Unit,
    onOwnerPhoneChange: (String) -> Unit,
    onOwnerNikChange: (String) -> Unit,
    onChangeReasonChange: (String) -> Unit,
    onAddKtpPhoto: () -> Unit,
    onDeleteKtpPhoto: () -> Unit,
    onAddNpwpPhoto: () -> Unit,
    onDeleteNpwpPhoto: () -> Unit,
) {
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
                    text = "Detail Pemilik", // Disesuaikan dengan nama Composable
                    style = TitlePopBold.copy(fontSize = 17.sp),
                    color = Color(0xFF1A1A1A)
                )
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 14.dp),
                thickness = 1.dp,
                color = Color(0xFFEDE6E1)
            )

            // 2. Nama Pemilik
            RequiredFieldLabel(label = "Nama Pemilik")
            Spacer(Modifier.height(Dimens.ExtraExtraSmallMargin))
            CustomTextField(
                value = ownerName,
                forceUppercase = true,
                onValueChange = onOwnerNameChange,
                hint = stringResource(R.string.text_input_name_owner),
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Characters,
                    imeAction = ImeAction.Next
                ),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Ikon Nama Pemilik",
                        tint = Gray
                    )
                },
                onNext = { focusManager.moveFocus(FocusDirection.Down) }
            )

            Spacer(Modifier.height(Dimens.MediumMargin))

            // 3. Nomor Telepon Pemilik
            RequiredFieldLabel(label = "Nomor Telepon Pemilik")
            Spacer(Modifier.height(Dimens.ExtraExtraSmallMargin))
            CustomTextField(
                value = ownerPhone,
                onValueChange = { input ->
                    // Filter hanya angka agar aman dari paste karakter non-angka
                    if (input.all { it.isDigit() }) onOwnerPhoneChange(input)
                },
                hint = stringResource(R.string.text_input_phone_owner),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone,
                    imeAction = ImeAction.Next
                ),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Phone,
                        contentDescription = "Ikon Nomor Telepon",
                        tint = Gray
                    )
                },
                onNext = { focusManager.moveFocus(FocusDirection.Down) }
            )

            Spacer(Modifier.height(Dimens.MediumMargin))

            // 4. NIK
            RequiredFieldLabel(label = "NIK")
            Spacer(Modifier.height(Dimens.ExtraExtraSmallMargin))
            CustomTextField(
                value = ownerNik,
                onValueChange = { input ->
                    // Batasi maksimal 16 digit sesuai standar NIK KTP
                    if (input.length <= 16 && input.all { it.isDigit() }) {
                        onOwnerNikChange(input)
                    }
                },
                hint = stringResource(R.string.text_input_nik_owner),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                leadingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.icon_identity),
                        modifier = Modifier.size(24.dp),
                        contentDescription = "Ikon NIK",
                        tint = Gray
                    )
                },
                onNext = { focusManager.moveFocus(FocusDirection.Down) }
            )

            Spacer(Modifier.height(Dimens.MediumMargin))

            // 5. Alasan Perubahan
            RequiredFieldLabel(label = "Alasan Perubahan")
            Spacer(Modifier.height(Dimens.ExtraExtraSmallMargin))
            CustomTextField(
                value = changeReason,
                modifier = Modifier.height(Dimens.SizeTextFieldIsMultiLine),
                onValueChange = onChangeReasonChange,
                hint = stringResource(R.string.text_input_reason),
                isMultiline = true
            )

            Spacer(Modifier.height(Dimens.MediumMargin))

            // 6. Foto KTP
            Text("Foto KTP", style = TitlePopSemiBold.copy(fontSize = 14.sp))
            Spacer(Modifier.height(Dimens.ExtraExtraSmallMargin))
            CustomSinglePhotoCard(
                photo = ktpPhotoUri,
                title = "Masukkan foto KTP. Pastikan foto terlihat jelas",
                onAddPhoto = onAddKtpPhoto,
                onDeletePhoto = onDeleteKtpPhoto,
            )

            Spacer(Modifier.height(Dimens.MediumMargin))

            // 7. Foto NPWP
            Text("Foto NPWP", style = TitlePopSemiBold.copy(fontSize = 14.sp))
            Spacer(Modifier.height(Dimens.ExtraExtraSmallMargin))
            CustomSinglePhotoCard(
                photo = npwpPhotoUri,
                title = "Masukkan foto NPWP. Pastikan foto terlihat jelas",
                onAddPhoto = onAddNpwpPhoto,
                onDeletePhoto = onDeleteNpwpPhoto,
            )
        }
    }
}

//
//@Preview(
//    name = "Card Detail Owner Preview",
//    showBackground = true,
//    backgroundColor = 0xFFF7EFEA // Sesuai warna BackgroundLayout Anda
//)
//@Composable
//private fun CardDetailOwnerPreview() {
//    val focusManager = LocalFocusManager.current
//
//    Box(modifier = Modifier.padding(16.dp)) {
//        CardDetailOwner(
//            focusManager = focusManager
//        )
//    }
//}