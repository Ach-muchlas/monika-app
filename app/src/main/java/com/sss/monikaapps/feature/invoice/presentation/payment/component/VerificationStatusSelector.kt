package com.sss.monikaapps.feature.invoice.presentation.payment.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.sss.monikaapps.R
import com.sss.monikaapps.common.component.CustomCheckbox
import com.sss.monikaapps.common.theme.BodyPopBold
import com.sss.monikaapps.common.theme.Dimens

@Composable
fun VerificationStatusSelector(
    statusVerified: Int = 1,
    statusVerificationError: String?,
    onStatusVerification: (Int) -> Unit,
) {
    val statuses = listOf(
        2 to "Tidak Valid",
        1 to "Valid",
    )

    Column(verticalArrangement = Arrangement.spacedBy(Dimens.SmallMargin)) {
        Text(text = stringResource(R.string.text_status_verification), style = BodyPopBold)
        // Baris 1: Bayar & Tidak Bayar
        Row(Modifier.fillMaxWidth()) {
            StatusItem(statuses[1], statusVerified, onStatusVerification, Modifier.weight(1f))
            StatusItem(statuses[0], statusVerified, onStatusVerification, Modifier.weight(1f))
        }

        ErrorText(message = statusVerificationError)
    }
}


@Composable
private fun StatusItem(
    item: Pair<Int, String>,
    currentStatus: Int,
    onStatusChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.clickable { onStatusChange(item.first) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        CustomCheckbox(
            checked = currentStatus == item.first,
            onCheckedChange = { onStatusChange(item.first) })
        Spacer(Modifier.width(Dimens.SmallMargin))
        Text(text = item.second, style = BodyPopBold)
    }
}

