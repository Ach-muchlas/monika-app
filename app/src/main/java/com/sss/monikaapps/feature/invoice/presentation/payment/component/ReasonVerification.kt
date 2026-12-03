package com.sss.monikaapps.feature.invoice.presentation.payment.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sss.monikaapps.common.component.CustomDropdownTextField
import com.sss.monikaapps.common.component.CustomTextField
import com.sss.monikaapps.common.theme.BodyPopBold
import com.sss.monikaapps.common.theme.Dimens
import com.sss.monikaapps.feature.invoice.data.entity.ReasonEntity

@Composable
fun ReasonVerification(
    reasons: List<ReasonEntity>?,
    selectedReason: ReasonEntity?,
    reasonError: String?,
    onReasonChange: (ReasonEntity) -> Unit,
) {
    val otherReasonOption = remember {
        ReasonEntity(
            id = "other_id",
            idReason = "9999",
            descReason = "Lainnya",
            status = "3"
        )
    }

    val allReasons = remember(reasons) {
        (reasons ?: emptyList()) + otherReasonOption
    }

    val isOtherSelected = selectedReason?.idReason == otherReasonOption.idReason

    Column {
        Text(
            text = "Alasan Tidak Valid *",
            style = BodyPopBold,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(Dimens.ExtraExtraSmallMargin))

        // Dropdown alasan
        CustomDropdownTextField(
            label = "Masukan alasan tidak valid",
            items = allReasons,
            selectedItem = selectedReason,
            onItemSelected = { reason ->
                if (reason.idReason == otherReasonOption.idReason) {
                    // Jika memilih "Lainnya", set descReason awal menjadi kosong/default
                    onReasonChange(otherReasonOption.copy(descReason = ""))
                } else {
                    onReasonChange(reason)
                }
            },
            itemText = {
                // Di dropdown tetap tampil teks "Lainnya" meskipun descReason di-copy dengan teks baru
                if (it.idReason == otherReasonOption.idReason) "Lainnya" else it.descReason
            },
        )

        // Form ketik manual jika "Lainnya" dipilih
        AnimatedVisibility(visible = isOtherSelected) {
            Column {
                Spacer(Modifier.height(Dimens.MediumMargin))
                Text(
                    text = "Masukkan Alasan",
                    style = BodyPopBold,
                )
                CustomTextField(
                    // Ambil teks langsung dari selectedReason.descReason
                    value = if (selectedReason?.idReason == otherReasonOption.idReason) selectedReason.descReason else "",
                    onValueChange = { newText ->
                        // Setiap ngetik, buat copy dari selectedReason dengan descReason baru
                        selectedReason?.let {
                            onReasonChange(it.copy(descReason = newText))
                        }
                    },
                    hint = "Tuliskan alasan lainnya...",
                    isMultiline = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                )
            }
        }

        ErrorText(message = reasonError)
        Spacer(Modifier.height(Dimens.MediumMargin))
    }
}